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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yn9 implements mpb, rlb {
    public static Paint U;
    public final AtomicReference E;
    public dn F;
    public final d86 G;
    public d86 H;
    public uc6 I;
    public k86 J;
    public j89 K;
    public boolean L;
    public isa M;
    public CharacterStyle N;
    public int O;
    public int P;
    public hn Q;
    public ym9 R;
    public final RectF S;
    public View T;
    public final zn9 a;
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

    public yn9(zn9 zn9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = zn9Var;
        TextPaint textPaint2 = zn9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (um8.A(charSequence)) {
            for (wn9 wn9Var : (wn9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), wn9.class)) {
                int i4 = wn9Var.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    wn9Var.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = uw3.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((hn[]) spanned.getSpans(0, spanned.length(), hn.class)).length != 0 || ((rw3[]) spanned.getSpans(0, spanned.length(), rw3.class)).length != 0 || ((ym9[]) spanned.getSpans(0, spanned.length(), ym9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (hn hnVar : (hn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hn.class)) {
                    hnVar.setPreserveFontMetrics(true);
                }
                for (rw3 rw3Var : (rw3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), rw3.class)) {
                    rw3Var.e = true;
                }
                for (ym9 ym9Var : (ym9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ym9.class)) {
                    if (ym9Var.a.a.s > 0) {
                        ym9Var.e = true;
                    }
                }
                int i5 = 0;
                while (i5 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder.length();
                    rd0 s = s(spannableStringBuilder, i5, indexOf, textPaint2);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        textPaint = textPaint2;
                    } else {
                        hn[] hnVarArr = (hn[]) spannableStringBuilder.getSpans(i5, indexOf, hn.class);
                        int length = hnVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            hn hnVar2 = hnVarArr[i7];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(hnVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                hnVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (rw3 rw3Var2 : (rw3[]) spannableStringBuilder.getSpans(i5, indexOf, rw3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(rw3Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                rw3Var2.f = i3;
                            }
                        }
                        ym9[] ym9VarArr = (ym9[]) spannableStringBuilder.getSpans(i5, indexOf, ym9.class);
                        int length2 = ym9VarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            ym9 ym9Var2 = ym9VarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(ym9Var2);
                            ym9[] ym9VarArr2 = ym9VarArr;
                            if (ym9Var2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                ym9Var2.f = i3;
                            }
                            i8++;
                            ym9VarArr = ym9VarArr2;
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
        int d = ep9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            ym9[] ym9VarArr3 = (ym9[]) spanned2.getSpans(0, n.length(), ym9.class);
            if (ym9VarArr3.length > 0) {
                Arrays.sort(ym9VarArr3, new hc2(spanned2, (byte) 2));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = ym9VarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = ep9.d(spannableStringBuilder2);
                        break;
                    }
                    ym9 ym9Var3 = ym9VarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(ym9Var3);
                    int spanEnd = spanned2.getSpanEnd(ym9Var3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    yn9 yn9Var = ym9Var3.a.a;
                    if (yn9Var.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, yn9Var.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (wn9 wn9Var2 : (wn9[]) ((Spanned) n).getSpans(0, n.length(), wn9.class)) {
                if ((wn9Var2.b & 15) == 14) {
                    wn9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            wn9[] wn9VarArr = (wn9[]) ((Spanned) n).getSpans(0, n.length(), wn9.class);
            int length4 = wn9VarArr.length;
            for (int i10 = 0; i10 < length4 && (wn9VarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = s67.f5(f, 0.0f, i, alignment, zn9Var.w, n, false);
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
        d86 d86Var = null;
        isa.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (wn9 wn9Var3 : (wn9[]) spanned3.getSpans(0, spanned3.length(), wn9.class)) {
                int i12 = wn9Var3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(wn9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(wn9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (d86Var == null) {
                            d86Var = new d86(true);
                            i2 = 0;
                            d86Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        d86Var.d(this.b, spanStart5, 0.0f);
                        int L = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -hm.L(6.0f) : TLObject.hasFlag(i12, 2048) ? hm.L(2.0f) : i2;
                        d86Var.o = L != 0 ? L + hm.L(L > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, d86Var);
                    }
                }
            }
            if (d86Var != null) {
                d86Var.n = true;
                this.G = d86Var;
            }
        }
    }

    public static rd0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        ym9[] ym9VarArr;
        int i3;
        rd0 rd0Var = new rd0();
        int i4 = i2 - i;
        if (i4 > 0) {
            hn[] hnVarArr = (hn[]) spanned.getSpans(i, i2, hn.class);
            rw3[] rw3VarArr = (rw3[]) spanned.getSpans(i, i2, rw3.class);
            int[] iArr = (hnVarArr.length == 0 && rw3VarArr.length == 0) ? null : new int[i4];
            int length = hnVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                hn hnVar = hnVarArr[i6];
                int spanStart = spanned.getSpanStart(hnVar);
                int min = Math.min(i2, spanned.getSpanEnd(hnVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    rd0Var.c = Math.max(rd0Var.c, hnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (rw3 rw3Var : rw3VarArr) {
                int spanStart2 = spanned.getSpanStart(rw3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(rw3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    rd0Var.c = Math.max(rd0Var.c, rw3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            ym9[] ym9VarArr2 = (ym9[]) spanned.getSpans(i, i2, ym9.class);
            if (ym9VarArr2.length > 0) {
                ym9VarArr = null;
                for (ym9 ym9Var : ym9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(ym9Var);
                    if (ym9Var.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (ym9VarArr == null) {
                            ym9VarArr = new ym9[i4];
                        }
                        ym9VarArr[spanStart3 - i] = ym9Var;
                    }
                }
            } else {
                ym9VarArr = null;
            }
            if (iArr != null || ym9VarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    ym9 ym9Var2 = ym9VarArr == null ? null : ym9VarArr[i10];
                    if (ym9Var2 != null) {
                        wm9 wm9Var = ym9Var2.a;
                        yn9 yn9Var = wm9Var.a;
                        yn9 yn9Var2 = wm9Var.a;
                        if (yn9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) yn9Var2.b.getText();
                            rd0 s = s(spanned2, 0, spanned2.length(), yn9Var2.b.getPaint());
                            rd0Var.a += s.a;
                            rd0Var.b = Math.max(1, s.b) + rd0Var.b;
                            rd0Var.c = Math.max(rd0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(ym9Var2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        rd0Var.a++;
                        rd0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            rd0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return rd0Var;
    }

    @Override // mpb, xk7
    public final Layout a() {
        return this.b;
    }

    @Override // rlb
    public final int b() {
        return this.s;
    }

    @Override // mpb
    public final Rect c() {
        return null;
    }

    @Override // rlb
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        zn9 zn9Var = this.a;
        boolean D = zn9Var.D();
        TextPaint textPaint = zn9Var.w;
        int v0 = brb.v0(D ? brb.Wc : brb.Vc, zn9Var.D);
        textPaint.setColor(v0);
        textPaint.linkColor = brb.v0(zn9Var.D() ? brb.Yc : brb.Xc, zn9Var.D);
        d86 d86Var = this.G;
        if (d86Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(d86.c());
            }
            U.setColor((zn9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(d86Var, U);
        }
        View view2 = view != null ? view : this.T;
        k86 k86Var = this.J;
        if (k86Var != null && k86Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        isa.g(view2, false, v0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        ssa.a(canvas, staticLayout2);
        if (!zn9Var.E()) {
            hn.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = zn9Var.V;
        if (f > 0.0f) {
            s67 s67Var = zn9Var.b;
            boolean z = zn9Var.O || (s67Var != null && ye7.t1(zn9Var.a).j4.z(s67Var));
            if (this.I == null) {
                uc6 uc6Var = new uc6();
                this.I = uc6Var;
                uc6Var.D = true;
                d86 d86Var2 = new d86(true);
                this.H = d86Var2;
                d86Var2.c = true;
                this.I.l(d86Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                d86 d86Var3 = this.H;
                d86Var3.n = true;
                d86Var3.a();
                this.I.k();
            }
            uc6 uc6Var2 = this.I;
            if (z) {
                if (uc6Var2.d() || this.I.c()) {
                    uc6 uc6Var3 = this.I;
                    uc6Var3.b = -1L;
                    uc6Var3.c = -1L;
                }
            } else if (!uc6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            int v02 = brb.v0(zn9Var.D() ? brb.Yc : brb.Xc, zn9Var.D);
            this.I.g(brb.p1(0.05f, v02), brb.p1(0.15f, v02), brb.p1(0.1f, v02), brb.p1(0.3f, v02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(ym9 ym9Var, float f, float f2) {
        float L = hm.L(8.0f);
        RectF rectF = ym9Var.c;
        if (f < rectF.left - L || f >= rectF.right + L || f2 < rectF.top - L || f2 >= rectF.bottom + L) {
            StaticLayout staticLayout = this.b;
            ym9 ym9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                ym9[] ym9VarArr = (ym9[]) spanned.getSpans(0, spanned.length(), ym9.class);
                if (ym9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(ym9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(ym9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            ym9Var2 = ym9VarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (ym9Var != ym9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    @Override // rlb
    public final void f(View view) {
        View view2 = this.T;
        if (view2 != view || view2 == null) {
            return;
        }
        this.T = null;
        hn.release((View) null, this.F);
        this.F = null;
        k86 k86Var = this.J;
        if (k86Var != null) {
            k86Var.c = null;
        }
        ym9[] p = p();
        if (p != null) {
            for (ym9 ym9Var : p) {
                View view3 = this.T;
                ym9Var.h = null;
                ym9Var.a.a.f(view3);
            }
        }
    }

    @Override // rlb
    public final void g(int i) {
        this.e = i;
    }

    @Override // mpb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // mpb
    public final int getRow() {
        return this.e;
    }

    @Override // mpb
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // mpb
    public final int getX() {
        return this.c;
    }

    @Override // mpb
    public final int getY() {
        return this.d;
    }

    @Override // rlb
    public final void h(int i) {
        this.d = i;
    }

    @Override // rlb
    public final void i(View view) {
        View view2 = this.T;
        if (view != view2) {
            if (view2 != null) {
                f(view2);
            }
            this.T = view;
            this.F = hn.update(0, view, this.a.v && !this.w, this.F, this.b);
            k86 k86Var = this.J;
            if (k86Var != null) {
                k86Var.c = this.T;
            }
            ym9[] p = p();
            if (p != null) {
                for (ym9 ym9Var : p) {
                    View view3 = this.T;
                    ym9Var.h = view3;
                    ym9Var.a.a(view3);
                }
            }
        }
    }

    @Override // rlb
    public final void j(int i) {
        this.c = i;
    }

    public final void k() {
        j89 j89Var = this.K;
        if (j89Var != null) {
            hm.r(j89Var);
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
    public final void l(CharacterStyle characterStyle, boolean z) {
        View view;
        String url;
        String substring;
        RecyclerView recyclerView;
        View view2;
        Context context;
        TL_iv.RichText richText;
        if (characterStyle != null) {
            zn9 zn9Var = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof ibc) && url != null && url.startsWith("#")) {
                zn9Var.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) zn9Var.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = zn9Var.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = zn9Var.l(z0d.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                my0 h = mk9.h(1, zn9Var.D, context, true);
                                h.v0 = false;
                                h.w0 = false;
                                LinearLayout j = mk9.j(context, 1);
                                TextView textView = new TextView(context);
                                textView.setTextSize(1, 16.0f);
                                textView.setTypeface(hm.o());
                                textView.setText(nd6.M0(2131748914, null));
                                textView.setGravity((nd6.a0 ? 5 : 3) | 16);
                                int i = brb.j5;
                                asb.X(textView, i, zn9Var.D);
                                textView.setPadding(hm.L(22.0f), 0, hm.L(22.0f), 0);
                                j.addView(textView, new LinearLayout.LayoutParams(-1, hm.L(48.0f)));
                                n86 n86Var = new n86(context, zn9Var.D);
                                n86Var.setTextSize(1, rha.S0);
                                asb.X(n86Var, i, zn9Var.D);
                                asb.G(n86Var, brb.k5, zn9Var.D);
                                n86Var.setMovementMethod(LinkMovementMethod.getInstance());
                                n86Var.setPadding(hm.L(22.0f), 0, hm.L(22.0f), hm.L(16.0f));
                                n86Var.setText(l);
                                j.addView(n86Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(j, dve.c(-2.0f, -1));
                                h.O = frameLayout;
                                h.show();
                                view2 = this.T;
                                if (view2 == null) {
                                    view2.playSoundEffect(0);
                                    return;
                                }
                                return;
                            }
                        } else {
                            Integer num = (Integer) zn9Var.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (zn9Var.E != null && intValue >= 0 && intValue < zn9Var.g.size()) {
                                    ViewParent parent = zn9Var.E.getParent();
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
                                        recyclerView.y0(0, (((zn9Var.E.getTop() + zn9Var.E.u0) + zn9Var.r(intValue, null)) - recyclerView.getPaddingTop()) - hm.L(8.0f), null);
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
            CharacterStyle hbcVar = ((characterStyle instanceof wn9) && TLObject.hasFlag(((wn9) characterStyle).b, 256)) ? new hbc(this.b.getText(), this.O, this.P, zn9Var.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            vc2 vc2Var = zn9Var.F;
            bd2 bd2Var = zn9Var.E;
            if (vc2Var != null && bd2Var != null) {
                View view4 = this.T;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                vc2Var.L(bd2Var, hbcVar, z);
                return;
            }
            if (z || (view = this.T) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.T);
        }
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        zn9 zn9Var = this.a;
        boolean D = zn9Var.D();
        TextPaint textPaint = zn9Var.w;
        int v0 = brb.v0(D ? brb.Wc : brb.Vc, zn9Var.D);
        textPaint.setColor(v0);
        textPaint.linkColor = brb.v0(zn9Var.D() ? brb.Yc : brb.Xc, zn9Var.D);
        zk7.b(canvas, this.b, i, f, new cg((Object) this, (Object) this.T, v0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, nm9 nm9Var) {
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
        nm9Var.a = staticLayout;
        nm9Var.b = spanStart;
        nm9Var.c = spanEnd;
        nm9Var.d = staticLayout.getWidth();
        return true;
    }

    public final ym9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (ym9[]) spanned.getSpans(0, spanned.length(), ym9.class);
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
        wn9 wn9Var;
        wn9 wn9Var2;
        int spanEnd;
        wn9 wn9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        zn9 zn9Var = this.a;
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
                isa isaVar = (isa) obj;
                if (isaVar.getBounds().contains(n, y)) {
                    this.M = isaVar;
                    return true;
                }
            }
            ym9[] p = p();
            if (p != null) {
                for (ym9 ym9Var : p) {
                    if (e(ym9Var, n, y)) {
                        wm9 wm9Var = ym9Var.a;
                        if (wm9Var.b) {
                            return true;
                        }
                        this.R = ym9Var;
                        this.L = false;
                        wm9Var.n(true);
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
                        o86 o86Var = new o86(this.N, zn9Var.D, f, y, 0);
                        d86 b = o86Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        k86 k86Var = this.J;
                        if (k86Var == null) {
                            k86Var = new k86(this.T);
                            this.J = k86Var;
                        }
                        k86Var.a(o86Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    wn9[] wn9VarArr = (wn9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, wn9.class);
                    if (wn9VarArr != null) {
                        int length = wn9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            wn9Var = wn9VarArr[i3];
                            if (TLObject.hasFlag(wn9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    wn9Var = null;
                    if (wn9Var != null) {
                        int spanStart2 = spannable.getSpanStart(wn9Var);
                        int spanEnd2 = spannable.getSpanEnd(wn9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            wn9[] wn9VarArr2 = (wn9[]) spannable.getSpans(i4, i4, wn9.class);
                            int length2 = wn9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    wn9Var3 = null;
                                    break;
                                }
                                wn9Var3 = wn9VarArr2[i5];
                                if (TLObject.hasFlag(wn9Var3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (wn9Var3 == null || (spanStart = spannable.getSpanStart(wn9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            wn9[] wn9VarArr3 = (wn9[]) spannable.getSpans(spanEnd2, spanEnd2, wn9.class);
                            int length3 = wn9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    wn9Var2 = null;
                                    break;
                                }
                                wn9Var2 = wn9VarArr3[i6];
                                if (TLObject.hasFlag(wn9Var2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (wn9Var2 == null || (spanEnd = spannable.getSpanEnd(wn9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = wn9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        o86 o86Var2 = new o86(wn9Var, zn9Var.D, f, y, 0);
                        d86 b2 = o86Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        k86 k86Var2 = this.J;
                        if (k86Var2 == null) {
                            k86Var2 = new k86(this.T);
                            this.J = k86Var2;
                        }
                        k86Var2.a(o86Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    hn[] hnVarArr = (hn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, hn.class);
                    if (hnVarArr != null && hnVarArr.length > 0) {
                        this.Q = hnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            ym9 ym9Var2 = this.R;
            if (ym9Var2 != null) {
                if (e(ym9Var2, n, y)) {
                    return true;
                }
                k();
                this.R.a.n(false);
                this.R = null;
                this.L = false;
                return true;
            }
        } else {
            if (actionMasked == 1) {
                if (this.R != null) {
                    k();
                    ym9 ym9Var3 = this.R;
                    this.R = null;
                    ym9Var3.a.n(false);
                    if (this.L) {
                        z = false;
                    } else {
                        View view4 = this.T;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        bd2 bd2Var = zn9Var.E;
                        vc2 vc2Var = zn9Var.F;
                        if (bd2Var != null && vc2Var != null) {
                            vc2Var.I0(bd2Var, ym9Var3.b);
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
                    this.M.q = new xn9(this, view5, zn9Var);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((isa) obj2).j(n, y, sqrt, false);
                    }
                    if (view5 != null) {
                        view5.playSoundEffect(0);
                    }
                    this.M = null;
                    return true;
                }
                if (this.N != null) {
                    k();
                    if (!this.L) {
                        l(this.N, false);
                    }
                    k86 k86Var3 = this.J;
                    if (k86Var3 != null) {
                        k86Var3.e(true);
                    }
                    this.N = null;
                    this.L = false;
                    return true;
                }
                hn hnVar = this.Q;
                if (hnVar == null) {
                    return false;
                }
                this.Q = null;
                bd2 bd2Var2 = zn9Var.E;
                vc2 vc2Var2 = zn9Var.F;
                if (bd2Var2 == null || vc2Var2 == null) {
                    return true;
                }
                View view6 = this.T;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                vc2Var2.A1(hnVar);
                return true;
            }
            if (actionMasked == 3) {
                this.M = null;
                this.Q = null;
                if (this.R != null) {
                    k();
                    this.R.a.n(false);
                    this.R = null;
                    this.L = false;
                }
                if (this.N != null) {
                    k();
                    k86 k86Var4 = this.J;
                    if (k86Var4 != null) {
                        k86Var4.e(true);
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
        k();
        j89 j89Var = new j89(this, (byte) 15);
        this.K = j89Var;
        hm.d3(j89Var, ViewConfiguration.getLongPressTimeout());
    }

    public yn9(zn9 zn9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(zn9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public yn9(zn9 zn9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(zn9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
