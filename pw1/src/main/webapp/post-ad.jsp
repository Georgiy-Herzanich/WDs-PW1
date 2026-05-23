<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Додати оголошення - OLX Clone</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 font-sans">

    <header class="bg-[#002f34] text-white py-4">
        <div class="container mx-auto px-4">
            <a href="${pageContext.request.contextPath}/" class="text-3xl font-bold tracking-tighter">OLX</a>
        </div>
    </header>

    <main class="container mx-auto px-4 py-8">
        <div class="max-w-3xl mx-auto">
            <h1 class="text-2xl font-bold mb-6 text-gray-800">Створити оголошення</h1>

            <form action="${pageContext.request.contextPath}/post-ad" method="POST" class="space-y-6">
                <div class="bg-white p-6 rounded-lg shadow-sm">
                    <h2 class="text-lg font-bold mb-4">Опишіть у подробицях</h2>

                    <div class="mb-4">
                        <label class="block text-sm font-medium text-gray-700 mb-1">Назва *</label>
                        <input type="text" name="title" required class="w-full border p-2 rounded-md focus:ring-2 focus:ring-[#002f34] focus:outline-none" placeholder="Наприклад, iPhone 12 Pro Max">
                    </div>

                    <div class="mb-4">
                        <label class="block text-sm font-medium text-gray-700 mb-1">Категорія *</label>
                        <select name="category" required class="w-full border p-2 rounded-md focus:ring-2 focus:ring-[#002f34] focus:outline-none">
                            <option value="Електроніка">Електроніка</option>
                            <option value="Спорт">Спорт</option>
                            <option value="Дім і сад">Дім і сад</option>
                            <option value="Мода">Мода</option>
                            <option value="Авто">Авто</option>
                            <option value="Нерухомість">Нерухомість</option>
                        </select>
                    </div>
                </div>

                <div class="bg-white p-6 rounded-lg shadow-sm">
                    <h2 class="text-lg font-bold mb-4">Фото та опис</h2>

                    <div class="mb-4">
                        <label class="block text-sm font-medium text-gray-700 mb-1">URL зображення</label>
                        <input type="url" name="imageUrl" class="w-full border p-2 rounded-md focus:ring-2 focus:ring-[#002f34] focus:outline-none" placeholder="https://example.com/image.jpg">
                    </div>

                    <div class="mb-4">
                        <label class="block text-sm font-medium text-gray-700 mb-1">Опис *</label>
                        <textarea name="description" required rows="6" class="w-full border p-2 rounded-md focus:ring-2 focus:ring-[#002f34] focus:outline-none" placeholder="Додайте опис товару..."></textarea>
                    </div>
                </div>

                <div class="bg-white p-6 rounded-lg shadow-sm">
                    <h2 class="text-lg font-bold mb-4">Ціна та місцезнаходження</h2>

                    <div class="mb-4">
                        <label class="block text-sm font-medium text-gray-700 mb-1">Ціна (грн) *</label>
                        <input type="number" name="price" required class="w-full border p-2 rounded-md focus:ring-2 focus:ring-[#002f34] focus:outline-none" placeholder="0">
                    </div>

                    <div class="mb-4">
                        <label class="block text-sm font-medium text-gray-700 mb-1">Місцезнаходження *</label>
                        <input type="text" name="location" required class="w-full border p-2 rounded-md focus:ring-2 focus:ring-[#002f34] focus:outline-none" placeholder="Київ, Печерський">
                    </div>
                </div>

                <div class="flex justify-end">
                    <button type="submit" class="bg-[#002f34] text-white px-8 py-3 rounded-md font-bold hover:bg-teal-900 transition">
                        Опублікувати
                    </button>
                </div>
            </form>
        </div>
    </main>

    <footer class="bg-white border-t mt-12 py-8">
        <div class="container mx-auto px-4 text-center text-gray-600">
            <p>&copy; 2023 OLX Clone. Всі права захищені.</p>
        </div>
    </footer>

</body>
</html>
