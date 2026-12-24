// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zv9 implements azb, gvb {
    public static Paint U;
    public final AtomicReference E;
    public xm F;
    public final kd6 G;
    public kd6 H;
    public ci6 I;
    public rd6 J;
    public j69 K;
    public boolean L;
    public d1b M;
    public CharacterStyle N;
    public int O;
    public int P;
    public bn Q;
    public zu9 R;
    public final RectF S;
    public View T;
    public final aw9 a;
    public final StaticLayout b;
    public int c;
    public int d;
    public int e;
    public final int f;
    public final int h;
    public final int n;
    public boolean r;
    public final int s;
    public boolean w;
    public final ArrayList x;
    public final Stack y;

    public zv9(aw9 aw9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = aw9Var;
        TextPaint textPaint2 = aw9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (vu8.B(charSequence)) {
            for (xv9 xv9Var : (xv9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), xv9.class)) {
                int i4 = xv9Var.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    xv9Var.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = sy3.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((bn[]) spanned.getSpans(0, spanned.length(), bn.class)).length != 0 || ((py3[]) spanned.getSpans(0, spanned.length(), py3.class)).length != 0 || ((zu9[]) spanned.getSpans(0, spanned.length(), zu9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (bn bnVar : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                    bnVar.setPreserveFontMetrics(true);
                }
                for (py3 py3Var : (py3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), py3.class)) {
                    py3Var.e = true;
                }
                for (zu9 zu9Var : (zu9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zu9.class)) {
                    if (zu9Var.a.a.s > 0) {
                        zu9Var.e = true;
                    }
                }
                int i5 = 0;
                while (i5 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder.length();
                    ae0 s = s(spannableStringBuilder, i5, indexOf, textPaint2);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        textPaint = textPaint2;
                    } else {
                        bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(i5, indexOf, bn.class);
                        int length = bnVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            bn bnVar2 = bnVarArr[i7];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(bnVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                bnVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (py3 py3Var2 : (py3[]) spannableStringBuilder.getSpans(i5, indexOf, py3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(py3Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                py3Var2.f = i3;
                            }
                        }
                        zu9[] zu9VarArr = (zu9[]) spannableStringBuilder.getSpans(i5, indexOf, zu9.class);
                        int length2 = zu9VarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            zu9 zu9Var2 = zu9VarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(zu9Var2);
                            zu9[] zu9VarArr2 = zu9VarArr;
                            if (zu9Var2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                zu9Var2.f = i3;
                            }
                            i8++;
                            zu9VarArr = zu9VarArr2;
                        }
                    }
                    if (!z4) {
                        break;
                    }
                    i5 = indexOf + 1;
                    textPaint2 = textPaint;
                    z2 = true;
                    z3 = false;
                }
                n = spannableStringBuilder;
            }
        }
        int d = fx9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            zu9[] zu9VarArr3 = (zu9[]) spanned2.getSpans(0, n.length(), zu9.class);
            if (zu9VarArr3.length > 0) {
                Arrays.sort(zu9VarArr3, new kn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = zu9VarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = fx9.d(spannableStringBuilder2);
                        break;
                    }
                    zu9 zu9Var3 = zu9VarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(zu9Var3);
                    int spanEnd = spanned2.getSpanEnd(zu9Var3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    zv9 zv9Var = zu9Var3.a.a;
                    if (zv9Var.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, zv9Var.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (xv9 xv9Var2 : (xv9[]) ((Spanned) n).getSpans(0, n.length(), xv9.class)) {
                if ((xv9Var2.b & 15) == 14) {
                    xv9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            xv9[] xv9VarArr = (xv9[]) ((Spanned) n).getSpans(0, n.length(), xv9.class);
            int length4 = xv9VarArr.length;
            for (int i10 = 0; i10 < length4 && (xv9VarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = fc7.r5(n, aw9Var.w, i, f, 0.0f, false, alignment, false);
        this.f = i;
        this.h = 0;
        for (int i11 = 0; i11 < this.b.getLineCount(); i11++) {
            this.f = Math.min(this.f, (int) Math.floor(this.b.getLineLeft(i11)));
            this.h = Math.max(this.h, (int) Math.ceil(this.b.getLineRight(i11)));
        }
        this.n = 0;
        if (this.b.getLineCount() > 0) {
            StaticLayout staticLayout = this.b;
            this.n = (int) Math.ceil(staticLayout.getLineRight(staticLayout.getLineCount() - 1));
        }
        kd6 kd6Var = null;
        d1b.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (xv9 xv9Var3 : (xv9[]) spanned3.getSpans(0, spanned3.length(), xv9.class)) {
                int i12 = xv9Var3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(xv9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(xv9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (kd6Var == null) {
                            kd6Var = new kd6(true);
                            i2 = 0;
                            kd6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        kd6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -bm.M(6.0f) : TLObject.hasFlag(i12, 2048) ? bm.M(2.0f) : i2;
                        kd6Var.o = M != 0 ? M + bm.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, kd6Var);
                    }
                }
            }
            if (kd6Var != null) {
                kd6Var.n = true;
                this.G = kd6Var;
            }
        }
    }

    public static ae0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        zu9[] zu9VarArr;
        int i3;
        ae0 ae0Var = new ae0();
        int i4 = i2 - i;
        if (i4 > 0) {
            bn[] bnVarArr = (bn[]) spanned.getSpans(i, i2, bn.class);
            py3[] py3VarArr = (py3[]) spanned.getSpans(i, i2, py3.class);
            int[] iArr = (bnVarArr.length == 0 && py3VarArr.length == 0) ? null : new int[i4];
            int length = bnVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                bn bnVar = bnVarArr[i6];
                int spanStart = spanned.getSpanStart(bnVar);
                int min = Math.min(i2, spanned.getSpanEnd(bnVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    ae0Var.c = Math.max(ae0Var.c, bnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (py3 py3Var : py3VarArr) {
                int spanStart2 = spanned.getSpanStart(py3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(py3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    ae0Var.c = Math.max(ae0Var.c, py3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            zu9[] zu9VarArr2 = (zu9[]) spanned.getSpans(i, i2, zu9.class);
            if (zu9VarArr2.length > 0) {
                zu9VarArr = null;
                for (zu9 zu9Var : zu9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(zu9Var);
                    if (zu9Var.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (zu9VarArr == null) {
                            zu9VarArr = new zu9[i4];
                        }
                        zu9VarArr[spanStart3 - i] = zu9Var;
                    }
                }
            } else {
                zu9VarArr = null;
            }
            if (iArr != null || zu9VarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    zu9 zu9Var2 = zu9VarArr == null ? null : zu9VarArr[i10];
                    if (zu9Var2 != null) {
                        xu9 xu9Var = zu9Var2.a;
                        zv9 zv9Var = xu9Var.a;
                        zv9 zv9Var2 = xu9Var.a;
                        if (zv9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) zv9Var2.b.getText();
                            ae0 s = s(spanned2, 0, spanned2.length(), zv9Var2.b.getPaint());
                            ae0Var.a += s.a;
                            ae0Var.b = Math.max(1, s.b) + ae0Var.b;
                            ae0Var.c = Math.max(ae0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(zu9Var2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        ae0Var.a++;
                        ae0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            ae0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return ae0Var;
    }

    @Override // azb
    public final Layout a() {
        return this.b;
    }

    @Override // gvb
    public final int b() {
        return this.s;
    }

    @Override // azb
    public final Rect c() {
        return null;
    }

    @Override // gvb
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        aw9 aw9Var = this.a;
        boolean D = aw9Var.D();
        TextPaint textPaint = aw9Var.w;
        int u0 = p0c.u0(D ? p0c.Qc : p0c.Pc, aw9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = p0c.u0(aw9Var.D() ? p0c.Sc : p0c.Rc, aw9Var.D);
        kd6 kd6Var = this.G;
        if (kd6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(kd6.c());
            }
            U.setColor((aw9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(kd6Var, U);
        }
        View view2 = view != null ? view : this.T;
        rd6 rd6Var = this.J;
        if (rd6Var != null && rd6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        d1b.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        n1b.a(canvas, staticLayout2);
        if (!aw9Var.E()) {
            bn.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = aw9Var.V;
        if (f > 0.0f) {
            fc7 fc7Var = aw9Var.b;
            boolean z = aw9Var.O || (fc7Var != null && pk7.u1(aw9Var.a).l4.A(fc7Var));
            if (this.I == null) {
                ci6 ci6Var = new ci6();
                this.I = ci6Var;
                ci6Var.D = true;
                kd6 kd6Var2 = new kd6(true);
                this.H = kd6Var2;
                kd6Var2.c = true;
                this.I.m(kd6Var2);
                this.I.k(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                kd6 kd6Var3 = this.H;
                kd6Var3.n = true;
                kd6Var3.a();
                this.I.l();
            }
            ci6 ci6Var2 = this.I;
            if (z) {
                if (ci6Var2.d() || this.I.c()) {
                    ci6 ci6Var3 = this.I;
                    ci6Var3.b = -1L;
                    ci6Var3.c = -1L;
                }
            } else if (!ci6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            int u02 = p0c.u0(aw9Var.D() ? p0c.Sc : p0c.Rc, aw9Var.D);
            this.I.h(p0c.p1(0.05f, u02), p0c.p1(0.15f, u02), p0c.p1(0.1f, u02), p0c.p1(0.3f, u02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(zu9 zu9Var, float f, float f2) {
        float M = bm.M(8.0f);
        RectF rectF = zu9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            zu9 zu9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                zu9[] zu9VarArr = (zu9[]) spanned.getSpans(0, spanned.length(), zu9.class);
                if (zu9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(zu9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(zu9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            zu9Var2 = zu9VarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (zu9Var != zu9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        j69 j69Var = this.K;
        if (j69Var != null) {
            bm.r(j69Var);
            this.K = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
    
        r2 = ((android.text.style.URLSpan) r13).getURL();
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(CharacterStyle characterStyle, boolean z) {
        View view;
        String url;
        String substring;
        RecyclerView recyclerView;
        View view2;
        Context context;
        TL_iv.RichText richText;
        if (characterStyle != null) {
            aw9 aw9Var = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof clc) && url != null && url.startsWith("#")) {
                aw9Var.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) aw9Var.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = aw9Var.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = aw9Var.l(dcd.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                ry0 g = nu9.g(1, aw9Var.D, context, true);
                                g.t0 = false;
                                g.u0 = false;
                                LinearLayout i = nu9.i(context, 1);
                                TextView textView = new TextView(context);
                                textView.setTextSize(1, 16.0f);
                                textView.setTypeface(bm.o());
                                textView.setText(wi6.M0(2131748864, null));
                                textView.setGravity((wi6.a0 ? 5 : 3) | 16);
                                int i2 = p0c.d5;
                                r1c.X(textView, i2, aw9Var.D);
                                textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                                i.addView(textView, new LinearLayout.LayoutParams(-1, bm.M(48.0f)));
                                ud6 ud6Var = new ud6(context, aw9Var.D);
                                ud6Var.setTextSize(1, hqa.T0);
                                r1c.X(ud6Var, i2, aw9Var.D);
                                r1c.G(ud6Var, p0c.e5, aw9Var.D);
                                ud6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                ud6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), bm.M(16.0f));
                                ud6Var.setText(l);
                                i.addView(ud6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(i, o6f.c(-2.0f, -1));
                                g.N = frameLayout;
                                g.show();
                                view2 = this.T;
                                if (view2 == null) {
                                    view2.playSoundEffect(0);
                                    return;
                                }
                                return;
                            }
                        } else {
                            Integer num = (Integer) aw9Var.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (aw9Var.E != null && intValue >= 0 && intValue < aw9Var.g.size()) {
                                    ViewParent parent = aw9Var.E.getParent();
                                    while (true) {
                                        if (parent == null) {
                                            recyclerView = null;
                                            break;
                                        } else {
                                            if (parent instanceof RecyclerView) {
                                                recyclerView = (RecyclerView) parent;
                                                break;
                                            }
                                            parent = parent.getParent();
                                        }
                                    }
                                    if (recyclerView != null) {
                                        recyclerView.C0(0, (((aw9Var.E.getTop() + aw9Var.E.u0) + aw9Var.r(intValue, null)) - recyclerView.getPaddingTop()) - bm.M(8.0f), null);
                                    }
                                }
                            }
                            view2 = this.T;
                            if (view2 == null) {
                            }
                        }
                    }
                }
            }
            CharacterStyle blcVar = ((characterStyle instanceof xv9) && TLObject.hasFlag(((xv9) characterStyle).b, 256)) ? new blc(this.b.getText(), this.O, this.P, aw9Var.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            rd2 rd2Var = aw9Var.F;
            yd2 yd2Var = aw9Var.E;
            if (rd2Var != null && yd2Var != null) {
                View view4 = this.T;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                rd2Var.O(yd2Var, blcVar, z);
                return;
            }
            if (z || (view = this.T) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.T);
        }
    }

    @Override // azb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // azb
    public final int getRow() {
        return this.e;
    }

    @Override // azb
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // azb
    public final int getX() {
        return this.c;
    }

    @Override // azb
    public final int getY() {
        return this.d;
    }

    @Override // gvb
    public final void h(View view) {
        View view2 = this.T;
        if (view2 != view || view2 == null) {
            return;
        }
        this.T = null;
        bn.release((View) null, this.F);
        this.F = null;
        rd6 rd6Var = this.J;
        if (rd6Var != null) {
            rd6Var.c = null;
        }
        zu9[] p = p();
        if (p != null) {
            for (zu9 zu9Var : p) {
                View view3 = this.T;
                zu9Var.h = null;
                zu9Var.a.a.h(view3);
            }
        }
    }

    @Override // gvb
    public final void i(int i) {
        this.e = i;
    }

    @Override // gvb
    public final void j(int i) {
        this.d = i;
    }

    @Override // gvb
    public final void k(View view) {
        View view2 = this.T;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.T = view;
            this.F = bn.update(0, view, this.a.v && !this.w, this.F, this.b);
            rd6 rd6Var = this.J;
            if (rd6Var != null) {
                rd6Var.c = this.T;
            }
            zu9[] p = p();
            if (p != null) {
                for (zu9 zu9Var : p) {
                    zu9Var.a(this.T);
                }
            }
        }
    }

    @Override // gvb
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        aw9 aw9Var = this.a;
        boolean D = aw9Var.D();
        TextPaint textPaint = aw9Var.w;
        int u0 = p0c.u0(D ? p0c.Qc : p0c.Pc, aw9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = p0c.u0(aw9Var.D() ? p0c.Sc : p0c.Rc, aw9Var.D);
        lq7.b(canvas, this.b, i, f, new wf((Object) this, (Object) this.T, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, ou9 ou9Var) {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return false;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        int spanStart = spanned.getSpanStart(characterStyle);
        int spanEnd = spanned.getSpanEnd(characterStyle);
        if (spanStart < 0 || spanEnd <= spanStart) {
            return false;
        }
        ou9Var.a = staticLayout;
        ou9Var.b = spanStart;
        ou9Var.c = spanEnd;
        ou9Var.d = staticLayout.getWidth();
        return true;
    }

    public final zu9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (zu9[]) spanned.getSpans(0, spanned.length(), zu9.class);
    }

    public final int q() {
        return Math.max(0, this.n - this.f);
    }

    public final int r() {
        return Math.max(0, this.h - this.f);
    }

    public final boolean t(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        xv9 xv9Var;
        xv9 xv9Var2;
        int spanEnd;
        xv9 xv9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        aw9 aw9Var = this.a;
        StaticLayout staticLayout = this.b;
        boolean z3 = true;
        int i = 0;
        if (actionMasked == 0) {
            this.M = null;
            this.N = null;
            this.Q = null;
            this.R = null;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                d1b d1bVar = (d1b) obj;
                if (d1bVar.getBounds().contains(n, y)) {
                    this.M = d1bVar;
                    return true;
                }
            }
            zu9[] p = p();
            if (p != null) {
                for (zu9 zu9Var : p) {
                    if (e(zu9Var, n, y)) {
                        xu9 xu9Var = zu9Var.a;
                        if (xu9Var.b) {
                            return true;
                        }
                        this.R = zu9Var;
                        this.L = false;
                        xu9Var.m(true);
                        View view = this.T;
                        if (view != null) {
                            view.invalidate();
                        }
                        u();
                        return true;
                    }
                }
            }
            if ((staticLayout.getText() instanceof Spannable) && y >= 0 && y < staticLayout.getHeight()) {
                int lineForVertical = staticLayout.getLineForVertical(y);
                float lineLeft = staticLayout.getLineLeft(lineForVertical);
                float lineWidth = staticLayout.getLineWidth(lineForVertical) + lineLeft;
                float f = n;
                if (f >= lineLeft && f <= lineWidth) {
                    int offsetForHorizontal = staticLayout.getOffsetForHorizontal(lineForVertical, f);
                    Spannable spannable = (Spannable) staticLayout.getText();
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0) {
                        ClickableSpan clickableSpan = clickableSpanArr[0];
                        this.N = clickableSpan;
                        this.O = spannable.getSpanStart(clickableSpan);
                        this.P = spannable.getSpanEnd(this.N);
                        this.L = false;
                        vd6 vd6Var = new vd6(this.N, aw9Var.D, f, y, 0);
                        kd6 b = vd6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        rd6 rd6Var = this.J;
                        if (rd6Var == null) {
                            rd6Var = new rd6(this.T);
                            this.J = rd6Var;
                        }
                        rd6Var.a(vd6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    xv9[] xv9VarArr = (xv9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, xv9.class);
                    if (xv9VarArr != null) {
                        int length = xv9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            xv9Var = xv9VarArr[i3];
                            if (TLObject.hasFlag(xv9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    xv9Var = null;
                    if (xv9Var != null) {
                        int spanStart2 = spannable.getSpanStart(xv9Var);
                        int spanEnd2 = spannable.getSpanEnd(xv9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            xv9[] xv9VarArr2 = (xv9[]) spannable.getSpans(i4, i4, xv9.class);
                            int length2 = xv9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    xv9Var3 = null;
                                    break;
                                }
                                xv9Var3 = xv9VarArr2[i5];
                                if (TLObject.hasFlag(xv9Var3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (xv9Var3 == null || (spanStart = spannable.getSpanStart(xv9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            xv9[] xv9VarArr3 = (xv9[]) spannable.getSpans(spanEnd2, spanEnd2, xv9.class);
                            int length3 = xv9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    xv9Var2 = null;
                                    break;
                                }
                                xv9Var2 = xv9VarArr3[i6];
                                if (TLObject.hasFlag(xv9Var2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (xv9Var2 == null || (spanEnd = spannable.getSpanEnd(xv9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = xv9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        vd6 vd6Var2 = new vd6(xv9Var, aw9Var.D, f, y, 0);
                        kd6 b2 = vd6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        rd6 rd6Var2 = this.J;
                        if (rd6Var2 == null) {
                            rd6Var2 = new rd6(this.T);
                            this.J = rd6Var2;
                        }
                        rd6Var2.a(vd6Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    bn[] bnVarArr = (bn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bn.class);
                    if (bnVarArr != null && bnVarArr.length > 0) {
                        this.Q = bnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            zu9 zu9Var2 = this.R;
            if (zu9Var2 != null) {
                if (e(zu9Var2, n, y)) {
                    return true;
                }
                f();
                this.R.a.m(false);
                this.R = null;
                this.L = false;
                return true;
            }
        } else {
            if (actionMasked == 1) {
                if (this.R != null) {
                    f();
                    zu9 zu9Var3 = this.R;
                    this.R = null;
                    zu9Var3.a.m(false);
                    if (this.L) {
                        z = false;
                    } else {
                        View view4 = this.T;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        yd2 yd2Var = aw9Var.E;
                        rd2 rd2Var = aw9Var.F;
                        if (yd2Var != null && rd2Var != null) {
                            rd2Var.R0(yd2Var, zu9Var3.b);
                        }
                        z = false;
                    }
                    this.L = z;
                    return true;
                }
                if (this.M != null) {
                    float width = staticLayout.getWidth();
                    float height = staticLayout.getHeight();
                    float sqrt = (float) Math.sqrt((height * height) + (width * width));
                    View view5 = this.T;
                    this.M.q = new yv9(this, view5, aw9Var);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((d1b) obj2).j(n, y, sqrt, false);
                    }
                    if (view5 != null) {
                        view5.playSoundEffect(0);
                    }
                    this.M = null;
                    return true;
                }
                if (this.N != null) {
                    f();
                    if (!this.L) {
                        g(this.N, false);
                    }
                    rd6 rd6Var3 = this.J;
                    if (rd6Var3 != null) {
                        rd6Var3.e(true);
                    }
                    this.N = null;
                    this.L = false;
                    return true;
                }
                bn bnVar = this.Q;
                if (bnVar == null) {
                    return false;
                }
                this.Q = null;
                yd2 yd2Var2 = aw9Var.E;
                rd2 rd2Var2 = aw9Var.F;
                if (yd2Var2 == null || rd2Var2 == null) {
                    return true;
                }
                View view6 = this.T;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                rd2Var2.K1(bnVar);
                return true;
            }
            if (actionMasked == 3) {
                this.M = null;
                this.Q = null;
                if (this.R != null) {
                    f();
                    this.R.a.m(false);
                    this.R = null;
                    this.L = false;
                }
                if (this.N != null) {
                    f();
                    rd6 rd6Var4 = this.J;
                    if (rd6Var4 != null) {
                        rd6Var4.e(true);
                    }
                    this.N = null;
                    this.L = false;
                    return false;
                }
            }
        }
        return false;
    }

    public final void u() {
        f();
        j69 j69Var = new j69(this, (byte) 29);
        this.K = j69Var;
        bm.h3(j69Var, ViewConfiguration.getLongPressTimeout());
    }

    public zv9(aw9 aw9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(aw9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public zv9(aw9 aw9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(aw9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
