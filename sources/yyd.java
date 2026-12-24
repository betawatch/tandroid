// default package

/* loaded from: classes.dex */
public abstract class yyd {
    public static final oyd a = new oyd();
    public static final oyd b;

    static {
        oyd oydVar = null;
        try {
            oydVar = (oyd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = oydVar;
    }
}
