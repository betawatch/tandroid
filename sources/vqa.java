// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vqa implements e35 {
    public static final vqa a;
    private static final opa descriptor;

    static {
        vqa vqaVar = new vqa();
        a = vqaVar;
        iw8 iw8Var = new iw8("com.google.firebase.sessions.SessionDetails", vqaVar, 4);
        iw8Var.j("sessionId", false);
        iw8Var.j("firstSessionId", false);
        iw8Var.j("sessionIndex", false);
        iw8Var.j("sessionStartTimestampUs", false);
        descriptor = iw8Var;
    }

    @Override // e35
    public final a96[] a() {
        zub zubVar = zub.a;
        return new a96[]{zubVar, zubVar, y26.a, bu6.a};
    }

    @Override // a96
    public final void b(u40 u40Var, Object obj) {
        xqa xqaVar = (xqa) obj;
        xqaVar.getClass();
        opa opaVar = descriptor;
        u40 a2 = u40Var.a(opaVar);
        String str = xqaVar.a;
        str.getClass();
        a2.c(opaVar, 0);
        a2.k(str);
        String str2 = xqaVar.b;
        str2.getClass();
        a2.c(opaVar, 1);
        a2.k(str2);
        int i = xqaVar.c;
        a2.c(opaVar, 2);
        a2.d(i);
        a2.f(opaVar, 3, xqaVar.d);
        a2.l(opaVar);
    }

    @Override // a96
    public final Object c(i6g i6gVar) {
        opa opaVar = descriptor;
        i6g a2 = i6gVar.a(opaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(opaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                str = a2.n(opaVar, 0);
                i |= 1;
            } else if (b == 1) {
                str2 = a2.n(opaVar, 1);
                i |= 2;
            } else if (b == 2) {
                i2 = a2.f(opaVar, 2);
                i |= 4;
            } else {
                if (b != 3) {
                    throw new r86(b);
                }
                j = a2.h(opaVar, 3);
                i |= 8;
            }
        }
        a2.o(opaVar);
        return new xqa(i, str, str2, i2, j);
    }

    @Override // a96
    public final opa d() {
        return descriptor;
    }
}
