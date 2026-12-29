// default package

import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements re, sbf {
    public final /* synthetic */ gb a;

    public /* synthetic */ va(gb gbVar) {
        this.a = gbVar;
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gu guVar;
        v6f v6fVar = (v6f) obj;
        boolean J = v6fVar.J(ya.class);
        gb gbVar = this.a;
        if (J) {
            String charSequence = v6fVar.m.toString();
            xi7 xi7Var = gbVar.P;
            if (xi7Var != null) {
                xi7Var.a(charSequence);
                return;
            }
            return;
        }
        if (!v6fVar.J(cb.class) || (guVar = gbVar.R) == null) {
            return;
        }
        try {
            guVar.a(gb.a((dc7) v6fVar.I));
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        gb gbVar = this.a;
        gbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        gbVar.x.j3.O(true);
    }
}
