package createUtilitywithstaticandnonsttaic;

public class IStringUtilImpl implements IstringUtill{
    @Override
    public String stringtoUpperCase(String s) {
        return s.toUpperCase();
    }

    @Override
    public String stringtoLowerCase(String n) {
        return n.toLowerCase();
    }
}
