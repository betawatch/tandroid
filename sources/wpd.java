// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wpd {
    public static final wpd a;
    public static final wpd b;
    public static final wpd c;
    public static final wpd d;
    public static final wpd e;
    public static final wpd f;
    public static final wpd h;
    public static final wpd n;
    public static final wpd r;
    public static final /* synthetic */ wpd[] s;

    static {
        wpd wpdVar = new wpd("INT", 0);
        a = wpdVar;
        wpd wpdVar2 = new wpd("LONG", 1);
        b = wpdVar2;
        wpd wpdVar3 = new wpd("FLOAT", 2);
        c = wpdVar3;
        wpd wpdVar4 = new wpd("DOUBLE", 3);
        d = wpdVar4;
        wpd wpdVar5 = new wpd("BOOLEAN", 4);
        e = wpdVar5;
        wpd wpdVar6 = new wpd("STRING", 5);
        f = wpdVar6;
        o81 o81Var = o81.c;
        wpd wpdVar7 = new wpd("BYTE_STRING", 6);
        h = wpdVar7;
        wpd wpdVar8 = new wpd("ENUM", 7);
        n = wpdVar8;
        wpd wpdVar9 = new wpd("MESSAGE", 8);
        r = wpdVar9;
        s = new wpd[]{wpdVar, wpdVar2, wpdVar3, wpdVar4, wpdVar5, wpdVar6, wpdVar7, wpdVar8, wpdVar9};
    }

    public static wpd valueOf(String str) {
        return (wpd) Enum.valueOf(wpd.class, str);
    }

    public static wpd[] values() {
        return (wpd[]) s.clone();
    }
}
