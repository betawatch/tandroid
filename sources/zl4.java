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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zl4 extends e {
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
    public gv4 S;
    public nl4 T;
    public final b24 U;
    public a7c a;
    public yl4 b;
    public final ko7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public c3b n;
    public int r;
    public long s;
    public long w;
    public yvc x;
    public yvc y;

    public zl4(ko7 ko7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.U = new b24(this, (byte) 23);
        this.c = ko7Var;
        this.d = tL_exportedChatlistInvite;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return g0(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0193  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ArrayList arrayList;
        yl4 yl4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        p0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 16));
        this.n = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        h0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a7c a7cVar = new a7c(context, null, (byte) 7);
        this.a = a7cVar;
        a7cVar.setLayoutManager(new ug6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        a7c a7cVar2 = this.a;
        yl4 yl4Var2 = new yl4(this);
        this.b = yl4Var2;
        a7cVar2.setAdapter(yl4Var2);
        this.a.setOnItemClickListener(new t(this, (byte) 26));
        ep7 messagesController = getMessagesController();
        ko7 ko7Var = this.c;
        messagesController.z5(ko7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = gl3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = ko7Var.k;
            arrayList = ko7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null && !gl3.B(dialog.id) && !arrayList2.contains(Long.valueOf(dialog.id))) {
                if (dialog.id < 0 ? bn4.q0(getMessagesController().M0(Long.valueOf(-dialog.id))) : false) {
                    arrayList2.add(Long.valueOf(dialog.id));
                    arrayList3.add(Long.valueOf(dialog.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i3);
            if (dialog2 != null && !gl3.B(dialog2.id) && !arrayList2.contains(Long.valueOf(dialog2.id)) && !arrayList3.contains(Long.valueOf(dialog2.id))) {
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
                yl4Var = this.b;
                if (yl4Var != null) {
                    yl4Var.f();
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
        yl4Var = this.b;
        if (yl4Var != null) {
        }
        return this.fragmentView;
    }

    public final boolean g0(boolean z) {
        final byte b = 1;
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        final byte b2 = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = on6.M0(2131743357, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131743356, null);
            alertDialog$Builder.j(on6.M0(2131754201, null), new wd(this) { // from class: ml4
                public final /* synthetic */ zl4 b;

                {
                    this.b = this;
                }

                @Override // wd
                public final void p(ee eeVar2, int i) {
                    byte b3 = b2;
                    zl4 zl4Var = this.b;
                    switch (b3) {
                        case 0:
                            zl4Var.o0();
                            break;
                        default:
                            zl4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(on6.M0(2131747186, null), new wd(this) { // from class: ml4
                public final /* synthetic */ zl4 b;

                {
                    this.b = this;
                }

                @Override // wd
                public final void p(ee eeVar2, int i) {
                    byte b3 = b;
                    zl4 zl4Var = this.b;
                    switch (b3) {
                        case 0:
                            zl4Var.o0();
                            break;
                        default:
                            zl4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(eeVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        this.n.a(this.J && !this.e.isEmpty(), true);
    }

    public final void i0() {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || tL_exportedChatlistInvite.url == null || !this.J) {
            return;
        }
        ArrayList arrayList = this.e;
        boolean z = true;
        boolean z2 = arrayList.size() != tL_exportedChatlistInvite.peers.size();
        if (!z2) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                if (!arrayList.contains(Long.valueOf(gl3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                    break;
                }
            }
        }
        z = z2;
        if (z) {
            return;
        }
        this.J = false;
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(gv4 gv4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(k0(), arrayList2.size())));
        }
        gv4Var.a(on6.M0(arrayList.size() >= Math.min(k0(), arrayList2.size()) ? 2131751416 : 2131745268, null), new hm7((Object) this, (Object) gv4Var, z, (byte) 20));
        this.J = true;
        i0();
        h0();
        r0(true);
        s0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof fo5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((fo5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int k0() {
        boolean p = getUserConfig().p();
        hs hsVar = getMessagesController().q4;
        return (p ? hsVar.m1 : hsVar.l1).f();
    }

    public final String l0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || (str = tL_exportedChatlistInvite.url) == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public final void m0(int i, View view) {
        String str;
        zl4 zl4Var;
        if (getParentActivity() == null || !(view instanceof fo5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.P);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.J = true;
            h0();
            ((fo5) view).c(false, true);
            zl4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                cm.D3(i2, view, null);
                uy0.H.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    str = (X1 == null || !X1.bot) ? on6.M0(2131750697, null) : on6.M0(2131750729, null);
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
                    String M02 = dg2.V(M0) ? dg2.t0(M0) ? on6.M0(2131750727, null) : on6.M0(2131750700, null) : dg2.t0(M0) ? on6.M0(2131750716, null) : on6.M0(2131750699, null);
                    arrayList2.add(M0);
                    str = M02;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    d51.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > k0()) {
                showDialog(new ig6(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            zl4Var = this;
            arrayList.add(l);
            zl4Var.J = true;
            zl4Var.h0();
            ((fo5) view).c(true, true);
        }
        zl4Var.i0();
        zl4Var.r0(true);
        zl4Var.s0();
    }

    public final void n0(TLRPC.TL_error tL_error) {
        zl4 zl4Var;
        q0(false);
        this.H = false;
        if (tL_error == null) {
            zl4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new ig6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            zl4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                zl4Var.showDialog(new ig6(4, zl4Var.currentAccount, null, zl4Var.getParentActivity(), zl4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                zl4Var.showDialog(new ig6(13, zl4Var.currentAccount, null, zl4Var.getParentActivity(), zl4Var));
                return;
            }
        }
        zl4Var.finishFragment();
    }

    public final void o0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || this.H || !this.J) {
            return;
        }
        byte b = 1;
        q0(true);
        this.H = true;
        tL_exportedChatlistInvite.peers.clear();
        int i = 0;
        while (true) {
            arrayList = this.e;
            if (i >= arrayList.size()) {
                break;
            }
            tL_exportedChatlistInvite.peers.add(getMessagesController().y1(((Long) arrayList.get(i)).longValue()));
            i++;
        }
        TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = this.c.a;
        tL_chatlists_editExportedInvite.slug = l0();
        tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
        tL_chatlists_editExportedInvite.flags |= 4;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tL_chatlists_editExportedInvite.peers.add(getMessagesController().j1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new kl4(this, b));
        yvc yvcVar = this.y;
        if (yvcVar != null) {
            yvcVar.a(tL_exportedChatlistInvite);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return g0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
            this.I = 0;
        }
    }

    public final void p0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? on6.M0(2131750663, null) : tL_exportedChatlistInvite.title;
        z2b z2bVar = this.simpleActionBar;
        if (!z) {
            z2bVar.setTitle(M0);
            return;
        }
        z2bVar.getClass();
        i83 i83Var = i83.h;
        if (z2bVar.M()) {
            z2bVar.c.f(M0, false, 220L, i83Var);
        } else {
            z2bVar.setTitle(M0);
        }
    }

    public final void q0(boolean z) {
        if (!z) {
            cm.r(this.U);
        }
        c3b c3bVar = this.n;
        if (c3bVar != null) {
            c3bVar.b(z);
        }
    }

    public final void r0(boolean z) {
        gv4 gv4Var = this.S;
        if (gv4Var != null) {
            ArrayList arrayList = this.e;
            gv4Var.b(arrayList.size() <= 0 ? on6.N0("FilterInviteHeaderChatsEmpty") : on6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(k0(), arrayList2.size());
                this.S.a(on6.M0(!z2 ? 2131745268 : 2131751416, null), new ytc((byte) 19, this, z2));
            } else {
                this.S.a("", null);
            }
            if (z) {
                cm.j2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void s0() {
        nl4 nl4Var = this.T;
        if (nl4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = on6.M0(2131750709, null);
            h7b h7bVar = nl4Var.a;
            h7bVar.setText(M0);
            h7bVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = nl4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        ko7 ko7Var = this.c;
        Spannable H5 = ug7.H5(m14.m(ko7Var.b, fontMetricsInt, false, null, 0), ko7Var.c, fontMetricsInt, false);
        nl4 nl4Var2 = this.T;
        SpannableStringBuilder U2 = cm.U2(on6.F("FilterInviteHeader", this.e.size(), H5));
        boolean z = ko7Var.n;
        h7b h7bVar2 = nl4Var2.a;
        h7bVar2.setText(U2);
        h7bVar2.s = z ? (byte) 26 : (byte) 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
