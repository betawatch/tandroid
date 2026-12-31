// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xk {
    public static final xk a;
    public static final xk b;
    public static final /* synthetic */ xk[] c;

    static {
        xk xkVar = new xk("STARS", 0);
        a = xkVar;
        xk xkVar2 = new xk("TON", 1);
        b = xkVar2;
        c = new xk[]{xkVar, xkVar2};
    }

    public static xk valueOf(String str) {
        return (xk) Enum.valueOf(xk.class, str);
    }

    public static xk[] values() {
        return (xk[]) c.clone();
    }
}
