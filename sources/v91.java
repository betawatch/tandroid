// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v91 extends FrameLayout {
    public static final /* synthetic */ int E = 0;
    public final yva a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final xl4 s;
    public final SparseArray w;
    public final SparseArray x;
    public final /* synthetic */ y91 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v91(y91 y91Var, Context context) {
        super(context);
        this.y = y91Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        yva yvaVar = new yva(context);
        this.a = yvaVar;
        byte b = 2;
        byte b2 = 1;
        if (y91Var.f0 == 0 && y91Var.e0) {
            yvaVar.setOnLongClickListener(new yt(this, b2));
            yvaVar.setOnClickListener(new h6(this, b));
        }
        int i = gyb.c6;
        zv9 c0 = gyb.c0(gyb.v0(null, i, false), 2, -1);
        ezb M = izb.M(i);
        yvaVar.setBackground(c0);
        izb.j(yvaVar, c0, null, M, null);
        yvaVar.setTextSize(15);
        yvaVar.setTypeface(bm.o());
        yvaVar.setGravity(17);
        izb.W(yvaVar, gyb.A6, null);
        addView(yvaVar, l3f.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        xl4 xl4Var = new xl4(context, new t91(this, context));
        this.s = xl4Var;
        ((GestureDetector) xl4Var.b).setIsLongpressEnabled(y91Var.f0 == 0);
    }

    public final void a(int i, int i2, int i3, boolean z, boolean z2) {
        float f;
        float f2;
        final float f3;
        float f4;
        final float f5;
        SparseArray sparseArray = this.w;
        ValueAnimator valueAnimator = (ValueAnimator) sparseArray.get(i);
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float measuredWidth = getMeasuredWidth() / 7.0f;
        SparseArray sparseArray2 = this.x;
        x91 x91Var = (x91) sparseArray2.get(i);
        float f6 = 0.0f;
        if (x91Var != null) {
            float f7 = x91Var.a;
            f2 = x91Var.b;
            f3 = x91Var.c;
            f = f7;
        } else {
            f = (measuredWidth / 2.0f) + (i2 * measuredWidth);
            f2 = f;
            f3 = 0.0f;
        }
        if (z) {
            float f8 = measuredWidth / 2.0f;
            f4 = (i2 * measuredWidth) + f8;
            float f9 = (measuredWidth * i3) + f8;
            f6 = 1.0f;
            f5 = f9;
        } else {
            f4 = f;
            f5 = f2;
        }
        final x91 x91Var2 = new x91();
        x91Var2.a = f;
        x91Var2.b = f2;
        sparseArray2.put(i, x91Var2);
        if (!z2) {
            x91Var2.a = f4;
            x91Var2.b = f5;
            x91Var2.c = f6;
            invalidate();
            return;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(ew3.e);
        final float f10 = f4;
        final float f11 = f;
        final float f12 = f2;
        final float f13 = f6;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q91
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f14 = f10;
                float f15 = f11;
                float z3 = jo4.z(f14, f15, floatValue, f15);
                x91 x91Var3 = x91Var2;
                x91Var3.a = z3;
                float f16 = f5;
                float f17 = f12;
                x91Var3.b = jo4.z(f16, f17, floatValue, f17);
                float f18 = f13;
                float f19 = f3;
                x91Var3.c = jo4.z(f18, f19, floatValue, f19);
                v91.this.invalidate();
            }
        });
        duration.addListener(new u91(this, x91Var2, f10, f5, f13, i, z));
        duration.start();
        sparseArray.put(i, duration);
    }

    public final void b(float f) {
        if (this.n != null) {
            for (int i = 0; i < this.d; i++) {
                w91 w91Var = (w91) this.n.get(i, null);
                if (w91Var != null) {
                    float f2 = w91Var.m;
                    w91Var.l = jo4.z(w91Var.n, f2, f, f2);
                    float f3 = w91Var.j;
                    w91Var.i = jo4.z(w91Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                w91 w91Var = (w91) this.n.get(i3, null);
                if (w91Var != null) {
                    w91Var.m = w91Var.l;
                    int i4 = w91Var.h;
                    w91Var.n = (i4 < i || i4 > i2) ? 0.0f : 1.0f;
                    w91Var.j = w91Var.i;
                    if (i4 == i || i4 == i2) {
                        w91Var.k = 1.0f;
                    } else {
                        w91Var.k = 0.0f;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r != null) {
            for (int i = 0; i < this.r.size(); i++) {
                ((ImageReceiver) this.r.valueAt(i)).I();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r != null) {
            for (int i = 0; i < this.r.size(); i++) {
                ((ImageReceiver) this.r.valueAt(i)).K();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01fc  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        y91 y91Var;
        Paint paint;
        float f;
        int i2;
        int i3;
        int i4;
        float f2;
        float f3;
        float f4;
        Paint paint2;
        float f5;
        float f6;
        float f7;
        float f8;
        int i5;
        int i6;
        float f9;
        Path path;
        Path path2;
        Path path3;
        int i7;
        v91 v91Var = this;
        Canvas canvas2 = canvas;
        y91 y91Var2 = v91Var.y;
        Paint paint3 = y91Var2.x;
        fza fzaVar = y91Var2.n0;
        Paint paint4 = y91Var2.r;
        TextPaint textPaint = y91Var2.e;
        Paint paint5 = y91Var2.s;
        TextPaint textPaint2 = y91Var2.d;
        super.onDraw(canvas);
        int i8 = v91Var.e;
        float measuredWidth = v91Var.getMeasuredWidth() / 7.0f;
        float M = bm.M(52.0f);
        int M2 = bm.M(44.0f);
        int i9 = 0;
        while (true) {
            i = i8;
            if (i9 >= Math.ceil((v91Var.e + v91Var.d) / 7.0f)) {
                break;
            }
            float M3 = (M / 2.0f) + (i9 * M) + bm.M(44.0f);
            x91 x91Var = (x91) v91Var.x.get(i9);
            if (x91Var != null) {
                paint5.setColor(gyb.v0(null, gyb.Of, false));
                paint5.setAlpha((int) (x91Var.c * 40.8f));
                RectF rectF = bm.P;
                float f10 = M2 / 2.0f;
                i7 = M2;
                rectF.set(x91Var.a - f10, M3 - f10, x91Var.b + f10, M3 + f10);
                float M4 = bm.M(32.0f);
                canvas2.drawRoundRect(rectF, M4, M4, paint5);
            } else {
                i7 = M2;
            }
            i9++;
            i8 = i;
            M2 = i7;
        }
        int i10 = i;
        int i11 = 0;
        int i12 = 0;
        while (i11 < v91Var.d) {
            float f11 = (i10 * measuredWidth) + (measuredWidth / 2.0f);
            float M5 = (M / 2.0f) + (i12 * M) + bm.M(44.0f);
            int i13 = i10;
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            SparseArray sparseArray = v91Var.n;
            int i14 = i12;
            w91 w91Var = sparseArray != null ? (w91) sparseArray.get(i11, null) : null;
            int i15 = v91Var.h;
            int i16 = i11 + 1;
            if (currentTimeMillis < (i16 * 86400) + i15 || ((i4 = y91Var2.d0) > 0 && i4 > ((i11 + 2) * 86400) + i15)) {
                y91Var = y91Var2;
                paint = paint5;
                f = M;
                i2 = 0;
                int alpha = textPaint2.getAlpha();
                textPaint2.setAlpha((int) (alpha * 0.3f));
                canvas2.drawText(Integer.toString(i16), f11, bm.M(5.0f) + M5, textPaint2);
                textPaint2.setAlpha(alpha);
            } else {
                if (w91Var == null) {
                    f2 = f11;
                    y91Var = y91Var2;
                    paint = paint5;
                    f = M;
                    f3 = M5;
                } else if (w91Var.g) {
                    if (v91Var.r.get(i11) != null) {
                        float f12 = 0.0f;
                        if (y91Var2.G && !w91Var.f) {
                            w91Var.d = 0.0f;
                            f12 = 0.0f;
                            w91Var.e = Math.max(0.0f, ((v91Var.getY() + M5) / y91Var2.b.getMeasuredHeight()) * 150.0f);
                        }
                        float f13 = w91Var.e;
                        if (f13 > f12) {
                            float f14 = f13 - 16.0f;
                            w91Var.e = f14;
                            if (f14 < f12) {
                                w91Var.e = f12;
                            } else {
                                v91Var.invalidate();
                            }
                        }
                        if (w91Var.e >= f12) {
                            float f15 = w91Var.d;
                            if (f15 != 1.0f) {
                                float f16 = f15 + 0.07272727f;
                                w91Var.d = f16;
                                if (f16 > 1.0f) {
                                    f7 = 1.0f;
                                    w91Var.d = 1.0f;
                                } else {
                                    f7 = 1.0f;
                                    v91Var.invalidate();
                                }
                                f8 = w91Var.d;
                                if (f8 != f7) {
                                    canvas2.save();
                                    float f17 = (0.2f * f8) + 0.8f;
                                    canvas2.scale(f17, f17, f11, M5);
                                }
                                int i17 = i11;
                                int M6 = (int) (bm.M(7.0f) * w91Var.l);
                                if (w91Var.i < 0.01f) {
                                    y91Var = y91Var2;
                                    paint5.setColor(gyb.v0(null, gyb.X5, false));
                                    paint5.setAlpha((int) (w91Var.i * 255.0f));
                                    canvas2.drawCircle(f11, M5, bm.M(44.0f) / 2.0f, paint5);
                                    paint4.setColor(gyb.v0(null, gyb.Of, false));
                                    RectF rectF2 = bm.P;
                                    rectF2.set(f11 - (bm.M(44.0f) / 2.0f), M5 - (bm.M(44.0f) / 2.0f), (bm.M(44.0f) / 2.0f) + f11, (bm.M(44.0f) / 2.0f) + M5);
                                    i6 = i17;
                                    i5 = M6;
                                    f9 = f8;
                                    f = M;
                                    f4 = f11;
                                    f5 = M5;
                                    paint2 = paint5;
                                    canvas2 = canvas;
                                    canvas2.drawArc(rectF2, -90.0f, w91Var.i * 360.0f, false, paint4);
                                } else {
                                    i5 = M6;
                                    y91Var = y91Var2;
                                    paint2 = paint5;
                                    f = M;
                                    i6 = i17;
                                    f5 = M5;
                                    f9 = f8;
                                    f4 = f11;
                                }
                                ((ImageReceiver) v91Var.r.get(i6)).setAlpha(w91Var.d);
                                ((ImageReceiver) v91Var.r.get(i6)).i0(f4 - ((bm.M(44.0f) - i5) / 2.0f), f5 - ((bm.M(44.0f) - i5) / 2.0f), bm.M(44.0f) - i5, bm.M(44.0f) - i5);
                                ((ImageReceiver) v91Var.r.get(i6)).h(canvas2, null);
                                if (v91Var.n.get(i6) != null && ((w91) v91Var.n.get(i6)).a != null && ((w91) v91Var.n.get(i6)).a.u2()) {
                                    float M7 = (bm.M(44.0f) - i5) / 2.0f;
                                    path = y91Var.m0;
                                    path.rewind();
                                    path2 = y91Var.m0;
                                    path2.addCircle(f4, f5, M7, Path.Direction.CW);
                                    canvas2.save();
                                    path3 = y91Var.m0;
                                    canvas2.clipPath(path3);
                                    fzaVar.h(hp2.o(-1, (int) (82.875f * w91Var.d)));
                                    fzaVar.setBounds((int) (f4 - M7), (int) (f5 - M7), (int) (f4 + M7), (int) (M7 + f5));
                                    fzaVar.draw(canvas2);
                                    v91Var.invalidate();
                                    canvas2.restore();
                                }
                                paint3.setColor(hp2.o(-16777216, (int) (w91Var.d * 80.0f)));
                                canvas2.drawCircle(f4, f5, (bm.M(44.0f) - i5) / 2.0f, paint3);
                                w91Var.f = true;
                                if (f8 != f7) {
                                    canvas2.restore();
                                }
                                f6 = f9;
                            }
                        }
                        f7 = 1.0f;
                        f8 = w91Var.d;
                        if (f8 != f7) {
                        }
                        int i172 = i11;
                        int M62 = (int) (bm.M(7.0f) * w91Var.l);
                        if (w91Var.i < 0.01f) {
                        }
                        ((ImageReceiver) v91Var.r.get(i6)).setAlpha(w91Var.d);
                        ((ImageReceiver) v91Var.r.get(i6)).i0(f4 - ((bm.M(44.0f) - i5) / 2.0f), f5 - ((bm.M(44.0f) - i5) / 2.0f), bm.M(44.0f) - i5, bm.M(44.0f) - i5);
                        ((ImageReceiver) v91Var.r.get(i6)).h(canvas2, null);
                        if (v91Var.n.get(i6) != null) {
                            float M72 = (bm.M(44.0f) - i5) / 2.0f;
                            path = y91Var.m0;
                            path.rewind();
                            path2 = y91Var.m0;
                            path2.addCircle(f4, f5, M72, Path.Direction.CW);
                            canvas2.save();
                            path3 = y91Var.m0;
                            canvas2.clipPath(path3);
                            fzaVar.h(hp2.o(-1, (int) (82.875f * w91Var.d)));
                            fzaVar.setBounds((int) (f4 - M72), (int) (f5 - M72), (int) (f4 + M72), (int) (M72 + f5));
                            fzaVar.draw(canvas2);
                            v91Var.invalidate();
                            canvas2.restore();
                        }
                        paint3.setColor(hp2.o(-16777216, (int) (w91Var.d * 80.0f)));
                        canvas2.drawCircle(f4, f5, (bm.M(44.0f) - i5) / 2.0f, paint3);
                        w91Var.f = true;
                        if (f8 != f7) {
                        }
                        f6 = f9;
                    } else {
                        f4 = f11;
                        y91Var = y91Var2;
                        paint2 = paint5;
                        f = M;
                        f5 = M5;
                        f6 = 1.0f;
                    }
                    if (f6 != 1.0f) {
                        int alpha2 = textPaint2.getAlpha();
                        textPaint2.setAlpha((int) ((1.0f - f6) * alpha2));
                        canvas2.drawText(Integer.toString(i16), f4, f5 + bm.M(5.0f), textPaint2);
                        textPaint2.setAlpha(alpha2);
                        int alpha3 = textPaint2.getAlpha();
                        textPaint.setAlpha((int) (alpha3 * f6));
                        canvas2.drawText(Integer.toString(i16), f4, f5 + bm.M(5.0f), textPaint);
                        textPaint.setAlpha(alpha3);
                    } else {
                        canvas2.drawText(Integer.toString(i16), f4, f5 + bm.M(5.0f), textPaint);
                    }
                    paint = paint2;
                    i2 = 0;
                } else {
                    f2 = f11;
                    y91Var = y91Var2;
                    Paint paint6 = paint5;
                    f = M;
                    f3 = M5;
                    if (w91Var.i >= 0.01f) {
                        paint = paint6;
                        paint.setColor(gyb.v0(null, gyb.X5, false));
                        paint.setAlpha((int) (w91Var.i * 255.0f));
                        canvas2.drawCircle(f2, f3, bm.M(44.0f) / 2.0f, paint);
                        int i18 = gyb.Of;
                        paint4.setColor(gyb.v0(null, i18, false));
                        RectF rectF3 = bm.P;
                        rectF3.set(f2 - (bm.M(44.0f) / 2.0f), f3 - (bm.M(44.0f) / 2.0f), (bm.M(44.0f) / 2.0f) + f2, (bm.M(44.0f) / 2.0f) + f3);
                        canvas2.drawArc(rectF3, -90.0f, w91Var.i * 360.0f, false, paint4);
                        int M8 = (int) (bm.M(7.0f) * w91Var.i);
                        i2 = 0;
                        paint.setColor(gyb.v0(null, i18, false));
                        paint.setAlpha((int) (w91Var.i * 255.0f));
                        canvas2.drawCircle(f2, f3, (bm.M(44.0f) - M8) / 2.0f, paint);
                        float f18 = w91Var.i;
                        if (f18 != 1.0f) {
                            int alpha4 = textPaint2.getAlpha();
                            textPaint2.setAlpha((int) ((1.0f - f18) * alpha4));
                            canvas2.drawText(Integer.toString(i16), f2, bm.M(5.0f) + f3, textPaint2);
                            textPaint2.setAlpha(alpha4);
                            int alpha5 = textPaint2.getAlpha();
                            textPaint.setAlpha((int) (alpha5 * f18));
                            canvas2.drawText(Integer.toString(i16), f2, bm.M(5.0f) + f3, textPaint);
                            textPaint.setAlpha(alpha5);
                        } else {
                            canvas2.drawText(Integer.toString(i16), f2, f3 + bm.M(5.0f), textPaint);
                        }
                    } else {
                        paint = paint6;
                    }
                }
                i2 = 0;
                canvas2.drawText(Integer.toString(i16), f2, f3 + bm.M(5.0f), textPaint2);
            }
            i10 = i13 + 1;
            if (i10 >= 7) {
                i3 = i14 + 1;
                i10 = i2;
            } else {
                i3 = i14;
            }
            paint5 = paint;
            y91Var2 = y91Var;
            i11 = i16;
            M = f;
            i12 = i3;
            v91Var = this;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M((this.f * 52) + 44), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
