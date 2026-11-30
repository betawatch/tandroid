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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xe1 extends e {
    public static final Paint I = new Paint(1);
    public static final Paint J = new Paint(1);
    public static final Paint K = new Paint(1);
    public re1 E;
    public te1 F;
    public we1 G;
    public ve1 H;
    public yna a;
    public l99 b;
    public qe1 c;
    public boolean d;
    public int e;
    public String f;
    public a31 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public xe1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public final boolean a0(String str) {
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        ve1 ve1Var = this.H;
        if (ve1Var != null) {
            ve1Var.setVisibility(!TextUtils.isEmpty(str) ? 0 : 8);
            we1 we1Var = this.G;
            if (we1Var != null) {
                int i = we1.f;
                we1Var.a();
            }
        }
        a31 a31Var = this.h;
        if (a31Var != null) {
            gl.r(a31Var);
            this.h = null;
            this.f = null;
            if (this.e != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.e, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                ve1 ve1Var2 = this.H;
                if (ve1Var2 != null) {
                    ve1Var2.setText(sc6.M0(2131743303, null));
                    ve1 ve1Var3 = this.H;
                    int i2 = pqb.p7;
                    ve1Var3.setTag(Integer.valueOf(i2));
                    nrb.X(this.H, i2, null);
                    we1 we1Var2 = this.G;
                    if (we1Var2 != null) {
                        int i3 = we1.f;
                        we1Var2.a();
                        return false;
                    }
                }
            } else {
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char charAt = str.charAt(i4);
                    if (i4 == 0 && charAt >= '0' && charAt <= '9') {
                        ve1 ve1Var4 = this.H;
                        if (ve1Var4 != null) {
                            ve1Var4.setText(sc6.M0(2131743299, null));
                            ve1 ve1Var5 = this.H;
                            int i5 = pqb.p7;
                            ve1Var5.setTag(Integer.valueOf(i5));
                            nrb.X(this.H, i5, null);
                            we1 we1Var3 = this.G;
                            if (we1Var3 != null) {
                                int i6 = we1.f;
                                we1Var3.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        ve1 ve1Var6 = this.H;
                        if (ve1Var6 != null) {
                            ve1Var6.setText(sc6.M0(2131743303, null));
                            ve1 ve1Var7 = this.H;
                            int i7 = pqb.p7;
                            ve1Var7.setTag(Integer.valueOf(i7));
                            nrb.X(this.H, i7, null);
                            we1 we1Var4 = this.G;
                            if (we1Var4 != null) {
                                int i8 = we1.f;
                                we1Var4.a();
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (str == null || str.length() < 4) {
            ve1 ve1Var8 = this.H;
            if (ve1Var8 != null) {
                ve1Var8.setText(sc6.M0(2131743301, null));
                ve1 ve1Var9 = this.H;
                int i9 = pqb.p7;
                ve1Var9.setTag(Integer.valueOf(i9));
                nrb.X(this.H, i9, null);
                we1 we1Var5 = this.G;
                if (we1Var5 != null) {
                    int i10 = we1.f;
                    we1Var5.a();
                }
            }
        } else {
            if (str.length() <= 32) {
                String str2 = c0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                ve1 ve1Var10 = this.H;
                if (equals) {
                    if (ve1Var10 != null) {
                        ve1Var10.setText(sc6.a0("UsernameAvailable", null, 2131743314, str));
                        ve1 ve1Var11 = this.H;
                        int i11 = pqb.w6;
                        ve1Var11.setTag(Integer.valueOf(i11));
                        nrb.X(this.H, i11, null);
                        we1 we1Var6 = this.G;
                        if (we1Var6 != null) {
                            int i12 = we1.f;
                            we1Var6.a();
                        }
                    }
                    return true;
                }
                if (ve1Var10 != null) {
                    ve1Var10.setText(sc6.M0(2131743313, null));
                    ve1 ve1Var12 = this.H;
                    int i13 = pqb.F6;
                    ve1Var12.setTag(Integer.valueOf(i13));
                    nrb.X(this.H, i13, null);
                    we1 we1Var7 = this.G;
                    if (we1Var7 != null) {
                        int i14 = we1.f;
                        we1Var7.a();
                    }
                }
                this.f = str;
                a31 a31Var2 = new a31(this, str, (byte) 17);
                this.h = a31Var2;
                gl.e3(a31Var2, 300L);
                return true;
            }
            ve1 ve1Var13 = this.H;
            if (ve1Var13 != null) {
                ve1Var13.setText(sc6.M0(2131743302, null));
                ve1 ve1Var14 = this.H;
                int i15 = pqb.p7;
                ve1Var14.setTag(Integer.valueOf(i15));
                nrb.X(this.H, i15, null);
                we1 we1Var8 = this.G;
                if (we1Var8 != null) {
                    int i16 = we1.f;
                    we1Var8.a();
                    return false;
                }
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void b0(boolean z) {
        re1 re1Var = this.E;
        if (re1Var != null) {
            if (!re1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.E.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.E.a.requestFocus();
            if (z) {
                gl.F3(this.E.a);
            }
        }
    }

    public final TLRPC.User c0() {
        long j = this.y;
        int i = this.currentAccount;
        return j != 0 ? ce7.s1(i).X1(Long.valueOf(j)) : pdc.h(i).f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(sc6.M0(2131743321, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 19));
        this.a = this.simpleActionBar.u(sc6.M0(2131745666, null));
        TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(d0()));
        if (X1 == null) {
            X1 = c0();
        }
        if (X1 != null) {
            this.r = null;
            if (X1.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= X1.usernames.size()) {
                        break;
                    }
                    TLRPC.TL_username tL_username = X1.usernames.get(i);
                    if (tL_username != null && tL_username.editable) {
                        this.r = tL_username.username;
                        break;
                    }
                    i++;
                }
            }
            String str2 = this.r;
            if (str2 == null && (str = X1.username) != null) {
                this.r = str;
                str2 = str;
            }
            if (str2 == null) {
                this.r = "";
            }
            this.s.clear();
            ArrayList arrayList = this.w;
            arrayList.clear();
            for (int i2 = 0; i2 < X1.usernames.size(); i2++) {
                if (X1.usernames.get(i2).active) {
                    arrayList.add(X1.usernames.get(i2));
                }
            }
            for (int i3 = 0; i3 < X1.usernames.size(); i3++) {
                if (!X1.usernames.get(i3).active) {
                    arrayList.add(X1.usernames.get(i3));
                }
            }
        }
        this.fragmentView = new FrameLayout(context);
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        this.b.setLayoutManager(new a66());
        l99 l99Var2 = this.b;
        qe1 qe1Var = new qe1(this);
        this.c = qe1Var;
        l99Var2.setAdapter(qe1Var);
        nrb.J(this.b, pqb.i6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new mv5(new r10(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, que.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new p8((byte) 23));
        this.b.setOnItemClickListener(new oe1(this));
        gl.e3(new fv0(this, (byte) 23), 40L);
        return this.fragmentView;
    }

    public final long d0() {
        long j = this.y;
        return j != 0 ? j : pdc.h(this.currentAccount).e();
    }

    public final /* synthetic */ void e0(String str) {
        TL_account.checkUsername checkusername = new TL_account.checkUsername();
        checkusername.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(checkusername, new fn0((Object) this, (Object) str, (Object) checkusername, (byte) 11), 2);
    }

    public final /* synthetic */ void f0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void g0(hd hdVar, TLRPC.User user) {
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        ce7.s1(this.currentAccount).j4(arrayList, false);
        rg7.a0(this.currentAccount).n1(arrayList, null, false, true);
        pdc.h(this.currentAccount).u(true);
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(hd hdVar, TLRPC.TL_error tL_error, TL_account.updateUsername updateusername) {
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        ij.c0(this.currentAccount, tL_error, this, updateusername, new Object[0]);
        k0();
    }

    public final void i0() {
        if (this.y != 0) {
            finishFragment();
            return;
        }
        byte b = 1;
        if (this.r.startsWith("@")) {
            this.r = this.r.substring(1);
        }
        if (!this.r.isEmpty() && !a0(this.r)) {
            k0();
            return;
        }
        TLRPC.User c0 = c0();
        if (getParentActivity() == null || c0 == null) {
            return;
        }
        String p = cec.p(c0);
        if (p == null) {
            p = "";
        }
        if (p.equals(this.r)) {
            finishFragment();
            return;
        }
        hd hdVar = new hd(3, null, getParentActivity());
        TL_account.updateUsername updateusername = new TL_account.updateUsername();
        updateusername.username = this.r;
        ep7 f = ep7.f(this.currentAccount);
        int i = ce7.s5;
        f.k(2, 1);
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateusername, new fn0((Object) this, (Object) hdVar, (Object) updateusername, (byte) 10), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        hdVar.setOnCancelListener(new gt0(this, sendRequest, b));
        hdVar.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        TL_bots.reorderUsernames reorderusernames;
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
                TL_account.reorderUsernames reorderusernames2 = new TL_account.reorderUsernames();
                reorderusernames2.order = arrayList3;
                reorderusernames = reorderusernames2;
            } else {
                TL_bots.reorderUsernames reorderusernames3 = new TL_bots.reorderUsernames();
                reorderusernames3.bot = ce7.s1(this.currentAccount).o1(j);
                reorderusernames3.order = arrayList3;
                reorderusernames = reorderusernames3;
            }
            getConnectionsManager().sendRequest(reorderusernames, new gf2(b));
            ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
            arrayList4.addAll(arrayList);
            arrayList4.addAll(arrayList2);
            TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(d0()));
            X1.usernames = arrayList4;
            ce7.s1(this.currentAccount).i4(X1, false, true);
        }
    }

    public final void k0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof kg5) && i == 0) {
                gl.C3(((kg5) childAt).getTextView());
            } else if (childAt instanceof we1) {
                gl.C3(childAt);
            } else if (childAt instanceof re1) {
                re1 re1Var = (re1) childAt;
                gl.C3(re1Var.a);
                gl.C3(re1Var.b);
            }
        }
        yw0.E.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(int i, boolean z, boolean z2) {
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
                    if (RecyclerView.S(childAt) == i) {
                        if (z2) {
                            gl.A3(childAt);
                        }
                        if (childAt instanceof te1) {
                            te1 te1Var = (te1) childAt;
                            te1Var.setLoading(this.x.contains(tL_username.username));
                            TLRPC.TL_username tL_username2 = te1Var.w;
                            if (tL_username2 != null) {
                                te1Var.a(tL_username2, te1Var.x, true, te1Var.y);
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
            qe1 qe1Var = this.c;
            int i8 = i3 - 4;
            ArrayList arrayList2 = qe1Var.c.w;
            if (i2 >= arrayList2.size() || i8 >= arrayList2.size()) {
                return;
            }
            arrayList2.add(i8, (TLRPC.TL_username) arrayList2.remove(i2));
            qe1Var.j(i, i3);
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                qe1Var.g(i9 + 4);
            }
        }
    }

    public final void m0(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i) == tL_username) {
                l0(i + 4, z, z2);
                return;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (ce7.e1().getBoolean("view_animations", true)) {
            return;
        }
        b0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            b0(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
