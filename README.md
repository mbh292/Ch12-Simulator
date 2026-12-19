For the new Wolf class, my assumptions are the following:

Wolves are at the top of a three tier food chain, rabbits, foxes, wolves.
Wolves only eat live foxes in adjacent cells and ignore rabbits.
Ignoring rabbits stops wolves from competing with foxes.
Foxes and rabbits do not hunt wolves.
Wolves only die of old age, starvation, or overcrowding.
Each step lowers a wolf's food by 1.
Eating a live fox resets food to 28.
A wolf eats at most one fox per step.
Each wolf occupies one Location on the field.
If a wolf eats a fox, it moves into that fox's cell.
Otherwise, it moves to a random free adjacent cell.
If no prey or free cell is available, the wolf dies of overcrowding.
Compared to foxes, wolves mature slower, live longer, breed less often, and have smaller litters.
Newborn wolves start at age 0 with full food and are placed in free adjacent cells.

My changes to the code base are:

Moved common variables such as age and breedability to Animal.
Added deviances to the common variables within the new subclasses as methods.
Added a new Wolf subclass.