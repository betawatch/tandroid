// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xv1 extends p7 {
    public float a;
    public final /* synthetic */ gw1 b;

    public xv1(gw1 gw1Var) {
        this.b = gw1Var;
    }

    @Override // p7
    public final boolean a() {
        return this.b.J3 == null;
    }

    @Override // p7
    public final boolean b() {
        gw1 gw1Var = this.b;
        if (!gw1Var.Fd.f) {
            if (gw1Var.J3 != null && gw1Var.E1 != null) {
                View currentView = gw1Var.F1.getCurrentView();
                gw1 gw1Var2 = currentView instanceof ow1 ? ((ow1) currentView).a : gw1Var;
                if (!gw1Var2.Dd.f) {
                    gw1Var2.oc(true);
                    return false;
                }
                int currentPosition = gw1Var.E1.a.getCurrentPosition();
                byte b = gw1Var.G1;
                if (currentPosition != b) {
                    gw1Var.E1.a.e(b, b);
                    return false;
                }
            } else if (gw1Var.Dd.f) {
                gw1Var.oc(false);
                return false;
            }
        }
        return true;
    }

    @Override // p7
    public final boolean d() {
        return this.b.C3;
    }

    @Override // p7
    public final void f() {
        gw1 gw1Var = this.b;
        gw1Var.c6();
        if (gw1Var.D3 != null || gw1Var.E3 != null) {
            ImageView imageView = gw1Var.i3;
            if (imageView != null) {
                imageView.callOnClick();
                return;
            }
            return;
        }
        if (gw1Var.C3) {
            gw1Var.X1.getAdapter().U(null, 0, null, false, true);
            gw1Var.C3 = false;
            gw1Var.k0.P("", true);
        }
        gw1Var.k0.setSearchFieldHint(fg6.M0(gw1Var.i8() ? 2131745541 : 2131745509, null));
        gw1Var.h3.setVisibility(0);
        ImageView imageView2 = gw1Var.i3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        gw1Var.D3 = null;
        gw1Var.E3 = null;
    }

    @Override // p7
    public final void h() {
        int i;
        int i2;
        k97 k97Var;
        TLRPC.Chat chat;
        gw1 gw1Var = this.b;
        gw1Var.H3 = false;
        gw1Var.fd();
        gw1Var.sd();
        ImageView imageView = gw1Var.h3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = gw1Var.i3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (gw1Var.C3) {
            gw1Var.X1.getAdapter().U(null, 0, null, false, true);
            gw1Var.C3 = false;
        }
        gw1Var.X1.setReversed(false);
        gw1Var.X1.getAdapter().l0 = false;
        gw1Var.y5();
        gw1Var.D3 = null;
        gw1Var.E3 = null;
        gw1Var.J3 = null;
        gw1Var.k0.setSearchFieldHint(fg6.M0(gw1Var.i8() ? 2131745541 : 2131745509, null));
        gw1Var.k0.setSearchFieldCaption(null);
        gw1Var.Ed.a(false, true);
        gw1Var.Fd.a(false, true);
        if (gw1Var.a0.K0() && TextUtils.isEmpty(gw1Var.a0.getSlowModeTimer()) && (((chat = gw1Var.e) == null || se2.q(chat)) && !gw1Var.f8())) {
            t7 t7Var = gw1Var.j0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = gw1Var.g0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            ts2 ts2Var = gw1Var.f0;
            if (ts2Var != null) {
                ts2Var.b(true);
            }
            t7 t7Var2 = gw1Var.p0;
            if (t7Var2 != null && gw1Var.ja) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var2 = gw1Var.q0;
            if (r6Var2 != null && gw1Var.ka) {
                r6Var2.e(8);
            }
            t7 t7Var3 = gw1Var.l0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(8);
            }
            t7 t7Var4 = gw1Var.m0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
        } else {
            t7 t7Var5 = gw1Var.j0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(0);
            }
            r6 r6Var3 = gw1Var.q0;
            if (r6Var3 != null && gw1Var.ka) {
                r6Var3.e(0);
            }
            t7 t7Var6 = gw1Var.l0;
            if (t7Var6 != null) {
                t7Var6.setVisibility(0);
            }
            t7 t7Var7 = gw1Var.p0;
            if (t7Var7 != null && gw1Var.ja) {
                t7Var7.setVisibility(0);
            }
            r6 r6Var4 = gw1Var.g0;
            if (r6Var4 != null) {
                r6Var4.e(8);
            }
            ts2 ts2Var2 = gw1Var.f0;
            if (ts2Var2 != null) {
                ts2Var2.b(false);
            }
        }
        if (gw1Var.F1 != null) {
            if (gw1Var.E1.a.getCurrentPosition() != 0) {
                gw1Var.E1.a.e(0, 0);
                gw1Var.H1 = true;
            } else {
                gw1Var.F1.h.clear();
            }
        }
        int i3 = gw1Var.g4;
        if (i3 == 3 || i3 == 8 || ((gw1Var.s4 == 0 && !ijc.B(gw1Var.f)) || ((k97Var = gw1Var.m4) != null && k97Var.N1() < 10))) {
            gw1Var.k0.setVisibility(8);
        }
        gw1Var.r0 = false;
        gw1Var.Fd();
        yw6 mediaDataController = gw1Var.getMediaDataController();
        mediaDataController.Z0.clear();
        mediaDataController.a1.clear();
        mediaDataController.b1.clear();
        if (gw1Var.d4 == 3) {
            i2 = ((e) gw1Var).currentAccount;
            mj5.a(i2).b(3).a();
        } else {
            i = ((e) gw1Var).currentAccount;
            mj5 a = mj5.a(i);
            a.b.a();
            a.c.a();
        }
        uh7 uh7Var = gw1Var.b4;
        if (uh7Var != null) {
            uh7Var.f();
        }
        gw1Var.db();
        gw1Var.Qc(false);
        gw1Var.id(0, true);
        gw1Var.Id(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new wv1(this, (byte) 2));
        ofFloat.setInterpolator(n63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        gw1Var.Dd.a(false, true);
        gw1Var.rd();
        gw1Var.F3 = null;
        gw1Var.sd();
        gw1Var.fd();
        ft1 ft1Var = gw1Var.D1;
        if (ft1Var != null) {
            ft1Var.d.N(new i62((byte) 2));
            ft1Var.h = 0L;
            gw1Var.D1.g(false);
        }
        qs1 qs1Var = gw1Var.E1;
        if (qs1Var != null) {
            qs1Var.b(false);
        }
        gw1Var.Kb(false);
    }

    @Override // p7
    public final void i() {
        qs1 qs1Var;
        int i;
        gw1 gw1Var = this.b;
        gw1Var.H3 = true;
        gw1Var.fd();
        gw1Var.sd();
        if (((gw1Var.s4 != 0 && gw1Var.g4 != 3) || ijc.B(gw1Var.f)) && !gw1Var.hd) {
            gw1Var.Ba(null);
        }
        if (gw1Var.k5) {
            gw1Var.saveKeyboardPositionBeforeTransition();
            if (!gw1Var.ob) {
                Activity parentActivity = gw1Var.getParentActivity();
                i = ((e) gw1Var).classGuid;
                ul.X2(parentActivity, i);
            }
            ul.f3(new hp1(this, (byte) 12), 500L);
            uk5 uk5Var = gw1Var.v2;
            if (uk5Var != null) {
                uk5Var.f(true);
            }
            uk5 uk5Var2 = gw1Var.x2;
            if (uk5Var2 != null) {
                uk5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new wv1(this, (byte) 1));
        ofFloat.setInterpolator(n63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ft1 ft1Var = gw1Var.D1;
        if (ft1Var != null) {
            ft1Var.g(!gw1Var.ob && ft1Var.a() && gw1Var.J3 == null);
        }
        if (gw1Var.J3 == null || (qs1Var = gw1Var.E1) == null) {
            return;
        }
        int currentPosition = qs1Var.a.getCurrentPosition();
        byte b = gw1Var.G1;
        if (currentPosition != b) {
            gw1Var.E1.a.e(b, b);
        }
    }

    @Override // p7
    public final void j(xk4 xk4Var) {
        gw1 gw1Var = this.b;
        ft1 ft1Var = gw1Var.D1;
        if (ft1Var != null) {
            ft1Var.d.N(new i62((byte) 2));
            ft1Var.h = 0L;
        }
        gw1Var.F3 = null;
        gw1Var.sd();
        gw1Var.fd();
        gw1Var.Kb(false);
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        int i;
        int i2;
        int i3;
        int i4;
        nvb nvbVar;
        gw1 gw1Var = this.b;
        boolean z = false;
        gw1Var.pd(0, 0, -1);
        String obj = editTextBoldCursor != null ? editTextBoldCursor.getText().toString() : gw1Var.I3;
        gw1Var.I3 = obj;
        if (TextUtils.isEmpty(obj) || !(gw1Var.I3.startsWith("$") || gw1Var.I3.startsWith("#"))) {
            gw1Var.J3 = null;
            qs1 qs1Var = gw1Var.E1;
            if (qs1Var != null) {
                qs1Var.b(false);
                gw1Var.rd();
            }
            qs1 qs1Var2 = gw1Var.E1;
            if (qs1Var2 != null && qs1Var2.a.getCurrentPosition() != 0) {
                gw1Var.E1.a.e(0, 0);
            }
        } else {
            gw1Var.d6();
            if (gw1Var.I3.contains("@")) {
                String str = gw1Var.I3;
                nvbVar = ((e) gw1Var).resourceProvider;
                gw1Var.presentFragment(new dj5(str, nvbVar));
                return;
            }
            if (gw1Var.J3 == null) {
                gw1Var.J3 = gw1Var.I3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new wv1(this, (byte) 0));
                ofFloat.setInterpolator(n63.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                ft1 ft1Var = gw1Var.D1;
                if (ft1Var != null) {
                    if (!gw1Var.ob && ft1Var.a() && gw1Var.J3 == null) {
                        z = true;
                    }
                    ft1Var.g(z);
                }
            }
            gw1Var.J3 = gw1Var.I3;
            gw1Var.d5(true);
            i2 = ((e) gw1Var).currentAccount;
            mj5.a(i2).c(gw1Var.J3);
            gw1Var.I1.f.O(true);
            View currentView = gw1Var.F1.getCurrentView();
            if (gw1Var.d4 == 3) {
                i4 = ((e) gw1Var).currentAccount;
                mj5.a(i4).b(3).a();
            } else {
                i3 = ((e) gw1Var).currentAccount;
                mj5 a = mj5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof ow1) {
                ((ow1) currentView).a.td(gw1Var.J3);
            }
            gw1Var.rd();
            gw1Var.s2.e(true, true);
            gw1Var.oc(true);
            z = true;
        }
        qs1 qs1Var3 = gw1Var.E1;
        if (qs1Var3 != null) {
            qs1Var3.b(z);
        }
        yw6 mediaDataController = gw1Var.getMediaDataController();
        String str2 = gw1Var.I3;
        long j = gw1Var.l6;
        long j2 = gw1Var.d7;
        i = ((e) gw1Var).classGuid;
        mediaDataController.a2(str2, j, j2, i, 0, gw1Var.s4, false, gw1Var.D3, gw1Var.E3, true, gw1Var.F3);
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        gw1 gw1Var = this.b;
        in0 in0Var = gw1Var.Fd;
        if (gw1Var.J3 == null) {
            gw1Var.oc(false);
        }
        gw1Var.c6();
        if (gw1Var.C3) {
            gw1Var.X1.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, gw1Var.M6, true, true);
        } else if (gw1Var.D3 == null && gw1Var.E3 == null && gw1Var.i3 != null && TextUtils.equals(editTextBoldCursor.getText(), fg6.M0(2131745439, null))) {
            gw1Var.i3.callOnClick();
        }
        if (gw1Var.J3 != null) {
            boolean z = editTextBoldCursor.length() == 0;
            if (z != in0Var.f) {
                if (z) {
                    gw1Var.d6();
                }
                in0Var.a(z, true);
                os1 os1Var = gw1Var.F1;
                if (os1Var != null) {
                    os1Var.E(0);
                }
                if (z) {
                    gw1Var.oc(true);
                }
                gw1Var.Qc(false);
            }
        }
    }

    @Override // p7
    public final boolean m() {
        return this.b.J3 == null;
    }
}
