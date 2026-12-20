enum class Rarity {COMMON, RARE,LEGENDARY}
sealed class Item {
    abstract val name: String
}
data class Ingredient(override val name: String, val rarity: Rarity) : Item()
data class Equipment(override val name: String, val durability : Int, val power: Int) : Item()
data class Potion(override val name: String, val effect: String) : Item()
data class Recipe(val needs: Map<Ingredient,Int>, val result: Item)

class Inventory{
    private val items = mutableListOf<Item>()
    operator fun plusAssign(item: Item){items.add(item)}
    operator fun minusAssign(item: Item){items.remove(item)}
    fun show (){
        println("Инвентарь: " + items.joinToString {it.name})
    }
}
class CraftingTable {
    fun craft (ingredients : List<Item>, recipe: Recipe):Item?{
        val counts = mutableMapOf<Ingredient, Int>()
        for (item in ingredients){
            if (item !is Ingredient) return null
            counts[item]=(counts[item] ?: 0) +1
        }
        return if (counts == recipe.needs) recipe.result
        else null
    }
}
fun main() {
    val fireRoot = Ingredient("Огненный корень",Rarity.COMMON)
    val water = Ingredient("Восстанавливающий эликсир", Rarity.RARE)
    val sword = Equipment("Меч", 100, 15)
    val potion = Potion("Зелье силы", "сила +10")

    val recipe = Recipe(mapOf(fireRoot to 2, water to 1), potion)
    val table = CraftingTable()

    println(table.craft(listOf(fireRoot, fireRoot, water), recipe)) // Potion
    println(table.craft(listOf(fireRoot, water), recipe))           // null (мало)
    println(table.craft(listOf(fireRoot, sword, water), recipe))    // null (меч)

    val inventory = Inventory()
    inventory += fireRoot
    inventory += potion
    inventory.show()
    inventory -= fireRoot
    inventory.show()}