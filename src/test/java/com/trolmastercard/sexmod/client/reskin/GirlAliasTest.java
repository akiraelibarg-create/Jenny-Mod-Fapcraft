package com.trolmastercard.sexmod.client.reskin;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class GirlAliasTest {

   @Test
   public void rewritesTheAliasFolderAndFileName() {
      assertEquals("textures/entity/cat/cat.png",
         ReskinScanner.canonicalGirlPath("textures/entity/luna/luna.png"));
      assertEquals("geo/cat/cat.geo.json",
         ReskinScanner.canonicalGirlPath("geo/luna/luna.geo.json"));
      assertEquals("animations/cat/cat.animation.json",
         ReskinScanner.canonicalGirlPath("animations/luna/cat.animation.json"));
   }

   @Test
   public void rewritesTheAliasWithUpperCasedNames() {
      assertEquals("textures/entity/cat/cat.png",
         ReskinScanner.canonicalGirlPath("textures/entity/Luna/Luna.png"));
   }

   @Test
   public void leavesCanonicalAndSharedFilesAlone() {
      assertEquals("textures/entity/cat/cat.png",
         ReskinScanner.canonicalGirlPath("textures/entity/cat/cat.png"));
      assertEquals("textures/entity/cat/hand.png",
         ReskinScanner.canonicalGirlPath("textures/entity/luna/hand.png"));
      assertEquals("textures/entity/jenny/jenny.png",
         ReskinScanner.canonicalGirlPath("textures/entity/jenny/jenny.png"));
   }
}