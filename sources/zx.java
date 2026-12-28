// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zx extends zua implements vz0 {
    public final Paint a0;
    public final Paint b0;
    public final Paint c0;
    public final Paint d0;
    public final sn e0;
    public boolean f0;
    private final Path g0;
    public final RectF h0;
    public final RectF i0;
    private Path j0;
    public boolean k0;
    public final /* synthetic */ ay l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx(ay ayVar, Context context) {
        super(context, null);
        this.l0 = ayVar;
        this.a0 = new Paint(1);
        this.b0 = new Paint(1);
        this.c0 = new Paint(1);
        this.d0 = new Paint(1);
        new Paint(1);
        this.e0 = new sn(this, 0L, 420L, h63.h);
        this.g0 = new Path();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v3 */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int i;
        float f;
        ay ayVar = this.l0;
        l lVar = ayVar.O;
        if (this.f0) {
            return;
        }
        float min = Math.min(ayVar.x, 1.0f - ayVar.y);
        Paint paint = this.a0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - ayVar.M) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int y = ayVar.y() - nm.M(20.0f);
        boolean z2 = y < a.getCurrentActionBarHeight() + nm.m && min > 0.95f;
        if (ayVar.J != z2) {
            ayVar.J = z2;
            ayVar.u();
        }
        float e = this.e0.e(z2);
        if (ayVar.K != (e >= 0.999f)) {
            ayVar.K = e >= 0.999f;
            ayVar.r();
        }
        int Y1 = nm.Y1(Utilities.l(e), y, 0);
        float max = Math.max(1.0f - ayVar.x, ayVar.y) * ayVar.x();
        canvas.save();
        canvas.translate(getWidth() * ayVar.M, max);
        float f2 = Y1;
        float width = getWidth();
        float M = nm.M(16.0f) + getHeight();
        RectF rectF = this.h0;
        rectF.set(0.0f, f2, width, M);
        float f3 = 1.0f - e;
        float M2 = nm.M(24.0f) * f3;
        if (e < 1.0f) {
            Paint paint2 = this.b0;
            paint2.setColor(0);
            i = 0;
            z = z2;
            f = 0.0f;
            paint2.setShadowLayer(nm.M(18.0f), 0.0f, -nm.M(3.0f), aje.q1(min * 0.26f, -16777216));
            canvas.drawRoundRect(rectF, M2, M2, paint2);
        } else {
            z = z2;
            i = 0;
            f = 0.0f;
        }
        if (M2 <= f) {
            canvas.clipRect(rectF);
        } else {
            this.g0.rewind();
            this.g0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
            canvas.clipPath(this.g0);
        }
        int backgroundColor = lVar.y0[1].getBackgroundColor();
        Paint paint3 = this.c0;
        paint3.setColor(backgroundColor);
        canvas.drawRect(rectF, paint3);
        paint3.setColor(lVar.y0[i].getBackgroundColor());
        RectF rectF2 = nm.P;
        rectF2.set(rectF);
        rectF2.left = lVar.y0[i].getX();
        canvas.drawRect(rectF2, paint3);
        lVar.l0.w0 = (!z || nm.M(20.0f) + y > nm.m + lVar.N0) ? i : true;
        if (e > 0.0f) {
            canvas.save();
            float Y12 = nm.Y1(e, nm.M(20.0f) + y + 1, i);
            canvas.translate(0.0f, Y12);
            lVar.l0.a(g59.v(20.0f, y, 1) - Y12, e, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!nm.n0 && (!lVar.y0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (e < 1.0f) {
            int f4 = ro2.f(e, aje.q1(0.15f, nm.B(ayVar.v()) < 0.721f ? -1 : -16777216), -16777216);
            Paint paint4 = this.d0;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width2 = getWidth() / 2.0f;
            float M3 = ((nm.M(20.0f) / 2.0f) + f2) - (nm.M(8.0f) * e);
            float Y13 = nm.Y1(e, nm.M(32.0f), nm.M(48.0f)) / 2.0f;
            rectF.set(width2 - Y13, M3 - nm.M(2.0f), width2 + Y13, M3 + nm.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            ay ayVar = this.l0;
            if (y < (ayVar.J ? 0 : ayVar.y())) {
                ayVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // vz0
    public RectF getRect() {
        ay ayVar = this.l0;
        float max = (Math.max(1.0f - ayVar.x, ayVar.y) * ayVar.x()) + (ayVar.J ? 0 : ayVar.y() - nm.M(20.0f));
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.i0;
        rectF.set(0.0f, max, width, height);
        return rectF;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.l0.A();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        boolean onNestedPreFling = super.onNestedPreFling(view, f, f2);
        ay ayVar = this.l0;
        l lVar = ayVar.O;
        if (!lVar.T0.w()) {
            if (!(lVar.y0[0].b() ? !r2.b.canScrollVertically(-1) : false) || f2 >= -1000.0f) {
                ayVar.n(false, null);
            } else {
                ayVar.a(true);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            che cheVar = lVar.T0;
            nm.r(cheVar.f0);
            cheVar.z = false;
        }
        this.k0 = true;
        return onNestedPreFling;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        ay ayVar = this.l0;
        l lVar = ayVar.O;
        if (!ayVar.L) {
            ayVar.L = i2 != 0;
        }
        if ((lVar.y0[0].b() ? !r0.b.canScrollVertically(-1) : false) && !lVar.T0.w()) {
            iArr[1] = Math.min((int) (ayVar.x() * ayVar.y), i2);
            ayVar.y = Utilities.i(ayVar.y - (i2 / ayVar.x()), 1.0f, 0.0f);
            ayVar.A();
            ayVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        che cheVar = lVar.T0;
        nm.r(cheVar.f0);
        cheVar.z = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        this.k0 = false;
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        ay ayVar = this.l0;
        ayVar.L = false;
        if (!this.k0 && !ayVar.O.T0.w()) {
            if (ayVar.y > 0.25f) {
                ayVar.a(true);
            } else {
                ayVar.n(false, null);
            }
        }
        super.onStopNestedScroll(view);
    }

    @Override // vz0
    public void setDrawingFromOverlay(boolean z) {
        if (this.f0 != z) {
            this.f0 = z;
            invalidate();
        }
    }

    @Override // vz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rectF2.set(getRect());
        nm.Z1(f, rectF2, rectF, rectF2);
        ay ayVar = this.l0;
        l lVar = ayVar.O;
        float min = Math.min(ayVar.x, 1.0f - ayVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.a0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - ayVar.M) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float Y1 = nm.Y1(f, nm.M(16.0f), nm.M(18.0f));
        int v0 = aje.v0(null, aje.X5, false);
        Paint paint2 = this.c0;
        paint2.setColor(v0);
        this.j0.rewind();
        this.j0.addRoundRect(rectF2, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.j0, paint2);
        if (getChildCount() == 1) {
            if (ayVar.J) {
                canvas.save();
                canvas.clipPath(this.j0);
                canvas.translate(0.0f, rectF2.top);
                lVar.l0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float V1 = nm.V1(1.0f, 0.99f, f);
            float f4 = V1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(V1, V1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.j0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / V1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            canvas.translate(0.0f, ((ayVar.J ? lVar.l0.getMeasuredHeight() : 0) * f3) + (-ayVar.y()) + rectF2.top);
            childAt.draw(canvas);
            canvas.restore();
        }
        return Y1;
    }
}
