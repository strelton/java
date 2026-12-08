# strelton (Java)

Error tracking and application monitoring.

## Install

```xml
<dependency>
  <groupId>io.github.strelton</groupId>
  <artifactId>strelton</artifactId>
  <version>0.0.1</version>
</dependency>
```

## Usage

```java
import io.github.strelton.Strelton;

Strelton.init(50);
Strelton.captureError("checkout failed", "/checkout");

for (Strelton.Event e : Strelton.events()) {
    System.out.println(e.getMessage() + " at " + e.getTimestamp());
}
```

## API

| Method | Purpose |
|---|---|
| `init(max)` | Enable capture and set the buffer cap. |
| `captureError(message, context)` | Record an error and return the `Event`. |
| `events()` | Return a copy of the captured buffer. |
| `reset()` | Clear the buffer and disable capture. |

This is a placeholder release that reserves the coordinates. The first real
release will be published under the same name.

- Homepage: https://strelton.com
- Repository: https://github.com/strelton/java
