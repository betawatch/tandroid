// default package

import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zcc {
    public final wb0 a;
    public final String b;
    public final v54 c;
    public final qac d;
    public final adc e;

    public zcc(wb0 wb0Var, String str, v54 v54Var, qac qacVar, adc adcVar) {
        this.a = wb0Var;
        this.b = str;
        this.c = v54Var;
        this.d = qacVar;
        this.e = adcVar;
    }

    public final void a(sa0 sa0Var, bdc bdcVar) {
        qac qacVar = this.d;
        if (qacVar == null) {
            i8d.i("Null transformer");
            return;
        }
        adc adcVar = this.e;
        we3 we3Var = adcVar.c;
        wb0 b = this.a.b(sa0Var.c);
        ta0 ta0Var = new ta0();
        ta0Var.h = new HashMap();
        ta0Var.f = Long.valueOf(adcVar.a.d());
        ta0Var.g = Long.valueOf(adcVar.b.d());
        ta0Var.a = this.b;
        ta0Var.e = new r54(this.c, (byte[]) qacVar.apply(sa0Var.b));
        ta0Var.c = sa0Var.a;
        mb0 mb0Var = sa0Var.d;
        if (mb0Var != null) {
            ta0Var.d = mb0Var.a;
        }
        we3Var.b.execute(new jp1(we3Var, b, bdcVar, ta0Var.b(), (byte) 12));
    }
}
