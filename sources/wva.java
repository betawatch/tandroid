// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wva {
    public static final wva a;
    public static final wva b;
    public static final /* synthetic */ wva[] c;

    static {
        wva wvaVar = new wva("DEFAULT", 0);
        a = wvaVar;
        wva wvaVar2 = new wva("RECORDING", 1);
        b = wvaVar2;
        c = new wva[]{wvaVar, wvaVar2};
    }

    public static wva valueOf(String str) {
        return (wva) Enum.valueOf(wva.class, str);
    }

    public static wva[] values() {
        return (wva[]) c.clone();
    }
}
