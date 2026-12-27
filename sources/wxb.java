// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class wxb extends e implements m28 {
    public final long a;
    public qce b;

    public wxb(long j) {
        super(null);
        this.a = j;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131752408, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 18));
        c5b c5bVar = new c5b(context, null);
        hrd.h(fqd.U6, this.resourceProvider, c5bVar);
        qce qceVar = new qce(this, new thb(this, (byte) 4), new vja(this, (byte) 29), null);
        this.b = qceVar;
        c5bVar.addView(qceVar, hyg.e(-1, -1, q28.D1));
        this.b.z1();
        this.fragmentView = c5bVar;
        return c5bVar;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qce qceVar;
        if (i == q28.R3 && ((Long) objArr[0]).longValue() == this.a && (qceVar = this.b) != null && (qceVar.getAdapter() instanceof kce)) {
            ((kce) this.b.getAdapter()).O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, kce kceVar) {
        zv0 e = bw0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = gj1.b;
            zae M = zae.M(gj1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(zae.p(29));
            arrayList.add(zae.p(29));
            arrayList.add(zae.p(29));
        }
    }

    public final void i0(zae zaeVar) {
        Object obj = zaeVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            kj1.R0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        q28.f(this.currentAccount).b(this, q28.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        q28.f(this.currentAccount).n(this, q28.R3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
