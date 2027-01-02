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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w04 extends a89 {
    public boolean i3;
    public SparseArray j3;
    public final OvershootInterpolator k3;
    private Path l3;
    public final /* synthetic */ d24 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w04(d24 d24Var, Context context) {
        super(context, null);
        this.m3 = d24Var;
        this.k3 = new OvershootInterpolator(3.0f);
        q33 q33Var = q33.f;
    }

    public final long I1() {
        d24 d24Var = this.m3;
        return Math.max(400L, Math.min(45, d24Var.w2 - d24Var.v2) * 35) + Math.max(600L, Math.min(55, d24Var.w2 - d24Var.v2) * 40) + 150;
    }

    public final void J1(View view) {
        if (this.j3 != null) {
            int i = 0;
            while (i < this.j3.size()) {
                v04 v04Var = (v04) this.j3.valueAt(i);
                if (v04Var.d == view) {
                    this.j3.removeAt(i);
                    i--;
                    if (v04Var.d.getBackground() instanceof RippleDrawable) {
                        v04Var.d.getBackground().setState(new int[0]);
                    }
                    v04Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    @Override // a89
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        Canvas canvas2;
        super.Q0(canvas, rectF, j);
        canvas.save();
        canvas.clipRect(rectF);
        d24 d24Var = this.m3;
        if (d24Var.x2 > 0 && SystemClock.elapsedRealtime() - d24Var.x2 < I1() && d24Var.u2 != null && d24Var.v2 >= 0) {
            int i = 0;
            while (i < getChildCount()) {
                if (RecyclerView.U(getChildAt(i)) == d24Var.v2 - 1) {
                    float interpolation = q33.g.getInterpolation(s3i.a((SystemClock.elapsedRealtime() - d24Var.x2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas.quickReject(r15.getLeft(), r15.getTop(), r15.getRight(), r15.getBottom()))) {
                        float f = 1.0f - interpolation;
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(r15.getLeft(), r15.getTop(), r15.getRight(), r15.getBottom(), (int) (255.0f * f), 31);
                        canvas2.translate(r15.getLeft(), r15.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f2, f2, r15.getWidth() / 2.0f, r15.getHeight() / 2.0f);
                        d24Var.u2.draw(canvas2);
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

    @Override // a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        d24 d24Var = this.m3;
        d24Var.p2.g();
        boolean z = d24Var.x2 > 0 && SystemClock.elapsedRealtime() - d24Var.x2 < I1();
        if (z && d24Var.u2 != null && d24Var.v2 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (RecyclerView.U(getChildAt(i)) == d24Var.v2 - 1) {
                    float interpolation = q33.g.getInterpolation(s3i.a((SystemClock.elapsedRealtime() - d24Var.x2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(r12.getLeft(), r12.getTop(), r12.getRight(), r12.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(r12.getLeft(), r12.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, r12.getWidth() / 2.0f, r12.getHeight() / 2.0f);
                        d24Var.u2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        if (z) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof o14) {
                    childAt.invalidate();
                }
            }
            invalidate();
        }
    }

    @Override // a89, android.view.ViewGroup, android.view.View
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
                v04 v04Var = (v04) this.j3.get(pointerId);
                this.j3.remove(pointerId);
                if (H != null && v04Var != null) {
                    if (Math.sqrt(Math.pow(y - v04Var.b, 2.0d) + Math.pow(x - v04Var.a, 2.0d)) < pm.e * 3.0f && !z3) {
                        d24 d24Var = this.m3;
                        if (!d24Var.F1.isShowing() || SystemClock.elapsedRealtime() - v04Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = v04Var.d;
                            int U = RecyclerView.U(view);
                            try {
                                if (view instanceof o14) {
                                    d24Var.F((o14) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof z04) {
                                    d24Var.V.E(U, (z04) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (v04Var != null && (v04Var.d.getBackground() instanceof RippleDrawable)) {
                    v04Var.d.getBackground().setState(new int[0]);
                }
                if (v04Var != null) {
                    v04Var.d.setPressed(false);
                }
            } else if (H != null) {
                v04 v04Var2 = new v04();
                v04Var2.a = x;
                v04Var2.b = y;
                v04Var2.c = SystemClock.elapsedRealtime();
                v04Var2.d = H;
                if (H.getBackground() instanceof RippleDrawable) {
                    H.getBackground().setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                }
                v04Var2.d.setPressed(true);
                this.j3.put(pointerId, v04Var2);
                I0();
            }
        }
        return super.dispatchTouchEvent(motionEvent) || (!z3 && this.j3.size() > 0);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        d24 d24Var = this.m3;
        if (d24Var.f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent) || aw2.e().h(motionEvent, this, d24Var.j2, this.r2);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        d24 d24Var = this.m3;
        if (d24Var.h0 && d24Var.g0) {
            this.i3 = true;
            d24Var.U.g1(0, 0);
            d24Var.g0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        d24Var.h(true);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.i3 = true;
        int size = View.MeasureSpec.getSize(i);
        d24 d24Var = this.m3;
        d04 d04Var = d24Var.U;
        int i3 = d04Var.J;
        d04Var.x1(Math.max(1, size / pm.M(pm.S1() ? 60.0f : 45.0f)));
        this.i3 = false;
        super.onMeasure(i, i2);
        if (i3 != d04Var.J) {
            d24Var.V.F(false);
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d24 d24Var = this.m3;
        int[] iArr = d24Var.H1;
        ux3 ux3Var = d24Var.F1;
        if (d24Var.V1 != null && ux3Var != null) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (ux3Var != null && ux3Var.isShowing() && !ux3Var.d) {
                    ux3Var.dismiss();
                    int i = ux3Var.c.n[0];
                    String str = (i < 1 || i > 5) ? null : (String) ar2.a.get(i - 1);
                    String str2 = (String) d24Var.V1.getTag();
                    if (d24Var.V1.b) {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        o14 o14Var = d24Var.V1;
                        if (str != null) {
                            d24Var.F(o14Var, d24.c(replace, str));
                        } else {
                            d24Var.F(o14Var, replace);
                        }
                    } else {
                        if (str != null) {
                            lw3.j.put(str2, str);
                            str2 = d24.c(str2, str);
                        } else {
                            lw3.j.remove(str2);
                        }
                        d24Var.V1.a(lw3.f(str2), d24Var.V1.b);
                        d24Var.F(d24Var.V1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        lw3.r();
                    }
                }
                if (ux3Var == null || !ux3Var.d) {
                    d24Var.V1 = null;
                }
                d24Var.Y1 = -10000.0f;
                d24Var.Z1 = -10000.0f;
            } else if (motionEvent.getAction() == 2) {
                float f = d24Var.Y1;
                if (f != -10000.0f) {
                    if (Math.abs(f - motionEvent.getX()) > pm.d1(true, 0.2f) || Math.abs(d24Var.Z1 - motionEvent.getY()) > pm.d1(false, 0.2f)) {
                        d24Var.Y1 = -10000.0f;
                        d24Var.Z1 = -10000.0f;
                    }
                }
                getLocationOnScreen(iArr);
                float x = motionEvent.getX() + iArr[0];
                ux3Var.c.getLocationOnScreen(iArr);
                int M = (int) (x - (pm.M(3.0f) + iArr[0]));
                boolean z = ux3Var.d;
                tx3 tx3Var = ux3Var.c;
                if (!z) {
                    int max = Math.max(0, Math.min(5, M / (pm.M(4.0f) + ux3Var.e)));
                    if (tx3Var.n[0] != max) {
                        pm.c4(tx3Var);
                        int[] iArr2 = tx3Var.n;
                        if (iArr2[0] != max) {
                            iArr2[0] = max;
                            tx3Var.invalidate();
                        }
                    }
                }
            }
            if (ux3Var == null || !ux3Var.d || ux3Var.isShowing()) {
                return true;
            }
        }
        d24Var.W1 = motionEvent.getX();
        d24Var.X1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            d24 d24Var = this.m3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                d24Var.L(true);
            }
            if (canScrollVertically(1)) {
                return;
            }
            d24Var.o(1, pm.M(36.0f));
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
