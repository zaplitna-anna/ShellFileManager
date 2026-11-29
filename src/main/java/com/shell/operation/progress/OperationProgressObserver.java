package com.shell.operation.progress;

import com.shell.model.OperationProgress;

@FunctionalInterface
public interface OperationProgressObserver {

    void onProgressChanged(OperationProgress progress);
}