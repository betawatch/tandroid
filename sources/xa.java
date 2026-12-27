// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements ve, ohe {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        uu uuVar;
        lce lceVar = (lce) obj;
        boolean J = lceVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = lceVar.m.toString();
            vo7 vo7Var = ibVar.P;
            if (vo7Var != null) {
                vo7Var.a(charSequence);
                return;
            }
            return;
        }
        if (!lceVar.J(eb.class) || (uuVar = ibVar.R) == null) {
            return;
        }
        try {
            uuVar.a(ib.a((vh7) lceVar.I));
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.j3.O(true);
    }
}
