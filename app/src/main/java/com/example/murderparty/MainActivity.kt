<?xml version="1.0" encoding="utf-8"?>
<FrameLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <android.opengl.GLSurfaceView
        android:id="@+id/glSurfaceView"
        android:layout_width="match_parent"
        android:layout_height="match_parent" />

    <TextView
        android:id="@+id/hudText"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_margin="16dp"
        android:background="#88000000"
        android:padding="8dp"
        android:text="Роль: МИРНЫЙ | Взлом: 0%"
        android:textColor="#FFFFFF"
        android:textSize="16sp" />

    <Button
        android:id="@+id/btnForward"
        android:layout_width="76dp"
        android:layout_height="76dp"
        android:layout_gravity="bottom|start"
        android:layout_marginStart="96dp"
        android:layout_marginBottom="104dp"
        android:text="W" />

    <Button
        android:id="@+id/btnBack"
        android:layout_width="76dp"
        android:layout_height="76dp"
        android:layout_gravity="bottom|start"
        android:layout_marginStart="96dp"
        android:layout_marginBottom="20dp"
        android:text="S" />

    <Button
        android:id="@+id/btnLeft"
        android:layout_width="76dp"
        android:layout_height="76dp"
        android:layout_gravity="bottom|start"
        android:layout_marginStart="16dp"
        android:layout_marginBottom="62dp"
        android:text="A" />

    <Button
        android:id="@+id/btnRight"
        android:layout_width="76dp"
        android:layout_height="76dp"
        android:layout_gravity="bottom|start"
        android:layout_marginStart="176dp"
        android:layout_marginBottom="62dp"
        android:text="D" />

    <Button
        android:id="@+id/btnAction"
        android:layout_width="112dp"
        android:layout_height="112dp"
        android:layout_gravity="bottom|end"
        android:layout_marginEnd="28dp"
        android:layout_marginBottom="36dp"
        android:text="ДЕЙСТВИЕ" />
</FrameLayout>
