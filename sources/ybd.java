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
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ybd {
    public static final ubd c;
    public static final vbd d;
    public static final wbd e;
    public static final /* synthetic */ ybd[] f;
    public final zbd a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    ybd EF0;

    /* JADX INFO: Fake field, exist only in values array */
    ybd EF1;

    /* JADX INFO: Fake field, exist only in values array */
    ybd EF2;

    static {
        ybd ybdVar = new ybd("DOUBLE", 0, zbd.d, 1);
        ybd ybdVar2 = new ybd("FLOAT", 1, zbd.c, 5);
        zbd zbdVar = zbd.b;
        ybd ybdVar3 = new ybd("INT64", 2, zbdVar, 0);
        ybd ybdVar4 = new ybd("UINT64", 3, zbdVar, 0);
        zbd zbdVar2 = zbd.a;
        ybd ybdVar5 = new ybd("INT32", 4, zbdVar2, 0);
        ybd ybdVar6 = new ybd("FIXED64", 5, zbdVar, 1);
        ybd ybdVar7 = new ybd("FIXED32", 6, zbdVar2, 5);
        ybd ybdVar8 = new ybd("BOOL", 7, zbd.e, 0);
        ubd ubdVar = new ubd("STRING", 8, zbd.f, 2);
        c = ubdVar;
        zbd zbdVar3 = zbd.r;
        vbd vbdVar = new vbd("GROUP", 9, zbdVar3, 3);
        d = vbdVar;
        wbd wbdVar = new wbd("MESSAGE", 10, zbdVar3, 2);
        e = wbdVar;
        f = new ybd[]{ybdVar, ybdVar2, ybdVar3, ybdVar4, ybdVar5, ybdVar6, ybdVar7, ybdVar8, ubdVar, vbdVar, wbdVar, new xbd("BYTES", 11, zbd.h, 2), new ybd("UINT32", 12, zbdVar2, 0), new ybd("ENUM", 13, zbd.n, 0), new ybd("SFIXED32", 14, zbdVar2, 5), new ybd("SFIXED64", 15, zbdVar, 1), new ybd("SINT32", 16, zbdVar2, 0), new ybd("SINT64", 17, zbdVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ybd(String str, int i, zbd zbdVar, int i2) {
        this.a = zbdVar;
        this.b = i2;
    }

    public static ybd valueOf(String str) {
        return (ybd) Enum.valueOf(ybd.class, str);
    }

    public static ybd[] values() {
        return (ybd[]) f.clone();
    }
}
