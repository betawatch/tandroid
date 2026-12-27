// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class yqa implements c45 {
    public static final yqa a;
    private static final ypa descriptor;

    static {
        yqa yqaVar = new yqa();
        a = yqaVar;
        qw8 qw8Var = new qw8("com.google.firebase.sessions.settings.SessionConfigs", yqaVar, 5);
        qw8Var.j("sessionsEnabled", false);
        qw8Var.j("sessionSamplingRate", false);
        qw8Var.j("sessionTimeoutSeconds", false);
        qw8Var.j("cacheDurationSeconds", false);
        qw8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = qw8Var;
    }

    @Override // c45
    public final y96[] a() {
        y96 a2 = a1g.a(dp0.a);
        y96 a3 = a1g.a(lw3.a);
        v36 v36Var = v36.a;
        return new y96[]{a2, a3, a1g.a(v36Var), a1g.a(v36Var), a1g.a(cv6.a)};
    }

    @Override // y96
    public final void b(s50 s50Var, Object obj) {
        ara araVar = (ara) obj;
        araVar.getClass();
        ypa ypaVar = descriptor;
        s50 a2 = s50Var.a(ypaVar);
        a2.h(ypaVar, 0, dp0.a, araVar.a);
        a2.h(ypaVar, 1, lw3.a, araVar.b);
        v36 v36Var = v36.a;
        a2.h(ypaVar, 2, v36Var, araVar.c);
        a2.h(ypaVar, 3, v36Var, araVar.d);
        a2.h(ypaVar, 4, cv6.a, araVar.e);
        a2.l(ypaVar);
    }

    @Override // y96
    public final Object c(mqh mqhVar) {
        ypa ypaVar = descriptor;
        mqh b = mqhVar.b(ypaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int c = b.c(ypaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                bool = (Boolean) b.j(ypaVar, 0, dp0.a, bool);
                i |= 1;
            } else if (c == 1) {
                d = (Double) b.j(ypaVar, 1, lw3.a, d);
                i |= 2;
            } else if (c == 2) {
                num = (Integer) b.j(ypaVar, 2, v36.a, num);
                i |= 4;
            } else if (c == 3) {
                num2 = (Integer) b.j(ypaVar, 3, v36.a, num2);
                i |= 8;
            } else {
                if (c != 4) {
                    throw new p96(c);
                }
                l = (Long) b.j(ypaVar, 4, cv6.a, l);
                i |= 16;
            }
        }
        b.o(ypaVar);
        return new ara(i, bool, d, num, num2, l);
    }

    @Override // y96
    public final ypa d() {
        return descriptor;
    }
}
