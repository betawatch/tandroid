// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v74 extends pn9 {
    public boolean i3;
    public SparseArray j3;
    public final OvershootInterpolator k3;
    private Path l3;
    public final /* synthetic */ i94 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v74(i94 i94Var, Context context) {
        super(context, null);
        this.m3 = i94Var;
        this.k3 = new OvershootInterpolator(3.0f);
        c93 c93Var = c93.f;
    }

    public final long I1() {
        i94 i94Var = this.m3;
        return Math.max(400L, Math.min(45, i94Var.w2 - i94Var.v2) * 35) + Math.max(600L, Math.min(55, i94Var.w2 - i94Var.v2) * 40) + 150;
    }

    public final void J1(View view) {
        if (this.j3 != null) {
            int i = 0;
            while (i < this.j3.size()) {
                u74 u74Var = (u74) this.j3.valueAt(i);
                if (u74Var.d == view) {
                    this.j3.removeAt(i);
                    i--;
                    if (u74Var.d.getBackground() instanceof RippleDrawable) {
                        u74Var.d.getBackground().setState(new int[0]);
                    }
                    u74Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    @Override // pn9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        Canvas canvas2;
        super.Q0(canvas, rectF, j);
        canvas.save();
        canvas.clipRect(rectF);
        i94 i94Var = this.m3;
        if (i94Var.x2 > 0 && SystemClock.elapsedRealtime() - i94Var.x2 < I1() && i94Var.u2 != null && i94Var.v2 >= 0) {
            int i = 0;
            while (i < getChildCount()) {
                if (RecyclerView.U(getChildAt(i)) == i94Var.v2 - 1) {
                    float interpolation = c93.g.getInterpolation(lzg.a((SystemClock.elapsedRealtime() - i94Var.x2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas.quickReject(r15.getLeft(), r15.getTop(), r15.getRight(), r15.getBottom()))) {
                        float f = 1.0f - interpolation;
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(r15.getLeft(), r15.getTop(), r15.getRight(), r15.getBottom(), (int) (255.0f * f), 31);
                        canvas2.translate(r15.getLeft(), r15.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f2, f2, r15.getWidth() / 2.0f, r15.getHeight() / 2.0f);
                        i94Var.u2.draw(canvas2);
                        canvas2.restore();
                        i++;
                        canvas = canvas2;
                    }
                }
                canvas2 = canvas;
                i++;
                canvas = canvas2;
            }
        }
        canvas.restore();
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        i94 i94Var = this.m3;
        i94Var.p2.g();
        boolean z = i94Var.x2 > 0 && SystemClock.elapsedRealtime() - i94Var.x2 < I1();
        if (z && i94Var.u2 != null && i94Var.v2 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (RecyclerView.U(getChildAt(i)) == i94Var.v2 - 1) {
                    float interpolation = c93.g.getInterpolation(lzg.a((SystemClock.elapsedRealtime() - i94Var.x2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(r12.getLeft(), r12.getTop(), r12.getRight(), r12.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(r12.getLeft(), r12.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, r12.getWidth() / 2.0f, r12.getHeight() / 2.0f);
                        i94Var.u2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        if (z) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof r84) {
                    childAt.invalidate();
                }
            }
            invalidate();
        }
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = motionEvent.getActionMasked() == 5 || motionEvent.getActionMasked() == 0;
        boolean z2 = motionEvent.getActionMasked() == 6 || motionEvent.getActionMasked() == 1;
        boolean z3 = motionEvent.getActionMasked() == 3;
        if (z || z2 || z3) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (this.j3 == null) {
                this.j3 = new SparseArray();
            }
            float x = motionEvent.getX(actionIndex);
            float y = motionEvent.getY(actionIndex);
            View H = H(x, y);
            if (!z) {
                u74 u74Var = (u74) this.j3.get(pointerId);
                this.j3.remove(pointerId);
                if (H != null && u74Var != null) {
                    if (Math.sqrt(Math.pow(y - u74Var.b, 2.0d) + Math.pow(x - u74Var.a, 2.0d)) < an.e * 3.0f && !z3) {
                        i94 i94Var = this.m3;
                        if (!i94Var.F1.isShowing() || SystemClock.elapsedRealtime() - u74Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = u74Var.d;
                            int U = RecyclerView.U(view);
                            try {
                                if (view instanceof r84) {
                                    i94Var.F((r84) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof y74) {
                                    i94Var.V.E(U, (y74) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (u74Var != null && (u74Var.d.getBackground() instanceof RippleDrawable)) {
                    u74Var.d.getBackground().setState(new int[0]);
                }
                if (u74Var != null) {
                    u74Var.d.setPressed(false);
                }
            } else if (H != null) {
                u74 u74Var2 = new u74();
                u74Var2.a = x;
                u74Var2.b = y;
                u74Var2.c = SystemClock.elapsedRealtime();
                u74Var2.d = H;
                if (H.getBackground() instanceof RippleDrawable) {
                    H.getBackground().setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                }
                u74Var2.d.setPressed(true);
                this.j3.put(pointerId, u74Var2);
                I0();
            }
        }
        return super.dispatchTouchEvent(motionEvent) || (!z3 && this.j3.size() > 0);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        i94 i94Var = this.m3;
        if (i94Var.f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent) || g13.e().h(motionEvent, this, i94Var.j2, this.r2);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        i94 i94Var = this.m3;
        if (i94Var.h0 && i94Var.g0) {
            this.i3 = true;
            i94Var.U.g1(0, 0);
            i94Var.g0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        i94Var.h(true);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.i3 = true;
        int size = View.MeasureSpec.getSize(i);
        i94 i94Var = this.m3;
        k74 k74Var = i94Var.U;
        int i3 = k74Var.J;
        k74Var.x1(Math.max(1, size / an.M(an.S1() ? 60.0f : 45.0f)));
        this.i3 = false;
        super.onMeasure(i, i2);
        if (i3 != k74Var.J) {
            i94Var.V.F(false);
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        i94 i94Var = this.m3;
        int[] iArr = i94Var.H1;
        z34 z34Var = i94Var.F1;
        if (i94Var.V1 != null && z34Var != null) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (z34Var != null && z34Var.isShowing() && !z34Var.d) {
                    z34Var.dismiss();
                    int i = z34Var.c.n[0];
                    String str = (i < 1 || i > 5) ? null : (String) zv2.a.get(i - 1);
                    String str2 = (String) i94Var.V1.getTag();
                    if (i94Var.V1.b) {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        r84 r84Var = i94Var.V1;
                        if (str != null) {
                            i94Var.F(r84Var, i94.a(replace, str));
                        } else {
                            i94Var.F(r84Var, replace);
                        }
                    } else {
                        if (str != null) {
                            o24.j.put(str2, str);
                            str2 = i94.a(str2, str);
                        } else {
                            o24.j.remove(str2);
                        }
                        i94Var.V1.a(o24.f(str2), i94Var.V1.b);
                        i94Var.F(i94Var.V1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        o24.r();
                    }
                }
                if (z34Var == null || !z34Var.d) {
                    i94Var.V1 = null;
                }
                i94Var.Y1 = -10000.0f;
                i94Var.Z1 = -10000.0f;
            } else if (motionEvent.getAction() == 2) {
                float f = i94Var.Y1;
                if (f != -10000.0f) {
                    if (Math.abs(f - motionEvent.getX()) > an.d1(true, 0.2f) || Math.abs(i94Var.Z1 - motionEvent.getY()) > an.d1(false, 0.2f)) {
                        i94Var.Y1 = -10000.0f;
                        i94Var.Z1 = -10000.0f;
                    }
                }
                getLocationOnScreen(iArr);
                float x = motionEvent.getX() + iArr[0];
                z34Var.c.getLocationOnScreen(iArr);
                int M = (int) (x - (an.M(3.0f) + iArr[0]));
                boolean z = z34Var.d;
                y34 y34Var = z34Var.c;
                if (!z) {
                    int max = Math.max(0, Math.min(5, M / (an.M(4.0f) + z34Var.e)));
                    if (y34Var.n[0] != max) {
                        an.c4(y34Var);
                        int[] iArr2 = y34Var.n;
                        if (iArr2[0] != max) {
                            iArr2[0] = max;
                            y34Var.invalidate();
                        }
                    }
                }
            }
            if (z34Var == null || !z34Var.d || z34Var.isShowing()) {
                return true;
            }
        }
        i94Var.W1 = motionEvent.getX();
        i94Var.X1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            i94 i94Var = this.m3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                i94Var.K(true);
            }
            if (canScrollVertically(1)) {
                return;
            }
            i94Var.o(1, an.M(36.0f));
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
