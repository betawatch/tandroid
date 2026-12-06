// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wwb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jyb b;

    public /* synthetic */ wwb(jyb jybVar, byte b) {
        this.a = b;
        this.b = jybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        jyb jybVar = this.b;
        switch (b) {
            case 0:
                jybVar.b0 = false;
                int i = jybVar.Y;
                int i2 = jybVar.Z;
                qvb qvbVar = jybVar.w;
                int i3 = jybVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        qvbVar.c = i;
                        svb.t1(false, false);
                    } else if (i2 == 1) {
                        qvbVar.d = i;
                        svb.t1(true, true);
                        jybVar.w0.m1();
                        jybVar.X.setHasChanges(jybVar.V0(jybVar.n));
                        jybVar.r1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        qvbVar.j = i;
                    } else if (i2 == 1) {
                        int D0 = svb.D0(svb.Fe);
                        if (i != 0 || D0 == 0) {
                            qvbVar.k = i;
                        } else {
                            qvbVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int D02 = svb.D0(svb.Ge);
                        if (i != 0 || D02 == 0) {
                            qvbVar.l = i;
                        } else {
                            qvbVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int D03 = svb.D0(svb.He);
                        if (i != 0 || D03 == 0) {
                            qvbVar.m = i;
                        } else {
                            qvbVar.m = 4294967296L;
                        }
                    }
                    svb.t1(true, false);
                    jybVar.X.setHasChanges(jybVar.V0(jybVar.n));
                    jybVar.r1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        qvbVar.e = i;
                    } else if (i2 == 1) {
                        qvbVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = qvbVar.g;
                        qvbVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                jybVar.x0.r(0);
                            }
                        } else if (i != 0) {
                            jybVar.x0.i(0);
                            jybVar.j1();
                        }
                    } else {
                        qvbVar.h = i;
                    }
                    int i5 = jybVar.Z;
                    if (i5 >= 0) {
                        jybVar.M0[1].b(i5, i);
                    }
                    svb.t1(true, true);
                    jybVar.w0.m1();
                    jybVar.X.setHasChanges(jybVar.V0(jybVar.n));
                    jybVar.r1(true);
                }
                int size = jybVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    swb swbVar = (swb) jybVar.k0.get(i6);
                    swbVar.e(jybVar.getThemedColor(swbVar.e), false, false);
                }
                jybVar.p0.m1();
                jybVar.w0.m1();
                e91 e91Var = jybVar.c0;
                if (e91Var != null) {
                    e91Var.invalidate();
                }
                jybVar.Z = -1;
                break;
            case 1:
                jybVar.presentFragment(l9b.e0(jybVar.getMessagesController().M0(Long.valueOf(-jybVar.L1)), true));
                break;
            case 2:
                jybVar.r1.j(false);
                boolean b3 = jybVar.a.b();
                d99 d99Var = jybVar.P1;
                d99Var.L(b3 ? d99Var.e[0] : 0);
                d99 d99Var2 = jybVar.P1;
                if (d99Var2 != null) {
                    d99Var2.start();
                }
                jybVar.g1(false);
                jybVar.X0();
                jybVar.n1();
                if (jybVar.k0 != null) {
                    for (int i7 = 0; i7 < jybVar.k0.size(); i7++) {
                        ((swb) jybVar.k0.get(i7)).e(jybVar.getThemedColor(((swb) jybVar.k0.get(i7)).e), false, false);
                    }
                }
                if (jybVar.O1) {
                    byb bybVar = jybVar.r1;
                    if (bybVar == null || !bybVar.b()) {
                        jybVar.T1.a(0.0f);
                    } else {
                        jybVar.T1.setVisibility(0);
                        jybVar.T1.a(jybVar.p1);
                    }
                    ValueAnimator valueAnimator = jybVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        jybVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(jybVar.q1, jybVar.r1.b() ? 1.0f : 0.0f);
                    jybVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new dxb(jybVar, b2));
                    jybVar.R1.addListener(new oxb(jybVar, (byte) 5));
                    jybVar.R1.setDuration(250L);
                    jybVar.R1.setInterpolator(n63.f);
                    jybVar.R1.start();
                    break;
                }
                break;
            default:
                if (jybVar.getParentActivity() != null && jybVar.getParentActivity() != null) {
                    boolean z = fma.a;
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    int i8 = fma.R + 1;
                    fma.R = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    vk5 vk5Var = new vk5(7, null, jybVar.getParentActivity(), true);
                    vk5Var.setAlpha(0.0f);
                    vk5Var.setVisibility(4);
                    vk5Var.setShowingDuration(4000L);
                    jybVar.m0.addView(vk5Var, n0f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (jybVar.r1.b()) {
                        vk5Var.setText(fg6.M0(2131746555, null));
                    } else {
                        vk5Var.setText(fg6.M0(2131746554, null));
                    }
                    vk5Var.b();
                    vk5Var.c(jybVar.Q1);
                    vk5Var.setExtraTranslationY(-ul.M(14.0f));
                    break;
                }
                break;
        }
    }
}
