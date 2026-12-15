package oop

import kotlin.math.sqrt

open class GeometricObject(
    var color: String = "",
    var filled: Boolean = false
) {
    override fun toString(): String {
        return "GeometricObject(color = $color, filled = $filled)"
    }
}

class Trianglee(
    var side1: Double = 1.0,
    var side2: Double = 1.0,
    var side3: Double = 1.0
) : GeometricObject() {

    fun getArea(): Double {
        val s = (side1 + side2 + side3) / 2
        return sqrt(s * (s - side1) * (s - side2) * (s - side3))
    }

    fun getPerimeter(): Double {
        return side1 + side2 + side3
    }

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
    }
}

class Rectanglee(
    width: Double = 1.0,
    height: Double = 1.0,
    color: String = "white",
    filled: Boolean = false
) : GeometricObject(color, filled) {

    var height: Double = height
    var width: Double = width

    fun getArea(): Double {
        return width * height
    }

    fun getPerimeter(): Double {
        return 2 * (width + height)
    }

    override fun toString(): String {
        return "Rectangle: height = $height, width = $width"
    }
}

fun main() {
    val triangle = Trianglee(side1 = 3.0, side2 = 4.0, side3 = 5.0)
    triangle.color = "blue"
    triangle.filled = true
    println(triangle.toString())
    println("Triangle Area: ${triangle.getArea()}")
    println("Triangle Perimeter: ${triangle.getPerimeter()}")
    println("Color: ${triangle.color}, Filled: ${triangle.filled}")

    println()

    val rectangle = Rectanglee(width = 4.0, height = 6.0, color = "red", filled = true)
    println(rectangle.toString())
    println("Rectangle Area: ${rectangle.getArea()}")
    println("Rectangle Perimeter: ${rectangle.getPerimeter()}")
    println("Color: ${rectangle.color}, Filled: ${rectangle.filled}")
}