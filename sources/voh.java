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
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class voh {
    public static final voh b;
    public static final voh c;
    public static final voh[] d;
    public static final /* synthetic */ voh[] e;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    voh EF0;

    static {
        qph qphVar = qph.f;
        voh vohVar = new voh("DOUBLE", 0, 0, 1, qphVar);
        qph qphVar2 = qph.e;
        voh vohVar2 = new voh("FLOAT", 1, 1, 1, qphVar2);
        qph qphVar3 = qph.d;
        voh vohVar3 = new voh("INT64", 2, 2, 1, qphVar3);
        voh vohVar4 = new voh("UINT64", 3, 3, 1, qphVar3);
        qph qphVar4 = qph.c;
        voh vohVar5 = new voh("INT32", 4, 4, 1, qphVar4);
        voh vohVar6 = new voh("FIXED64", 5, 5, 1, qphVar3);
        voh vohVar7 = new voh("FIXED32", 6, 6, 1, qphVar4);
        qph qphVar5 = qph.h;
        voh vohVar8 = new voh("BOOL", 7, 7, 1, qphVar5);
        qph qphVar6 = qph.n;
        voh vohVar9 = new voh("STRING", 8, 8, 1, qphVar6);
        qph qphVar7 = qph.w;
        voh vohVar10 = new voh("MESSAGE", 9, 9, 1, qphVar7);
        qph qphVar8 = qph.r;
        voh vohVar11 = new voh("BYTES", 10, 10, 1, qphVar8);
        voh vohVar12 = new voh("UINT32", 11, 11, 1, qphVar4);
        qph qphVar9 = qph.s;
        voh vohVar13 = new voh("ENUM", 12, 12, 1, qphVar9);
        voh vohVar14 = new voh("SFIXED32", 13, 13, 1, qphVar4);
        voh vohVar15 = new voh("SFIXED64", 14, 14, 1, qphVar3);
        voh vohVar16 = new voh("SINT32", 15, 15, 1, qphVar4);
        voh vohVar17 = new voh("SINT64", 16, 16, 1, qphVar3);
        voh vohVar18 = new voh("GROUP", 17, 17, 1, qphVar7);
        voh vohVar19 = new voh("DOUBLE_LIST", 18, 18, 2, qphVar);
        voh vohVar20 = new voh("FLOAT_LIST", 19, 19, 2, qphVar2);
        voh vohVar21 = new voh("INT64_LIST", 20, 20, 2, qphVar3);
        voh vohVar22 = new voh("UINT64_LIST", 21, 21, 2, qphVar3);
        voh vohVar23 = new voh("INT32_LIST", 22, 22, 2, qphVar4);
        voh vohVar24 = new voh("FIXED64_LIST", 23, 23, 2, qphVar3);
        voh vohVar25 = new voh("FIXED32_LIST", 24, 24, 2, qphVar4);
        voh vohVar26 = new voh("BOOL_LIST", 25, 25, 2, qphVar5);
        voh vohVar27 = new voh("STRING_LIST", 26, 26, 2, qphVar6);
        voh vohVar28 = new voh("MESSAGE_LIST", 27, 27, 2, qphVar7);
        voh vohVar29 = new voh("BYTES_LIST", 28, 28, 2, qphVar8);
        voh vohVar30 = new voh("UINT32_LIST", 29, 29, 2, qphVar4);
        voh vohVar31 = new voh("ENUM_LIST", 30, 30, 2, qphVar9);
        voh vohVar32 = new voh("SFIXED32_LIST", 31, 31, 2, qphVar4);
        voh vohVar33 = new voh("SFIXED64_LIST", 32, 32, 2, qphVar3);
        voh vohVar34 = new voh("SINT32_LIST", 33, 33, 2, qphVar4);
        voh vohVar35 = new voh("SINT64_LIST", 34, 34, 2, qphVar3);
        voh vohVar36 = new voh("DOUBLE_LIST_PACKED", 35, 35, 3, qphVar);
        b = vohVar36;
        voh vohVar37 = new voh("FLOAT_LIST_PACKED", 36, 36, 3, qphVar2);
        voh vohVar38 = new voh("INT64_LIST_PACKED", 37, 37, 3, qphVar3);
        voh vohVar39 = new voh("UINT64_LIST_PACKED", 38, 38, 3, qphVar3);
        voh vohVar40 = new voh("INT32_LIST_PACKED", 39, 39, 3, qphVar4);
        voh vohVar41 = new voh("FIXED64_LIST_PACKED", 40, 40, 3, qphVar3);
        voh vohVar42 = new voh("FIXED32_LIST_PACKED", 41, 41, 3, qphVar4);
        voh vohVar43 = new voh("BOOL_LIST_PACKED", 42, 42, 3, qphVar5);
        voh vohVar44 = new voh("UINT32_LIST_PACKED", 43, 43, 3, qphVar4);
        voh vohVar45 = new voh("ENUM_LIST_PACKED", 44, 44, 3, qphVar9);
        voh vohVar46 = new voh("SFIXED32_LIST_PACKED", 45, 45, 3, qphVar4);
        voh vohVar47 = new voh("SFIXED64_LIST_PACKED", 46, 46, 3, qphVar3);
        voh vohVar48 = new voh("SINT32_LIST_PACKED", 47, 47, 3, qphVar4);
        voh vohVar49 = new voh("SINT64_LIST_PACKED", 48, 48, 3, qphVar3);
        c = vohVar49;
        e = new voh[]{vohVar, vohVar2, vohVar3, vohVar4, vohVar5, vohVar6, vohVar7, vohVar8, vohVar9, vohVar10, vohVar11, vohVar12, vohVar13, vohVar14, vohVar15, vohVar16, vohVar17, vohVar18, vohVar19, vohVar20, vohVar21, vohVar22, vohVar23, vohVar24, vohVar25, vohVar26, vohVar27, vohVar28, vohVar29, vohVar30, vohVar31, vohVar32, vohVar33, vohVar34, vohVar35, vohVar36, vohVar37, vohVar38, vohVar39, vohVar40, vohVar41, vohVar42, vohVar43, vohVar44, vohVar45, vohVar46, vohVar47, vohVar48, vohVar49, new voh("GROUP_LIST", 49, 49, 2, qphVar7), new voh("MAP", 50, 50, 4, qph.b)};
        voh[] values = values();
        d = new voh[values.length];
        for (voh vohVar50 : values) {
            d[vohVar50.a] = vohVar50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public voh(String str, int i, int i2, int i3, qph qphVar) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 == 1) {
            Class cls = qphVar.a;
        } else if (i4 == 3) {
            Class cls2 = qphVar.a;
        }
        if (i3 == 1) {
            qph qphVar2 = qph.b;
            qphVar.ordinal();
        }
    }

    public static voh[] values() {
        return (voh[]) e.clone();
    }
}
