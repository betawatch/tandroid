// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xj {
    public static final xj a;
    public static final xj b;
    public static final /* synthetic */ xj[] c;

    static {
        xj xjVar = new xj("STARS", 0);
        a = xjVar;
        xj xjVar2 = new xj("TON", 1);
        b = xjVar2;
        c = new xj[]{xjVar, xjVar2};
    }

    public static xj valueOf(String str) {
        return (xj) Enum.valueOf(xj.class, str);
    }

    public static xj[] values() {
        return (xj[]) c.clone();
    }
}
