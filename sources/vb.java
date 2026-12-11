// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb(LaunchActivity launchActivity, le5 le5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = le5Var;
        ru7.i(this);
        setOnClickListener(new sg3(this, launchActivity, (byte) 27));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                an0 an0Var = ((wb2) this.b).M;
                if (an0Var != null) {
                    an0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                le5 le5Var = (le5) this.b;
                if (le5Var != null && le5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                e46 e46Var = ((vj8) this.b).w0;
                if (e46Var != null) {
                    e46Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                f48 f48Var = ((fjb) this.b).o0;
                if (f48Var != null) {
                    f48Var.d(canvas);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 16:
                super.draw(canvas);
                ((ysb) this.b).e(canvas, (getMeasuredWidth() - ((ysb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 13:
                super.onAttachedToWindow();
                z25 z25Var = (z25) this.b;
                if (z25Var != null && !z25Var.i) {
                    z25Var.i = true;
                    z25Var.a();
                    fm3 fm3Var = new fm3(z25Var, (byte) 12);
                    z25Var.h = fm3Var;
                    ae6.a(fm3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                le5 le5Var = (le5) this.b;
                if (le5Var != null) {
                    le5Var.g = this;
                    int i = 0;
                    while (true) {
                        me5[] me5VarArr = le5Var.c;
                        if (i >= me5VarArr.length) {
                            break;
                        } else {
                            me5 me5Var = me5VarArr[i];
                            me5Var.i.add(this);
                            me5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onAttachedToWindow();
                ((a28) this.b).f = true;
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        int i = 0;
        switch (this.a) {
            case 13:
                super.onDetachedFromWindow();
                z25 z25Var = (z25) this.b;
                if (z25Var != null && z25Var.i) {
                    z25Var.i = false;
                    z25Var.a();
                    fm3 fm3Var = z25Var.h;
                    HashSet hashSet = ae6.n;
                    if (hashSet != null) {
                        hashSet.remove(fm3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                le5 le5Var = (le5) this.b;
                if (le5Var != null && le5Var.g != this) {
                    while (true) {
                        me5[] me5VarArr = le5Var.c;
                        if (i >= me5VarArr.length) {
                            le5Var.g = null;
                            break;
                        } else {
                            me5 me5Var = me5VarArr[i];
                            me5Var.i.remove(this);
                            me5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((a28) this.b).f = false;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                at0 at0Var = (at0) this.b;
                canvas.drawColor(at0Var.s);
                if (at0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 9:
                super.onDraw(canvas);
                wq2 wq2Var = (wq2) this.b;
                q65 q65Var = wq2Var.A1;
                float max = Math.max(wq2Var.h1.e, wq2Var.i1.e);
                q65 q65Var2 = wq2Var.z1;
                q65Var2.c(am.M(42.0f) + wq2Var.K1.b, 0);
                q65Var2.setBounds(0, 0, getWidth(), am.M(56.0f) + wq2Var.K1.b);
                int i = jwb.a7;
                q65Var2.b(jwb.r1(am.U1(1.0f, 0.8f, max), jwb.w0(i, wq2Var.H0)));
                q65Var2.draw(canvas);
                if (wq2Var.D1) {
                    max = 1.0f;
                }
                int X1 = am.X1(max, am.M(48.0f) + wq2Var.K1.d, 0);
                int X12 = am.X1(max, am.M(72.0f), 0) + wq2Var.K1.d;
                float U1 = am.U1(0.8f, am.S0(wq2Var.K1.d), max);
                q65Var.c(0, X1);
                q65Var.setBounds(0, getHeight() - X12, getWidth(), getHeight());
                q65Var.b(jwb.r1(U1, jwb.w0(i, wq2Var.H0)));
                q65Var.draw(canvas);
                break;
            case 10:
                if (((n33) this.b).Q1) {
                    canvas.drawRect(r2.s0, 0.0f, getMeasuredWidth() - r2.s0, 1.0f, jwb.j0);
                    break;
                }
                break;
            case 11:
                nm nmVar = ((xh3) this.b).n4;
                nmVar.setBounds(0, 0, getWidth(), getHeight());
                nmVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                da6 da6Var = (da6) this.b;
                if (da6Var.g2 - da6Var.f2 > 1) {
                    Paint V0 = jwb.V0("paintDivider", da6Var.H0);
                    if (V0 == null) {
                        V0 = jwb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(jwb.w0(jwb.e7, ((co7) this.b).H0));
                break;
            case 25:
                hf8 hf8Var = (hf8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, hf8Var.c.size())));
                TextPaint textPaint = hf8Var.V;
                int max2 = Math.max(am.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), am.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(jwb.x0(null, jwb.C5, false));
                Paint paint = hf8Var.X;
                paint.setColor(jwb.x0(null, jwb.h5, false));
                RectF rectF = hf8Var.W;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, am.M(12.0f), am.M(12.0f), paint);
                paint.setColor(jwb.x0(null, jwb.B5, false));
                rectF.set(am.M(2.0f) + r11, am.M(2.0f), r6 - am.M(2.0f), getMeasuredHeight() - am.M(2.0f));
                canvas.drawRoundRect(rectF, am.M(10.0f), am.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), am.M(16.2f), textPaint);
                break;
            case 26:
                vg8 vg8Var = (vg8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, vg8Var.c.size())));
                TextPaint textPaint2 = vg8Var.i0;
                int max3 = Math.max(am.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), am.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(jwb.x0(null, jwb.C5, false));
                Paint paint2 = vg8Var.k0;
                paint2.setColor(jwb.x0(null, vg8Var.v0, false));
                RectF rectF2 = vg8Var.j0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, am.M(12.0f), am.M(12.0f), paint2);
                paint2.setColor(jwb.x0(null, jwb.B5, false));
                rectF2.set(am.M(2.0f) + r3, am.M(2.0f), r9 - am.M(2.0f), getMeasuredHeight() - am.M(2.0f));
                canvas.drawRoundRect(rectF2, am.M(10.0f), am.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), am.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((ck8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                at0 at0Var = (at0) this.b;
                if (at0Var.G) {
                    at0Var.e.m(motionEvent, true);
                }
                return at0Var.G;
            default:
                return super.onHoverEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        int round;
        int i4;
        int i5 = 0;
        switch (this.a) {
            case 0:
                ec ecVar = (ec) this.b;
                if (ecVar.I) {
                    int i6 = ecVar.J;
                    aVar = ((e) ecVar).actionBar;
                    i3 = (aVar.getMeasuredHeight() + i6) - am.M(16.0f);
                } else {
                    int M = am.M(140.0f) + ecVar.J;
                    if (am.M(24.0f) + ecVar.E.getMeasuredHeight() > M) {
                        M = am.M(24.0f) + ecVar.E.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), TLObject.FLAG_30));
                break;
            case 1:
                pa6 pa6Var = ((np0) this.b).d.G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, pa6Var instanceof dh4 ? ((dh4) pa6Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                at0 at0Var = (at0) this.b;
                int height = at0Var.getHeight();
                v9d v9dVar = at0Var.e;
                q9d q9dVar = v9dVar.p;
                if (q9dVar == null || (round = q9dVar.h) <= 0) {
                    round = Math.round(v9dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 3:
                wz0 wz0Var = (wz0) this.b;
                int i7 = wz0Var.m1;
                int M2 = (i7 == 0 ? am.M(300.0f) : (int) (i7 * wz0Var.q1)) - (((wz0Var.w1 - wz0Var.x1) - wz0Var.y1) - wz0Var.z1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((n72) this.b).x.V, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((v82) ((t82) this.b).e).d1);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((r92) ((is) this.b).d).N, TLObject.FLAG_30));
                break;
            case 14:
                p65 p65Var = (p65) this.b;
                if (p65Var.I) {
                    i4 = (p65Var.q0().getMeasuredHeight() + p65Var.J) - am.M(16.0f);
                    p65Var.K = i4;
                } else {
                    int M3 = am.M(140.0f) + p65Var.J;
                    if (am.M(24.0f) + p65Var.E.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (am.M(24.0f) + p65Var.E.getMeasuredHeight()) - p65Var.M);
                    }
                    i4 = M3;
                    p65Var.K = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                p65Var.K = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((ysb) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((ysb) this.b).h()), am.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(48.0f) + ((ry5) this.b).c.e2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = am.M(48.0f);
                yy5 yy5Var = ((uy5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + yy5Var.e2 + yy5Var.k2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                a28 a28Var = (a28) this.b;
                Integer num = a28Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    a28Var.h = i5;
                } else {
                    a28Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30));
                break;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int M5 = am.M(64.0f);
                    if (am.M(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > M5) {
                        M5 = premiumPreviewFragment.V.getMeasuredHeight() + am.M(8.0f);
                    }
                    premiumPreviewFragment.Z = M5;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.Z, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                at0 at0Var = (at0) this.b;
                return at0Var.G && at0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((q91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                super.setAlpha(f);
                View view2 = ((am3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 22:
                super.setAlpha(f);
                View view3 = ((ms7) this.b).fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setBackground(Drawable drawable) {
        switch (this.a) {
            case 13:
                if (((z25) this.b) != null) {
                    if (isAttachedToWindow()) {
                        z25 z25Var = (z25) this.b;
                        if (z25Var.i) {
                            z25Var.i = false;
                            z25Var.a();
                            fm3 fm3Var = z25Var.h;
                            HashSet hashSet = ae6.n;
                            if (hashSet != null) {
                                hashSet.remove(fm3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof z25) {
                    this.b = (z25) drawable;
                    if (isAttachedToWindow()) {
                        z25 z25Var2 = (z25) this.b;
                        if (!z25Var2.i) {
                            z25Var2.i = true;
                            z25Var2.a();
                            fm3 fm3Var2 = new fm3(z25Var2, (byte) 12);
                            z25Var2.h = fm3Var2;
                            ae6.a(fm3Var2);
                            break;
                        }
                    }
                }
                break;
            default:
                super.setBackground(drawable);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 3:
                super.setTranslationY(f);
                wz0 wz0Var = (wz0) this.b;
                int i = wz0.N1;
                wz0Var.b.invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb(wz0 wz0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = wz0Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
