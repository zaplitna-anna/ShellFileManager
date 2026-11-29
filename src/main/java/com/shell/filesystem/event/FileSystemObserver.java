package com.shell.filesystem.event;

@FunctionalInterface
public interface FileSystemObserver {

    void onFileSystemChanged(FileSystemEvent event);
}