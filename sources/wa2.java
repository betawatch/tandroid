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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wa2 extends e implements ss7 {
    public ea2 H;
    public long I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public int W;
    public st a;
    public rb9 b;
    public woa c;
    public j44 d;
    public q32 e;
    public iqb f;
    public lqb h;
    public iqb n;
    public bf r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.p6));
        hashSet.add(Integer.valueOf(ave.o6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.a9));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.R = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131751312, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 26));
        woa a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new n30(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        this.e = new q32(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.d = j44Var;
        j44Var.b();
        this.d.setText(rf6.M0(2131747703, null));
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new l86(1, false));
        rb9 rb9Var2 = this.b;
        st stVar = new st((byte) 2, context, (Object) this);
        this.a = stVar;
        rb9Var2.setAdapter(stVar);
        this.b.setVerticalScrollbarPosition(rf6.a0 ? 1 : 2);
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        frameLayout.addView(this.d, g2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t(this, (byte) 11));
        n0();
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ea2 ea2Var;
        iqb O0;
        iqb iqbVar = null;
        if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            long j = lqbVar.id;
            if (j == this.I) {
                this.h = lqbVar;
                l0();
                n0();
                return;
            }
            iqb iqbVar2 = this.n;
            if (iqbVar2 == null || iqbVar2.id != j) {
                return;
            }
            try {
                this.r.dismiss();
            } catch (Throwable unused) {
            }
            this.r = null;
            m0(false, this.n);
            this.n = null;
            return;
        }
        if (i != 2) {
            if (i == ws7.A1) {
                if ((-this.I) == ((Long) objArr[0]).longValue()) {
                    fo5 fo5Var = this.parentLayout;
                    if (fo5Var == null || fo5Var.getLastFragment() != this) {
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
        int i3 = gg7.A5;
        if ((intValue & TLObject.FLAG_13) == 0 || this.f == null) {
            return;
        }
        iqb O02 = getMessagesController().O0(Long.valueOf(this.f.id));
        if (O02 != null) {
            this.f = O02;
        }
        if (this.w.size() > 0 && (O0 = getMessagesController().O0(Long.valueOf(((iqb) this.w.get(0)).id))) != null) {
            this.w.set(0, O0);
        }
        if (!this.s) {
            iqbVar = this.f;
        } else if (this.w.size() > 0) {
            iqbVar = (iqb) this.w.get(0);
        }
        if (iqbVar == null || (ea2Var = this.H) == null) {
            return;
        }
        if (!this.T) {
            ea2Var.setJoinRequest(iqbVar.join_request);
        }
        if (this.S) {
            return;
        }
        this.H.setJoinToSend(iqbVar.join_to_send);
    }

    public final /* synthetic */ void e0(bf[] bfVarArr) {
        try {
            bfVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        bfVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        ws7 f = ws7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ws7.V, this.h, 0, bool, bool);
        pm.i3(new qa2(this, (byte) 1), 1000L);
        if (this.s) {
            return;
        }
        finishFragment();
    }

    public final /* synthetic */ void f0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ra2 ra2Var = new ra2(this, (byte) 0);
        arrayList.add(new dwe(this.b, 0, new Class[]{nn6.class}, new String[]{"statusColor"}, (Drawable[]) null, ra2Var, ave.s6));
        arrayList.add(new dwe(this.b, 0, new Class[]{nn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ra2Var, ave.h6));
        return arrayList;
    }

    public final /* synthetic */ void i0(bf[] bfVarArr, iqb iqbVar, qg5 qg5Var) {
        byte b = 0;
        bf bfVar = bfVarArr[0];
        if (bfVar != null) {
            try {
                bfVar.dismiss();
            } catch (Throwable unused) {
            }
            bfVarArr[0] = null;
        }
        this.h.linked_chat_id = iqbVar.id;
        ws7 f = ws7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ws7.V, this.h, 0, bool, bool);
        pm.i3(new qa2(this, b), 1000L);
        if (qg5Var == null) {
            finishFragment();
        } else {
            removeSelfFromStack();
            qg5Var.finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void k0(iqb iqbVar, qg5 qg5Var) {
        if (iqbVar == null) {
            return;
        }
        byte b = 3;
        if (!gd2.T(iqbVar)) {
            getMessagesController().R(getParentActivity(), iqbVar.id, this, new y72(this, qg5Var, b), null);
            return;
        }
        bf[] bfVarArr = {qg5Var == null ? new bf(3, null, getParentActivity()) : null};
        j3e j3eVar = new j3e();
        j3eVar.broadcast = gg7.k1(this.f);
        j3eVar.group = gg7.k1(iqbVar);
        pm.i3(new oa2(this, bfVarArr, getConnectionsManager().sendRequest(j3eVar, new gv0((Object) this, (Object) bfVarArr, (Object) iqbVar, (Object) qg5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void l0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            iqb O0 = getMessagesController().O0(Long.valueOf(this.h.linked_chat_id));
            if (O0 != null) {
                this.w.add(O0);
            }
            woa woaVar = this.c;
            if (woaVar != null) {
                woaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new ewd((byte) 18), new hg(this, (byte) 13));
        }
    }

    public final void m0(boolean z, iqb iqbVar) {
        String a0;
        lqb P0 = getMessagesController().P0(iqbVar.id);
        byte b = 2;
        if (P0 == null) {
            if (z) {
                getMessagesController().h3(0, iqbVar.id, true);
                this.n = iqbVar;
                this.r = new bf(3, null, getParentActivity());
                pm.i3(new qa2(this, b), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        bwe.X(textView, ave.d5, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((rf6.a0 ? 5 : 3) | 48);
        if (gd2.t0(iqbVar)) {
            boolean t0 = gd2.t0(this.f);
            String str = iqbVar.title;
            iqb iqbVar2 = this.f;
            a0 = !t0 ? rf6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751301, str, iqbVar2.title) : rf6.a0("DiscussionLinkGroupPublicAlert", null, 2131751300, str, iqbVar2.title);
        } else {
            a0 = rf6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751299, iqbVar.title, this.f.title);
        }
        if (P0.hidden_prehistory) {
            StringBuilder l = c50.l(a0, "\n\n");
            l.append(rf6.M0(2131751302, null));
            a0 = l.toString();
        }
        textView.setText(pm.X2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.s(pm.M(12.0f));
        wf0 wf0Var = new wf0(getParentActivity());
        wf0Var.setRoundRadius(pm.M(20.0f));
        frameLayout.addView(wf0Var, g2i.d(40, 40.0f, (rf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        of4.x(textView2, ave.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity((rf6.a0 ? 5 : 3) | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(iqbVar.title);
        boolean z2 = rf6.a0;
        frameLayout.addView(textView2, g2i.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
        frameLayout.addView(textView, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        nd0Var.o(iqbVar);
        wf0Var.g(iqbVar, nd0Var);
        alertDialog$Builder.j(rf6.M0(2131751303, null), new cg((Object) this, (Object) P0, (Object) iqbVar, (byte) 28));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        showDialog(alertDialog$Builder.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0() {
        int i;
        iqb iqbVar;
        st stVar;
        woa woaVar;
        jqb jqbVar;
        boolean z = this.s;
        iqb O0 = getMessagesController().O0(Long.valueOf(this.I));
        this.f = O0;
        if (O0 == null) {
            return;
        }
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        int i2 = 1;
        this.Q = 1;
        if (z) {
            if (this.h.linked_chat_id == 0) {
                this.Q = 2;
                this.J = 1;
                i2 = 2;
            }
            this.K = i2;
            i = this.w.size() + i2;
            this.Q = i;
            this.L = i;
            if (this.h.linked_chat_id != 0) {
                int i3 = i + 1;
                this.Q = i3;
                this.J = i;
                i = i3;
            }
        } else {
            this.K = 1;
            int size = this.w.size();
            int i4 = 1 + size;
            this.L = i4;
            i = 2 + size;
            this.Q = i;
            this.J = i4;
        }
        this.Q = i + 1;
        this.N = i;
        if (z) {
            if (this.w.size() > 0 && this.h.linked_chat_id != 0) {
                iqbVar = (iqb) this.w.get(0);
            }
            stVar = this.a;
            if (stVar != null) {
                stVar.f();
            }
            woaVar = this.c;
            if (woaVar == null) {
                woaVar.setVisibility(this.w.size() <= 10 ? 8 : 0);
                return;
            }
            return;
        }
        iqbVar = this.f;
        if (iqbVar != null && ((!gd2.t0(iqbVar) || z) && (iqbVar.creator || ((jqbVar = iqbVar.admin_rights) != null && jqbVar.ban_users)))) {
            int i5 = this.Q;
            this.Q = i5 + 1;
            this.O = i5;
        }
        stVar = this.a;
        if (stVar != null) {
        }
        woaVar = this.c;
        if (woaVar == null) {
        }
    }

    public final void o0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.b != null) {
                int v0 = ave.v0(null, ave.s6, false);
                int v02 = ave.v0(null, ave.h6, false);
                if (this.U && v0 == this.V && v02 == this.W) {
                    return;
                }
                this.U = true;
                this.V = v0;
                this.W = v02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.b.getChildCount();
                    } else {
                        rb9 rb9Var = this.b;
                        hiddenChildCount = i == 1 ? rb9Var.getHiddenChildCount() : i == 2 ? rb9Var.getCachedChildCount() : rb9Var.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.b.getChildAt(i2);
                        } else {
                            rb9 rb9Var2 = this.b;
                            Z = i == 1 ? rb9Var2.Z(i2) : i == 2 ? rb9Var2.S(i2) : rb9Var2.R(i2);
                        }
                        if (Z instanceof nn6) {
                            nn6 nn6Var = (nn6) Z;
                            nn6Var.S = true;
                            nn6Var.L = v0;
                            nn6Var.M = v02;
                            if (i != 0) {
                                ((nn6) Z).d(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ws7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ws7.A1);
        l0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            o0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
