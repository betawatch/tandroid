// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
