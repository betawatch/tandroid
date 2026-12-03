// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class w19 {
    public static final w19 a;
    public static final /* synthetic */ w19[] b;

    static {
        w19 w19Var = new w19("DEFAULT", 0);
        a = w19Var;
        b = new w19[]{w19Var, new w19("SIGNED", 1), new w19("FIXED", 2)};
    }

    public static w19 valueOf(String str) {
        return (w19) Enum.valueOf(w19.class, str);
    }

    public static w19[] values() {
        return (w19[]) b.clone();
    }
}
