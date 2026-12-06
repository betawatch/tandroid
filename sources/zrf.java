// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zrf implements orf {
    public final u66 a;
    public final irf b;

    public zrf(Context context, irf irfVar) {
        this.b = irfVar;
        u61 u61Var = u61.e;
        adc.b(context);
        ycc c = adc.a().c(u61Var);
        if (u61.d.contains(new v54("json"))) {
            new u66(new mbf(c, (byte) 6));
        }
        this.a = new u66(new mbf(c, (byte) 7));
    }

    @Override // orf
    public final void a(jy jyVar) {
        this.b.getClass();
        ((zcc) this.a.get()).a(jyVar.b ? sa0.a(jyVar.k()) : new sa0(null, jyVar.k(), mt8.b, null), new fpb((byte) 26));
    }
}
