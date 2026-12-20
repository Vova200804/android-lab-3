# Лабораторная работа № 3. Начало работы с Jetpack Compose

Солдатов Владимир Сергеевич

В проекте пять приложений. В каждом модуле экран собран из функций `@Composable`, а для просмотра в Android Studio есть функция с аннотацией `@Preview`. Текст хранится в `res/values/strings.xml`.

## Happy Birthday

На открытке поздравление для Сэма и подпись «From Vladimir». В `GreetingImage` контейнер `Box` накладывает текст на изображение фейерверка. Режим `ContentScale.Crop` заполняет открытку с сохранением пропорций, а `alpha = 0.5f` делает фон светлее. Вокруг открытки и внутри неё оставлено по 8 dp.

В `GreetingText` поздравление выровнено по центру. Размер шрифта составляет 100 sp, высота строки — 116 sp. Подпись размером 36 sp выровнена по правому краю с отступом 16 dp.

<img src="images/happybirthday.png" width="250" alt="Открытка Happy Birthday Sam с подписью From Vladimir на фоне фейерверка">

## Compose Article

Иллюстрация занимает всю ширину статьи. Под ней расположены заголовок размером 24 sp и два абзаца с выравниванием по ширине. Боковые отступы составляют 16 dp. Если весь текст не помещается на экране, статью можно прокрутить.

<img src="images/composearticle.png" width="250" alt="Статья Jetpack Compose tutorial с иллюстрацией и двумя абзацами">

## Task Manager

Зелёный круг с галочкой и две строки текста собраны в `Column`. Группа расположена по центру экрана. У жирного заголовка «All tasks completed» отступы 24 dp сверху и 8 dp снизу. Размер подписи «Nice work!» составляет 16 sp.

<img src="images/taskmanager.png" width="250" alt="Галочка и сообщение о выполнении всех задач">

## Compose Quadrant

Две строки `Row` делят экран по высоте. В каждой строке две области одинаковой ширины. Равные доли задаёт `Modifier.weight(1f)`. В каждой области по центру расположены жирный заголовок и описание одного компонента Compose. От границ области до текста и от заголовка до описания оставлено по 16 dp.

<img src="images/composequadrant.png" width="250" alt="Четыре области с описаниями Text, Image, Row и Column">

## My Information

В центре визитки расположены векторная иллюстрация, ФИО и выделенное жирным шрифтом направление разработки. Внизу три строки со значками. В них указаны язык Kotlin, [профиль @Vova200804](https://github.com/Vova200804) и библиотека Jetpack Compose. Нажатие на имя пользователя открывает его страницу на GitHub.

<img src="images/myinformation.png" width="250" alt="Визитка Владимира Солдатова с указанием языка, библиотеки и профиля GitHub">

## Ресурсы

Для основного экрана в `fireworks.xml` нарисован векторный фейерверк по образцу на рисунке 2.32. По [ссылке из методички](https://drive.google.com/file/d/1kBYKnNL7aUch3JbD0FiIXSkf7ibQhmKg/view?usp=sharing) доступен другой фон со звёздами. Он сохранён в `drawable-nodpi/androidparty.png` и показан во втором предпросмотре `AndroidPartyPreview`.

Исходный PNG открытки есть в проекте [Happy Birthday](https://github.com/google-developer-training/basic-android-kotlin-compose-birthday-card-app), а иллюстрации статьи и экрана выполненных задач — в [Practice Problems](https://github.com/google-developer-training/basic-android-kotlin-compose-training-practice-problems). В соответствующих модулях в `src/main/assets/licenses` указаны источники и приложена лицензия Apache 2.0. Значок для визитки описан в `profile_mark.xml`.

## Проверка

Для всех пяти модулей проверены XML-файлы, соответствие пакетов настройкам Gradle и ссылки на строки и изображения из Kotlin. Все три исходных PNG совпадают с файлами по ссылкам из методички.

Все пять приложений собраны в режиме debug. На снимках показаны окна приложений в Robolectric на Android 14 при ширине экрана 411 dp.

## Запуск

Откройте корневую папку проекта в Android Studio и выберите модуль `happybirthday`, `composearticle`, `taskmanager`, `composequadrant` или `myinformation`. Минимальная версия Android — 7.0 (API 24).
