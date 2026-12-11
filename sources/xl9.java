// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xl9 {
    public static final xl9 a;
    public static final xl9 b;
    public static final xl9 c;
    public static final xl9 d;
    public static final xl9 e;
    public static final xl9 f;
    public static final /* synthetic */ xl9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    xl9 EF0;

    static {
        xl9 xl9Var = new xl9("OTHER", 0);
        xl9 xl9Var2 = new xl9("ORIENTATION", 1);
        xl9 xl9Var3 = new xl9("BYTE_SEGMENTS", 2);
        a = xl9Var3;
        xl9 xl9Var4 = new xl9("ERROR_CORRECTION_LEVEL", 3);
        b = xl9Var4;
        xl9 xl9Var5 = new xl9("ERRORS_CORRECTED", 4);
        c = xl9Var5;
        xl9 xl9Var6 = new xl9("ERASURES_CORRECTED", 5);
        xl9 xl9Var7 = new xl9("ISSUE_NUMBER", 6);
        xl9 xl9Var8 = new xl9("SUGGESTED_PRICE", 7);
        xl9 xl9Var9 = new xl9("POSSIBLE_COUNTRY", 8);
        xl9 xl9Var10 = new xl9("UPC_EAN_EXTENSION", 9);
        xl9 xl9Var11 = new xl9("PDF417_EXTRA_METADATA", 10);
        xl9 xl9Var12 = new xl9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = xl9Var12;
        xl9 xl9Var13 = new xl9("STRUCTURED_APPEND_PARITY", 12);
        e = xl9Var13;
        xl9 xl9Var14 = new xl9("SYMBOLOGY_IDENTIFIER", 13);
        f = xl9Var14;
        h = new xl9[]{xl9Var, xl9Var2, xl9Var3, xl9Var4, xl9Var5, xl9Var6, xl9Var7, xl9Var8, xl9Var9, xl9Var10, xl9Var11, xl9Var12, xl9Var13, xl9Var14};
    }

    public static xl9 valueOf(String str) {
        return (xl9) Enum.valueOf(xl9.class, str);
    }

    public static xl9[] values() {
        return (xl9[]) h.clone();
    }
}
