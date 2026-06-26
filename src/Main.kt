fun main() {
    val repo = MyRepository<String>()

    repo.save("Первая запись") // id = 1
    repo.save("Вторая запись") // id = 2

    println(repo.getById(1L))
    println(repo.getAll())

    repo.delete(2L)
    println(repo.getAll())
}

interface Repository<T> {
    fun save(item: T): Boolean
    fun getById(id: Long): T?
    fun getAll(): List<T>
    fun delete(id: Long): Boolean
}

class MyRepository<T> : Repository<T> {
    private val data = mutableMapOf<Long, T>()
    private var currentId = 1L

    override fun save(item: T): Boolean {
        data[currentId] = item
        currentId = currentId + 1
        return true
    }

    override fun getById(id: Long): T? {
        return data[id]
    }

    override fun getAll(): List<T> {
        return data.values.toList()
    }

    override fun delete(id: Long): Boolean {
        return data.remove(id) != null
    }
}