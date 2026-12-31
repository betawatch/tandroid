// default package

import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements te, wjf {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hu huVar;
        aff affVar = (aff) obj;
        boolean J = affVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = affVar.m.toString();
            se7 se7Var = ibVar.P;
            if (se7Var != null) {
                se7Var.a(charSequence);
                return;
            }
            return;
        }
        if (!affVar.J(eb.class) || (huVar = ibVar.R) == null) {
            return;
        }
        try {
            huVar.a(ib.a((z77) affVar.I));
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.j3.O(true);
    }
}
