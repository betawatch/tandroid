// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wbc extends cc6 {
    public boolean I;
    public final /* synthetic */ scc J;

    public wbc(scc sccVar) {
        this.J = sccVar;
    }

    @Override // cc6, ni9
    public final void a0(yj2 yj2Var, zi9 zi9Var) {
        boolean z = l21.a;
        try {
            super.a0(yj2Var, zi9Var);
        } catch (IndexOutOfBoundsException e) {
            zf4.g(e, true);
            bm.g3(new eyb(this, (byte) 14));
        }
    }

    @Override // cc6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // cc6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // cc6, ni9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, yj2 yj2Var, zi9 zi9Var) {
        int i2;
        fcc fccVar;
        rk3 rk3Var;
        float f;
        int i3;
        View m;
        scc sccVar = this.J;
        fcc fccVar2 = sccVar.O;
        boolean z = false;
        if (fccVar2.W1) {
            return 0;
        }
        boolean z2 = fccVar2.getScrollState() == 1;
        int paddingTop = sccVar.O.getPaddingTop();
        if (i < 0 && sccVar.y > 0 && sccVar.E == 2) {
            sccVar.O.setOverScrollMode(0);
            int K0 = sccVar.G.K0();
            if (K0 == 0 && (m = sccVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= bm.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = sccVar.G.m(K0);
                if (m2 != null) {
                    int l = xr1.l(K0, 1, bm.M(hqa.m1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (l < Math.abs(i)) {
                        i2 = -l;
                    }
                }
            } else if (K0 == 0) {
                View m3 = sccVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                sccVar.O.setOverScrollMode(2);
                i2 = (int) m0c.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            fccVar = sccVar.O;
            if (fccVar.m3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                fccVar.setViewsOffset(f);
                i2 = i3;
            }
            if (sccVar.E != 0 || sccVar.y <= 0) {
                return super.n0(i2, yj2Var, zi9Var);
            }
            int n0 = super.n0(i2, yj2Var, zi9Var);
            rk3 rk3Var2 = sccVar.x;
            if (rk3Var2 != null) {
                rk3Var2.a = n0;
            }
            int K02 = sccVar.G.K0();
            View m4 = K02 == 0 ? sccVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < bm.M(4.0f)) {
                sccVar.Z = 0L;
                sccVar.a0 = false;
                sccVar.E = (byte) 2;
                rk3 rk3Var3 = sccVar.x;
                if (rk3Var3 != null) {
                    ValueAnimator valueAnimator = rk3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ii3 ii3Var = rk3Var3.H;
                    if (ii3Var != null) {
                        ii3Var.removeCallbacks(rk3Var3.d0);
                    }
                    rk3Var3.x = 0.0f;
                    rk3Var3.y = false;
                    rk3Var3.e0 = false;
                    sccVar.x.f(0.0f);
                    sccVar.x.I = sccVar.O;
                }
            } else {
                if (sccVar.Z == 0) {
                    sccVar.Z = System.currentTimeMillis();
                }
                if (sccVar.E == 2 && (rk3Var = sccVar.x) != null) {
                    rk3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - sccVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (sccVar.a0 != z) {
                    sccVar.a0 = z;
                    if (sccVar.E == 2) {
                        try {
                            sccVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        rk3 rk3Var4 = sccVar.x;
                        if (rk3Var4 != null) {
                            rk3Var4.a(z);
                        }
                    }
                }
                if (sccVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (sccVar.O.m3 / bm.M(72.0f));
                    fcc fccVar3 = sccVar.O;
                    fccVar3.setViewsOffset(fccVar3.m3 - ((i * 0.2f) * M));
                }
                rk3 rk3Var5 = sccVar.x;
                if (rk3Var5 != null) {
                    rk3Var5.f(top2);
                    sccVar.x.I = sccVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        fccVar = sccVar.O;
        if (fccVar.m3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            fccVar.setViewsOffset(f);
            i2 = i3;
        }
        if (sccVar.E != 0) {
        }
        return super.n0(i2, yj2Var, zi9Var);
    }

    @Override // ni9
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, zi9Var, i);
            return;
        }
        ec6 ec6Var = new ec6(recyclerView.getContext(), 0);
        ec6Var.a = i;
        v0(ec6Var);
    }
}
