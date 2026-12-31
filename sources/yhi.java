// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yhi implements fhi {
    public final w56 a;
    public final pgi b;

    public yhi(Context context, pgi pgiVar) {
        this.b = pgiVar;
        y61 y61Var = y61.e;
        ocf.b(context);
        mcf c = ocf.a().c(y61Var);
        if (y61.d.contains(new y44("json"))) {
            new w56(new sbi(c, (byte) 4));
        }
        this.a = new w56(new sbi(c, (byte) 5));
    }

    @Override // fhi
    public final void a(yy yyVar) {
        this.b.getClass();
        ((ncf) this.a.get()).a(yyVar.b ? mb0.a(yyVar.l()) : new mb0(null, yyVar.l(), xr8.b, null), new v8f((byte) 8));
    }
}
