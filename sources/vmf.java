// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class vmf {
    public static tee a(gxb gxbVar) {
        o8e o8eVar = (o8e) rt7.c().a(o8e.class);
        aef aefVar = (aef) o8eVar.a.c(gxbVar);
        Executor executor = (Executor) o8eVar.b.a.get();
        v5g b = d6g.b();
        tee teeVar = new tee(aefVar, executor);
        ehc ehcVar = new ehc((byte) 4);
        ehcVar.d = awf.b;
        f5b f5bVar = new f5b((byte) 22, false);
        f5bVar.c = gxbVar.a();
        f5bVar.b = rwf.b;
        ehcVar.e = new b2g(f5bVar);
        u9e.a(1, new gg1(b, new tz(ehcVar, 1), uwf.R4, b.c(), (byte) 5));
        return teeVar;
    }
}
