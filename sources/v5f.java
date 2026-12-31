// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v5f extends l86 {
    public boolean I;
    public final /* synthetic */ l6f J;

    public v5f(l6f l6fVar) {
        this.J = l6fVar;
    }

    @Override // l86, cc9
    public final void a0(xh2 xh2Var, oc9 oc9Var) {
        boolean z = n21.a;
        try {
            super.a0(xh2Var, oc9Var);
        } catch (IndexOutOfBoundsException e) {
            qe4.g(e, true);
            pm.h3(new ocb(this, (byte) 27));
        }
    }

    @Override // l86
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // l86
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.R.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // l86, cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, xh2 xh2Var, oc9 oc9Var) {
        int i2;
        c6f c6fVar;
        qj3 qj3Var;
        float f;
        int i3;
        View m;
        l6f l6fVar = this.J;
        c6f c6fVar2 = l6fVar.R;
        boolean z = false;
        if (c6fVar2.Z1) {
            return 0;
        }
        boolean z2 = c6fVar2.getScrollState() == 1;
        int paddingTop = l6fVar.R.getPaddingTop();
        if (i < 0 && l6fVar.y > 0 && l6fVar.H == 2) {
            l6fVar.R.setOverScrollMode(0);
            int K0 = l6fVar.J.K0();
            if (K0 == 0 && (m = l6fVar.J.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= pm.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = l6fVar.J.m(K0);
                if (m2 != null) {
                    int i4 = vp1.i(K0, 1, pm.M(oia.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (i4 < Math.abs(i)) {
                        i2 = -i4;
                    }
                }
            } else if (K0 == 0) {
                View m3 = l6fVar.J.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                l6fVar.R.setOverScrollMode(2);
                i2 = (int) loa.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            c6fVar = l6fVar.R;
            if (c6fVar.p3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                c6fVar.setViewsOffset(f);
                i2 = i3;
            }
            if (l6fVar.H != 0 || l6fVar.y <= 0) {
                return super.n0(i2, xh2Var, oc9Var);
            }
            int n0 = super.n0(i2, xh2Var, oc9Var);
            qj3 qj3Var2 = l6fVar.x;
            if (qj3Var2 != null) {
                qj3Var2.a = n0;
            }
            int K02 = l6fVar.J.K0();
            View m4 = K02 == 0 ? l6fVar.J.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < pm.M(4.0f)) {
                l6fVar.c0 = 0L;
                l6fVar.d0 = false;
                l6fVar.H = (byte) 2;
                qj3 qj3Var3 = l6fVar.x;
                if (qj3Var3 != null) {
                    ValueAnimator valueAnimator = qj3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    hh3 hh3Var = qj3Var3.H;
                    if (hh3Var != null) {
                        hh3Var.removeCallbacks(qj3Var3.d0);
                    }
                    qj3Var3.x = 0.0f;
                    qj3Var3.y = false;
                    qj3Var3.e0 = false;
                    l6fVar.x.f(0.0f);
                    l6fVar.x.I = l6fVar.R;
                }
            } else {
                if (l6fVar.c0 == 0) {
                    l6fVar.c0 = System.currentTimeMillis();
                }
                if (l6fVar.H == 2 && (qj3Var = l6fVar.x) != null) {
                    qj3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - l6fVar.c0;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (l6fVar.d0 != z) {
                    l6fVar.d0 = z;
                    if (l6fVar.H == 2) {
                        try {
                            l6fVar.R.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        qj3 qj3Var4 = l6fVar.x;
                        if (qj3Var4 != null) {
                            qj3Var4.a(z);
                        }
                    }
                }
                if (l6fVar.H == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (l6fVar.R.p3 / pm.M(72.0f));
                    c6f c6fVar3 = l6fVar.R;
                    c6fVar3.setViewsOffset(c6fVar3.p3 - ((i * 0.2f) * M));
                }
                qj3 qj3Var5 = l6fVar.x;
                if (qj3Var5 != null) {
                    qj3Var5.f(top2);
                    l6fVar.x.I = l6fVar.R;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        c6fVar = l6fVar.R;
        if (c6fVar.p3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            c6fVar.setViewsOffset(f);
            i2 = i3;
        }
        if (l6fVar.H != 0) {
        }
        return super.n0(i2, xh2Var, oc9Var);
    }

    @Override // cc9
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, oc9Var, i);
            return;
        }
        n86 n86Var = new n86(recyclerView.getContext(), 0);
        n86Var.a = i;
        v0(n86Var);
    }
}
