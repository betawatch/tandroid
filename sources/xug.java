// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class xug {
    public static final xug b;
    public static final xug c;
    public static final xug d;
    public static final xug e;
    public static final xug f;
    public static final xug h;
    public static final xug n;
    public static final xug r;
    public static final xug s;
    public static final xug[] w;
    public static final /* synthetic */ xug[] x;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    xug EF0;

    static {
        nyg nygVar = nyg.f;
        xug xugVar = new xug("DOUBLE", 0, 0, 1, nygVar);
        nyg nygVar2 = nyg.e;
        xug xugVar2 = new xug("FLOAT", 1, 1, 1, nygVar2);
        nyg nygVar3 = nyg.d;
        xug xugVar3 = new xug("INT64", 2, 2, 1, nygVar3);
        xug xugVar4 = new xug("UINT64", 3, 3, 1, nygVar3);
        nyg nygVar4 = nyg.c;
        xug xugVar5 = new xug("INT32", 4, 4, 1, nygVar4);
        xug xugVar6 = new xug("FIXED64", 5, 5, 1, nygVar3);
        xug xugVar7 = new xug("FIXED32", 6, 6, 1, nygVar4);
        nyg nygVar5 = nyg.h;
        xug xugVar8 = new xug("BOOL", 7, 7, 1, nygVar5);
        nyg nygVar6 = nyg.n;
        xug xugVar9 = new xug("STRING", 8, 8, 1, nygVar6);
        nyg nygVar7 = nyg.w;
        xug xugVar10 = new xug("MESSAGE", 9, 9, 1, nygVar7);
        b = xugVar10;
        nyg nygVar8 = nyg.r;
        xug xugVar11 = new xug("BYTES", 10, 10, 1, nygVar8);
        xug xugVar12 = new xug("UINT32", 11, 11, 1, nygVar4);
        nyg nygVar9 = nyg.s;
        xug xugVar13 = new xug("ENUM", 12, 12, 1, nygVar9);
        c = xugVar13;
        xug xugVar14 = new xug("SFIXED32", 13, 13, 1, nygVar4);
        xug xugVar15 = new xug("SFIXED64", 14, 14, 1, nygVar3);
        xug xugVar16 = new xug("SINT32", 15, 15, 1, nygVar4);
        xug xugVar17 = new xug("SINT64", 16, 16, 1, nygVar3);
        xug xugVar18 = new xug("GROUP", 17, 17, 1, nygVar7);
        d = xugVar18;
        xug xugVar19 = new xug("DOUBLE_LIST", 18, 18, 2, nygVar);
        e = xugVar19;
        xug xugVar20 = new xug("FLOAT_LIST", 19, 19, 2, nygVar2);
        xug xugVar21 = new xug("INT64_LIST", 20, 20, 2, nygVar3);
        xug xugVar22 = new xug("UINT64_LIST", 21, 21, 2, nygVar3);
        xug xugVar23 = new xug("INT32_LIST", 22, 22, 2, nygVar4);
        xug xugVar24 = new xug("FIXED64_LIST", 23, 23, 2, nygVar3);
        xug xugVar25 = new xug("FIXED32_LIST", 24, 24, 2, nygVar4);
        xug xugVar26 = new xug("BOOL_LIST", 25, 25, 2, nygVar5);
        xug xugVar27 = new xug("STRING_LIST", 26, 26, 2, nygVar6);
        xug xugVar28 = new xug("MESSAGE_LIST", 27, 27, 2, nygVar7);
        f = xugVar28;
        xug xugVar29 = new xug("BYTES_LIST", 28, 28, 2, nygVar8);
        xug xugVar30 = new xug("UINT32_LIST", 29, 29, 2, nygVar4);
        xug xugVar31 = new xug("ENUM_LIST", 30, 30, 2, nygVar9);
        h = xugVar31;
        xug xugVar32 = new xug("SFIXED32_LIST", 31, 31, 2, nygVar4);
        xug xugVar33 = new xug("SFIXED64_LIST", 32, 32, 2, nygVar3);
        xug xugVar34 = new xug("SINT32_LIST", 33, 33, 2, nygVar4);
        xug xugVar35 = new xug("SINT64_LIST", 34, 34, 2, nygVar3);
        xug xugVar36 = new xug("DOUBLE_LIST_PACKED", 35, 35, 3, nygVar);
        xug xugVar37 = new xug("FLOAT_LIST_PACKED", 36, 36, 3, nygVar2);
        xug xugVar38 = new xug("INT64_LIST_PACKED", 37, 37, 3, nygVar3);
        xug xugVar39 = new xug("UINT64_LIST_PACKED", 38, 38, 3, nygVar3);
        xug xugVar40 = new xug("INT32_LIST_PACKED", 39, 39, 3, nygVar4);
        xug xugVar41 = new xug("FIXED64_LIST_PACKED", 40, 40, 3, nygVar3);
        xug xugVar42 = new xug("FIXED32_LIST_PACKED", 41, 41, 3, nygVar4);
        xug xugVar43 = new xug("BOOL_LIST_PACKED", 42, 42, 3, nygVar5);
        xug xugVar44 = new xug("UINT32_LIST_PACKED", 43, 43, 3, nygVar4);
        xug xugVar45 = new xug("ENUM_LIST_PACKED", 44, 44, 3, nygVar9);
        n = xugVar45;
        xug xugVar46 = new xug("SFIXED32_LIST_PACKED", 45, 45, 3, nygVar4);
        xug xugVar47 = new xug("SFIXED64_LIST_PACKED", 46, 46, 3, nygVar3);
        xug xugVar48 = new xug("SINT32_LIST_PACKED", 47, 47, 3, nygVar4);
        xug xugVar49 = new xug("SINT64_LIST_PACKED", 48, 48, 3, nygVar3);
        xug xugVar50 = new xug("GROUP_LIST", 49, 49, 2, nygVar7);
        r = xugVar50;
        xug xugVar51 = new xug("MAP", 50, 50, 4, nyg.b);
        s = xugVar51;
        x = new xug[]{xugVar, xugVar2, xugVar3, xugVar4, xugVar5, xugVar6, xugVar7, xugVar8, xugVar9, xugVar10, xugVar11, xugVar12, xugVar13, xugVar14, xugVar15, xugVar16, xugVar17, xugVar18, xugVar19, xugVar20, xugVar21, xugVar22, xugVar23, xugVar24, xugVar25, xugVar26, xugVar27, xugVar28, xugVar29, xugVar30, xugVar31, xugVar32, xugVar33, xugVar34, xugVar35, xugVar36, xugVar37, xugVar38, xugVar39, xugVar40, xugVar41, xugVar42, xugVar43, xugVar44, xugVar45, xugVar46, xugVar47, xugVar48, xugVar49, xugVar50, xugVar51};
        xug[] values = values();
        w = new xug[values.length];
        for (xug xugVar52 : values) {
            w[xugVar52.a] = xugVar52;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xug(String str, int i, int i2, int i3, nyg nygVar) {
        this.a = i2;
        int i4 = evg.a[qm8.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = nygVar.a;
        }
        if (i3 == 1) {
            int i5 = evg.b[nygVar.ordinal()];
        }
    }

    public static xug[] values() {
        return (xug[]) x.clone();
    }
}
