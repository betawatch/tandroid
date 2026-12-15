// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wia implements bz4 {
    public static final wia a;
    private static final pha descriptor;

    static {
        wia wiaVar = new wia();
        a = wiaVar;
        pp8 pp8Var = new pp8("com.google.firebase.sessions.SessionDetails", wiaVar, 4);
        pp8Var.j("sessionId", false);
        pp8Var.j("firstSessionId", false);
        pp8Var.j("sessionIndex", false);
        pp8Var.j("sessionStartTimestampUs", false);
        descriptor = pp8Var;
    }

    @Override // bz4
    public final u36[] a() {
        fnb fnbVar = fnb.a;
        return new u36[]{fnbVar, fnbVar, tx5.a, to6.a};
    }

    @Override // u36
    public final void b(k40 k40Var, Object obj) {
        yia yiaVar = (yia) obj;
        yiaVar.getClass();
        pha phaVar = descriptor;
        k40 a2 = k40Var.a(phaVar);
        String str = yiaVar.a;
        str.getClass();
        a2.c(phaVar, 0);
        a2.k(str);
        String str2 = yiaVar.b;
        str2.getClass();
        a2.c(phaVar, 1);
        a2.k(str2);
        int i = yiaVar.c;
        a2.c(phaVar, 2);
        a2.d(i);
        a2.f(phaVar, 3, yiaVar.d);
        a2.l(phaVar);
    }

    @Override // u36
    public final Object c(awf awfVar) {
        pha phaVar = descriptor;
        awf a2 = awfVar.a(phaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(phaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                str = a2.n(phaVar, 0);
                i |= 1;
            } else if (b == 1) {
                str2 = a2.n(phaVar, 1);
                i |= 2;
            } else if (b == 2) {
                i2 = a2.f(phaVar, 2);
                i |= 4;
            } else {
                if (b != 3) {
                    throw new l36(b);
                }
                j = a2.h(phaVar, 3);
                i |= 8;
            }
        }
        a2.o(phaVar);
        return new yia(i, str, str2, i2, j);
    }

    @Override // u36
    public final pha d() {
        return descriptor;
    }
}
