/**
 * Axon module (axon).
 */
@ApplicationModule(
    displayName = "Axon",
    type = ApplicationModule.Type.OPEN,
    allowedDependencies = {
        "shared"
    }
)
package com.madbyf.finance.axon;

import org.springframework.modulith.ApplicationModule;
