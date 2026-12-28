// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements re, b8f {
    public final /* synthetic */ gb a;

    public /* synthetic */ va(gb gbVar) {
        this.a = gbVar;
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gu guVar;
        d3f d3fVar = (d3f) obj;
        boolean J = d3fVar.J(ya.class);
        gb gbVar = this.a;
        if (J) {
            String charSequence = d3fVar.m.toString();
            sh7 sh7Var = gbVar.P;
            if (sh7Var != null) {
                sh7Var.a(charSequence);
                return;
            }
            return;
        }
        if (!d3fVar.J(cb.class) || (guVar = gbVar.R) == null) {
            return;
        }
        try {
            guVar.a(gb.a((xa7) d3fVar.I));
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        gb gbVar = this.a;
        gbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        gbVar.x.j3.O(true);
    }
}
