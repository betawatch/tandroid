// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zl5 extends xjc {
    public boolean e;

    @Override // xjc
    public final void a0(ArrayList arrayList, vjc vjcVar) {
        gva gvaVar = (gva) wsd.h.a();
        fva fvaVar = (fva) wsd.i.a();
        arrayList.add(kic.v(ki6.M0(2131749061, null)));
        kic y = kic.y(11, ki6.M0(2131749060, null));
        y.N(gvaVar == gva.b);
        arrayList.add(y);
        kic y2 = kic.y(10, ki6.M0(2131749059, null));
        y2.N(gvaVar == gva.a);
        arrayList.add(y2);
        arrayList.add(kic.E(ki6.M0(2131749058, null)));
        arrayList.add(kic.v(ki6.M0(2131749054, null)));
        kic y3 = kic.y(20, ki6.M0(2131749053, null));
        y3.N(fvaVar == fva.a);
        arrayList.add(y3);
        kic y4 = kic.y(21, ki6.M0(2131749052, null));
        y4.N(fvaVar == fva.b);
        arrayList.add(y4);
        arrayList.add(kic.E(null));
        arrayList.add(kic.v(ki6.M0(2131749057, null)));
        kic i = kic.i(30, ki6.M0(2131749056, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(kic.E(ki6.M0(2131749055, null)));
    }

    @Override // xjc
    public final CharSequence b0() {
        return ki6.M0(2131749051, null);
    }

    @Override // xjc
    public final void c0(kic kicVar, View view) {
        int i = kicVar.d;
        if (i == 10 || i == 11) {
            wsd.h.b(i == 10 ? gva.a : gva.b);
            e0();
        } else if (i == 20 || i == 21) {
            wsd.i.b(i == 21 ? fva.b : fva.a);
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

    @Override // xjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        e0();
        return this.fragmentView;
    }

    @Override // xjc
    public final boolean d0(kic kicVar, View view) {
        return false;
    }

    public final void e0() {
        eva evaVar = this.simpleActionBar;
        hva hvaVar = evaVar.n;
        if (hvaVar != null) {
            evaVar.removeView(hvaVar);
            evaVar.n = null;
            evaVar.r();
            evaVar.requestLayout();
        }
        this.simpleActionBar.C(1, ki6.M0(2131745586, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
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
