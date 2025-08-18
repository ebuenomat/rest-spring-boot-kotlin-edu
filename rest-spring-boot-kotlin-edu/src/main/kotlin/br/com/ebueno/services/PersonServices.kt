package br.com.ebueno.services

import br.com.ebueno.controller.PersonController
import br.com.ebueno.data.vo.v1.PersonVO
import br.com.ebueno.data.vo.v2.PersonVO as PersonVOV2
import br.com.ebueno.exceptions.ResourceNotFoundException
import br.com.ebueno.mapper.DozerMapper
import br.com.ebueno.mapper.custom.PersonMapper
import br.com.ebueno.model.Person
import br.com.ebueno.repository.PersonRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo
import org.springframework.stereotype.Repository
import org.springframework.stereotype.Service
import org.yaml.snakeyaml.internal.Logger
import java.util.concurrent.atomic.AtomicLong

@Service
class PersonServices {

    @Autowired
    private lateinit var repository: PersonRepository

    @Autowired
    private lateinit var mapper: PersonMapper

    private val logger = Logger.getLogger(PersonServices::class.java.name)

    fun findAll(): List<PersonVO> {
        logger.warn("Finding all people!")

        val persons = repository.findAll()
        return DozerMapper.parseListObjects(persons, PersonVO::class.java)
    }

    fun findById(id: Long): PersonVO {
        logger.warn("Finding one person")

        var person = repository.findById(id)
            .orElseThrow { ResourceNotFoundException("Record not found!") }
        val personVO: PersonVO = DozerMapper.parseObject(person, PersonVO::class.java)
        val withSelfRel = linkTo(PersonController::class.java).slash(personVO.key).withSelfRel()
        personVO.add(withSelfRel)
        return personVO
    }

    fun create(person: PersonVO) : PersonVO {
        logger.warn("Creating one person with name ${person.firstName}")
        var entity: Person = DozerMapper.parseObject(person, Person::class.java)
        return DozerMapper.parseObject(repository.save(entity), PersonVO::class.java)
    }

    fun createV2(person: PersonVOV2) : PersonVOV2 {
        logger.warn("Creating one person with name ${person.firstName}")
        var entity: Person = mapper.mapVOToEntity(person)
        return mapper.mapEntityToVO(repository.save(entity))
    }

    fun update(person: PersonVO) : PersonVO {
        logger.warn("Updating one person with id ${person.key}")
        val entity = repository.findById(person.key)
            .orElseThrow { ResourceNotFoundException("Record not found!") }
        entity.firstName = person.firstName
        entity.lastName = person.lastName
        entity.adress = person.adress
        entity.gender = person.gender

        return DozerMapper.parseObject(repository.save(entity), PersonVO::class.java)
    }

    fun delete(id: Long) {
        logger.warn("Deleting one person with id: $id!")
        val person = repository.findById(id)
            .orElseThrow { ResourceNotFoundException("Record not found!") }
        repository.delete(person)
    }
}