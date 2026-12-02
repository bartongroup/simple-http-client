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
package io.github.warownia1.simplehttpclient;

import io.github.warownia1.simplehttpclient.impl.ByteArrayRequestBody;
import io.github.warownia1.simplehttpclient.impl.JQueryHttpClient;
import io.github.warownia1.simplehttpclient.impl.SimpleHttpRequestBuilder;

import java.net.URI;

public class Main
{
  public static void main(String[] args) throws Exception {
    var content = "Hello world";
    var body = new ByteArrayRequestBody(content.getBytes());
    var request = new SimpleHttpRequestBuilder()
//        .uri(URI.create("https://ptsv2.com/t/kaliog/post"))
        .uri(URI.create("http://localhost:5000"))
//        .header("Content-Type", "text/plain")
        .header("Foo", "foo")
        .header("Foo", "bar")
        .header("Baz", "baz")
        .GET()
        .build();
    var client = new JQueryHttpClient();
    var response = client.send(request, HttpResponse.BodyHandlers.ofString());
  }
}
