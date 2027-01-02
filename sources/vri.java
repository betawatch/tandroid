// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vri implements kri {
    public final r36 a;
    public final eri b;

    public vri(Context context, eri eriVar) {
        this.b = eriVar;
        s61 s61Var = s61.e;
        pcf.b(context);
        ncf c = pcf.a().c(s61Var);
        if (s61.d.contains(new g34("json"))) {
            new r36(new mbi(c, (byte) 6));
        }
        this.a = new r36(new mbi(c, (byte) 7));
    }

    @Override // kri
    public final void a(xy xyVar) {
        this.b.getClass();
        ((ocf) this.a.get()).a(xyVar.b ? lb0.a(xyVar.k()) : new lb0(null, xyVar.k(), uo8.b, null), new o7f((byte) 10));
    }
}
