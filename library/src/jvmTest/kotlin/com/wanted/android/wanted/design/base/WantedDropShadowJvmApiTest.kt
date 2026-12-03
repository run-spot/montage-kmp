package com.wanted.android.wanted.design.base

import kotlin.test.Test
import kotlin.test.assertEquals

class WantedDropShadowJvmApiTest {
    @Test
    fun publicShadowPresetIsAvailableToJvmConsumers() {
        val shadows = WantedDropShadowDefaults.WantedShadowStyle.Small().getShadow()

        assertEquals(2, shadows.size)
    }
}
