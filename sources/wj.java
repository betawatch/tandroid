// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wj {
    public static final wj a;
    public static final wj b;
    public static final /* synthetic */ wj[] c;

    static {
        wj wjVar = new wj("STARS", 0);
        a = wjVar;
        wj wjVar2 = new wj("TON", 1);
        b = wjVar2;
        c = new wj[]{wjVar, wjVar2};
    }

    public static wj valueOf(String str) {
        return (wj) Enum.valueOf(wj.class, str);
    }

    public static wj[] values() {
        return (wj[]) c.clone();
    }
}
