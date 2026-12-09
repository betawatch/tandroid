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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vh4 extends e {
    public boolean E;
    public int F;
    public boolean G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public wq4 P;
    public jh4 Q;
    public final ux3 R;
    public dxb a;
    public uh4 b;
    public final di7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public aua n;
    public int r;
    public long s;
    public long w;
    public glc x;
    public glc y;

    public vh4(di7 di7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        super(null);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.r = -5;
        this.E = false;
        this.H = 0;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.R = new ux3(this, (byte) 25);
        this.c = di7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean Z(boolean z) {
        final byte b = 1;
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        final byte b2 = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = kh6.M0(2131743423, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131743422, null);
            alertDialog$Builder.j(kh6.M0(2131754201, null), new vd(this) { // from class: ih4
                public final /* synthetic */ vh4 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void m(de deVar2, int i) {
                    byte b3 = b2;
                    vh4 vh4Var = this.b;
                    switch (b3) {
                        case 0:
                            vh4Var.h0();
                            break;
                        default:
                            vh4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(kh6.M0(2131747246, null), new vd(this) { // from class: ih4
                public final /* synthetic */ vh4 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void m(de deVar2, int i) {
                    byte b3 = b;
                    vh4 vh4Var = this.b;
                    switch (b3) {
                        case 0:
                            vh4Var.h0();
                            break;
                        default:
                            vh4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(deVar);
        }
        return false;
    }

    public final void a0() {
        this.n.a(this.G && !this.e.isEmpty(), true);
    }

    public final void b0() {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || tL_exportedChatlistInvite.url == null || !this.G) {
            return;
        }
        ArrayList arrayList = this.e;
        boolean z = true;
        boolean z2 = arrayList.size() != tL_exportedChatlistInvite.peers.size();
        if (!z2) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                if (!arrayList.contains(Long.valueOf(gi3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                    break;
                }
            }
        }
        z = z2;
        if (z) {
            return;
        }
        this.G = false;
        a0();
    }

    public final void c0(wq4 wq4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(d0(), arrayList2.size())));
        }
        wq4Var.a(kh6.M0(arrayList.size() >= Math.min(d0(), arrayList2.size()) ? 2131751415 : 2131745334, null), new bg7((Object) this, (Object) wq4Var, z, (byte) 19));
        this.G = true;
        b0();
        a0();
        k0(true);
        l0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof ni5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((ni5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return Z(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0193  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ArrayList arrayList;
        uh4 uh4Var;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        i0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 15));
        this.n = this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        a0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        dxb dxbVar = new dxb(context, null, (byte) 7);
        this.a = dxbVar;
        dxbVar.setLayoutManager(new ra6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, k1f.c(-1.0f, -1));
        dxb dxbVar2 = this.a;
        uh4 uh4Var2 = new uh4(this);
        this.b = uh4Var2;
        dxbVar2.setAdapter(uh4Var2);
        this.a.setOnItemClickListener(new u(this, (byte) 26));
        xi7 messagesController = getMessagesController();
        di7 di7Var = this.c;
        messagesController.z5(di7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null) {
            for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                long n = gi3.n(tL_exportedChatlistInvite.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = di7Var.k;
            arrayList = di7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog != null && !gi3.B(dialog.id) && !arrayList2.contains(Long.valueOf(dialog.id))) {
                if (dialog.id < 0 ? zi4.j0(getMessagesController().M0(Long.valueOf(-dialog.id))) : false) {
                    arrayList2.add(Long.valueOf(dialog.id));
                    arrayList3.add(Long.valueOf(dialog.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i3);
            if (dialog2 != null && !gi3.B(dialog2.id) && !arrayList2.contains(Long.valueOf(dialog2.id)) && !arrayList3.contains(Long.valueOf(dialog2.id))) {
                arrayList2.add(Long.valueOf(dialog2.id));
            }
        }
        this.H = 1;
        if (tL_exportedChatlistInvite != null) {
            this.J = 1;
            this.I = 2;
            this.H = 4;
            this.K = 3;
        } else {
            this.J = -1;
            this.I = -1;
            this.K = -1;
            if (arrayList2.isEmpty()) {
                this.L = -1;
                this.M = -1;
                this.N = -1;
                this.O = -1;
                uh4Var = this.b;
                if (uh4Var != null) {
                    uh4Var.f();
                }
                return this.fragmentView;
            }
        }
        int i4 = this.H;
        int i5 = i4 + 1;
        this.L = i4;
        int i6 = i4 + 2;
        this.H = i6;
        this.M = i5;
        int size = (arrayList2.size() - 1) + i6;
        this.N = size;
        this.H = size + 1;
        this.O = size;
        uh4Var = this.b;
        if (uh4Var != null) {
        }
        return this.fragmentView;
    }

    public final int d0() {
        boolean p = getUserConfig().p();
        fs fsVar = getMessagesController().n4;
        return (p ? fsVar.n1 : fsVar.m1).f();
    }

    public final String e0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || (str = tL_exportedChatlistInvite.url) == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public final void f0(int i, View view) {
        String str;
        vh4 vh4Var;
        if (getParentActivity() == null || !(view instanceof ni5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.M);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.G = true;
            a0();
            ((ni5) view).c(false, true);
            vh4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                bm.D3(i2, view, null);
                gy0.E.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    str = (X1 == null || !X1.bot) ? kh6.M0(2131750696, null) : kh6.M0(2131750728, null);
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
                    String M02 = we2.V(M0) ? we2.t0(M0) ? kh6.M0(2131750726, null) : kh6.M0(2131750699, null) : we2.t0(M0) ? kh6.M0(2131750715, null) : kh6.M0(2131750698, null);
                    arrayList2.add(M0);
                    str = M02;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    m41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > d0()) {
                showDialog(new fa6(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            vh4Var = this;
            arrayList.add(l);
            vh4Var.G = true;
            vh4Var.a0();
            ((ni5) view).c(true, true);
        }
        vh4Var.b0();
        vh4Var.k0(true);
        vh4Var.l0();
    }

    public final void g0(TLRPC.TL_error tL_error) {
        vh4 vh4Var;
        j0(false);
        this.E = false;
        if (tL_error == null) {
            vh4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new fa6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            vh4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                vh4Var.showDialog(new fa6(4, vh4Var.currentAccount, null, vh4Var.getParentActivity(), vh4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                vh4Var.showDialog(new fa6(13, vh4Var.currentAccount, null, vh4Var.getParentActivity(), vh4Var));
                return;
            }
        }
        vh4Var.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null || this.E || !this.G) {
            return;
        }
        byte b = 1;
        j0(true);
        this.E = true;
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
        tL_chatlists_editExportedInvite.slug = e0();
        tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
        tL_chatlists_editExportedInvite.flags |= 4;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tL_chatlists_editExportedInvite.peers.add(getMessagesController().j1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new gh4(this, b));
        glc glcVar = this.y;
        if (glcVar != null) {
            glcVar.a(tL_exportedChatlistInvite);
        }
    }

    public final void i0(boolean z) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        String M0 = TextUtils.isEmpty(tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.title) ? kh6.M0(2131750662, null) : tL_exportedChatlistInvite.title;
        xta xtaVar = this.simpleActionBar;
        if (!z) {
            xtaVar.setTitle(M0);
            return;
        }
        xtaVar.getClass();
        t63 t63Var = t63.h;
        if (xtaVar.N()) {
            xtaVar.c.e(M0, false, 220L, t63Var);
        } else {
            xtaVar.setTitle(M0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!z) {
            bm.r(this.R);
        }
        aua auaVar = this.n;
        if (auaVar != null) {
            auaVar.b(z);
        }
    }

    public final void k0(boolean z) {
        wq4 wq4Var = this.P;
        if (wq4Var != null) {
            ArrayList arrayList = this.e;
            wq4Var.b(arrayList.size() <= 0 ? kh6.N0("FilterInviteHeaderChatsEmpty") : kh6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(d0(), arrayList2.size());
                this.P.a(kh6.M0(!z2 ? 2131745334 : 2131751415, null), new mjc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                bm.j2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void l0() {
        jh4 jh4Var = this.Q;
        if (jh4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = kh6.M0(2131750708, null);
            dya dyaVar = jh4Var.a;
            dyaVar.setText(M0);
            dyaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = jh4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        di7 di7Var = this.c;
        Spannable C5 = pa7.C5(dy3.m(di7Var.b, fontMetricsInt, false, null, 0), di7Var.c, fontMetricsInt, false);
        jh4 jh4Var2 = this.Q;
        SpannableStringBuilder U2 = bm.U2(kh6.F("FilterInviteHeader", this.e.size(), C5));
        boolean z = di7Var.n;
        dya dyaVar2 = jh4Var2.a;
        dyaVar2.setText(U2);
        dyaVar2.s = z ? (byte) 26 : (byte) 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return Z(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.F != 0) {
            getConnectionsManager().cancelRequest(this.F, true);
            this.F = 0;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
