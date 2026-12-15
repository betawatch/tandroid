// default package

import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements vd, vmc {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ut utVar;
        gic gicVar = (gic) obj;
        boolean J = gicVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = gicVar.m.toString();
            rd rdVar = ibVar.M;
            if (rdVar != null) {
                rdVar.a(charSequence);
                return;
            }
            return;
        }
        if (!gicVar.J(eb.class) || (utVar = ibVar.O) == null) {
            return;
        }
        try {
            utVar.a(ib.a((ab7) gicVar.I));
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.h3.O(true);
    }
}
