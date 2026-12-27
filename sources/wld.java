// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wld {
    public static final wld a;
    public static final wld b;
    public static final wld c;
    public static final /* synthetic */ wld[] d;

    static {
        wld wldVar = new wld("LEFT", 0);
        a = wldVar;
        wld wldVar2 = new wld("CENTER", 1);
        b = wldVar2;
        wld wldVar3 = new wld("RIGHT", 2);
        c = wldVar3;
        d = new wld[]{wldVar, wldVar2, wldVar3};
    }

    public static wld valueOf(String str) {
        return (wld) Enum.valueOf(wld.class, str);
    }

    public static wld[] values() {
        return (wld[]) d.clone();
    }
}
