/*
 * This code is part of 'simple http client' - a java2script compatible
 * http client Copyright (c) 2023 Mateusz Warowny
 * it includes modified source taken from the GPLv2 licensed httpclient
 * source authored by Oracle and/or its affiliates. All rights reserved.
 * DO NOT ALTER OR REMOVE COPYRIGHT NOTICES OR THIS FILE HEADER.
 *
 * This code is free software; you can redistribute it and/or modify it
 * under the terms of the GNU General Public License version 2 only, as
 * published by the Free Software Foundation.  Oracle designates this
 * particular file as subject to the "Classpath" exception as provided
 * by Oracle in the LICENSE file that accompanied this code.
 *
 * This code is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or
 * FITNESS FOR A PARTICULAR PURPOSE.  See the GNU General Public License
 * version 2 for more details (a copy is included in the LICENSE file that
 * accompanied this code).
 *
 * You should have received a copy of the GNU General Public License version
 * 2 along with this work; if not, write to the Free Software Foundation,
 * Inc., 51 Franklin St, Fifth Floor, Boston, MA 02110-1301 USA.
 *
 * Please contact
 * mmzwarowny@dundee.ac.uk if you need additional information.
 */
package io.github.warownia1.simplehttpclient.impl;

import io.github.warownia1.simplehttpclient.HttpRequest;

import java.io.UncheckedIOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.ByteBuffer;

public class WWWFormURLEncodedRequestBodyBuilder {

  private ByteBuffer bodyBuffer = ByteBuffer.allocate(256);

  public WWWFormURLEncodedRequestBodyBuilder append(String key, String value) {
    byte[] encodedKey, encodedValue;
    try {
      encodedKey = URLEncoder.encode(key, "UTF-8")
              .replaceAll("\\*", "%2A")
              .getBytes("UTF-8");
      encodedValue = URLEncoder.encode(value, "UTF-8")
              .replaceAll("\\*", "%2A")
              .getBytes("UTF-8");
    }
    catch (UnsupportedEncodingException e) {
      throw new UncheckedIOException(e);
    }
    // additional two bytes for & and = characters
    if (encodedKey.length + encodedValue.length + 2 >= bodyBuffer.remaining()) {
      growBuffer(encodedKey.length + encodedValue.length + 2);
    }
    bodyBuffer.put((byte) '&')
        .put(encodedKey)
        .put((byte) '=')
        .put(encodedValue);
    return this;
  }

  private void growBuffer(int requiredRemaining) {
    int requiredCapacity = bodyBuffer.position() + requiredRemaining;
    int capacity = bodyBuffer.capacity();
    while (capacity <= requiredCapacity) {
      capacity += capacity / 2;
    }
    bodyBuffer.flip();
    var newBuffer = ByteBuffer.allocate(capacity);
    newBuffer.put(bodyBuffer);
    bodyBuffer = newBuffer;
  }

  public HttpRequest.Body build() {
    var buffer = bodyBuffer.duplicate();
    buffer.flip();
    if (buffer.limit() > 0)
      buffer.get();
    return new ByteArrayRequestBody(buffer.array(),
        buffer.arrayOffset() + buffer.position(), buffer.remaining());
  }
}
