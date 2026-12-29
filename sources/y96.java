// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y96 {
    public static final y96 a;
    public static final y96 b;
    public static final y96 c;
    public static final y96 d;
    public static final y96 e;
    public static final /* synthetic */ y96[] f;

    static {
        y96 y96Var = new y96("DESTROYED", 0);
        a = y96Var;
        y96 y96Var2 = new y96("INITIALIZED", 1);
        b = y96Var2;
        y96 y96Var3 = new y96("CREATED", 2);
        c = y96Var3;
        y96 y96Var4 = new y96("STARTED", 3);
        d = y96Var4;
        y96 y96Var5 = new y96("RESUMED", 4);
        e = y96Var5;
        f = new y96[]{y96Var, y96Var2, y96Var3, y96Var4, y96Var5};
    }

    public static y96 valueOf(String str) {
        return (y96) Enum.valueOf(y96.class, str);
    }

    public static y96[] values() {
        return (y96[]) f.clone();
    }
}
