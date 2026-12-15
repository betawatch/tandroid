// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class zaf {
    public static g3e a(kob kobVar) {
        bxd bxdVar = (bxd) cn7.c().a(bxd.class);
        p2f p2fVar = (p2f) bxdVar.a.c(kobVar);
        Executor executor = (Executor) bxdVar.b.a.get();
        muf b = uuf.b();
        g3e g3eVar = new g3e(p2fVar, executor);
        hh4 hh4Var = new hh4();
        hh4Var.c = pkf.b;
        hza hzaVar = new hza((byte) 21, false);
        hzaVar.c = kobVar.a();
        hzaVar.b = glf.b;
        hh4Var.d = new rqf(hzaVar);
        n4c.c(1, new re1(b, new oy(hh4Var, 1), jlf.O4, b.c(), (byte) 5));
        return g3eVar;
    }
}
