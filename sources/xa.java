// default package

import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements vd, omc {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ut utVar;
        zhc zhcVar = (zhc) obj;
        boolean J = zhcVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = zhcVar.m.toString();
            rd rdVar = ibVar.M;
            if (rdVar != null) {
                rdVar.a(charSequence);
                return;
            }
            return;
        }
        if (!zhcVar.J(eb.class) || (utVar = ibVar.O) == null) {
            return;
        }
        try {
            utVar.a(ib.a((xa7) zhcVar.I));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.h3.O(true);
    }
}
