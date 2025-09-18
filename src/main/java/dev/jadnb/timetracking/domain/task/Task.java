package dev.jadnb.timetracking.domain.task;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Task {
    private UUID id;
    private String name;
    private boolean running;
    private Long startedAt;
    private Long stoppedAt;
}
