// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yr5 extends uuc {
    public boolean e;

    @Override // uuc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        k0();
        return this.fragmentView;
    }

    @Override // uuc
    public final void g0(ArrayList arrayList, suc sucVar) {
        x4b x4bVar = (x4b) s5e.h.a();
        w4b w4bVar = (w4b) s5e.i.a();
        arrayList.add(htc.v(xo6.M0(2131748979, null)));
        htc y = htc.y(11, xo6.M0(2131748978, null));
        y.N(x4bVar == x4b.b);
        arrayList.add(y);
        htc y2 = htc.y(10, xo6.M0(2131748977, null));
        y2.N(x4bVar == x4b.a);
        arrayList.add(y2);
        arrayList.add(htc.E(xo6.M0(2131748976, null)));
        arrayList.add(htc.v(xo6.M0(2131748972, null)));
        htc y3 = htc.y(20, xo6.M0(2131748971, null));
        y3.N(w4bVar == w4b.a);
        arrayList.add(y3);
        htc y4 = htc.y(21, xo6.M0(2131748970, null));
        y4.N(w4bVar == w4b.b);
        arrayList.add(y4);
        arrayList.add(htc.E(null));
        arrayList.add(htc.v(xo6.M0(2131748975, null)));
        htc i = htc.i(30, xo6.M0(2131748974, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(htc.E(xo6.M0(2131748973, null)));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // uuc
    public final CharSequence h0() {
        return xo6.M0(2131748969, null);
    }

    @Override // uuc
    public final void i0(htc htcVar, View view) {
        int i = htcVar.d;
        if (i == 10 || i == 11) {
            s5e.h.b(i == 10 ? x4b.a : x4b.b);
            k0();
        } else if (i == 20 || i == 21) {
            s5e.i.b(i == 21 ? w4b.b : w4b.a);
            k0();
        } else {
            if (i != 30) {
                return;
            }
            this.e = !this.e;
            this.simpleActionBar.getDoneButton().a(this.e, true);
        }
        this.a.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // uuc
    public final boolean j0(htc htcVar, View view) {
        return false;
    }

    public final void k0() {
        v4b v4bVar = this.simpleActionBar;
        y4b y4bVar = v4bVar.n;
        if (y4bVar != null) {
            v4bVar.removeView(y4bVar);
            v4bVar.n = null;
            v4bVar.s();
            v4bVar.requestLayout();
        }
        this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
