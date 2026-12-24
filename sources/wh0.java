// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wh0 {
    public static final wh0 a;
    public static final wh0 b;
    public static final wh0 c;
    public static final wh0 d;
    public static final /* synthetic */ wh0[] e;

    static {
        wh0 wh0Var = new wh0("AZTEC", 0);
        a = wh0Var;
        wh0 wh0Var2 = new wh0("CODABAR", 1);
        wh0 wh0Var3 = new wh0("CODE_39", 2);
        wh0 wh0Var4 = new wh0("CODE_93", 3);
        wh0 wh0Var5 = new wh0("CODE_128", 4);
        b = wh0Var5;
        wh0 wh0Var6 = new wh0("DATA_MATRIX", 5);
        wh0 wh0Var7 = new wh0("EAN_8", 6);
        wh0 wh0Var8 = new wh0("EAN_13", 7);
        wh0 wh0Var9 = new wh0("ITF", 8);
        wh0 wh0Var10 = new wh0("MAXICODE", 9);
        wh0 wh0Var11 = new wh0("PDF_417", 10);
        c = wh0Var11;
        wh0 wh0Var12 = new wh0("QR_CODE", 11);
        d = wh0Var12;
        e = new wh0[]{wh0Var, wh0Var2, wh0Var3, wh0Var4, wh0Var5, wh0Var6, wh0Var7, wh0Var8, wh0Var9, wh0Var10, wh0Var11, wh0Var12, new wh0("RSS_14", 12), new wh0("RSS_EXPANDED", 13), new wh0("UPC_A", 14), new wh0("UPC_E", 15), new wh0("UPC_EAN_EXTENSION", 16)};
    }

    public static wh0 valueOf(String str) {
        return (wh0) Enum.valueOf(wh0.class, str);
    }

    public static wh0[] values() {
        return (wh0[]) e.clone();
    }
}
