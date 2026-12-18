// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vg0 {
    public static final vg0 a;
    public static final vg0 b;
    public static final vg0 c;
    public static final vg0 d;
    public static final /* synthetic */ vg0[] e;

    static {
        vg0 vg0Var = new vg0("AZTEC", 0);
        a = vg0Var;
        vg0 vg0Var2 = new vg0("CODABAR", 1);
        vg0 vg0Var3 = new vg0("CODE_39", 2);
        vg0 vg0Var4 = new vg0("CODE_93", 3);
        vg0 vg0Var5 = new vg0("CODE_128", 4);
        b = vg0Var5;
        vg0 vg0Var6 = new vg0("DATA_MATRIX", 5);
        vg0 vg0Var7 = new vg0("EAN_8", 6);
        vg0 vg0Var8 = new vg0("EAN_13", 7);
        vg0 vg0Var9 = new vg0("ITF", 8);
        vg0 vg0Var10 = new vg0("MAXICODE", 9);
        vg0 vg0Var11 = new vg0("PDF_417", 10);
        c = vg0Var11;
        vg0 vg0Var12 = new vg0("QR_CODE", 11);
        d = vg0Var12;
        e = new vg0[]{vg0Var, vg0Var2, vg0Var3, vg0Var4, vg0Var5, vg0Var6, vg0Var7, vg0Var8, vg0Var9, vg0Var10, vg0Var11, vg0Var12, new vg0("RSS_14", 12), new vg0("RSS_EXPANDED", 13), new vg0("UPC_A", 14), new vg0("UPC_E", 15), new vg0("UPC_EAN_EXTENSION", 16)};
    }

    public static vg0 valueOf(String str) {
        return (vg0) Enum.valueOf(vg0.class, str);
    }

    public static vg0[] values() {
        return (vg0[]) e.clone();
    }
}
