// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class vga implements iy4 {
    public static final vga a;
    private static final tfa descriptor;

    static {
        vga vgaVar = new vga();
        a = vgaVar;
        on8 on8Var = new on8("com.google.firebase.sessions.SessionDetails", vgaVar, 4);
        on8Var.j("sessionId", false);
        on8Var.j("firstSessionId", false);
        on8Var.j("sessionIndex", false);
        on8Var.j("sessionStartTimestampUs", false);
        descriptor = on8Var;
    }

    @Override // iy4
    public final s16[] a() {
        skb skbVar = skb.a;
        return new s16[]{skbVar, skbVar, sv5.a, pm6.a};
    }

    @Override // s16
    public final void b(f40 f40Var, Object obj) {
        xga xgaVar = (xga) obj;
        xgaVar.getClass();
        tfa tfaVar = descriptor;
        f40 a2 = f40Var.a(tfaVar);
        String str = xgaVar.a;
        str.getClass();
        a2.c(tfaVar, 0);
        a2.k(str);
        String str2 = xgaVar.b;
        str2.getClass();
        a2.c(tfaVar, 1);
        a2.k(str2);
        int i = xgaVar.c;
        a2.c(tfaVar, 2);
        a2.d(i);
        a2.f(tfaVar, 3, xgaVar.d);
        a2.l(tfaVar);
    }

    @Override // s16
    public final Object c(ktf ktfVar) {
        tfa tfaVar = descriptor;
        ktf b = ktfVar.b(tfaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int c = b.c(tfaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                str = b.n(tfaVar, 0);
                i |= 1;
            } else if (c == 1) {
                str2 = b.n(tfaVar, 1);
                i |= 2;
            } else if (c == 2) {
                i2 = b.e(tfaVar, 2);
                i |= 4;
            } else {
                if (c != 3) {
                    throw new j16(c);
                }
                j = b.g(tfaVar, 3);
                i |= 8;
            }
        }
        b.o(tfaVar);
        return new xga(i, str, str2, i2, j);
    }

    @Override // s16
    public final tfa d() {
        return descriptor;
    }
}
