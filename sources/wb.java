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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(LaunchActivity launchActivity, jb5 jb5Var) {
        super(launchActivity);
        this.a = (byte) 17;
        this.b = jb5Var;
        jq7.i(this);
        setOnClickListener(new sf3(this, launchActivity, (byte) 26));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 9:
                in0 in0Var = ((r92) this.b).P;
                if (in0Var != null) {
                    in0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 17:
                super.dispatchDraw(canvas);
                jb5 jb5Var = (jb5) this.b;
                if (jb5Var != null && jb5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 21:
                super.dispatchDraw(canvas);
                zz5 zz5Var = ((ue8) this.b).A0;
                if (zz5Var != null) {
                    zz5Var.d(canvas);
                    break;
                }
                break;
            case 26:
                super.dispatchDraw(canvas);
                l08 l08Var = ((j8b) this.b).s0;
                if (l08Var != null) {
                    l08Var.d(canvas);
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
                ((tre) this.b).e(canvas, (getMeasuredWidth() - ((tre) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                g05 g05Var = (g05) this.b;
                if (g05Var != null && !g05Var.i) {
                    g05Var.i = true;
                    g05Var.a();
                    ik3 ik3Var = new ik3(g05Var, (byte) 13);
                    g05Var.h = ik3Var;
                    a3i.a(ik3Var);
                    break;
                }
                break;
            case 17:
                super.onAttachedToWindow();
                jb5 jb5Var = (jb5) this.b;
                if (jb5Var != null) {
                    jb5Var.g = this;
                    int i = 0;
                    while (true) {
                        kb5[] kb5VarArr = jb5Var.c;
                        if (i >= kb5VarArr.length) {
                            break;
                        } else {
                            kb5 kb5Var = kb5VarArr[i];
                            kb5Var.i.add(this);
                            kb5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 25:
                super.onAttachedToWindow();
                ((hy7) this.b).f = true;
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
                g05 g05Var = (g05) this.b;
                if (g05Var != null && g05Var.i) {
                    g05Var.i = false;
                    g05Var.a();
                    ik3 ik3Var = g05Var.h;
                    HashSet hashSet = a3i.n;
                    if (hashSet != null) {
                        hashSet.remove(ik3Var);
                        break;
                    }
                }
                break;
            case 17:
                super.onDetachedFromWindow();
                jb5 jb5Var = (jb5) this.b;
                if (jb5Var != null && jb5Var.g != this) {
                    while (true) {
                        kb5[] kb5VarArr = jb5Var.c;
                        if (i >= kb5VarArr.length) {
                            jb5Var.g = null;
                            break;
                        } else {
                            kb5 kb5Var = kb5VarArr[i];
                            kb5Var.i.remove(this);
                            kb5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 25:
                super.onDetachedFromWindow();
                ((hy7) this.b).f = false;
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
                    int M = pm.M(4.0f) + s98.w(6.0f, b - 1, pm.M(7.0f) * b);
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
                xs0 xs0Var = (xs0) this.b;
                canvas.drawColor(xs0Var.s);
                if (xs0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 10:
                super.onDraw(canvas);
                jo2 jo2Var = (jo2) this.b;
                j45 j45Var = jo2Var.D1;
                float max2 = Math.max(jo2Var.k1.e, jo2Var.l1.e);
                j45 j45Var2 = jo2Var.C1;
                j45Var2.c(pm.M(42.0f) + jo2Var.N1.b, 0);
                j45Var2.setBounds(0, 0, getWidth(), pm.M(56.0f) + jo2Var.N1.b);
                int i3 = eve.U6;
                j45Var2.b(eve.q1(pm.V1(1.0f, 0.8f, max2), eve.u0(i3, jo2Var.K0)));
                j45Var2.draw(canvas);
                float f2 = jo2Var.G1 ? 1.0f : max2;
                int Y1 = pm.Y1(f2, pm.M(48.0f) + jo2Var.N1.d, 0);
                int Y12 = pm.Y1(f2, pm.M(72.0f), 0) + jo2Var.N1.d;
                float V1 = pm.V1(0.8f, pm.T0(jo2Var.N1.d), f2);
                j45Var.c(0, Y1);
                j45Var.setBounds(0, getHeight() - Y12, getWidth(), getHeight());
                j45Var.b(eve.q1(V1, eve.u0(i3, jo2Var.K0)));
                j45Var.draw(canvas);
                break;
            case 11:
                if (((m03) this.b).T1) {
                    canvas.drawRect(r2.v0, 0.0f, getMeasuredWidth() - r2.v0, 1.0f, eve.h0);
                    break;
                }
                break;
            case 12:
                cn cnVar = ((fg3) this.b).r4;
                cnVar.setBounds(0, 0, getWidth(), getHeight());
                cnVar.draw(canvas);
                break;
            case 22:
                super.onDraw(canvas);
                u56 u56Var = (u56) this.b;
                if (u56Var.j2 - u56Var.i2 > 1) {
                    Paint V0 = eve.V0(u56Var.K0);
                    if (V0 == null) {
                        V0 = eve.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    break;
                }
                break;
            case 23:
                canvas.drawColor(eve.u0(eve.Y6, ((mj7) this.b).K0));
                break;
            case 27:
                ja8 ja8Var = (ja8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, ja8Var.c.size())));
                TextPaint textPaint = ja8Var.Y;
                int max3 = Math.max(pm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), pm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(eve.v0(null, eve.w5, false));
                Paint paint = ja8Var.a0;
                paint.setColor(eve.v0(null, eve.b5, false));
                RectF rectF = ja8Var.Z;
                int i4 = max3 / 2;
                rectF.set(measuredWidth - i4, 0.0f, i4 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paint);
                paint.setColor(eve.v0(null, eve.v5, false));
                rectF.set(pm.M(2.0f) + r10, pm.M(2.0f), r6 - pm.M(2.0f), getMeasuredHeight() - pm.M(2.0f));
                canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), pm.M(16.2f), textPaint);
                break;
            case 28:
                wb8 wb8Var = (wb8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, wb8Var.c.size())));
                TextPaint textPaint2 = wb8Var.l0;
                int max4 = Math.max(pm.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), pm.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(eve.v0(null, eve.w5, false));
                Paint paint2 = wb8Var.n0;
                paint2.setColor(eve.v0(null, wb8Var.y0, false));
                RectF rectF2 = wb8Var.m0;
                int i5 = max4 / 2;
                rectF2.set(measuredWidth2 - i5, 0.0f, i5 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), paint2);
                paint2.setColor(eve.v0(null, eve.v5, false));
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
                xs0 xs0Var = (xs0) this.b;
                if (xs0Var.J) {
                    xs0Var.e.m(motionEvent, true);
                }
                return xs0Var.J;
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
                h66 h66Var = ((wp0) ((d83) this.b).e).J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, h66Var instanceof qe4 ? ((qe4) h66Var).J : 0), TLObject.FLAG_30));
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                xs0 xs0Var = (xs0) this.b;
                int height = xs0Var.getHeight();
                w9g w9gVar = xs0Var.e;
                r9g r9gVar = w9gVar.p;
                if (r9gVar == null || (round = r9gVar.h) <= 0) {
                    round = Math.round(w9gVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 4:
                nz0 nz0Var = (nz0) this.b;
                int i7 = nz0Var.p1;
                int M2 = (i7 == 0 ? pm.M(300.0f) : (int) (i7 * nz0Var.t1)) - (((nz0Var.z1 - nz0Var.A1) - nz0Var.B1) - nz0Var.C1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 6:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((p52) this.b).y.b0, TLObject.FLAG_30));
                break;
            case 7:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((s62) ((st) this.b).e).g1);
                break;
            case 8:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((l72) ((xs) this.b).d).Q, TLObject.FLAG_30));
                break;
            case 15:
                i45 i45Var = (i45) this.b;
                if (i45Var.L) {
                    i4 = (i45Var.x0().getMeasuredHeight() + i45Var.M) - pm.M(16.0f);
                    i45Var.N = i4;
                } else {
                    int M3 = pm.M(140.0f) + i45Var.M;
                    if (pm.M(24.0f) + i45Var.H.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (pm.M(24.0f) + i45Var.H.getMeasuredHeight()) - i45Var.P);
                    }
                    i4 = M3;
                    i45Var.N = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                i45Var.N = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 17:
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(38.0f));
                break;
            case 18:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((tre) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((tre) this.b).h()), pm.M(26.0f)), TLObject.FLAG_30));
                break;
            case 19:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f) + ((su5) this.b).c.h2, TLObject.FLAG_30));
                break;
            case 20:
                int M4 = pm.M(48.0f);
                xu5 xu5Var = (xu5) ((o22) this.b).r;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + xu5Var.h2 + xu5Var.n2, TLObject.FLAG_30));
                break;
            case 25:
                ((View) getParent()).getMeasuredHeight();
                hy7 hy7Var = (hy7) this.b;
                Integer num = hy7Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    hy7Var.h = i5;
                } else {
                    hy7Var.h = 0;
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
                xs0 xs0Var = (xs0) this.b;
                return xs0Var.J && xs0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 5:
                super.setAlpha(f);
                View view = ((h91) ((l31) this.b).c).y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 13:
                super.setAlpha(f);
                View view2 = ((dk3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 16:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((vb5) this.b).E0();
                    break;
                }
                break;
            case 24:
                super.setAlpha(f);
                View view3 = ((eo7) this.b).fragmentView;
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
                if (((g05) this.b) != null) {
                    if (isAttachedToWindow()) {
                        g05 g05Var = (g05) this.b;
                        if (g05Var.i) {
                            g05Var.i = false;
                            g05Var.a();
                            ik3 ik3Var = g05Var.h;
                            HashSet hashSet = a3i.n;
                            if (hashSet != null) {
                                hashSet.remove(ik3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof g05) {
                    this.b = (g05) drawable;
                    if (isAttachedToWindow()) {
                        g05 g05Var2 = (g05) this.b;
                        if (!g05Var2.i) {
                            g05Var2.i = true;
                            g05Var2.a();
                            ik3 ik3Var2 = new ik3(g05Var2, (byte) 13);
                            g05Var2.h = ik3Var2;
                            a3i.a(ik3Var2);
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
                nz0 nz0Var = (nz0) this.b;
                int i = nz0.Q1;
                nz0Var.b.invalidate();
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
    public wb(nz0 nz0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.b = nz0Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
