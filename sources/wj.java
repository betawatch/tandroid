// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
