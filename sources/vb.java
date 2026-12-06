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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb(LaunchActivity launchActivity, hd5 hd5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = hd5Var;
        yt7.i(this);
        setOnClickListener(new og3(this, launchActivity, (byte) 25));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                um0 um0Var = ((tb2) this.b).M;
                if (um0Var != null) {
                    um0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                hd5 hd5Var = (hd5) this.b;
                if (hd5Var != null && hd5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                b36 b36Var = ((zi8) this.b).w0;
                if (b36Var != null) {
                    b36Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                k38 k38Var = ((oib) this.b).o0;
                if (k38Var != null) {
                    k38Var.d(canvas);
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
                ((hsb) this.b).e(canvas, (getMeasuredWidth() - ((hsb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                v15 v15Var = (v15) this.b;
                if (v15Var != null && !v15Var.i) {
                    v15Var.i = true;
                    v15Var.a();
                    cm3 cm3Var = new cm3(v15Var, (byte) 12);
                    v15Var.h = cm3Var;
                    wc6.a(cm3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                hd5 hd5Var = (hd5) this.b;
                if (hd5Var != null) {
                    hd5Var.g = this;
                    int i = 0;
                    while (true) {
                        id5[] id5VarArr = hd5Var.c;
                        if (i >= id5VarArr.length) {
                            break;
                        } else {
                            id5 id5Var = id5VarArr[i];
                            id5Var.i.add(this);
                            id5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onAttachedToWindow();
                ((g18) this.b).f = true;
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
                v15 v15Var = (v15) this.b;
                if (v15Var != null && v15Var.i) {
                    v15Var.i = false;
                    v15Var.a();
                    cm3 cm3Var = v15Var.h;
                    HashSet hashSet = wc6.n;
                    if (hashSet != null) {
                        hashSet.remove(cm3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                hd5 hd5Var = (hd5) this.b;
                if (hd5Var != null && hd5Var.g != this) {
                    while (true) {
                        id5[] id5VarArr = hd5Var.c;
                        if (i >= id5VarArr.length) {
                            hd5Var.g = null;
                            break;
                        } else {
                            id5 id5Var = id5VarArr[i];
                            id5Var.i.remove(this);
                            id5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((g18) this.b).f = false;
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
                vs0 vs0Var = (vs0) this.b;
                canvas.drawColor(vs0Var.s);
                if (vs0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 9:
                super.onDraw(canvas);
                sq2 sq2Var = (sq2) this.b;
                m55 m55Var = sq2Var.A1;
                float max = Math.max(sq2Var.h1.e, sq2Var.i1.e);
                m55 m55Var2 = sq2Var.z1;
                m55Var2.c(ul.M(42.0f) + sq2Var.K1.b, 0);
                m55Var2.setBounds(0, 0, getWidth(), ul.M(56.0f) + sq2Var.K1.b);
                int i = svb.a7;
                m55Var2.b(svb.r1(ul.T1(1.0f, 0.8f, max), svb.w0(i, sq2Var.H0)));
                m55Var2.draw(canvas);
                if (sq2Var.D1) {
                    max = 1.0f;
                }
                int W1 = ul.W1(max, ul.M(48.0f) + sq2Var.K1.d, 0);
                int W12 = ul.W1(max, ul.M(72.0f), 0) + sq2Var.K1.d;
                float T1 = ul.T1(0.8f, ul.R0(sq2Var.K1.d), max);
                m55Var.c(0, W1);
                m55Var.setBounds(0, getHeight() - W12, getWidth(), getHeight());
                m55Var.b(svb.r1(T1, svb.w0(i, sq2Var.H0)));
                m55Var.draw(canvas);
                break;
            case 10:
                if (((j33) this.b).Q1) {
                    canvas.drawRect(r2.s0, 0.0f, getMeasuredWidth() - r2.s0, 1.0f, svb.j0);
                    break;
                }
                break;
            case 11:
                hm hmVar = ((sh3) this.b).n4;
                hmVar.setBounds(0, 0, getWidth(), getHeight());
                hmVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                z86 z86Var = (z86) this.b;
                if (z86Var.g2 - z86Var.f2 > 1) {
                    Paint V0 = svb.V0("paintDivider", z86Var.H0);
                    if (V0 == null) {
                        V0 = svb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(svb.w0(svb.e7, ((in7) this.b).H0));
                break;
            case 25:
                le8 le8Var = (le8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, le8Var.c.size())));
                TextPaint textPaint = le8Var.V;
                int max2 = Math.max(ul.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), ul.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(svb.x0(null, svb.C5, false));
                Paint paint = le8Var.X;
                paint.setColor(svb.x0(null, svb.h5, false));
                RectF rectF = le8Var.W;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, ul.M(12.0f), ul.M(12.0f), paint);
                paint.setColor(svb.x0(null, svb.B5, false));
                rectF.set(ul.M(2.0f) + r11, ul.M(2.0f), r6 - ul.M(2.0f), getMeasuredHeight() - ul.M(2.0f));
                canvas.drawRoundRect(rectF, ul.M(10.0f), ul.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), ul.M(16.2f), textPaint);
                break;
            case 26:
                zf8 zf8Var = (zf8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, zf8Var.c.size())));
                TextPaint textPaint2 = zf8Var.i0;
                int max3 = Math.max(ul.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), ul.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(svb.x0(null, svb.C5, false));
                Paint paint2 = zf8Var.k0;
                paint2.setColor(svb.x0(null, zf8Var.v0, false));
                RectF rectF2 = zf8Var.j0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, ul.M(12.0f), ul.M(12.0f), paint2);
                paint2.setColor(svb.x0(null, svb.B5, false));
                rectF2.set(ul.M(2.0f) + r3, ul.M(2.0f), r9 - ul.M(2.0f), getMeasuredHeight() - ul.M(2.0f));
                canvas.drawRoundRect(rectF2, ul.M(10.0f), ul.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), ul.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((fj8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                vs0 vs0Var = (vs0) this.b;
                if (vs0Var.G) {
                    vs0Var.e.m(motionEvent, true);
                }
                return vs0Var.G;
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
                    i3 = (aVar.getMeasuredHeight() + i6) - ul.M(16.0f);
                } else {
                    int M = ul.M(140.0f) + ecVar.J;
                    if (ul.M(24.0f) + ecVar.E.getMeasuredHeight() > M) {
                        M = ul.M(24.0f) + ecVar.E.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), TLObject.FLAG_30));
                break;
            case 1:
                l96 l96Var = ((hp0) this.b).d.G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, l96Var instanceof ah4 ? ((ah4) l96Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                vs0 vs0Var = (vs0) this.b;
                int height = vs0Var.getHeight();
                k9d k9dVar = vs0Var.e;
                f9d f9dVar = k9dVar.p;
                if (f9dVar == null || (round = f9dVar.h) <= 0) {
                    round = Math.round(k9dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 3:
                rz0 rz0Var = (rz0) this.b;
                int i7 = rz0Var.m1;
                int M2 = (i7 == 0 ? ul.M(300.0f) : (int) (i7 * rz0Var.q1)) - (((rz0Var.w1 - rz0Var.x1) - rz0Var.y1) - rz0Var.z1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((m72) this.b).x.V, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((t82) ((v30) this.b).e).d1);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((p92) ((bs) this.b).d).N, TLObject.FLAG_30));
                break;
            case 14:
                l55 l55Var = (l55) this.b;
                if (l55Var.I) {
                    i4 = (l55Var.p0().getMeasuredHeight() + l55Var.J) - ul.M(16.0f);
                    l55Var.K = i4;
                } else {
                    int M3 = ul.M(140.0f) + l55Var.J;
                    if (ul.M(24.0f) + l55Var.E.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (ul.M(24.0f) + l55Var.E.getMeasuredHeight()) - l55Var.M);
                    }
                    i4 = M3;
                    l55Var.K = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                l55Var.K = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((hsb) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((hsb) this.b).h()), ul.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(48.0f) + ((px5) this.b).c.e2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = ul.M(48.0f);
                vx5 vx5Var = ((rx5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + vx5Var.e2 + vx5Var.k2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                g18 g18Var = (g18) this.b;
                Integer num = g18Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    g18Var.h = i5;
                } else {
                    g18Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30));
                break;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int M5 = ul.M(64.0f);
                    if (ul.M(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > M5) {
                        M5 = premiumPreviewFragment.V.getMeasuredHeight() + ul.M(8.0f);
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
                vs0 vs0Var = (vs0) this.b;
                return vs0Var.G && vs0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((k91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                super.setAlpha(f);
                View view2 = ((xl3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 22:
                super.setAlpha(f);
                View view3 = ((rr7) this.b).fragmentView;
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
                if (((v15) this.b) != null) {
                    if (isAttachedToWindow()) {
                        v15 v15Var = (v15) this.b;
                        if (v15Var.i) {
                            v15Var.i = false;
                            v15Var.a();
                            cm3 cm3Var = v15Var.h;
                            HashSet hashSet = wc6.n;
                            if (hashSet != null) {
                                hashSet.remove(cm3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof v15) {
                    this.b = (v15) drawable;
                    if (isAttachedToWindow()) {
                        v15 v15Var2 = (v15) this.b;
                        if (!v15Var2.i) {
                            v15Var2.i = true;
                            v15Var2.a();
                            cm3 cm3Var2 = new cm3(v15Var2, (byte) 12);
                            v15Var2.h = cm3Var2;
                            wc6.a(cm3Var2);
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
                rz0 rz0Var = (rz0) this.b;
                int i = rz0.N1;
                rz0Var.b.invalidate();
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
    public vb(rz0 rz0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = rz0Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
