// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xra {
    public static final xra a;
    public static final xra b;
    public static final /* synthetic */ xra[] c;

    static {
        xra xraVar = new xra("CRASHLYTICS", 0);
        a = xraVar;
        xra xraVar2 = new xra("PERFORMANCE", 1);
        b = xraVar2;
        c = new xra[]{xraVar, xraVar2, new xra("MATT_SAYS_HI", 2)};
    }

    public static xra valueOf(String str) {
        return (xra) Enum.valueOf(xra.class, str);
    }

    public static xra[] values() {
        return (xra[]) c.clone();
    }
}
