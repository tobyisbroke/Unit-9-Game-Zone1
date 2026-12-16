public class Die
{
    protected int value;
    private static final int HIGHEST_DIE_VALUE = 6;

    public Die()
    {
        roll();
    }

    public void roll()
    {
        value = (int) (Math.random() * HIGHEST_DIE_VALUE) + 1;
    }

    public int getValue()
    {
        return value;
    }
}