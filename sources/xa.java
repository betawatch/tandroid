// default package

import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements vd, xmc {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ut utVar;
        iic iicVar = (iic) obj;
        boolean J = iicVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = iicVar.m.toString();
            rd rdVar = ibVar.M;
            if (rdVar != null) {
                rdVar.a(charSequence);
                return;
            }
            return;
        }
        if (!iicVar.J(eb.class) || (utVar = ibVar.O) == null) {
            return;
        }
        try {
            utVar.a(ib.a((bb7) iicVar.I));
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.h3.O(true);
    }
}
