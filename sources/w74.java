// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class w74 {
    public static final v74 a = new v74();
    public static final v74 b;

    static {
        hy8 hy8Var = hy8.c;
        v74 v74Var = null;
        try {
            v74Var = (v74) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = v74Var;
    }
}
