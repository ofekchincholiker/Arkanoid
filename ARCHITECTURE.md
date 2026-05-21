# Architecture

## Package Structure

```
src/
├── Ass5Game.java              ← Entry point
├── GameSettings/              ← Game logic & flow
│   ├── Game.java
│   ├── GameEnvironment.java
│   ├── SplashScreen.java
│   ├── GameOverScreen.java
│   ├── Counter.java
│   ├── BlockRemover.java
│   ├── BallRemover.java
│   └── ScoreTrackingListener.java
└── GameObjects/               ← Game entities & geometry
    ├── Ball.java
    ├── Block.java
    ├── Paddle.java
    ├── ScoreIndicator.java
    ├── SpriteCollection.java
    ├── Sprite.java            ← interface
    ├── Collidable.java        ← interface
    ├── HitListener.java       ← interface
    ├── HitNotifier.java       ← interface
    ├── CollisionInfo.java
    ├── GameEnvironment.java
    ├── Point.java
    ├── Line.java
    ├── Rectangle.java
    └── Velocity.java
```

---

## Class Diagram

```
                        ┌─────────────────┐
                        │   Ass5Game      │
                        │  (main entry)   │
                        └────────┬────────┘
                                 │ creates
              ┌──────────────────┼──────────────────┐
              ▼                  ▼                  ▼
     ┌──────────────┐  ┌──────────────────┐  ┌─────────────────┐
     │ SplashScreen │  │      Game        │  │ GameOverScreen  │
     └──────────────┘  └────────┬─────────┘  └─────────────────┘
                                │ owns
                    ┌───────────┴───────────┐
                    ▼                       ▼
         ┌──────────────────┐    ┌──────────────────┐
         │ SpriteCollection │    │ GameEnvironment  │
         │  (list of Sprite)│    │ (list of         │
         └──────────────────┘    │  Collidable)     │
                                 └──────────────────┘
```

---

## Design Patterns

### 1. Observer Pattern
Used for collision events between `Ball` and `Block`.

```
  HitNotifier (interface)          HitListener (interface)
  ┌──────────────────────┐         ┌──────────────────────┐
  │ addHitListener()     │         │ hitEvent(block, ball) │
  │ removeHitListener()  │         └──────────┬───────────┘
  └──────────┬───────────┘                    │ implemented by
             │ implemented by         ┌───────┴────────────┐
             ▼                        ▼                    ▼
          Block              BlockRemover           BallRemover
                                       ▼
                             ScoreTrackingListener
```

When a `Ball` hits a `Block`, the block calls `hitEvent()` on all its registered listeners:
- **BlockRemover** — removes the block from the game, decrements block counter
- **BallRemover** — attached to the death-zone block at the bottom; removes the ball
- **ScoreTrackingListener** — increments the score counter

### 2. Game Loop
`Game.run()` runs a fixed 60 FPS loop:
1. Draw all sprites via `SpriteCollection.drawAllOn()`
2. Show the frame
3. Notify all sprites via `timePassed()` (moves ball, reads paddle input)
4. Sleep for remaining frame time

### 3. Strategy Pattern (Paddle hit regions)
The paddle is split into 5 regions. Each region returns a different ball angle, giving the player directional control.

```
  [  1  |  2  |  3  |  4  |  5  ]
  210°   240°  ↑dy   300°  330°
```

---

## Key Interfaces

| Interface | Implemented by | Purpose |
|-----------|---------------|---------|
| `Sprite` | Ball, Block, Paddle, ScoreIndicator | Can be drawn and updated each frame |
| `Collidable` | Block, Paddle | Has a collision rectangle; handles hits |
| `HitListener` | BlockRemover, BallRemover, ScoreTrackingListener | Reacts to ball-block collisions |
| `HitNotifier` | Block | Fires hit events to registered listeners |

---

## Collision Detection

`Ball.moveOneStep()` projects a trajectory line from current position to next position.  
`GameEnvironment.getClosestCollision()` checks this line against every `Collidable` and returns the nearest intersection point.  
The ball then adjusts its velocity based on which edge of the rectangle was hit.
