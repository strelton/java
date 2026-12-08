package io.github.strelton;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Error tracking and application monitoring.
 */
public final class Strelton {

    /** Package version. */
    public static final String VERSION = "0.0.1";

    private static final List<Event> BUFFER = new ArrayList<Event>();
    private static boolean enabled = false;
    private static int maxEvents = 100;

    private Strelton() {
    }

    /** A captured error event. */
    public static final class Event {
        private final String message;
        private final String context;
        private final Instant timestamp;

        public Event(String message, String context, Instant timestamp) {
            this.message = message;
            this.context = context;
            this.timestamp = timestamp;
        }

        public String getMessage() {
            return message;
        }

        public String getContext() {
            return context;
        }

        public Instant getTimestamp() {
            return timestamp;
        }
    }

    /**
     * Enables capture and sets the in-memory buffer cap.
     *
     * @param max maximum number of events retained
     * @return the configured cap
     */
    public static synchronized int init(int max) {
        enabled = true;
        maxEvents = max;
        return maxEvents;
    }

    /**
     * Records an error and returns the event.
     *
     * @param message the error message
     * @param context optional context
     * @return the captured event
     */
    public static synchronized Event captureError(String message, String context) {
        Event event = new Event(message, context, Instant.now());

        if (enabled) {
            BUFFER.add(event);
            while (BUFFER.size() > maxEvents) {
                BUFFER.remove(0);
            }
        }

        return event;
    }

    /**
     * Returns a copy of the captured buffer.
     *
     * @return captured events
     */
    public static synchronized List<Event> events() {
        return Collections.unmodifiableList(new ArrayList<Event>(BUFFER));
    }

    /** Clears the buffer and disables capture. */
    public static synchronized void reset() {
        BUFFER.clear();
        enabled = false;
    }
}
