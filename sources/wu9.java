// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wu9 {
    public static final wu9 a;
    public static final wu9 b;
    public static final wu9 c;
    public static final wu9 d;
    public static final wu9 e;
    public static final wu9 f;
    public static final /* synthetic */ wu9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    wu9 EF0;

    static {
        wu9 wu9Var = new wu9("OTHER", 0);
        wu9 wu9Var2 = new wu9("ORIENTATION", 1);
        wu9 wu9Var3 = new wu9("BYTE_SEGMENTS", 2);
        a = wu9Var3;
        wu9 wu9Var4 = new wu9("ERROR_CORRECTION_LEVEL", 3);
        b = wu9Var4;
        wu9 wu9Var5 = new wu9("ERRORS_CORRECTED", 4);
        c = wu9Var5;
        wu9 wu9Var6 = new wu9("ERASURES_CORRECTED", 5);
        wu9 wu9Var7 = new wu9("ISSUE_NUMBER", 6);
        wu9 wu9Var8 = new wu9("SUGGESTED_PRICE", 7);
        wu9 wu9Var9 = new wu9("POSSIBLE_COUNTRY", 8);
        wu9 wu9Var10 = new wu9("UPC_EAN_EXTENSION", 9);
        wu9 wu9Var11 = new wu9("PDF417_EXTRA_METADATA", 10);
        wu9 wu9Var12 = new wu9("STRUCTURED_APPEND_SEQUENCE", 11);
        d = wu9Var12;
        wu9 wu9Var13 = new wu9("STRUCTURED_APPEND_PARITY", 12);
        e = wu9Var13;
        wu9 wu9Var14 = new wu9("SYMBOLOGY_IDENTIFIER", 13);
        f = wu9Var14;
        h = new wu9[]{wu9Var, wu9Var2, wu9Var3, wu9Var4, wu9Var5, wu9Var6, wu9Var7, wu9Var8, wu9Var9, wu9Var10, wu9Var11, wu9Var12, wu9Var13, wu9Var14};
    }

    public static wu9 valueOf(String str) {
        return (wu9) Enum.valueOf(wu9.class, str);
    }

    public static wu9[] values() {
        return (wu9[]) h.clone();
    }
}
