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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y85 extends et7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final /* synthetic */ z85 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y85(z85 z85Var, Activity activity) {
        super(activity);
        this.m0 = z85Var;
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
        ule uleVar;
        lr5 lr5Var;
        a aVar2;
        z85 z85Var = this.m0;
        Paint paint = z85Var.O;
        ys0 ys0Var = z85Var.H;
        if (!z85Var.f) {
            boolean z = z85Var.h;
            float f = z85Var.n;
            if (z) {
                float f2 = f + 0.016f;
                z85Var.n = f2;
                if (f2 > 3.0f) {
                    z85Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                z85Var.n = f3;
                if (f3 < 1.0f) {
                    z85Var.h = true;
                }
            }
        }
        z85Var.r = (z85Var.c.getLayoutManager() != null ? z85Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(z85Var.y0() + r3.getBottom());
        FrameLayout x0 = z85Var.x0();
        int M = nm.M(16.0f) + x0.getBottom();
        float f4 = 1.0f - ((z85Var.r - M) / (z85Var.N - M));
        z85Var.w = f4;
        z85Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = nm.M(16.0f) + x0.getBottom();
        int i = z85Var.r;
        if (i < M2) {
            z85Var.r = M2;
            i = M2;
        }
        float f5 = z85Var.y;
        z85Var.y = 0.0f;
        if (i < nm.M(30.0f) + M2) {
            z85Var.y = ((nm.M(30.0f) + M2) - z85Var.r) / nm.M(30.0f);
        }
        if (z85Var.L) {
            z85Var.y = 1.0f;
            z85Var.w = 1.0f;
        }
        if (f5 != z85Var.y) {
            z85Var.c.invalidate();
        }
        z85Var.B0(z85Var.w);
        int measuredHeight = x0.getMeasuredHeight();
        int i2 = z85Var.r;
        int measuredHeight2 = ys0Var.getMeasuredHeight();
        od6 od6Var = (od6) ys0Var.c;
        FrameLayout frameLayout = (FrameLayout) ys0Var.e;
        TextView textView = (TextView) ys0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) ys0Var.d;
        float max = Math.max((((((measuredHeight - z85Var.M) - textView.getMeasuredHeight()) / 2.0f) + z85Var.M) - ys0Var.getTop()) - textView.getTop(), nm.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - z85Var.M)));
        ys0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + nm.M(16.0f) + nm.M(16.0f));
        float f6 = z85Var.w;
        float z2 = sh4.z(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(z2);
        frameLayout2.setScaleY(z2);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        od6Var.setAlpha(f7);
        if (z85Var.H0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            od6Var.setVisibility(i3);
        }
        z85Var.e.setAlpha(1.0f - z85Var.w);
        z85Var.e.setTranslationY((frameLayout2.getY() + ys0Var.getY()) - nm.M(30.0f));
        float M3 = nm.M(72.0f) - textView.getLeft();
        float f8 = z85Var.w;
        textView.setTranslationX(z85Var.H0() ? 0.0f : (1.0f - i63.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!z85Var.f) {
            invalidate();
        }
        z85Var.a.d(0, (-getMeasuredWidth()) * 0.1f * z85Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (z85Var.Q) {
            int themedColor = z85Var.getThemedColor(yle.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), z85Var.a.f);
        }
        int f9 = so2.f(f7, z85Var.getThemedColor(yle.d5), z85Var.getThemedColor(z85Var.Q ? yle.A6 : yle.Ck));
        aVar = ((e) z85Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) z85Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        z85Var.A0(paint.getAlpha() > 0);
        int i4 = yle.Bk;
        uleVar = ((e) z85Var).resourceProvider;
        setLightStatusBar(yle.s(yle.u0(i4, uleVar), paint.getColor()));
        if (!z85Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), x0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !z85Var.v0()) {
            return;
        }
        lr5Var = ((e) z85Var).parentLayout;
        ((ActionBarLayout) lr5Var).o(canvas, ex7.d4, x0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        z85 z85Var = this.m0;
        if (z85Var.H0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) z85Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) z85Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = nm.P;
                    if (tjf.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
        ys0 ys0Var = z85Var.H;
        float x = ys0Var.getX();
        FrameLayout frameLayout = (FrameLayout) ys0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) ys0Var.d;
        od6 od6Var = (od6) ys0Var.c;
        float x2 = od6Var.getX() + x;
        float y = od6Var.getY() + ys0Var.getY();
        RectF rectF2 = nm.P;
        rectF2.set(x2, y, od6Var.getMeasuredWidth() + x2, od6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.h0) || z85Var.c.M1 || (layout = od6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && z85Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.h0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.h0 = false;
                    }
                    od6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + ys0Var.getX();
        float y2 = frameLayout2.getY() + ys0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !z85Var.c.M1 && isClickable && z85Var.y < f) {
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
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !z85Var.c.M1 && z85Var.y < f) {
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
        z85 z85Var = this.m0;
        if (view != z85Var.z0() || z85Var.H0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, z85Var.x0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // et7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        lr5 lr5Var;
        int i3;
        int i4;
        xb6 xb6Var;
        lr5 lr5Var2;
        z85 z85Var = this.m0;
        ys0 ys0Var = z85Var.H;
        z85Var.L = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        lr5Var = ((e) z85Var).parentLayout;
        if (lr5Var != null) {
            lr5Var2 = ((e) z85Var).parentLayout;
            if (((ActionBarLayout) lr5Var2).W0) {
                i3 = 0;
                z85Var.M = i3;
                ys0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = z85Var.e.getLayoutParams();
                i4 = z85Var.I;
                if (i4 <= 0) {
                    i4 = ys0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                xb6Var = z85Var.J;
                if (xb6Var instanceof ni4) {
                    ni4 ni4Var = (ni4) xb6Var;
                    ni4Var.M = z85Var.x0().getMeasuredHeight();
                    ni4Var.o1();
                    ((ni4) z85Var.J).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    z85Var.E0();
                    return;
                }
                return;
            }
        }
        i3 = nm.m;
        z85Var.M = i3;
        ys0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = z85Var.e.getLayoutParams();
        i4 = z85Var.I;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        xb6Var = z85Var.J;
        if (xb6Var instanceof ni4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
