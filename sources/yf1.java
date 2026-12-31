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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yf1 extends e {
    public static final Paint L = new Paint(1);
    public static final Paint M = new Paint(1);
    public static final Paint N = new Paint(1);
    public sf1 H;
    public uf1 I;
    public xf1 J;
    public wf1 K;
    public soa a;
    public rb9 b;
    public xc c;
    public boolean d;
    public int e;
    public String f;
    public p11 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public yf1(Bundle bundle) {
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
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131743087, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 20));
        this.a = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(m0()));
        if (b2 == null) {
            b2 = l0();
        }
        byte b = 0;
        if (b2 != null) {
            this.r = null;
            if (b2.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= b2.usernames.size()) {
                        break;
                    }
                    sad sadVar = b2.usernames.get(i);
                    if (sadVar != null && sadVar.editable) {
                        this.r = sadVar.username;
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
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setLayoutManager(new l86());
        rb9 rb9Var2 = this.b;
        byte b3 = 2;
        xc xcVar = new xc(this, b3);
        this.c = xcVar;
        rb9Var2.setAdapter(xcVar);
        bwe.J(this.b, ave.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new cy5(new o30(this, b3)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, g2i.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new s8((byte) 21));
        this.b.setOnItemClickListener(new qf1(this, b));
        pm.i3(new ct0(this, (byte) 26), 40L);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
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
        wf1 wf1Var = this.K;
        if (wf1Var != null) {
            wf1Var.setVisibility(!TextUtils.isEmpty(str) ? 0 : 8);
            xf1 xf1Var = this.J;
            if (xf1Var != null) {
                int i = xf1.f;
                xf1Var.a();
            }
        }
        p11 p11Var = this.h;
        if (p11Var != null) {
            pm.r(p11Var);
            this.h = null;
            this.f = null;
            if (this.e != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.e, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                wf1 wf1Var2 = this.K;
                if (wf1Var2 != null) {
                    wf1Var2.setText(rf6.M0(2131743069, null));
                    wf1 wf1Var3 = this.K;
                    int i2 = ave.j7;
                    wf1Var3.setTag(Integer.valueOf(i2));
                    bwe.X(this.K, i2, null);
                    xf1 xf1Var2 = this.J;
                    if (xf1Var2 != null) {
                        int i3 = xf1.f;
                        xf1Var2.a();
                        return false;
                    }
                }
            } else {
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char charAt = str.charAt(i4);
                    if (i4 == 0 && charAt >= '0' && charAt <= '9') {
                        wf1 wf1Var4 = this.K;
                        if (wf1Var4 != null) {
                            wf1Var4.setText(rf6.M0(2131743065, null));
                            wf1 wf1Var5 = this.K;
                            int i5 = ave.j7;
                            wf1Var5.setTag(Integer.valueOf(i5));
                            bwe.X(this.K, i5, null);
                            xf1 xf1Var3 = this.J;
                            if (xf1Var3 != null) {
                                int i6 = xf1.f;
                                xf1Var3.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        wf1 wf1Var6 = this.K;
                        if (wf1Var6 != null) {
                            wf1Var6.setText(rf6.M0(2131743069, null));
                            wf1 wf1Var7 = this.K;
                            int i7 = ave.j7;
                            wf1Var7.setTag(Integer.valueOf(i7));
                            bwe.X(this.K, i7, null);
                            xf1 xf1Var4 = this.J;
                            if (xf1Var4 != null) {
                                int i8 = xf1.f;
                                xf1Var4.a();
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (str == null || str.length() < 4) {
            wf1 wf1Var8 = this.K;
            if (wf1Var8 != null) {
                wf1Var8.setText(rf6.M0(2131743067, null));
                wf1 wf1Var9 = this.K;
                int i9 = ave.j7;
                wf1Var9.setTag(Integer.valueOf(i9));
                bwe.X(this.K, i9, null);
                xf1 xf1Var5 = this.J;
                if (xf1Var5 != null) {
                    int i10 = xf1.f;
                    xf1Var5.a();
                }
            }
        } else {
            if (str.length() <= 32) {
                String str2 = l0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                wf1 wf1Var10 = this.K;
                if (equals) {
                    if (wf1Var10 != null) {
                        wf1Var10.setText(rf6.a0("UsernameAvailable", null, 2131743080, str));
                        wf1 wf1Var11 = this.K;
                        int i11 = ave.q6;
                        wf1Var11.setTag(Integer.valueOf(i11));
                        bwe.X(this.K, i11, null);
                        xf1 xf1Var6 = this.J;
                        if (xf1Var6 != null) {
                            int i12 = xf1.f;
                            xf1Var6.a();
                        }
                    }
                    return true;
                }
                if (wf1Var10 != null) {
                    wf1Var10.setText(rf6.M0(2131743079, null));
                    wf1 wf1Var12 = this.K;
                    int i13 = ave.z6;
                    wf1Var12.setTag(Integer.valueOf(i13));
                    bwe.X(this.K, i13, null);
                    xf1 xf1Var7 = this.J;
                    if (xf1Var7 != null) {
                        int i14 = xf1.f;
                        xf1Var7.a();
                    }
                }
                this.f = str;
                p11 p11Var2 = new p11(this, str, (byte) 20);
                this.h = p11Var2;
                pm.i3(p11Var2, 300L);
                return true;
            }
            wf1 wf1Var13 = this.K;
            if (wf1Var13 != null) {
                wf1Var13.setText(rf6.M0(2131743068, null));
                wf1 wf1Var14 = this.K;
                int i15 = ave.j7;
                wf1Var14.setTag(Integer.valueOf(i15));
                bwe.X(this.K, i15, null);
                xf1 xf1Var8 = this.J;
                if (xf1Var8 != null) {
                    int i16 = xf1.f;
                    xf1Var8.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void k0(boolean z) {
        sf1 sf1Var = this.H;
        if (sf1Var != null) {
            if (!sf1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.H.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.H.a.requestFocus();
            if (z) {
                pm.J3(this.H.a);
            }
        }
    }

    public final s8d l0() {
        long j = this.y;
        int i = this.currentAccount;
        return j != 0 ? gg7.w1(i).b2(Long.valueOf(j)) : zhf.h(i).f();
    }

    public final long m0() {
        long j = this.y;
        return j != 0 ? j : zhf.h(this.currentAccount).e();
    }

    public final void n0(String str) {
        qvd qvdVar = new qvd();
        qvdVar.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(qvdVar, new wo0((Object) this, (Object) str, (Object) qvdVar, (byte) 10), 2);
    }

    public final /* synthetic */ void o0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (gg7.g1().getBoolean("view_animations", true)) {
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

    public final void p0(bf bfVar, s8d s8dVar) {
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(s8dVar);
        gg7.w1(this.currentAccount).o4(arrayList, false);
        wi7.c0(this.currentAccount).s1(arrayList, null, false, true);
        zhf.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void q0(bf bfVar, jxb jxbVar, kzd kzdVar) {
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        sk.c0(this.currentAccount, jxbVar, this, kzdVar, new Object[0]);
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
        s8d l0 = l0();
        if (getParentActivity() == null || l0 == null) {
            return;
        }
        String p = iif.p(l0);
        if (p == null) {
            p = "";
        }
        if (p.equals(this.r)) {
            finishFragment();
            return;
        }
        bf bfVar = new bf(3, null, getParentActivity());
        kzd kzdVar = new kzd();
        kzdVar.username = this.r;
        ws7 f = ws7.f(this.currentAccount);
        int i = gg7.A5;
        f.k(2, 1);
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(kzdVar, new wo0((Object) this, (Object) bfVar, (Object) kzdVar, (byte) 11), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        bfVar.setOnCancelListener(new mu0(this, sendRequest, b));
        bfVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        r1e r1eVar;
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
                if (((sad) arrayList.get(i)).active) {
                    arrayList3.add(((sad) arrayList.get(i)).username);
                }
                i++;
            }
            int i2 = 0;
            while (true) {
                arrayList2 = this.w;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (((sad) arrayList2.get(i2)).active) {
                    arrayList3.add(((sad) arrayList2.get(i2)).username);
                }
                i2++;
            }
            long j = this.y;
            if (j == 0) {
                kxd kxdVar = new kxd();
                kxdVar.order = new ArrayList<>();
                kxdVar.order = arrayList3;
                r1eVar = kxdVar;
            } else {
                r1e r1eVar2 = new r1e();
                r1eVar2.order = new ArrayList<>();
                r1eVar2.bot = gg7.w1(this.currentAccount).s1(j);
                r1eVar2.order = arrayList3;
                r1eVar = r1eVar2;
            }
            getConnectionsManager().sendRequest(r1eVar, new mf1(b));
            ArrayList<sad> arrayList4 = new ArrayList<>();
            arrayList4.addAll(arrayList);
            arrayList4.addAll(arrayList2);
            s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(m0()));
            b2.usernames = arrayList4;
            gg7.w1(this.currentAccount).n4(b2, false, true);
        }
    }

    public final void t0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof xi5) && i == 0) {
                pm.G3(((xi5) childAt).getTextView());
            } else if (childAt instanceof xf1) {
                pm.G3(childAt);
            } else if (childAt instanceof sf1) {
                sf1 sf1Var = (sf1) childAt;
                pm.G3(sf1Var.a);
                pm.G3(sf1Var.b);
            }
        }
        dy0.H.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u0(int i, boolean z, boolean z2) {
        sad sadVar;
        int min;
        int i2 = i - 4;
        if (i2 >= 0) {
            ArrayList arrayList = this.w;
            if (i2 >= arrayList.size() || (sadVar = (sad) arrayList.get(i2)) == null) {
                return;
            }
            sadVar.active = z;
            int i3 = -1;
            if (!z) {
                int i4 = -1;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    if (((sad) arrayList.get(i5)).active) {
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
                } else if (!((sad) arrayList.get(i6)).active) {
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
                            pm.E3(childAt);
                        }
                        if (childAt instanceof uf1) {
                            uf1 uf1Var = (uf1) childAt;
                            uf1Var.setLoading(this.x.contains(sadVar.username));
                            sad sadVar2 = uf1Var.w;
                            if (sadVar2 != null) {
                                uf1Var.a(sadVar2, uf1Var.x, true, uf1Var.y);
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
            xc xcVar = this.c;
            int i8 = i3 - 4;
            ArrayList arrayList2 = ((yf1) xcVar.d).w;
            if (i2 >= arrayList2.size() || i8 >= arrayList2.size()) {
                return;
            }
            arrayList2.add(i8, (sad) arrayList2.remove(i2));
            xcVar.j(i, i3);
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                xcVar.g(i9 + 4);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(sad sadVar, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i) == sadVar) {
                u0(i + 4, z, z2);
                return;
            }
            i++;
        }
    }
}
