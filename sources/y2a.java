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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class y2a extends voc implements sj4, zr7, sm5 {
    public v2a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public r7 E0;
    public r7 F0;
    public r7 G0;
    public r7 H0;
    public r6 I0;
    public k1a J0;
    public final int K0;
    public boolean L0;
    public final rl3 M0;
    public String N0;
    public jj4 O0;
    public final tj4 P0;
    public int Q0;
    public boolean R0;
    public final uu2 S0;
    public final osa T0;
    public final int U0;
    public int V0;
    public final yn0 W;
    public final long W0;
    public int X0;
    public int Y0;
    public gea Z0;
    public final FrameLayout a0;
    public im0 a1;
    public final r1a b0;
    public final l2a c0;
    public final yd3 d0;
    public final r2a e0;
    public final u86 f0;
    public final pb9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final l2a j0;
    public final u86 k0;
    public final lc9 l0;
    public final t2a m0;
    public final FrameLayout n0;
    public final l2a o0;
    public final u86 p0;
    public final lc9 q0;
    public final m2a r0;
    public final ro8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final l2a v0;
    public final u86 w0;
    public final lc9 x0;
    public final p2a y0;
    public ImageView z0;

    public y2a(Activity activity, rl3 rl3Var, int i, int i2, int i3, long j, uu2 uu2Var) {
        super(activity, null);
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i4 = xgc.t0;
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
        this.e0 = new r2a(yk3Var, activity, rl3Var, i, i2, yd3Var, rl3Var.G, rl3Var, activity);
        byte b = 1;
        if (i2 == 15) {
            ArrayList o3 = rl3Var.o3(i4, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < o3.size(); i5 = t5f.c(i5, 1, ((TLRPC.Dialog) o3.get(i5)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        this.T0 = (osa) rl3Var.getFragmentView();
        r1a r1aVar = new r1a(b, activity, yk3Var);
        this.b0 = r1aVar;
        r1aVar.setItemAnimator(this.d0);
        r1aVar.setPivotY(0.0f);
        r1aVar.setClipToPadding(false);
        r1aVar.setAdapter(this.e0);
        r1aVar.setVerticalScrollBarEnabled(true);
        r1aVar.setInstantClick(true);
        byte b2 = 2;
        r1aVar.setVerticalScrollbarPosition(of6.a0 ? 1 : 2);
        u86 u86Var = new u86(1, false);
        this.f0 = u86Var;
        r1aVar.setLayoutManager(u86Var);
        r1aVar.X1 = true;
        r1aVar.Y1 = false;
        r1aVar.setOnScrollListener(new n2a(yk3Var, rl3Var, b2));
        byte b3 = 3;
        r1aVar.H0(new e1a(yk3Var, b3));
        tj4 tj4Var = new tj4(this.M0);
        this.P0 = tj4Var;
        ru ruVar = tj4Var.b;
        ruVar.setClipToPadding(false);
        ruVar.j(new q2a(yk3Var, b));
        ruVar.H0(new e1a(yk3Var, b3));
        tj4Var.setUiCallback(this);
        tj4Var.setVisibility(8);
        tj4Var.setChatPreviewDelegate(uu2Var);
        kn4 kn4Var = new kn4(activity, null);
        kn4Var.setViewType(1);
        l2a l2aVar = new l2a(yk3Var, activity, kn4Var, b2);
        this.c0 = l2aVar;
        l2aVar.d.setText(of6.M0(2131747885, null));
        l2aVar.e.setVisibility(8);
        l2aVar.setVisibility(8);
        l2aVar.addView(kn4Var, 0);
        l2aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(l2aVar);
        frameLayout.addView(r1aVar);
        frameLayout.addView(tj4Var);
        r1aVar.setEmptyView(l2aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        s2a s2aVar = new s2a(yk3Var);
        s2aVar.m = false;
        s2aVar.C = false;
        j63 j63Var = j63.h;
        s2aVar.o(j63Var);
        s2aVar.n(350L);
        lc9 lc9Var = new lc9(activity, null);
        this.l0 = lc9Var;
        lc9Var.setItemAnimator(s2aVar);
        lc9Var.setPivotY(0.0f);
        lc9Var.setVerticalScrollBarEnabled(true);
        lc9Var.setInstantClick(true);
        lc9Var.setVerticalScrollbarPosition(of6.a0 ? 1 : 2);
        u86 u86Var2 = new u86(1, false);
        this.k0 = u86Var2;
        lc9Var.setLayoutManager(u86Var2);
        lc9Var.X1 = true;
        lc9Var.Y1 = false;
        lc9Var.setClipToPadding(false);
        kn4 kn4Var2 = new kn4(activity, null);
        kn4Var2.setViewType(1);
        l2a l2aVar2 = new l2a(yk3Var, activity, kn4Var2, (byte) 3);
        this.j0 = l2aVar2;
        l2aVar2.d.setText(of6.M0(2131747885, null));
        l2aVar2.e.setVisibility(8);
        l2aVar2.setVisibility(8);
        l2aVar2.addView(kn4Var2, 0);
        l2aVar2.e(true, false);
        frameLayout2.addView(l2aVar2);
        frameLayout2.addView(lc9Var);
        lc9Var.setEmptyView(l2aVar2);
        byte b4 = 3;
        t2a t2aVar = new t2a(yk3Var, lc9Var, activity, this.K0, i3, rl3Var);
        this.m0 = t2aVar;
        lc9Var.setAdapter(t2aVar);
        lc9Var.setOnScrollListener(new n2a(yk3Var, rl3Var, b4));
        lc9Var.H0(new e1a(yk3Var, b4));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        k2a k2aVar = new k2a(yk3Var);
        byte b5 = 0;
        k2aVar.m = false;
        k2aVar.C = false;
        k2aVar.o(j63Var);
        k2aVar.n(350L);
        lc9 lc9Var2 = new lc9(activity, null);
        this.q0 = lc9Var2;
        lc9Var2.setItemAnimator(k2aVar);
        lc9Var2.setPivotY(0.0f);
        lc9Var2.setClipToPadding(false);
        lc9Var2.setVerticalScrollBarEnabled(true);
        lc9Var2.setInstantClick(true);
        lc9Var2.setVerticalScrollbarPosition(of6.a0 ? 1 : 2);
        u86 u86Var3 = new u86(1, false);
        this.p0 = u86Var3;
        lc9Var2.setLayoutManager(u86Var3);
        lc9Var2.X1 = true;
        lc9Var2.Y1 = false;
        kn4 kn4Var3 = new kn4(activity, null);
        kn4Var3.setViewType(1);
        l2a l2aVar3 = new l2a(yk3Var, activity, kn4Var3, b5);
        this.o0 = l2aVar3;
        l2aVar3.d.setText(of6.M0(2131747885, null));
        l2aVar3.e.setVisibility(8);
        l2aVar3.setVisibility(8);
        l2aVar3.addView(kn4Var3, 0);
        l2aVar3.e(true, false);
        frameLayout3.addView(l2aVar3);
        frameLayout3.addView(lc9Var2);
        lc9Var2.setEmptyView(l2aVar3);
        m2a m2aVar = new m2a(yk3Var, lc9Var2, activity, this.K0, i3);
        this.r0 = m2aVar;
        lc9Var2.setAdapter(m2aVar);
        lc9Var2.setOnScrollListener(new n2a(yk3Var, rl3Var, b5));
        lc9Var2.H0(new e1a(yk3Var, (byte) 3));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        o2a o2aVar = new o2a(yk3Var);
        o2aVar.m = false;
        o2aVar.C = false;
        o2aVar.o(j63Var);
        o2aVar.n(350L);
        lc9 lc9Var3 = new lc9(activity, null);
        this.x0 = lc9Var3;
        lc9Var3.setItemAnimator(o2aVar);
        lc9Var3.setPivotY(0.0f);
        byte b6 = 1;
        lc9Var3.setVerticalScrollBarEnabled(true);
        lc9Var3.setInstantClick(true);
        lc9Var3.setVerticalScrollbarPosition(of6.a0 ? 1 : 2);
        u86 u86Var4 = new u86(1, false);
        this.w0 = u86Var4;
        lc9Var3.setLayoutManager(u86Var4);
        lc9Var3.X1 = true;
        lc9Var3.Y1 = false;
        lc9Var3.setClipToPadding(false);
        kn4 kn4Var4 = new kn4(activity, null);
        kn4Var4.setViewType(1);
        l2a l2aVar4 = new l2a(yk3Var, activity, kn4Var4, b6);
        this.v0 = l2aVar4;
        l2aVar4.d.setText(of6.M0(2131747885, null));
        l2aVar4.e.setVisibility(8);
        l2aVar4.setVisibility(8);
        l2aVar4.addView(kn4Var4, 0);
        l2aVar4.e(true, false);
        frameLayout4.addView(l2aVar4);
        frameLayout4.addView(lc9Var3);
        lc9Var3.setEmptyView(l2aVar4);
        p2a p2aVar = new p2a(yk3Var, lc9Var3, activity, this.K0);
        this.y0 = p2aVar;
        lc9Var3.setAdapter(p2aVar);
        lc9Var3.setOnScrollListener(new n2a(yk3Var, rl3Var, b6));
        lc9Var3.H0(new e1a(yk3Var, (byte) 3));
        this.g0 = new pb9(r1aVar, true);
        ro8 ro8Var = new ro8(activity, rl3Var);
        this.s0 = ro8Var;
        pfc pfcVar = ro8Var.c;
        pfcVar.setClipToPadding(false);
        pfcVar.j(new q2a(yk3Var, (byte) 0));
        pfcVar.H0(new e1a(yk3Var, (byte) 3));
        yn0 yn0Var = new yn0(yk3Var);
        this.W = yn0Var;
        setAdapter(yn0Var);
    }

    public static bw1 L(int i, s87 s87Var) {
        Bundle bundle = new Bundle();
        long B0 = s87.B0(s87Var.k);
        if (uh3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (uh3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = yg7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", s87Var.e1());
        return new bw1(bundle);
    }

    public static void P(FrameLayout frameLayout, lc9 lc9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            lc9Var.x1(0, i, 0, i2);
        } else {
            lc9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lc9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void K() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            R();
            loc locVar = this.N;
            if (locVar != null && locVar.getCurrentTabId() != 0) {
                this.N.e(0, 0);
            }
            r2a r2aVar = this.e0;
            if (r2aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (((jk4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                r2aVar.T(i, str);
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
            if (((x2a) arrayList2.get(i2)).a == 3 && ((x2a) arrayList2.get(i2)).b == i) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean N() {
        int i = this.K0;
        if (!xgc.h(i).p() && !yg7.s1(i).L3()) {
            for (s87 s87Var : this.C0.values()) {
                if (s87Var.F0() != null && s87Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(View view, int i, String str, boolean z) {
        boolean z2;
        l2a l2aVar;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        boolean isEmpty = TextUtils.isEmpty(str);
        l2a l2aVar2 = this.c0;
        if (isEmpty) {
            l2aVar2.e.setVisibility(8);
        } else {
            l2aVar2.e.setVisibility(0);
            l2aVar2.e.setText(of6.a0(null, null, 2131747883, str));
        }
        r2a r2aVar = this.e0;
        al3 al3Var = r2aVar.V;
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
            jk4 jk4Var = (jk4) arrayList.get(i2);
            byte b = jk4Var.d;
            if (b == 4) {
                TLObject tLObject = jk4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !ne2.Y((TLRPC.Chat) tLObject)) {
                    j = -((TLRPC.Chat) jk4Var.f).id;
                }
                j2 = j;
            } else if (b == 6) {
                hk4 hk4Var = jk4Var.g;
                long j5 = hk4Var.b;
                j4 = hk4Var.c;
                j3 = j5;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        p2a p2aVar = this.y0;
        p2aVar.getClass();
        if (xi5.Y(str, null) == null) {
            K();
        }
        if (view == this.i0) {
            yg7.s1(this.K0).L0(0L);
            t2a t2aVar = this.m0;
            lc9 lc9Var = t2aVar.d;
            ArrayList arrayList2 = t2aVar.T;
            ArrayList arrayList3 = t2aVar.U;
            ArrayList arrayList4 = t2aVar.V;
            bf3 bf3Var = t2aVar.f0;
            t2aVar.X();
            if (!TextUtils.equals(str, t2aVar.e0)) {
                t2aVar.e0 = str;
                ol.r(bf3Var);
                boolean isEmpty2 = TextUtils.isEmpty(t2aVar.e0);
                ArrayList arrayList5 = t2aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    t2aVar.O(true);
                    t2aVar.d0++;
                    z5 = false;
                    t2aVar.Z = false;
                    t2aVar.a0 = false;
                    t2aVar.b0 = false;
                    t2aVar.c0 = 0;
                    if (lc9Var != null) {
                        lc9Var.z0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    ol.e3(bf3Var, 1000L);
                    t2aVar.Z = true;
                    t2aVar.a0 = true;
                    t2aVar.O(true);
                    if (lc9Var != null) {
                        z5 = false;
                        lc9Var.z0(0);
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
            m2a m2aVar = this.r0;
            lc9 lc9Var2 = m2aVar.d;
            em3 em3Var = m2aVar.i0;
            if (TextUtils.equals(str, m2aVar.h0)) {
                z4 = false;
            } else {
                m2aVar.h0 = str;
                ol.r(em3Var);
                boolean isEmpty3 = TextUtils.isEmpty(m2aVar.h0);
                ArrayList arrayList6 = m2aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    m2aVar.O(true);
                    m2aVar.g0++;
                    z4 = false;
                    m2aVar.c0 = false;
                    m2aVar.d0 = false;
                    m2aVar.e0 = false;
                    m2aVar.f0 = 0;
                    if (lc9Var2 != null) {
                        lc9Var2.z0(0);
                    }
                } else {
                    z4 = false;
                    arrayList6.clear();
                    ol.e3(em3Var, 1000L);
                    m2aVar.c0 = true;
                    m2aVar.d0 = true;
                    m2aVar.O(true);
                    if (lc9Var2 != null) {
                        lc9Var2.z0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z4);
            if (TextUtils.isEmpty(str)) {
                m2aVar.W();
                return;
            }
            return;
        }
        ro8 ro8Var = this.s0;
        if (view == ro8Var) {
            pfc pfcVar = ro8Var.c;
            ArrayList arrayList7 = ro8Var.n;
            if (TextUtils.equals(ro8Var.x, str)) {
                return;
            }
            if (ro8Var.L >= 0) {
                ConnectionsManager.getInstance(ro8Var.b).cancelRequest(ro8Var.L, true);
                ro8Var.L = -1;
            }
            ro8Var.w = false;
            ro8Var.I.setLoading(false);
            ro8Var.x = str;
            if (TextUtils.isEmpty(str)) {
                ro8Var.r = 0;
                z3 = true;
                ro8Var.M++;
                ro8Var.s = false;
                arrayList7.clear();
                ro8Var.a(false);
            } else {
                z3 = true;
                ro8Var.b(str);
                ro8Var.r = 0;
                ro8Var.M++;
                ro8Var.s = false;
                arrayList7.clear();
            }
            ro8Var.d();
            pfcVar.z0(0);
            pfcVar.g3.O(z3);
            return;
        }
        if (view == this.u0) {
            if (xi5.Y(str, null) != null) {
                if (z) {
                    this.w0.g1(0, 0);
                }
                p2aVar.Z(str);
                this.v0.b(this.Q0, false);
                return;
            }
            return;
        }
        if (view != this.a0) {
            boolean z6 = i3;
            long j6 = j3;
            long j7 = j4;
            if (view instanceof tj4) {
                tj4 tj4Var = (tj4) view;
                tj4Var.setUseFromUserAsAvatar(a != 0);
                tj4Var.c.b(this.Q0, false);
                tj4Var.h(j2, this.W0, j6, j7, lk4.k3[((x2a) ((ArrayList) this.W.b).get(i)).b], z6, str, z);
                return;
            }
            if (view instanceof k1a) {
                k1a k1aVar = (k1a) view;
                k1aVar.a.b(this.Q0, false);
                k1aVar.L = str;
                k1aVar.d(false);
                return;
            }
            return;
        }
        tj4 tj4Var2 = this.P0;
        if (!(j2 == 0 && this.W0 == 0 && j3 == 0 && j4 == 0) && a == 0) {
            boolean z7 = true;
            tj4Var2.setTag(1);
            tj4Var2.i(this.O0, false);
            tj4Var2.animate().setListener(null).cancel();
            if (z) {
                tj4Var2.setVisibility(0);
                tj4Var2.setAlpha(1.0f);
                z2 = z;
            } else {
                if (tj4Var2.getVisibility() != 0) {
                    tj4Var2.setVisibility(0);
                    tj4Var2.setAlpha(0.0f);
                } else {
                    z7 = z;
                }
                tj4Var2.animate().alpha(1.0f).setDuration(150L).start();
                z2 = z7;
            }
            l2aVar = l2aVar2;
            this.P0.h(j2, this.W0, j3, j4, null, i3, str, z2);
            l2aVar.setVisibility(8);
        } else {
            this.L0 = false;
            r2aVar.T(i3, str);
            r2aVar.B0 = this.O0;
            tj4Var2.animate().setListener(null).cancel();
            tj4Var2.i(null, false);
            if (z) {
                l2aVar2.e(!(r2aVar.E0 > 0), false);
                l2aVar2.e(r2aVar.E0 > 0, false);
            } else if (!r2aVar.M()) {
                l2aVar2.e(r2aVar.E0 > 0, true);
            }
            if (z) {
                tj4Var2.setVisibility(8);
            } else if (tj4Var2.getVisibility() != 8) {
                tj4Var2.animate().alpha(0.0f).setListener(new qb9((Object) this, (byte) 5)).setDuration(150L).start();
            }
            tj4Var2.setTag(null);
            l2aVar = l2aVar2;
        }
        l2aVar.b(this.Q0, false);
        tj4Var2.c.b(this.Q0, false);
    }

    public final void Q(boolean z) {
        kc9 kc9Var;
        kc9 kc9Var2;
        kc9 kc9Var3;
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
                        uub.s(this.z0, wtb.y8, null, PorterDuff.Mode.MULTIPLY);
                        ImageView imageView2 = this.z0;
                        int i = wtb.z8;
                        uub.R(imageView2, wtb.f0(wtb.w0(null, i, false), 1, -1), null, uub.M(i), null);
                        this.z0.setOnClickListener(new ws8(this, b));
                        this.I0.addView(this.z0, sye.p(54, 54, 0.0f, 16));
                    }
                    v2a v2aVar = new v2a(this.I0.getContext());
                    this.A0 = v2aVar;
                    v2aVar.setTextSize(18);
                    this.A0.setTypeface(ol.o());
                    v2a v2aVar2 = this.A0;
                    int i2 = wtb.y8;
                    cx9 cx9Var = new cx9((byte) 18);
                    cx9 cx9Var2 = new cx9((byte) 19);
                    int P = uub.P(i2, -1, 0, 0.0f, null);
                    cx9Var2.a(P, v2aVar2);
                    oub w = uub.w(101, v2aVar2);
                    w.c(i2, -1, 0, 0.0f, null);
                    w.n = cx9Var;
                    w.o = cx9Var2;
                    w.m = false;
                    w.g = P;
                    this.I0.addView(this.A0, sye.m(1.0f, 0, -1, rl3Var.X ? 18 : 72, 0, 0));
                    this.A0.setOnTouchListener(new d12((byte) 23));
                    r7 h = this.I0.h(203, R.drawable.avd_speed, ol.M(54.0f), of6.M0(2131754796, null));
                    this.E0 = h;
                    if (h.getIconView() != null) {
                        uub.s(this.E0.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
                    }
                    this.F0 = this.I0.h(ds7.d3, R.drawable.msg_message, ol.M(54.0f), of6.M0(2131754873, null));
                    this.G0 = this.I0.h(ds7.e3, R.drawable.msg_forward, ol.M(54.0f), of6.M0(2131750539, null));
                    this.H0 = this.I0.h(ds7.f3, R.drawable.msg_delete, ol.M(54.0f), of6.M0(2131751555, null));
                }
            }
            if (this.A0 != null) {
                r2a r2aVar = this.e0;
                ((ViewGroup.MarginLayoutParams) this.A0.getLayoutParams()).leftMargin = ol.M((rl3Var.X ? 18 : 72) + (r2aVar != null && (al3Var = r2aVar.V) != null && (al3Var.a() > 0L ? 1 : (al3Var.a() == 0L ? 0 : -1)) != 0 ? 56 : 0));
                v2a v2aVar3 = this.A0;
                v2aVar3.setLayoutParams(v2aVar3.getLayoutParams());
            }
            if (rl3Var.getActionBar().getBackButton() != null && (rl3Var.getActionBar().getBackButton().getDrawable() instanceof e67)) {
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
                if ((getChildAt(i3) instanceof tj4) && (kc9Var3 = ((tj4) getChildAt(i3)).d) != null) {
                    kc9Var3.f();
                }
                if (getChildAt(i3) instanceof k1a) {
                    ((k1a) getChildAt(i3)).d(true);
                }
            }
            tj4 tj4Var = this.P0;
            if (tj4Var != null && (kc9Var2 = tj4Var.d) != null) {
                kc9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) sparseArray.valueAt(i4);
                if ((view instanceof tj4) && (kc9Var = ((tj4) view).d) != null) {
                    kc9Var.f();
                }
            }
        }
    }

    public final void R() {
        this.W.l();
        l(false);
        loc locVar = this.N;
        if (locVar != null) {
            locVar.y.f();
        }
    }

    @Override // sm5
    public final void a(mkb mkbVar, RectF rectF) {
        mkbVar.b = true;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.g3;
        t2a t2aVar = this.m0;
        if (i == i3) {
            this.j0.e(yg7.s1(this.K0).L0(0L) != null, true);
            t2aVar.X();
            t2aVar.O(true);
            return;
        }
        if (i == ds7.y1 || i == ds7.r) {
            t2aVar.X();
            t2aVar.O(true);
        } else {
            if (i == ds7.V0) {
                this.r0.O(true);
                return;
            }
            if (i == ds7.A5) {
                Object obj = objArr[0];
                p2a p2aVar = this.y0;
                if (obj == p2aVar.T) {
                    p2aVar.O(true);
                }
            }
        }
    }

    @Override // sm5
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                lc9 lc9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        lc9Var = this.b0;
                    } else if (view == this.i0) {
                        lc9Var = this.l0;
                    } else if (view == this.n0) {
                        lc9Var = this.q0;
                    } else if (view == this.u0) {
                        lc9Var = this.x0;
                    } else {
                        k1a k1aVar = this.J0;
                        if (view == k1aVar) {
                            lc9Var = k1aVar.b;
                        } else {
                            ro8 ro8Var = this.s0;
                            if (view == ro8Var) {
                                lc9Var = ro8Var.c;
                            } else if (view instanceof tj4) {
                                lc9Var = ((tj4) view).b;
                            }
                        }
                    }
                }
                if (lc9Var != null) {
                    rl0.a(lc9Var, canvas, rectF, lc9Var, this);
                }
                if (view == frameLayout) {
                    tj4 tj4Var = this.P0;
                    if (tj4Var.getVisibility() == 0) {
                        ru ruVar = tj4Var.b;
                        rl0.a(ruVar, canvas, rectF, ruVar, this);
                    }
                }
            }
        }
    }

    @Override // sj4
    public final boolean f(lj4 lj4Var) {
        return this.C0.containsKey(lj4Var);
    }

    public r6 getActionMode() {
        return this.I0;
    }

    public ArrayList<jk4> getCurrentSearchFilters() {
        return this.D0;
    }

    public k1a getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.U0;
    }

    @Override // voc
    public long getManualScrollDuration() {
        return 320L;
    }

    public r7 getSpeedItem() {
        return this.E0;
    }

    public uoc getTabsView() {
        return this.N;
    }

    @Override // sj4
    public final void i() {
        Q(true);
    }

    @Override // sj4
    public final void i0(s87 s87Var) {
        this.M0.presentFragment(L(this.K0, s87Var));
        Q(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gea geaVar = this.Z0;
        if (geaVar != null) {
            geaVar.a();
            this.Z0 = null;
        }
        gea geaVar2 = new gea(ds7.f(this.K0), this);
        geaVar2.b(ds7.g3);
        geaVar2.b(ds7.y1);
        geaVar2.b(ds7.r);
        geaVar2.b(ds7.V0);
        geaVar2.b(ds7.A5);
        this.Z0 = geaVar2;
        this.h0 = true;
        t2a t2aVar = this.m0;
        if (t2aVar != null) {
            t2aVar.O(false);
        }
        m2a m2aVar = this.r0;
        if (m2aVar != null) {
            m2aVar.O(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        gea geaVar = this.Z0;
        if (geaVar != null) {
            geaVar.a();
            this.Z0 = null;
        }
    }

    @Override // voc
    public final void p() {
        this.T0.L();
    }

    @Override // voc
    public final void r(View view, View view2, int i, int i2) {
        r2a r2aVar = this.e0;
        tj4 tj4Var = this.P0;
        if (i == 0) {
            if (tj4Var.getVisibility() == 0) {
                tj4Var.i(this.O0, false);
                r2aVar.B0 = null;
            } else {
                tj4Var.i(null, false);
                jj4 jj4Var = this.O0;
                r2aVar.B0 = jj4Var;
                if (jj4Var != null) {
                    ((wi3) jj4Var).i(false, null, r2aVar.z0, r2aVar.A0);
                }
            }
        } else if (view instanceof tj4) {
            ((tj4) view).i(this.O0, i2 == 0 && tj4Var.getVisibility() != 0);
        }
        if (view2 instanceof tj4) {
            ((tj4) view2).i(null, false);
        } else {
            r2aVar.B0 = null;
            tj4Var.i(null, false);
        }
    }

    @Override // sj4
    public final void s(s87 s87Var, View view, int i) {
        boolean z;
        lj4 lj4Var = new lj4(s87Var.e1(), s87.B0(s87Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(lj4Var)) {
            hashMap.remove(lj4Var);
        } else if (hashMap.size() >= 100) {
            return;
        } else {
            hashMap.put(lj4Var, s87Var);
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
                    uub.x(this, animatedVectorDrawable, wtb.y8, null, PorterDuff.Mode.SRC_IN);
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
                    } else if (!((s87) hashMap.get((lj4) it.next())).Q) {
                        z = false;
                        break;
                    }
                }
                this.H0.setVisibility(z ? 0 : 8);
            }
        }
        if (view instanceof nka) {
            ((nka) view).b(hashMap.containsKey(lj4Var), true);
            return;
        }
        if (view instanceof yoa) {
            ((yoa) view).b(i, hashMap.containsKey(lj4Var), true);
            return;
        }
        if (view instanceof qka) {
            ((qka) view).f(hashMap.containsKey(lj4Var), true);
            return;
        }
        if (view instanceof jka) {
            ((jka) view).e(hashMap.containsKey(lj4Var), true);
        } else if (view instanceof sy2) {
            ((sy2) view).c(hashMap.containsKey(lj4Var), true);
        } else if (view instanceof mh3) {
            ((mh3) view).e0(hashMap.containsKey(lj4Var), true);
        }
    }

    public void setBlurredBackgroundDrawableFactory(im0 im0Var) {
        this.a1 = im0Var;
    }

    public void setFilteredSearchViewDelegate(jj4 jj4Var) {
        this.O0 = jj4Var;
    }

    public void setKeyboardHeight(int i) {
        this.Q0 = i;
        boolean z = getVisibility() == 0 && getAlpha() > 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof tj4) {
                ((tj4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof k1a) {
                ((k1a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.i0) {
                this.j0.b(i, z);
            }
        }
    }

    @Override // voc
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        loc locVar = this.N;
        if (locVar != null) {
            locVar.g(1.0f, i);
        }
        invalidate();
    }

    @Override // sj4
    public final boolean x0() {
        return this.B0;
    }
}
