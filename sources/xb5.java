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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xb5 extends xx7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final /* synthetic */ yb5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb5(yb5 yb5Var, Activity activity) {
        super(activity);
        this.m0 = yb5Var;
        new Paint(1);
        this.k0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = cm.B(i) >= 0.721f;
        Boolean bool = this.l0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.m0.fragmentView;
            this.l0 = Boolean.valueOf(z);
            cm.p3(view, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        f6c f6cVar;
        aw5 aw5Var;
        a aVar2;
        yb5 yb5Var = this.m0;
        Paint paint = yb5Var.O;
        at0 at0Var = yb5Var.H;
        if (!yb5Var.f) {
            boolean z = yb5Var.h;
            float f = yb5Var.n;
            if (z) {
                float f2 = f + 0.016f;
                yb5Var.n = f2;
                if (f2 > 3.0f) {
                    yb5Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                yb5Var.n = f3;
                if (f3 < 1.0f) {
                    yb5Var.h = true;
                }
            }
        }
        yb5Var.r = (yb5Var.c.getLayoutManager() != null ? yb5Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(yb5Var.x0() + r3.getBottom());
        FrameLayout w0 = yb5Var.w0();
        int M = cm.M(16.0f) + w0.getBottom();
        float f4 = 1.0f - ((yb5Var.r - M) / (yb5Var.N - M));
        yb5Var.w = f4;
        yb5Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = cm.M(16.0f) + w0.getBottom();
        int i = yb5Var.r;
        if (i < M2) {
            yb5Var.r = M2;
            i = M2;
        }
        float f5 = yb5Var.y;
        yb5Var.y = 0.0f;
        if (i < cm.M(30.0f) + M2) {
            yb5Var.y = ((cm.M(30.0f) + M2) - yb5Var.r) / cm.M(30.0f);
        }
        if (yb5Var.L) {
            yb5Var.y = 1.0f;
            yb5Var.w = 1.0f;
        }
        if (f5 != yb5Var.y) {
            yb5Var.c.invalidate();
        }
        yb5Var.B0(yb5Var.w);
        int measuredHeight = w0.getMeasuredHeight();
        int i2 = yb5Var.r;
        int measuredHeight2 = at0Var.getMeasuredHeight();
        mi6 mi6Var = (mi6) at0Var.c;
        FrameLayout frameLayout = (FrameLayout) at0Var.e;
        TextView textView = (TextView) at0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) at0Var.d;
        float max = Math.max((((((measuredHeight - yb5Var.M) - textView.getMeasuredHeight()) / 2.0f) + yb5Var.M) - at0Var.getTop()) - textView.getTop(), cm.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - yb5Var.M)));
        at0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + cm.M(16.0f) + cm.M(16.0f));
        float f6 = yb5Var.w;
        float z2 = nk4.z(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(z2);
        frameLayout2.setScaleY(z2);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        mi6Var.setAlpha(f7);
        if (yb5Var.H0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            mi6Var.setVisibility(i3);
        }
        yb5Var.e.setAlpha(1.0f - yb5Var.w);
        yb5Var.e.setTranslationY((frameLayout2.getY() + at0Var.getY()) - cm.M(30.0f));
        float M3 = cm.M(72.0f) - textView.getLeft();
        float f8 = yb5Var.w;
        textView.setTranslationX(yb5Var.H0() ? 0.0f : (1.0f - i83.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!yb5Var.f) {
            invalidate();
        }
        yb5Var.a.d(0, (-getMeasuredWidth()) * 0.1f * yb5Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (yb5Var.Q) {
            int themedColor = yb5Var.getThemedColor(j6c.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yb5Var.a.f);
        }
        int f9 = lq2.f(f7, yb5Var.getThemedColor(j6c.d5), yb5Var.getThemedColor(yb5Var.Q ? j6c.A6 : j6c.Ck));
        aVar = ((e) yb5Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) yb5Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        yb5Var.A0(paint.getAlpha() > 0);
        int i4 = j6c.Bk;
        f6cVar = ((e) yb5Var).resourceProvider;
        setLightStatusBar(j6c.s(j6c.u0(i4, f6cVar), paint.getColor()));
        if (!yb5Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), w0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !yb5Var.u0()) {
            return;
        }
        aw5Var = ((e) yb5Var).parentLayout;
        ((ActionBarLayout) aw5Var).n(canvas, v18.d4, w0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        yb5 yb5Var = this.m0;
        if (yb5Var.H0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) yb5Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) yb5Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = cm.P;
                    if (s3d.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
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
        at0 at0Var = yb5Var.H;
        float x = at0Var.getX();
        FrameLayout frameLayout = (FrameLayout) at0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) at0Var.d;
        mi6 mi6Var = (mi6) at0Var.c;
        float x2 = mi6Var.getX() + x;
        float y = mi6Var.getY() + at0Var.getY();
        RectF rectF2 = cm.P;
        rectF2.set(x2, y, mi6Var.getMeasuredWidth() + x2, mi6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.h0) || yb5Var.c.M1 || (layout = mi6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && yb5Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.h0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.h0 = false;
                    }
                    mi6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + at0Var.getX();
        float y2 = frameLayout2.getY() + at0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !yb5Var.c.M1 && isClickable && yb5Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.g0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.g0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + at0Var.getX();
        float y3 = frameLayout.getY() + at0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !yb5Var.c.M1 && yb5Var.y < f) {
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
        yb5 yb5Var = this.m0;
        if (view != yb5Var.y0() || yb5Var.H0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, yb5Var.w0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // xx7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        aw5 aw5Var;
        int i3;
        int i4;
        ug6 ug6Var;
        aw5 aw5Var2;
        yb5 yb5Var = this.m0;
        at0 at0Var = yb5Var.H;
        yb5Var.L = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        aw5Var = ((e) yb5Var).parentLayout;
        if (aw5Var != null) {
            aw5Var2 = ((e) yb5Var).parentLayout;
            if (((ActionBarLayout) aw5Var2).W0) {
                i3 = 0;
                yb5Var.M = i3;
                at0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = yb5Var.e.getLayoutParams();
                i4 = yb5Var.I;
                if (i4 <= 0) {
                    i4 = at0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                ug6Var = yb5Var.J;
                if (ug6Var instanceof il4) {
                    il4 il4Var = (il4) ug6Var;
                    il4Var.M = yb5Var.w0().getMeasuredHeight();
                    il4Var.o1();
                    ((il4) yb5Var.J).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    yb5Var.E0();
                    return;
                }
                return;
            }
        }
        i3 = cm.m;
        yb5Var.M = i3;
        at0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = yb5Var.e.getLayoutParams();
        i4 = yb5Var.I;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        ug6Var = yb5Var.J;
        if (ug6Var instanceof il4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
