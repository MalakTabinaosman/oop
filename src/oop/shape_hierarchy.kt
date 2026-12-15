package oop

abstract class Shape(
    var color: String
) {
    abstract fun getArea(): Double

    override fun toString(): String {
        return "Shape(color = $color)"
    }
}

class Rectangle(
    color: String,
    var length: Int,
    var width: Int
) : Shape(color) {

    override fun getArea(): Double {
        return (length * width).toDouble()
    }

    override fun toString(): String {
        return "Rectangle(color = $color, length = $length, width = $width, area = ${getArea()})"
    }
}

class Triangle(
    color: String,
    var base: Int,
    var height: Int
) : Shape(color) {

    override fun getArea(): Double {
        return 0.5 * base * height
    }

    override fun toString(): String {
        return "Triangle(color = $color, base = $base, height = $height, area = ${getArea()})"
    }
}

fun main() {
    val shapes: List<Shape> = listOf(
        Rectangle(color = "Red", length = 10, width = 5),
        Triangle(color = "Green", base = 8, height = 6)
    )

    for (shape in shapes) {
        println(shape.toString())
        println("Area: ${shape.getArea()}")
    }
}
