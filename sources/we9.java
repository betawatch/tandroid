// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class we9 {
    public static final we9 a;
    public static final we9 b;
    public static final we9 c;
    public static final we9 d;
    public static final we9 e;
    public static final we9 f;
    public static final /* synthetic */ we9[] h;

    /* JADX INFO: Fake field, exist only in values array */
    we9 EF0;

    static {
        we9 we9Var = new we9("OTHER", 0);
        we9 we9Var2 = new we9("ORIENTATION", 1);
        we9 we9Var3 = new we9("BYTE_SEGMENTS", 2);
        a = we9Var3;
        we9 we9Var4 = new we9("ERROR_CORRECTION_LEVEL", 3);
        b = we9Var4;
        we9 we9Var5 = new we9("ERRORS_CORRECTED", 4);
        c = we9Var5;
        we9 we9Var6 = new we9("ERASURES_CORRECTED", 5);
        we9 we9Var7 = new we9("ISSUE_NUMBER", 6);
        we9 we9Var8 = new we9("SUGGESTED_PRICE", 7);
        we9 we9Var9 = new we9("POSSIBLE_COUNTRY", 8);
        we9 we9Var10 = new we9("UPC_EAN_EXTENSION", 9);
        we9 we9Var11 = new we9("PDF417_EXTRA_METADATA", 10);
        we9 we9Var12 = new we9("READER_INIT", 11);
        we9 we9Var13 = new we9("STRUCTURED_APPEND_SEQUENCE", 12);
        d = we9Var13;
        we9 we9Var14 = new we9("STRUCTURED_APPEND_PARITY", 13);
        e = we9Var14;
        we9 we9Var15 = new we9("SYMBOLOGY_IDENTIFIER", 14);
        f = we9Var15;
        h = new we9[]{we9Var, we9Var2, we9Var3, we9Var4, we9Var5, we9Var6, we9Var7, we9Var8, we9Var9, we9Var10, we9Var11, we9Var12, we9Var13, we9Var14, we9Var15};
    }

    public static we9 valueOf(String str) {
        return (we9) Enum.valueOf(we9.class, str);
    }

    public static we9[] values() {
        return (we9[]) h.clone();
    }
}
