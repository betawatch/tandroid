// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w5d extends View {
    public v5d a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public z4c e;
    public boolean f;
    public rva h;
    public final io n;
    public final /* synthetic */ y5d r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5d(y5d y5dVar, Context context) {
        super(context);
        this.r = y5dVar;
        this.c = new RectF();
        this.n = new io(360L, this, m93.h);
    }

    @Override // android.view.View
    public int getId() {
        return this.a.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        CharSequence charSequence;
        int i9;
        z4c z4cVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        y5d y5dVar = this.r;
        TextPaint textPaint2 = y5dVar.d;
        TextPaint textPaint3 = y5dVar.e;
        Paint paint = y5dVar.f;
        h8c h8cVar = y5dVar.n0;
        TextPaint textPaint4 = y5dVar.c;
        canvas.save();
        float e = this.n.e(this.f);
        if (e > 0.0f) {
            if (this.h == null) {
                this.h = new rva(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, e);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = y5d.x0;
        }
        int i16 = y5dVar.Q;
        int i17 = y5dVar.K;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = y5dVar.l0;
        }
        if (i14 == i) {
            int i18 = y5dVar.U;
            f = 0.0f;
            i3 = y5dVar.V;
            i4 = l8c.N9;
            i5 = l8c.O9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = y5dVar.V;
            i3 = y5dVar.U;
            i4 = l8c.O9;
            i5 = l8c.N9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (y5dVar.I == 9) {
            textPaint4.setColor(l8c.u0(i2, h8cVar));
        } else if ((y5dVar.N || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(or2.f(y5dVar.O, l8c.u0(i3, h8cVar), l8c.u0(i6, h8cVar)));
        } else {
            textPaint4.setColor(l8c.u0(i6, h8cVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (y5dVar.n) {
                float M = cn.M(20.0f);
                int i21 = y5d.x0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = y5d.x0;
                    i8 = cn.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    v5d v5dVar = this.a;
                    i9 = 2;
                    CharSequence m = u24.m(v5dVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    v5dVar.b = m;
                    this.d = m;
                    z4c z4cVar2 = this.e;
                    if (z4cVar2 != null) {
                        co.release(z4cVar2.j, z4cVar2.k);
                    }
                    z4c z4cVar3 = new z4c(this.d, textPaint4.getTextSize() / cn.p, textPaint4.getTypeface());
                    z4cVar3.q(this);
                    this.e = z4cVar3;
                }
                z4cVar = this.e;
                if (z4cVar == null) {
                    z4cVar.p = cn.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    z4cVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
                    canvas2 = canvas;
                } else {
                    int i26 = i9;
                    textPaint = textPaint4;
                    i10 = i26;
                    i11 = measuredWidth;
                    i12 = i17;
                    canvas2 = canvas;
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    if (y5dVar.n) {
                        textPaint2.setColor(l8c.u0(y5dVar.a0, h8cVar));
                        if (l8c.e1(i20) && l8c.e1(i19)) {
                            int u0 = l8c.u0(i20, h8cVar);
                            if ((y5dVar.N || y5dVar.P != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(or2.f(y5dVar.O, l8c.u0(i19, h8cVar), u0));
                            } else {
                                paint.setColor(u0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = cn.M(6.0f) + i11 + this.a.c;
                        int E = j19.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (y5dVar.n) {
                                int i27 = y5d.x0;
                                paint.setAlpha(0);
                                float M3 = cn.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = cn.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (y5dVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = y5d.x0;
                                        textPaint3.setAlpha(0);
                                        float M4 = cn.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = y5d.x0;
                                    }
                                }
                            } else {
                                int i30 = y5d.x0;
                            }
                        }
                        paint.setAlpha(j38.d4);
                        float M32 = cn.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = cn.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = y5d.x0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = y5d.x0;
                }
                canvas.restore();
            }
            int i33 = y5d.x0;
        }
        i7 = 0;
        int i222 = this.a.c;
        if (i7 == 0) {
        }
        this.b = i222 + i8;
        int measuredWidth2 = (getMeasuredWidth() - this.b) / 2;
        charSequence = this.a.b;
        if (charSequence == null) {
        }
        i9 = 2;
        z4cVar = this.e;
        if (z4cVar == null) {
        }
        if (this.a.a != Integer.MAX_VALUE) {
        }
        if (this.a.a != Integer.MAX_VALUE) {
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        v5d v5dVar = this.a;
        accessibilityNodeInfo.setSelected((v5dVar == null || (i = this.r.K) == -1 || v5dVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        v5d v5dVar = this.a;
        y5d y5dVar = this.r;
        setMeasuredDimension(cn.M(y5dVar.r << 1) + v5dVar.a(y5dVar.c) + y5dVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
