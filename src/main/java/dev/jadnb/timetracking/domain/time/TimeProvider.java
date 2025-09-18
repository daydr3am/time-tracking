package dev.jadnb.timetracking.domain.time;

@FunctionalInterface
public interface TimeProvider {
    long getCurrentTimestamp();
}
