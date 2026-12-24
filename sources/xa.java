// default package

import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements we, iyc {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        wu wuVar;
        htc htcVar = (htc) obj;
        boolean J = htcVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = htcVar.m.toString();
            se seVar = ibVar.P;
            if (seVar != null) {
                seVar.a(charSequence);
                return;
            }
            return;
        }
        if (!htcVar.J(eb.class) || (wuVar = ibVar.R) == null) {
            return;
        }
        try {
            wuVar.a(ib.a((fi7) htcVar.I));
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.j3.O(true);
    }
}
