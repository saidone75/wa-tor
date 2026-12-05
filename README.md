# Wa-Tor

A population dynamics simulation devised by A.K. Dewdney, loosely mimicking the [Lotka–Volterra equations](https://en.wikipedia.org/wiki/Lotka%E2%80%93Volterra_equations)

Based on [the original article](https://github.com/saidone75/wa-tor/blob/master/wator_dewdney.pdf) appeared on the December 1984 issue of Scientific American

Live version [here](https://wa-tor.saidone.org)

[![wa-tor](https://i.postimg.cc/Dw2t9XQt/wa-tor.gif)](https://wa-tor.saidone.org/)

## Usage

* spacebar or "two fingers tap" to pause/resume the game
* "C" or "swipe left" to clear the board and pause the game
* "R" or "swipe right" to reset the board with the current parameters
* "P" or "swipe up" to toggle the control panel
* "S" or "long touch" (> 2s) to show statistics

When paused click on a square to cycle between water >>> fish >>> shark

From the control panel you can set the initial number of fish and sharks, their breeding thresholds, sharks lifespan without food and extra randomness for thresholds:

[![control-panel](https://i.postimg.cc/nLX8B70b/wa-tor-control-panel.gif)](https://wa-tor.saidone.org)

[![stats](https://i.postimg.cc/6QXB2gtv/wa-tor-stats.gif)](https://wa-tor.saidone.org)

## Local development

Install JDK 21 and the Clojure CLI, then run:

```sh
git clone https://github.com/saidone75/wa-tor.git
cd wa-tor
clojure -M:dev -b wa-tor -r
```

Open [localhost:9500](http://localhost:9500/) to use the Figwheel development server.

## Deploy your own

Run the production build from the project directory with `tar` available:

```sh
clojure -T:build package
```

Extract `target/wa-tor-1.5-SNAPSHOT-archive.tgz` and serve the contents of
`htdocs/` with a web server.

## License
Copyright (c) 2020-2026 Saidone

Distributed under the MIT License
