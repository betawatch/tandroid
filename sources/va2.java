// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class va2 extends e implements hq7 {
    public ra2 E;
    public long F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public sa2 a;
    public ra9 b;
    public kpa c;
    public n34 d;
    public ua2 e;
    public TLRPC.Chat f;
    public TLRPC.ChatFull h;
    public TLRPC.Chat n;
    public id r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    public final /* synthetic */ void Y(id[] idVarArr) {
        try {
            idVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        idVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        lq7 f = lq7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(lq7.T, this.h, 0, bool, bool);
        hl.e3(new ia2(this, (byte) 2), 1000L);
        if (this.s) {
            return;
        }
        finishFragment();
    }

    public final /* synthetic */ void Z(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final /* synthetic */ void a0(id[] idVarArr, TLRPC.Chat chat, ze5 ze5Var) {
        id idVar = idVarArr[0];
        if (idVar != null) {
            try {
                idVar.dismiss();
            } catch (Throwable unused) {
            }
            idVarArr[0] = null;
        }
        this.h.linked_chat_id = chat.id;
        lq7 f = lq7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(lq7.T, this.h, 0, bool, bool);
        hl.e3(new ia2(this, (byte) 1), 1000L);
        if (ze5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            ze5Var.finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.v6));
        hashSet.add(Integer.valueOf(xrb.u6));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.g9));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    public final /* synthetic */ void b0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void c0(TLRPC.Chat chat, ze5 ze5Var) {
        if (chat == null) {
            return;
        }
        byte b = 3;
        if (!gd2.T(chat)) {
            getMessagesController().R(getParentActivity(), chat.id, this, new x72(this, ze5Var, b), null);
            return;
        }
        id[] idVarArr = {ze5Var == null ? new id(3, null, getParentActivity()) : null};
        TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
        tL_channels_setDiscussionGroup.broadcast = ef7.i1(this.f);
        tL_channels_setDiscussionGroup.group = ef7.i1(chat);
        hl.e3(new ja2(this, idVarArr, getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new au0((Object) this, (Object) idVarArr, (Object) chat, (Object) ze5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.O = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(xd6.M0(2131751346, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 26));
        kpa a = this.simpleActionBar.u().a(0, R.drawable.outline_header_search);
        a.N();
        a.C0 = new q10(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(xd6.M0(2131745556, null));
        this.e = new ua2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n34 n34Var = new n34(context, null);
        this.d = n34Var;
        n34Var.b();
        this.d.setText(xd6.M0(2131747890, null));
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new e76(1, false));
        ra9 ra9Var2 = this.b;
        sa2 sa2Var = new sa2(this, context);
        this.a = sa2Var;
        ra9Var2.setAdapter(sa2Var);
        this.b.setVerticalScrollbarPosition(xd6.a0 ? 1 : 2);
        frameLayout.addView(this.b, rwe.c(-1.0f, -1));
        frameLayout.addView(this.d, rwe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u(this, (byte) 10));
        f0();
        return this.fragmentView;
    }

    public final void d0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.h.linked_chat_id));
            if (M0 != null) {
                this.w.add(M0);
            }
            kpa kpaVar = this.c;
            if (kpaVar != null) {
                kpaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new TLRPC.TL_channels_getGroupsForDiscussion(), new ye(this, (byte) 13));
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ra2 ra2Var;
        TLRPC.Chat M0;
        TLRPC.Chat chat = null;
        if (i == lq7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            if (j == this.F) {
                this.h = chatFull;
                d0();
                f0();
                return;
            }
            TLRPC.Chat chat2 = this.n;
            if (chat2 == null || chat2.id != j) {
                return;
            }
            try {
                this.r.dismiss();
            } catch (Throwable unused) {
            }
            this.r = null;
            e0(this.n, false);
            this.n = null;
            return;
        }
        if (i != 2) {
            if (i == lq7.y1) {
                if ((-this.F) == ((Long) objArr[0]).longValue()) {
                    zm5 zm5Var = this.parentLayout;
                    if (zm5Var == null || zm5Var.getLastFragment() != this) {
                        removeSelfFromStack();
                        return;
                    } else {
                        finishFragment();
                        return;
                    }
                }
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i3 = ef7.s5;
        if ((intValue & TLObject.FLAG_13) == 0 || this.f == null) {
            return;
        }
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.f.id));
        if (M02 != null) {
            this.f = M02;
        }
        if (this.w.size() > 0 && (M0 = getMessagesController().M0(Long.valueOf(((TLRPC.Chat) this.w.get(0)).id))) != null) {
            this.w.set(0, M0);
        }
        if (!this.s) {
            chat = this.f;
        } else if (this.w.size() > 0) {
            chat = (TLRPC.Chat) this.w.get(0);
        }
        if (chat == null || (ra2Var = this.E) == null) {
            return;
        }
        if (!this.Q) {
            ra2Var.setJoinRequest(chat.join_request);
        }
        if (this.P) {
            return;
        }
        this.E.setJoinToSend(chat.join_to_send);
    }

    public final void e0(TLRPC.Chat chat, boolean z) {
        String a0;
        TLRPC.ChatFull N0 = getMessagesController().N0(chat.id);
        byte b = 0;
        if (N0 == null) {
            if (z) {
                getMessagesController().e3(0, chat.id, true);
                this.n = chat;
                this.r = new id(3, null, getParentActivity());
                hl.e3(new ia2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        vsb.X(textView, xrb.j5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((xd6.a0 ? 5 : 3) | 48);
        if (gd2.t0(chat)) {
            boolean t0 = gd2.t0(this.f);
            String str = chat.title;
            TLRPC.Chat chat2 = this.f;
            a0 = !t0 ? xd6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751335, str, chat2.title) : xd6.a0("DiscussionLinkGroupPublicAlert", null, 2131751334, str, chat2.title);
        } else {
            a0 = xd6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751333, chat.title, this.f.title);
        }
        if (N0.hidden_prehistory) {
            StringBuilder l = b00.l(a0, "\n\n");
            l.append(xd6.M0(2131751336, null));
            a0 = l.toString();
        }
        textView.setText(hl.T2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.s(hl.M(12.0f));
        de0 de0Var = new de0(getParentActivity());
        de0Var.setRoundRadius(hl.M(20.0f));
        frameLayout.addView(de0Var, rwe.d(40, 40.0f, (xd6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        se4.x(textView2, xrb.E8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((xd6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(chat.title);
        boolean z2 = xd6.a0;
        frameLayout.addView(textView2, rwe.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, rwe.d(-2, -2.0f, (xd6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        rb0Var.p(chat);
        de0Var.g(chat, rb0Var);
        alertDialog$Builder.j(xd6.M0(2131751337, null), new ie((Object) this, (Object) N0, (Object) chat, (byte) 28));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        showDialog(alertDialog$Builder.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f0() {
        int i;
        TLRPC.Chat chat;
        sa2 sa2Var;
        kpa kpaVar;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z = this.s;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.F));
        this.f = M0;
        if (M0 == null) {
            return;
        }
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        int i2 = 1;
        this.N = 1;
        if (z) {
            if (this.h.linked_chat_id == 0) {
                this.N = 2;
                this.G = 1;
                i2 = 2;
            }
            this.H = i2;
            i = this.w.size() + i2;
            this.N = i;
            this.I = i;
            if (this.h.linked_chat_id != 0) {
                int i3 = i + 1;
                this.N = i3;
                this.G = i;
                i = i3;
            }
        } else {
            this.H = 1;
            int size = this.w.size();
            int i4 = 1 + size;
            this.I = i4;
            i = 2 + size;
            this.N = i;
            this.G = i4;
        }
        this.N = i + 1;
        this.K = i;
        if (z) {
            if (this.w.size() > 0 && this.h.linked_chat_id != 0) {
                chat = (TLRPC.Chat) this.w.get(0);
            }
            sa2Var = this.a;
            if (sa2Var != null) {
                sa2Var.f();
            }
            kpaVar = this.c;
            if (kpaVar == null) {
                kpaVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        chat = this.f;
        if (chat != null && ((!gd2.t0(chat) || z) && (chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users)))) {
            int i5 = this.N;
            this.N = i5 + 1;
            this.L = i5;
        }
        sa2Var = this.a;
        if (sa2Var != null) {
        }
        kpaVar = this.c;
        if (kpaVar == null) {
        }
    }

    public final void g0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.b != null) {
                int w0 = xrb.w0(null, xrb.y6, false);
                int w02 = xrb.w0(null, xrb.n6, false);
                if (this.R && w0 == this.S && w02 == this.T) {
                    return;
                }
                this.R = true;
                this.S = w0;
                this.T = w02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.b.getChildCount();
                    } else {
                        ra9 ra9Var = this.b;
                        hiddenChildCount = i == 1 ? ra9Var.getHiddenChildCount() : i == 2 ? ra9Var.getCachedChildCount() : ra9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.b.getChildAt(i2);
                        } else {
                            ra9 ra9Var2 = this.b;
                            X = i == 1 ? ra9Var2.X(i2) : i == 2 ? ra9Var2.Q(i2) : ra9Var2.P(i2);
                        }
                        if (X instanceof ul6) {
                            ul6 ul6Var = (ul6) X;
                            ul6Var.P = true;
                            ul6Var.I = w0;
                            ul6Var.J = w02;
                            if (i != 0) {
                                ((ul6) X).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        la2 la2Var = new la2(this, (byte) 0);
        arrayList.add(new xsb(this.b, 0, new Class[]{ul6.class}, new String[]{"statusColor"}, (Drawable[]) null, la2Var, xrb.y6));
        arrayList.add(new xsb(this.b, 0, new Class[]{ul6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, la2Var, xrb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, lq7.T);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, lq7.y1);
        d0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.T);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, lq7.y1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        sa2 sa2Var = this.a;
        if (sa2Var != null) {
            sa2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
