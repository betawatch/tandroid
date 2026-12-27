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
public final class yrf {
    public static final yrf b;
    public static final yrf c;
    public static final yrf d;
    public static final yrf e;
    public static final yrf f;
    public static final yrf h;
    public static final yrf n;
    public static final yrf r;
    public static final yrf s;
    public static final yrf[] w;
    public static final /* synthetic */ yrf[] x;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    yrf EF0;

    static {
        qvf qvfVar = qvf.f;
        yrf yrfVar = new yrf("DOUBLE", 0, 0, 1, qvfVar);
        qvf qvfVar2 = qvf.e;
        yrf yrfVar2 = new yrf("FLOAT", 1, 1, 1, qvfVar2);
        qvf qvfVar3 = qvf.d;
        yrf yrfVar3 = new yrf("INT64", 2, 2, 1, qvfVar3);
        yrf yrfVar4 = new yrf("UINT64", 3, 3, 1, qvfVar3);
        qvf qvfVar4 = qvf.c;
        yrf yrfVar5 = new yrf("INT32", 4, 4, 1, qvfVar4);
        yrf yrfVar6 = new yrf("FIXED64", 5, 5, 1, qvfVar3);
        yrf yrfVar7 = new yrf("FIXED32", 6, 6, 1, qvfVar4);
        qvf qvfVar5 = qvf.h;
        yrf yrfVar8 = new yrf("BOOL", 7, 7, 1, qvfVar5);
        qvf qvfVar6 = qvf.n;
        yrf yrfVar9 = new yrf("STRING", 8, 8, 1, qvfVar6);
        qvf qvfVar7 = qvf.w;
        yrf yrfVar10 = new yrf("MESSAGE", 9, 9, 1, qvfVar7);
        b = yrfVar10;
        qvf qvfVar8 = qvf.r;
        yrf yrfVar11 = new yrf("BYTES", 10, 10, 1, qvfVar8);
        yrf yrfVar12 = new yrf("UINT32", 11, 11, 1, qvfVar4);
        qvf qvfVar9 = qvf.s;
        yrf yrfVar13 = new yrf("ENUM", 12, 12, 1, qvfVar9);
        c = yrfVar13;
        yrf yrfVar14 = new yrf("SFIXED32", 13, 13, 1, qvfVar4);
        yrf yrfVar15 = new yrf("SFIXED64", 14, 14, 1, qvfVar3);
        yrf yrfVar16 = new yrf("SINT32", 15, 15, 1, qvfVar4);
        yrf yrfVar17 = new yrf("SINT64", 16, 16, 1, qvfVar3);
        yrf yrfVar18 = new yrf("GROUP", 17, 17, 1, qvfVar7);
        d = yrfVar18;
        yrf yrfVar19 = new yrf("DOUBLE_LIST", 18, 18, 2, qvfVar);
        e = yrfVar19;
        yrf yrfVar20 = new yrf("FLOAT_LIST", 19, 19, 2, qvfVar2);
        yrf yrfVar21 = new yrf("INT64_LIST", 20, 20, 2, qvfVar3);
        yrf yrfVar22 = new yrf("UINT64_LIST", 21, 21, 2, qvfVar3);
        yrf yrfVar23 = new yrf("INT32_LIST", 22, 22, 2, qvfVar4);
        yrf yrfVar24 = new yrf("FIXED64_LIST", 23, 23, 2, qvfVar3);
        yrf yrfVar25 = new yrf("FIXED32_LIST", 24, 24, 2, qvfVar4);
        yrf yrfVar26 = new yrf("BOOL_LIST", 25, 25, 2, qvfVar5);
        yrf yrfVar27 = new yrf("STRING_LIST", 26, 26, 2, qvfVar6);
        yrf yrfVar28 = new yrf("MESSAGE_LIST", 27, 27, 2, qvfVar7);
        f = yrfVar28;
        yrf yrfVar29 = new yrf("BYTES_LIST", 28, 28, 2, qvfVar8);
        yrf yrfVar30 = new yrf("UINT32_LIST", 29, 29, 2, qvfVar4);
        yrf yrfVar31 = new yrf("ENUM_LIST", 30, 30, 2, qvfVar9);
        h = yrfVar31;
        yrf yrfVar32 = new yrf("SFIXED32_LIST", 31, 31, 2, qvfVar4);
        yrf yrfVar33 = new yrf("SFIXED64_LIST", 32, 32, 2, qvfVar3);
        yrf yrfVar34 = new yrf("SINT32_LIST", 33, 33, 2, qvfVar4);
        yrf yrfVar35 = new yrf("SINT64_LIST", 34, 34, 2, qvfVar3);
        yrf yrfVar36 = new yrf("DOUBLE_LIST_PACKED", 35, 35, 3, qvfVar);
        yrf yrfVar37 = new yrf("FLOAT_LIST_PACKED", 36, 36, 3, qvfVar2);
        yrf yrfVar38 = new yrf("INT64_LIST_PACKED", 37, 37, 3, qvfVar3);
        yrf yrfVar39 = new yrf("UINT64_LIST_PACKED", 38, 38, 3, qvfVar3);
        yrf yrfVar40 = new yrf("INT32_LIST_PACKED", 39, 39, 3, qvfVar4);
        yrf yrfVar41 = new yrf("FIXED64_LIST_PACKED", 40, 40, 3, qvfVar3);
        yrf yrfVar42 = new yrf("FIXED32_LIST_PACKED", 41, 41, 3, qvfVar4);
        yrf yrfVar43 = new yrf("BOOL_LIST_PACKED", 42, 42, 3, qvfVar5);
        yrf yrfVar44 = new yrf("UINT32_LIST_PACKED", 43, 43, 3, qvfVar4);
        yrf yrfVar45 = new yrf("ENUM_LIST_PACKED", 44, 44, 3, qvfVar9);
        n = yrfVar45;
        yrf yrfVar46 = new yrf("SFIXED32_LIST_PACKED", 45, 45, 3, qvfVar4);
        yrf yrfVar47 = new yrf("SFIXED64_LIST_PACKED", 46, 46, 3, qvfVar3);
        yrf yrfVar48 = new yrf("SINT32_LIST_PACKED", 47, 47, 3, qvfVar4);
        yrf yrfVar49 = new yrf("SINT64_LIST_PACKED", 48, 48, 3, qvfVar3);
        yrf yrfVar50 = new yrf("GROUP_LIST", 49, 49, 2, qvfVar7);
        r = yrfVar50;
        yrf yrfVar51 = new yrf("MAP", 50, 50, 4, qvf.b);
        s = yrfVar51;
        x = new yrf[]{yrfVar, yrfVar2, yrfVar3, yrfVar4, yrfVar5, yrfVar6, yrfVar7, yrfVar8, yrfVar9, yrfVar10, yrfVar11, yrfVar12, yrfVar13, yrfVar14, yrfVar15, yrfVar16, yrfVar17, yrfVar18, yrfVar19, yrfVar20, yrfVar21, yrfVar22, yrfVar23, yrfVar24, yrfVar25, yrfVar26, yrfVar27, yrfVar28, yrfVar29, yrfVar30, yrfVar31, yrfVar32, yrfVar33, yrfVar34, yrfVar35, yrfVar36, yrfVar37, yrfVar38, yrfVar39, yrfVar40, yrfVar41, yrfVar42, yrfVar43, yrfVar44, yrfVar45, yrfVar46, yrfVar47, yrfVar48, yrfVar49, yrfVar50, yrfVar51};
        yrf[] values = values();
        w = new yrf[values.length];
        for (yrf yrfVar52 : values) {
            w[yrfVar52.a] = yrfVar52;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yrf(String str, int i, int i2, int i3, qvf qvfVar) {
        this.a = i2;
        int i4 = fsf.a[g09.F(i3)];
        if (i4 == 1 || i4 == 2) {
            Class cls = qvfVar.a;
        }
        if (i3 == 1) {
            int i5 = fsf.b[qvfVar.ordinal()];
        }
    }

    public static yrf[] values() {
        return (yrf[]) x.clone();
    }
}
