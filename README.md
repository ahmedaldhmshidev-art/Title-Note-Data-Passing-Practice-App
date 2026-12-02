# SmartNote

<div dir="rtl">

تطبيق <span dir="ltr">Android</span> تعليمي يهدف إلى فهم **تمرير البيانات والتنقل بين الشاشات (<span dir="ltr">Fragments</span>)** باستخدام أدوات تطوير <span dir="ltr">Android</span> الحديثة، وذلك من خلال تطبيق عملي مبسط لإدارة الملاحظات.

---

## نظرة عامة

يركز مشروع <span dir="ltr">**SmartNote**</span> على الجانب العملي لكيفية تبادل البيانات والتفاعل بين الشاشات المختلفة دون تعقيد التخزين الدائم، مما يجعله نموذجا واضحا لفهم بنية التنقل وأنماط الاتصال بين <span dir="ltr">Fragments</span> و<span dir="ltr">Dialogs</span>.

---

## آلية عمل التطبيق

### 1. الشاشة الرئيسية (<span dir="ltr">Home Screen</span>)
- شريط علوي (<span dir="ltr">Toolbar</span>) يعرض رسالة ترحيبية.
- زر مخصص للانتقال إلى شاشة إدارة وعرض الملاحظات.

### 2. شاشة عرض الملاحظات (<span dir="ltr">Notes Screen</span>)
- قائمة <span dir="ltr">RecyclerView</span> لعرض **عناوين الملاحظات** بشكل منظم.
- **إضافة ملاحظة:** عبر زر الإجراء العائم (<span dir="ltr">Floating Action Button</span>) لفتح نافذة منبثقة (<span dir="ltr">Dialog</span>) وإرسال الملاحظة الجديدة.
- **تعديل ملاحظة:** عند الضغط العادي على أي عنصر في القائمة، تُفتح نافذة التعديل (<span dir="ltr">Dialog</span>) لتحديث العنوان.
- **حذف ملاحظة:** عند الضغط المطول (<span dir="ltr">Long Click</span>) على أي عنصر، يتم حذفه من القائمة مباشرة.

---

## المفاهيم والتقنيات المطبقة

| المفهوم / الأداة | الدور في المشروع |
| :--- | :--- |
| <span dir="ltr">**Navigation Component & NavHost**</span> | إدارة مسارات التنقل بين الشاشات (<span dir="ltr">Fragments</span>) بشكل مركزي. |
| <span dir="ltr">**Fragment Result API & Listener**</span> | إرسال واستقبال البيانات بين <span dir="ltr">Dialogs</span> و<span dir="ltr">Fragments</span> بطريقة آمنة ومفصولة. |
| <span dir="ltr">**Lambda Expressions**</span> | تمرير الأحداث (<span dir="ltr">Callbacks</span>) عند النقر أو النقر المطول من <span dir="ltr">Adapter</span> إلى <span dir="ltr">Fragment</span>. |
| <span dir="ltr">**RecyclerView & Adapter**</span> | عرض قائمة الملاحظات بكفاءة وتحديث العناصر ديناميكيا. |
| <span dir="ltr">**Dialogs**</span> | توفير واجهات تفاعلية لإدخال وتعديل الملاحظات. |

---

## الهدف من المشروع

التركيز المباشر على **استيعاب آليات تمرير البيانات والتواصل بين <span dir="ltr">Fragments</span>** بأكثر من أسلوب (<span dir="ltr">Fragment Result API</span> و<span dir="ltr">Lambda Callbacks</span>)، بدلا من بناء تطبيق متكامل يعتمد على قواعد البيانات أو الشبكات.

---

## ملاحظات وحالة المشروع

- **التخزين:** التطبيق يعمل في الذاكرة المؤقتة (<span dir="ltr">In-Memory</span>) ولا يستخدم قاعدة بيانات محلية أو اتصالا بالإنترنت.
- **الحالة:** مكتمل كمشروع تدريبي ضمن مسار تعلم تطوير تطبيقات <span dir="ltr">Android</span>.

</div>

---

<div dir="ltr">

## Overview

**SmartNote** is an educational Android application built to master **navigation and data passing between Fragments** using modern Android development components through a clean note-taking workflow.

---

## Application Flow

### 1. Home Screen
- A `Toolbar` displaying a welcome message.
- A navigation button to transition to the notes list screen.

### 2. Notes Screen
- A `RecyclerView` displaying **note titles**.
- **Add Note:** Tap the `FloatingActionButton` to open a `Dialog` and pass the newly created note back.
- **Edit Note:** Tap any note item to open an edit `Dialog` and update its title.
- **Delete Note:** Long-press any note item to remove it from the list.

---

## Key Concepts & Technologies

| Concept / Component | Role in Project |
| :--- | :--- |
| **Navigation Component & NavHost** | Centralized navigation management between Fragments. |
| **Fragment Result API & Listener** | Lifecycle-aware data passing between Dialogs and Fragments. |
| **Lambda Expressions** | Clean click and long-click event callbacks from `RecyclerView.Adapter` to the Fragment. |
| **RecyclerView & Adapter** | Efficient list rendering and dynamic item updates (Add, Edit, Delete). |
| **Dialogs** | Interactive modal prompts for creating and editing notes. |

---

## Project Goal

The primary focus is **understanding inter-Fragment communication patterns** (comparing `Fragment Result API` and `Lambda Expressions`) rather than building a full-scale production app.

---

## Notes & Status

- **Persistence:** Data is managed in-memory only (no local database or network layer).
- **Status:** Completed practice project as part of an Android development learning journey.

</div>
