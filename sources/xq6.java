// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xq6 extends e implements uv7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public m82 a;
    public boolean a0;
    public kf9 b;
    public int b0;
    public tub c;
    public Drawable c0;
    public vub d;
    public Drawable d0;
    public xzb e;
    public Drawable e0;
    public final long f;
    public boolean f0;
    public boolean g0;
    public final boolean h;
    public boolean h0;
    public boolean i0;
    public final int j0;
    public boolean k0;
    public pe9 l0;
    public final ArrayList m0;
    public final long n;
    public final ArrayList n0;
    public final HashMap o0;
    public b06 p0;
    public final ArrayList q0;
    public int r;
    public long r0;
    public int s;
    public boolean s0;
    public final boolean t0;
    public final qu3 u0;
    public boolean v0;
    public int w;
    public final mk4 w0;
    public int x;
    public final cp x0;
    public int y;

    public xq6(long j, int i, long j2) {
        super(null);
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new HashMap();
        this.q0 = new ArrayList();
        this.u0 = new qu3(this, (byte) 29);
        boolean z = false;
        this.v0 = false;
        this.w0 = new mk4(this);
        this.x0 = new cp((int[]) null);
        this.n = j;
        this.j0 = i;
        tub O0 = gj7.w1(this.currentAccount).O0(Long.valueOf(j));
        this.c = O0;
        this.h = pe2.T(O0) && !this.c.megagroup;
        if (j2 == 0) {
            j2 = b6f.h(getAccountInstance().a).n;
            this.f = j2;
        } else {
            this.f = j2;
        }
        qzc b2 = getMessagesController().b2(Long.valueOf(j2));
        if (j2 == b6f.h(getAccountInstance().a).n || (b2 != null && !b2.bot)) {
            z = true;
        }
        this.t0 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.Di));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.i6));
        hashSet.add(Integer.valueOf(aje.p6));
        hashSet.add(Integer.valueOf(aje.o6));
        hashSet.add(Integer.valueOf(aje.P8));
        hashSet.add(Integer.valueOf(aje.a9));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131748782, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 7));
        sx5 sx5Var = new sx5((byte) 6, context, this);
        this.fragmentView = sx5Var;
        sx5Var.setTag(Integer.valueOf(aje.U6));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setSectionsDrawBackground(true);
        lt ltVar = new lt((byte) 8, 1, false);
        this.b.setLayoutManager(ltVar);
        kf9 kf9Var2 = this.b;
        m82 m82Var = new m82(this, context, (byte) 11);
        this.a = m82Var;
        kf9Var2.setAdapter(m82Var);
        this.b.setOnScrollListener(new rk1(this, ltVar, (byte) 5));
        this.l0 = new pe9(this.b, false);
        qe3 qe3Var = new qe3();
        qe3Var.n(420L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        this.b.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new k0(this, context, (byte) 15));
        this.b.setOnItemLongClickListener(new pq6(this));
        this.c0 = context.getDrawable(R.drawable.msg_link_1);
        this.d0 = context.getDrawable(R.drawable.msg_link_2);
        this.e0 = context.getDrawable(R.drawable.large_income);
        this.c0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        w0(true);
        this.r0 = getConnectionsManager().getCurrentTime() - (System.currentTimeMillis() / 1000);
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.A1 && ((Long) objArr[0]).longValue() == (-this.n)) {
            jr5 jr5Var = this.parentLayout;
            if (jr5Var == null || jr5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        v20 v20Var = new v20(this, (byte) 10);
        arrayList.add(new eke(this.b, 0, new Class[]{kq6.class}, new String[]{"statusColor"}, (Drawable[]) null, v20Var, aje.s6));
        arrayList.add(new eke(this.b, 0, new Class[]{kq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, v20Var, aje.h6));
        arrayList.add(new eke(this.b, 32, new Class[]{a43.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.H6));
        arrayList.add(new eke(this.b, 0, new Class[]{a43.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.e7));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        kf9 kf9Var = this.b;
        if (kf9Var != null) {
            int childCount = kf9Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof fc6) {
                    ((fc6) childAt).h();
                }
            }
        }
        b06 b06Var = this.p0;
        if (b06Var != null) {
            b06Var.updateColors();
        }
    }

    public final void m0(xzb xzbVar) {
        ewd ewdVar = new ewd();
        ewdVar.link = xzbVar.link;
        ewdVar.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(ewdVar, new nq6(this, xzbVar, (byte) 2));
    }

    public final void n0(xzb xzbVar) {
        if (xzbVar.expire_date > 0) {
            xzbVar.expired = getConnectionsManager().getCurrentTime() >= xzbVar.expire_date;
            return;
        }
        int i = xzbVar.usage_limit;
        if (i > 0) {
            xzbVar.expired = xzbVar.usage >= i;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        if ((r1.size() + (r7.n0.size() + r7.m0.size())) >= 5) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        pe9 pe9Var;
        this.a0 = false;
        ArrayList arrayList = this.q0;
        if (tL_error == null) {
            oad oadVar = (oad) tLObject;
            for (int i = 0; i < oadVar.admins.size(); i++) {
                uub uubVar = oadVar.admins.get(i);
                if (uubVar.admin_id != b6f.h(getAccountInstance().a).n) {
                    arrayList.add(uubVar);
                }
            }
            for (int i2 = 0; i2 < oadVar.users.size(); i2++) {
                qzc qzcVar = oadVar.users.get(i2);
                this.o0.put(Long.valueOf(qzcVar.id), qzcVar);
            }
        }
        int i3 = this.b0;
        this.i0 = true;
        this.f0 = false;
        if (arrayList.size() > 0 && (pe9Var = this.l0) != null && !this.isPaused && this.k0) {
            pe9Var.b(i3 + 1);
        }
        if (this.f0) {
        }
        resumeDelayedFragmentAnimation();
        if (!this.f0 && !this.v0) {
            this.f0 = true;
            this.v0 = true;
            q0(false);
        }
        w0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.A1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        b06 b06Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.k0 = true;
            if (z2 && (b06Var = this.p0) != null && b06Var.e2) {
                b06Var.show();
            }
        }
        this.x0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.x0.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x014a, code lost:
    
        if ((r9.q0.size() + (r10.size() + r4.size())) >= 5) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0(xzb xzbVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        rq6 t0 = t0();
        this.a0 = false;
        this.f0 = false;
        if (xzbVar != null) {
            this.e = xzbVar;
            vub vubVar = this.d;
            if (vubVar != null) {
                vubVar.exported_invite = xzbVar;
            }
        }
        long j = this.f;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.m0;
        if (tL_error == null) {
            tbd tbdVar = (tbd) tLObject;
            if (z) {
                for (int i = 0; i < tbdVar.invites.size(); i++) {
                    xzb xzbVar2 = tbdVar.invites.get(i);
                    n0(xzbVar2);
                    arrayList.add(xzbVar2);
                }
            } else {
                if (j != b6f.h(getAccountInstance().a).n && arrayList2.size() == 0 && tbdVar.invites.size() > 0) {
                    this.e = tbdVar.invites.get(0);
                    tbdVar.invites.remove(0);
                }
                for (int i2 = 0; i2 < tbdVar.invites.size(); i2++) {
                    xzb xzbVar3 = tbdVar.invites.get(i2);
                    n0(xzbVar3);
                    arrayList2.add(xzbVar3);
                }
            }
            for (int i3 = 0; i3 < tbdVar.users.size(); i3++) {
                this.o0.put(Long.valueOf(tbdVar.users.get(i3).id), tbdVar.users.get(i3));
            }
            int i4 = this.b0;
            if (tbdVar.invites.size() == 0) {
                this.f0 = false;
            } else if (z) {
                this.f0 = arrayList.size() + 1 < tbdVar.count;
            } else {
                this.f0 = arrayList2.size() + 1 < tbdVar.count;
            }
            if (tbdVar.invites.size() <= 0 || !this.k0) {
                z2 = true;
            } else {
                pe9 pe9Var = this.l0;
                if (pe9Var != null && !this.isPaused) {
                    pe9Var.b(i4 + 1);
                }
                z2 = false;
            }
            vub vubVar2 = this.d;
            if (vubVar2 != null && !z) {
                vubVar2.invitesCount = tbdVar.count;
                getMessagesStorage().B1(this.d.invitesCount, this.n);
            }
        } else {
            this.f0 = false;
            z2 = false;
        }
        if (this.f0 || this.v0 || j != b6f.h(getAccountInstance().a).n) {
            z3 = this.f0;
            if (z3 || this.v0) {
                z4 = false;
                if (z3) {
                }
                resumeDelayedFragmentAnimation();
                if (z4) {
                    q0(false);
                }
                if (!z2 && this.a != null && this.b.getChildCount() > 0) {
                    v0(t0);
                    return;
                }
                w0(true);
            }
            this.f0 = true;
            this.v0 = true;
        } else {
            this.f0 = true;
            this.h0 = true;
        }
        z3 = true;
        z4 = true;
        if (z3) {
        }
        resumeDelayedFragmentAnimation();
        if (z4) {
        }
        if (!z2) {
        }
        w0(true);
    }

    public final void q0(boolean z) {
        boolean z2 = this.h0;
        long j = this.n;
        byte b = 1;
        if (!z2 || this.i0) {
            lyd lydVar = new lyd();
            lydVar.peer = getMessagesController().n1(-j);
            long e = getUserConfig().e();
            long j2 = this.f;
            if (j2 == e) {
                lydVar.admin_id = getMessagesController().u1(getUserConfig().f());
            } else {
                lydVar.admin_id = getMessagesController().s1(j2);
            }
            boolean z3 = this.v0;
            if (z3) {
                lydVar.revoked = true;
                ArrayList arrayList = this.n0;
                if (!arrayList.isEmpty()) {
                    lydVar.flags |= 4;
                    lydVar.offset_link = ((xzb) h50.g(1, arrayList)).link;
                    lydVar.offset_date = ((xzb) h50.g(1, arrayList)).date;
                }
            } else {
                ArrayList arrayList2 = this.m0;
                if (!arrayList2.isEmpty()) {
                    lydVar.flags |= 4;
                    lydVar.offset_link = ((xzb) h50.g(1, arrayList2)).link;
                    lydVar.offset_date = ((xzb) h50.g(1, arrayList2)).date;
                }
            }
            this.a0 = true;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(lydVar, new lk1((Object) this, (Object) (this.s0 ? null : this.e), z3, (byte) 5)), getClassGuid());
        } else {
            this.a0 = true;
            hxd hxdVar = new hxd();
            hxdVar.peer = getMessagesController().n1(-j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(hxdVar, new lq6(this, b)), getClassGuid());
        }
        if (z) {
            w0(true);
        }
    }

    public final void r0(xzb xzbVar) {
        zwd zwdVar = new zwd();
        zwdVar.link = xzbVar.link;
        zwdVar.revoked = true;
        zwdVar.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(zwdVar, new nq6(this, xzbVar, (byte) 1));
    }

    public final void s0() {
        if (this.f != b6f.h(getAccountInstance().a).n) {
            r0(this.e);
            return;
        }
        exd exdVar = new exd();
        exdVar.peer = getMessagesController().n1(-this.n);
        exdVar.legacy_revoke_permanent = true;
        xzb xzbVar = this.e;
        this.e = null;
        this.d.exported_invite = null;
        int sendRequest = getConnectionsManager().sendRequest(exdVar, new nq6(this, xzbVar, (byte) 0));
        nm.a4(this.b);
        getConnectionsManager().bindRequestToGuid(sendRequest, this.classGuid);
    }

    public final rq6 t0() {
        rq6 rq6Var = new rq6(this);
        rq6Var.e(rq6Var.h);
        rq6Var.b = this.H;
        rq6Var.c = this.I;
        rq6Var.d = this.L;
        rq6Var.e = this.M;
        rq6Var.f = this.Y;
        rq6Var.g = this.Z;
        rq6Var.a = this.b0;
        rq6Var.j.clear();
        rq6Var.j.addAll(this.m0);
        rq6Var.k.clear();
        rq6Var.k.addAll(this.n0);
        return rq6Var;
    }

    public final void u0(vub vubVar, xzb xzbVar) {
        this.d = vubVar;
        this.e = xzbVar;
        this.s0 = pe2.t0(this.c);
        q0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(rq6 rq6Var) {
        if (this.isPaused || this.a == null || this.b == null) {
            w0(true);
            return;
        }
        w0(false);
        rq6Var.e(rq6Var.i);
        s2f.b(rq6Var, true).c(this.a);
        nm.a4(this.b);
    }

    public final void w0(boolean z) {
        int i;
        m82 m82Var;
        tub O0 = gj7.w1(this.currentAccount).O0(Long.valueOf(this.n));
        this.c = O0;
        if (O0 != null) {
            this.U = -1;
            this.V = -1;
            this.H = -1;
            this.I = -1;
            this.J = -1;
            this.L = -1;
            this.M = -1;
            this.P = -1;
            this.N = -1;
            this.O = -1;
            this.R = -1;
            this.Q = -1;
            this.S = -1;
            this.r = -1;
            this.y = -1;
            this.Z = -1;
            this.Y = -1;
            this.X = -1;
            this.W = -1;
            this.T = -1;
            this.x = -1;
            this.K = -1;
            this.b0 = 0;
            boolean z2 = this.f != b6f.h(getAccountInstance().a).n;
            int i2 = this.b0;
            int i3 = i2 + 1;
            if (z2) {
                this.U = i2;
                i = i2 + 2;
                this.b0 = i;
                this.V = i3;
            } else {
                this.b0 = i3;
                this.r = i2;
                i = i3;
            }
            this.s = i;
            int i4 = i + 2;
            this.b0 = i4;
            this.w = i + 1;
            ArrayList arrayList = this.m0;
            if (!z2) {
                this.x = i4;
                this.b0 = i + 4;
                this.y = i + 3;
            } else if (!arrayList.isEmpty()) {
                int i5 = this.b0;
                this.x = i5;
                this.b0 = i5 + 2;
                this.T = i5 + 1;
            }
            if (!arrayList.isEmpty()) {
                int i6 = this.b0;
                this.H = i6;
                int size = arrayList.size() + i6;
                this.b0 = size;
                this.I = size;
            }
            if (!z2 && arrayList.isEmpty() && this.y >= 0 && (!this.a0 || this.h0 || this.v0)) {
                int i7 = this.b0;
                this.b0 = i7 + 1;
                this.S = i7;
            }
            if (!z2) {
                ArrayList arrayList2 = this.q0;
                if (arrayList2.size() > 0) {
                    if ((!arrayList.isEmpty() || this.y >= 0) && this.S == -1) {
                        int i8 = this.b0;
                        this.b0 = i8 + 1;
                        this.X = i8;
                    }
                    int i9 = this.b0;
                    int i10 = i9 + 1;
                    this.b0 = i10;
                    this.W = i9;
                    this.Y = i10;
                    int size2 = arrayList2.size() + i10;
                    this.b0 = size2;
                    this.Z = size2;
                }
            }
            ArrayList arrayList3 = this.n0;
            if (!arrayList3.isEmpty()) {
                if (this.Y >= 0) {
                    int i11 = this.b0;
                    this.b0 = i11 + 1;
                    this.N = i11;
                } else if ((!arrayList.isEmpty() || this.y >= 0) && this.S == -1) {
                    int i12 = this.b0;
                    this.b0 = i12 + 1;
                    this.N = i12;
                } else if (z2 && this.H == -1) {
                    int i13 = this.b0;
                    this.b0 = i13 + 1;
                    this.N = i13;
                }
                int i14 = this.b0;
                int i15 = i14 + 1;
                this.b0 = i15;
                this.P = i14;
                this.L = i15;
                int size3 = arrayList3.size() + i15;
                this.M = size3;
                this.Q = size3;
                this.b0 = size3 + 2;
                this.R = size3 + 1;
            }
            if (!this.h0 && !this.v0 && ((this.a0 || this.f0) && !z2)) {
                int i16 = this.b0;
                this.b0 = i16 + 1;
                this.J = i16;
            }
            if (!arrayList.isEmpty()) {
                int i17 = this.I;
                int i18 = this.b0;
                if (i17 == i18) {
                    this.b0 = i18 + 1;
                    this.K = i18;
                    m82Var = this.a;
                    if (m82Var == null && z) {
                        m82Var.f();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
                int i19 = this.b0;
                this.b0 = i19 + 1;
                this.O = i19;
            }
            m82Var = this.a;
            if (m82Var == null) {
            }
        }
    }
}
