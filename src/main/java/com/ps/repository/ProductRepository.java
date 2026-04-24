package com.ps.repository;

import com.ps.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//Spring Data JPA automatically created @Repository internally for translation of SQL Exception.
public interface ProductRepository extends JpaRepository<Product,Long>
{
    List<Product> findByName(String name);
}


/*By extending JpaRepository, you get:
✅ CRUD Operations
save(product);       // insert/update
findById(id);       // fetch by ID
findAll();          // fetch all
deleteById(id);     // delete

✅ Pagination & Sorting
findAll(Pageable pageable);
findAll(Sort sort);

✅ Custom Query Support
You can add methods like:
List<Product> findByName(String name);

Spring automatically generates query using method name.
*/
