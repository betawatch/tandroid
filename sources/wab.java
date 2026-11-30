// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wab extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wab(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new w41(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                abb abbVar = (abb) obj;
                if (abbVar.E <= 0.0f || abbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    abbVar.w.reset();
                    float width = getWidth() / abbVar.n.getWidth();
                    abbVar.w.postScale(width, width);
                    abbVar.r.setLocalMatrix(abbVar.w);
                    abbVar.s.setAlpha((int) (abbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), abbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                qhb qhbVar = (qhb) obj;
                qhbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = qhbVar.g0.c;
                float f2 = qhbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = qhbVar.e.getTranslationX() + (f2 - f3) + qhbVar.e.getPaddingLeft();
                float paddingTop = qhbVar.e.getPaddingTop() + qhbVar.e.getTop();
                float min = Math.min(qhbVar.e.getTranslationX() + f2 + f3 + qhbVar.e.getPaddingLeft(), qhbVar.getWidth() - qhbVar.d.getPaddingRight());
                float bottom = qhbVar.e.getBottom();
                float e = qhbVar.U.e(false, qhbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    pqb.F4.setBounds(i, (int) paddingTop, gl.M(32.0f) + i, (int) bottom);
                    pqb.F4.setAlpha((int) (e * 255.0f));
                    pqb.F4.draw(canvas);
                }
                float e2 = qhbVar.V.e(false, qhbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    pqb.E4.setBounds(i2 - gl.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    pqb.E4.setAlpha((int) (e2 * 255.0f));
                    pqb.E4.draw(canvas);
                }
                canvas.restore();
                if (qhbVar.S.c < 1.0f) {
                    canvas.restore();
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((abb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((w41) this.b).a(0.03f);
                canvas.save();
                canvas.scale(a, a, getWidth() / 2.0f, getHeight() / 2.0f);
                super.draw(canvas);
                canvas.restore();
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        vl5 vl5Var;
        vl5 vl5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                ftb ftbVar = (ftb) obj;
                aVar = ((e) ftbVar).actionBar;
                if (view == aVar) {
                    vl5Var = ((e) ftbVar).parentLayout;
                    if (vl5Var != null) {
                        vl5Var2 = ((e) ftbVar).parentLayout;
                        aVar2 = ((e) ftbVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) ftbVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) vl5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                k2c k2cVar = (k2c) obj;
                if (view == k2cVar.b1 && k2cVar.isInPreviewMode()) {
                    ((ActionBarLayout) k2cVar.getParentLayout()).n(canvas, (int) (k2cVar.X * 255.0f), (int) (k2cVar.b1.getY() + k2cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((utc) obj).a || view.getTag() == utc.o0) {
                    return super.drawChild(canvas, view, j);
                }
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 7:
                adc adcVar = (adc) this.b;
                int translationY = (int) ((adcVar.q1 - adcVar.t0) - getTranslationY());
                Drawable drawable = adcVar.l1;
                drawable.setBounds(0, translationY, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                adc adcVar = (adc) obj;
                if (motionEvent.getAction() != 0 || adcVar.q1 == 0 || motionEvent.getY() >= adcVar.q1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                adcVar.dismiss();
                return true;
            case 8:
                return ((utc) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                qhb qhbVar = (qhb) obj;
                setPadding(qhbVar.n, qhbVar.h == 0 ? gl.M(8.0f) : gl.M(6.66f), qhbVar.n, qhbVar.h == 0 ? gl.M(6.66f) : gl.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                ftb ftbVar = (ftb) obj;
                aVar = ((e) ftbVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) ftbVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) ftbVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) ftbVar.p0.getLayoutParams()).topMargin = measuredHeight;
                ftbVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(ftbVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((gac) obj).M.getLayoutParams()).topMargin = gl.M(16.0f) + gl.m;
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((adc) this.b).J && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        switch (this.a) {
            case 9:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((hxc) this.b).i0(true);
                    break;
                }
                break;
            default:
                super.onWindowFocusChanged(z);
                break;
        }
    }

    @Override // android.view.View
    public final void setPressed(boolean z) {
        switch (this.a) {
            case 5:
                super.setPressed(z);
                ((w41) this.b).c(z);
                break;
            default:
                super.setPressed(z);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                jeb jebVar = (jeb) obj;
                if (getTranslationY() != f && jebVar.d1 != null) {
                    super.setTranslationY(f);
                    jebVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((adc) obj).F0();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 2:
                qhb qhbVar = (qhb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (qhbVar.e != null) {
                        for (int i2 = 0; i2 < qhbVar.e.getChildCount(); i2++) {
                            nhb nhbVar = qhbVar.e;
                            if (z2) {
                                phb phbVar = (phb) nhbVar.getChildAt(i2);
                                Drawable drawable = phbVar.b;
                                if (drawable instanceof vl) {
                                    ((vl) drawable).b(phbVar);
                                }
                                phbVar.c = true;
                            } else {
                                phb phbVar2 = (phb) nhbVar.getChildAt(i2);
                                Drawable drawable2 = phbVar2.b;
                                if (drawable2 instanceof vl) {
                                    ((vl) drawable2).o(phbVar2);
                                }
                                phbVar2.c = false;
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wab(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
