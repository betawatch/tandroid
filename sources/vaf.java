// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class vaf {
    public static c3e a(fob fobVar) {
        xwd xwdVar = (xwd) zm7.c().a(xwd.class);
        l2f l2fVar = (l2f) xwdVar.a.c(fobVar);
        Executor executor = (Executor) xwdVar.b.a.get();
        iuf b = quf.b();
        c3e c3eVar = new c3e(l2fVar, executor);
        gh4 gh4Var = new gh4();
        gh4Var.c = lkf.b;
        eza ezaVar = new eza((byte) 21, false);
        ezaVar.c = fobVar.a();
        ezaVar.b = clf.b;
        gh4Var.d = new nqf(ezaVar);
        j4c.c(1, new re1(b, new oy(gh4Var, 1), flf.O4, b.c(), (byte) 5));
        return c3eVar;
    }
}
