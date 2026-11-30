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
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class x5d {
    public static final t5d c;
    public static final u5d d;
    public static final v5d e;
    public static final /* synthetic */ x5d[] f;
    public final y5d a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    x5d EF0;

    /* JADX INFO: Fake field, exist only in values array */
    x5d EF1;

    /* JADX INFO: Fake field, exist only in values array */
    x5d EF2;

    static {
        x5d x5dVar = new x5d("DOUBLE", 0, y5d.d, 1);
        x5d x5dVar2 = new x5d("FLOAT", 1, y5d.c, 5);
        y5d y5dVar = y5d.b;
        x5d x5dVar3 = new x5d("INT64", 2, y5dVar, 0);
        x5d x5dVar4 = new x5d("UINT64", 3, y5dVar, 0);
        y5d y5dVar2 = y5d.a;
        x5d x5dVar5 = new x5d("INT32", 4, y5dVar2, 0);
        x5d x5dVar6 = new x5d("FIXED64", 5, y5dVar, 1);
        x5d x5dVar7 = new x5d("FIXED32", 6, y5dVar2, 5);
        x5d x5dVar8 = new x5d("BOOL", 7, y5d.e, 0);
        t5d t5dVar = new t5d("STRING", 8, y5d.f, 2);
        c = t5dVar;
        y5d y5dVar3 = y5d.r;
        u5d u5dVar = new u5d("GROUP", 9, y5dVar3, 3);
        d = u5dVar;
        v5d v5dVar = new v5d("MESSAGE", 10, y5dVar3, 2);
        e = v5dVar;
        f = new x5d[]{x5dVar, x5dVar2, x5dVar3, x5dVar4, x5dVar5, x5dVar6, x5dVar7, x5dVar8, t5dVar, u5dVar, v5dVar, new w5d("BYTES", 11, y5d.h, 2), new x5d("UINT32", 12, y5dVar2, 0), new x5d("ENUM", 13, y5d.n, 0), new x5d("SFIXED32", 14, y5dVar2, 5), new x5d("SFIXED64", 15, y5dVar, 1), new x5d("SINT32", 16, y5dVar2, 0), new x5d("SINT64", 17, y5dVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x5d(String str, int i, y5d y5dVar, int i2) {
        this.a = y5dVar;
        this.b = i2;
    }

    public static x5d valueOf(String str) {
        return (x5d) Enum.valueOf(x5d.class, str);
    }

    public static x5d[] values() {
        return (x5d[]) f.clone();
    }
}
