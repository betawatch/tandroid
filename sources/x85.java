// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x85 extends zr7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final /* synthetic */ y85 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x85(y85 y85Var, Activity activity) {
        super(activity);
        this.m0 = y85Var;
        new Paint(1);
        this.k0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = nm.B(i) >= 0.721f;
        Boolean bool = this.l0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.m0.fragmentView;
            this.l0 = Boolean.valueOf(z);
            nm.r3(view, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        wie wieVar;
        jr5 jr5Var;
        a aVar2;
        y85 y85Var = this.m0;
        Paint paint = y85Var.O;
        ys0 ys0Var = y85Var.H;
        if (!y85Var.f) {
            boolean z = y85Var.h;
            float f = y85Var.n;
            if (z) {
                float f2 = f + 0.016f;
                y85Var.n = f2;
                if (f2 > 3.0f) {
                    y85Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                y85Var.n = f3;
                if (f3 < 1.0f) {
                    y85Var.h = true;
                }
            }
        }
        y85Var.r = (y85Var.c.getLayoutManager() != null ? y85Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(y85Var.y0() + r3.getBottom());
        FrameLayout x0 = y85Var.x0();
        int M = nm.M(16.0f) + x0.getBottom();
        float f4 = 1.0f - ((y85Var.r - M) / (y85Var.N - M));
        y85Var.w = f4;
        y85Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = nm.M(16.0f) + x0.getBottom();
        int i = y85Var.r;
        if (i < M2) {
            y85Var.r = M2;
            i = M2;
        }
        float f5 = y85Var.y;
        y85Var.y = 0.0f;
        if (i < nm.M(30.0f) + M2) {
            y85Var.y = ((nm.M(30.0f) + M2) - y85Var.r) / nm.M(30.0f);
        }
        if (y85Var.L) {
            y85Var.y = 1.0f;
            y85Var.w = 1.0f;
        }
        if (f5 != y85Var.y) {
            y85Var.c.invalidate();
        }
        y85Var.B0(y85Var.w);
        int measuredHeight = x0.getMeasuredHeight();
        int i2 = y85Var.r;
        int measuredHeight2 = ys0Var.getMeasuredHeight();
        kd6 kd6Var = (kd6) ys0Var.c;
        FrameLayout frameLayout = (FrameLayout) ys0Var.e;
        TextView textView = (TextView) ys0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) ys0Var.d;
        float max = Math.max((((((measuredHeight - y85Var.M) - textView.getMeasuredHeight()) / 2.0f) + y85Var.M) - ys0Var.getTop()) - textView.getTop(), nm.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - y85Var.M)));
        ys0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + nm.M(16.0f) + nm.M(16.0f));
        float f6 = y85Var.w;
        float z2 = rh4.z(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(z2);
        frameLayout2.setScaleY(z2);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        kd6Var.setAlpha(f7);
        if (y85Var.H0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            kd6Var.setVisibility(i3);
        }
        y85Var.e.setAlpha(1.0f - y85Var.w);
        y85Var.e.setTranslationY((frameLayout2.getY() + ys0Var.getY()) - nm.M(30.0f));
        float M3 = nm.M(72.0f) - textView.getLeft();
        float f8 = y85Var.w;
        textView.setTranslationX(y85Var.H0() ? 0.0f : (1.0f - h63.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!y85Var.f) {
            invalidate();
        }
        y85Var.a.d(0, (-getMeasuredWidth()) * 0.1f * y85Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (y85Var.Q) {
            int themedColor = y85Var.getThemedColor(aje.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), y85Var.a.f);
        }
        int f9 = ro2.f(f7, y85Var.getThemedColor(aje.d5), y85Var.getThemedColor(y85Var.Q ? aje.A6 : aje.Ck));
        aVar = ((e) y85Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) y85Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        y85Var.A0(paint.getAlpha() > 0);
        int i4 = aje.Bk;
        wieVar = ((e) y85Var).resourceProvider;
        setLightStatusBar(aje.s(aje.u0(i4, wieVar), paint.getColor()));
        if (!y85Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), x0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !y85Var.v0()) {
            return;
        }
        jr5Var = ((e) y85Var).parentLayout;
        ((ActionBarLayout) jr5Var).o(canvas, yv7.d4, x0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        y85 y85Var = this.m0;
        if (y85Var.H0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) y85Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) y85Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = nm.P;
                    if (wff.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        this.j0 = true;
                    }
                }
                if (this.j0) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        return dispatchTouchEvent;
                    }
                    this.j0 = false;
                    return dispatchTouchEvent;
                }
            }
        }
        ys0 ys0Var = y85Var.H;
        float x = ys0Var.getX();
        FrameLayout frameLayout = (FrameLayout) ys0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) ys0Var.d;
        kd6 kd6Var = (kd6) ys0Var.c;
        float x2 = kd6Var.getX() + x;
        float y = kd6Var.getY() + ys0Var.getY();
        RectF rectF2 = nm.P;
        rectF2.set(x2, y, kd6Var.getMeasuredWidth() + x2, kd6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.h0) || y85Var.c.M1 || (layout = kd6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && y85Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.h0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.h0 = false;
                    }
                    kd6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + ys0Var.getX();
        float y2 = frameLayout2.getY() + ys0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !y85Var.c.M1 && isClickable && y85Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.g0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.g0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + ys0Var.getX();
        float y3 = frameLayout.getY() + ys0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !y85Var.c.M1 && y85Var.y < f) {
            motionEvent.offsetLocation(-x4, -y3);
            if (motionEvent.getAction() == 0) {
                this.i0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.i0 = false;
            }
            frameLayout.dispatchTouchEvent(motionEvent);
            if (this.i0) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y85 y85Var = this.m0;
        if (view != y85Var.z0() || y85Var.H0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, y85Var.x0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // zr7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        jr5 jr5Var;
        int i3;
        int i4;
        tb6 tb6Var;
        jr5 jr5Var2;
        y85 y85Var = this.m0;
        ys0 ys0Var = y85Var.H;
        y85Var.L = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        jr5Var = ((e) y85Var).parentLayout;
        if (jr5Var != null) {
            jr5Var2 = ((e) y85Var).parentLayout;
            if (((ActionBarLayout) jr5Var2).W0) {
                i3 = 0;
                y85Var.M = i3;
                ys0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = y85Var.e.getLayoutParams();
                i4 = y85Var.I;
                if (i4 <= 0) {
                    i4 = ys0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                tb6Var = y85Var.J;
                if (tb6Var instanceof mi4) {
                    mi4 mi4Var = (mi4) tb6Var;
                    mi4Var.M = y85Var.x0().getMeasuredHeight();
                    mi4Var.o1();
                    ((mi4) y85Var.J).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    y85Var.E0();
                    return;
                }
                return;
            }
        }
        i3 = nm.m;
        y85Var.M = i3;
        ys0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = y85Var.e.getLayoutParams();
        i4 = y85Var.I;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        tb6Var = y85Var.J;
        if (tb6Var instanceof mi4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
