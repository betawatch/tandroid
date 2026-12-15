// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements vd, anc {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ut utVar;
        kic kicVar = (kic) obj;
        boolean J = kicVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = kicVar.m.toString();
            rd rdVar = ibVar.M;
            if (rdVar != null) {
                rdVar.a(charSequence);
                return;
            }
            return;
        }
        if (!kicVar.J(eb.class) || (utVar = ibVar.O) == null) {
            return;
        }
        try {
            utVar.a(ib.a((db7) kicVar.I));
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
