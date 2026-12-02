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

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Set;

import static org.testng.Assert.*;

public class HttpHeadersBuilderTest {

  HttpHeadersBuilder builder;

  @BeforeMethod
  public void setupBuilder() {
    builder = new HttpHeadersBuilder();
  }

  @Test
  public void addHeader_NewKey_CreateKeyValue() {
    builder.addHeader("Accept", "text/css");
    var headers = builder.build();
    assertEquals(headers.allValues("Accept"), List.of("text/css"));
  }

  @Test
  public void addHeader_ExistingKey_AppendValue() {
    builder.addHeader("Accept", "text/css");
    builder.addHeader("Accept", "text/plain");
    var headers = builder.build();
    assertEquals(headers.allValues("Accept"), List.of("text/css", "text/plain"));
  }

  @Test
  public void addHeader_DifferentKey_CreateKeyValue() {
    builder.addHeader("Accept", "text/css");
    builder.addHeader("Content-Length", "5");
    var headers = builder.build();
    assertEquals(headers.allValues("Accept"), List.of("text/css"));
    assertEquals(headers.allValues("Content-Length"), List.of("5"));
  }

  @Test
  public void addHeader_ExistingKeyCaseInsensitive_AppendValue() {
    builder.addHeader("Accept", "text/css");
    builder.addHeader("accept", "text/html");
    builder.addHeader("ACCEPT", "text/plain");
    var headers = builder.build();
    assertEquals(headers.allValues("Accept"), List.of("text/css", "text/html", "text/plain"));
  }

  @Test
  public void setHeader_NewKey_CreateKeyValue() {
    builder.setHeader("Accept", "text/css");
    var headers = builder.build();
    assertEquals(headers.allValues("Accept"), List.of("text/css"));
  }

  @Test
  public void setHeader_ExistingKey_ReplaceValue() {
    builder.addHeader("Accept", "text/css");
    builder.setHeader("Accept", "text/plain");
    var headers = builder.build();
    assertEquals(headers.allValues("Accept"), List.of("text/plain"));
  }

  @Test
  public void setHeader_ExistingKeyCaseInsensitive_ReplaceValue() {
    builder.addHeader("Accept", "text/css");
    builder.setHeader("accept", "text/plain");
    var headers = builder.build();
    assertEquals(headers.allValues("Accept"), List.of("text/plain"));
  }

  @Test
  public void clear_ClearHeaders_NoKeys() {
    builder.addHeader("Accept", "text/plain");
    builder.clear();
    var headers = builder.build();
    assertEquals(headers.map().keySet(), Set.of());
  }
}