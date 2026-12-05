// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class z7f {
    public static k0e a(nlb nlbVar) {
        fud fudVar = (fud) al7.c().a(fud.class);
        tze tzeVar = (tze) fudVar.a.c(nlbVar);
        Executor executor = (Executor) fudVar.b.a.get();
        orf b = wrf.b();
        k0e k0eVar = new k0e(tzeVar, executor);
        jg4 jg4Var = new jg4();
        jg4Var.c = shf.b;
        wqb wqbVar = new wqb((byte) 18, false);
        wqbVar.c = nlbVar.a();
        wqbVar.b = jif.b;
        jg4Var.d = new unf(wqbVar);
        wub.c(1, new ee1(b, new ey(jg4Var, 1), mif.O4, b.c(), (byte) 5));
        return k0eVar;
    }
}
