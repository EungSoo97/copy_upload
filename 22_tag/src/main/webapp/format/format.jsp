<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<style type="text/css">
    .item {
        width: 5%;
    }


</style>
<body>
<h1>format jsp 영역~~</h1>

${a}
<hr>
<fmt:formatNumber value="${a}"></fmt:formatNumber>
<hr>
<fmt:formatNumber value="${a}" type="currency" currencySymbol="$"></fmt:formatNumber>
<hr>
<fmt:formatNumber value="${b}"/>
<hr>
<fmt:formatNumber value="${b}" type="percent"/>
<hr>
<fmt:formatNumber value="${b}" pattern="0.00000"/>
<hr>
<fmt:formatNumber value="${b}" pattern="#.#####"/>
<hr>
<fmt:formatNumber value="${b}" pattern="0,00.000"/>
<hr>
<fmt:formatNumber value="${b}" pattern="#,##.###"/>
<hr>
<fmt:formatNumber value="${c}" pattern="#,##.00"/>
<hr>
${d}
<hr>
<fmt:formatDate value="${d}"/>
<hr>
<fmt:formatDate value="${d}" type="date" dateStyle="short"/>
<hr>
<fmt:formatDate value="${d}" type="date" dateStyle="long"/>
<hr>
<fmt:formatDate value="${d}" type="time" timeStyle="short"/>
<hr>
<fmt:formatDate value="${d}" type="time" timeStyle="long"/>
<hr>
<fmt:formatDate value="${d}" type="both" dateStyle="short" timeStyle="long"/>
<hr>
<fmt:formatDate value="${d}" type="both" dateStyle="long" timeStyle="short"/>
<hr>
<fmt:formatDate value="${d}" pattern="yyyy-MM-dd / hh:mm"/>
<hr>

<c:forEach items="${snacks}" var="snack" varStatus="st">

    <div class="item-row" style="display: flex">
        <div class="item index">${st.count}</div>
        <div class="item name">${snack.name}</div>
        <div class="item price"><fmt:formatNumber value="${snack.price}" type="currency" /> </div>
        <div class="item date"><fmt:formatDate value="${snack.date}" pattern="yyyy-MM-dd"/></div>
    </div>
</c:forEach>

</body>
</html>
