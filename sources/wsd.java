// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wsd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jud b;

    public /* synthetic */ wsd(jud judVar, byte b) {
        this.a = b;
        this.b = judVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 7;
        jud judVar = this.b;
        switch (b) {
            case 0:
                judVar.e0 = false;
                int i = judVar.b0;
                int i2 = judVar.c0;
                mrd mrdVar = judVar.w;
                int i3 = judVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        mrdVar.c = i;
                        ord.s1(false, false);
                    } else if (i2 == 1) {
                        mrdVar.d = i;
                        ord.s1(true, true);
                        judVar.z0.n1();
                        judVar.a0.setHasChanges(judVar.d1(judVar.n));
                        judVar.z1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        mrdVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = ord.C0(ord.ze);
                        if (i != 0 || C0 == 0) {
                            mrdVar.k = i;
                        } else {
                            mrdVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = ord.C0(ord.Ae);
                        if (i != 0 || C02 == 0) {
                            mrdVar.l = i;
                        } else {
                            mrdVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = ord.C0(ord.Be);
                        if (i != 0 || C03 == 0) {
                            mrdVar.m = i;
                        } else {
                            mrdVar.m = 4294967296L;
                        }
                    }
                    ord.s1(true, false);
                    judVar.a0.setHasChanges(judVar.d1(judVar.n));
                    judVar.z1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        mrdVar.e = i;
                    } else if (i2 == 1) {
                        mrdVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = mrdVar.g;
                        mrdVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                judVar.A0.s(0);
                            }
                        } else if (i != 0) {
                            judVar.A0.i(0);
                            judVar.r1();
                        }
                    } else {
                        mrdVar.h = i;
                    }
                    int i5 = judVar.c0;
                    if (i5 >= 0) {
                        judVar.P0[1].b(i5, i);
                    }
                    ord.s1(true, true);
                    judVar.z0.n1();
                    judVar.a0.setHasChanges(judVar.d1(judVar.n));
                    judVar.z1(true);
                }
                int size = judVar.n0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ssd ssdVar = (ssd) judVar.n0.get(i6);
                    ssdVar.e(judVar.getThemedColor(ssdVar.e), false, false);
                }
                judVar.s0.n1();
                judVar.z0.n1();
                ya1 ya1Var = judVar.f0;
                if (ya1Var != null) {
                    ya1Var.invalidate();
                }
                judVar.c0 = -1;
                break;
            case 1:
                judVar.presentFragment(elb.m0(judVar.getMessagesController().O0(Long.valueOf(-judVar.O1)), true));
                break;
            case 2:
                judVar.u1.N0(false);
                boolean a = judVar.a.a();
                qj9 qj9Var = judVar.S1;
                qj9Var.L(a ? qj9Var.e[0] : 0);
                qj9 qj9Var2 = judVar.S1;
                if (qj9Var2 != null) {
                    qj9Var2.start();
                }
                judVar.o1(false);
                judVar.f1();
                judVar.v1();
                if (judVar.n0 != null) {
                    for (int i7 = 0; i7 < judVar.n0.size(); i7++) {
                        ((ssd) judVar.n0.get(i7)).e(judVar.getThemedColor(((ssd) judVar.n0.get(i7)).e), false, false);
                    }
                }
                if (judVar.R1) {
                    bud budVar = judVar.u1;
                    if (budVar == null || !budVar.a()) {
                        judVar.W1.a(0.0f);
                    } else {
                        judVar.W1.setVisibility(0);
                        judVar.W1.a(judVar.s1);
                    }
                    ValueAnimator valueAnimator = judVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        judVar.U1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(judVar.t1, judVar.u1.a() ? 1.0f : 0.0f);
                    judVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new yrb(judVar, b2));
                    judVar.U1.addListener(new otd(judVar, (byte) 5));
                    judVar.U1.setDuration(250L);
                    judVar.U1.setInterpolator(d93.f);
                    judVar.U1.start();
                    break;
                }
                break;
            default:
                if (judVar.getParentActivity() != null && judVar.getParentActivity() != null) {
                    boolean z = pxa.a;
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    int i8 = pxa.Q + 1;
                    pxa.Q = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    os5 os5Var = new os5(7, null, judVar.getParentActivity(), true);
                    os5Var.setAlpha(0.0f);
                    os5Var.setVisibility(4);
                    os5Var.setShowingDuration(4000L);
                    judVar.p0.addView(os5Var, tzg.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (judVar.u1.a()) {
                        os5Var.setText(qo6.M0(2131746444, null));
                    } else {
                        os5Var.setText(qo6.M0(2131746443, null));
                    }
                    os5Var.b();
                    os5Var.c(judVar.T1);
                    os5Var.setExtraTranslationY(-an.M(14.0f));
                    break;
                }
                break;
        }
    }
}
