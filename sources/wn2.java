// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wn2 {
    public static final wn2 a;
    public static final /* synthetic */ wn2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    wn2 EF0;

    static {
        wn2 wn2Var = new wn2("UNKNOWN", 0);
        wn2 wn2Var2 = new wn2("ANDROID_FIREBASE", 1);
        a = wn2Var2;
        b = new wn2[]{wn2Var, wn2Var2};
    }

    public static wn2 valueOf(String str) {
        return (wn2) Enum.valueOf(wn2.class, str);
    }

    public static wn2[] values() {
        return (wn2[]) b.clone();
    }
}
