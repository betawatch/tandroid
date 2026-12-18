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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ylb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ylb(Activity activity) {
        super(activity);
        this.a = (byte) 6;
        this.b = new v61(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                iqb iqbVar = (iqb) obj;
                if (iqbVar.H <= 0.0f || iqbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    iqbVar.w.reset();
                    float width = getWidth() / iqbVar.n.getWidth();
                    iqbVar.w.postScale(width, width);
                    iqbVar.r.setLocalMatrix(iqbVar.w);
                    iqbVar.s.setAlpha((int) (iqbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), iqbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 2:
            default:
                super.dispatchDraw(canvas);
                break;
            case 3:
                gxb gxbVar = (gxb) obj;
                gxbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = gxbVar.j0.c;
                float f2 = gxbVar.i0.c;
                float f3 = f / 2.0f;
                float translationX = gxbVar.e.getTranslationX() + (f2 - f3) + gxbVar.e.getPaddingLeft();
                float paddingTop = gxbVar.e.getPaddingTop() + gxbVar.e.getTop();
                float min = Math.min(gxbVar.e.getTranslationX() + f2 + f3 + gxbVar.e.getPaddingLeft(), gxbVar.getWidth() - gxbVar.d.getPaddingRight());
                float bottom = gxbVar.e.getBottom();
                float e = gxbVar.a0.e(false, gxbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    j6c.z4.setBounds(i, (int) paddingTop, cm.M(32.0f) + i, (int) bottom);
                    j6c.z4.setAlpha((int) (e * 255.0f));
                    j6c.z4.draw(canvas);
                }
                float e2 = gxbVar.b0.e(false, gxbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    j6c.y4.setBounds(i2 - cm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    j6c.y4.setAlpha((int) (e2 * 255.0f));
                    j6c.y4.draw(canvas);
                }
                canvas.restore();
                if (gxbVar.V.c < 1.0f) {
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
            case 1:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((iqb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 6:
                float a = ((v61) this.b).a(0.03f);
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
        aw5 aw5Var;
        aw5 aw5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 4:
                boolean drawChild = super.drawChild(canvas, view, j);
                f9c f9cVar = (f9c) obj;
                aVar = ((e) f9cVar).actionBar;
                if (view == aVar) {
                    aw5Var = ((e) f9cVar).parentLayout;
                    if (aw5Var != null) {
                        aw5Var2 = ((e) f9cVar).parentLayout;
                        aVar2 = ((e) f9cVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) f9cVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) aw5Var2).n(canvas, v18.d4, i);
                    }
                }
                return drawChild;
            case 5:
                lic licVar = (lic) obj;
                if (view == licVar.e1 && licVar.isInPreviewMode()) {
                    ((ActionBarLayout) licVar.getParentLayout()).n(canvas, (int) (licVar.a0 * 255.0f), (int) (licVar.e1.getY() + licVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 9:
                if (!((bcd) obj).a || view.getTag() == bcd.r0) {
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
            case 8:
                ltc ltcVar = (ltc) this.b;
                int translationY = (int) ((ltcVar.p1 - ltcVar.u0) - getTranslationY());
                Drawable drawable = ltcVar.k1;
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
            case 8:
                ltc ltcVar = (ltc) obj;
                if (motionEvent.getAction() != 0 || ltcVar.p1 == 0 || motionEvent.getY() >= ltcVar.p1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                ltcVar.dismiss();
                return true;
            case 9:
                return ((bcd) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        u16 u16Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                gxb gxbVar = (gxb) obj;
                setPadding(gxbVar.n, gxbVar.h == 0 ? cm.M(8.0f) : cm.M(6.66f), gxbVar.n, gxbVar.h == 0 ? cm.M(6.66f) : cm.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 4:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                f9c f9cVar = (f9c) obj;
                aVar = ((e) f9cVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) f9cVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) f9cVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) f9cVar.s0.getLayoutParams()).topMargin = measuredHeight;
                f9cVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(f9cVar.u0, i, 0, i2, 0);
                break;
            case 5:
            case 6:
            default:
                super.onMeasure(i, i2);
                break;
            case 7:
                mqc mqcVar = (mqc) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mqcVar.b.getLayoutParams();
                int M = cm.M(16.0f);
                u16Var = ((e) mqcVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + u16Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                return !((ltc) this.b).L && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        switch (this.a) {
            case 10:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((nfd) this.b).r0(true);
                    break;
                }
                break;
            default:
                super.onWindowFocusChanged(z);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!((lmb) this.b).Z1) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // android.view.View
    public final void setPressed(boolean z) {
        switch (this.a) {
            case 6:
                super.setPressed(z);
                ((v61) this.b).c(z);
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
            case 2:
                qtb qtbVar = (qtb) obj;
                if (getTranslationY() != f && qtbVar.g1 != null) {
                    super.setTranslationY(f);
                    qtbVar.g1.y();
                    break;
                }
                break;
            case 8:
                super.setTranslationY(f);
                ((ltc) obj).y0();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                gxb gxbVar = (gxb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (gxbVar.e != null) {
                        for (int i2 = 0; i2 < gxbVar.e.getChildCount(); i2++) {
                            dxb dxbVar = gxbVar.e;
                            if (z2) {
                                fxb fxbVar = (fxb) dxbVar.getChildAt(i2);
                                Drawable drawable = fxbVar.b;
                                if (drawable instanceof rm) {
                                    ((rm) drawable).b(fxbVar);
                                }
                                fxbVar.c = true;
                            } else {
                                fxb fxbVar2 = (fxb) dxbVar.getChildAt(i2);
                                Drawable drawable2 = fxbVar2.b;
                                if (drawable2 instanceof rm) {
                                    ((rm) drawable2).o(fxbVar2);
                                }
                                fxbVar2.c = false;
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
    public /* synthetic */ ylb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
