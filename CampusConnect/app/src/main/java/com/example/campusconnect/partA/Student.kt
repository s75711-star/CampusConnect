package com.example.campusconnect.partA

import android.os.Parcel
import android.os.Parcelable

data class Student(val name: String, val matric: String, val cgpa: Double) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readDouble()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(name)
        parcel.writeString(matric)
        parcel.writeDouble(cgpa)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Student> {
        override fun createFromParcel(parcel: Parcel): Student = Student(parcel)
        override fun newArray(size: Int): Array<Student?> = arrayOfNulls(size)
    }
}

data class StudentS(val name: String, val matric: String, val cgpa: Double) : java.io.Serializable

object StudentRepository {
    private val data = mapOf(
        1 to Student("Aina", "S12345", 3.65),
        2 to Student("Hakim", "S12346", 3.20)
    )
    fun find(id: Int): Student? = data[id]
}