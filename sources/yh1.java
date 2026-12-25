// default package

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_checkUsername;
import org.telegram.tlgen.TLMethod_account_reorderUsernames;
import org.telegram.tlgen.TLMethod_account_updateUsername;
import org.telegram.tlgen.TLMethod_bots_reorderUsernames;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yh1 extends e {
    public static final Paint L = new Paint(1);
    public static final Paint M = new Paint(1);
    public static final Paint N = new Paint(1);
    public sh1 H;
    public uh1 I;
    public xh1 J;
    public wh1 K;
    public y3b a;
    public un9 b;
    public rh1 c;
    public boolean d;
    public int e;
    public String f;
    public f31 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public yh1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(uo6.M0(2131743123, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 20));
        this.a = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(m0()));
        if (b2 == null) {
            b2 = l0();
        }
        if (b2 != null) {
            this.r = null;
            if (b2.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= b2.usernames.size()) {
                        break;
                    }
                    TLRPC.TL_username tL_username = b2.usernames.get(i);
                    if (tL_username != null && tL_username.editable) {
                        this.r = tL_username.username;
                        break;
                    }
                    i++;
                }
            }
            String str2 = this.r;
            if (str2 == null && (str = b2.username) != null) {
                this.r = str;
                str2 = str;
            }
            if (str2 == null) {
                this.r = "";
            }
            this.s.clear();
            ArrayList arrayList = this.w;
            arrayList.clear();
            for (int i2 = 0; i2 < b2.usernames.size(); i2++) {
                if (b2.usernames.get(i2).active) {
                    arrayList.add(b2.usernames.get(i2));
                }
            }
            for (int i3 = 0; i3 < b2.usernames.size(); i3++) {
                if (!b2.usernames.get(i3).active) {
                    arrayList.add(b2.usernames.get(i3));
                }
            }
        }
        this.fragmentView = new FrameLayout(context);
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setLayoutManager(new bi6());
        un9 un9Var2 = this.b;
        rh1 rh1Var = new rh1(this);
        this.c = rh1Var;
        un9Var2.setAdapter(rh1Var);
        f8c.J(this.b, d7c.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new j76(new k40(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, eff.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new s8((byte) 21));
        this.b.setOnItemClickListener(new ph1(this));
        cn.h3(new pu0(this, (byte) 26), 40L);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(String str) {
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        wh1 wh1Var = this.K;
        if (wh1Var != null) {
            wh1Var.setVisibility(!TextUtils.isEmpty(str) ? 0 : 8);
            xh1 xh1Var = this.J;
            if (xh1Var != null) {
                int i = xh1.f;
                xh1Var.a();
            }
        }
        f31 f31Var = this.h;
        if (f31Var != null) {
            cn.r(f31Var);
            this.h = null;
            this.f = null;
            if (this.e != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.e, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                wh1 wh1Var2 = this.K;
                if (wh1Var2 != null) {
                    wh1Var2.setText(uo6.M0(2131743105, null));
                    wh1 wh1Var3 = this.K;
                    int i2 = d7c.j7;
                    wh1Var3.setTag(Integer.valueOf(i2));
                    f8c.X(this.K, i2, null);
                    xh1 xh1Var2 = this.J;
                    if (xh1Var2 != null) {
                        int i3 = xh1.f;
                        xh1Var2.a();
                        return false;
                    }
                }
            } else {
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char charAt = str.charAt(i4);
                    if (i4 == 0 && charAt >= '0' && charAt <= '9') {
                        wh1 wh1Var4 = this.K;
                        if (wh1Var4 != null) {
                            wh1Var4.setText(uo6.M0(2131743101, null));
                            wh1 wh1Var5 = this.K;
                            int i5 = d7c.j7;
                            wh1Var5.setTag(Integer.valueOf(i5));
                            f8c.X(this.K, i5, null);
                            xh1 xh1Var3 = this.J;
                            if (xh1Var3 != null) {
                                int i6 = xh1.f;
                                xh1Var3.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        wh1 wh1Var6 = this.K;
                        if (wh1Var6 != null) {
                            wh1Var6.setText(uo6.M0(2131743105, null));
                            wh1 wh1Var7 = this.K;
                            int i7 = d7c.j7;
                            wh1Var7.setTag(Integer.valueOf(i7));
                            f8c.X(this.K, i7, null);
                            xh1 xh1Var4 = this.J;
                            if (xh1Var4 != null) {
                                int i8 = xh1.f;
                                xh1Var4.a();
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (str == null || str.length() < 4) {
            wh1 wh1Var8 = this.K;
            if (wh1Var8 != null) {
                wh1Var8.setText(uo6.M0(2131743103, null));
                wh1 wh1Var9 = this.K;
                int i9 = d7c.j7;
                wh1Var9.setTag(Integer.valueOf(i9));
                f8c.X(this.K, i9, null);
                xh1 xh1Var5 = this.J;
                if (xh1Var5 != null) {
                    int i10 = xh1.f;
                    xh1Var5.a();
                }
            }
        } else {
            if (str.length() <= 32) {
                String str2 = l0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                wh1 wh1Var10 = this.K;
                if (equals) {
                    if (wh1Var10 != null) {
                        wh1Var10.setText(uo6.a0("UsernameAvailable", null, 2131743116, str));
                        wh1 wh1Var11 = this.K;
                        int i11 = d7c.q6;
                        wh1Var11.setTag(Integer.valueOf(i11));
                        f8c.X(this.K, i11, null);
                        xh1 xh1Var6 = this.J;
                        if (xh1Var6 != null) {
                            int i12 = xh1.f;
                            xh1Var6.a();
                        }
                    }
                    return true;
                }
                if (wh1Var10 != null) {
                    wh1Var10.setText(uo6.M0(2131743115, null));
                    wh1 wh1Var12 = this.K;
                    int i13 = d7c.z6;
                    wh1Var12.setTag(Integer.valueOf(i13));
                    f8c.X(this.K, i13, null);
                    xh1 xh1Var7 = this.J;
                    if (xh1Var7 != null) {
                        int i14 = xh1.f;
                        xh1Var7.a();
                    }
                }
                this.f = str;
                f31 f31Var2 = new f31(this, str, (byte) 20);
                this.h = f31Var2;
                cn.h3(f31Var2, 300L);
                return true;
            }
            wh1 wh1Var13 = this.K;
            if (wh1Var13 != null) {
                wh1Var13.setText(uo6.M0(2131743104, null));
                wh1 wh1Var14 = this.K;
                int i15 = d7c.j7;
                wh1Var14.setTag(Integer.valueOf(i15));
                f8c.X(this.K, i15, null);
                xh1 xh1Var8 = this.J;
                if (xh1Var8 != null) {
                    int i16 = xh1.f;
                    xh1Var8.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void k0(boolean z) {
        sh1 sh1Var = this.H;
        if (sh1Var != null) {
            if (!sh1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.H.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.H.a.requestFocus();
            if (z) {
                cn.I3(this.H.a);
            }
        }
    }

    public final TLRPC.User l0() {
        long j = this.y;
        int i = this.currentAccount;
        return j != 0 ? cq7.w1(i).b2(Long.valueOf(j)) : yuc.h(i).f();
    }

    public final long m0() {
        long j = this.y;
        return j != 0 ? j : yuc.h(this.currentAccount).e();
    }

    public final /* synthetic */ void n0(String str) {
        TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
        tLMethod_account_checkUsername.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_checkUsername, new dq0((Object) this, (Object) str, (Object) tLMethod_account_checkUsername, (byte) 11), 2);
    }

    public final /* synthetic */ void o0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (cq7.g1().getBoolean("view_animations", true)) {
            return;
        }
        k0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            k0(false);
        }
    }

    public final void p0(ef efVar, TLRPC.User user) {
        try {
            efVar.dismiss();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        cq7.w1(this.currentAccount).p4(arrayList, false);
        qs7.a0(this.currentAccount).q1(arrayList, null, false, true);
        yuc.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void q0(ef efVar, TLRPC.TL_error tL_error, TLMethod_account_updateUsername tLMethod_account_updateUsername) {
        try {
            efVar.dismiss();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        el.c0(this.currentAccount, tL_error, this, tLMethod_account_updateUsername, new Object[0]);
        t0();
    }

    public final void r0() {
        if (this.y != 0) {
            finishFragment();
            return;
        }
        byte b = 1;
        if (this.r.startsWith("@")) {
            this.r = this.r.substring(1);
        }
        if (!this.r.isEmpty() && !j0(this.r)) {
            t0();
            return;
        }
        TLRPC.User l0 = l0();
        if (getParentActivity() == null || l0 == null) {
            return;
        }
        String p = lvc.p(l0);
        if (p == null) {
            p = "";
        }
        if (p.equals(this.r)) {
            finishFragment();
            return;
        }
        ef efVar = new ef(3, null, getParentActivity());
        TLMethod_account_updateUsername tLMethod_account_updateUsername = new TLMethod_account_updateUsername();
        tLMethod_account_updateUsername.username = this.r;
        v28 f = v28.f(this.currentAccount);
        int i = cq7.A5;
        f.k(2, 1);
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updateUsername, new dq0((Object) this, (Object) efVar, (Object) tLMethod_account_updateUsername, (byte) 10), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        efVar.setOnCancelListener(new bw0(this, sendRequest, b));
        efVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        TLMethod_bots_reorderUsernames tLMethod_bots_reorderUsernames;
        if (this.d) {
            byte b = 0;
            this.d = false;
            ArrayList<String> arrayList3 = new ArrayList<>();
            int i = 0;
            while (true) {
                arrayList = this.s;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((TLRPC.TL_username) arrayList.get(i)).active) {
                    arrayList3.add(((TLRPC.TL_username) arrayList.get(i)).username);
                }
                i++;
            }
            int i2 = 0;
            while (true) {
                arrayList2 = this.w;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (((TLRPC.TL_username) arrayList2.get(i2)).active) {
                    arrayList3.add(((TLRPC.TL_username) arrayList2.get(i2)).username);
                }
                i2++;
            }
            long j = this.y;
            if (j == 0) {
                TLMethod_account_reorderUsernames tLMethod_account_reorderUsernames = new TLMethod_account_reorderUsernames();
                tLMethod_account_reorderUsernames.order = arrayList3;
                tLMethod_bots_reorderUsernames = tLMethod_account_reorderUsernames;
            } else {
                TLMethod_bots_reorderUsernames tLMethod_bots_reorderUsernames2 = new TLMethod_bots_reorderUsernames();
                tLMethod_bots_reorderUsernames2.bot = cq7.w1(this.currentAccount).s1(j);
                tLMethod_bots_reorderUsernames2.order = arrayList3;
                tLMethod_bots_reorderUsernames = tLMethod_bots_reorderUsernames2;
            }
            getConnectionsManager().sendRequest(tLMethod_bots_reorderUsernames, new jj2(b));
            ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
            arrayList4.addAll(arrayList);
            arrayList4.addAll(arrayList2);
            TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(m0()));
            b2.usernames = arrayList4;
            cq7.w1(this.currentAccount).o4(b2, false, true);
        }
    }

    public final void t0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof tr5) && i == 0) {
                cn.F3(((tr5) childAt).getTextView());
            } else if (childAt instanceof xh1) {
                cn.F3(childAt);
            } else if (childAt instanceof sh1) {
                sh1 sh1Var = (sh1) childAt;
                cn.F3(sh1Var.a);
                cn.F3(sh1Var.b);
            }
        }
        sz0.H.a();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(int i, boolean z, boolean z2) {
        TLRPC.TL_username tL_username;
        int min;
        int i2 = i - 4;
        if (i2 >= 0) {
            ArrayList arrayList = this.w;
            if (i2 >= arrayList.size() || (tL_username = (TLRPC.TL_username) arrayList.get(i2)) == null) {
                return;
            }
            tL_username.active = z;
            int i3 = -1;
            if (!z) {
                int i4 = -1;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    if (((TLRPC.TL_username) arrayList.get(i5)).active) {
                        i4 = i5;
                    }
                }
                if (i4 >= 0) {
                    min = Math.min(arrayList.size() - 1, i4 + 1);
                    i3 = min + 4;
                }
                if (this.b != null) {
                }
                if (i3 >= 0) {
                    return;
                } else {
                    return;
                }
            }
            int i6 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    i6 = -1;
                    break;
                } else if (!((TLRPC.TL_username) arrayList.get(i6)).active) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 >= 0) {
                min = Math.max(0, i6 - 1);
                i3 = min + 4;
            }
            if (this.b != null) {
                int i7 = 0;
                while (true) {
                    if (i7 >= this.b.getChildCount()) {
                        break;
                    }
                    View childAt = this.b.getChildAt(i7);
                    this.b.getClass();
                    if (RecyclerView.U(childAt) == i) {
                        if (z2) {
                            cn.D3(childAt);
                        }
                        if (childAt instanceof uh1) {
                            uh1 uh1Var = (uh1) childAt;
                            uh1Var.setLoading(this.x.contains(tL_username.username));
                            TLRPC.TL_username tL_username2 = uh1Var.w;
                            if (tL_username2 != null) {
                                uh1Var.a(tL_username2, uh1Var.x, true, uh1Var.y);
                            }
                        }
                    } else {
                        i7++;
                    }
                }
            }
            if (i3 >= 0 || i == i3) {
                return;
            }
            rh1 rh1Var = this.c;
            int i8 = i3 - 4;
            ArrayList arrayList2 = rh1Var.c.w;
            if (i2 >= arrayList2.size() || i8 >= arrayList2.size()) {
                return;
            }
            arrayList2.add(i8, (TLRPC.TL_username) arrayList2.remove(i2));
            rh1Var.j(i, i3);
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                rh1Var.g(i9 + 4);
            }
        }
    }

    public final void w0(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i) == tL_username) {
                v0(i + 4, z, z2);
                return;
            }
            i++;
        }
    }
}
