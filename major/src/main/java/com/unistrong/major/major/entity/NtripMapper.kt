package com.unistrong.major.major.entity

import com.unistrong.database.entity.Ntrip

/**
 * Maps the persisted [Ntrip] entity to the UI facing [NtripBean].
 * Keeps the field-by-field conversion in one place instead of building
 * [NtripBean] inline at every call site.
 */
fun Ntrip.toNtripBean(): NtripBean = NtripBean(
    host = host,
    port = port,
    username = username,
    password = password,
    mountPoint = mountPoint
)
