// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class y5d {
    public static final y5d a;
    public static final y5d b;
    public static final y5d c;
    public static final y5d d;
    public static final y5d e;
    public static final y5d f;
    public static final y5d h;
    public static final y5d n;
    public static final y5d r;
    public static final /* synthetic */ y5d[] s;

    static {
        y5d y5dVar = new y5d("INT", 0);
        a = y5dVar;
        y5d y5dVar2 = new y5d("LONG", 1);
        b = y5dVar2;
        y5d y5dVar3 = new y5d("FLOAT", 2);
        c = y5dVar3;
        y5d y5dVar4 = new y5d("DOUBLE", 3);
        d = y5dVar4;
        y5d y5dVar5 = new y5d("BOOLEAN", 4);
        e = y5dVar5;
        y5d y5dVar6 = new y5d("STRING", 5);
        f = y5dVar6;
        o51 o51Var = o51.c;
        y5d y5dVar7 = new y5d("BYTE_STRING", 6);
        h = y5dVar7;
        y5d y5dVar8 = new y5d("ENUM", 7);
        n = y5dVar8;
        y5d y5dVar9 = new y5d("MESSAGE", 8);
        r = y5dVar9;
        s = new y5d[]{y5dVar, y5dVar2, y5dVar3, y5dVar4, y5dVar5, y5dVar6, y5dVar7, y5dVar8, y5dVar9};
    }

    public static y5d valueOf(String str) {
        return (y5d) Enum.valueOf(y5d.class, str);
    }

    public static y5d[] values() {
        return (y5d[]) s.clone();
    }
}
