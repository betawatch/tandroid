// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements ve, cge {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        uu uuVar;
        zae zaeVar = (zae) obj;
        boolean J = zaeVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = zaeVar.m.toString();
            ho7 ho7Var = ibVar.P;
            if (ho7Var != null) {
                ho7Var.a(charSequence);
                return;
            }
            return;
        }
        if (!zaeVar.J(eb.class) || (uuVar = ibVar.R) == null) {
            return;
        }
        try {
            uuVar.a(ib.a((hh7) zaeVar.I));
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.j3.O(true);
    }
}
