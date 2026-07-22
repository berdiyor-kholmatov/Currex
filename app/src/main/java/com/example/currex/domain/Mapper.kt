package com.example.currex.domain

interface Mapper <M, D> {
    fun domainToModel(domain: D): M
    fun modelToDomain(model: M): D
}