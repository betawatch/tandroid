// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wj5 extends jhc {
    public boolean e;

    @Override // jhc
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        cta ctaVar = (cta) eqd.i.a();
        bta btaVar = (bta) eqd.j.a();
        arrayList.add(yfc.v(fg6.M0(2131749087, null)));
        yfc y = yfc.y(11, fg6.M0(2131749086, null));
        y.M(ctaVar == cta.b);
        arrayList.add(y);
        yfc y2 = yfc.y(10, fg6.M0(2131749085, null));
        y2.M(ctaVar == cta.a);
        arrayList.add(y2);
        arrayList.add(yfc.D(fg6.M0(2131749084, null)));
        arrayList.add(yfc.v(fg6.M0(2131749080, null)));
        yfc y3 = yfc.y(20, fg6.M0(2131749079, null));
        y3.M(btaVar == bta.a);
        arrayList.add(y3);
        yfc y4 = yfc.y(21, fg6.M0(2131749078, null));
        y4.M(btaVar == bta.b);
        arrayList.add(y4);
        arrayList.add(yfc.D(null));
        arrayList.add(yfc.v(fg6.M0(2131749083, null)));
        yfc i = yfc.i(30, fg6.M0(2131749082, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(yfc.D(fg6.M0(2131749081, null)));
    }

    @Override // jhc
    public final CharSequence a0() {
        return fg6.M0(2131749077, null);
    }

    @Override // jhc
    public final void b0(yfc yfcVar, View view) {
        int i = yfcVar.d;
        if (i == 10 || i == 11) {
            eqd.i.b(i == 10 ? cta.a : cta.b);
            d0();
        } else if (i == 20 || i == 21) {
            eqd.j.b(i == 21 ? bta.b : bta.a);
            d0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.h3.O(true);
    }

    @Override // jhc
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override // jhc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        ata ataVar = this.simpleActionBar;
        dta dtaVar = ataVar.n;
        if (dtaVar != null) {
            ataVar.removeView(dtaVar);
            ataVar.n = null;
            ataVar.s();
            ataVar.requestLayout();
        }
        this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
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
