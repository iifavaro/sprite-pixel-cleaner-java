# Sprite Pixel Cleaner (Java)

A lightweight Java utility built to slice spritesheets and automatically remove background colors and semi-transparent "ghost pixels" using bitwise ARGB manipulation.

## How It Works
- Extracts sub-images from a master spritesheet (`BufferedImage.getSubimage`).
- Isolates the 8-bit alpha channel using bitwise shifting (`(rgba >> 24) & 0xff`).
- Dynamically detects the reference background color and strips out any matching pixels or semi-transparent artifacts (`alpha < 255`), outputting a clean `TYPE_INT_ARGB` sprite.

## Motivation
While developing a 2D game from scratch, manual sprite cleanup in image editors left invisible alpha artifacts around characters and items. Writing this automated pixel-sanitization loop reduced asset preparation time from hours to milliseconds.
