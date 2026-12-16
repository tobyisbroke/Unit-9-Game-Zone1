public class TestLoadedDie
{
    public static void main(String[] args)
    {
        final int ROLLS = 1000;

        Die first = new Die();
        Die second = new Die();
        int firstWinsAgainstDie = 0;

        for (int i = 0; i < ROLLS; i++)
        {
            first.roll();
            second.roll();
            if (first.getValue() > second.getValue())
            {
                firstWinsAgainstDie++;
            }
        }

        Die regular = new Die();
        LoadedDie loaded = new LoadedDie();
        int regularWinsAgainstLoaded = 0;

        for (int i = 0; i < ROLLS; i++)
        {
            regular.roll();
            loaded.roll();
            if (regular.getValue() > loaded.getValue())
            {
                regularWinsAgainstLoaded++;
            }
        }

        System.out.println("Die vs. Die (" + ROLLS + " rolls)");
        System.out.println("First Die won " + firstWinsAgainstDie + " times");
        System.out.println();
        System.out.println("Die vs. LoadedDie (" + ROLLS + " rolls)");
        System.out.println("Die won " + regularWinsAgainstLoaded + " times");
    }
}