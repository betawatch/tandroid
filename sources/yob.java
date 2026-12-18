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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class yob extends View implements s4c {
    private Path H;
    public final boolean I;
    public int J;
    public int K;
    public float L;
    public boolean M;
    public ValueAnimator N;
    public final /* synthetic */ zob O;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final xob[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yob(zob zobVar, Context context) {
        super(context);
        this.O = zobVar;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        this.r = new xob[]{new xob(this), null};
        this.s = 0;
        this.H = new Path();
        this.I = true;
        this.M = false;
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(cm.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(cm.o());
        textPaint2.setTextSize(cm.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, cm.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT < 24) {
            return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
        if (on6.a0) {
            alignment = gib.a();
        } else {
            Layout.Alignment[] alignmentArr = gib.a;
            alignment = alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL;
        }
        return hyphenationFrequency.setAlignment(alignment).build();
    }

    public final void b(CharSequence charSequence, uob uobVar, uob uobVar2, boolean z, boolean z2) {
        if (charSequence == null) {
            charSequence = "";
        }
        xob[] xobVarArr = this.r;
        CharSequence charSequence2 = xobVarArr[0].n;
        Pattern pattern = l47.X1;
        if ((charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) ? false : l47.M(l47.d0(ztc.w0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), l47.d0(ztc.w0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true))) {
            xob xobVar = xobVarArr[0];
            if (xobVar.o == uobVar && xobVar.p == uobVar2) {
                xobVar.q = z;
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
            xobVarArr[0].g(charSequence, uobVar, uobVar2);
            xobVarArr[0].q = z;
            invalidate();
            this.L = 0.0f;
            return;
        }
        if (xobVarArr[1] == null) {
            xobVarArr[1] = new xob(this);
        }
        xob xobVar2 = xobVarArr[1];
        xob xobVar3 = xobVarArr[0];
        xobVar2.g(xobVar3.n, xobVar3.o, xobVar3.p);
        xob xobVar4 = xobVarArr[1];
        xob xobVar5 = xobVarArr[0];
        xobVar4.q = xobVar5.q;
        xobVar4.r.e(true, xobVar5.r.c);
        xobVarArr[0].g(charSequence, uobVar, uobVar2);
        xob xobVar6 = xobVarArr[0];
        xobVar6.q = z;
        xobVar6.r.e(true, 0.0f);
        this.L = 1.0f;
        ValueAnimator valueAnimator2 = this.N;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.M = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new vha(this, (byte) 27));
        this.N.addListener(new ckb(this, (byte) 5));
        this.N.setDuration(180L);
        this.N.setInterpolator(i83.g);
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
    /* JADX WARN: Type inference failed for: r8v14, types: [uob] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        xob[] xobVarArr;
        xob xobVar;
        ?? r13;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        Layout staticTextLayout;
        xob xobVar2;
        xob xobVar3;
        boolean contains;
        ?? r132;
        uob uobVar;
        boolean z5;
        zob zobVar = this.O;
        t4c t4cVar = zobVar.c0;
        if (motionEvent.getAction() == 0) {
            zobVar.j0 = motionEvent.getX();
            zobVar.k0 = motionEvent.getY();
        }
        zobVar.l0 = motionEvent.getX();
        zobVar.m0 = motionEvent.getY();
        if (this.w != null) {
            RectF rectF = cm.P;
            float f = this.n;
            rectF.set(f, this.h, r4.getWidth() + f, this.h + this.w.getHeight());
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                z = false;
                xobVarArr = this.r;
                xobVar = xobVarArr[0];
                if (xobVar != null || (uobVar = xobVar.o) == null) {
                    r13 = 0;
                    z2 = false;
                    i = 0;
                } else {
                    i = cm.M(8.0f) + uobVar.b();
                    RectF rectF2 = cm.P;
                    int i2 = this.J;
                    int i3 = this.K;
                    uob uobVar2 = xobVarArr[0].o;
                    rectF2.set(i2, i3, i2 + uobVar2.x, uobVar2.b() + i3);
                    z2 = rectF2.contains(motionEvent.getX(), motionEvent.getY());
                    if (z2) {
                        z = false;
                    }
                    if (motionEvent.getAction() == 0 && z2) {
                        xobVarArr[0].o.e(motionEvent.getX(), motionEvent.getY(), true);
                        r13 = 0;
                    } else if (motionEvent.getAction() == 2) {
                        uob uobVar3 = xobVarArr[0].o;
                        if (uobVar3.i.i && !z2) {
                            r13 = 0;
                            uobVar3.e(motionEvent.getX(), motionEvent.getY(), false);
                        }
                        r13 = 0;
                    } else {
                        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                            if (motionEvent.getAction() == 1 && z2) {
                                z5 = false;
                                z5 = false;
                                uob uobVar4 = xobVarArr[0].o;
                                if (uobVar4.i.i) {
                                    zobVar.I(uobVar4);
                                }
                            } else {
                                z5 = false;
                            }
                            xobVarArr[z5 ? 1 : 0].o.e(motionEvent.getX(), motionEvent.getY(), z5);
                            r13 = z5;
                        }
                        r13 = 0;
                    }
                }
                if (!z2 && (xobVar3 = xobVarArr[r13]) != null && xobVar3.p != null) {
                    RectF rectF3 = cm.P;
                    float f2 = this.J;
                    float X1 = (cm.X1(this.x, xobVar3.m, xobVar3.l) + this.K) - xobVarArr[0].p.b();
                    int i4 = this.J;
                    xob xobVar4 = xobVarArr[0];
                    rectF3.set(f2, X1, i4 + xobVar4.p.x, cm.X1(this.x, xobVar4.m, xobVar4.l) + this.K);
                    contains = rectF3.contains(motionEvent.getX(), motionEvent.getY());
                    if (contains) {
                        z = false;
                    }
                    if (motionEvent.getAction() != 0 && contains) {
                        xobVarArr[0].p.e(motionEvent.getX(), motionEvent.getY(), true);
                    } else if (motionEvent.getAction() != 2) {
                        uob uobVar5 = xobVarArr[0].p;
                        if (uobVar5.i.i && !contains) {
                            uobVar5.e(motionEvent.getX(), motionEvent.getY(), false);
                        }
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        if (motionEvent.getAction() == 1 && contains) {
                            r132 = 0;
                            r132 = 0;
                            uob uobVar6 = xobVarArr[0].p;
                            if (uobVar6.i.i) {
                                zobVar.I(uobVar6);
                            }
                        } else {
                            r132 = 0;
                        }
                        xobVarArr[r132].p.e(motionEvent.getX(), motionEvent.getY(), r132);
                    }
                    if (contains) {
                        return true;
                    }
                }
                if (z && (zobVar.y0 || (xobVar2 = xobVarArr[0]) == null || xobVar2.g == null)) {
                    float f3 = this.J;
                    float f4 = this.K + i;
                    Rect rect = t4cVar.B;
                    yob yobVar = t4cVar.p0;
                    staticTextLayout = yobVar.getStaticTextLayout();
                    if (staticTextLayout != null) {
                        rect.setEmpty();
                        t4cVar.X = null;
                    } else {
                        t4cVar.X = yobVar;
                        int i5 = (int) f3;
                        t4cVar.c = i5;
                        int i6 = (int) f4;
                        t4cVar.d = i6;
                        qm2 qm2Var = t4cVar.a0;
                        qm2Var.d = staticTextLayout;
                        qm2Var.c = f3;
                        qm2Var.b = f4;
                        qm2Var.a = 0;
                        rect.set(i5, i6, (int) (f3 + staticTextLayout.getWidth()), (int) (f4 + staticTextLayout.getHeight()));
                    }
                    t4cVar.L(motionEvent);
                }
                if (t4cVar.w() && z && this.I) {
                    z4 = false;
                    if (((GestureDetector) ((hn4) xobVarArr[0].k.d).b).onTouchEvent(motionEvent)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        t4cVar.e(false);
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
        xobVarArr = this.r;
        xobVar = xobVarArr[0];
        if (xobVar != null) {
        }
        r13 = 0;
        z2 = false;
        i = 0;
        if (!z2) {
            RectF rectF32 = cm.P;
            float f22 = this.J;
            float X12 = (cm.X1(this.x, xobVar3.m, xobVar3.l) + this.K) - xobVarArr[0].p.b();
            int i42 = this.J;
            xob xobVar42 = xobVarArr[0];
            rectF32.set(f22, X12, i42 + xobVar42.p.x, cm.X1(this.x, xobVar42.m, xobVar42.l) + this.K);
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
            Rect rect2 = t4cVar.B;
            yob yobVar2 = t4cVar.p0;
            staticTextLayout = yobVar2.getStaticTextLayout();
            if (staticTextLayout != null) {
            }
            t4cVar.L(motionEvent);
        }
        if (t4cVar.w()) {
        }
        z3 = true;
        z4 = false;
        if (super.dispatchTouchEvent(motionEvent)) {
            return z3;
        }
    }

    public float getAnimatedHeight() {
        int i = this.K << 1;
        xob[] xobVarArr = this.r;
        int i2 = xobVarArr[0].l;
        return cm.X1(this.L, i2, xobVarArr[1] != null ? r1.l : 0) + i;
    }

    public Paint getPaint() {
        return this.c;
    }

    @Override // s4c
    public Layout getStaticTextLayout() {
        return this.r[0].e;
    }

    @Override // s4c
    public CharSequence getText() {
        return this.r[0].n;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        xob xobVar = this.r[0];
        yob yobVar = xobVar.v;
        cn.release(yobVar, xobVar.d);
        cn.release(yobVar, xobVar.f);
        if (xobVar.h == null) {
            return;
        }
        while (true) {
            vob[] vobVarArr = xobVar.h;
            if (i >= vobVarArr.length) {
                return;
            }
            vob vobVar = vobVarArr[i];
            if (vobVar != null) {
                cn.release(yobVar, vobVar.a);
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.w != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), v18.d4, 31);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        xob[] xobVarArr = this.r;
        xobVarArr[0].b(canvas2, 1.0f - this.L);
        xob xobVar = xobVarArr[1];
        if (xobVar != null) {
            xobVar.b(canvas2, this.L);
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
            canvas2.translate(this.n - cm.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, cm.M(32.0f), this.w.getHeight() + this.K, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - cm.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.K, paint2);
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
        this.J = cm.M(16.0f);
        this.K = cm.M(8.0f);
        int i4 = this.s;
        xob[] xobVarArr = this.r;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.J << 1));
            xobVarArr[0].e(max);
            xob xobVar = xobVarArr[1];
            if (xobVar != null) {
                xobVar.e(max);
            }
        }
        int i5 = this.K << 1;
        int i6 = xobVarArr[0].l;
        xob xobVar2 = xobVarArr[1];
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.X1(this.L, i6, xobVar2 != null ? xobVar2.l : 0) + i5, TLObject.FLAG_30));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0045, code lost:
    
        if (r10.contains(r21.getX(), r21.getY()) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004f, code lost:
    
        if (r1.a != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
    
        if (r1.b == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
    
        if (r21.getAction() != 3) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        r3 = r4.r;
        r3[0].c.e(true);
        r3[0].a = null;
        r4.invalidate();
        r1.b = null;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x01b8, code lost:
    
        if (r4 != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x01be, code lost:
    
        if (super.onTouchEvent(r21) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x01c0, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        if (r21.getAction() == 1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
    
        r5 = r1.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        if (r5 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        r5 = r1.p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008c, code lost:
    
        if (r5 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        r5 = (int) (r21.getX() - r4.J);
        r10 = (int) ((r21.getY() - r4.K) - (r11 + r10));
        r11 = r1.e.getLineForVertical(r10);
        r5 = r5;
        r12 = r1.e.getOffsetForHorizontal(r11, r5);
        r13 = r1.e.getLineLeft(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c3, code lost:
    
        if (r13 > r5) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ce, code lost:
    
        if ((r1.e.getLineWidth(r11) + r13) < r5) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d0, code lost:
    
        if (r10 < 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d8, code lost:
    
        if (r10 > r1.e.getHeight()) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
    
        r5 = new android.text.SpannableString(r1.n);
        r10 = (android.text.style.CharacterStyle[]) r5.getSpans(r12, r12, android.text.style.ClickableSpan.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e9, code lost:
    
        if (r10 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ec, code lost:
    
        if (r10.length != 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f6, code lost:
    
        if (r10 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f9, code lost:
    
        if (r10.length == 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00fb, code lost:
    
        r11 = r10[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0101, code lost:
    
        if (r21.getAction() != 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
    
        r3.e(true);
        r1.b = null;
        r14 = new ni6(r10[0], null, r21.getX(), r21.getY(), 0);
        r1.a = r14;
        r14.d(j6c.p1(0.2f, -1));
        r3.a(r1.a, null);
        r10 = r5.getSpanStart(r1.a.i);
        r13 = r5.getSpanEnd(r1.a.i);
        r14 = r1.a.b();
        r14.d(r1.e, r10, r4.getPaddingTop());
        r1.e.getSelectionPath(r10, r13, r14);
        r8 = r1.a;
        r6.c0.e(false);
        r4.postDelayed(new hob(r1, r8, r7), android.view.ViewConfiguration.getLongPressTimeout());
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x016e, code lost:
    
        if (r1.a != null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0170, code lost:
    
        if (r4 != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0172, code lost:
    
        r5 = (cn[]) r5.getSpans(r12, r12, cn.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x017a, code lost:
    
        if (r5 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x017d, code lost:
    
        if (r5.length == 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x017f, code lost:
    
        r7 = r5[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0185, code lost:
    
        if (r21.getAction() != 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0187, code lost:
    
        r1.a = null;
        r1.b = r5[0];
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0199, code lost:
    
        if (r21.getAction() != 1) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x019b, code lost:
    
        r3.e(true);
        r3 = r1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a0, code lost:
    
        if (r3 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a2, code lost:
    
        r3 = r3.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a4, code lost:
    
        if (r3 != r11) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a6, code lost:
    
        r6.G(r3, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01b3, code lost:
    
        r1.a = null;
        r1.b = null;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01aa, code lost:
    
        r3 = r1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01ac, code lost:
    
        if (r3 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ae, code lost:
    
        if (r3 != r7) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01b0, code lost:
    
        r6.F(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x018f, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0168, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016a, code lost:
    
        r4 = false;
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ee, code lost:
    
        r10 = (android.text.style.CharacterStyle[]) r5.getSpans(r12, r12, crc.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0191, code lost:
    
        r4 = false;
        r7 = null;
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0090, code lost:
    
        r10 = cm.M(8.0f) + r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0081, code lost:
    
        r11 = cm.M(8.0f) + r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x004b, code lost:
    
        if (r21.getAction() != 0) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xob[] xobVarArr;
        if (!this.O.v0 && (xobVarArr = this.r) != null) {
            xob xobVar = xobVarArr[0];
            if (xobVar.e != null) {
                ji6 ji6Var = xobVar.c;
                yob yobVar = xobVar.v;
                StaticLayout staticLayout = yobVar.w;
                zob zobVar = yobVar.O;
                byte b = 3;
                if (staticLayout != null) {
                    RectF rectF = cm.P;
                    float f = yobVar.n;
                    rectF.set(f, yobVar.h, staticLayout.getWidth() + f, yobVar.h + yobVar.w.getHeight());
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
        xob xobVar;
        uob uobVar;
        uob uobVar2;
        uob uobVar3;
        uob uobVar4;
        xob[] xobVarArr = this.r;
        xob xobVar2 = xobVarArr[0];
        if ((xobVar2 == null || (xobVar2.s != drawable && (((uobVar3 = xobVar2.o) == null || uobVar3.j != drawable) && ((uobVar4 = xobVar2.p) == null || uobVar4.j != drawable)))) && ((xobVar = xobVarArr[1]) == null || (xobVar.s != drawable && (((uobVar = xobVar.o) == null || uobVar.j != drawable) && ((uobVar2 = xobVar.p) == null || uobVar2.j != drawable))))) {
            return super.verifyDrawable(drawable);
        }
        return true;
    }
}
