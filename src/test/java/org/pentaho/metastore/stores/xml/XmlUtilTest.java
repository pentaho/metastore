/*! ******************************************************************************
 *
 * Pentaho
 *
 * Copyright (C) 2024 - 2026 by Pentaho Canada Inc. : http://www.pentaho.com
 *
 * Use of this software is governed by the Business Source License included
 * in the LICENSE.TXT file.
 *
 * Change Date: 2030-06-15
 ******************************************************************************/

package org.pentaho.metastore.stores.xml;

import static org.junit.Assert.assertEquals;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.junit.Test;

public class XmlUtilTest {

  @Test
  public void readOnlyPathPreservesRootType() {
    Path relativeRoot = Paths.get( "bar", "metastore" );
    Path absoluteRoot = Paths.get( "/tmp/metastore" );

    assertEquals( relativeRoot.resolve( ".readonly" ), XmlUtil.getReadOnlyFilePath( relativeRoot ) );
    assertEquals( absoluteRoot.resolve( ".readonly" ), XmlUtil.getReadOnlyFilePath( absoluteRoot ) );
  }

  @Test
  public void readOnlyPathNormalizesRelativeRoot() {
    Path root = Paths.get( "bar", "..", "metastore" );

    assertEquals( Paths.get( "metastore", ".readonly" ), XmlUtil.getReadOnlyFilePath( root ) );
  }
}
