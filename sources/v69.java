// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class v69 {
    public static final v69 a;
    public static final /* synthetic */ v69[] b;

    static {
        v69 v69Var = new v69("DEFAULT", 0);
        a = v69Var;
        b = new v69[]{v69Var, new v69("SIGNED", 1), new v69("FIXED", 2)};
    }

    public static v69 valueOf(String str) {
        return (v69) Enum.valueOf(v69.class, str);
    }

    public static v69[] values() {
        return (v69[]) b.clone();
    }
}
