// default package

import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements vd, elc {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tt ttVar;
        sgc sgcVar = (sgc) obj;
        boolean I = sgcVar.I(ab.class);
        ib ibVar = this.a;
        if (I) {
            String charSequence = sgcVar.m.toString();
            rd rdVar = ibVar.M;
            if (rdVar != null) {
                rdVar.a(charSequence);
                return;
            }
            return;
        }
        if (!sgcVar.I(eb.class) || (ttVar = ibVar.O) == null) {
            return;
        }
        try {
            ttVar.a(ib.a((pa7) sgcVar.I));
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.h3.O(true);
    }
}
