public class LoadedDie extends Die
{
    public LoadedDie()
    {
        super();
    }

    @Override
    public void roll()
    {
        value = (int) (Math.random() * 5) + 2;
    }
}