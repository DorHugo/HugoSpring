#!/usr/bin/env bash

cd src/main/antlr || exit 1

java -jar /home/hugodor/tools/antlr/antlr-4.13.2-complete.jar \
      -Dlanguage=Java \
      -package be.kdg.java.hugoSpring.parser.generated \
      -visitor \
      -o ../java/be/kdg/java/hugoSpring/parser/generated \
      HugoSpring.g4

