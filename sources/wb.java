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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(LaunchActivity launchActivity, fk5 fk5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = fk5Var;
        v18.i(this);
        setOnClickListener(new tj3(this, launchActivity, (byte) 27));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                rn0 rn0Var = ((dd2) this.b).P;
                if (rn0Var != null) {
                    rn0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                fk5 fk5Var = (fk5) this.b;
                if (fk5Var != null && fk5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                ja6 ja6Var = ((sr8) this.b).A0;
                if (ja6Var != null) {
                    ja6Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                cc8 cc8Var = ((vsb) this.b).s0;
                if (cc8Var != null) {
                    cc8Var.d(canvas);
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
                ((y2c) this.b).e(canvas, (getMeasuredWidth() - ((y2c) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                t75 t75Var = (t75) this.b;
                if (t75Var != null && !t75Var.i) {
                    t75Var.i = true;
                    t75Var.a();
                    gp3 gp3Var = new gp3(t75Var, (byte) 13);
                    t75Var.h = gp3Var;
                    fk6.a(gp3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                fk5 fk5Var = (fk5) this.b;
                if (fk5Var != null) {
                    fk5Var.g = this;
                    int i = 0;
                    while (true) {
                        gk5[] gk5VarArr = fk5Var.c;
                        if (i >= gk5VarArr.length) {
                            break;
                        } else {
                            gk5 gk5Var = gk5VarArr[i];
                            gk5Var.i.add(this);
                            gk5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onAttachedToWindow();
                ((w98) this.b).f = true;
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
                t75 t75Var = (t75) this.b;
                if (t75Var != null && t75Var.i) {
                    t75Var.i = false;
                    t75Var.a();
                    gp3 gp3Var = t75Var.h;
                    HashSet hashSet = fk6.n;
                    if (hashSet != null) {
                        hashSet.remove(gp3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                fk5 fk5Var = (fk5) this.b;
                if (fk5Var != null && fk5Var.g != this) {
                    while (true) {
                        gk5[] gk5VarArr = fk5Var.c;
                        if (i >= gk5VarArr.length) {
                            fk5Var.g = null;
                            break;
                        } else {
                            gk5 gk5Var = gk5VarArr[i];
                            gk5Var.i.remove(this);
                            gk5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((w98) this.b).f = false;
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
                ot0 ot0Var = (ot0) this.b;
                canvas.drawColor(ot0Var.s);
                if (ot0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 9:
                super.onDraw(canvas);
                ns2 ns2Var = (ns2) this.b;
                zb5 zb5Var = ns2Var.D1;
                float max = Math.max(ns2Var.k1.e, ns2Var.l1.e);
                zb5 zb5Var2 = ns2Var.C1;
                zb5Var2.c(cm.M(42.0f) + ns2Var.N1.b, 0);
                zb5Var2.setBounds(0, 0, getWidth(), cm.M(56.0f) + ns2Var.N1.b);
                int i = j6c.U6;
                zb5Var2.b(j6c.p1(cm.U1(1.0f, 0.8f, max), j6c.u0(i, ns2Var.K0)));
                zb5Var2.draw(canvas);
                if (ns2Var.G1) {
                    max = 1.0f;
                }
                int X1 = cm.X1(max, cm.M(48.0f) + ns2Var.N1.d, 0);
                int X12 = cm.X1(max, cm.M(72.0f), 0) + ns2Var.N1.d;
                float U1 = cm.U1(0.8f, cm.S0(ns2Var.N1.d), max);
                zb5Var.c(0, X1);
                zb5Var.setBounds(0, getHeight() - X12, getWidth(), getHeight());
                zb5Var.b(j6c.p1(U1, j6c.u0(i, ns2Var.K0)));
                zb5Var.draw(canvas);
                break;
            case 10:
                if (((e53) this.b).T1) {
                    canvas.drawRect(r2.v0, 0.0f, getMeasuredWidth() - r2.v0, 1.0f, j6c.h0);
                    break;
                }
                break;
            case 11:
                pm pmVar = ((yk3) this.b).q4;
                pmVar.setBounds(0, 0, getWidth(), getHeight());
                pmVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                ig6 ig6Var = (ig6) this.b;
                if (ig6Var.j2 - ig6Var.i2 > 1) {
                    Paint T0 = j6c.T0(ig6Var.K0);
                    if (T0 == null) {
                        T0 = j6c.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, T0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(j6c.u0(j6c.Y6, ((zu7) this.b).K0));
                break;
            case 25:
                fn8 fn8Var = (fn8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, fn8Var.c.size())));
                TextPaint textPaint = fn8Var.Y;
                int max2 = Math.max(cm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), cm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(j6c.v0(null, j6c.w5, false));
                Paint paint = fn8Var.a0;
                paint.setColor(j6c.v0(null, j6c.b5, false));
                RectF rectF = fn8Var.Z;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), paint);
                paint.setColor(j6c.v0(null, j6c.v5, false));
                rectF.set(cm.M(2.0f) + r11, cm.M(2.0f), r6 - cm.M(2.0f), getMeasuredHeight() - cm.M(2.0f));
                canvas.drawRoundRect(rectF, cm.M(10.0f), cm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), cm.M(16.2f), textPaint);
                break;
            case 26:
                so8 so8Var = (so8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, so8Var.c.size())));
                TextPaint textPaint2 = so8Var.l0;
                int max3 = Math.max(cm.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), cm.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(j6c.v0(null, j6c.w5, false));
                Paint paint2 = so8Var.n0;
                paint2.setColor(j6c.v0(null, so8Var.y0, false));
                RectF rectF2 = so8Var.m0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, cm.M(12.0f), cm.M(12.0f), paint2);
                paint2.setColor(j6c.v0(null, j6c.v5, false));
                rectF2.set(cm.M(2.0f) + r3, cm.M(2.0f), r9 - cm.M(2.0f), getMeasuredHeight() - cm.M(2.0f));
                canvas.drawRoundRect(rectF2, cm.M(10.0f), cm.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), cm.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).t3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((yr8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                ot0 ot0Var = (ot0) this.b;
                if (ot0Var.J) {
                    ot0Var.e.m(motionEvent, true);
                }
                return ot0Var.J;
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
                fc fcVar = (fc) this.b;
                if (fcVar.L) {
                    int i6 = fcVar.M;
                    aVar = ((e) fcVar).actionBar;
                    i3 = (aVar.getMeasuredHeight() + i6) - cm.M(16.0f);
                } else {
                    int M = cm.M(140.0f) + fcVar.M;
                    if (cm.M(24.0f) + fcVar.H.getMeasuredHeight() > M) {
                        M = cm.M(24.0f) + fcVar.H.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), TLObject.FLAG_30));
                break;
            case 1:
                ug6 ug6Var = ((dq0) this.b).d.J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ug6Var instanceof il4 ? ((il4) ug6Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                ot0 ot0Var = (ot0) this.b;
                int height = ot0Var.getHeight();
                mmd mmdVar = ot0Var.e;
                hmd hmdVar = mmdVar.p;
                if (hmdVar == null || (round = hmdVar.h) <= 0) {
                    round = Math.round(mmdVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 3:
                k01 k01Var = (k01) this.b;
                int i7 = k01Var.p1;
                int M2 = (i7 == 0 ? cm.M(300.0f) : (int) (i7 * k01Var.t1)) - (((k01Var.z1 - k01Var.A1) - k01Var.B1) - k01Var.C1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((q82) this.b).y.b0, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((y92) ((w92) this.b).e).g1);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((ua2) ((ks) this.b).d).Q, TLObject.FLAG_30));
                break;
            case 14:
                yb5 yb5Var = (yb5) this.b;
                if (yb5Var.L) {
                    i4 = (yb5Var.w0().getMeasuredHeight() + yb5Var.M) - cm.M(16.0f);
                    yb5Var.N = i4;
                } else {
                    int M3 = cm.M(140.0f) + yb5Var.M;
                    if (cm.M(24.0f) + yb5Var.H.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (cm.M(24.0f) + yb5Var.H.getMeasuredHeight()) - yb5Var.P);
                    }
                    i4 = M3;
                    yb5Var.N = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                yb5Var.N = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((y2c) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((y2c) this.b).h()), cm.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(48.0f) + ((w46) this.b).c.h2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = cm.M(48.0f);
                c56 c56Var = ((y46) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + c56Var.h2 + c56Var.n2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                w98 w98Var = (w98) this.b;
                Integer num = w98Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    w98Var.h = i5;
                } else {
                    w98Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30));
                break;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.a0) {
                    premiumPreviewFragment.c0 = 0;
                } else {
                    int M5 = cm.M(64.0f);
                    if (cm.M(8.0f) + premiumPreviewFragment.Y.getMeasuredHeight() > M5) {
                        M5 = premiumPreviewFragment.Y.getMeasuredHeight() + cm.M(8.0f);
                    }
                    premiumPreviewFragment.c0 = M5;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.c0, TLObject.FLAG_30));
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
                ot0 ot0Var = (ot0) this.b;
                return ot0Var.J && ot0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((ka1) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                super.setAlpha(f);
                View view2 = ((bp3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 22:
                super.setAlpha(f);
                View view3 = ((pz7) this.b).fragmentView;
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
                if (((t75) this.b) != null) {
                    if (isAttachedToWindow()) {
                        t75 t75Var = (t75) this.b;
                        if (t75Var.i) {
                            t75Var.i = false;
                            t75Var.a();
                            gp3 gp3Var = t75Var.h;
                            HashSet hashSet = fk6.n;
                            if (hashSet != null) {
                                hashSet.remove(gp3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof t75) {
                    this.b = (t75) drawable;
                    if (isAttachedToWindow()) {
                        t75 t75Var2 = (t75) this.b;
                        if (!t75Var2.i) {
                            t75Var2.i = true;
                            t75Var2.a();
                            gp3 gp3Var2 = new gp3(t75Var2, (byte) 13);
                            t75Var2.h = gp3Var2;
                            fk6.a(gp3Var2);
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
                k01 k01Var = (k01) this.b;
                int i = k01.Q1;
                k01Var.b.invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(k01 k01Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = k01Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
