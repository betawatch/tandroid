// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y16 {
    public static final y16 a;
    public static final y16 b;
    public static final y16 c;
    public static final y16 d;
    public static final /* synthetic */ y16[] e;

    static {
        y16 y16Var = new y16("STATE_FULLY_HIDDEN", 0);
        a = y16Var;
        y16 y16Var2 = new y16("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = y16Var2;
        y16 y16Var3 = new y16("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = y16Var3;
        y16 y16Var4 = new y16("STATE_FULLY_VISIBLE", 3);
        d = y16Var4;
        e = new y16[]{y16Var, y16Var2, y16Var3, y16Var4};
    }

    public static y16 valueOf(String str) {
        return (y16) Enum.valueOf(y16.class, str);
    }

    public static y16[] values() {
        return (y16[]) e.clone();
    }
}
