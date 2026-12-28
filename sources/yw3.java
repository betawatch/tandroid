// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yw3 {
    public static final yw3 a;
    public static final yw3 b;
    public static final yw3 c;
    public static final /* synthetic */ yw3[] d;

    static {
        yw3 yw3Var = new yw3("NONE", 0);
        a = yw3Var;
        yw3 yw3Var2 = new yw3("VERTICAL", 1);
        b = yw3Var2;
        yw3 yw3Var3 = new yw3("FULL", 2);
        c = yw3Var3;
        d = new yw3[]{yw3Var, yw3Var2, yw3Var3};
    }

    public static yw3 valueOf(String str) {
        return (yw3) Enum.valueOf(yw3.class, str);
    }

    public static yw3[] values() {
        return (yw3[]) d.clone();
    }
}
