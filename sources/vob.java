// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class vob extends e implements kv7 {
    public final long a;
    public pjc b;

    public vob(long j) {
        super(null);
        this.a = j;
    }

    public final void a0(ArrayList arrayList, kjc kjcVar) {
        ru0 e = tu0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = vh1.b;
            zhc M = zhc.M(vh1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(zhc.p(29));
            arrayList.add(zhc.p(29));
            arrayList.add(zhc.p(29));
        }
    }

    public final void b0(zhc zhcVar) {
        Object obj = zhcVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            zh1.K0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fi6.M0(2131752440, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 18));
        jwa jwaVar = new jwa(context, null);
        xyb.h(vxb.U6, this.resourceProvider, jwaVar);
        pjc pjcVar = new pjc(this, new c9b(this, (byte) 4), new jpa(this, (byte) 24), null);
        this.b = pjcVar;
        jwaVar.addView(pjcVar, x2f.e(-1, -1, ov7.D1));
        this.b.y1();
        this.fragmentView = jwaVar;
        return jwaVar;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pjc pjcVar;
        if (i == ov7.O3 && ((Long) objArr[0]).longValue() == this.a && (pjcVar = this.b) != null && (pjcVar.getAdapter() instanceof kjc)) {
            ((kjc) this.b.getAdapter()).O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ov7.f(this.currentAccount).b(this, ov7.O3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ov7.f(this.currentAccount).n(this, ov7.O3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
