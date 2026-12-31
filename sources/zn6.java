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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zn6 extends e implements ss7 {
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
    public st a;
    public boolean a0;
    public rb9 b;
    public int b0;
    public iqb c;
    public Drawable c0;
    public lqb d;
    public Drawable d0;
    public kxb e;
    public Drawable e0;
    public final long f;
    public boolean f0;
    public boolean g0;
    public final boolean h;
    public boolean h0;
    public boolean i0;
    public final int j0;
    public boolean k0;
    public wa9 l0;
    public final ArrayList m0;
    public final long n;
    public final ArrayList n0;
    public final HashMap o0;
    public qw5 p0;
    public final ArrayList q0;
    public int r;
    public long r0;
    public int s;
    public boolean s0;
    public final boolean t0;
    public final bt3 u0;
    public boolean v0;
    public int w;
    public final ej4 w0;
    public int x;
    public final ep x0;
    public int y;

    public zn6(long j, int i, long j2) {
        super(null);
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new HashMap();
        this.q0 = new ArrayList();
        this.u0 = new bt3(this, (byte) 29);
        boolean z = false;
        this.v0 = false;
        this.w0 = new ej4(this, (byte) 14);
        this.x0 = new ep((int[]) null);
        this.n = j;
        this.j0 = i;
        iqb O0 = gg7.w1(this.currentAccount).O0(Long.valueOf(j));
        this.c = O0;
        this.h = gd2.T(O0) && !this.c.megagroup;
        if (j2 == 0) {
            j2 = zhf.h(getAccountInstance().a).n;
            this.f = j2;
        } else {
            this.f = j2;
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(j2));
        if (j2 == zhf.h(getAccountInstance().a).n || (b2 != null && !b2.bot)) {
            z = true;
        }
        this.t0 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.Di));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.i6));
        hashSet.add(Integer.valueOf(ave.p6));
        hashSet.add(Integer.valueOf(ave.o6));
        hashSet.add(Integer.valueOf(ave.P8));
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
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131748782, null));
        byte b = 8;
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, b));
        ju5 ju5Var = new ju5((byte) 6, context, this);
        this.fragmentView = ju5Var;
        ju5Var.setTag(Integer.valueOf(ave.U6));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setSectionsDrawBackground(true);
        nt ntVar = new nt(b, 1, false);
        this.b.setLayoutManager(ntVar);
        rb9 rb9Var2 = this.b;
        st stVar = new st((byte) 14, context, (Object) this);
        this.a = stVar;
        rb9Var2.setAdapter(stVar);
        this.b.setOnScrollListener(new ak1(this, ntVar, (byte) 5));
        this.l0 = new wa9(this.b, false);
        ad3 ad3Var = new ad3();
        ad3Var.n(420L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.b.setItemAnimator(ad3Var);
        this.b.setVerticalScrollbarPosition(rf6.a0 ? 1 : 2);
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new k0(this, context, (byte) 15));
        this.b.setOnItemLongClickListener(new sn6(this));
        this.c0 = context.getDrawable(R.drawable.msg_link_1);
        this.d0 = context.getDrawable(R.drawable.msg_link_2);
        this.e0 = context.getDrawable(R.drawable.large_income);
        this.c0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        v0(true);
        this.r0 = getConnectionsManager().getCurrentTime() - (System.currentTimeMillis() / 1000);
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.A1 && ((Long) objArr[0]).longValue() == (-this.n)) {
            fo5 fo5Var = this.parentLayout;
            if (fo5Var == null || fo5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        q20 q20Var = new q20(this, (byte) 10);
        arrayList.add(new dwe(this.b, 0, new Class[]{nn6.class}, new String[]{"statusColor"}, (Drawable[]) null, q20Var, ave.s6));
        arrayList.add(new dwe(this.b, 0, new Class[]{nn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, q20Var, ave.h6));
        arrayList.add(new dwe(this.b, 32, new Class[]{n23.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.H6));
        arrayList.add(new dwe(this.b, 0, new Class[]{n23.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.e7));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0() {
        rb9 rb9Var = this.b;
        if (rb9Var != null) {
            int childCount = rb9Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof w86) {
                    ((w86) childAt).h();
                }
            }
        }
        qw5 qw5Var = this.p0;
        if (qw5Var != null) {
            qw5Var.updateColors();
        }
    }

    public final void l0(kxb kxbVar) {
        a8e a8eVar = new a8e();
        a8eVar.link = kxbVar.link;
        a8eVar.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(a8eVar, new qn6(this, kxbVar, (byte) 2));
    }

    public final void m0(kxb kxbVar) {
        if (kxbVar.expire_date > 0) {
            kxbVar.expired = getConnectionsManager().getCurrentTime() >= kxbVar.expire_date;
            return;
        }
        int i = kxbVar.usage_limit;
        if (i > 0) {
            kxbVar.expired = kxbVar.usage >= i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        if ((r1.size() + (r7.n0.size() + r7.m0.size())) >= 5) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0(jxb jxbVar, TLObject tLObject) {
        wa9 wa9Var;
        this.a0 = false;
        ArrayList arrayList = this.q0;
        if (jxbVar == null) {
            pld pldVar = (pld) tLObject;
            for (int i = 0; i < pldVar.admins.size(); i++) {
                kqb kqbVar = pldVar.admins.get(i);
                if (kqbVar.admin_id != zhf.h(getAccountInstance().a).n) {
                    arrayList.add(kqbVar);
                }
            }
            for (int i2 = 0; i2 < pldVar.users.size(); i2++) {
                s8d s8dVar = pldVar.users.get(i2);
                this.o0.put(Long.valueOf(s8dVar.id), s8dVar);
            }
        }
        int i3 = this.b0;
        this.i0 = true;
        this.f0 = false;
        if (arrayList.size() > 0 && (wa9Var = this.l0) != null && !this.isPaused && this.k0) {
            wa9Var.b(i3 + 1);
        }
        if (this.f0) {
        }
        resumeDelayedFragmentAnimation();
        if (!this.f0 && !this.v0) {
            this.f0 = true;
            this.v0 = true;
            p0(false);
        }
        v0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x014a, code lost:
    
        if ((r9.q0.size() + (r10.size() + r4.size())) >= 5) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(kxb kxbVar, jxb jxbVar, TLObject tLObject, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        un6 s0 = s0();
        this.a0 = false;
        this.f0 = false;
        if (kxbVar != null) {
            this.e = kxbVar;
            lqb lqbVar = this.d;
            if (lqbVar != null) {
                lqbVar.exported_invite = kxbVar;
            }
        }
        long j = this.f;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.m0;
        if (jxbVar == null) {
            umd umdVar = (umd) tLObject;
            if (z) {
                for (int i = 0; i < umdVar.invites.size(); i++) {
                    kxb kxbVar2 = umdVar.invites.get(i);
                    m0(kxbVar2);
                    arrayList.add(kxbVar2);
                }
            } else {
                if (j != zhf.h(getAccountInstance().a).n && arrayList2.size() == 0 && umdVar.invites.size() > 0) {
                    this.e = umdVar.invites.get(0);
                    umdVar.invites.remove(0);
                }
                for (int i2 = 0; i2 < umdVar.invites.size(); i2++) {
                    kxb kxbVar3 = umdVar.invites.get(i2);
                    m0(kxbVar3);
                    arrayList2.add(kxbVar3);
                }
            }
            for (int i3 = 0; i3 < umdVar.users.size(); i3++) {
                this.o0.put(Long.valueOf(umdVar.users.get(i3).id), umdVar.users.get(i3));
            }
            int i4 = this.b0;
            if (umdVar.invites.size() == 0) {
                this.f0 = false;
            } else if (z) {
                this.f0 = arrayList.size() + 1 < umdVar.count;
            } else {
                this.f0 = arrayList2.size() + 1 < umdVar.count;
            }
            if (umdVar.invites.size() <= 0 || !this.k0) {
                z2 = true;
            } else {
                wa9 wa9Var = this.l0;
                if (wa9Var != null && !this.isPaused) {
                    wa9Var.b(i4 + 1);
                }
                z2 = false;
            }
            lqb lqbVar2 = this.d;
            if (lqbVar2 != null && !z) {
                lqbVar2.invitesCount = umdVar.count;
                getMessagesStorage().C1(this.d.invitesCount, this.n);
            }
        } else {
            this.f0 = false;
            z2 = false;
        }
        if (this.f0 || this.v0 || j != zhf.h(getAccountInstance().a).n) {
            z3 = this.f0;
            if (z3 || this.v0) {
                z4 = false;
                if (z3) {
                }
                resumeDelayedFragmentAnimation();
                if (z4) {
                    p0(false);
                }
                if (!z2 && this.a != null && this.b.getChildCount() > 0) {
                    u0(s0);
                    return;
                }
                v0(true);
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
        v0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.A1);
        super.onFragmentDestroy();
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
            k0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        qw5 qw5Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.k0 = true;
            if (z2 && (qw5Var = this.p0) != null && qw5Var.e2) {
                qw5Var.show();
            }
        }
        this.x0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.x0.d();
    }

    public final void p0(boolean z) {
        boolean z2 = this.h0;
        long j = this.n;
        byte b = 1;
        if (!z2 || this.i0) {
            hae haeVar = new hae();
            haeVar.peer = getMessagesController().n1(-j);
            long e = getUserConfig().e();
            long j2 = this.f;
            if (j2 == e) {
                haeVar.admin_id = getMessagesController().u1(getUserConfig().f());
            } else {
                haeVar.admin_id = getMessagesController().s1(j2);
            }
            boolean z3 = this.v0;
            if (z3) {
                haeVar.revoked = true;
                ArrayList arrayList = this.n0;
                if (!arrayList.isEmpty()) {
                    haeVar.flags |= 4;
                    haeVar.offset_link = ((kxb) c50.g(1, arrayList)).link;
                    haeVar.offset_date = ((kxb) c50.g(1, arrayList)).date;
                }
            } else {
                ArrayList arrayList2 = this.m0;
                if (!arrayList2.isEmpty()) {
                    haeVar.flags |= 4;
                    haeVar.offset_link = ((kxb) c50.g(1, arrayList2)).link;
                    haeVar.offset_date = ((kxb) c50.g(1, arrayList2)).date;
                }
            }
            this.a0 = true;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(haeVar, new vj1((Object) this, (Object) (this.s0 ? null : this.e), z3, (byte) 5)), getClassGuid());
        } else {
            this.a0 = true;
            d9e d9eVar = new d9e();
            d9eVar.peer = getMessagesController().n1(-j);
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(d9eVar, new pn6(this, b)), getClassGuid());
        }
        if (z) {
            v0(true);
        }
    }

    public final void q0(kxb kxbVar) {
        v8e v8eVar = new v8e();
        v8eVar.link = kxbVar.link;
        v8eVar.revoked = true;
        v8eVar.peer = getMessagesController().n1(-this.n);
        getConnectionsManager().sendRequest(v8eVar, new qn6(this, kxbVar, (byte) 1));
    }

    public final void r0() {
        if (this.f != zhf.h(getAccountInstance().a).n) {
            q0(this.e);
            return;
        }
        a9e a9eVar = new a9e();
        a9eVar.peer = getMessagesController().n1(-this.n);
        a9eVar.legacy_revoke_permanent = true;
        kxb kxbVar = this.e;
        this.e = null;
        this.d.exported_invite = null;
        int sendRequest = getConnectionsManager().sendRequest(a9eVar, new qn6(this, kxbVar, (byte) 0));
        pm.a4(this.b);
        getConnectionsManager().bindRequestToGuid(sendRequest, this.classGuid);
    }

    public final un6 s0() {
        un6 un6Var = new un6(this);
        un6Var.e(un6Var.h);
        un6Var.b = this.H;
        un6Var.c = this.I;
        un6Var.d = this.L;
        un6Var.e = this.M;
        un6Var.f = this.Y;
        un6Var.g = this.Z;
        un6Var.a = this.b0;
        un6Var.j.clear();
        un6Var.j.addAll(this.m0);
        un6Var.k.clear();
        un6Var.k.addAll(this.n0);
        return un6Var;
    }

    public final void t0(lqb lqbVar, kxb kxbVar) {
        this.d = lqbVar;
        this.e = kxbVar;
        this.s0 = gd2.t0(this.c);
        p0(true);
    }

    public final void u0(un6 un6Var) {
        if (this.isPaused || this.a == null || this.b == null) {
            v0(true);
            return;
        }
        v0(false);
        un6Var.e(un6Var.i);
        f48.a(un6Var, true).c(this.a);
        pm.a4(this.b);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        int i;
        st stVar;
        iqb O0 = gg7.w1(this.currentAccount).O0(Long.valueOf(this.n));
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
            boolean z2 = this.f != zhf.h(getAccountInstance().a).n;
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
                    stVar = this.a;
                    if (stVar == null && z) {
                        stVar.f();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty() || !arrayList3.isEmpty()) {
                int i19 = this.b0;
                this.b0 = i19 + 1;
                this.O = i19;
            }
            stVar = this.a;
            if (stVar == null) {
            }
        }
    }
}
