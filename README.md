#  Graph Project

## Description

This project implements a weighted graph in Java using an adjacency list.

The project also includes Dijkstra’s Algorithm to find the shortest paths from a selected starting vertex to all other vertices.

---

## Features

* Weighted edges
* Undirected graph
* Adjacency list structure
* Dijkstra shortest path algorithm
* Graph printing
* Distance calculation

---

## Classes

### Edge.java

Stores:

* destination vertex
* edge weight

### Graph.java

Contains:

* adjacency list
* addEdge() method
* printGraph() method
* dijkstra() method

### Main.java

Creates and tests the graph.

---

###  Graph

0 --4-- 1
|       |
1       2
|       |
2 --5-- 3 --3-- 4

---

##  Output

Shortest distances from vertex 0:

To vertex 0 = 0
To vertex 1 = 3
To vertex 2 = 1
To vertex 3 = 4
To vertex 4 = 7


