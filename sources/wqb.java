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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class wqb extends View implements u6c {
    private Path H;
    public final boolean I;
    public int J;
    public int K;
    public float L;
    public boolean M;
    public ValueAnimator N;
    public final /* synthetic */ xqb O;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final vqb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wqb(xqb xqbVar, Context context) {
        super(context);
        this.O = xqbVar;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        this.r = new vqb[]{new vqb(this), null};
        this.s = 0;
        this.H = new Path();
        this.I = true;
        this.M = false;
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(cn.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(cn.o());
        textPaint2.setTextSize(cn.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, cn.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT < 24) {
            return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
        if (xo6.a0) {
            alignment = ekb.a();
        } else {
            Layout.Alignment[] alignmentArr = ekb.a;
            alignment = alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL;
        }
        return hyphenationFrequency.setAlignment(alignment).build();
    }

    public final void b(CharSequence charSequence, sqb sqbVar, sqb sqbVar2, boolean z, boolean z2) {
        if (charSequence == null) {
            charSequence = "";
        }
        vqb[] vqbVarArr = this.r;
        CharSequence charSequence2 = vqbVarArr[0].n;
        Pattern pattern = x57.X1;
        if ((charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) ? false : x57.N(x57.e0(hwc.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), x57.e0(hwc.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true))) {
            vqb vqbVar = vqbVarArr[0];
            if (vqbVar.o == sqbVar && vqbVar.p == sqbVar2) {
                vqbVar.q = z;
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
            vqbVarArr[0].g(charSequence, sqbVar, sqbVar2);
            vqbVarArr[0].q = z;
            invalidate();
            this.L = 0.0f;
            return;
        }
        if (vqbVarArr[1] == null) {
            vqbVarArr[1] = new vqb(this);
        }
        vqb vqbVar2 = vqbVarArr[1];
        vqb vqbVar3 = vqbVarArr[0];
        vqbVar2.g(vqbVar3.n, vqbVar3.o, vqbVar3.p);
        vqb vqbVar4 = vqbVarArr[1];
        vqb vqbVar5 = vqbVarArr[0];
        vqbVar4.q = vqbVar5.q;
        vqbVar4.r.f(true, vqbVar5.r.c);
        vqbVarArr[0].g(charSequence, sqbVar, sqbVar2);
        vqb vqbVar6 = vqbVarArr[0];
        vqbVar6.q = z;
        vqbVar6.r.f(true, 0.0f);
        this.L = 1.0f;
        ValueAnimator valueAnimator2 = this.N;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.M = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new mia(this, (byte) 28));
        this.N.addListener(new qib(this, (byte) 7));
        this.N.setDuration(180L);
        this.N.setInterpolator(m93.g);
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
    /* JADX WARN: Type inference failed for: r8v14, types: [sqb] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        vqb[] vqbVarArr;
        vqb vqbVar;
        ?? r13;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        Layout staticTextLayout;
        vqb vqbVar2;
        vqb vqbVar3;
        boolean contains;
        ?? r132;
        sqb sqbVar;
        boolean z5;
        xqb xqbVar = this.O;
        v6c v6cVar = xqbVar.c0;
        if (motionEvent.getAction() == 0) {
            xqbVar.j0 = motionEvent.getX();
            xqbVar.k0 = motionEvent.getY();
        }
        xqbVar.l0 = motionEvent.getX();
        xqbVar.m0 = motionEvent.getY();
        if (this.w != null) {
            RectF rectF = cn.P;
            float f = this.n;
            rectF.set(f, this.h, r4.getWidth() + f, this.h + this.w.getHeight());
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                z = false;
                vqbVarArr = this.r;
                vqbVar = vqbVarArr[0];
                if (vqbVar != null || (sqbVar = vqbVar.o) == null) {
                    r13 = 0;
                    z2 = false;
                    i = 0;
                } else {
                    i = cn.M(8.0f) + sqbVar.b();
                    RectF rectF2 = cn.P;
                    int i2 = this.J;
                    int i3 = this.K;
                    sqb sqbVar2 = vqbVarArr[0].o;
                    rectF2.set(i2, i3, i2 + sqbVar2.x, sqbVar2.b() + i3);
                    z2 = rectF2.contains(motionEvent.getX(), motionEvent.getY());
                    if (z2) {
                        z = false;
                    }
                    if (motionEvent.getAction() == 0 && z2) {
                        vqbVarArr[0].o.e(motionEvent.getX(), motionEvent.getY(), true);
                        r13 = 0;
                    } else if (motionEvent.getAction() == 2) {
                        sqb sqbVar3 = vqbVarArr[0].o;
                        if (sqbVar3.i.i && !z2) {
                            r13 = 0;
                            sqbVar3.e(motionEvent.getX(), motionEvent.getY(), false);
                        }
                        r13 = 0;
                    } else {
                        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                            if (motionEvent.getAction() == 1 && z2) {
                                z5 = false;
                                z5 = false;
                                sqb sqbVar4 = vqbVarArr[0].o;
                                if (sqbVar4.i.i) {
                                    xqbVar.I(sqbVar4);
                                }
                            } else {
                                z5 = false;
                            }
                            vqbVarArr[z5 ? 1 : 0].o.e(motionEvent.getX(), motionEvent.getY(), z5);
                            r13 = z5;
                        }
                        r13 = 0;
                    }
                }
                if (!z2 && (vqbVar3 = vqbVarArr[r13]) != null && vqbVar3.p != null) {
                    RectF rectF3 = cn.P;
                    float f2 = this.J;
                    float Y1 = (cn.Y1(this.x, vqbVar3.m, vqbVar3.l) + this.K) - vqbVarArr[0].p.b();
                    int i4 = this.J;
                    vqb vqbVar4 = vqbVarArr[0];
                    rectF3.set(f2, Y1, i4 + vqbVar4.p.x, cn.Y1(this.x, vqbVar4.m, vqbVar4.l) + this.K);
                    contains = rectF3.contains(motionEvent.getX(), motionEvent.getY());
                    if (contains) {
                        z = false;
                    }
                    if (motionEvent.getAction() != 0 && contains) {
                        vqbVarArr[0].p.e(motionEvent.getX(), motionEvent.getY(), true);
                    } else if (motionEvent.getAction() != 2) {
                        sqb sqbVar5 = vqbVarArr[0].p;
                        if (sqbVar5.i.i && !contains) {
                            sqbVar5.e(motionEvent.getX(), motionEvent.getY(), false);
                        }
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        if (motionEvent.getAction() == 1 && contains) {
                            r132 = 0;
                            r132 = 0;
                            sqb sqbVar6 = vqbVarArr[0].p;
                            if (sqbVar6.i.i) {
                                xqbVar.I(sqbVar6);
                            }
                        } else {
                            r132 = 0;
                        }
                        vqbVarArr[r132].p.e(motionEvent.getX(), motionEvent.getY(), r132);
                    }
                    if (contains) {
                        return true;
                    }
                }
                if (z && (xqbVar.y0 || (vqbVar2 = vqbVarArr[0]) == null || vqbVar2.g == null)) {
                    float f3 = this.J;
                    float f4 = this.K + i;
                    Rect rect = v6cVar.B;
                    wqb wqbVar = v6cVar.p0;
                    staticTextLayout = wqbVar.getStaticTextLayout();
                    if (staticTextLayout != null) {
                        rect.setEmpty();
                        v6cVar.X = null;
                    } else {
                        v6cVar.X = wqbVar;
                        int i5 = (int) f3;
                        v6cVar.c = i5;
                        int i6 = (int) f4;
                        v6cVar.d = i6;
                        tn2 tn2Var = v6cVar.a0;
                        tn2Var.d = staticTextLayout;
                        tn2Var.c = f3;
                        tn2Var.b = f4;
                        tn2Var.a = 0;
                        rect.set(i5, i6, (int) (f3 + staticTextLayout.getWidth()), (int) (f4 + staticTextLayout.getHeight()));
                    }
                    v6cVar.L(motionEvent);
                }
                if (v6cVar.w() && z && this.I) {
                    z4 = false;
                    if (((GestureDetector) ((lo4) vqbVarArr[0].k.d).b).onTouchEvent(motionEvent)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        v6cVar.e(false);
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
        vqbVarArr = this.r;
        vqbVar = vqbVarArr[0];
        if (vqbVar != null) {
        }
        r13 = 0;
        z2 = false;
        i = 0;
        if (!z2) {
            RectF rectF32 = cn.P;
            float f22 = this.J;
            float Y12 = (cn.Y1(this.x, vqbVar3.m, vqbVar3.l) + this.K) - vqbVarArr[0].p.b();
            int i42 = this.J;
            vqb vqbVar42 = vqbVarArr[0];
            rectF32.set(f22, Y12, i42 + vqbVar42.p.x, cn.Y1(this.x, vqbVar42.m, vqbVar42.l) + this.K);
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
            Rect rect2 = v6cVar.B;
            wqb wqbVar2 = v6cVar.p0;
            staticTextLayout = wqbVar2.getStaticTextLayout();
            if (staticTextLayout != null) {
            }
            v6cVar.L(motionEvent);
        }
        if (v6cVar.w()) {
        }
        z3 = true;
        z4 = false;
        if (super.dispatchTouchEvent(motionEvent)) {
            return z3;
        }
    }

    public float getAnimatedHeight() {
        int i = this.K << 1;
        vqb[] vqbVarArr = this.r;
        int i2 = vqbVarArr[0].l;
        return cn.Y1(this.L, i2, vqbVarArr[1] != null ? r1.l : 0) + i;
    }

    public Paint getPaint() {
        return this.c;
    }

    @Override // u6c
    public Layout getStaticTextLayout() {
        return this.r[0].e;
    }

    @Override // u6c
    public CharSequence getText() {
        return this.r[0].n;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        vqb vqbVar = this.r[0];
        wqb wqbVar = vqbVar.v;
        co.release(wqbVar, vqbVar.d);
        co.release(wqbVar, vqbVar.f);
        if (vqbVar.h == null) {
            return;
        }
        while (true) {
            tqb[] tqbVarArr = vqbVar.h;
            if (i >= tqbVarArr.length) {
                return;
            }
            tqb tqbVar = tqbVarArr[i];
            if (tqbVar != null) {
                co.release(wqbVar, tqbVar.a);
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.w != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), j38.d4, 31);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        vqb[] vqbVarArr = this.r;
        vqbVarArr[0].b(canvas2, 1.0f - this.L);
        vqb vqbVar = vqbVarArr[1];
        if (vqbVar != null) {
            vqbVar.b(canvas2, this.L);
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
            canvas2.translate(this.n - cn.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, cn.M(32.0f), this.w.getHeight() + this.K, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - cn.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.K, paint2);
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
        this.J = cn.M(16.0f);
        this.K = cn.M(8.0f);
        int i4 = this.s;
        vqb[] vqbVarArr = this.r;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.J << 1));
            vqbVarArr[0].e(max);
            vqb vqbVar = vqbVarArr[1];
            if (vqbVar != null) {
                vqbVar.e(max);
            }
        }
        int i5 = this.K << 1;
        int i6 = vqbVarArr[0].l;
        vqb vqbVar2 = vqbVarArr[1];
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.Y1(this.L, i6, vqbVar2 != null ? vqbVar2.l : 0) + i5, TLObject.FLAG_30));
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
        r13 = new wj6(r9[0], null, r20.getX(), r20.getY(), 0);
        r1.a = r13;
        r13.d(l8c.q1(0.2f, -1));
        r3.a(r1.a, null);
        r9 = r5.getSpanStart(r1.a.i);
        r12 = r5.getSpanEnd(r1.a.i);
        r13 = r1.a.b();
        r13.d(r1.e, r9, r4.getPaddingTop());
        r1.e.getSelectionPath(r9, r12, r13);
        r9 = r1.a;
        r6.c0.e(false);
        r4.postDelayed(new rpb(r1, r9, 12), android.view.ViewConfiguration.getLongPressTimeout());
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x016f, code lost:
    
        if (r1.a != null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0171, code lost:
    
        if (r4 != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0173, code lost:
    
        r5 = (co[]) r5.getSpans(r11, r11, co.class);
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
    
        r9 = (android.text.style.CharacterStyle[]) r5.getSpans(r11, r11, ktc.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0192, code lost:
    
        r4 = false;
        r9 = null;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0090, code lost:
    
        r9 = cn.M(8.0f) + r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0081, code lost:
    
        r10 = cn.M(8.0f) + r5.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x004a, code lost:
    
        if (r20.getAction() != 0) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vqb[] vqbVarArr;
        if (!this.O.v0 && (vqbVarArr = this.r) != null) {
            vqb vqbVar = vqbVarArr[0];
            if (vqbVar.e != null) {
                sj6 sj6Var = vqbVar.c;
                wqb wqbVar = vqbVar.v;
                StaticLayout staticLayout = wqbVar.w;
                xqb xqbVar = wqbVar.O;
                if (staticLayout != null) {
                    RectF rectF = cn.P;
                    float f = wqbVar.n;
                    rectF.set(f, wqbVar.h, staticLayout.getWidth() + f, wqbVar.h + wqbVar.w.getHeight());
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
        vqb vqbVar;
        sqb sqbVar;
        sqb sqbVar2;
        sqb sqbVar3;
        sqb sqbVar4;
        vqb[] vqbVarArr = this.r;
        vqb vqbVar2 = vqbVarArr[0];
        if ((vqbVar2 == null || (vqbVar2.s != drawable && (((sqbVar3 = vqbVar2.o) == null || sqbVar3.j != drawable) && ((sqbVar4 = vqbVar2.p) == null || sqbVar4.j != drawable)))) && ((vqbVar = vqbVarArr[1]) == null || (vqbVar.s != drawable && (((sqbVar = vqbVar.o) == null || sqbVar.j != drawable) && ((sqbVar2 = vqbVar.p) == null || sqbVar2.j != drawable))))) {
            return super.verifyDrawable(drawable);
        }
        return true;
    }
}
