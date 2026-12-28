// default package

/* loaded from: classes.dex */
public abstract class zhg {
    public static final phg a = new phg();
    public static final phg b;

    static {
        phg phgVar = null;
        try {
            phgVar = (phg) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = phgVar;
    }
}
