package com.codenzasoft.advent2024.day16

import spock.lang.Specification

class MazeSpec extends Specification {

    def "test route searching"() {
        setup:
        var lines = [
                "###############",
                "#.......#....E#",
                "#.#.###.#.###.#",
                "#.....#.#...#.#",
                "#.###.#####.#.#",
                "#.#.#.......#.#",
                "#.#.#####.###.#",
                "#...........#.#",
                "###.#.#####.#.#",
                "#...#.....#.#.#",
                "#.#.#.###.#.#.#",
                "#.....#...#.#.#",
                "#.###.#.#.#.#.#",
                "#S..#.....#...#",
                "###############"
        ]
        var maze = Maze.parse(lines)
        var search = new RouteSearch(maze)

        when:
        var root = search.findRoutes()

        then:
        root != null
        root.hasExit()

        when:
        var routes = search.buildRoutes(root)
        routes.forEach { route -> print(maze.routeString(route)) }

        then:
        routes.size() == 2
    }

    def "test alternate route searching"() {
        setup:
        var lines = [
                "###############",
                "#.......#....E#",
                "#.#.###.#.###.#",
                "#.....#.#...#.#",
                "#.###.#####.#.#",
                "#.#.#.......#.#",
                "#.#.#####.###.#",
                "#...........#.#",
                "###.#.#####.#.#",
                "#...#.....#.#.#",
                "#.#.#.###.#.#.#",
                "#.....#...#.#.#",
                "#.###.#.#.#.#.#",
                "#S..#.....#...#",
                "###############"
        ]
        var maze = Maze.parse(lines)
        var search = new RouteSearch(maze)

        when:
        var routes = search.findRoutes2()
        var goodRoutes = routes.stream().filter(Route::hasExit).toList()
        var min = goodRoutes.stream().mapToLong(Route::cost).min().orElse(0)
        var minRoute = goodRoutes.stream().filter(route -> route.cost() == min).findFirst().orElse(null)
        print(maze.routeString(minRoute))

        then:
        goodRoutes.size() > 0
        min == 7036
    }

}
