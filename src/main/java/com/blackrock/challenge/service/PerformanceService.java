package com.blackrock.challenge.service;

import com.blackrock.challenge.dto.PerformanceDTO;
import org.springframework.stereotype.Service;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.ThreadMXBean;

@Service
public class PerformanceService {

    public PerformanceDTO getPerformanceMetrics() {
        long startTime = System.currentTimeMillis();

        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        int threadCount = threadMXBean.getThreadCount();

        MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();
        long heapMemoryUsage = memoryMXBean.getHeapMemoryUsage().getUsed();
        long nonHeapMemoryUsage = memoryMXBean.getNonHeapMemoryUsage().getUsed();
        String memory = String.format("%.2f MB", (heapMemoryUsage + nonHeapMemoryUsage) / (1024.0 * 1024.0));

        long endTime = System.currentTimeMillis();
        String time = String.format("%d ms", (endTime - startTime));

        return PerformanceDTO.builder()
                .time(time)
                .memory(memory)
                .threads(threadCount)
                .build();
    }
}
