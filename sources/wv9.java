// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wv9 {
    public static final wv9 a;
    public static final wv9 b;
    public static final wv9 c;
    public static final wv9 d;
    public static final wv9 e;
    public static final wv9 f;
    public static final /* synthetic */ wv9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    wv9 EF0;

    static {
        wv9 wv9Var = new wv9("OTHER", 0);
        wv9 wv9Var2 = new wv9("ORIENTATION", 1);
        wv9 wv9Var3 = new wv9("BYTE_SEGMENTS", 2);
        a = wv9Var3;
        wv9 wv9Var4 = new wv9("ERROR_CORRECTION_LEVEL", 3);
        b = wv9Var4;
        wv9 wv9Var5 = new wv9("ERRORS_CORRECTED", 4);
        c = wv9Var5;
        wv9 wv9Var6 = new wv9("ERASURES_CORRECTED", 5);
        wv9 wv9Var7 = new wv9("ISSUE_NUMBER", 6);
        wv9 wv9Var8 = new wv9("SUGGESTED_PRICE", 7);
        wv9 wv9Var9 = new wv9("POSSIBLE_COUNTRY", 8);
        wv9 wv9Var10 = new wv9("UPC_EAN_EXTENSION", 9);
        wv9 wv9Var11 = new wv9("PDF417_EXTRA_METADATA", 10);
        wv9 wv9Var12 = new wv9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = wv9Var12;
        wv9 wv9Var13 = new wv9("STRUCTURED_APPEND_PARITY", 12);
        e = wv9Var13;
        wv9 wv9Var14 = new wv9("SYMBOLOGY_IDENTIFIER", 13);
        f = wv9Var14;
        h = new wv9[]{wv9Var, wv9Var2, wv9Var3, wv9Var4, wv9Var5, wv9Var6, wv9Var7, wv9Var8, wv9Var9, wv9Var10, wv9Var11, wv9Var12, wv9Var13, wv9Var14};
    }

    public static wv9 valueOf(String str) {
        return (wv9) Enum.valueOf(wv9.class, str);
    }

    public static wv9[] values() {
        return (wv9[]) h.clone();
    }
}
