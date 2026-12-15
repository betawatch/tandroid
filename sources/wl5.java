// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wl5 extends tjc {
    public boolean e;

    @Override // tjc
    public final void a0(ArrayList arrayList, rjc rjcVar) {
        dva dvaVar = (dva) ssd.h.a();
        cva cvaVar = (cva) ssd.i.a();
        arrayList.add(gic.v(hi6.M0(2131749061, null)));
        gic y = gic.y(11, hi6.M0(2131749060, null));
        y.N(dvaVar == dva.b);
        arrayList.add(y);
        gic y2 = gic.y(10, hi6.M0(2131749059, null));
        y2.N(dvaVar == dva.a);
        arrayList.add(y2);
        arrayList.add(gic.E(hi6.M0(2131749058, null)));
        arrayList.add(gic.v(hi6.M0(2131749054, null)));
        gic y3 = gic.y(20, hi6.M0(2131749053, null));
        y3.N(cvaVar == cva.a);
        arrayList.add(y3);
        gic y4 = gic.y(21, hi6.M0(2131749052, null));
        y4.N(cvaVar == cva.b);
        arrayList.add(y4);
        arrayList.add(gic.E(null));
        arrayList.add(gic.v(hi6.M0(2131749057, null)));
        gic i = gic.i(30, hi6.M0(2131749056, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(gic.E(hi6.M0(2131749055, null)));
    }

    @Override // tjc
    public final CharSequence b0() {
        return hi6.M0(2131749051, null);
    }

    @Override // tjc
    public final void c0(gic gicVar, View view) {
        int i = gicVar.d;
        if (i == 10 || i == 11) {
            ssd.h.b(i == 10 ? dva.a : dva.b);
            e0();
        } else if (i == 20 || i == 21) {
            ssd.i.b(i == 21 ? cva.b : cva.a);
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

    @Override // tjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        e0();
        return this.fragmentView;
    }

    @Override // tjc
    public final boolean d0(gic gicVar, View view) {
        return false;
    }

    public final void e0() {
        bva bvaVar = this.simpleActionBar;
        eva evaVar = bvaVar.n;
        if (evaVar != null) {
            bvaVar.removeView(evaVar);
            bvaVar.n = null;
            bvaVar.r();
            bvaVar.requestLayout();
        }
        this.simpleActionBar.C(1, hi6.M0(2131745586, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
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
