// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zbd {
    public static final zbd a;
    public static final zbd b;
    public static final zbd c;
    public static final zbd d;
    public static final zbd e;
    public static final zbd f;
    public static final zbd h;
    public static final zbd n;
    public static final zbd r;
    public static final /* synthetic */ zbd[] s;

    static {
        zbd zbdVar = new zbd("INT", 0);
        a = zbdVar;
        zbd zbdVar2 = new zbd("LONG", 1);
        b = zbdVar2;
        zbd zbdVar3 = new zbd("FLOAT", 2);
        c = zbdVar3;
        zbd zbdVar4 = new zbd("DOUBLE", 3);
        d = zbdVar4;
        zbd zbdVar5 = new zbd("BOOLEAN", 4);
        e = zbdVar5;
        zbd zbdVar6 = new zbd("STRING", 5);
        f = zbdVar6;
        w61 w61Var = w61.c;
        zbd zbdVar7 = new zbd("BYTE_STRING", 6);
        h = zbdVar7;
        zbd zbdVar8 = new zbd("ENUM", 7);
        n = zbdVar8;
        zbd zbdVar9 = new zbd("MESSAGE", 8);
        r = zbdVar9;
        s = new zbd[]{zbdVar, zbdVar2, zbdVar3, zbdVar4, zbdVar5, zbdVar6, zbdVar7, zbdVar8, zbdVar9};
    }

    public static zbd valueOf(String str) {
        return (zbd) Enum.valueOf(zbd.class, str);
    }

    public static zbd[] values() {
        return (zbd[]) s.clone();
    }
}
