package cl.uchile.dcc
package factory

import cl.uchile.dcc.item.Item


/**
 * defines interface for an item factory
 * necessary for weapons and potions
 */

trait ItemFactory {
  /** creates a new item */
  def makeItem(): Item

}
