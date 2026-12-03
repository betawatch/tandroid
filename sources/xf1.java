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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xf1 extends e {
    public static final Paint I = new Paint(1);
    public static final Paint J = new Paint(1);
    public static final Paint K = new Paint(1);
    public rf1 E;
    public tf1 F;
    public wf1 G;
    public vf1 H;
    public era a;
    public mc9 b;
    public qf1 c;
    public boolean d;
    public int e;
    public String f;
    public y31 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public xf1(Bundle bundle) {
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
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    public final boolean c0(String str) {
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        vf1 vf1Var = this.H;
        if (vf1Var != null) {
            vf1Var.setVisibility(!TextUtils.isEmpty(str) ? 0 : 8);
            wf1 wf1Var = this.G;
            if (wf1Var != null) {
                int i = wf1.f;
                wf1Var.a();
            }
        }
        y31 y31Var = this.h;
        if (y31Var != null) {
            pl.r(y31Var);
            this.h = null;
            this.f = null;
            if (this.e != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.e, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                vf1 vf1Var2 = this.H;
                if (vf1Var2 != null) {
                    vf1Var2.setText(qf6.M0(2131743295, null));
                    vf1 vf1Var3 = this.H;
                    int i2 = wtb.p7;
                    vf1Var3.setTag(Integer.valueOf(i2));
                    uub.X(this.H, i2, null);
                    wf1 wf1Var2 = this.G;
                    if (wf1Var2 != null) {
                        int i3 = wf1.f;
                        wf1Var2.a();
                        return false;
                    }
                }
            } else {
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char charAt = str.charAt(i4);
                    if (i4 == 0 && charAt >= '0' && charAt <= '9') {
                        vf1 vf1Var4 = this.H;
                        if (vf1Var4 != null) {
                            vf1Var4.setText(qf6.M0(2131743291, null));
                            vf1 vf1Var5 = this.H;
                            int i5 = wtb.p7;
                            vf1Var5.setTag(Integer.valueOf(i5));
                            uub.X(this.H, i5, null);
                            wf1 wf1Var3 = this.G;
                            if (wf1Var3 != null) {
                                int i6 = wf1.f;
                                wf1Var3.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        vf1 vf1Var6 = this.H;
                        if (vf1Var6 != null) {
                            vf1Var6.setText(qf6.M0(2131743295, null));
                            vf1 vf1Var7 = this.H;
                            int i7 = wtb.p7;
                            vf1Var7.setTag(Integer.valueOf(i7));
                            uub.X(this.H, i7, null);
                            wf1 wf1Var4 = this.G;
                            if (wf1Var4 != null) {
                                int i8 = wf1.f;
                                wf1Var4.a();
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (str == null || str.length() < 4) {
            vf1 vf1Var8 = this.H;
            if (vf1Var8 != null) {
                vf1Var8.setText(qf6.M0(2131743293, null));
                vf1 vf1Var9 = this.H;
                int i9 = wtb.p7;
                vf1Var9.setTag(Integer.valueOf(i9));
                uub.X(this.H, i9, null);
                wf1 wf1Var5 = this.G;
                if (wf1Var5 != null) {
                    int i10 = wf1.f;
                    wf1Var5.a();
                }
            }
        } else {
            if (str.length() <= 32) {
                String str2 = e0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                vf1 vf1Var10 = this.H;
                if (equals) {
                    if (vf1Var10 != null) {
                        vf1Var10.setText(qf6.a0("UsernameAvailable", null, 2131743306, str));
                        vf1 vf1Var11 = this.H;
                        int i11 = wtb.w6;
                        vf1Var11.setTag(Integer.valueOf(i11));
                        uub.X(this.H, i11, null);
                        wf1 wf1Var6 = this.G;
                        if (wf1Var6 != null) {
                            int i12 = wf1.f;
                            wf1Var6.a();
                        }
                    }
                    return true;
                }
                if (vf1Var10 != null) {
                    vf1Var10.setText(qf6.M0(2131743305, null));
                    vf1 vf1Var12 = this.H;
                    int i13 = wtb.F6;
                    vf1Var12.setTag(Integer.valueOf(i13));
                    uub.X(this.H, i13, null);
                    wf1 wf1Var7 = this.G;
                    if (wf1Var7 != null) {
                        int i14 = wf1.f;
                        wf1Var7.a();
                    }
                }
                this.f = str;
                y31 y31Var2 = new y31(this, str, (byte) 17);
                this.h = y31Var2;
                pl.f3(y31Var2, 300L);
                return true;
            }
            vf1 vf1Var13 = this.H;
            if (vf1Var13 != null) {
                vf1Var13.setText(qf6.M0(2131743294, null));
                vf1 vf1Var14 = this.H;
                int i15 = wtb.p7;
                vf1Var14.setTag(Integer.valueOf(i15));
                uub.X(this.H, i15, null);
                wf1 wf1Var8 = this.G;
                if (wf1Var8 != null) {
                    int i16 = wf1.f;
                    wf1Var8.a();
                    return false;
                }
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qf6.M0(2131743313, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 19));
        this.a = this.simpleActionBar.B(1, qf6.M0(2131745659, null), null, null);
        TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(f0()));
        if (X1 == null) {
            X1 = e0();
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
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setLayoutManager(new w86());
        mc9 mc9Var2 = this.b;
        qf1 qf1Var = new qf1(this);
        this.c = qf1Var;
        mc9Var2.setAdapter(qf1Var);
        uub.J(this.b, wtb.i6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new jy5(new q20(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, sye.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new p8((byte) 23));
        this.b.setOnItemClickListener(new of1(this));
        pl.f3(new ts0(this, (byte) 25), 40L);
        return this.fragmentView;
    }

    public final void d0(boolean z) {
        rf1 rf1Var = this.E;
        if (rf1Var != null) {
            if (!rf1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.E.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.E.a.requestFocus();
            if (z) {
                pl.G3(this.E.a);
            }
        }
    }

    public final TLRPC.User e0() {
        long j = this.y;
        int i = this.currentAccount;
        return j != 0 ? ah7.s1(i).X1(Long.valueOf(j)) : ygc.h(i).f();
    }

    public final long f0() {
        long j = this.y;
        return j != 0 ? j : ygc.h(this.currentAccount).e();
    }

    public final /* synthetic */ void g0(String str) {
        TL_account.checkUsername checkusername = new TL_account.checkUsername();
        checkusername.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(checkusername, new do0((Object) this, (Object) str, (Object) checkusername, (byte) 11), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final /* synthetic */ void h0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void i0(qd qdVar, TLRPC.User user) {
        try {
            qdVar.dismiss();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        ah7.s1(this.currentAccount).k4(arrayList, false);
        pj7.a0(this.currentAccount).o1(arrayList, null, false, true);
        ygc.h(this.currentAccount).u(true);
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(qd qdVar, TLRPC.TL_error tL_error, TL_account.updateUsername updateusername) {
        try {
            qdVar.dismiss();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        rj.c0(this.currentAccount, tL_error, this, updateusername, new Object[0]);
        m0();
    }

    public final void k0() {
        if (this.y != 0) {
            finishFragment();
            return;
        }
        byte b = 1;
        if (this.r.startsWith("@")) {
            this.r = this.r.substring(1);
        }
        if (!this.r.isEmpty() && !c0(this.r)) {
            m0();
            return;
        }
        TLRPC.User e0 = e0();
        if (getParentActivity() == null || e0 == null) {
            return;
        }
        String p = mhc.p(e0);
        if (p == null) {
            p = "";
        }
        if (p.equals(this.r)) {
            finishFragment();
            return;
        }
        qd qdVar = new qd(3, null, getParentActivity());
        TL_account.updateUsername updateusername = new TL_account.updateUsername();
        updateusername.username = this.r;
        es7 f = es7.f(this.currentAccount);
        int i = ah7.u5;
        f.k(2, 1);
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateusername, new do0((Object) this, (Object) qdVar, (Object) updateusername, (byte) 10), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        qdVar.setOnCancelListener(new fu0(this, sendRequest, b));
        qdVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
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
                reorderusernames3.bot = ah7.s1(this.currentAccount).o1(j);
                reorderusernames3.order = arrayList3;
                reorderusernames = reorderusernames3;
            }
            getConnectionsManager().sendRequest(reorderusernames, new og2(b));
            ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
            arrayList4.addAll(arrayList);
            arrayList4.addAll(arrayList2);
            TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(f0()));
            X1.usernames = arrayList4;
            ah7.s1(this.currentAccount).j4(X1, false, true);
        }
    }

    public final void m0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof hj5) && i == 0) {
                pl.D3(((hj5) childAt).getTextView());
            } else if (childAt instanceof wf1) {
                pl.D3(childAt);
            } else if (childAt instanceof rf1) {
                rf1 rf1Var = (rf1) childAt;
                pl.D3(rf1Var.a);
                pl.D3(rf1Var.b);
            }
        }
        wx0.E.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0(int i, boolean z, boolean z2) {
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
                            pl.B3(childAt);
                        }
                        if (childAt instanceof tf1) {
                            tf1 tf1Var = (tf1) childAt;
                            tf1Var.setLoading(this.x.contains(tL_username.username));
                            TLRPC.TL_username tL_username2 = tf1Var.w;
                            if (tL_username2 != null) {
                                tf1Var.a(tL_username2, tf1Var.x, true, tf1Var.y);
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
            qf1 qf1Var = this.c;
            int i8 = i3 - 4;
            ArrayList arrayList2 = qf1Var.c.w;
            if (i2 >= arrayList2.size() || i8 >= arrayList2.size()) {
                return;
            }
            arrayList2.add(i8, (TLRPC.TL_username) arrayList2.remove(i2));
            qf1Var.j(i, i3);
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                qf1Var.g(i9 + 4);
            }
        }
    }

    public final void o0(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i) == tL_username) {
                n0(i + 4, z, z2);
                return;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (ah7.e1().getBoolean("view_animations", true)) {
            return;
        }
        d0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            d0(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
