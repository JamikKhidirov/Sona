package com.sona.feature.navigation.api

/**
 * Base contract for every type-safe navigation destination in Sona.
 *
 * Implementations are `@Serializable` data classes/objects from feature `api`
 * modules. Keeping the marker in a tiny JVM module lets `navigation:impl`
 * depend on a single type instead of re-declaring every feature route.
 */
interface SonaDestination

/**
 * Marker for destinations that are reachable from the bottom navigation bar.
 *
 * `navigation:impl` uses this contract to decide when the bottom bar and the
 * mini player should be visible, so a new top-level tab only has to implement
 * this interface and be registered once.
 */
interface TopLevelDestination : SonaDestination
