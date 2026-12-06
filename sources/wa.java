// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa implements td, kkc {
    public final /* synthetic */ hb a;

    public /* synthetic */ wa(hb hbVar) {
        this.a = hbVar;
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        nt ntVar;
        yfc yfcVar = (yfc) obj;
        boolean I = yfcVar.I(za.class);
        hb hbVar = this.a;
        if (I) {
            String charSequence = yfcVar.m.toString();
            yt ytVar = hbVar.M;
            if (ytVar != null) {
                ytVar.a(charSequence);
                return;
            }
            return;
        }
        if (!yfcVar.I(db.class) || (ntVar = hbVar.O) == null) {
            return;
        }
        try {
            ntVar.a(hb.a((k97) yfcVar.I));
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        hb hbVar = this.a;
        hbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        hbVar.x.h3.O(true);
    }
}
