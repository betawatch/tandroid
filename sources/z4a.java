// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z4a extends nz0 implements kp7 {
    public final int S1;
    public final vza T1;
    public final HashSet U1;
    public final t84 V1;
    public final FrameLayout W1;
    public final c61 X1;
    public bw5 Y1;
    public final h15 Z1;
    public final h15 a2;
    public ncc b2;
    public gs5 c2;
    public boolean d2;
    public int e2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z4a(e eVar, long j, int i, i71 i71Var) {
        super(r3, eVar, new mz0(r4));
        Activity parentActivity = eVar.getParentActivity();
        mz0 mz0Var = new mz0();
        mz0Var.f = 2;
        mz0Var.b = 3;
        mz0Var.g = eVar.getResourceProvider();
        this.U1 = new HashSet();
        this.c2 = gs5.e;
        Context context = getContext();
        h15 h15Var = new h15();
        this.Z1 = h15Var;
        h15Var.a(brb.v0(brb.d6, this.J0));
        lm0 lm0Var = new lm0(h15Var, h15Var, h15Var);
        h15 h15Var2 = new h15();
        this.a2 = h15Var2;
        int i2 = brb.a7;
        h15Var2.a(brb.v0(i2, this.J0));
        lm0 lm0Var2 = new lm0(h15Var2, h15Var2, h15Var2);
        this.F1 = false;
        this.E1 = hm.L(12.0f);
        t0(brb.v0(i2, this.J0));
        U0();
        this.S1 = i;
        this.T1 = new vza(this.a, j, true);
        this.o1.setActionBarMenuOnItemClick(new y4a(this, this.o1.u().a(1, R.drawable.ic_ab_other), j));
        c61 c61Var = new c61(this.J0, getContext(), true);
        this.X1 = c61Var;
        c61Var.i(nd6.M0(2131750177, null), false, true);
        c61Var.setEnabled(false);
        c61Var.setStateListAnimator(null);
        c61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W1 = frameLayout;
        int i3 = this.u0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        frameLayout2.addView(c61Var, dve.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new y09(this, i71Var, (byte) 7));
        jm0 c = lm0Var.c(frameLayout2, null, false);
        c.q(swd.j(this.J0));
        c.s(hm.L(28.0f));
        c.r(hm.L(5.0f));
        frameLayout2.setBackground(c);
        s1f.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, dve.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rm0 rm0Var = new rm0(lm0Var2.c(frameLayout, null, false));
        rm0Var.b(hm.L(40.0f), true);
        rm0Var.H = op7.w3;
        frameLayout.setBackground(rm0Var);
        this.b.addView(frameLayout, dve.e(-1, -2, 80));
        getContext();
        t84 t84Var = new t84(3, false);
        this.V1 = t84Var;
        t84Var.O = new as1(this, (byte) 15);
        this.n1.setPadding(hm.L(9.0f) + this.u0, 0, hm.L(9.0f) + this.u0, 0);
        this.n1.setClipToPadding(false);
        this.n1.setSelectorType(9);
        this.n1.setSelectorDrawableColor(0);
        this.n1.setLayoutManager(t84Var);
        this.n1.setOnItemClickListener(new u59(this, (byte) 6));
        this.n1.j(new ur7(this, (byte) 17));
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.n1.setItemAnimator(hd3Var);
        this.b2.O(true);
        op7.f(this.a).b(this, op7.H3);
        Z0();
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, false, new tl8(this, (byte) 18), this.J0);
        this.b2 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override // nz0
    public final CharSequence K0() {
        return nd6.M0(2131750176, null);
    }

    @Override // my0
    public final t5d Z(t5d t5dVar) {
        this.c2 = hm.H0(t5dVar, false);
        Z0();
        return t5d.b;
    }

    public final void Z0() {
        this.n1.setPadding(hm.L(9.0f) + this.c2.a + this.u0, 0, hm.L(9.0f) + this.c2.c + this.u0, this.c2.d);
        gs5 gs5Var = this.c2;
        int i = gs5Var.a;
        int i2 = this.u0;
        int i3 = gs5Var.c + i2;
        int i4 = gs5Var.d;
        this.W1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean a1() {
        u99 u99Var = this.n1;
        if (u99Var != null && u99Var.H) {
            for (int i = 0; i < u99Var.getChildCount(); i++) {
                if (u99Var.getChildAt(i) instanceof xl4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ncc nccVar;
        if (i != op7.H3 || (nccVar = this.b2) == null) {
            return;
        }
        nccVar.O(true);
        if (a1()) {
            this.T1.a();
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        op7.f(this.a).n(this, op7.H3);
        super.dismiss();
    }

    @Override // my0
    public final void q0() {
        super.q0();
        try {
            h15 h15Var = this.Z1;
            if (h15Var != null) {
                h15Var.a(brb.v0(brb.d6, this.J0));
            }
            h15 h15Var2 = this.a2;
            if (h15Var2 != null) {
                h15Var2.a(brb.v0(brb.a7, this.J0));
            }
            int v0 = brb.v0(brb.a7, this.J0);
            if (this.d2 && v0 == this.e2) {
                return;
            }
            this.d2 = true;
            this.e2 = v0;
            t0(v0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
