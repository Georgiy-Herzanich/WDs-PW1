<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><c:out value="${product.title}"/> - OLX Clone</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body class="bg-gray-100 font-sans">

    <!-- Header -->
    <header class="bg-[#002f34] text-white py-4 sticky top-0 z-50">
        <div class="container mx-auto px-4 flex items-center justify-between">
            <a href="${pageContext.request.contextPath}/" class="text-3xl font-bold tracking-tighter">OLX</a>
            <div class="flex items-center space-x-6">
                <a href="${pageContext.request.contextPath}/post-ad" class="bg-white text-[#002f34] px-4 py-2 rounded-md font-bold hover:bg-gray-200 transition">
                    Додати оголошення
                </a>
            </div>
        </div>
    </header>

    <main class="container mx-auto px-4 py-8">
        <c:choose>
            <c:when test="${not empty product}">
                <div class="flex flex-col lg:flex-row gap-8">
                    <!-- Image and Description -->
                    <div class="lg:w-2/3">
                        <div class="bg-white p-4 rounded-lg shadow-sm mb-6">
                            <img src="<c:out value='${product.imageUrl}'/>" alt="<c:out value='${product.title}'/>" class="w-full h-auto max-h-[600px] object-contain rounded-lg">
                        </div>

                        <div class="bg-white p-6 rounded-lg shadow-sm">
                            <span class="text-xs text-gray-400 uppercase tracking-wider">Опубліковано сьогодні</span>
                            <h1 class="text-3xl font-bold text-gray-900 mt-2 mb-4"><c:out value="${product.title}"/></h1>
                            <div class="text-2xl font-bold text-gray-900 mb-6">${fn:substringBefore(product.price, '.')} грн</div>

                            <h2 class="text-xl font-bold text-gray-900 mb-3 border-b pb-2 uppercase text-sm">Опис</h2>
                            <div class="text-gray-700 whitespace-pre-line"><c:out value="${product.description}"/></div>
                        </div>
                    </div>

                    <!-- Seller Info -->
                    <div class="lg:w-1/3">
                        <div class="bg-white p-6 rounded-lg shadow-sm mb-6">
                            <h2 class="text-lg font-bold text-gray-900 mb-4">Користувач</h2>
                            <div class="flex items-center mb-6">
                                <div class="w-12 h-12 bg-gray-200 rounded-full flex items-center justify-center text-gray-500 mr-4">
                                    <i class="fas fa-user text-2xl"></i>
                                </div>
                                <div>
                                    <div class="font-bold">Олександр</div>
                                    <div class="text-sm text-gray-500">На OLX з жовтня 2020</div>
                                </div>
                            </div>
                            <button class="w-full bg-[#002f34] text-white py-3 rounded-md font-bold mb-3 hover:bg-teal-900 transition">
                                Повідомлення
                            </button>
                            <button class="w-full border-2 border-[#002f34] text-[#002f34] py-3 rounded-md font-bold hover:bg-gray-50 transition">
                                Показати телефон
                            </button>
                        </div>

                        <div class="bg-white p-6 rounded-lg shadow-sm">
                            <h2 class="text-lg font-bold text-gray-900 mb-4">Місцезнаходження</h2>
                            <div class="flex items-center text-gray-700">
                                <i class="fas fa-map-marker-alt mr-2 text-gray-400"></i>
                                <span><c:out value="${product.location}"/></span>
                            </div>
                        </div>
                    </div>
                </div>
            </c:when>
            <c:otherwise>
                <div class="text-center py-20">
                    <h1 class="text-2xl font-bold">Оголошення не знайдено</h1>
                    <a href="${pageContext.request.contextPath}/" class="text-teal-600 hover:underline mt-4 inline-block">Повернутися на головну</a>
                </div>
            </c:otherwise>
        </c:choose>
    </main>

    <footer class="bg-white border-t mt-12 py-8">
        <div class="container mx-auto px-4 text-center text-gray-600">
            <p>&copy; 2023 OLX Clone. Всі права захищені.</p>
        </div>
    </footer>

</body>
</html>
