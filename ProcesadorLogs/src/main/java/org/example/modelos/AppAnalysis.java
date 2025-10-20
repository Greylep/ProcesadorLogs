package org.example.modelos;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppAnalysis {
    private String appName;
    private long totalCrashes;
    private long totalEvents;
    private double errorRate;
}
