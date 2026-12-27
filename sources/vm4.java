// default package

import android.content.Context;
import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vm4 extends e {
    public boolean H;
    public int I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public dw4 S;
    public jm4 T;
    public final f24 U;
    public vqd a;
    public um4 b;
    public final cp7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public r3b n;
    public int r;
    public long s;
    public long w;
    public ege x;
    public ege y;

    public vm4(cp7 cp7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        super(null);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.r = -5;
        this.H = false;
        this.K = 0;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.U = new f24((Object) this, (byte) 26);
        this.c = cp7Var;
        this.d = tL_exportedChatlistInvite;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return h0(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0193  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ArrayList arrayList;
        um4 um4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        q0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 16));
        this.n = this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null);
        i0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        vqd vqdVar = new vqd(context, null, (byte) 7);
        this.a = vqdVar;
        vqdVar.setLayoutManager(new vh6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, hyg.c(-1.0f, -1));
        vqd vqdVar2 = this.a;
        um4 um4Var2 = new um4(this);
        this.b = um4Var2;
        vqdVar2.setAdapter(um4Var2);
        this.a.setOnItemClickListener(new t(this, (byte) 27));
        wp7 messagesController = getMessagesController();
        cp7 cp7Var = this.c;
        messagesController.F5(cp7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = cm3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = cp7Var.k;
            arrayList = cp7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null && !cm3.B(dialog.id) && !arrayList2.contains(Long.valueOf(dialog.id))) {
                if (dialog.id < 0 ? yn4.r0(getMessagesController().O0(Long.valueOf(-dialog.id))) : false) {
                    arrayList2.add(Long.valueOf(dialog.id));
                    arrayList3.add(Long.valueOf(dialog.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i3);
            if (dialog2 != null && !cm3.B(dialog2.id) && !arrayList2.contains(Long.valueOf(dialog2.id)) && !arrayList3.contains(Long.valueOf(dialog2.id))) {
                arrayList2.add(Long.valueOf(dialog2.id));
            }
        }
        this.K = 1;
        if (tL_exportedChatlistInvite != null) {
            this.M = 1;
            this.L = 2;
            this.K = 4;
            this.N = 3;
        } else {
            this.M = -1;
            this.L = -1;
            this.N = -1;
            if (arrayList2.isEmpty()) {
                this.O = -1;
                this.P = -1;
                this.Q = -1;
                this.R = -1;
                um4Var = this.b;
                if (um4Var != null) {
                    um4Var.f();
                }
                return this.fragmentView;
            }
        }
        int i4 = this.K;
        int i5 = i4 + 1;
        this.O = i4;
        int i6 = i4 + 2;
        this.K = i6;
        this.P = i5;
        int size = (arrayList2.size() - 1) + i6;
        this.Q = size;
        this.K = size + 1;
        this.R = size;
        um4Var = this.b;
        if (um4Var != null) {
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final boolean h0(boolean z) {
        final byte b = 1;
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        final byte b2 = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = oo6.M0(2131743284, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131743283, null);
            alertDialog$Builder.j(oo6.M0(2131754169, null), new ve(this) { // from class: im4
                public final /* synthetic */ vm4 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b3 = b2;
                    vm4 vm4Var = this.b;
                    switch (b3) {
                        case 0:
                            vm4Var.p0();
                            break;
                        default:
                            vm4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(oo6.M0(2131747145, null), new ve(this) { // from class: im4
                public final /* synthetic */ vm4 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b3 = b;
                    vm4 vm4Var = this.b;
                    switch (b3) {
                        case 0:
                            vm4Var.p0();
                            break;
                        default:
                            vm4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(dfVar);
        }
        return false;
    }

    public final void i0() {
        this.n.a(this.J && !this.e.isEmpty(), true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || tL_exportedChatlistInvite.url == null || !this.J) {
            return;
        }
        ArrayList arrayList = this.e;
        boolean z = true;
        boolean z2 = arrayList.size() != tL_exportedChatlistInvite.peers.size();
        if (!z2) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                if (!arrayList.contains(Long.valueOf(cm3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                    break;
                }
            }
        }
        z = z2;
        if (z) {
            return;
        }
        this.J = false;
        i0();
    }

    public final void k0(dw4 dw4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(l0(), arrayList2.size())));
        }
        dw4Var.a(oo6.M0(arrayList.size() >= Math.min(l0(), arrayList2.size()) ? 2131751380 : 2131745226, null), new an7((Object) this, (Object) dw4Var, z, (byte) 20));
        this.J = true;
        j0();
        i0();
        s0(true);
        t0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof bp5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((bp5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int l0() {
        boolean p = getUserConfig().p();
        ft ftVar = getMessagesController().r4;
        return (p ? ftVar.s1 : ftVar.r1).f();
    }

    public final String m0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || (str = tL_exportedChatlistInvite.url) == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public final void n0(int i, View view) {
        String str;
        vm4 vm4Var;
        if (getParentActivity() == null || !(view instanceof bp5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.P);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.J = true;
            i0();
            ((bp5) view).c(false, true);
            vm4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                an.F3(i2, view, null);
                oz0.H.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().b2(l));
                    TLRPC.User b2 = getMessagesController().b2(l);
                    str = (b2 == null || !b2.bot) ? oo6.M0(2131750661, null) : oo6.M0(2131750693, null);
                } else {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-longValue));
                    String M0 = xg2.V(O0) ? xg2.t0(O0) ? oo6.M0(2131750691, null) : oo6.M0(2131750664, null) : xg2.t0(O0) ? oo6.M0(2131750680, null) : oo6.M0(2131750663, null);
                    arrayList2.add(O0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    w51.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > l0()) {
                showDialog(new ih6(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            vm4Var = this;
            arrayList.add(l);
            vm4Var.J = true;
            vm4Var.i0();
            ((bp5) view).c(true, true);
        }
        vm4Var.j0();
        vm4Var.s0(true);
        vm4Var.t0();
    }

    public final void o0(TLRPC.TL_error tL_error) {
        vm4 vm4Var;
        r0(false);
        this.H = false;
        if (tL_error == null) {
            vm4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new ih6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            vm4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                vm4Var.showDialog(new ih6(4, vm4Var.currentAccount, null, vm4Var.getParentActivity(), vm4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                vm4Var.showDialog(new ih6(13, vm4Var.currentAccount, null, vm4Var.getParentActivity(), vm4Var));
                return;
            }
        }
        vm4Var.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return h0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
            this.I = 0;
        }
    }

    public final void p0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || this.H || !this.J) {
            return;
        }
        byte b = 1;
        r0(true);
        this.H = true;
        tL_exportedChatlistInvite.peers.clear();
        int i = 0;
        while (true) {
            arrayList = this.e;
            if (i >= arrayList.size()) {
                break;
            }
            tL_exportedChatlistInvite.peers.add(getMessagesController().C1(((Long) arrayList.get(i)).longValue()));
            i++;
        }
        wyc wycVar = new wyc();
        t2c t2cVar = new t2c();
        wycVar.chatlist = t2cVar;
        t2cVar.filter_id = this.c.a;
        wycVar.slug = m0();
        wycVar.revoked = tL_exportedChatlistInvite.revoked;
        wycVar.flags |= 4;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wycVar.peers.add(getMessagesController().n1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(wycVar, new gm4(this, b));
        ege egeVar = this.y;
        if (egeVar != null) {
            egeVar.a(tL_exportedChatlistInvite);
        }
    }

    public final void q0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? oo6.M0(2131750627, null) : tL_exportedChatlistInvite.title;
        o3b o3bVar = this.simpleActionBar;
        if (!z) {
            o3bVar.setTitle(M0);
            return;
        }
        o3bVar.getClass();
        c93 c93Var = c93.h;
        if (o3bVar.N()) {
            o3bVar.c.f(M0, false, 220L, c93Var);
        } else {
            o3bVar.setTitle(M0);
        }
    }

    public final void r0(boolean z) {
        if (!z) {
            an.r(this.U);
        }
        r3b r3bVar = this.n;
        if (r3bVar != null) {
            r3bVar.b(z);
        }
    }

    public final void s0(boolean z) {
        dw4 dw4Var = this.S;
        if (dw4Var != null) {
            ArrayList arrayList = this.e;
            dw4Var.b(arrayList.size() <= 0 ? oo6.N0("FilterInviteHeaderChatsEmpty") : oo6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(l0(), arrayList2.size());
                this.S.a(oo6.M0(!z2 ? 2131745226 : 2131751380, null), new zde((byte) 19, this, z2));
            } else {
                this.S.a("", null);
            }
            if (z) {
                an.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void t0() {
        jm4 jm4Var = this.T;
        if (jm4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = oo6.M0(2131750673, null);
            y7b y7bVar = jm4Var.a;
            y7bVar.setText(M0);
            y7bVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = jm4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        cp7 cp7Var = this.c;
        Spannable O5 = hh7.O5(o24.m(cp7Var.b, fontMetricsInt, false, null, 0), cp7Var.c, fontMetricsInt, false);
        jm4 jm4Var2 = this.T;
        SpannableStringBuilder W2 = an.W2(oo6.F("FilterInviteHeader", this.e.size(), O5));
        boolean z = cp7Var.n;
        y7b y7bVar2 = jm4Var2.a;
        y7bVar2.setText(W2);
        y7bVar2.s = z ? (byte) 26 : (byte) 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
