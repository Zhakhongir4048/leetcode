### Решение. 1 подход
1. **Сортировка массива (merge sort)**
    - Используется собственная реализация merge sort.
    - Сложность: `O(n log n)`.
    - С помощью рекурсивного метода mergeSort массив nums сортируется по возрастанию.
    - Это нужно, чтобы можно было применять технику «два указателя».
```
   mergeSort(nums, 0, nums.length - 1);
```
Пример:  
Вход: `[-1, 0, 1, 2, -1, -4]`  
После сортировки: `[-4, -1, -1, 0, 1, 2]`

---

2. **Цикл по первому числу**
```
for (int i = 0; i < nums.length; i++) {
		if (i > 0 && nums[i] == nums[i - 1]) continue;
}	
```

- Фиксируем первый элемент тройки nums[i].
- Если это число уже встречалось (например, два подряд одинаковых), пропускаем его, чтобы избежать дубликатов.

  Пример:
  Сначала i=0 → nums[i] = -4.
  Потом i=1 → nums[i] = -1.
  Если ещё раз встретится -1, пропустим.

---

3. **Два указателя (поиск пары)**
```
int j = i + 1; // левый указатель
int k = nums.length - 1; // правый указатель
```

- j идёт слева направо (сразу после i).
- k идёт справа налево (с конца массива).

---

4. **Подсчёт суммы**
```
while (j < k) {
    int total = nums[i] + nums[j] + nums[k];
```

- Считаем сумму трёх чисел.
- Есть три случая:
- total > 0 → сумма слишком большая, нужно меньше → k--.
- total < 0 → сумма слишком маленькая, нужно больше → j++.
- total == 0 → нашли тройку.

---

5. **Нашли тройку**
```
else {
	res.add(Arrays.asList(nums[i], nums[j], nums[k]));
	j++; k--;
	while (j < k && nums[j] == nums[j - 1]) j++;
	while (j < k && nums[k] == nums[k + 1]) k--;
}
```

- Добавляем тройку в результат.
- Двигаем j вправо.
- Двигаем k влево.
    - Если следующий элемент такой же, пропускаем его, чтобы тройка не повторилась.
---

# Пример работы

Входные данные:
```
nums = [-1, 0, 1, 2, -1, -4]
```

После сортировки (merge sort):
```
nums = [-4, -1, -1, 0, 1, 2]
```

---

## Шаги алгоритма

### Шаг 1: i = 0 → nums[i] = -4
- j = 1 → -1, k = 5 → 2
- Сумма = -4 + -1 + 2 = -3 → меньше 0 → j++
- j = 2 → -1, k = 5 → 2
- Сумма = -3 → j++
- j = 3 → 0, k = 5 → 2
- Сумма = -2 → j++
- j = 4 → 1, k = 5 → 2
- Сумма = -1 → j++
- j = 5 → стоп  
  **Решений нет.**

---

### Шаг 2: i = 1 → nums[i] = -1
- j = 2 → -1, k = 5 → 2
- Сумма = -1 + -1 + 2 = 0 ✅  
  → нашли тройку **[-1, -1, 2]**
- j двигаем вправо → j = 3 → 0

- j = 3 → 0, k = 5 → 2
- Сумма = -1 + 0 + 2 = 1 → слишком большая → k--

- j = 3 → 0, k = 4 → 1
- Сумма = -1 + 0 + 1 = 0 ✅  
  → нашли тройку **[-1, 0, 1]**

---

### Шаг 3: i = 2 → nums[i] = -1
- Дубликат (nums[2] == nums[1]) → пропускаем.

---

### Шаг 4: i = 3 → nums[i] = 0
- j = 4 → 1, k = 5 → 2
- Сумма = 0 + 1 + 2 = 3 → слишком большая → k--
- j = 4, k = 4 → стоп  
  **Решений нет.**

---

### Шаги i=4 и i=5
- Недостаточно чисел справа → ничего не находим.

---

## Итоговый результат
```
[[-1, -1, 2], [-1, 0, 1]]
```

---

## Сложность
- Сортировка: `O(n log n)`
- Поиск троек: `O(n^2)`
- Общая: **`O(n^2)`**
- Память: `O(n)` (для рабочей области merge sort).

### Решение
## Java
```
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        mergeSort(nums, 0, nums.length - 1);

        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int j = i + 1, k = nums.length - 1;

            while (j < k) {
                int total = nums[i] + nums[j] + nums[k];
                if (total > 0) {
                    k--;
                } else if (total < 0) {
                    j++;
                } else {
                    res.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++; k--;
                    while (j < k && nums[j] == nums[j - 1]) j++;
                    while (j < k && nums[k] == nums[k + 1]) k--;
                }
            }
        }
        return res;
    }

    private void mergeSort(int[] arr, int left, int right) {
        if (left >= right) return;
        int mid = (left + right) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    private void merge(int[] arr, int left, int mid, int right) {
        int[] tmp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            tmp[k++] = (arr[i] < arr[j]) ? arr[i++] : arr[j++];
        }
        while (i <= mid) tmp[k++] = arr[i++];
        while (j <= right) tmp[k++] = arr[j++];

        for (int t = 0; t < tmp.length; t++) {
            arr[left + t] = tmp[t];
        }
    }
}
```

## Kotlin
```
class Solution {
    fun threeSum(nums: IntArray): List<List<Int>> {
        val res = mutableListOf<List<Int>>()
        mergeSort(nums, 0, nums.lastIndex)

        for (i in nums.indices) {
            if (i > 0 && nums[i] == nums[i - 1]) continue

            var j = i + 1
            var k = nums.lastIndex

            while (j < k) {
                val total = nums[i] + nums[j] + nums[k]
                when {
                    total > 0 -> k--
                    total < 0 -> j++
                    else -> {
                        res.add(listOf(nums[i], nums[j], nums[k]))
                        j++
                        k--
                        while (j < k && nums[j] == nums[j - 1]) j++
                        while (j < k && nums[k] == nums[k + 1]) k--
                    }
                }
            }
        }
        return res
    }

    private fun mergeSort(arr: IntArray, left: Int, right: Int) {
        if (left >= right) return
        val mid = (left + right) / 2
        mergeSort(arr, left, mid)
        mergeSort(arr, mid + 1, right)
        merge(arr, left, mid, right)
    }

    private fun merge(arr: IntArray, left: Int, mid: Int, right: Int) {
        val tmp = IntArray(right - left + 1)
        var i = left
        var j = mid + 1
        var k = 0

        while (i <= mid && j <= right) {
            tmp[k++] = if (arr[i] < arr[j]) arr[i++] else arr[j++]
        }
        while (i <= mid) tmp[k++] = arr[i++]
        while (j <= right) tmp[k++] = arr[j++]

        for (t in tmp.indices) {
            arr[left + t] = tmp[t]
        }
    }
}
```
