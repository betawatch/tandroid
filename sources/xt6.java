// default package

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xt6 extends e {
    public w92 a;
    public bn9 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.j7));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(on6.M0(2131748423, null));
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 6));
        this.a = new w92(this, context, (byte) 6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new ug6(1, false));
        frameLayout.addView(this.b, zdf.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new wt6(this));
        this.b.y1();
        this.b.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    public final void g0(int i) {
        Integer num = null;
        if (i == this.c) {
            int i2 = 0;
            for (int i3 = 3; i3 >= 0; i3--) {
                if (!ztc.h(i3).o()) {
                    i2++;
                    if (num == null) {
                        num = Integer.valueOf(i3);
                    }
                }
            }
            if (!ztc.n()) {
                i2--;
            }
            if (i2 > 0 && num != null) {
                presentFragment(new ut6(num.intValue()));
                return;
            } else {
                if (ztc.n()) {
                    return;
                }
                showDialog(new ig6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (i == this.d) {
            presentFragment(PasscodeActivity.u0());
            return;
        }
        if (i == this.e) {
            presentFragment(new c91());
            return;
        }
        if (i == this.f) {
            presentFragment(new x8(3));
            return;
        }
        if (i == this.h) {
            showDialog(ek.R(this, null));
            return;
        }
        if (i != this.r || getParentActivity() == null) {
            return;
        }
        ee eeVar = new ee(3, null, getParentActivity());
        eeVar.r(500L);
        int i4 = this.currentAccount;
        ps6 ps6Var = new ps6(this, eeVar, (byte) 7);
        c[] cVarArr = c.U;
        if (ep7.s1(i4).q4.x0.f) {
            cm.f3(new k43(i4, ps6Var, (byte) 13));
        } else {
            ps6Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(ee eeVar) {
        long j;
        eeVar.dismiss();
        if (ep7.s1(this.currentAccount).q4.x0.f) {
            c D = c.D(this.currentAccount);
            if (D.A() > 0) {
                TL_wallet.WalletState walletState = D.e;
                if (!(!(walletState instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState).backup_enabled) && !D.f()) {
                    j = D.A();
                    for (od5 od5Var : D.L) {
                        if (!od5Var.e && !od5Var.d) {
                            long j2 = od5Var.c;
                            if (j2 > 0) {
                                j += j2;
                            }
                        }
                    }
                }
            }
            j = 0;
            while (r10.hasNext()) {
            }
        } else {
            j = 0;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.V = on6.M0(2131748425, null);
        alertDialog$Builder.a.X = cm.V2(j > 0 ? on6.a0(null, null, 2131754066, c.w(j, false)) : on6.M0(2131754067, null));
        alertDialog$Builder.j(on6.M0(2131748425, null), new wt6(this));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final /* synthetic */ void i0() {
        ep7.s1(this.currentAccount).K3(1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        bw3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        this.w = 1;
        if (ztc.c() < 4) {
            int i = this.w;
            this.w = i + 1;
            this.c = i;
        } else {
            this.c = -1;
        }
        if (hwa.r.length() <= 0) {
            int i2 = this.w;
            this.w = i2 + 1;
            this.d = i2;
        } else {
            this.d = -1;
        }
        int i3 = this.w;
        this.e = i3;
        this.f = i3 + 1;
        this.h = i3 + 2;
        this.n = i3 + 3;
        this.r = i3 + 4;
        this.w = i3 + 6;
        this.s = i3 + 5;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        w92 w92Var = this.a;
        if (w92Var != null) {
            w92Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
