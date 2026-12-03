// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yp9 extends np9 {
    public final TL_iv.pageBlockMath Z;
    public final Bitmap a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public int g0;
    public float h0;
    public int i0;
    public boolean j0;
    public int k0;
    public final Paint l0;
    public int m0;
    public int n0;
    public VelocityTracker o0;
    public OverScroller p0;
    public final a97 q0;

    public yp9(rq9 rq9Var, Rect rect, int i, TL_iv.pageBlockMath pageblockmath) {
        super(rq9Var, rect, i);
        this.l0 = new Paint(3);
        this.q0 = new a97(this, (byte) 20);
        this.Z = pageblockmath;
        int i2 = this.c;
        this.d0 = i2;
        o36 a = !TextUtils.isEmpty(pageblockmath.source) ? o36.a(pageblockmath.source, pl.M(rq9Var.M + 4), false) : null;
        if (a != null) {
            this.a0 = a.a;
            this.b0 = a.b;
            this.c0 = a.c;
        }
        int M = this.b0 + (pl.M(0.0f) << 1);
        this.e0 = M;
        this.f0 = Math.max(0, M - i2);
    }

    @Override // np9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.c0 + (pl.M(8.0f) << 1) + rect.bottom;
    }

    @Override // np9
    public final int K() {
        return L();
    }

    @Override // np9
    public final int L() {
        Rect rect = this.b;
        return Math.min(this.d0, this.e0) + rect.left + rect.right;
    }

    @Override // np9
    public final boolean R() {
        if (this.j0) {
            return true;
        }
        OverScroller overScroller = this.p0;
        return (overScroller == null || overScroller.isFinished()) ? false : true;
    }

    @Override // np9
    public final void X(Canvas canvas) {
        float f;
        Canvas canvas2;
        Bitmap bitmap = this.a0;
        if (bitmap == null) {
            return;
        }
        rq9 rq9Var = this.a;
        boolean D = rq9Var.D();
        oo3 oo3Var = rq9Var.z;
        int v0 = wtb.v0(D ? wtb.Wc : wtb.Vc, rq9Var.D);
        Paint paint = this.l0;
        paint.setColor(v0);
        int M = this.c0 + (pl.M(8.0f) << 1);
        int i = this.f0;
        Rect rect = this.b;
        if (i > 0) {
            f = 0.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(-rq9Var.S, 0.0f, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, M, es7.d4, 31);
            canvas2.save();
            canvas2.translate(pl.M(0.0f) - this.g0, pl.M(8.0f));
        } else {
            f = 0.0f;
            canvas2 = canvas;
            canvas2.save();
            canvas2.translate(((rq9Var.C / 2.0f) - rect.left) - (this.b0 / 2.0f), pl.M(8.0f));
        }
        float f2 = f;
        canvas2.drawBitmap(bitmap, f2, f2, paint);
        if (i > 0) {
            canvas2.restore();
            RectF rectF = pl.P;
            float f3 = M;
            rectF.set(-rq9Var.S, f2, pl.M(12.0f) + r3, f3);
            oo3Var.r(canvas2, rectF, 0, 1.0f);
            rectF.set(r3 - pl.M(12.0f), f2, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, f3);
            oo3Var.r(canvas2, rectF, 2, 1.0f);
        }
        canvas2.restore();
    }

    @Override // np9
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int i = this.f0;
        if (i > 0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (this.k0 == 0 && (view = this.Y) != null) {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                    this.k0 = viewConfiguration.getScaledTouchSlop();
                    this.m0 = viewConfiguration.getScaledMinimumFlingVelocity();
                    this.n0 = viewConfiguration.getScaledMaximumFlingVelocity();
                }
                OverScroller overScroller = this.p0;
                if (overScroller == null && this.Y != null) {
                    overScroller = new OverScroller(this.Y.getContext());
                    this.p0 = overScroller;
                }
                if (overScroller != null && !overScroller.isFinished()) {
                    this.p0.forceFinished(true);
                }
                this.h0 = motionEvent.getX();
                this.i0 = this.g0;
                this.j0 = false;
                VelocityTracker velocityTracker2 = this.o0;
                if (velocityTracker2 == null) {
                    this.o0 = VelocityTracker.obtain();
                } else {
                    velocityTracker2.clear();
                }
                this.o0.addMovement(motionEvent);
                return true;
            }
            if (actionMasked == 2) {
                VelocityTracker velocityTracker3 = this.o0;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
                float x = motionEvent.getX() - this.h0;
                if (!this.j0 && Math.abs(x) > this.k0) {
                    this.j0 = true;
                    b0(true);
                }
                if (this.j0) {
                    int i2 = (int) (this.i0 - x);
                    int i3 = i2 >= 0 ? i2 : 0;
                    if (i3 <= i) {
                        i = i3;
                    }
                    if (i != this.g0) {
                        this.g0 = i;
                        View view2 = this.Y;
                        if (view2 != null) {
                            view2.invalidate();
                            return true;
                        }
                    }
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                boolean z = this.j0;
                this.j0 = false;
                if (z) {
                    b0(false);
                    if (actionMasked == 1 && (velocityTracker = this.o0) != null && this.p0 != null && this.Y != null) {
                        velocityTracker.addMovement(motionEvent);
                        this.o0.computeCurrentVelocity(1000, this.n0);
                        float f = -this.o0.getXVelocity();
                        if (Math.abs(f) > this.m0) {
                            this.p0.fling(this.g0, 0, (int) f, 0, 0, this.f0, 0, 0);
                            this.Y.postOnAnimation(this.q0);
                        }
                    }
                }
                VelocityTracker velocityTracker4 = this.o0;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.o0 = null;
                }
                if (z || actionMasked == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // np9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        TL_iv.pageBlockMath pageblockmath = this.Z;
        if (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) {
            return;
        }
        spannableStringBuilder.append((CharSequence) pageblockmath.source);
    }
}
