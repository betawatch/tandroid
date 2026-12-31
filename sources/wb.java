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
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(LaunchActivity launchActivity, fd5 fd5Var) {
        super(launchActivity);
        this.a = (byte) 17;
        this.b = fd5Var;
        ws7.i(this);
        setOnClickListener(new ug3(this, launchActivity, (byte) 26));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 9:
                ln0 ln0Var = ((ma2) this.b).P;
                if (ln0Var != null) {
                    ln0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 17:
                super.dispatchDraw(canvas);
                fd5 fd5Var = (fd5) this.b;
                if (fd5Var != null && fd5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 21:
                super.dispatchDraw(canvas);
                c26 c26Var = ((oh8) this.b).A0;
                if (c26Var != null) {
                    c26Var.d(canvas);
                    break;
                }
                break;
            case 26:
                super.dispatchDraw(canvas);
                b38 b38Var = ((sdb) this.b).s0;
                if (b38Var != null) {
                    b38Var.d(canvas);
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
            case 18:
                super.draw(canvas);
                ((ore) this.b).e(canvas, (getMeasuredWidth() - ((ore) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 14:
                super.onAttachedToWindow();
                c25 c25Var = (c25) this.b;
                if (c25Var != null && !c25Var.i) {
                    c25Var.i = true;
                    c25Var.a();
                    ol3 ol3Var = new ol3(c25Var, (byte) 13);
                    c25Var.h = ol3Var;
                    a3i.a(ol3Var);
                    break;
                }
                break;
            case 17:
                super.onAttachedToWindow();
                fd5 fd5Var = (fd5) this.b;
                if (fd5Var != null) {
                    fd5Var.g = this;
                    int i = 0;
                    while (true) {
                        gd5[] gd5VarArr = fd5Var.c;
                        if (i >= gd5VarArr.length) {
                            break;
                        } else {
                            gd5 gd5Var = gd5VarArr[i];
                            gd5Var.i.add(this);
                            gd5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 25:
                super.onAttachedToWindow();
                ((x08) this.b).f = true;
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
            case 14:
                super.onDetachedFromWindow();
                c25 c25Var = (c25) this.b;
                if (c25Var != null && c25Var.i) {
                    c25Var.i = false;
                    c25Var.a();
                    ol3 ol3Var = c25Var.h;
                    HashSet hashSet = a3i.n;
                    if (hashSet != null) {
                        hashSet.remove(ol3Var);
                        break;
                    }
                }
                break;
            case 17:
                super.onDetachedFromWindow();
                fd5 fd5Var = (fd5) this.b;
                if (fd5Var != null && fd5Var.g != this) {
                    while (true) {
                        gd5[] gd5VarArr = fd5Var.c;
                        if (i >= gd5VarArr.length) {
                            fd5Var.g = null;
                            break;
                        } else {
                            gd5 gd5Var = gd5VarArr[i];
                            gd5Var.i.remove(this);
                            gd5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 25:
                super.onDetachedFromWindow();
                ((x08) this.b).f = false;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float i;
        switch (this.a) {
            case 1:
                vw vwVar = (vw) this.b;
                if (vwVar.e != null) {
                    int b = vwVar.c.b();
                    int M = pm.M(4.0f) + dd8.x(6.0f, b - 1, pm.M(7.0f) * b);
                    float f = vwVar.x + vwVar.w;
                    if (M < getMeasuredWidth()) {
                        i = (getMeasuredWidth() - M) / 2.0f;
                    } else {
                        float M2 = pm.M(4.0f);
                        int M3 = pm.M(13.0f);
                        i = M2 - (Utilities.i(f - (((getMeasuredWidth() - pm.M(8.0f)) / 2) / M3), Math.max(0, (b - (r10 << 1)) - 1), 0.0f) * M3);
                    }
                    canvas.save();
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    for (int i2 = 0; i2 < vwVar.e.items.size(); i2++) {
                        float max = Math.max(0.0f, 1.0f - Math.abs(i2 - f));
                        l.G1.setAlpha((int) ((max * 95.0f) + 160.0f));
                        canvas.drawCircle(pm.M(4.0f) + i + (pm.M(13.0f) * i2), getMeasuredHeight() / 2.0f, (pm.M(1.0f) * max) + pm.M(2.0f), l.G1);
                    }
                    canvas.restore();
                    break;
                }
                break;
            case 3:
                at0 at0Var = (at0) this.b;
                canvas.drawColor(at0Var.s);
                if (at0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 10:
                super.onDraw(canvas);
                fp2 fp2Var = (fp2) this.b;
                f65 f65Var = fp2Var.D1;
                float max2 = Math.max(fp2Var.k1.e, fp2Var.l1.e);
                f65 f65Var2 = fp2Var.C1;
                f65Var2.c(pm.M(42.0f) + fp2Var.N1.b, 0);
                f65Var2.setBounds(0, 0, getWidth(), pm.M(56.0f) + fp2Var.N1.b);
                int i3 = ave.U6;
                f65Var2.b(ave.q1(pm.V1(1.0f, 0.8f, max2), ave.u0(i3, fp2Var.K0)));
                f65Var2.draw(canvas);
                float f2 = fp2Var.G1 ? 1.0f : max2;
                int Y1 = pm.Y1(f2, pm.M(48.0f) + fp2Var.N1.d, 0);
                int Y12 = pm.Y1(f2, pm.M(72.0f), 0) + fp2Var.N1.d;
                float V1 = pm.V1(0.8f, pm.T0(fp2Var.N1.d), f2);
                f65Var.c(0, Y1);
                f65Var.setBounds(0, getHeight() - Y12, getWidth(), getHeight());
                f65Var.b(ave.q1(V1, ave.u0(i3, fp2Var.K0)));
                f65Var.draw(canvas);
                break;
            case 11:
                if (((p13) this.b).T1) {
                    canvas.drawRect(r2.v0, 0.0f, getMeasuredWidth() - r2.v0, 1.0f, ave.h0);
                    break;
                }
                break;
            case 12:
                cn cnVar = ((hh3) this.b).r4;
                cnVar.setBounds(0, 0, getWidth(), getHeight());
                cnVar.draw(canvas);
                break;
            case 22:
                super.onDraw(canvas);
                z76 z76Var = (z76) this.b;
                if (z76Var.j2 - z76Var.i2 > 1) {
                    Paint V0 = ave.V0(z76Var.K0);
                    if (V0 == null) {
                        V0 = ave.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    break;
                }
                break;
            case 23:
                canvas.drawColor(ave.u0(ave.Y6, ((bm7) this.b).K0));
                break;
            case 27:
                ad8 ad8Var = (ad8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, ad8Var.c.size())));
                TextPaint textPaint = ad8Var.Y;
                int max3 = Math.max(pm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), pm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(ave.v0(null, ave.w5, false));
                Paint paint = ad8Var.a0;
                paint.setColor(ave.v0(null, ave.b5, false));
                RectF rectF = ad8Var.Z;
                int i4 = max3 / 2;
                rectF.set(measuredWidth - i4, 0.0f, i4 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paint);
                paint.setColor(ave.v0(null, ave.v5, false));
                rectF.set(pm.M(2.0f) + r10, pm.M(2.0f), r6 - pm.M(2.0f), getMeasuredHeight() - pm.M(2.0f));
                canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), pm.M(16.2f), textPaint);
                break;
            case 28:
                pe8 pe8Var = (pe8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, pe8Var.c.size())));
                TextPaint textPaint2 = pe8Var.l0;
                int max4 = Math.max(pm.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), pm.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(ave.v0(null, ave.w5, false));
                Paint paint2 = pe8Var.n0;
                paint2.setColor(ave.v0(null, pe8Var.y0, false));
                RectF rectF2 = pe8Var.m0;
                int i5 = max4 / 2;
                rectF2.set(measuredWidth2 - i5, 0.0f, i5 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), paint2);
                paint2.setColor(ave.v0(null, ave.v5, false));
                rectF2.set(pm.M(2.0f) + r13, pm.M(2.0f), r5 - pm.M(2.0f), getMeasuredHeight() - pm.M(2.0f));
                canvas.drawRoundRect(rectF2, pm.M(10.0f), pm.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r4 / 2), pm.M(16.2f), textPaint2);
                break;
            case 29:
                ((PhotoViewer) this.b).t3.a(canvas, this);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 3:
                at0 at0Var = (at0) this.b;
                if (at0Var.J) {
                    at0Var.e.m(motionEvent, true);
                }
                return at0Var.J;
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
                    i3 = (aVar.getMeasuredHeight() + i6) - pm.M(16.0f);
                } else {
                    int M = pm.M(140.0f) + fcVar.M;
                    if (pm.M(24.0f) + fcVar.H.getMeasuredHeight() > M) {
                        M = pm.M(24.0f) + fcVar.H.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), TLObject.FLAG_30));
                break;
            case 2:
                l86 l86Var = ((zp0) ((i93) this.b).e).J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, l86Var instanceof jg4 ? ((jg4) l86Var).J : 0), TLObject.FLAG_30));
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                at0 at0Var = (at0) this.b;
                int height = at0Var.getHeight();
                bag bagVar = at0Var.e;
                w9g w9gVar = bagVar.p;
                if (w9gVar == null || (round = w9gVar.h) <= 0) {
                    round = Math.round(bagVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 4:
                sz0 sz0Var = (sz0) this.b;
                int i7 = sz0Var.p1;
                int M2 = (i7 == 0 ? pm.M(300.0f) : (int) (i7 * sz0Var.t1)) - (((sz0Var.z1 - sz0Var.A1) - sz0Var.B1) - sz0Var.C1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 6:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((c62) this.b).y.b0, TLObject.FLAG_30));
                break;
            case 7:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((i72) ((st) this.b).e).g1);
                break;
            case 8:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((c82) ((xs) this.b).d).Q, TLObject.FLAG_30));
                break;
            case 15:
                e65 e65Var = (e65) this.b;
                if (e65Var.L) {
                    i4 = (e65Var.w0().getMeasuredHeight() + e65Var.M) - pm.M(16.0f);
                    e65Var.N = i4;
                } else {
                    int M3 = pm.M(140.0f) + e65Var.M;
                    if (pm.M(24.0f) + e65Var.H.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (pm.M(24.0f) + e65Var.H.getMeasuredHeight()) - e65Var.P);
                    }
                    i4 = M3;
                    e65Var.N = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                e65Var.N = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 17:
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(38.0f));
                break;
            case 18:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((ore) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((ore) this.b).h()), pm.M(26.0f)), TLObject.FLAG_30));
                break;
            case 19:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f) + ((uw5) this.b).c.h2, TLObject.FLAG_30));
                break;
            case 20:
                int M4 = pm.M(48.0f);
                zw5 zw5Var = (zw5) ((b32) this.b).r;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + zw5Var.h2 + zw5Var.n2, TLObject.FLAG_30));
                break;
            case 25:
                ((View) getParent()).getMeasuredHeight();
                x08 x08Var = (x08) this.b;
                Integer num = x08Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    x08Var.h = i5;
                } else {
                    x08Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 3:
                at0 at0Var = (at0) this.b;
                return at0Var.J && at0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 5:
                super.setAlpha(f);
                View view = ((n91) ((r31) this.b).c).y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 13:
                super.setAlpha(f);
                View view2 = ((jl3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 16:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((rd5) this.b).D0();
                    break;
                }
                break;
            case 24:
                super.setAlpha(f);
                View view3 = ((rq7) this.b).fragmentView;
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
            case 14:
                if (((c25) this.b) != null) {
                    if (isAttachedToWindow()) {
                        c25 c25Var = (c25) this.b;
                        if (c25Var.i) {
                            c25Var.i = false;
                            c25Var.a();
                            ol3 ol3Var = c25Var.h;
                            HashSet hashSet = a3i.n;
                            if (hashSet != null) {
                                hashSet.remove(ol3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof c25) {
                    this.b = (c25) drawable;
                    if (isAttachedToWindow()) {
                        c25 c25Var2 = (c25) this.b;
                        if (!c25Var2.i) {
                            c25Var2.i = true;
                            c25Var2.a();
                            ol3 ol3Var2 = new ol3(c25Var2, (byte) 13);
                            c25Var2.h = ol3Var2;
                            a3i.a(ol3Var2);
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
            case 4:
                super.setTranslationY(f);
                sz0 sz0Var = (sz0) this.b;
                int i = sz0.Q1;
                sz0Var.b.invalidate();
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
    public wb(sz0 sz0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.b = sz0Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
