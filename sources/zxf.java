// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zxf implements oxf {
    public final m96 a;
    public final ixf b;

    public zxf(Context context, ixf ixfVar) {
        this.b = ixfVar;
        z61 z61Var = z61.e;
        iic.b(context);
        fic c = iic.a().c(z61Var);
        if (z61.d.contains(new m64("json"))) {
            new m96(new lhf(c, (byte) 6));
        }
        this.a = new m96(new lhf(c, (byte) 7));
    }

    @Override // oxf
    public final void a(oy oyVar) {
        this.b.getClass();
        ((hic) this.a.get()).a(oyVar.b ? ya0.a(oyVar.k()) : new ya0(null, oyVar.k(), fx8.b, null), new gic((byte) 0));
    }
}
