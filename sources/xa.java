// default package

import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa implements te, vjf {
    public final /* synthetic */ ib a;

    public /* synthetic */ xa(ib ibVar) {
        this.a = ibVar;
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hu huVar;
        zef zefVar = (zef) obj;
        boolean J = zefVar.J(ab.class);
        ib ibVar = this.a;
        if (J) {
            String charSequence = zefVar.m.toString();
            ec7 ec7Var = ibVar.P;
            if (ec7Var != null) {
                ec7Var.a(charSequence);
                return;
            }
            return;
        }
        if (!zefVar.J(eb.class) || (huVar = ibVar.R) == null) {
            return;
        }
        try {
            huVar.a(ib.a((n57) zefVar.I));
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        ib ibVar = this.a;
        ibVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ibVar.x.j3.O(true);
    }
}
