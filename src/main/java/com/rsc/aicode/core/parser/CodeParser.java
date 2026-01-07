package com.rsc.aicode.core.parser;

public interface CodeParser<T> {
    T parseCode(String codeContent);
}
