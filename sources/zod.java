// default package

/* loaded from: classes.dex */
public abstract class zod {
    public static final pod a = new pod();
    public static final pod b;

    static {
        pod podVar = null;
        try {
            podVar = (pod) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = podVar;
    }
}
