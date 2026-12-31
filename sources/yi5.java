// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yi5 extends mgf {
    public boolean e;

    @Override // mgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        k0();
        return this.fragmentView;
    }

    @Override // mgf
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        roa roaVar = (roa) vqg.h.a();
        qoa qoaVar = (qoa) vqg.i.a();
        arrayList.add(aff.v(rf6.M0(2131748982, null)));
        aff y = aff.y(11, rf6.M0(2131748981, null));
        y.N(roaVar == roa.b);
        arrayList.add(y);
        aff y2 = aff.y(10, rf6.M0(2131748980, null));
        y2.N(roaVar == roa.a);
        arrayList.add(y2);
        arrayList.add(aff.E(rf6.M0(2131748979, null)));
        arrayList.add(aff.v(rf6.M0(2131748975, null)));
        aff y3 = aff.y(20, rf6.M0(2131748974, null));
        y3.N(qoaVar == qoa.a);
        arrayList.add(y3);
        aff y4 = aff.y(21, rf6.M0(2131748973, null));
        y4.N(qoaVar == qoa.b);
        arrayList.add(y4);
        arrayList.add(aff.E(null));
        arrayList.add(aff.v(rf6.M0(2131748978, null)));
        aff i = aff.i(30, rf6.M0(2131748977, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(aff.E(rf6.M0(2131748976, null)));
    }

    @Override // mgf
    public final CharSequence f0() {
        return rf6.M0(2131748972, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mgf
    public final void i0(aff affVar, View view) {
        int i = affVar.d;
        if (i == 10 || i == 11) {
            vqg.h.b(i == 10 ? roa.a : roa.b);
            k0();
        } else if (i == 20 || i == 21) {
            vqg.i.b(i == 21 ? qoa.b : qoa.a);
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

    @Override // mgf
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void k0() {
        poa poaVar = this.simpleActionBar;
        soa soaVar = poaVar.n;
        if (soaVar != null) {
            poaVar.removeView(soaVar);
            poaVar.n = null;
            poaVar.t();
            poaVar.requestLayout();
        }
        this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null).a(this.e, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
