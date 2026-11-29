package com.shell.search;

public interface SearchStrategy {

    boolean matches(String name, String query);
}
