<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>OLX Clone - Оголошення</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <style>
        .product-card:hover {
            box-shadow: 0 4px 20px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body class="bg-gray-100 font-sans">

    <!-- Header -->
    <header class="bg-[#002f34] text-white py-4 sticky top-0 z-50">
        <div class="container mx-auto px-4 flex items-center justify-between">
            <a href="${pageContext.request.contextPath}/" class="text-3xl font-bold tracking-tighter">OLX</a>
            <div class="flex-grow mx-8 hidden md:block">
                <form action="${pageContext.request.contextPath}/" method="GET" class="relative">
                    <input type="text" name="search" placeholder="Що шукаєте?"
                           class="w-full py-3 px-4 rounded-md text-black focus:outline-none"
                           value="<c:out value='${param.search}'/>">
                    <button type="submit" class="absolute right-2 top-1/2 -translate-y-1/2 bg-[#002f34] text-white p-2 rounded-md hover:bg-teal-900 transition">
                        <i class="fas fa-search"></i>
                    </button>
                </form>
            </div>
            <div class="flex items-center space-x-6">
                <a href="#" class="hover:underline hidden sm:block"><i class="far fa-comment mr-1"></i> Повідомлення</a>
                <a href="#" class="hover:underline hidden sm:block"><i class="far fa-heart mr-1"></i> Обрані</a>
                <a href="#" class="hover:underline font-semibold">Ваш профіль</a>
                <a href="${pageContext.request.contextPath}/post-ad" class="bg-white text-[#002f34] px-4 py-2 rounded-md font-bold hover:bg-gray-200 transition">
                    Додати оголошення
                </a>
            </div>
        </div>
    </header>

    <!-- Main Content -->
    <main class="container mx-auto px-4 py-8">
        <h1 class="text-2xl font-bold mb-6 text-gray-800">VIP-оголошення</h1>

        <div class="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
            <c:forEach var="product" items="${products}">
                <div class="bg-white rounded-lg overflow-hidden product-card transition duration-300">
                    <a href="${pageContext.request.contextPath}/product?id=${product.id}">
                        <div class="h-48 overflow-hidden bg-gray-200">
                            <img src="<c:out value='${product.imageUrl}'/>" alt="<c:out value='${product.title}'/>" class="w-full h-full object-cover">
                        </div>
                        <div class="p-4">
                            <h3 class="text-lg font-medium text-gray-900 mb-1 truncate"><c:out value="${product.title}"/></h3>
                            <p class="text-sm text-gray-500 mb-2"><c:out value="${product.category}"/></p>
                            <p class="text-xl font-bold text-gray-900 mb-4">${fn:substringBefore(product.price, '.')} грн</p>
                            <div class="flex justify-between items-center text-xs text-gray-400">
                                <span><c:out value="${product.location}"/></span>
                                <span>Сьогодні</span>
                            </div>
                        </div>
                    </a>
                </div>
            </c:forEach>
        </div>
    </main>

    <footer class="bg-white border-t mt-12 py-8">
        <div class="container mx-auto px-4 text-center text-gray-600">
            <p>&copy; 2023 OLX Clone. Всі права захищені.</p>
        </div>
    </footer>

</body>
</html>
