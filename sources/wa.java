// default package

import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa implements ud, vkc {
    public final /* synthetic */ hb a;

    public /* synthetic */ wa(hb hbVar) {
        this.a = hbVar;
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tt ttVar;
        ggc ggcVar = (ggc) obj;
        boolean I = ggcVar.I(za.class);
        hb hbVar = this.a;
        if (I) {
            String charSequence = ggcVar.m.toString();
            qd qdVar = hbVar.M;
            if (qdVar != null) {
                qdVar.a(charSequence);
                return;
            }
            return;
        }
        if (!ggcVar.I(db.class) || (ttVar = hbVar.O) == null) {
            return;
        }
        try {
            ttVar.a(hb.a((ca7) ggcVar.I));
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        hb hbVar = this.a;
        hbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        hbVar.x.h3.O(true);
    }
}
