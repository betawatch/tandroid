// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vf1 extends e {
    public n51 a;
    public ax3 b;
    public fva c;
    public k7a d;
    public ayb e;
    public int f;

    public final void a0() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            gy0.E.a();
            n51 n51Var = this.a;
            int i = -this.f;
            this.f = i;
            bm.D3(i, n51Var, null);
            return;
        }
        TLRPC.User f = glc.h(this.currentAccount).f();
        if (f != null && this.b.getText() != null && this.a.getText() != null) {
            String charSequence = this.a.getText().toString();
            String charSequence2 = this.b.getText().toString();
            String str2 = f.first_name;
            if (str2 == null || !str2.equals(charSequence) || (str = f.last_name) == null || !str.equals(charSequence2)) {
                TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                updateprofile.flags = 3;
                updateprofile.first_name = charSequence;
                f.first_name = charSequence;
                updateprofile.last_name = charSequence2;
                f.last_name = charSequence2;
                TLRPC.User X1 = mj7.s1(this.currentAccount).X1(Long.valueOf(glc.h(this.currentAccount).e()));
                if (X1 != null) {
                    X1.first_name = updateprofile.first_name;
                    X1.last_name = updateprofile.last_name;
                }
                glc.h(this.currentAccount).u(true);
                sv7.f(this.currentAccount).k(sv7.l0, new Object[0]);
                sv7.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new eh2((byte) 0));
            }
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.U6));
        hashSet.add(Integer.valueOf(eyb.X5));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.B6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        n51 n51Var;
        ayb aybVar = this.e;
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ii6.M0(2131751223, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 19));
        this.c = this.simpleActionBar.C(1, ii6.M0(2131751313, null), null, null);
        TLRPC.User X1 = mj7.s1(this.currentAccount).X1(Long.valueOf(glc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = glc.h(this.currentAccount).f();
        }
        TLRPC.User user = X1;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(context, (byte) 9);
        u1Var.setOrientation(1);
        k7a k7aVar = new k7a(context, u1Var, aybVar, false);
        this.d = k7aVar;
        k7aVar.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        gzb.h(eyb.U6, aybVar, this.d);
        this.d.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, j3f.c(-1.0f, -1));
        n51 n51Var2 = new n51(this, context, ii6.M0(2131750648, null), aybVar);
        this.a = n51Var2;
        int i = eyb.X5;
        gzb.h(i, aybVar, n51Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new t6(this, (byte) 3));
        u1Var.addView(this.a, j3f.o(-1, -2));
        ax3 ax3Var = new ax3(context, ii6.M0(2131748750, null), false, false, -1, this.e);
        this.b = ax3Var;
        gzb.h(i, aybVar, ax3Var);
        this.b.d.setInputType(49153);
        this.b.d(new uf1(this, b));
        u1Var.addView(this.b, j3f.o(-1, -2));
        if (user != null) {
            this.a.setText(user.first_name);
            zw3 zw3Var = this.a.d;
            zw3Var.setSelection(zw3Var.length());
            this.b.setText(user.last_name);
        }
        fva fvaVar = this.c;
        if (fvaVar != null && (n51Var = this.a) != null) {
            fvaVar.a(!TextUtils.isEmpty(n51Var.getText()), false);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ayb getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final k7a getScrollViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pdd onInsetsInternal(View view, pdd pddVar) {
        pdd onInsetsInternal = super.onInsetsInternal(view, pddVar);
        int i = pddVar.a.f(8).d;
        k7a k7aVar = this.d;
        if (k7aVar != null && i > this.mSystemInsets.d) {
            k7aVar.setPadding(k7aVar.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (mj7.e1().getBoolean("view_animations", true)) {
            return;
        }
        this.a.d.requestFocus();
        bm.H3(this.a.d);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            bm.g3(new uf1(this, (byte) 0), 100L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
