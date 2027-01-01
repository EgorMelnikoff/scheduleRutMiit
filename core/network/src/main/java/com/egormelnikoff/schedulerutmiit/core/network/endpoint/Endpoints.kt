package com.egormelnikoff.schedulerutmiit.core.network.endpoint

object Endpoints {
    //API GITHUB
    const val API_GITHUB = "https://api.github.com"
    const val APP_GITHUB_API_LATEST_RELEASE = "/repos/EgorMelnikoff/scheduleRutMiit/releases/latest"

    //API MIIT
    const val BASE_RUT_MIIT_URL = "https://rut-miit.ru"
    const val BASE_MIIT_URL = "https://www.miit.ru"
    private const val API = "/api"

    const val SCHEDULE_GROUP_V2 = "$API/timetable/{groupId}"
    const val SCHEDULE_PERSON_V2 = "$API/profTimetable/{personId}"

    const val GROUPS_V2 = "$API/timetableCatalog"
    const val PEOPLE_V2 = "$API/getPeopleByDeptAndName"
    const val PERSON_V2 = "$API/getPersonById/{personId}"

    const val NEWS_CATEGORIES_V2 = "$API/getAllCategories"
    const val NEWS_LIST_V2 = "$API/findArticleByName"
    const val NEWS_V2 = "$API/getArticle/{newsId}"

    const val PLANS_LIST_V2 = "$API/sveden/eduPrograms"
    const val PLAN_SEMESTERS_V2 = "$API/sveden/eduPlanItems/{planId}"
    const val PLAN_LECTURERS_V2 = "$API/sveden/eduPlanPeople/{planId}"

    const val DEPT_LIST_V2 = "$API/dept/getAllDepartments"
    const val DEPT_V2 = "$API/dept/getDepartment/{deptId}"
    const val DEPT_DETAIL_V2 = "$API/dept/getAboutDeptById/{deptId}"
    const val DEPT_EXPANDED_DETAIL_V2 = "$API/dept/getExpandedAboutDeptById/{deptId}"

    fun downloadUrl(
        isPerson: Boolean,
        apiId: Int,
        type: Int
    ): String {
        return if (isPerson) {
            "${BASE_MIIT_URL}/api/pdf-processor/profTimetable/${apiId}/pdf?type=${type}"
        } else {
            "${BASE_MIIT_URL}/api/pdf-processor/timetable/${apiId}/pdf?type=${type}"
        }
    }

    fun personImageUrl(personId: Int?, width: Int = 100) =
        "${BASE_MIIT_URL}/content/e$personId.jpg?id_fe=$personId&SWidth=$width"

    fun urlWithHost(url: String): String {
        return "$BASE_MIIT_URL$url"
    }

    fun imageUrlWithHost(url: String, width: Int): String {
        val fullUrl = if (url.startsWith("http")) url else urlWithHost(url)
        val separator = if (fullUrl.contains("?")) "&" else "?"

        return "$fullUrl${separator}SWidth=$width"
    }
}