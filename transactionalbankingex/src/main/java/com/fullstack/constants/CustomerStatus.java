package com.fullstack.constants;

public enum CustomerStatus {

    ACTIVE,        // Customer is fully active
    INACTIVE,      // Not currently active (temporary)
    DORMANT,       // No activity for long time
    SUSPENDED,     // Temporarily blocked (policy/issue)
    BLOCKED,       // Restricted due to violations
    CLOSED        // Account permanently closed
}
