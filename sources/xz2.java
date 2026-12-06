// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xz2 {
    public static final xz2 a;
    public static final /* synthetic */ xz2[] b;

    static {
        xz2 xz2Var = new xz2("COROUTINE_SUSPENDED", 0);
        a = xz2Var;
        b = new xz2[]{xz2Var, new xz2("UNDECIDED", 1), new xz2("RESUMED", 2)};
    }

    public static xz2 valueOf(String str) {
        return (xz2) Enum.valueOf(xz2.class, str);
    }

    public static xz2[] values() {
        return (xz2[]) b.clone();
    }
}
