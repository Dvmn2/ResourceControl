package net.dvmn2.resourcecontrol.client.api;

/**
 * One pack of the effective set, as seen by other mods. The download url is intentionally not exposed.
 *
 * @param name       pack name assigned by the server
 * @param sha1       lowercase SHA-1 of the pack file
 * @param size       size of the pack file, bytes
 * @param priority   stacking priority; a higher value is on top of the others
 * @param persistent whether the pack is saved across restarts and mounted at game start
 */
public record ActivePack(String name, String sha1, long size, int priority, boolean persistent) {
}
