// default package

import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements wd, wvc {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        wt wtVar;
        zqc zqcVar = (zqc) obj;
        boolean J = zqcVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = zqcVar.m.toString();
            sd sdVar = ibVar.P;
            if (sdVar != null) {
                sdVar.a(charSequence);
                return;
            }
            return;
        }
        if (!zqcVar.J(eb.class) || (wtVar = ibVar.R) == null) {
            return;
        }
        try {
            wtVar.a(ib.a((ug7) zqcVar.I));
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.k3.O(true);
    }
}
