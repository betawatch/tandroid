// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class z2a extends woc implements tj4, as7, tm5 {
    public w2a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public r7 E0;
    public r7 F0;
    public r7 G0;
    public r7 H0;
    public r6 I0;
    public l1a J0;
    public final int K0;
    public boolean L0;
    public final rl3 M0;
    public String N0;
    public kj4 O0;
    public final uj4 P0;
    public int Q0;
    public boolean R0;
    public final uu2 S0;
    public final psa T0;
    public final int U0;
    public int V0;
    public final yn0 W;
    public final long W0;
    public int X0;
    public int Y0;
    public hea Z0;
    public final FrameLayout a0;
    public im0 a1;
    public final s1a b0;
    public final m2a c0;
    public final yd3 d0;
    public final s2a e0;
    public final v86 f0;
    public final qb9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final m2a j0;
    public final v86 k0;
    public final mc9 l0;
    public final u2a m0;
    public final FrameLayout n0;
    public final m2a o0;
    public final v86 p0;
    public final mc9 q0;
    public final n2a r0;
    public final so8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final m2a v0;
    public final v86 w0;
    public final mc9 x0;
    public final q2a y0;
    public ImageView z0;

    public z2a(Activity activity, rl3 rl3Var, int i, int i2, int i3, long j, uu2 uu2Var) {
        super(activity, null);
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i4 = ygc.t0;
        this.K0 = i4;
        this.V0 = 0;
        this.U0 = i3;
        this.W0 = j;
        this.M0 = rl3Var;
        this.S0 = uu2Var;
        yd3 yd3Var = new yd3();
        this.d0 = yd3Var;
        yd3Var.c = (short) 150;
        yd3Var.e = (short) 350;
        yd3Var.f = (short) 0;
        yd3Var.g = (short) 0;
        yd3Var.d = (short) 0;
        yd3Var.i = new OvershootInterpolator(1.1f);
        yd3Var.o = j63.h;
        yk3 yk3Var = (yk3) this;
        this.e0 = new s2a(yk3Var, activity, rl3Var, i, i2, yd3Var, rl3Var.G, rl3Var, activity);
        byte b = 1;
        if (i2 == 15) {
            ArrayList o3 = rl3Var.o3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < o3.size(); i5 = u5f.c(i5, 1, ((TLRPC.Dialog) o3.get(i5)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        this.T0 = (psa) rl3Var.getFragmentView();
        s1a s1aVar = new s1a(b, activity, yk3Var);
        this.b0 = s1aVar;
        s1aVar.setItemAnimator(this.d0);
        s1aVar.setPivotY(0.0f);
        s1aVar.setClipToPadding(false);
        s1aVar.setAdapter(this.e0);
        s1aVar.setVerticalScrollBarEnabled(true);
        s1aVar.setInstantClick(true);
        byte b2 = 2;
        s1aVar.setVerticalScrollbarPosition(pf6.a0 ? 1 : 2);
        v86 v86Var = new v86(1, false);
        this.f0 = v86Var;
        s1aVar.setLayoutManager(v86Var);
        s1aVar.X1 = true;
        s1aVar.Y1 = false;
        s1aVar.setOnScrollListener(new o2a(yk3Var, rl3Var, b2));
        byte b3 = 3;
        s1aVar.H0(new f1a(yk3Var, b3));
        uj4 uj4Var = new uj4(this.M0);
        this.P0 = uj4Var;
        ru ruVar = uj4Var.b;
        ruVar.setClipToPadding(false);
        ruVar.j(new r2a(yk3Var, b));
        ruVar.H0(new f1a(yk3Var, b3));
        uj4Var.setUiCallback(this);
        uj4Var.setVisibility(8);
        uj4Var.setChatPreviewDelegate(uu2Var);
        ln4 ln4Var = new ln4(activity, null);
        ln4Var.setViewType(1);
        m2a m2aVar = new m2a(yk3Var, activity, ln4Var, b2);
        this.c0 = m2aVar;
        m2aVar.d.setText(pf6.M0(2131747885, null));
        m2aVar.e.setVisibility(8);
        m2aVar.setVisibility(8);
        m2aVar.addView(ln4Var, 0);
        m2aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(m2aVar);
        frameLayout.addView(s1aVar);
        frameLayout.addView(uj4Var);
        s1aVar.setEmptyView(m2aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        t2a t2aVar = new t2a(yk3Var);
        t2aVar.m = false;
        t2aVar.C = false;
        j63 j63Var = j63.h;
        t2aVar.o(j63Var);
        t2aVar.n(350L);
        mc9 mc9Var = new mc9(activity, null);
        this.l0 = mc9Var;
        mc9Var.setItemAnimator(t2aVar);
        mc9Var.setPivotY(0.0f);
        mc9Var.setVerticalScrollBarEnabled(true);
        mc9Var.setInstantClick(true);
        mc9Var.setVerticalScrollbarPosition(pf6.a0 ? 1 : 2);
        v86 v86Var2 = new v86(1, false);
        this.k0 = v86Var2;
        mc9Var.setLayoutManager(v86Var2);
        mc9Var.X1 = true;
        mc9Var.Y1 = false;
        mc9Var.setClipToPadding(false);
        ln4 ln4Var2 = new ln4(activity, null);
        ln4Var2.setViewType(1);
        m2a m2aVar2 = new m2a(yk3Var, activity, ln4Var2, (byte) 3);
        this.j0 = m2aVar2;
        m2aVar2.d.setText(pf6.M0(2131747885, null));
        m2aVar2.e.setVisibility(8);
        m2aVar2.setVisibility(8);
        m2aVar2.addView(ln4Var2, 0);
        m2aVar2.e(true, false);
        frameLayout2.addView(m2aVar2);
        frameLayout2.addView(mc9Var);
        mc9Var.setEmptyView(m2aVar2);
        byte b4 = 3;
        u2a u2aVar = new u2a(yk3Var, mc9Var, activity, this.K0, i3, rl3Var);
        this.m0 = u2aVar;
        mc9Var.setAdapter(u2aVar);
        mc9Var.setOnScrollListener(new o2a(yk3Var, rl3Var, b4));
        mc9Var.H0(new f1a(yk3Var, b4));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        l2a l2aVar = new l2a(yk3Var);
        byte b5 = 0;
        l2aVar.m = false;
        l2aVar.C = false;
        l2aVar.o(j63Var);
        l2aVar.n(350L);
        mc9 mc9Var2 = new mc9(activity, null);
        this.q0 = mc9Var2;
        mc9Var2.setItemAnimator(l2aVar);
        mc9Var2.setPivotY(0.0f);
        mc9Var2.setClipToPadding(false);
        mc9Var2.setVerticalScrollBarEnabled(true);
        mc9Var2.setInstantClick(true);
        mc9Var2.setVerticalScrollbarPosition(pf6.a0 ? 1 : 2);
        v86 v86Var3 = new v86(1, false);
        this.p0 = v86Var3;
        mc9Var2.setLayoutManager(v86Var3);
        mc9Var2.X1 = true;
        mc9Var2.Y1 = false;
        ln4 ln4Var3 = new ln4(activity, null);
        ln4Var3.setViewType(1);
        m2a m2aVar3 = new m2a(yk3Var, activity, ln4Var3, b5);
        this.o0 = m2aVar3;
        m2aVar3.d.setText(pf6.M0(2131747885, null));
        m2aVar3.e.setVisibility(8);
        m2aVar3.setVisibility(8);
        m2aVar3.addView(ln4Var3, 0);
        m2aVar3.e(true, false);
        frameLayout3.addView(m2aVar3);
        frameLayout3.addView(mc9Var2);
        mc9Var2.setEmptyView(m2aVar3);
        n2a n2aVar = new n2a(yk3Var, mc9Var2, activity, this.K0, i3);
        this.r0 = n2aVar;
        mc9Var2.setAdapter(n2aVar);
        mc9Var2.setOnScrollListener(new o2a(yk3Var, rl3Var, b5));
        mc9Var2.H0(new f1a(yk3Var, (byte) 3));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        p2a p2aVar = new p2a(yk3Var);
        p2aVar.m = false;
        p2aVar.C = false;
        p2aVar.o(j63Var);
        p2aVar.n(350L);
        mc9 mc9Var3 = new mc9(activity, null);
        this.x0 = mc9Var3;
        mc9Var3.setItemAnimator(p2aVar);
        mc9Var3.setPivotY(0.0f);
        byte b6 = 1;
        mc9Var3.setVerticalScrollBarEnabled(true);
        mc9Var3.setInstantClick(true);
        mc9Var3.setVerticalScrollbarPosition(pf6.a0 ? 1 : 2);
        v86 v86Var4 = new v86(1, false);
        this.w0 = v86Var4;
        mc9Var3.setLayoutManager(v86Var4);
        mc9Var3.X1 = true;
        mc9Var3.Y1 = false;
        mc9Var3.setClipToPadding(false);
        ln4 ln4Var4 = new ln4(activity, null);
        ln4Var4.setViewType(1);
        m2a m2aVar4 = new m2a(yk3Var, activity, ln4Var4, b6);
        this.v0 = m2aVar4;
        m2aVar4.d.setText(pf6.M0(2131747885, null));
        m2aVar4.e.setVisibility(8);
        m2aVar4.setVisibility(8);
        m2aVar4.addView(ln4Var4, 0);
        m2aVar4.e(true, false);
        frameLayout4.addView(m2aVar4);
        frameLayout4.addView(mc9Var3);
        mc9Var3.setEmptyView(m2aVar4);
        q2a q2aVar = new q2a(yk3Var, mc9Var3, activity, this.K0);
        this.y0 = q2aVar;
        mc9Var3.setAdapter(q2aVar);
        mc9Var3.setOnScrollListener(new o2a(yk3Var, rl3Var, b6));
        mc9Var3.H0(new f1a(yk3Var, (byte) 3));
        this.g0 = new qb9(s1aVar, true);
        so8 so8Var = new so8(activity, rl3Var);
        this.s0 = so8Var;
        qfc qfcVar = so8Var.c;
        qfcVar.setClipToPadding(false);
        qfcVar.j(new r2a(yk3Var, (byte) 0));
        qfcVar.H0(new f1a(yk3Var, (byte) 3));
        yn0 yn0Var = new yn0(yk3Var);
        this.W = yn0Var;
        setAdapter(yn0Var);
    }

    public static bw1 L(int i, t87 t87Var) {
        Bundle bundle = new Bundle();
        long B0 = t87.B0(t87Var.k);
        if (uh3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (uh3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = zg7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", t87Var.e1());
        return new bw1(bundle);
    }

    public static void P(FrameLayout frameLayout, mc9 mc9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            mc9Var.x1(0, i, 0, i2);
        } else {
            mc9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mc9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void K() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            R();
            moc mocVar = this.N;
            if (mocVar != null && mocVar.getCurrentTabId() != 0) {
                this.N.e(0, 0);
            }
            s2a s2aVar = this.e0;
            if (s2aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((kk4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                s2aVar.T(i, str);
            }
        }
    }

    public final int M(int i) {
        int i2 = 0;
        while (true) {
            yn0 yn0Var = this.W;
            ArrayList arrayList = (ArrayList) yn0Var.b;
            ArrayList arrayList2 = (ArrayList) yn0Var.b;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (((y2a) arrayList2.get(i2)).a == 3 && ((y2a) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean N() {
        int i = this.K0;
        if (!ygc.h(i).p() && !zg7.s1(i).L3()) {
            for (t87 t87Var : this.C0.values()) {
                if (t87Var.F0() != null && t87Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(View view, int i, String str, boolean z) {
        boolean z2;
        m2a m2aVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        m2a m2aVar2 = this.c0;
        if (isEmpty) {
            m2aVar2.e.setVisibility(8);
        } else {
            m2aVar2.e.setVisibility(0);
            m2aVar2.e.setText(pf6.a0(null, null, 2131747883, str));
        }
        s2a s2aVar = this.e0;
        al3 al3Var = s2aVar.V;
        long a = al3Var != null ? al3Var.a() : 0L;
        long j2 = i == 0 ? 0L : a;
        int i2 = 0;
        int i3 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i2 >= arrayList.size()) {
                break;
            }
            kk4 kk4Var = (kk4) arrayList.get(i2);
            byte b = kk4Var.d;
            if (b == 4) {
                TLObject tLObject = kk4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !ne2.Y((TLRPC.Chat) tLObject)) {
                    j = -((TLRPC.Chat) kk4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                ik4 ik4Var = kk4Var.g;
                long j5 = ik4Var.b;
                j4 = ik4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        q2a q2aVar = this.y0;
        q2aVar.getClass();
        if (yi5.Y(str, null) == null) {
            K();
        }
        if (view == this.i0) {
            zg7.s1(this.K0).L0(0L);
            u2a u2aVar = this.m0;
            mc9 mc9Var = u2aVar.d;
            ArrayList arrayList2 = u2aVar.T;
            ArrayList arrayList3 = u2aVar.U;
            ArrayList arrayList4 = u2aVar.V;
            bf3 bf3Var = u2aVar.f0;
            u2aVar.X();
            if (!TextUtils.equals(str, u2aVar.e0)) {
                u2aVar.e0 = str;
                ol.r(bf3Var);
                boolean isEmpty2 = TextUtils.isEmpty(u2aVar.e0);
                ArrayList arrayList5 = u2aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    u2aVar.O(true);
                    u2aVar.d0++;
                    z5 = false;
                    u2aVar.Z = false;
                    u2aVar.a0 = false;
                    u2aVar.b0 = false;
                    u2aVar.c0 = 0;
                    if (mc9Var != null) {
                        mc9Var.z0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    ol.e3(bf3Var, 1000L);
                    u2aVar.Z = true;
                    u2aVar.a0 = true;
                    u2aVar.O(true);
                    if (mc9Var != null) {
                        z5 = false;
                        mc9Var.z0(0);
                    }
                }
                this.j0.b(this.Q0, z5);
                return;
            }
            z5 = false;
            this.j0.b(this.Q0, z5);
            return;
        }
        if (view == this.n0) {
            n2a n2aVar = this.r0;
            mc9 mc9Var2 = n2aVar.d;
            em3 em3Var = n2aVar.i0;
            if (TextUtils.equals(str, n2aVar.h0)) {
                z4 = false;
            } else {
                n2aVar.h0 = str;
                ol.r(em3Var);
                boolean isEmpty3 = TextUtils.isEmpty(n2aVar.h0);
                ArrayList arrayList6 = n2aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    n2aVar.O(true);
                    n2aVar.g0++;
                    z4 = false;
                    n2aVar.c0 = false;
                    n2aVar.d0 = false;
                    n2aVar.e0 = false;
                    n2aVar.f0 = 0;
                    if (mc9Var2 != null) {
                        mc9Var2.z0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    ol.e3(em3Var, 1000L);
                    n2aVar.c0 = true;
                    n2aVar.d0 = true;
                    n2aVar.O(true);
                    if (mc9Var2 != null) {
                        mc9Var2.z0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z4);
            if (TextUtils.isEmpty(str)) {
                n2aVar.W();
                return;
            }
            return;
        }
        so8 so8Var = this.s0;
        if (view == so8Var) {
            qfc qfcVar = so8Var.c;
            ArrayList arrayList7 = so8Var.n;
            if (TextUtils.equals(so8Var.x, str)) {
                return;
            }
            if (so8Var.L >= 0) {
                ConnectionsManager.getInstance(so8Var.b).cancelRequest(so8Var.L, true);
                so8Var.L = -1;
            }
            so8Var.w = false;
            so8Var.I.setLoading(false);
            so8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                so8Var.r = 0;
                z3 = true;
                so8Var.M++;
                so8Var.s = false;
                arrayList7.clear();
                so8Var.a(false);
            } else {
                z3 = true;
                so8Var.b(str);
                so8Var.r = 0;
                so8Var.M++;
                so8Var.s = false;
                arrayList7.clear();
            }
            so8Var.d();
            qfcVar.z0(0);
            qfcVar.g3.O(z3);
            return;
        }
        if (view == this.u0) {
            if (yi5.Y(str, null) != null) {
                if (z) {
                    this.w0.g1(0, 0);
                }
                q2aVar.Z(str);
                this.v0.b(this.Q0, false);
                return;
            }
            return;
        }
        if (view != this.a0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof uj4) {
                uj4 uj4Var = (uj4) view;
                uj4Var.setUseFromUserAsAvatar(a != 0);
                uj4Var.c.b(this.Q0, false);
                uj4Var.h(j2, this.W0, j6, j7, mk4.k3[((y2a) ((ArrayList) this.W.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof l1a) {
                l1a l1aVar = (l1a) view;
                l1aVar.a.b(this.Q0, false);
                l1aVar.L = str;
                l1aVar.d(false);
                return;
            }
            return;
        }
        uj4 uj4Var2 = this.P0;
        if (!(j2 == 0 && this.W0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            uj4Var2.setTag(1);
            uj4Var2.i(this.O0, false);
            uj4Var2.animate().setListener(null).cancel();
            if (z) {
                uj4Var2.setVisibility(0);
                uj4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (uj4Var2.getVisibility() != 0) {
                    uj4Var2.setVisibility(0);
                    uj4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                uj4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            m2aVar = m2aVar2;
            this.P0.h(j2, this.W0, j3, j4, null, i3, str, z2);
            m2aVar.setVisibility(8);
        } else {
            this.L0 = false;
            s2aVar.T(i3, str);
            s2aVar.B0 = this.O0;
            uj4Var2.animate().setListener(null).cancel();
            uj4Var2.i(null, false);
            if (z) {
                m2aVar2.e(!(s2aVar.E0 > 0), false);
                m2aVar2.e(s2aVar.E0 > 0, false);
            } else if (!s2aVar.M()) {
                m2aVar2.e(s2aVar.E0 > 0, true);
            }
            if (z) {
                uj4Var2.setVisibility(8);
            } else if (uj4Var2.getVisibility() != 8) {
                uj4Var2.animate().alpha(0.0f).setListener(new rb9((Object) this, (byte) 5)).setDuration(150L).start();
            }
            uj4Var2.setTag(null);
            m2aVar = m2aVar2;
        }
        m2aVar.b(this.Q0, false);
        uj4Var2.c.b(this.Q0, false);
    }

    public final void Q(boolean z) {
        lc9 lc9Var;
        lc9 lc9Var2;
        lc9 lc9Var3;
        al3 al3Var;
        if (this.B0 != z) {
            byte b = 18;
            rl3 rl3Var = this.M0;
            if (z) {
                if (rl3Var.getActionBar().B()) {
                    return;
                }
                if (!rl3Var.getActionBar().f("search_view_pager")) {
                    this.I0 = rl3Var.getActionBar().t("search_view_pager");
                    if (rl3Var.X) {
                        ImageView imageView = new ImageView(getContext());
                        this.z0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        this.z0.setImageDrawable(new de0(true));
                        vub.s(this.z0, xtb.y8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.z0;
                        int i = xtb.z8;
                        vub.R(imageView2, xtb.f0(xtb.w0(null, i, false), 1, -1), null, vub.M(i), null);
                        this.z0.setOnClickListener(new xs8(this, b));
                        this.I0.addView(this.z0, tye.p(54, 54, 0.0f, 16));
                    }
                    w2a w2aVar = new w2a(this.I0.getContext());
                    this.A0 = w2aVar;
                    w2aVar.setTextSize(18);
                    this.A0.setTypeface(ol.o());
                    w2a w2aVar2 = this.A0;
                    int i2 = xtb.y8;
                    dx9 dx9Var = new dx9((byte) 18);
                    dx9 dx9Var2 = new dx9((byte) 19);
                    int P = vub.P(i2, -1, 0, 0.0f, null);
                    dx9Var2.a(P, w2aVar2);
                    pub w = vub.w(101, w2aVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = dx9Var;
                    w.o = dx9Var2;
                    w.m = false;
                    w.g = P;
                    this.I0.addView(this.A0, tye.m(1.0f, 0, -1, rl3Var.X ? 18 : 72, 0, 0));
                    this.A0.setOnTouchListener(new d12((byte) 23));
                    r7 h = this.I0.h(203, R.drawable.avd_speed, ol.M(54.0f), pf6.M0(2131754796, null));
                    this.E0 = h;
                    if (h.getIconView() != null) {
                        vub.s(this.E0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.F0 = this.I0.h(es7.d3, R.drawable.msg_message, ol.M(54.0f), pf6.M0(2131754873, null));
                    this.G0 = this.I0.h(es7.e3, R.drawable.msg_forward, ol.M(54.0f), pf6.M0(2131750539, null));
                    this.H0 = this.I0.h(es7.f3, R.drawable.msg_delete, ol.M(54.0f), pf6.M0(2131751555, null));
                }
            }
            if (this.A0 != null) {
                s2a s2aVar = this.e0;
                ((ViewGroup.MarginLayoutParams) this.A0.getLayoutParams()).leftMargin = ol.M((rl3Var.X ? 18 : 72) + (s2aVar != null && (al3Var = s2aVar.V) != null && (al3Var.a() > 0L ? 1 : (al3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                w2a w2aVar3 = this.A0;
                w2aVar3.setLayoutParams(w2aVar3.getLayoutParams());
            }
            if (rl3Var.getActionBar().getBackButton() != null && (rl3Var.getActionBar().getBackButton().getDrawable() instanceof f67)) {
                de0 de0Var = new de0(false);
                rl3Var.getActionBar().setBackButtonDrawable(de0Var);
                de0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                ol.u1(rl3Var.getParentActivity().getCurrentFocus());
                rl3Var.getActionBar().V(null, null);
                this.A0.a(hashMap.size(), false);
                this.E0.setVisibility(N() ? 0 : 8);
                this.F0.setVisibility(0);
                this.G0.setVisibility(0);
                this.H0.setVisibility(0);
                return;
            }
            rl3Var.getActionBar().A();
            hashMap.clear();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if ((getChildAt(i3) instanceof uj4) && (lc9Var3 = ((uj4) getChildAt(i3)).d) != null) {
                    lc9Var3.f();
                }
                if (getChildAt(i3) instanceof l1a) {
                    ((l1a) getChildAt(i3)).d(true);
                }
            }
            uj4 uj4Var = this.P0;
            if (uj4Var != null && (lc9Var2 = uj4Var.d) != null) {
                lc9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof uj4) && (lc9Var = ((uj4) view).d) != null) {
                    lc9Var.f();
                }
            }
        }
    }

    public final void R() {
        this.W.l();
        l(false);
        moc mocVar = this.N;
        if (mocVar != null) {
            mocVar.y.f();
        }
    }

    @Override // tm5
    public final void a(nkb nkbVar, RectF rectF) {
        nkbVar.b = true;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.g3;
        u2a u2aVar = this.m0;
        if (i == i3) {
            this.j0.e(zg7.s1(this.K0).L0(0L) != null, true);
            u2aVar.X();
            u2aVar.O(true);
            return;
        }
        if (i == es7.y1 || i == es7.r) {
            u2aVar.X();
            u2aVar.O(true);
        } else {
            if (i == es7.V0) {
                this.r0.O(true);
                return;
            }
            if (i == es7.A5) {
                Object obj = objArr[0];
                q2a q2aVar = this.y0;
                if (obj == q2aVar.T) {
                    q2aVar.O(true);
                }
            }
        }
    }

    @Override // tm5
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                mc9 mc9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        mc9Var = this.b0;
                    } else if (view == this.i0) {
                        mc9Var = this.l0;
                    } else if (view == this.n0) {
                        mc9Var = this.q0;
                    } else if (view == this.u0) {
                        mc9Var = this.x0;
                    } else {
                        l1a l1aVar = this.J0;
                        if (view == l1aVar) {
                            mc9Var = l1aVar.b;
                        } else {
                            so8 so8Var = this.s0;
                            if (view == so8Var) {
                                mc9Var = so8Var.c;
                            } else if (view instanceof uj4) {
                                mc9Var = ((uj4) view).b;
                            }
                        }
                    }
                }
                if (mc9Var != null) {
                    rl0.a(mc9Var, canvas, rectF, mc9Var, this);
                }
                if (view == frameLayout) {
                    uj4 uj4Var = this.P0;
                    if (uj4Var.getVisibility() == 0) {
                        ru ruVar = uj4Var.b;
                        rl0.a(ruVar, canvas, rectF, ruVar, this);
                    }
                }
            }
        }
    }

    @Override // tj4
    public final boolean f(mj4 mj4Var) {
        return this.C0.containsKey(mj4Var);
    }

    public r6 getActionMode() {
        return this.I0;
    }

    public ArrayList<kk4> getCurrentSearchFilters() {
        return this.D0;
    }

    public l1a getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.U0;
    }

    @Override // woc
    public long getManualScrollDuration() {
        return 320L;
    }

    public r7 getSpeedItem() {
        return this.E0;
    }

    public voc getTabsView() {
        return this.N;
    }

    @Override // tj4
    public final void i() {
        Q(true);
    }

    @Override // tj4
    public final void i0(t87 t87Var) {
        this.M0.presentFragment(L(this.K0, t87Var));
        Q(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hea heaVar = this.Z0;
        if (heaVar != null) {
            heaVar.a();
            this.Z0 = null;
        }
        hea heaVar2 = new hea(es7.f(this.K0), this);
        heaVar2.b(es7.g3);
        heaVar2.b(es7.y1);
        heaVar2.b(es7.r);
        heaVar2.b(es7.V0);
        heaVar2.b(es7.A5);
        this.Z0 = heaVar2;
        this.h0 = true;
        u2a u2aVar = this.m0;
        if (u2aVar != null) {
            u2aVar.O(false);
        }
        n2a n2aVar = this.r0;
        if (n2aVar != null) {
            n2aVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        hea heaVar = this.Z0;
        if (heaVar != null) {
            heaVar.a();
            this.Z0 = null;
        }
    }

    @Override // woc
    public final void p() {
        this.T0.L();
    }

    @Override // woc
    public final void r(View view, View view2, int i, int i2) {
        s2a s2aVar = this.e0;
        uj4 uj4Var = this.P0;
        if (i == 0) {
            if (uj4Var.getVisibility() == 0) {
                uj4Var.i(this.O0, false);
                s2aVar.B0 = null;
            } else {
                uj4Var.i(null, false);
                kj4 kj4Var = this.O0;
                s2aVar.B0 = kj4Var;
                if (kj4Var != null) {
                    ((wi3) kj4Var).i(false, null, s2aVar.z0, s2aVar.A0);
                }
            }
        } else if (view instanceof uj4) {
            ((uj4) view).i(this.O0, i2 == 0 && uj4Var.getVisibility() != 0);
        }
        if (view2 instanceof uj4) {
            ((uj4) view2).i(null, false);
        } else {
            s2aVar.B0 = null;
            uj4Var.i(null, false);
        }
    }

    @Override // tj4
    public final void s(t87 t87Var, View view, int i) {
        boolean z;
        mj4 mj4Var = new mj4(t87Var.e1(), t87.B0(t87Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(mj4Var)) {
            hashMap.remove(mj4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(mj4Var, t87Var);
        }
        if (hashMap.size() == 0) {
            Q(false);
        } else {
            this.A0.a(hashMap.size(), true);
            r7 r7Var = this.F0;
            if (r7Var != null) {
                r7Var.setVisibility(hashMap.size() == 1 ? 0 : 8);
            }
            if (this.E0 != null) {
                boolean N = N();
                int i2 = N ? 0 : 8;
                if (this.E0.getVisibility() != i2) {
                    this.E0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.E0.getIconView().getDrawable();
                    vub.x(this, animatedVectorDrawable, xtb.y8, null, PorterDuff.Mode.SRC_IN);
                    if (N) {
                        animatedVectorDrawable.start();
                    } else {
                        animatedVectorDrawable.reset();
                    }
                }
            }
            if (this.H0 != null) {
                Iterator it = hashMap.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    } else if (!((t87) hashMap.get((mj4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.H0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof oka) {
            ((oka) view).b(hashMap.containsKey(mj4Var), true);
            return;
        }
        if (view instanceof zoa) {
            ((zoa) view).b(i, hashMap.containsKey(mj4Var), true);
            return;
        }
        if (view instanceof rka) {
            ((rka) view).f(hashMap.containsKey(mj4Var), true);
            return;
        }
        if (view instanceof kka) {
            ((kka) view).e(hashMap.containsKey(mj4Var), true);
        } else if (view instanceof sy2) {
            ((sy2) view).c(hashMap.containsKey(mj4Var), true);
        } else if (view instanceof mh3) {
            ((mh3) view).e0(hashMap.containsKey(mj4Var), true);
        }
    }

    public void setBlurredBackgroundDrawableFactory(im0 im0Var) {
        this.a1 = im0Var;
    }

    public void setFilteredSearchViewDelegate(kj4 kj4Var) {
        this.O0 = kj4Var;
    }

    public void setKeyboardHeight(int i) {
        this.Q0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof uj4) {
                ((uj4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof l1a) {
                ((l1a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.i0) {
                this.j0.b(i, z);
            }
        }
    }

    @Override // woc
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        moc mocVar = this.N;
        if (mocVar != null) {
            mocVar.g(1.0f, i);
        }
        invalidate();
    }

    @Override // tj4
    public final boolean x0() {
        return this.B0;
    }
}
