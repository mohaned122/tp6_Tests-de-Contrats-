package contracts

import org.springframework.cloud.contract.spec.Contract

Contract.make {
    description "returns customer by id"
    request {
        method GET()
        urlPath("/customers/1")
    }
    response {
        status 200
        headers {
            contentType(applicationJson())
        }
        body([
                id: "1", //L’identifiant du client
                name: "Nom", //Le nom du client
                country: "Pays" //Le pays du client
        ])
    }
}