// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class vpd {
    public static final rpd c;
    public static final spd d;
    public static final tpd e;
    public static final /* synthetic */ vpd[] f;
    public final wpd a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    vpd EF0;

    /* JADX INFO: Fake field, exist only in values array */
    vpd EF1;

    /* JADX INFO: Fake field, exist only in values array */
    vpd EF2;

    static {
        vpd vpdVar = new vpd("DOUBLE", 0, wpd.d, 1);
        vpd vpdVar2 = new vpd("FLOAT", 1, wpd.c, 5);
        wpd wpdVar = wpd.b;
        vpd vpdVar3 = new vpd("INT64", 2, wpdVar, 0);
        vpd vpdVar4 = new vpd("UINT64", 3, wpdVar, 0);
        wpd wpdVar2 = wpd.a;
        vpd vpdVar5 = new vpd("INT32", 4, wpdVar2, 0);
        vpd vpdVar6 = new vpd("FIXED64", 5, wpdVar, 1);
        vpd vpdVar7 = new vpd("FIXED32", 6, wpdVar2, 5);
        vpd vpdVar8 = new vpd("BOOL", 7, wpd.e, 0);
        rpd rpdVar = new rpd("STRING", 8, wpd.f, 2);
        c = rpdVar;
        wpd wpdVar3 = wpd.r;
        spd spdVar = new spd("GROUP", 9, wpdVar3, 3);
        d = spdVar;
        tpd tpdVar = new tpd("MESSAGE", 10, wpdVar3, 2);
        e = tpdVar;
        f = new vpd[]{vpdVar, vpdVar2, vpdVar3, vpdVar4, vpdVar5, vpdVar6, vpdVar7, vpdVar8, rpdVar, spdVar, tpdVar, new upd("BYTES", 11, wpd.h, 2), new vpd("UINT32", 12, wpdVar2, 0), new vpd("ENUM", 13, wpd.n, 0), new vpd("SFIXED32", 14, wpdVar2, 5), new vpd("SFIXED64", 15, wpdVar, 1), new vpd("SINT32", 16, wpdVar2, 0), new vpd("SINT64", 17, wpdVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vpd(String str, int i, wpd wpdVar, int i2) {
        this.a = wpdVar;
        this.b = i2;
    }

    public static vpd valueOf(String str) {
        return (vpd) Enum.valueOf(vpd.class, str);
    }

    public static vpd[] values() {
        return (vpd[]) f.clone();
    }
}
