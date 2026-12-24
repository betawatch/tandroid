// default package

import java.io.Serializable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements vd, aqc {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ut utVar;
        ykc ykcVar = (ykc) obj;
        boolean J = ykcVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = ykcVar.m.toString();
            rd rdVar = ibVar.M;
            if (rdVar != null) {
                rdVar.a(charSequence);
                return;
            }
            return;
        }
        if (!ykcVar.J(eb.class) || (utVar = ibVar.O) == null) {
            return;
        }
        try {
            utVar.a(ib.a((fc7) ykcVar.I));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.g3.O(true);
    }
}
