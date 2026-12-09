// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yw9 {
    public static final yw9 a;
    public static final yw9 b;
    public static final /* synthetic */ yw9[] c;

    static {
        yw9 yw9Var = new yw9("FRONT", 0);
        a = yw9Var;
        yw9 yw9Var2 = new yw9("BACK", 1);
        b = yw9Var2;
        c = new yw9[]{yw9Var, yw9Var2};
    }

    public static yw9 valueOf(String str) {
        return (yw9) Enum.valueOf(yw9.class, str);
    }

    public static yw9[] values() {
        return (yw9[]) c.clone();
    }
}
