package cl.uchile.dcc
package factory

import cl.uchile.dcc.characters.Character

/**
 * defines interface for a character factory
 */

trait CharacterFactory {
  /** creates a new character */
  def makeCharacter(): Character

}
