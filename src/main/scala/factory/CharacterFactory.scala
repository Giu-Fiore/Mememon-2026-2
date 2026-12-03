package cl.uchile.dcc
package factory

import cl.uchile.dcc.characters.Character
import cl.uchile.dcc.characters.commoncharacters.{Archer,Knight,Thief}
import cl.uchile.dcc.characters.magiccharacters.{BlackMage, WhiteMage}

/**
 * defines interface for a character factory
 */

trait CharacterFactory {
  /** creates a new character */
  def makeCharacter(): Character
}

/** define a factory to create a knight */
class KnightFactory extends CharacterFactory {
  override def makeCharacter(): Character = new Knight()
}

/** define a factory to create an archer */
class ArcherFactory extends CharacterFactory {
  override def makeCharacter(): Character = new Archer()
}

/** define a factory to create thief */
class ThiefFactory extends CharacterFactory {
  override def makeCharacter(): Character = new Thief()
}

/** define a factory to create Black Mage*/
class BlackMageFactory extends CharacterFactory {
  override def makeCharacter(): Character = new BlackMage()
}

/** define a factory to create White Mage*/
class WhiteMageFactory extends CharacterFactory {
  override def makeCharacter(): Character = new WhiteMage()
}


