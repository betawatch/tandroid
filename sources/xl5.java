// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xl5 extends vjc {
    public boolean e;

    @Override // vjc
    public final void a0(ArrayList arrayList, tjc tjcVar) {
        eva evaVar = (eva) usd.h.a();
        dva dvaVar = (dva) usd.i.a();
        arrayList.add(iic.v(ii6.M0(2131749061, null)));
        iic y = iic.y(11, ii6.M0(2131749060, null));
        y.N(evaVar == eva.b);
        arrayList.add(y);
        iic y2 = iic.y(10, ii6.M0(2131749059, null));
        y2.N(evaVar == eva.a);
        arrayList.add(y2);
        arrayList.add(iic.E(ii6.M0(2131749058, null)));
        arrayList.add(iic.v(ii6.M0(2131749054, null)));
        iic y3 = iic.y(20, ii6.M0(2131749053, null));
        y3.N(dvaVar == dva.a);
        arrayList.add(y3);
        iic y4 = iic.y(21, ii6.M0(2131749052, null));
        y4.N(dvaVar == dva.b);
        arrayList.add(y4);
        arrayList.add(iic.E(null));
        arrayList.add(iic.v(ii6.M0(2131749057, null)));
        iic i = iic.i(30, ii6.M0(2131749056, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(iic.E(ii6.M0(2131749055, null)));
    }

    @Override // vjc
    public final CharSequence b0() {
        return ii6.M0(2131749051, null);
    }

    @Override // vjc
    public final void c0(iic iicVar, View view) {
        int i = iicVar.d;
        if (i == 10 || i == 11) {
            usd.h.b(i == 10 ? eva.a : eva.b);
            e0();
        } else if (i == 20 || i == 21) {
            usd.i.b(i == 21 ? dva.b : dva.a);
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

    @Override // vjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        e0();
        return this.fragmentView;
    }

    @Override // vjc
    public final boolean d0(iic iicVar, View view) {
        return false;
    }

    public final void e0() {
        cva cvaVar = this.simpleActionBar;
        fva fvaVar = cvaVar.n;
        if (fvaVar != null) {
            cvaVar.removeView(fvaVar);
            cvaVar.n = null;
            cvaVar.r();
            cvaVar.requestLayout();
        }
        this.simpleActionBar.C(1, ii6.M0(2131745586, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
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
