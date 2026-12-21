
describe('SauceDemo Navigation and Form Tests', () => {

  it('Navigation 1 - Open shopping cart', () => {
    cy.visit('https://www.saucedemo.com')

    cy.get('#user-name').type('standard_user')
    cy.get('#password').type('secret_sauce')
    cy.get('#login-button').click()

    cy.get('.shopping_cart_link').click()

    cy.url().should('include', '/cart.html')
    cy.get('.title').should('have.text', 'Your Cart')
  })

  it('Navigation 2 - Visit inventory and cart pages', () => {
    cy.visit('https://www.saucedemo.com')

    cy.get('#user-name').type('standard_user')
    cy.get('#password').type('secret_sauce')
    cy.get('#login-button').click()

    cy.get('.title').should('have.text', 'Products')

    cy.get('.shopping_cart_link').click()

    cy.get('.title').should('have.text', 'Your Cart')
  })

  it('Form 1 - Fill checkout information and submit', () => {
    cy.visit('https://www.saucedemo.com')

    cy.get('#user-name').type('standard_user')
    cy.get('#password').type('secret_sauce')
    cy.get('#login-button').click()

    cy.get('#add-to-cart-sauce-labs-backpack').click()
    cy.get('.shopping_cart_link').click()
    cy.get('#checkout').click()

    cy.get('#first-name').type('Ali')
    cy.get('#last-name').type('Khan')
    cy.get('#postal-code').type('54000')

    cy.get('#continue').click()

    cy.get('.title').should('have.text', 'Checkout: Overview')
  })

})
