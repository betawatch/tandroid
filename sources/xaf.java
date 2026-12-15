// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class xaf {
    public static e3e a(iob iobVar) {
        zwd zwdVar = (zwd) an7.c().a(zwd.class);
        n2f n2fVar = (n2f) zwdVar.a.c(iobVar);
        Executor executor = (Executor) zwdVar.b.a.get();
        kuf b = suf.b();
        e3e e3eVar = new e3e(n2fVar, executor);
        hh4 hh4Var = new hh4();
        hh4Var.c = nkf.b;
        fza fzaVar = new fza((byte) 21, false);
        fzaVar.c = iobVar.a();
        fzaVar.b = elf.b;
        hh4Var.d = new pqf(fzaVar);
        l4c.c(1, new re1(b, new oy(hh4Var, 1), hlf.O4, b.c(), (byte) 5));
        return e3eVar;
    }
}
