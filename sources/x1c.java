// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x1c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k3c b;

    public /* synthetic */ x1c(k3c k3cVar, byte b) {
        this.a = b;
        this.b = k3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        k3c k3cVar = this.b;
        switch (b) {
            case 0:
                k3cVar.b0 = false;
                int i = k3cVar.Y;
                int i2 = k3cVar.Z;
                n0c n0cVar = k3cVar.w;
                int i3 = k3cVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        n0cVar.c = i;
                        p0c.r1(false, false);
                    } else if (i2 == 1) {
                        n0cVar.d = i;
                        p0c.r1(true, true);
                        k3cVar.w0.n1();
                        k3cVar.X.setHasChanges(k3cVar.W0(k3cVar.n));
                        k3cVar.s1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        n0cVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = p0c.C0(p0c.ze);
                        if (i != 0 || C0 == 0) {
                            n0cVar.k = i;
                        } else {
                            n0cVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = p0c.C0(p0c.Ae);
                        if (i != 0 || C02 == 0) {
                            n0cVar.l = i;
                        } else {
                            n0cVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = p0c.C0(p0c.Be);
                        if (i != 0 || C03 == 0) {
                            n0cVar.m = i;
                        } else {
                            n0cVar.m = 4294967296L;
                        }
                    }
                    p0c.r1(true, false);
                    k3cVar.X.setHasChanges(k3cVar.W0(k3cVar.n));
                    k3cVar.s1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        n0cVar.e = i;
                    } else if (i2 == 1) {
                        n0cVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = n0cVar.g;
                        n0cVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                k3cVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            k3cVar.x0.i(0);
                            k3cVar.k1();
                        }
                    } else {
                        n0cVar.h = i;
                    }
                    int i5 = k3cVar.Z;
                    if (i5 >= 0) {
                        k3cVar.M0[1].b(i5, i);
                    }
                    p0c.r1(true, true);
                    k3cVar.w0.n1();
                    k3cVar.X.setHasChanges(k3cVar.W0(k3cVar.n));
                    k3cVar.s1(true);
                }
                int size = k3cVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    t1c t1cVar = (t1c) k3cVar.k0.get(i6);
                    t1cVar.e(k3cVar.getThemedColor(t1cVar.e), false, false);
                }
                k3cVar.p0.n1();
                k3cVar.w0.n1();
                k91 k91Var = k3cVar.c0;
                if (k91Var != null) {
                    k91Var.invalidate();
                }
                k3cVar.Z = -1;
                break;
            case 1:
                k3cVar.presentFragment(pdb.e0(k3cVar.getMessagesController().M0(Long.valueOf(-k3cVar.L1)), true));
                break;
            case 2:
                k3cVar.r1.n(false);
                boolean a = k3cVar.a.a();
                cd9 cd9Var = k3cVar.P1;
                cd9Var.L(a ? cd9Var.e[0] : 0);
                cd9 cd9Var2 = k3cVar.P1;
                if (cd9Var2 != null) {
                    cd9Var2.start();
                }
                k3cVar.h1(false);
                k3cVar.Y0();
                k3cVar.o1();
                if (k3cVar.k0 != null) {
                    for (int i7 = 0; i7 < k3cVar.k0.size(); i7++) {
                        ((t1c) k3cVar.k0.get(i7)).e(k3cVar.getThemedColor(((t1c) k3cVar.k0.get(i7)).e), false, false);
                    }
                }
                if (k3cVar.O1) {
                    c3c c3cVar = k3cVar.r1;
                    if (c3cVar == null || !c3cVar.a()) {
                        k3cVar.T1.a(0.0f);
                    } else {
                        k3cVar.T1.setVisibility(0);
                        k3cVar.T1.a(k3cVar.p1);
                    }
                    ValueAnimator valueAnimator = k3cVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        k3cVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(k3cVar.q1, k3cVar.r1.a() ? 1.0f : 0.0f);
                    k3cVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new wlb(k3cVar, b2));
                    k3cVar.R1.addListener(new p2c(k3cVar, (byte) 5));
                    k3cVar.R1.setDuration(250L);
                    k3cVar.R1.setInterpolator(a73.f);
                    k3cVar.R1.start();
                    break;
                }
                break;
            default:
                if (k3cVar.getParentActivity() != null && k3cVar.getParentActivity() != null) {
                    boolean z = hqa.a;
                    SharedPreferences.Editor edit = pk7.e1().edit();
                    int i8 = hqa.Q + 1;
                    hqa.Q = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    jn5 jn5Var = new jn5(7, null, k3cVar.getParentActivity(), true);
                    jn5Var.setAlpha(0.0f);
                    jn5Var.setVisibility(4);
                    jn5Var.setShowingDuration(4000L);
                    k3cVar.m0.addView(jn5Var, o6f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (k3cVar.r1.a()) {
                        jn5Var.setText(wi6.M0(2131746472, null));
                    } else {
                        jn5Var.setText(wi6.M0(2131746471, null));
                    }
                    jn5Var.b();
                    jn5Var.c(k3cVar.Q1);
                    jn5Var.setExtraTranslationY(-bm.M(14.0f));
                    break;
                }
                break;
        }
    }
}
