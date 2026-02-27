describe('Pruebas en SauceDemo', () => {
    it('Debe loguearse y agregar 4 artículos al carrito', () => {
        cy.visit('https://www.saucedemo.com/')

        // Login
        cy.get('#user-name').type('standard_user')
        cy.get('#password').type('secret_sauce')
        cy.get('#login-button').click()

        // Validar URL de inventario
        cy.url().should('include', '/inventory.html')

        // Seleccionar y agregar 4 artículos
        cy.get('.inventory_item').each(($el, index) => {
            if (index < 4) {
                const name = $el.find('.inventory_item_name').text()
                const price = $el.find('.inventory_item_price').text()

                // Agregar al carrito
                cy.wrap($el).find('button').click()

                // Log en la consola del navegador/Cypress
                cy.log(`Agregado: ${name} - ${price}`)
                console.log(`Producto ${index + 1}: ${name} (${price})`)
            }
        })

        // Validar que el badge del carrito diga 4
        cy.get('.shopping_cart_badge').should('have.text', '4').then(($badge) => {
            console.log('Validación exitosa: ' + $badge.text() + ' artículos en total.')
        })
    })
})
