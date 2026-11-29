// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class w2f {
    public static lvd a(ehb ehbVar) {
        gpd gpdVar = (gpd) ni7.c().a(gpd.class);
        vue vueVar = (vue) gpdVar.a.c(ehbVar);
        Executor executor = (Executor) gpdVar.b.a.get();
        rmf b = zmf.b();
        lvd lvdVar = new lvd(vueVar, executor);
        q0c q0cVar = new q0c();
        q0cVar.c = vcf.b;
        ufb ufbVar = new ufb((byte) 20, false);
        ufbVar.c = ehbVar.a();
        ufbVar.b = mdf.b;
        q0cVar.d = new xif(ufbVar);
        yqb.c(1, new ee1(b, new ry(q0cVar, 1), pdf.O4, b.c(), (byte) 4));
        return lvdVar;
    }
}
