// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w8c extends lb6 {
    public boolean I;
    public final /* synthetic */ s9c J;

    public w8c(s9c s9cVar) {
        this.J = s9cVar;
    }

    @Override // lb6, mg9
    public final void a0(yj2 yj2Var, yg9 yg9Var) {
        boolean z = o21.a;
        try {
            super.a0(yj2Var, yg9Var);
        } catch (IndexOutOfBoundsException e) {
            zf4.g(e, true);
            bm.f3(new vtb(this, (byte) 16));
        }
    }

    @Override // lb6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // lb6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // lb6, mg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, yj2 yj2Var, yg9 yg9Var) {
        int i2;
        f9c f9cVar;
        rk3 rk3Var;
        float f;
        int i3;
        View m;
        s9c s9cVar = this.J;
        f9c f9cVar2 = s9cVar.O;
        boolean z = false;
        if (f9cVar2.W1) {
            return 0;
        }
        boolean z2 = f9cVar2.getScrollState() == 1;
        int paddingTop = s9cVar.O.getPaddingTop();
        if (i < 0 && s9cVar.y > 0 && s9cVar.E == 2) {
            s9cVar.O.setOverScrollMode(0);
            int K0 = s9cVar.G.K0();
            if (K0 == 0 && (m = s9cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= bm.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = s9cVar.G.m(K0);
                if (m2 != null) {
                    int l = ds1.l(K0, 1, bm.M(doa.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (l < Math.abs(i)) {
                        i2 = -l;
                    }
                }
            } else if (K0 == 0) {
                View m3 = s9cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                s9cVar.O.setOverScrollMode(2);
                i2 = (int) c4c.z(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            f9cVar = s9cVar.O;
            if (f9cVar.n3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                f9cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (s9cVar.E != 0 || s9cVar.y <= 0) {
                return super.n0(i2, yj2Var, yg9Var);
            }
            int n0 = super.n0(i2, yj2Var, yg9Var);
            rk3 rk3Var2 = s9cVar.x;
            if (rk3Var2 != null) {
                rk3Var2.a = n0;
            }
            int K02 = s9cVar.G.K0();
            View m4 = K02 == 0 ? s9cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < bm.M(4.0f)) {
                s9cVar.Z = 0L;
                s9cVar.a0 = false;
                s9cVar.E = (byte) 2;
                rk3 rk3Var3 = s9cVar.x;
                if (rk3Var3 != null) {
                    ValueAnimator valueAnimator = rk3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ji3 ji3Var = rk3Var3.H;
                    if (ji3Var != null) {
                        ji3Var.removeCallbacks(rk3Var3.d0);
                    }
                    rk3Var3.x = 0.0f;
                    rk3Var3.y = false;
                    rk3Var3.e0 = false;
                    s9cVar.x.f(0.0f);
                    s9cVar.x.I = s9cVar.O;
                }
            } else {
                if (s9cVar.Z == 0) {
                    s9cVar.Z = System.currentTimeMillis();
                }
                if (s9cVar.E == 2 && (rk3Var = s9cVar.x) != null) {
                    rk3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - s9cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (s9cVar.a0 != z) {
                    s9cVar.a0 = z;
                    if (s9cVar.E == 2) {
                        try {
                            s9cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        rk3 rk3Var4 = s9cVar.x;
                        if (rk3Var4 != null) {
                            rk3Var4.a(z);
                        }
                    }
                }
                if (s9cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (s9cVar.O.n3 / bm.M(72.0f));
                    f9c f9cVar3 = s9cVar.O;
                    f9cVar3.setViewsOffset(f9cVar3.n3 - ((i * 0.2f) * M));
                }
                rk3 rk3Var5 = s9cVar.x;
                if (rk3Var5 != null) {
                    rk3Var5.f(top2);
                    s9cVar.x.I = s9cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        f9cVar = s9cVar.O;
        if (f9cVar.n3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            f9cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (s9cVar.E != 0) {
        }
        return super.n0(i2, yj2Var, yg9Var);
    }

    @Override // mg9
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, yg9Var, i);
            return;
        }
        nb6 nb6Var = new nb6(recyclerView.getContext(), 0);
        nb6Var.a = i;
        v0(nb6Var);
    }
}
