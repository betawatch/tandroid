// default package

import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements we, axc {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        wu wuVar;
        yrc yrcVar = (yrc) obj;
        boolean J = yrcVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = yrcVar.m.toString();
            se seVar = ibVar.P;
            if (seVar != null) {
                seVar.a(charSequence);
                return;
            }
            return;
        }
        if (!yrcVar.J(eb.class) || (wuVar = ibVar.R) == null) {
            return;
        }
        try {
            wuVar.a(ib.a((qh7) yrcVar.I));
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.j3.O(true);
    }
}
