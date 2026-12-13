# weighted-graph

Small Java Swing experiments I made in early 2024 with drawing and animating graphs: an interactive force-directed graph, a radial view of a trie, and an unfinished pendulum.

| Force-directed graph | Polar trie |
|---|---|
| ![A force-directed graph where better-connected nodes are drawn larger](docs/graph.png) | ![A trie of short words drawn as rings around a root node](docs/trie.png) |

## Force-directed graph (`driver2`)

Build a graph with the mouse and watch it arrange itself.

- **Click** empty space to add a node.
- **Press on one node and release on another** to connect them. Doing it again removes the edge.
- **Drag** empty space to pan. The view eases back afterwards.

Each node is weighted by how many edges it has: every edge makes it larger, and larger nodes push smaller ones around more. Nodes push apart when they're closer than 30 px, and connected nodes pull together when they're more than 40 px apart. The camera keeps following the weighted centre of mass, which is drawn as a small red dot.

Code: `Canvas2.java` (drawing and mouse input) and `Node.java` (nodes, edges and forces).

## Polar trie (`polar_trie`)

A trie drawn in polar coordinates. The root (`#`) is in the middle, each letter is one ring further out, and the nodes where a word ends have an outline. It's filled with the short words (three letters or fewer) from the abstract of my paper on detecting AI-generated images.

- **Hover** over the end of a word to highlight its path and show the word in the corner.
- **Drag** around the centre to rotate the trie, which also zooms it slightly.

Code: `polar_canvas.java` (drawing and input) and `polar_node.java` (the trie).

## Pendulum (`driver`)

An early, unfinished experiment with a node swinging from an anchor point. Code: `MyCanvas.java` and `Node.fall`.

## Running

Needs a JDK (8 or newer).

```
javac -d out *.java
java -cp out driver2       # force-directed graph
java -cp out polar_trie    # polar trie
java -cp out driver        # pendulum
```
