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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class zcb extends View implements gsb {
    private Path E;
    public final boolean F;
    public int G;
    public int H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ adb L;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final ycb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zcb(adb adbVar, Context context) {
        super(context);
        this.L = adbVar;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        this.r = new ycb[]{new ycb(this), null};
        this.s = 0;
        this.E = new Path();
        this.F = true;
        this.J = false;
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(ol.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(ol.o());
        textPaint2.setTextSize(ol.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, ol.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT < 24) {
            return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
        if (of6.a0) {
            alignment = f6b.a();
        } else {
            Layout.Alignment[] alignmentArr = f6b.a;
            alignment = alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL;
        }
        return hyphenationFrequency.setAlignment(alignment).build();
    }

    public final void b(CharSequence charSequence, vcb vcbVar, vcb vcbVar2, boolean z, boolean z2) {
        if (charSequence == null) {
            charSequence = "";
        }
        ycb[] ycbVarArr = this.r;
        CharSequence charSequence2 = ycbVarArr[0].n;
        Pattern pattern = gw6.U1;
        if ((charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) ? false : gw6.M(gw6.d0(xgc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), gw6.d0(xgc.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true))) {
            ycb ycbVar = ycbVarArr[0];
            if (ycbVar.o == vcbVar && ycbVar.p == vcbVar2) {
                ycbVar.q = z;
                invalidate();
                return;
            }
        }
        this.y = false;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.J = false;
        if (!z2) {
            ycbVarArr[0].g(charSequence, vcbVar, vcbVar2);
            ycbVarArr[0].q = z;
            invalidate();
            this.I = 0.0f;
            return;
        }
        if (ycbVarArr[1] == null) {
            ycbVarArr[1] = new ycb(this);
        }
        ycb ycbVar2 = ycbVarArr[1];
        ycb ycbVar3 = ycbVarArr[0];
        ycbVar2.g(ycbVar3.n, ycbVar3.o, ycbVar3.p);
        ycb ycbVar4 = ycbVarArr[1];
        ycb ycbVar5 = ycbVarArr[0];
        ycbVar4.q = ycbVar5.q;
        ycbVar4.r.e(true, ycbVar5.r.c);
        ycbVarArr[0].g(charSequence, vcbVar, vcbVar2);
        ycb ycbVar6 = ycbVarArr[0];
        ycbVar6.q = z;
        ycbVar6.r.e(true, 0.0f);
        this.I = 1.0f;
        ValueAnimator valueAnimator2 = this.K;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.J = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 0.0f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new cja(this, (byte) 19));
        this.K.addListener(new qb9((Object) this, (byte) 28));
        this.K.setDuration(180L);
        this.K.setInterpolator(j63.g);
        this.K.start();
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
    /* JADX WARN: Type inference failed for: r8v14, types: [vcb] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ycb[] ycbVarArr;
        ycb ycbVar;
        ?? r13;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        Layout staticTextLayout;
        ycb ycbVar2;
        ycb ycbVar3;
        boolean contains;
        ?? r132;
        vcb vcbVar;
        boolean z5;
        adb adbVar = this.L;
        hsb hsbVar = adbVar.W;
        if (motionEvent.getAction() == 0) {
            adbVar.g0 = motionEvent.getX();
            adbVar.h0 = motionEvent.getY();
        }
        adbVar.i0 = motionEvent.getX();
        adbVar.j0 = motionEvent.getY();
        if (this.w != null) {
            RectF rectF = ol.P;
            float f = this.n;
            rectF.set(f, this.h, r4.getWidth() + f, this.h + this.w.getHeight());
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                z = false;
                ycbVarArr = this.r;
                ycbVar = ycbVarArr[0];
                if (ycbVar != null || (vcbVar = ycbVar.o) == null) {
                    r13 = 0;
                    z2 = false;
                    i = 0;
                } else {
                    i = ol.M(8.0f) + vcbVar.b();
                    RectF rectF2 = ol.P;
                    int i2 = this.G;
                    int i3 = this.H;
                    vcb vcbVar2 = ycbVarArr[0].o;
                    rectF2.set(i2, i3, i2 + vcbVar2.x, vcbVar2.b() + i3);
                    z2 = rectF2.contains(motionEvent.getX(), motionEvent.getY());
                    if (z2) {
                        z = false;
                    }
                    if (motionEvent.getAction() == 0 && z2) {
                        ycbVarArr[0].o.e(motionEvent.getX(), motionEvent.getY(), true);
                        r13 = 0;
                    } else if (motionEvent.getAction() == 2) {
                        vcb vcbVar3 = ycbVarArr[0].o;
                        if (vcbVar3.i.i && !z2) {
                            r13 = 0;
                            vcbVar3.e(motionEvent.getX(), motionEvent.getY(), false);
                        }
                        r13 = 0;
                    } else {
                        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                            if (motionEvent.getAction() == 1 && z2) {
                                z5 = false;
                                z5 = false;
                                vcb vcbVar4 = ycbVarArr[0].o;
                                if (vcbVar4.i.i) {
                                    adbVar.I(vcbVar4);
                                }
                            } else {
                                z5 = false;
                            }
                            ycbVarArr[z5 ? 1 : 0].o.e(motionEvent.getX(), motionEvent.getY(), z5);
                            r13 = z5;
                        }
                        r13 = 0;
                    }
                }
                if (!z2 && (ycbVar3 = ycbVarArr[r13]) != null && ycbVar3.p != null) {
                    RectF rectF3 = ol.P;
                    float f2 = this.G;
                    float V1 = (ol.V1(this.x, ycbVar3.m, ycbVar3.l) + this.H) - ycbVarArr[0].p.b();
                    int i4 = this.G;
                    ycb ycbVar4 = ycbVarArr[0];
                    rectF3.set(f2, V1, i4 + ycbVar4.p.x, ol.V1(this.x, ycbVar4.m, ycbVar4.l) + this.H);
                    contains = rectF3.contains(motionEvent.getX(), motionEvent.getY());
                    if (contains) {
                        z = false;
                    }
                    if (motionEvent.getAction() != 0 && contains) {
                        ycbVarArr[0].p.e(motionEvent.getX(), motionEvent.getY(), true);
                    } else if (motionEvent.getAction() != 2) {
                        vcb vcbVar5 = ycbVarArr[0].p;
                        if (vcbVar5.i.i && !contains) {
                            vcbVar5.e(motionEvent.getX(), motionEvent.getY(), false);
                        }
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        if (motionEvent.getAction() == 1 && contains) {
                            r132 = 0;
                            r132 = 0;
                            vcb vcbVar6 = ycbVarArr[0].p;
                            if (vcbVar6.i.i) {
                                adbVar.I(vcbVar6);
                            }
                        } else {
                            r132 = 0;
                        }
                        ycbVarArr[r132].p.e(motionEvent.getX(), motionEvent.getY(), r132);
                    }
                    if (contains) {
                        return true;
                    }
                }
                if (z && (adbVar.v0 || (ycbVar2 = ycbVarArr[0]) == null || ycbVar2.g == null)) {
                    float f3 = this.G;
                    float f4 = this.H + i;
                    Rect rect = hsbVar.B;
                    zcb zcbVar = hsbVar.p0;
                    staticTextLayout = zcbVar.getStaticTextLayout();
                    if (staticTextLayout != null) {
                        rect.setEmpty();
                        hsbVar.X = null;
                    } else {
                        hsbVar.X = zcbVar;
                        int i5 = (int) f3;
                        hsbVar.c = i5;
                        int i6 = (int) f4;
                        hsbVar.d = i6;
                        sk2 sk2Var = hsbVar.a0;
                        sk2Var.d = staticTextLayout;
                        sk2Var.c = f3;
                        sk2Var.b = f4;
                        sk2Var.a = 0;
                        rect.set(i5, i6, (int) (f3 + staticTextLayout.getWidth()), (int) (f4 + staticTextLayout.getHeight()));
                    }
                    hsbVar.L(motionEvent);
                }
                if (hsbVar.w() && z && this.F) {
                    z4 = false;
                    if (((GestureDetector) ((nz3) ycbVarArr[0].k.d).b).onTouchEvent(motionEvent)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        hsbVar.e(false);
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
        ycbVarArr = this.r;
        ycbVar = ycbVarArr[0];
        if (ycbVar != null) {
        }
        r13 = 0;
        z2 = false;
        i = 0;
        if (!z2) {
            RectF rectF32 = ol.P;
            float f22 = this.G;
            float V12 = (ol.V1(this.x, ycbVar3.m, ycbVar3.l) + this.H) - ycbVarArr[0].p.b();
            int i42 = this.G;
            ycb ycbVar42 = ycbVarArr[0];
            rectF32.set(f22, V12, i42 + ycbVar42.p.x, ol.V1(this.x, ycbVar42.m, ycbVar42.l) + this.H);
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
            float f32 = this.G;
            float f42 = this.H + i;
            Rect rect2 = hsbVar.B;
            zcb zcbVar2 = hsbVar.p0;
            staticTextLayout = zcbVar2.getStaticTextLayout();
            if (staticTextLayout != null) {
            }
            hsbVar.L(motionEvent);
        }
        if (hsbVar.w()) {
        }
        z3 = true;
        z4 = false;
        if (super.dispatchTouchEvent(motionEvent)) {
            return z3;
        }
    }

    public float getAnimatedHeight() {
        int i = this.H << 1;
        ycb[] ycbVarArr = this.r;
        int i2 = ycbVarArr[0].l;
        return ol.V1(this.I, i2, ycbVarArr[1] != null ? r1.l : 0) + i;
    }

    public Paint getPaint() {
        return this.c;
    }

    @Override // gsb
    public Layout getStaticTextLayout() {
        return this.r[0].e;
    }

    @Override // gsb
    public CharSequence getText() {
        return this.r[0].n;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        ycb ycbVar = this.r[0];
        zcb zcbVar = ycbVar.v;
        om.release(zcbVar, ycbVar.d);
        om.release(zcbVar, ycbVar.f);
        if (ycbVar.h == null) {
            return;
        }
        while (true) {
            wcb[] wcbVarArr = ycbVar.h;
            if (i >= wcbVarArr.length) {
                return;
            }
            wcb wcbVar = wcbVarArr[i];
            if (wcbVar != null) {
                om.release(zcbVar, wcbVar.a);
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.w != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ds7.d4, 31);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        ycb[] ycbVarArr = this.r;
        ycbVarArr[0].b(canvas2, 1.0f - this.I);
        ycb ycbVar = ycbVarArr[1];
        if (ycbVar != null) {
            ycbVar.b(canvas2, this.I);
        }
        if (this.w != null) {
            float scrollY = this.h + this.L.getScrollY();
            int i = (int) ((1.0f - Utilities.i(this.x / 0.5f, 1.0f, 0.0f)) * 255.0f);
            Paint paint = this.f;
            paint.setAlpha(i);
            Paint paint2 = this.e;
            paint2.setAlpha(i);
            this.d.setAlpha(i);
            canvas2.save();
            canvas2.translate(this.n - ol.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, ol.M(32.0f), this.w.getHeight() + this.H, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - ol.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.H, paint2);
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
        this.G = ol.M(16.0f);
        this.H = ol.M(8.0f);
        int i4 = this.s;
        ycb[] ycbVarArr = this.r;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.G << 1));
            ycbVarArr[0].e(max);
            ycb ycbVar = ycbVarArr[1];
            if (ycbVar != null) {
                ycbVar.e(max);
            }
        }
        int i5 = this.H << 1;
        int i6 = ycbVarArr[0].l;
        ycb ycbVar2 = ycbVarArr[1];
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.V1(this.I, i6, ycbVar2 != null ? ycbVar2.l : 0) + i5, TLObject.FLAG_30));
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
    
        r5 = (int) (r20.getX() - r4.G);
        r9 = (int) ((r20.getY() - r4.H) - (r10 + r9));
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
        r13 = new na6(r9[0], null, r20.getX(), r20.getY(), 0);
        r1.a = r13;
        r13.d(wtb.p1(0.2f, -1));
        r3.a(r1.a, null);
        r9 = r5.getSpanStart(r1.a.i);
        r12 = r5.getSpanEnd(r1.a.i);
        r13 = r1.a.b();
        r13.d(r1.e, r9, r4.getPaddingTop());
        r1.e.getSelectionPath(r9, r12, r13);
        r9 = r1.a;
        r6.W.e(false);
        r4.postDelayed(new o2b((java.lang.Object) r1, (java.lang.Object) r9, (byte) 26), android.view.ViewConfiguration.getLongPressTimeout());
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x016f, code lost:
    
        if (r1.a != null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0171, code lost:
    
        if (r4 != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0173, code lost:
    
        r5 = (om[]) r5.getSpans(r11, r11, om.class);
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
    
        r9 = (android.text.style.CharacterStyle[]) r5.getSpans(r11, r11, eec.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0192, code lost:
    
        r4 = false;
        r9 = null;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0090, code lost:
    
        r9 = ol.M(8.0f) + r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0081, code lost:
    
        r10 = ol.M(8.0f) + r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x004a, code lost:
    
        if (r20.getAction() != 0) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ycb[] ycbVarArr;
        if (!this.L.s0 && (ycbVarArr = this.r) != null) {
            ycb ycbVar = ycbVarArr[0];
            if (ycbVar.e != null) {
                ja6 ja6Var = ycbVar.c;
                zcb zcbVar = ycbVar.v;
                StaticLayout staticLayout = zcbVar.w;
                adb adbVar = zcbVar.L;
                if (staticLayout != null) {
                    RectF rectF = ol.P;
                    float f = zcbVar.n;
                    rectF.set(f, zcbVar.h, staticLayout.getWidth() + f, zcbVar.h + zcbVar.w.getHeight());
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
            this.L.invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        ycb ycbVar;
        vcb vcbVar;
        vcb vcbVar2;
        vcb vcbVar3;
        vcb vcbVar4;
        ycb[] ycbVarArr = this.r;
        ycb ycbVar2 = ycbVarArr[0];
        if ((ycbVar2 == null || (ycbVar2.s != drawable && (((vcbVar3 = ycbVar2.o) == null || vcbVar3.j != drawable) && ((vcbVar4 = ycbVar2.p) == null || vcbVar4.j != drawable)))) && ((ycbVar = ycbVarArr[1]) == null || (ycbVar.s != drawable && (((vcbVar = ycbVar.o) == null || vcbVar.j != drawable) && ((vcbVar2 = ycbVar.p) == null || vcbVar2.j != drawable))))) {
            return super.verifyDrawable(drawable);
        }
        return true;
    }
}
