// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zk5 extends thc {
    public boolean e;

    @Override // thc
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        sta staVar = (sta) qqd.h.a();
        rta rtaVar = (rta) qqd.i.a();
        arrayList.add(ggc.v(jh6.M0(2131749070, null)));
        ggc y = ggc.y(11, jh6.M0(2131749069, null));
        y.M(staVar == sta.b);
        arrayList.add(y);
        ggc y2 = ggc.y(10, jh6.M0(2131749068, null));
        y2.M(staVar == sta.a);
        arrayList.add(y2);
        arrayList.add(ggc.D(jh6.M0(2131749067, null)));
        arrayList.add(ggc.v(jh6.M0(2131749063, null)));
        ggc y3 = ggc.y(20, jh6.M0(2131749062, null));
        y3.M(rtaVar == rta.a);
        arrayList.add(y3);
        ggc y4 = ggc.y(21, jh6.M0(2131749061, null));
        y4.M(rtaVar == rta.b);
        arrayList.add(y4);
        arrayList.add(ggc.D(null));
        arrayList.add(ggc.v(jh6.M0(2131749066, null)));
        ggc i = ggc.i(30, jh6.M0(2131749065, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(ggc.D(jh6.M0(2131749064, null)));
    }

    @Override // thc
    public final CharSequence b0() {
        return jh6.M0(2131749060, null);
    }

    @Override // thc
    public final void c0(ggc ggcVar, View view) {
        int i = ggcVar.d;
        if (i == 10 || i == 11) {
            qqd.h.b(i == 10 ? sta.a : sta.b);
            e0();
        } else if (i == 20 || i == 21) {
            qqd.i.b(i == 21 ? rta.b : rta.a);
            e0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.h3.O(true);
    }

    @Override // thc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        e0();
        return this.fragmentView;
    }

    @Override // thc
    public final boolean d0(ggc ggcVar, View view) {
        return false;
    }

    public final void e0() {
        qta qtaVar = this.simpleActionBar;
        tta ttaVar = qtaVar.n;
        if (ttaVar != null) {
            qtaVar.removeView(ttaVar);
            qtaVar.n = null;
            qtaVar.s();
            qtaVar.requestLayout();
        }
        this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
