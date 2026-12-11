// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zqc extends View {
    public yqc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public ysb e;
    public boolean f;
    public nka h;
    public final fn n;
    public final /* synthetic */ brc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqc(brc brcVar, Context context) {
        super(context);
        this.r = brcVar;
        this.c = new RectF();
        this.n = new fn(360L, this, r63.h);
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
        ysb ysbVar;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        Canvas canvas2;
        int i13;
        brc brcVar = this.r;
        TextPaint textPaint2 = brcVar.d;
        TextPaint textPaint3 = brcVar.e;
        Paint paint = brcVar.f;
        ewb ewbVar = brcVar.k0;
        TextPaint textPaint4 = brcVar.c;
        canvas.save();
        float d = this.n.d(this.f);
        if (d > 0.0f) {
            if (this.h == null) {
                this.h = new nka(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.h.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        int i14 = this.a.a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = brc.u0;
        }
        int i16 = brcVar.N;
        int i17 = brcVar.H;
        if (i16 != -1) {
            i = i16;
        } else {
            i = i17;
            i17 = brcVar.i0;
        }
        if (i14 == i) {
            int i18 = brcVar.R;
            f = 0.0f;
            i3 = brcVar.S;
            i4 = jwb.T9;
            i5 = jwb.U9;
            i6 = i18;
            i2 = i3;
        } else {
            f = 0.0f;
            i2 = brcVar.S;
            i3 = brcVar.R;
            i4 = jwb.U9;
            i5 = jwb.T9;
            i6 = i2;
        }
        int i19 = i5;
        int i20 = i4;
        if (brcVar.F == 9) {
            textPaint4.setColor(jwb.w0(i2, ewbVar));
        } else if ((brcVar.K || i16 != -1) && (i14 == i || i14 == i17)) {
            textPaint4.setColor(vo2.f(brcVar.L, jwb.w0(i3, ewbVar), jwb.w0(i6, ewbVar)));
        } else {
            textPaint4.setColor(jwb.w0(i6, ewbVar));
        }
        this.a.getClass();
        if (this.a.a != Integer.MAX_VALUE) {
            if (brcVar.n) {
                float M = am.M(20.0f);
                int i21 = brc.u0;
                i7 = (int) ((M * f) + f);
                int i22 = this.a.c;
                if (i7 == 0) {
                    int i23 = brc.u0;
                    i8 = am.M(f) + i7;
                } else {
                    i8 = 0;
                }
                this.b = i22 + i8;
                int measuredWidth = (getMeasuredWidth() - this.b) / 2;
                charSequence = this.a.b;
                if ((charSequence == null || this.d == null) && TextUtils.equals(charSequence, this.d)) {
                    i9 = 2;
                } else {
                    yqc yqcVar = this.a;
                    i9 = 2;
                    CharSequence m = ay3.m(yqcVar.b, textPaint4.getFontMetricsInt(), false, null, 0);
                    yqcVar.b = m;
                    this.d = m;
                    ysb ysbVar2 = this.e;
                    if (ysbVar2 != null) {
                        an.release(ysbVar2.j, ysbVar2.k);
                    }
                    ysb ysbVar3 = new ysb(this.d, textPaint4.getTextSize() / am.p, textPaint4.getTypeface());
                    ysbVar3.q(this);
                    this.e = ysbVar3;
                }
                ysbVar = this.e;
                if (ysbVar == null) {
                    ysbVar.p = am.M(400.0f);
                    float measuredHeight = getMeasuredHeight() / 2;
                    int i24 = i17;
                    int color = textPaint4.getColor();
                    i11 = measuredWidth;
                    int i25 = i9;
                    textPaint = textPaint4;
                    i10 = i25;
                    i12 = i24;
                    ysbVar.c(measuredWidth, measuredHeight, 1.0f, color, canvas);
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
                    if (brcVar.n) {
                        textPaint2.setColor(jwb.w0(brcVar.U, ewbVar));
                        if (jwb.f1(i20) && jwb.f1(i19)) {
                            int w0 = jwb.w0(i20, ewbVar);
                            if ((brcVar.K || brcVar.M != -1) && ((i13 = this.a.a) == i || i13 == i12)) {
                                paint.setColor(vo2.f(brcVar.L, jwb.w0(i19, ewbVar), w0));
                            } else {
                                paint.setColor(w0);
                            }
                        } else {
                            paint.setColor(textPaint.getColor());
                        }
                        int M2 = am.M(6.0f) + i11 + this.a.c;
                        int E = zr8.E(20.0f, getMeasuredHeight(), i10);
                        if (this.a.a != Integer.MAX_VALUE) {
                            if (brcVar.n) {
                                int i27 = brc.u0;
                                paint.setAlpha(0);
                                float M3 = am.M(20.0f) + E;
                                RectF rectF = this.c;
                                rectF.set(M2, E, M2 + i7, M3);
                                float f2 = am.p * 11.5f;
                                canvas2.drawRoundRect(rectF, f2, f2, paint);
                                if (this.a.a != Integer.MAX_VALUE) {
                                    if (brcVar.n) {
                                        textPaint3.setColor(textPaint2.getColor());
                                        int i28 = brc.u0;
                                        textPaint3.setAlpha(0);
                                        float M4 = am.M(3.0f);
                                        canvas2.drawLine(rectF.centerX() - M4, rectF.centerY() - M4, rectF.centerX() + M4, rectF.centerY() + M4, textPaint3);
                                        canvas.drawLine(rectF.centerX() - M4, rectF.centerY() + M4, rectF.centerX() + M4, rectF.centerY() - M4, textPaint3);
                                    } else {
                                        int i29 = brc.u0;
                                    }
                                }
                            } else {
                                int i30 = brc.u0;
                            }
                        }
                        paint.setAlpha(ru7.d4);
                        float M32 = am.M(20.0f) + E;
                        RectF rectF2 = this.c;
                        rectF2.set(M2, E, M2 + i7, M32);
                        float f22 = am.p * 11.5f;
                        canvas2.drawRoundRect(rectF2, f22, f22, paint);
                        if (this.a.a != Integer.MAX_VALUE) {
                        }
                    } else {
                        int i31 = brc.u0;
                    }
                }
                if (this.a.a != Integer.MAX_VALUE) {
                    int i32 = brc.u0;
                }
                canvas.restore();
            }
            int i33 = brc.u0;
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
        ysbVar = this.e;
        if (ysbVar == null) {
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
        yqc yqcVar = this.a;
        accessibilityNodeInfo.setSelected((yqcVar == null || (i = this.r.H) == -1 || yqcVar.a != i) ? false : true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        yqc yqcVar = this.a;
        brc brcVar = this.r;
        setMeasuredDimension(am.M(brcVar.r << 1) + yqcVar.a(brcVar.c) + brcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
