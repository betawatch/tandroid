// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y2e extends xh6 {
    public boolean I;
    public final /* synthetic */ u3e J;

    public y2e(u3e u3eVar) {
        this.J = u3eVar;
    }

    @Override // xh6, ap9
    public final void a0(vl2 vl2Var, mp9 mp9Var) {
        boolean z = a41.a;
        try {
            super.a0(vl2Var, mp9Var);
        } catch (IndexOutOfBoundsException e) {
            mk4.g(e, true);
            an.h3(new oub(this, (byte) 25));
        }
    }

    @Override // xh6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // xh6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.R.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // xh6, ap9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, vl2 vl2Var, mp9 mp9Var) {
        int i2;
        h3e h3eVar;
        do3 do3Var;
        float f;
        int i3;
        View m;
        u3e u3eVar = this.J;
        h3e h3eVar2 = u3eVar.R;
        boolean z = false;
        if (h3eVar2.Z1) {
            return 0;
        }
        boolean z2 = h3eVar2.getScrollState() == 1;
        int paddingTop = u3eVar.R.getPaddingTop();
        if (i < 0 && u3eVar.y > 0 && u3eVar.H == 2) {
            u3eVar.R.setOverScrollMode(0);
            int K0 = u3eVar.J.K0();
            if (K0 == 0 && (m = u3eVar.J.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= an.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = u3eVar.J.m(K0);
                if (m2 != null) {
                    int i4 = xr1.i(K0, 1, an.M(pxa.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (i4 < Math.abs(i)) {
                        i2 = -i4;
                    }
                }
            } else if (K0 == 0) {
                View m3 = u3eVar.J.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                u3eVar.R.setOverScrollMode(2);
                i2 = (int) ayb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            h3eVar = u3eVar.R;
            if (h3eVar.p3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                h3eVar.setViewsOffset(f);
                i2 = i3;
            }
            if (u3eVar.H != 0 || u3eVar.y <= 0) {
                return super.n0(i2, vl2Var, mp9Var);
            }
            int n0 = super.n0(i2, vl2Var, mp9Var);
            do3 do3Var2 = u3eVar.x;
            if (do3Var2 != null) {
                do3Var2.a = n0;
            }
            int K02 = u3eVar.J.K0();
            View m4 = K02 == 0 ? u3eVar.J.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < an.M(4.0f)) {
                u3eVar.c0 = 0L;
                u3eVar.d0 = false;
                u3eVar.H = (byte) 2;
                do3 do3Var3 = u3eVar.x;
                if (do3Var3 != null) {
                    ValueAnimator valueAnimator = do3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    vl3 vl3Var = do3Var3.H;
                    if (vl3Var != null) {
                        vl3Var.removeCallbacks(do3Var3.d0);
                    }
                    do3Var3.x = 0.0f;
                    do3Var3.y = false;
                    do3Var3.e0 = false;
                    u3eVar.x.f(0.0f);
                    u3eVar.x.I = u3eVar.R;
                }
            } else {
                if (u3eVar.c0 == 0) {
                    u3eVar.c0 = System.currentTimeMillis();
                }
                if (u3eVar.H == 2 && (do3Var = u3eVar.x) != null) {
                    do3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - u3eVar.c0;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (u3eVar.d0 != z) {
                    u3eVar.d0 = z;
                    if (u3eVar.H == 2) {
                        try {
                            u3eVar.R.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        do3 do3Var4 = u3eVar.x;
                        if (do3Var4 != null) {
                            do3Var4.a(z);
                        }
                    }
                }
                if (u3eVar.H == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (u3eVar.R.p3 / an.M(72.0f));
                    h3e h3eVar3 = u3eVar.R;
                    h3eVar3.setViewsOffset(h3eVar3.p3 - ((i * 0.2f) * M));
                }
                do3 do3Var5 = u3eVar.x;
                if (do3Var5 != null) {
                    do3Var5.f(top2);
                    u3eVar.x.I = u3eVar.R;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        h3eVar = u3eVar.R;
        if (h3eVar.p3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            h3eVar.setViewsOffset(f);
            i2 = i3;
        }
        if (u3eVar.H != 0) {
        }
        return super.n0(i2, vl2Var, mp9Var);
    }

    @Override // ap9
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, mp9Var, i);
            return;
        }
        zh6 zh6Var = new zh6(recyclerView.getContext(), 0);
        zh6Var.a = i;
        v0(zh6Var);
    }
}
