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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(LaunchActivity launchActivity, le5 le5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = le5Var;
        dv7.i(this);
        setOnClickListener(new tg3(this, launchActivity, (byte) 27));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                zm0 zm0Var = ((yb2) this.b).M;
                if (zm0Var != null) {
                    zm0Var.draw(canvas);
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
                g46 g46Var = ((ek8) this.b).w0;
                if (g46Var != null) {
                    g46Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                r48 r48Var = ((kjb) this.b).o0;
                if (r48Var != null) {
                    r48Var.d(canvas);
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
                ((dtb) this.b).e(canvas, (getMeasuredWidth() - ((dtb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                    gm3 gm3Var = new gm3(z25Var, (byte) 12);
                    z25Var.h = gm3Var;
                    be6.a(gm3Var);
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
                ((l28) this.b).f = true;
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
                    gm3 gm3Var = z25Var.h;
                    HashSet hashSet = be6.n;
                    if (hashSet != null) {
                        hashSet.remove(gm3Var);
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
                ((l28) this.b).f = false;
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
                xq2 xq2Var = (xq2) this.b;
                q65 q65Var = xq2Var.A1;
                float max = Math.max(xq2Var.h1.e, xq2Var.i1.e);
                q65 q65Var2 = xq2Var.z1;
                q65Var2.c(bm.M(42.0f) + xq2Var.K1.b, 0);
                q65Var2.setBounds(0, 0, getWidth(), bm.M(56.0f) + xq2Var.K1.b);
                int i = nwb.a7;
                q65Var2.b(nwb.r1(bm.U1(1.0f, 0.8f, max), nwb.w0(i, xq2Var.H0)));
                q65Var2.draw(canvas);
                if (xq2Var.D1) {
                    max = 1.0f;
                }
                int X1 = bm.X1(max, bm.M(48.0f) + xq2Var.K1.d, 0);
                int X12 = bm.X1(max, bm.M(72.0f), 0) + xq2Var.K1.d;
                float U1 = bm.U1(0.8f, bm.S0(xq2Var.K1.d), max);
                q65Var.c(0, X1);
                q65Var.setBounds(0, getHeight() - X12, getWidth(), getHeight());
                q65Var.b(nwb.r1(U1, nwb.w0(i, xq2Var.H0)));
                q65Var.draw(canvas);
                break;
            case 10:
                if (((p33) this.b).Q1) {
                    canvas.drawRect(r2.s0, 0.0f, getMeasuredWidth() - r2.s0, 1.0f, nwb.j0);
                    break;
                }
                break;
            case 11:
                om omVar = ((yh3) this.b).n4;
                omVar.setBounds(0, 0, getWidth(), getHeight());
                omVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                fa6 fa6Var = (fa6) this.b;
                if (fa6Var.g2 - fa6Var.f2 > 1) {
                    Paint V0 = nwb.V0("paintDivider", fa6Var.H0);
                    if (V0 == null) {
                        V0 = nwb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(nwb.w0(nwb.e7, ((po7) this.b).H0));
                break;
            case 25:
                qf8 qf8Var = (qf8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, qf8Var.c.size())));
                TextPaint textPaint = qf8Var.V;
                int max2 = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), bm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(nwb.x0(null, nwb.C5, false));
                Paint paint = qf8Var.X;
                paint.setColor(nwb.x0(null, nwb.h5, false));
                RectF rectF = qf8Var.W;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
                paint.setColor(nwb.x0(null, nwb.B5, false));
                rectF.set(bm.M(2.0f) + r11, bm.M(2.0f), r6 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), bm.M(16.2f), textPaint);
                break;
            case 26:
                eh8 eh8Var = (eh8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, eh8Var.c.size())));
                TextPaint textPaint2 = eh8Var.i0;
                int max3 = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), bm.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(nwb.x0(null, nwb.C5, false));
                Paint paint2 = eh8Var.k0;
                paint2.setColor(nwb.x0(null, eh8Var.v0, false));
                RectF rectF2 = eh8Var.j0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, bm.M(12.0f), bm.M(12.0f), paint2);
                paint2.setColor(nwb.x0(null, nwb.B5, false));
                rectF2.set(bm.M(2.0f) + r3, bm.M(2.0f), r9 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF2, bm.M(10.0f), bm.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), bm.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((lk8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                fc fcVar = (fc) this.b;
                if (fcVar.I) {
                    int i6 = fcVar.J;
                    aVar = ((e) fcVar).actionBar;
                    i3 = (aVar.getMeasuredHeight() + i6) - bm.M(16.0f);
                } else {
                    int M = bm.M(140.0f) + fcVar.J;
                    if (bm.M(24.0f) + fcVar.E.getMeasuredHeight() > M) {
                        M = bm.M(24.0f) + fcVar.E.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), TLObject.FLAG_30));
                break;
            case 1:
                ra6 ra6Var = ((mp0) this.b).d.G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ra6Var instanceof eh4 ? ((eh4) ra6Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                at0 at0Var = (at0) this.b;
                int height = at0Var.getHeight();
                dad dadVar = at0Var.e;
                y9d y9dVar = dadVar.p;
                if (y9dVar == null || (round = y9dVar.h) <= 0) {
                    round = Math.round(dadVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 3:
                wz0 wz0Var = (wz0) this.b;
                int i7 = wz0Var.m1;
                int M2 = (i7 == 0 ? bm.M(300.0f) : (int) (i7 * wz0Var.q1)) - (((wz0Var.w1 - wz0Var.x1) - wz0Var.y1) - wz0Var.z1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((q72) this.b).x.V, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((x82) ((a40) this.b).e).d1);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((t92) ((is) this.b).d).N, TLObject.FLAG_30));
                break;
            case 14:
                p65 p65Var = (p65) this.b;
                if (p65Var.I) {
                    i4 = (p65Var.p0().getMeasuredHeight() + p65Var.J) - bm.M(16.0f);
                    p65Var.K = i4;
                } else {
                    int M3 = bm.M(140.0f) + p65Var.J;
                    if (bm.M(24.0f) + p65Var.E.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (bm.M(24.0f) + p65Var.E.getMeasuredHeight()) - p65Var.M);
                    }
                    i4 = M3;
                    p65Var.K = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                p65Var.K = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((dtb) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((dtb) this.b).h()), bm.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f) + ((uy5) this.b).c.e2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = bm.M(48.0f);
                az5 az5Var = ((wy5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + az5Var.e2 + az5Var.k2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                l28 l28Var = (l28) this.b;
                Integer num = l28Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    l28Var.h = i5;
                } else {
                    l28Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30));
                break;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int M5 = bm.M(64.0f);
                    if (bm.M(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > M5) {
                        M5 = premiumPreviewFragment.V.getMeasuredHeight() + bm.M(8.0f);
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
                View view2 = ((bm3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 22:
                super.setAlpha(f);
                View view3 = ((zs7) this.b).fragmentView;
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
                            gm3 gm3Var = z25Var.h;
                            HashSet hashSet = be6.n;
                            if (hashSet != null) {
                                hashSet.remove(gm3Var);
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
                            gm3 gm3Var2 = new gm3(z25Var2, (byte) 12);
                            z25Var2.h = gm3Var2;
                            be6.a(gm3Var2);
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
    public /* synthetic */ wb(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(wz0 wz0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = wz0Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
