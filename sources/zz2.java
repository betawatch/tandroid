// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zz2 {
    public static final zz2 a;
    public static final /* synthetic */ zz2[] b;

    static {
        zz2 zz2Var = new zz2("COROUTINE_SUSPENDED", 0);
        a = zz2Var;
        b = new zz2[]{zz2Var, new zz2("UNDECIDED", 1), new zz2("RESUMED", 2)};
    }

    public static zz2 valueOf(String str) {
        return (zz2) Enum.valueOf(zz2.class, str);
    }

    public static zz2[] values() {
        return (zz2[]) b.clone();
    }
}
