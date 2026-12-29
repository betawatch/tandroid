// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ygb extends View implements gke {
    private Path H;
    public final boolean I;
    public int J;
    public int K;
    public float L;
    public boolean M;
    public ValueAnimator N;
    public final /* synthetic */ zgb O;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final xgb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ygb(zgb zgbVar, Context context) {
        super(context);
        this.O = zgbVar;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        this.r = new xgb[]{new xgb(this), null};
        this.s = 0;
        this.H = new Path();
        this.I = true;
        this.M = false;
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(nm.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(nm.o());
        textPaint2.setTextSize(nm.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, nm.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT < 24) {
            return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
        if (fj6.a0) {
            alignment = mab.a();
        } else {
            Layout.Alignment[] alignmentArr = mab.a;
            alignment = alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL;
        }
        return hyphenationFrequency.setAlignment(alignment).build();
    }

    public final void b(CharSequence charSequence, ugb ugbVar, ugb ugbVar2, boolean z, boolean z2) {
        if (charSequence == null) {
            charSequence = "";
        }
        xgb[] xgbVarArr = this.r;
        CharSequence charSequence2 = xgbVarArr[0].n;
        Pattern pattern = zz6.X1;
        if ((charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) ? false : zz6.N(zz6.e0(t9f.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), zz6.e0(t9f.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true))) {
            xgb xgbVar = xgbVarArr[0];
            if (xgbVar.o == ugbVar && xgbVar.p == ugbVar2) {
                xgbVar.q = z;
                invalidate();
                return;
            }
        }
        this.y = false;
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M = false;
        if (!z2) {
            xgbVarArr[0].g(charSequence, ugbVar, ugbVar2);
            xgbVarArr[0].q = z;
            invalidate();
            this.L = 0.0f;
            return;
        }
        if (xgbVarArr[1] == null) {
            xgbVarArr[1] = new xgb(this);
        }
        xgb xgbVar2 = xgbVarArr[1];
        xgb xgbVar3 = xgbVarArr[0];
        xgbVar2.g(xgbVar3.n, xgbVar3.o, xgbVar3.p);
        xgb xgbVar4 = xgbVarArr[1];
        xgb xgbVar5 = xgbVarArr[0];
        xgbVar4.q = xgbVar5.q;
        xgbVar4.r.f(true, xgbVar5.r.c);
        xgbVarArr[0].g(charSequence, ugbVar, ugbVar2);
        xgb xgbVar6 = xgbVarArr[0];
        xgbVar6.q = z;
        xgbVar6.r.f(true, 0.0f);
        this.L = 1.0f;
        ValueAnimator valueAnimator2 = this.N;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.M = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new f8a(this, (byte) 29));
        this.N.addListener(new eza(this, (byte) 9));
        this.N.setDuration(180L);
        this.N.setInterpolator(i63.g);
        this.N.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01ce A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01f9  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r8v14, types: [ugb] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        xgb[] xgbVarArr;
        xgb xgbVar;
        ?? r13;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        Layout staticTextLayout;
        xgb xgbVar2;
        xgb xgbVar3;
        boolean contains;
        ?? r132;
        ugb ugbVar;
        boolean z5;
        zgb zgbVar = this.O;
        hke hkeVar = zgbVar.c0;
        if (motionEvent.getAction() == 0) {
            zgbVar.j0 = motionEvent.getX();
            zgbVar.k0 = motionEvent.getY();
        }
        zgbVar.l0 = motionEvent.getX();
        zgbVar.m0 = motionEvent.getY();
        if (this.w != null) {
            RectF rectF = nm.P;
            float f = this.n;
            rectF.set(f, this.h, r4.getWidth() + f, this.h + this.w.getHeight());
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                z = false;
                xgbVarArr = this.r;
                xgbVar = xgbVarArr[0];
                if (xgbVar != null || (ugbVar = xgbVar.o) == null) {
                    r13 = 0;
                    z2 = false;
                    i = 0;
                } else {
                    i = nm.M(8.0f) + ugbVar.b();
                    RectF rectF2 = nm.P;
                    int i2 = this.J;
                    int i3 = this.K;
                    ugb ugbVar2 = xgbVarArr[0].o;
                    rectF2.set(i2, i3, i2 + ugbVar2.x, ugbVar2.b() + i3);
                    z2 = rectF2.contains(motionEvent.getX(), motionEvent.getY());
                    if (z2) {
                        z = false;
                    }
                    if (motionEvent.getAction() == 0 && z2) {
                        xgbVarArr[0].o.e(motionEvent.getX(), motionEvent.getY(), true);
                        r13 = 0;
                    } else if (motionEvent.getAction() == 2) {
                        ugb ugbVar3 = xgbVarArr[0].o;
                        if (ugbVar3.i.i && !z2) {
                            r13 = 0;
                            ugbVar3.e(motionEvent.getX(), motionEvent.getY(), false);
                        }
                        r13 = 0;
                    } else {
                        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                            if (motionEvent.getAction() == 1 && z2) {
                                z5 = false;
                                z5 = false;
                                ugb ugbVar4 = xgbVarArr[0].o;
                                if (ugbVar4.i.i) {
                                    zgbVar.I(ugbVar4);
                                }
                            } else {
                                z5 = false;
                            }
                            xgbVarArr[z5 ? 1 : 0].o.e(motionEvent.getX(), motionEvent.getY(), z5);
                            r13 = z5;
                        }
                        r13 = 0;
                    }
                }
                if (!z2 && (xgbVar3 = xgbVarArr[r13]) != null && xgbVar3.p != null) {
                    RectF rectF3 = nm.P;
                    float f2 = this.J;
                    float Y1 = (nm.Y1(this.x, xgbVar3.m, xgbVar3.l) + this.K) - xgbVarArr[0].p.b();
                    int i4 = this.J;
                    xgb xgbVar4 = xgbVarArr[0];
                    rectF3.set(f2, Y1, i4 + xgbVar4.p.x, nm.Y1(this.x, xgbVar4.m, xgbVar4.l) + this.K);
                    contains = rectF3.contains(motionEvent.getX(), motionEvent.getY());
                    if (contains) {
                        z = false;
                    }
                    if (motionEvent.getAction() != 0 && contains) {
                        xgbVarArr[0].p.e(motionEvent.getX(), motionEvent.getY(), true);
                    } else if (motionEvent.getAction() != 2) {
                        ugb ugbVar5 = xgbVarArr[0].p;
                        if (ugbVar5.i.i && !contains) {
                            ugbVar5.e(motionEvent.getX(), motionEvent.getY(), false);
                        }
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        if (motionEvent.getAction() == 1 && contains) {
                            r132 = 0;
                            r132 = 0;
                            ugb ugbVar6 = xgbVarArr[0].p;
                            if (ugbVar6.i.i) {
                                zgbVar.I(ugbVar6);
                            }
                        } else {
                            r132 = 0;
                        }
                        xgbVarArr[r132].p.e(motionEvent.getX(), motionEvent.getY(), r132);
                    }
                    if (contains) {
                        return true;
                    }
                }
                if (z && (zgbVar.y0 || (xgbVar2 = xgbVarArr[0]) == null || xgbVar2.g == null)) {
                    float f3 = this.J;
                    float f4 = this.K + i;
                    Rect rect = hkeVar.B;
                    ygb ygbVar = hkeVar.p0;
                    staticTextLayout = ygbVar.getStaticTextLayout();
                    if (staticTextLayout != null) {
                        rect.setEmpty();
                        hkeVar.X = null;
                    } else {
                        hkeVar.X = ygbVar;
                        int i5 = (int) f3;
                        hkeVar.c = i5;
                        int i6 = (int) f4;
                        hkeVar.d = i6;
                        wk2 wk2Var = hkeVar.a0;
                        wk2Var.d = staticTextLayout;
                        wk2Var.c = f3;
                        wk2Var.b = f4;
                        wk2Var.a = 0;
                        rect.set(i5, i6, (int) (f3 + staticTextLayout.getWidth()), (int) (f4 + staticTextLayout.getHeight()));
                    }
                    hkeVar.L(motionEvent);
                }
                if (hkeVar.w() && z && this.I) {
                    z4 = false;
                    if (((GestureDetector) ((cf3) xgbVarArr[0].k.d).b).onTouchEvent(motionEvent)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        hkeVar.e(false);
                        return true;
                    }
                    z3 = true;
                } else {
                    z3 = true;
                    z4 = false;
                }
                return (super.dispatchTouchEvent(motionEvent) || z2) ? z3 : z4;
            }
        }
        z = true;
        xgbVarArr = this.r;
        xgbVar = xgbVarArr[0];
        if (xgbVar != null) {
        }
        r13 = 0;
        z2 = false;
        i = 0;
        if (!z2) {
            RectF rectF32 = nm.P;
            float f22 = this.J;
            float Y12 = (nm.Y1(this.x, xgbVar3.m, xgbVar3.l) + this.K) - xgbVarArr[0].p.b();
            int i42 = this.J;
            xgb xgbVar42 = xgbVarArr[0];
            rectF32.set(f22, Y12, i42 + xgbVar42.p.x, nm.Y1(this.x, xgbVar42.m, xgbVar42.l) + this.K);
            contains = rectF32.contains(motionEvent.getX(), motionEvent.getY());
            if (contains) {
            }
            if (motionEvent.getAction() != 0) {
            }
            if (motionEvent.getAction() != 2) {
            }
            if (contains) {
            }
        }
        if (z) {
            float f32 = this.J;
            float f42 = this.K + i;
            Rect rect2 = hkeVar.B;
            ygb ygbVar2 = hkeVar.p0;
            staticTextLayout = ygbVar2.getStaticTextLayout();
            if (staticTextLayout != null) {
            }
            hkeVar.L(motionEvent);
        }
        if (hkeVar.w()) {
        }
        z3 = true;
        z4 = false;
        if (super.dispatchTouchEvent(motionEvent)) {
            return z3;
        }
    }

    public float getAnimatedHeight() {
        int i = this.K << 1;
        xgb[] xgbVarArr = this.r;
        int i2 = xgbVarArr[0].l;
        return nm.Y1(this.L, i2, xgbVarArr[1] != null ? r1.l : 0) + i;
    }

    public Paint getPaint() {
        return this.c;
    }

    @Override // gke
    public Layout getStaticTextLayout() {
        return this.r[0].e;
    }

    @Override // gke
    public CharSequence getText() {
        return this.r[0].n;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        xgb xgbVar = this.r[0];
        ygb ygbVar = xgbVar.v;
        nn.release(ygbVar, xgbVar.d);
        nn.release(ygbVar, xgbVar.f);
        if (xgbVar.h == null) {
            return;
        }
        while (true) {
            vgb[] vgbVarArr = xgbVar.h;
            if (i >= vgbVarArr.length) {
                return;
            }
            vgb vgbVar = vgbVarArr[i];
            if (vgbVar != null) {
                nn.release(ygbVar, vgbVar.a);
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.w != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ex7.d4, 31);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        xgb[] xgbVarArr = this.r;
        xgbVarArr[0].b(canvas2, 1.0f - this.L);
        xgb xgbVar = xgbVarArr[1];
        if (xgbVar != null) {
            xgbVar.b(canvas2, this.L);
        }
        if (this.w != null) {
            float scrollY = this.h + this.O.getScrollY();
            int i = (int) ((1.0f - Utilities.i(this.x / 0.5f, 1.0f, 0.0f)) * 255.0f);
            Paint paint = this.f;
            paint.setAlpha(i);
            Paint paint2 = this.e;
            paint2.setAlpha(i);
            this.d.setAlpha(i);
            canvas2.save();
            canvas2.translate(this.n - nm.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, nm.M(32.0f), this.w.getHeight() + this.K, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - nm.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.K, paint2);
            canvas2.save();
            canvas2.translate(this.n, scrollY);
            this.w.draw(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = (i2 + i) << 16;
        this.J = nm.M(16.0f);
        this.K = nm.M(8.0f);
        int i4 = this.s;
        xgb[] xgbVarArr = this.r;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.J << 1));
            xgbVarArr[0].e(max);
            xgb xgbVar = xgbVarArr[1];
            if (xgbVar != null) {
                xgbVar.e(max);
            }
        }
        int i5 = this.K << 1;
        int i6 = xgbVarArr[0].l;
        xgb xgbVar2 = xgbVarArr[1];
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.Y1(this.L, i6, xgbVar2 != null ? xgbVar2.l : 0) + i5, TLObject.FLAG_30));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0044, code lost:
    
        if (r9.contains(r20.getX(), r20.getY()) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004e, code lost:
    
        if (r1.a != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (r1.b == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
    
        if (r20.getAction() != 3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        r3 = r4.r;
        r3[0].c.e(true);
        r3[0].a = null;
        r4.invalidate();
        r1.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x01b9, code lost:
    
        if (r4 != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x01bf, code lost:
    
        if (super.onTouchEvent(r20) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x01c1, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        if (r20.getAction() == 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
    
        r5 = r1.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        if (r5 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        r5 = r1.p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008c, code lost:
    
        if (r5 != null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        r5 = (int) (r20.getX() - r4.J);
        r9 = (int) ((r20.getY() - r4.K) - (r10 + r9));
        r10 = r1.e.getLineForVertical(r9);
        r5 = r5;
        r11 = r1.e.getOffsetForHorizontal(r10, r5);
        r12 = r1.e.getLineLeft(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c3, code lost:
    
        if (r12 > r5) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ce, code lost:
    
        if ((r1.e.getLineWidth(r10) + r12) < r5) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d0, code lost:
    
        if (r9 < 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d8, code lost:
    
        if (r9 > r1.e.getHeight()) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
    
        r5 = new android.text.SpannableString(r1.n);
        r9 = (android.text.style.CharacterStyle[]) r5.getSpans(r11, r11, android.text.style.ClickableSpan.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e9, code lost:
    
        if (r9 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ec, code lost:
    
        if (r9.length != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f6, code lost:
    
        if (r9 == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f9, code lost:
    
        if (r9.length == 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00fb, code lost:
    
        r10 = r9[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0101, code lost:
    
        if (r20.getAction() != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
    
        r3.e(true);
        r1.b = null;
        r13 = new pd6(r9[0], null, r20.getX(), r20.getY(), 0);
        r1.a = r13;
        r13.d(yle.q1(0.2f, -1));
        r3.a(r1.a, null);
        r9 = r5.getSpanStart(r1.a.i);
        r12 = r5.getSpanEnd(r1.a.i);
        r13 = r1.a.b();
        r13.d(r1.e, r9, r4.getPaddingTop());
        r1.e.getSelectionPath(r9, r12, r13);
        r9 = r1.a;
        r6.c0.e(false);
        r4.postDelayed(new ufb(r1, r9, 12), android.view.ViewConfiguration.getLongPressTimeout());
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x016f, code lost:
    
        if (r1.a != null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0171, code lost:
    
        if (r4 != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0173, code lost:
    
        r5 = (nn[]) r5.getSpans(r11, r11, nn.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x017b, code lost:
    
        if (r5 == null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x017e, code lost:
    
        if (r5.length == 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0180, code lost:
    
        r9 = r5[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0186, code lost:
    
        if (r20.getAction() != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0188, code lost:
    
        r1.a = null;
        r1.b = r5[0];
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0199, code lost:
    
        if (r20.getAction() != 1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x019b, code lost:
    
        r3.e(true);
        r3 = r1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a0, code lost:
    
        if (r3 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a2, code lost:
    
        r3 = r3.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a4, code lost:
    
        if (r3 != r10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a6, code lost:
    
        r6.G(r3, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01b3, code lost:
    
        r1.a = null;
        r1.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01aa, code lost:
    
        r3 = r1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01ac, code lost:
    
        if (r3 == null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ae, code lost:
    
        if (r3 != r9) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01b0, code lost:
    
        r6.F(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0190, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0169, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016b, code lost:
    
        r4 = false;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ee, code lost:
    
        r9 = (android.text.style.CharacterStyle[]) r5.getSpans(r11, r11, y6f.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0192, code lost:
    
        r4 = false;
        r9 = null;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0090, code lost:
    
        r9 = nm.M(8.0f) + r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0081, code lost:
    
        r10 = nm.M(8.0f) + r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x004a, code lost:
    
        if (r20.getAction() != 0) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xgb[] xgbVarArr;
        if (!this.O.v0 && (xgbVarArr = this.r) != null) {
            xgb xgbVar = xgbVarArr[0];
            if (xgbVar.e != null) {
                ld6 ld6Var = xgbVar.c;
                ygb ygbVar = xgbVar.v;
                StaticLayout staticLayout = ygbVar.w;
                zgb zgbVar = ygbVar.O;
                if (staticLayout != null) {
                    RectF rectF = nm.P;
                    float f = ygbVar.n;
                    rectF.set(f, ygbVar.h, staticLayout.getWidth() + f, ygbVar.h + ygbVar.w.getHeight());
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        boolean z2 = z != isPressed();
        super.setPressed(z);
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.O.invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        xgb xgbVar;
        ugb ugbVar;
        ugb ugbVar2;
        ugb ugbVar3;
        ugb ugbVar4;
        xgb[] xgbVarArr = this.r;
        xgb xgbVar2 = xgbVarArr[0];
        if ((xgbVar2 == null || (xgbVar2.s != drawable && (((ugbVar3 = xgbVar2.o) == null || ugbVar3.j != drawable) && ((ugbVar4 = xgbVar2.p) == null || ugbVar4.j != drawable)))) && ((xgbVar = xgbVarArr[1]) == null || (xgbVar.s != drawable && (((ugbVar = xgbVar.o) == null || ugbVar.j != drawable) && ((ugbVar2 = xgbVar.p) == null || ugbVar2.j != drawable))))) {
            return super.verifyDrawable(drawable);
        }
        return true;
    }
}
