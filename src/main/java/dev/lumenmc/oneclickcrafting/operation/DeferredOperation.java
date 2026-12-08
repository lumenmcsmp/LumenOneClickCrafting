package dev.lumenmc.oneclickcrafting.operation;

@FunctionalInterface
public interface DeferredOperation {
   DeferredOperation onNextUpdate();
}
