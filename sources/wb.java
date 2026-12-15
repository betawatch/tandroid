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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(LaunchActivity launchActivity, gf5 gf5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = gf5Var;
        ov7.i(this);
        setOnClickListener(new eh3(this, launchActivity, (byte) 27));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                an0 an0Var = ((ac2) this.b).M;
                if (an0Var != null) {
                    an0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                gf5 gf5Var = (gf5) this.b;
                if (gf5Var != null && gf5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                a56 a56Var = ((vk8) this.b).x0;
                if (a56Var != null) {
                    a56Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                i58 i58Var = ((rkb) this.b).p0;
                if (i58Var != null) {
                    i58Var.d(canvas);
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
                ((mub) this.b).e(canvas, (getMeasuredWidth() - ((mub) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                m35 m35Var = (m35) this.b;
                if (m35Var != null && !m35Var.i) {
                    m35Var.i = true;
                    m35Var.a();
                    sm3 sm3Var = new sm3(m35Var, (byte) 13);
                    m35Var.h = sm3Var;
                    we6.a(sm3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                gf5 gf5Var = (gf5) this.b;
                if (gf5Var != null) {
                    gf5Var.g = this;
                    int i = 0;
                    while (true) {
                        hf5[] hf5VarArr = gf5Var.c;
                        if (i >= hf5VarArr.length) {
                            break;
                        } else {
                            hf5 hf5Var = hf5VarArr[i];
                            hf5Var.i.add(this);
                            hf5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onAttachedToWindow();
                ((b38) this.b).f = true;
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
                m35 m35Var = (m35) this.b;
                if (m35Var != null && m35Var.i) {
                    m35Var.i = false;
                    m35Var.a();
                    sm3 sm3Var = m35Var.h;
                    HashSet hashSet = we6.n;
                    if (hashSet != null) {
                        hashSet.remove(sm3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                gf5 gf5Var = (gf5) this.b;
                if (gf5Var != null && gf5Var.g != this) {
                    while (true) {
                        hf5[] hf5VarArr = gf5Var.c;
                        if (i >= hf5VarArr.length) {
                            gf5Var.g = null;
                            break;
                        } else {
                            hf5 hf5Var = hf5VarArr[i];
                            hf5Var.i.remove(this);
                            hf5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((b38) this.b).f = false;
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
                ir2 ir2Var = (ir2) this.b;
                g75 g75Var = ir2Var.A1;
                float max = Math.max(ir2Var.h1.e, ir2Var.i1.e);
                g75 g75Var2 = ir2Var.z1;
                g75Var2.c(bm.M(42.0f) + ir2Var.K1.b, 0);
                g75Var2.setBounds(0, 0, getWidth(), bm.M(56.0f) + ir2Var.K1.b);
                int i = vxb.U6;
                g75Var2.b(vxb.p1(bm.U1(1.0f, 0.8f, max), vxb.u0(i, ir2Var.H0)));
                g75Var2.draw(canvas);
                if (ir2Var.D1) {
                    max = 1.0f;
                }
                int X1 = bm.X1(max, bm.M(48.0f) + ir2Var.K1.d, 0);
                int X12 = bm.X1(max, bm.M(72.0f), 0) + ir2Var.K1.d;
                float U1 = bm.U1(0.8f, bm.S0(ir2Var.K1.d), max);
                g75Var.c(0, X1);
                g75Var.setBounds(0, getHeight() - X12, getWidth(), getHeight());
                g75Var.b(vxb.p1(U1, vxb.u0(i, ir2Var.H0)));
                g75Var.draw(canvas);
                break;
            case 10:
                if (((a43) this.b).Q1) {
                    canvas.drawRect(r2.s0, 0.0f, getMeasuredWidth() - r2.s0, 1.0f, vxb.h0);
                    break;
                }
                break;
            case 11:
                om omVar = ((ji3) this.b).n4;
                omVar.setBounds(0, 0, getWidth(), getHeight());
                omVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                za6 za6Var = (za6) this.b;
                if (za6Var.g2 - za6Var.f2 > 1) {
                    Paint T0 = vxb.T0(za6Var.H0);
                    if (T0 == null) {
                        T0 = vxb.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, T0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(vxb.u0(vxb.Y6, ((yo7) this.b).H0));
                break;
            case 25:
                jg8 jg8Var = (jg8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, jg8Var.c.size())));
                TextPaint textPaint = jg8Var.V;
                int max2 = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), bm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(vxb.v0(null, vxb.w5, false));
                Paint paint = jg8Var.X;
                paint.setColor(vxb.v0(null, vxb.b5, false));
                RectF rectF = jg8Var.W;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
                paint.setColor(vxb.v0(null, vxb.v5, false));
                rectF.set(bm.M(2.0f) + r11, bm.M(2.0f), r6 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), bm.M(16.2f), textPaint);
                break;
            case 26:
                wh8 wh8Var = (wh8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, wh8Var.c.size())));
                TextPaint textPaint2 = wh8Var.i0;
                int max3 = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), bm.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(vxb.v0(null, vxb.w5, false));
                Paint paint2 = wh8Var.k0;
                paint2.setColor(vxb.v0(null, wh8Var.v0, false));
                RectF rectF2 = wh8Var.j0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, bm.M(12.0f), bm.M(12.0f), paint2);
                paint2.setColor(vxb.v0(null, vxb.v5, false));
                rectF2.set(bm.M(2.0f) + r3, bm.M(2.0f), r9 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF2, bm.M(10.0f), bm.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), bm.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((cl8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                lb6 lb6Var = ((np0) this.b).d.G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, lb6Var instanceof qh4 ? ((qh4) lb6Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                at0 at0Var = (at0) this.b;
                int height = at0Var.getHeight();
                pbd pbdVar = at0Var.e;
                kbd kbdVar = pbdVar.p;
                if (kbdVar == null || (round = kbdVar.h) <= 0) {
                    round = Math.round(pbdVar.b * 160.0f);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((n72) this.b).y.V, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((v82) ((t82) this.b).e).d1);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((r92) ((js) this.b).d).N, TLObject.FLAG_30));
                break;
            case 14:
                f75 f75Var = (f75) this.b;
                if (f75Var.I) {
                    i4 = (f75Var.q0().getMeasuredHeight() + f75Var.J) - bm.M(16.0f);
                    f75Var.K = i4;
                } else {
                    int M3 = bm.M(140.0f) + f75Var.J;
                    if (bm.M(24.0f) + f75Var.E.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (bm.M(24.0f) + f75Var.E.getMeasuredHeight()) - f75Var.M);
                    }
                    i4 = M3;
                    f75Var.K = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                f75Var.K = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((mub) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((mub) this.b).h()), bm.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f) + ((nz5) this.b).c.e2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = bm.M(48.0f);
                uz5 uz5Var = ((qz5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + uz5Var.e2 + uz5Var.k2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                b38 b38Var = (b38) this.b;
                Integer num = b38Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    b38Var.h = i5;
                } else {
                    b38Var.h = 0;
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
                View view = ((t91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                super.setAlpha(f);
                View view2 = ((nm3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 22:
                super.setAlpha(f);
                View view3 = ((jt7) this.b).fragmentView;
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
                if (((m35) this.b) != null) {
                    if (isAttachedToWindow()) {
                        m35 m35Var = (m35) this.b;
                        if (m35Var.i) {
                            m35Var.i = false;
                            m35Var.a();
                            sm3 sm3Var = m35Var.h;
                            HashSet hashSet = we6.n;
                            if (hashSet != null) {
                                hashSet.remove(sm3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof m35) {
                    this.b = (m35) drawable;
                    if (isAttachedToWindow()) {
                        m35 m35Var2 = (m35) this.b;
                        if (!m35Var2.i) {
                            m35Var2.i = true;
                            m35Var2.a();
                            sm3 sm3Var2 = new sm3(m35Var2, (byte) 13);
                            m35Var2.h = sm3Var2;
                            we6.a(sm3Var2);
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
