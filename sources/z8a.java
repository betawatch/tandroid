// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z8a extends mz0 implements nt7 {
    public final int O1;
    public final f4b P1;
    public final HashSet Q1;
    public final r94 R1;
    public final FrameLayout S1;
    public final b61 T1;
    public ny5 U1;
    public final h35 V1;
    public final h35 W1;
    public ahc X1;
    public nu5 Y1;
    public boolean Z1;
    public int a2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z8a(e eVar, long j, int i, h71 h71Var) {
        super(r3, eVar, new lz0(r4));
        Activity parentActivity = eVar.getParentActivity();
        lz0 lz0Var = new lz0();
        lz0Var.f = 2;
        lz0Var.b = 3;
        lz0Var.g = eVar.getResourceProvider();
        this.Q1 = new HashSet();
        this.Y1 = nu5.e;
        Context context = getContext();
        h35 h35Var = new h35();
        this.V1 = h35Var;
        h35Var.a(lvb.v0(lvb.d6, this.H0));
        jm0 jm0Var = new jm0(h35Var, h35Var, h35Var);
        h35 h35Var2 = new h35();
        this.W1 = h35Var2;
        int i2 = lvb.a7;
        h35Var2.a(lvb.v0(i2, this.H0));
        jm0 jm0Var2 = new jm0(h35Var2, h35Var2, h35Var2);
        this.B1 = false;
        this.A1 = pl.M(12.0f);
        o0(lvb.v0(i2, this.H0));
        O0();
        this.O1 = i;
        this.P1 = new f4b(this.a, j, true);
        this.k1.setActionBarMenuOnItemClick(new y8a(this, this.k1.w().a(1, R.drawable.ic_ab_other), j));
        b61 b61Var = new b61(this.H0, getContext(), true);
        this.T1 = b61Var;
        b61Var.i(ag6.M0(2131750201, null), false, true);
        b61Var.setEnabled(false);
        b61Var.setStateListAnimator(null);
        b61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        int i3 = this.s0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout2.addView(b61Var, j0f.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new o39(this, h71Var, (byte) 9));
        hm0 c = jm0Var.c(frameLayout2, null, false);
        c.q(x1e.j(this.H0));
        c.s(pl.M(28.0f));
        c.r(pl.M(5.0f));
        frameLayout2.setBackground(c);
        x6f.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, j0f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        pm0 pm0Var = new pm0(jm0Var2.c(frameLayout, null, false));
        pm0Var.b(pl.M(40.0f), true);
        pm0Var.H = rt7.w3;
        frameLayout.setBackground(pm0Var);
        this.b.addView(frameLayout, j0f.e(-1, -2, 80));
        getContext();
        r94 r94Var = new r94(3, false);
        this.R1 = r94Var;
        r94Var.O = new as1(this, (byte) 15);
        this.j1.setPadding(pl.M(9.0f) + this.s0, 0, pl.M(9.0f) + this.s0, 0);
        this.j1.setClipToPadding(false);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(r94Var);
        this.j1.setOnItemClickListener(new la9(this, (byte) 5));
        this.j1.j(new qr7(this, (byte) 19));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        this.X1.O(true);
        rt7.f(this.a).b(this, rt7.J3);
        T0();
    }

    @Override // mz0
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.a, 0, false, new zo8(this, (byte) 20), this.H0);
        this.X1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override // mz0
    public final CharSequence E0() {
        return ag6.M0(2131750200, null);
    }

    public final void T0() {
        this.j1.setPadding(pl.M(9.0f) + this.Y1.a + this.s0, 0, pl.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        nu5 nu5Var = this.Y1;
        int i = nu5Var.a;
        int i2 = this.s0;
        int i3 = nu5Var.c + i2;
        int i4 = nu5Var.d;
        this.S1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean U0() {
        td9 td9Var = this.j1;
        if (td9Var != null && td9Var.H) {
            for (int i = 0; i < td9Var.getChildCount(); i++) {
                if (td9Var.getChildAt(i) instanceof vn4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ly0
    public final tad V(tad tadVar) {
        this.Y1 = pl.I0(tadVar, false);
        T0();
        return tad.b;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ahc ahcVar;
        if (i != rt7.J3 || (ahcVar = this.X1) == null) {
            return;
        }
        ahcVar.O(true);
        if (U0()) {
            this.P1.a();
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        rt7.f(this.a).n(this, rt7.J3);
        super.dismiss();
    }

    @Override // ly0
    public final void l0() {
        super.l0();
        try {
            h35 h35Var = this.V1;
            if (h35Var != null) {
                h35Var.a(lvb.v0(lvb.d6, this.H0));
            }
            h35 h35Var2 = this.W1;
            if (h35Var2 != null) {
                h35Var2.a(lvb.v0(lvb.a7, this.H0));
            }
            int v0 = lvb.v0(lvb.a7, this.H0);
            if (this.Z1 && v0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = v0;
            o0(v0);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
