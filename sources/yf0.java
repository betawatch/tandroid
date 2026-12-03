// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yf0 {
    public static final yf0 a;
    public static final yf0 b;
    public static final yf0 c;
    public static final yf0 d;
    public static final /* synthetic */ yf0[] e;

    static {
        yf0 yf0Var = new yf0("AZTEC", 0);
        a = yf0Var;
        yf0 yf0Var2 = new yf0("CODABAR", 1);
        yf0 yf0Var3 = new yf0("CODE_39", 2);
        yf0 yf0Var4 = new yf0("CODE_93", 3);
        yf0 yf0Var5 = new yf0("CODE_128", 4);
        b = yf0Var5;
        yf0 yf0Var6 = new yf0("DATA_MATRIX", 5);
        yf0 yf0Var7 = new yf0("EAN_8", 6);
        yf0 yf0Var8 = new yf0("EAN_13", 7);
        yf0 yf0Var9 = new yf0("ITF", 8);
        yf0 yf0Var10 = new yf0("MAXICODE", 9);
        yf0 yf0Var11 = new yf0("PDF_417", 10);
        c = yf0Var11;
        yf0 yf0Var12 = new yf0("QR_CODE", 11);
        d = yf0Var12;
        e = new yf0[]{yf0Var, yf0Var2, yf0Var3, yf0Var4, yf0Var5, yf0Var6, yf0Var7, yf0Var8, yf0Var9, yf0Var10, yf0Var11, yf0Var12, new yf0("RSS_14", 12), new yf0("RSS_EXPANDED", 13), new yf0("UPC_A", 14), new yf0("UPC_E", 15), new yf0("UPC_EAN_EXTENSION", 16)};
    }

    public static yf0 valueOf(String str) {
        return (yf0) Enum.valueOf(yf0.class, str);
    }

    public static yf0[] values() {
        return (yf0[]) e.clone();
    }
}
