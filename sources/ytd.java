// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ytd implements c45 {
    public static final ytd a;
    private static final ypa descriptor;

    static {
        ytd ytdVar = new ytd();
        a = ytdVar;
        qw8 qw8Var = new qw8("com.google.firebase.sessions.Time", ytdVar, 3);
        qw8Var.j("ms", false);
        qw8Var.j("us", true);
        qw8Var.j("seconds", true);
        descriptor = qw8Var;
    }

    @Override // c45
    public final y96[] a() {
        cv6 cv6Var = cv6.a;
        return new y96[]{cv6Var, cv6Var, cv6Var};
    }

    @Override // y96
    public final void b(s50 s50Var, Object obj) {
        aud audVar = (aud) obj;
        audVar.getClass();
        ypa ypaVar = descriptor;
        s50 a2 = s50Var.a(ypaVar);
        long j = audVar.a;
        long j2 = audVar.c;
        long j3 = audVar.b;
        a2.f(ypaVar, 0, j);
        if (a2.p(ypaVar) || j3 != j * 1000) {
            a2.f(ypaVar, 1, j3);
        }
        if (a2.p(ypaVar) || j2 != j / 1000) {
            a2.f(ypaVar, 2, j2);
        }
        a2.l(ypaVar);
    }

    @Override // y96
    public final Object c(mqh mqhVar) {
        ypa ypaVar = descriptor;
        mqh b = mqhVar.b(ypaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int c = b.c(ypaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                j = b.h(ypaVar, 0);
                i |= 1;
            } else if (c == 1) {
                j2 = b.h(ypaVar, 1);
                i |= 2;
            } else {
                if (c != 2) {
                    throw new p96(c);
                }
                j3 = b.h(ypaVar, 2);
                i |= 4;
            }
        }
        b.o(ypaVar);
        return new aud(i, j, j2, j3);
    }

    @Override // y96
    public final ypa d() {
        return descriptor;
    }
}
