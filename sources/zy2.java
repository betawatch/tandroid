// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class zy2 {
    public static final zy2 a;
    public static final /* synthetic */ zy2[] b;

    static {
        zy2 zy2Var = new zy2("COROUTINE_SUSPENDED", 0);
        a = zy2Var;
        b = new zy2[]{zy2Var, new zy2("UNDECIDED", 1), new zy2("RESUMED", 2)};
    }

    public static zy2 valueOf(String str) {
        return (zy2) Enum.valueOf(zy2.class, str);
    }

    public static zy2[] values() {
        return (zy2[]) b.clone();
    }
}
