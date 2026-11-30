package testUtils

// https://en.wikipedia.org/wiki/Heap%27s_algorithm
fun <T> List<T>.permutations(): List<List<T>> {
    val result = mutableListOf<List<T>>()
    val c = Array(this.size) {0}
    result.add(this.toList())

    val tempList = this.toMutableList()
    var i = 1

    while(i < this.size) {
        if(c[i] < i) {
            if(i % 2 == 0)
                tempList[0] = tempList[i].also { tempList[i] = tempList[0] }
            else
                tempList[c[i]] = tempList[i].also { tempList[i] = tempList[c[i]] }

            result.add(tempList.toList())
            c[i] += 1
            i = 1
        } else {
            c[i] = 0
            i += 1
        }
    }

    return result
}