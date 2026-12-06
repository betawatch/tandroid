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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zfb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zfb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new z51(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dgb dgbVar = (dgb) obj;
                if (dgbVar.E <= 0.0f || dgbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    dgbVar.w.reset();
                    float width = getWidth() / dgbVar.n.getWidth();
                    dgbVar.w.postScale(width, width);
                    dgbVar.r.setLocalMatrix(dgbVar.w);
                    dgbVar.s.setAlpha((int) (dgbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), dgbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                rmb rmbVar = (rmb) obj;
                rmbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = rmbVar.g0.c;
                float f2 = rmbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = rmbVar.e.getTranslationX() + (f2 - f3) + rmbVar.e.getPaddingLeft();
                float paddingTop = rmbVar.e.getPaddingTop() + rmbVar.e.getTop();
                float min = Math.min(rmbVar.e.getTranslationX() + f2 + f3 + rmbVar.e.getPaddingLeft(), rmbVar.getWidth() - rmbVar.d.getPaddingRight());
                float bottom = rmbVar.e.getBottom();
                float e = rmbVar.U.e(false, rmbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    svb.F4.setBounds(i, (int) paddingTop, ul.M(32.0f) + i, (int) bottom);
                    svb.F4.setAlpha((int) (e * 255.0f));
                    svb.F4.draw(canvas);
                }
                float e2 = rmbVar.V.e(false, rmbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    svb.E4.setBounds(i2 - ul.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    svb.E4.setAlpha((int) (e2 * 255.0f));
                    svb.E4.draw(canvas);
                }
                canvas.restore();
                if (rmbVar.S.c < 1.0f) {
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
                ((dgb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((z51) this.b).a(0.03f);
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
        fp5 fp5Var;
        fp5 fp5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                jyb jybVar = (jyb) obj;
                aVar = ((e) jybVar).actionBar;
                if (view == aVar) {
                    fp5Var = ((e) jybVar).parentLayout;
                    if (fp5Var != null) {
                        fp5Var2 = ((e) jybVar).parentLayout;
                        aVar2 = ((e) jybVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) jybVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) fp5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                l7c l7cVar = (l7c) obj;
                if (view == l7cVar.b1 && l7cVar.isInPreviewMode()) {
                    ((ActionBarLayout) l7cVar.getParentLayout()).n(canvas, (int) (l7cVar.X * 255.0f), (int) (l7cVar.b1.getY() + l7cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((dzc) obj).a || view.getTag() == dzc.o0) {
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
                fic ficVar = (fic) this.b;
                int translationY = (int) ((ficVar.m1 - ficVar.r0) - getTranslationY());
                Drawable drawable = ficVar.h1;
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
                fic ficVar = (fic) obj;
                if (motionEvent.getAction() != 0 || ficVar.m1 == 0 || motionEvent.getY() >= ficVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                ficVar.dismiss();
                return true;
            case 8:
                return ((dzc) obj).a || super.onInterceptTouchEvent(motionEvent);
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
                rmb rmbVar = (rmb) obj;
                setPadding(rmbVar.n, rmbVar.h == 0 ? ul.M(8.0f) : ul.M(6.66f), rmbVar.n, rmbVar.h == 0 ? ul.M(6.66f) : ul.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                jyb jybVar = (jyb) obj;
                aVar = ((e) jybVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) jybVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) jybVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) jybVar.p0.getLayoutParams()).topMargin = measuredHeight;
                jybVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(jybVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((lfc) obj).M.getLayoutParams()).topMargin = ul.M(16.0f) + ul.m;
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((fic) this.b).I && super.onTouchEvent(motionEvent);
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
                    ((m2d) this.b).k0(true);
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
                ((z51) this.b).c(z);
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
                kjb kjbVar = (kjb) obj;
                if (getTranslationY() != f && kjbVar.d1 != null) {
                    super.setTranslationY(f);
                    kjbVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((fic) obj).z0();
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
                rmb rmbVar = (rmb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (rmbVar.e != null) {
                        for (int i2 = 0; i2 < rmbVar.e.getChildCount(); i2++) {
                            omb ombVar = rmbVar.e;
                            if (z2) {
                                qmb qmbVar = (qmb) ombVar.getChildAt(i2);
                                Drawable drawable = qmbVar.b;
                                if (drawable instanceof jm) {
                                    ((jm) drawable).b(qmbVar);
                                }
                                qmbVar.c = true;
                            } else {
                                qmb qmbVar2 = (qmb) ombVar.getChildAt(i2);
                                Drawable drawable2 = qmbVar2.b;
                                if (drawable2 instanceof jm) {
                                    ((jm) drawable2).o(qmbVar2);
                                }
                                qmbVar2.c = false;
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
    public /* synthetic */ zfb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
