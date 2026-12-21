
describe('Cypress Task 2 - Assertions and Aliases', () => {

  beforeEach(() => {
    cy.visit('https://www.saucedemo.com')
  })

  it('Test 1 - Element should be visible', () => {
    cy.get('#user-name').should('be.visible')
  })

  it('Test 2 - Heading should have correct text', () => {
    cy.login()

    cy.get('.title').should('have.text', 'Products')
  })

  it('Test 3 - Element should have correct attribute', () => {
    cy.get('#user-name')
      .should('have.attr', 'placeholder', 'Username')
  })

  it('Test 4 - Negative assertion', () => {
    cy.get('.inventory_list').should('not.exist')
  })

  it('Test 5 - Use alias to interact with element', () => {
    cy.get('#user-name').as('usernameField')

    cy.get('@usernameField').type('standard_user')

    cy.get('#password').type('secret_sauce')
    cy.get('#login-button').click()

    cy.get('.title').should('have.text', 'Products')
  })

  it('Test 6 - Login using custom command', () => {
    cy.login()

    cy.get('.inventory_list').should('be.visible')
  })

})
