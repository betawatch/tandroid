// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ymd extends FrameLayout implements ypd {
    public static final /* synthetic */ int d0 = 0;
    public boolean H;
    public boolean I;
    public final bqd J;
    public boolean K;
    public byte L;
    public boolean M;
    public float N;
    public float O;
    public nn P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public PorterDuffColorFilter U;
    public CharSequence V;
    public boolean W;
    public final j4b a;
    public Paint a0;
    public final j4b b;
    public boolean b0;
    public final ip c;
    public int c0;
    public final j4b d;
    public final ti9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public ymd(int i, bqd bqdVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.J = bqdVar;
        this.n = i;
        j4b j4bVar = new j4b(context);
        this.a = j4bVar;
        hrd.W(j4bVar, z ? fqd.d5 : fqd.A6, bqdVar);
        j4bVar.setTextSize(16);
        j4bVar.setGravity(oo6.a0 ? 5 : 3);
        j4bVar.setImportantForAccessibility(2);
        addView(j4bVar, hyg.c(-1.0f, -2));
        j4b j4bVar2 = new j4b(context);
        this.b = j4bVar2;
        hrd.W(j4bVar2, z ? fqd.j5 : fqd.s6, bqdVar);
        j4bVar2.setTextSize(13);
        j4bVar2.setGravity(oo6.a0 ? 5 : 3);
        j4bVar2.setImportantForAccessibility(2);
        addView(j4bVar2, hyg.c(-1.0f, -2));
        ip ipVar = new ip(context, false, true, true);
        this.c = ipVar;
        hrd.U(ipVar, z ? fqd.h5 : fqd.C6, bqdVar);
        ipVar.setPadding(0, an.M(18.0f), 0, an.M(18.0f));
        ipVar.setTextSize(an.M(16.0f));
        ipVar.setGravity(oo6.a0 ? 3 : 5);
        ipVar.setImportantForAccessibility(2);
        ipVar.setTranslationY(an.M(-2.0f));
        addView(ipVar);
        j4b j4bVar3 = new j4b(context);
        this.d = j4bVar3;
        Boolean bool = Boolean.FALSE;
        if (!j4bVar3.T) {
            j4bVar3.s0 = true;
            j4bVar3.u0 = bool;
            j4bVar3.m();
            j4bVar3.b();
        }
        j4bVar3.v0 = 18;
        j4bVar3.m();
        hrd.W(j4bVar3, z ? fqd.h5 : fqd.C6, bqdVar);
        j4bVar3.setGravity(oo6.a0 ? 3 : 5);
        j4bVar3.setTextSize(16);
        j4bVar3.setImportantForAccessibility(2);
        j4bVar3.setVisibility(8);
        addView(j4bVar3);
        ti9 ti9Var = new ti9(context);
        this.e = ti9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ti9Var.setScaleType(scaleType);
        hrd.s(ti9Var, z ? fqd.D5 : fqd.g6, bqdVar, PorterDuff.Mode.SRC_IN);
        addView(ti9Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, bqdVar);
            this.f = r3;
            int i2 = fqd.G6;
            int i3 = fqd.H6;
            int i4 = fqd.X5;
            r3.d(i2, i3, i4, i4);
            addView(this.f, hyg.d(37, 20.0f, (oo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        wn4 wn4Var = new wn4();
        wn4Var.f = fqd.v0(null, fqd.uk, false);
        wn4Var.n = false;
        spannableStringBuilder.setSpan(wn4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        j4b j4bVar = this.a;
        int intValue = j4bVar.getTag() instanceof Integer ? ((Integer) j4bVar.getTag()).intValue() : fqd.A6;
        bqd bqdVar = this.J;
        int u0 = fqd.u0(intValue, bqdVar);
        if (intValue != fqd.d5 && intValue != fqd.A6) {
            u0 = e(u0);
        }
        if (this.R) {
            j4bVar.setTextColor(u0);
        }
        if (this.S) {
            ti9 ti9Var = this.e;
            if (ti9Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) ti9Var.getTag()).intValue();
                int u02 = fqd.u0(intValue2, bqdVar);
                if (intValue2 != fqd.D5 && intValue2 != fqd.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.T || ti9Var.getColorFilter() != this.U) {
                    this.T = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.U = porterDuffColorFilter;
                    ti9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(fqd.u0(fqd.s6, bqdVar)));
        int i = fqd.C6;
        this.c.setTextColor(e(fqd.u0(i, bqdVar)));
        this.d.setTextColor(e(fqd.u0(i, bqdVar)));
    }

    public final int c(boolean z) {
        return this.W ? z ? 52 : 58 : z ? 65 : 71;
    }

    public final boolean d() {
        Switch r0 = this.f;
        return r0 != null && r0.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f;
        if (this.M || this.O != 0.0f) {
            if (this.a0 == null) {
                Paint paint = new Paint(1);
                this.a0 = paint;
                paint.setColor(fqd.u0(fqd.I5, this.J));
            }
            boolean z = this.b0;
            float f2 = this.N;
            if (z) {
                f = f2 + 0.016f;
                this.N = f;
                if (f > 1.0f) {
                    this.N = 1.0f;
                    this.b0 = false;
                    f = 1.0f;
                }
            } else {
                f = f2 - 0.016f;
                this.N = f;
                if (f < 0.0f) {
                    this.N = 0.0f;
                    this.b0 = true;
                    f = 0.0f;
                }
            }
            int i = this.c0;
            if (i > 0) {
                this.c0 = i - 15;
            } else {
                boolean z2 = this.M;
                float f3 = this.O;
                if (z2) {
                    if (f3 != 1.0f) {
                        float f4 = f3 + 0.10666667f;
                        this.O = f4;
                        if (f4 > 1.0f) {
                            this.O = 1.0f;
                        }
                    }
                } else if (f3 != 0.0f) {
                    float f5 = f3 - 0.10666667f;
                    this.O = f5;
                    if (f5 < 0.0f) {
                        this.O = 0.0f;
                    }
                }
            }
            this.a0.setAlpha((int) (((f * 0.4f) + 0.6f) * this.O * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = an.P;
            rectF.set((getMeasuredWidth() - an.M(21.0f)) - an.M(this.L), measuredHeight - an.M(3.0f), getMeasuredWidth() - an.M(21.0f), an.M(3.0f) + measuredHeight);
            if (oo6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, an.M(3.0f), an.M(3.0f), this.a0);
            invalidate();
        }
        float f6 = 1.0f - this.O;
        nn nnVar = this.P;
        this.c.setAlpha(f6 * (nnVar == null ? 1.0f : 1.0f - nnVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.O;
        nn nnVar2 = this.P;
        this.d.setAlpha(f7 * (nnVar2 == null ? 1.0f : 1.0f - nnVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        nn nnVar3 = this.P;
        if (nnVar3 != null) {
            nnVar3.setBounds((getWidth() - this.P.s) - an.M(18.0f), (getHeight() - this.P.s) / 2, getWidth() - an.M(18.0f), (getHeight() + this.P.s) / 2);
            this.P.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        ti9 ti9Var = this.e;
        ti9Var.setVisibility(0);
        ti9Var.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        ti9Var.setTranslationX(an.M(oo6.a0 ? 0.0f : -3.0f));
        ti9Var.setImageResource(i3);
        this.S = false;
        ti9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        bqd bqdVar = this.J;
        boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
        ei7 ei7Var = new ei7((byte) 1);
        ei7Var.b(i, i2);
        ei7Var.b = a;
        ti9Var.setBackground(ei7Var);
    }

    public final void g(int i, int i2) {
        bqd bqdVar = this.J;
        int u0 = fqd.u0(i2, bqdVar);
        j4b j4bVar = this.a;
        j4bVar.setTextColor(u0);
        j4bVar.setTag(Integer.valueOf(i2));
        this.R = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(fqd.u0(i, bqdVar), PorterDuff.Mode.SRC_IN);
            ti9 ti9Var = this.e;
            ti9Var.setColorFilter(porterDuffColorFilter);
            ti9Var.setTag(Integer.valueOf(i));
            this.S = true;
        }
        a();
    }

    public Switch getCheckBox() {
        return this.f;
    }

    public int getDefaultImageLeft() {
        return this.W ? 16 : 21;
    }

    public ti9 getImageView() {
        return this.e;
    }

    public j4b getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public ip getValueTextView() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(int i, boolean z, boolean z2) {
        this.M = z;
        this.L = i;
        if (!z2) {
            this.O = z ? 1.0f : 0.0f;
        }
        invalidate();
    }

    public final void i(boolean z, boolean z2) {
        super.setEnabled(z);
        Switch r5 = this.f;
        if (r5 != null) {
            r5.setEnabled(z);
        }
        this.a.animate().alpha(z ? 1.0f : 0.5f).start();
        this.b.animate().alpha(z ? 1.0f : 0.5f).start();
        this.c.animate().alpha(z ? 1.0f : 0.5f).start();
        this.d.animate().alpha(z ? 1.0f : 0.5f).start();
    }

    public final void j(int i) {
        j4b j4bVar = this.a;
        if (i <= 0) {
            j4bVar.i(null);
            return;
        }
        j4bVar.i(new ud(i, this.J, getContext(), false));
        j4bVar.setDrawablePadding(an.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        j4b j4bVar = this.a;
        j4bVar.l(charSequence, false);
        j4bVar.i(null);
        this.V = null;
        ip ipVar = this.c;
        ipVar.c(null, false, true);
        this.e.setVisibility(8);
        ipVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        j4b j4bVar = this.a;
        j4bVar.l(charSequence, false);
        j4bVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        j4b j4bVar = this.a;
        j4bVar.l(str, false);
        j4bVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.J);
            this.f = r11;
            int i3 = fqd.G6;
            int i4 = fqd.H6;
            int i5 = fqd.X5;
            r11.d(i3, i4, i5, i5);
            addView(this.f, hyg.d(37, 20.0f, (oo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        j4b j4bVar = this.a;
        j4bVar.l(str, false);
        j4bVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        ti9 ti9Var = this.e;
        ti9Var.setVisibility(0);
        ti9Var.setPadding(0, an.M(7.0f), 0, 0);
        ti9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        j4b j4bVar = this.a;
        j4bVar.l(charSequence, false);
        j4bVar.i(null);
        this.V = null;
        ip ipVar = this.c;
        ipVar.c(null, false, true);
        ti9 ti9Var = this.e;
        ti9Var.setImageResource(i);
        ti9Var.setVisibility(0);
        ipVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        ti9Var.setPadding(0, an.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            bqd bqdVar = this.J;
            Paint c = bqdVar != null ? bqdVar.c("paintDivider") : null;
            if (c == null) {
                c = fqd.h0;
            }
            Paint paint = c;
            int M = an.M(this.e.getVisibility() == 0 ? this.H ? 72 : this.s : this.n);
            float f = oo6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!oo6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        j4b j4bVar = this.a;
        CharSequence text = j4bVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        ip ipVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = ipVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(j4bVar.getText());
            if (!TextUtils.isEmpty(ipVar.getText())) {
                sb.append('\n');
                sb.append(ipVar.getText());
            }
            accessibilityNodeInfo.setContentDescription(sb);
        } else if (!TextUtils.isEmpty(text)) {
            accessibilityNodeInfo.setText(text);
        }
        accessibilityNodeInfo.addAction(16);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        j4b j4bVar = this.d;
        int textHeight = j4bVar.getTextHeight();
        ip ipVar = this.c;
        int max = ((i5 - Math.max(textHeight, ipVar.getTextHeight())) / 2) + 1;
        int M2 = oo6.a0 ? an.M(this.n - 6) : (i6 - ipVar.getMeasuredWidth()) - an.M(this.n - 6);
        if (this.I && !oo6.a0) {
            M2 = (i6 - ipVar.getMeasuredWidth()) - an.M(this.n);
        }
        ipVar.layout(M2, max, ipVar.getMeasuredWidth() + M2, ipVar.getMeasuredHeight() + max);
        int M3 = oo6.a0 ? an.M(this.n - 6) : (i6 - j4bVar.getMeasuredWidth()) - an.M(this.n - 6);
        j4bVar.layout(M3, max, j4bVar.getMeasuredWidth() + M3, j4bVar.getMeasuredHeight() + max);
        boolean z2 = oo6.a0;
        ti9 ti9Var = this.e;
        j4b j4bVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - j4bVar2.getMeasuredWidth()) - an.M(ti9Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = an.M(ti9Var.getVisibility() == 0 ? this.s : this.n);
        }
        j4b j4bVar3 = this.b;
        if (j4bVar3.getVisibility() == 0) {
            float f = this.x > 50 ? 4 : 2;
            int M4 = an.M(1.0f) + g09.E(f, (i5 - j4bVar2.getTextHeight()) - j4bVar3.getTextHeight(), 2);
            j4bVar2.layout(M, M4, j4bVar2.getMeasuredWidth() + M, j4bVar2.getMeasuredHeight() + M4);
            int M5 = an.M(f) + j4bVar2.getTextHeight() + M4;
            j4bVar3.layout(M, M5, j4bVar3.getMeasuredWidth() + M, j4bVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = an.M(1.0f) + ((i5 - j4bVar2.getTextHeight()) / 2);
            j4bVar2.layout(M, M6, j4bVar2.getMeasuredWidth() + M, j4bVar2.getMeasuredHeight() + M6);
        }
        if (ti9Var.getVisibility() == 0) {
            int M7 = an.M(1.0f) + ((((i5 - ti9Var.getMeasuredHeight()) / 2) + an.M(this.x > 50 ? 0.0f : 2.0f)) - ti9Var.getPaddingTop());
            int M8 = !oo6.a0 ? an.M(this.y) : (i6 - ti9Var.getMeasuredWidth()) - an.M(this.y);
            ti9Var.layout(M8, M7, ti9Var.getMeasuredWidth() + M8, ti9Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = an.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = an.M(this.w ? this.n - 6 : 23.0f);
            if (!oo6.a0) {
                M10 = (i6 - imageView.getMeasuredWidth()) - M10;
            }
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = oo6.a0 ? an.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - an.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = an.M(this.x);
        int i3 = this.Q;
        ip ipVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.V) != null) {
            ipVar.c(TextUtils.ellipsize(charSequence, ipVar.getPaint(), an.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.Q = size;
        boolean z = this.I;
        byte b = this.n;
        j4b j4bVar = this.b;
        j4b j4bVar2 = this.d;
        j4b j4bVar3 = this.a;
        if (z) {
            j4bVar3.measure(g09.g(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
            j4bVar.measure(g09.g(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
            ipVar.measure(View.MeasureSpec.makeMeasureSpec((size - an.M(this.n + 103)) - j4bVar3.getTextWidth(), oo6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
            j4bVar2.measure(View.MeasureSpec.makeMeasureSpec((size - an.M(this.n + 103)) - j4bVar3.getTextWidth(), oo6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        } else {
            ipVar.measure(View.MeasureSpec.makeMeasureSpec(size - an.M(b), oo6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
            j4bVar2.measure(View.MeasureSpec.makeMeasureSpec(size - an.M(this.n), oo6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(ipVar.getVisibility() == 0 ? ipVar.d() : 0, j4bVar2.getVisibility() == 0 ? j4bVar2.getTextWidth() : 0);
            j4bVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - an.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
            j4bVar.measure(View.MeasureSpec.makeMeasureSpec((size - an.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        }
        ti9 ti9Var = this.e;
        if (ti9Var.getVisibility() == 0) {
            ti9Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(an.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        j4b j4bVar = this.a;
        j4bVar.l(charSequence, false);
        j4bVar.i(null);
        this.V = null;
        ip ipVar = this.c;
        ipVar.c(null, false, true);
        ti9 ti9Var = this.e;
        ti9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof qi9) {
            ti9Var.setAnimation((qi9) drawable);
        } else {
            ti9Var.setImageDrawable(drawable);
        }
        ti9Var.setVisibility(0);
        ipVar.setVisibility(8);
        this.h.setVisibility(8);
        ti9Var.setPadding(0, an.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        j4b j4bVar = this.a;
        j4bVar.l(charSequence, false);
        j4bVar.i(null);
        this.V = charSequence2;
        ip ipVar = this.c;
        ipVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, ipVar.getPaint(), an.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        ipVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        j4b j4bVar = this.a;
        j4bVar.l(str, false);
        j4bVar.i(null);
        this.V = str2;
        ip ipVar = this.c;
        ipVar.c(TextUtils.ellipsize(str2, ipVar.getPaint(), an.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        ipVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void s(CharSequence charSequence, CharSequence charSequence2, int i, boolean z) {
        u(charSequence, charSequence2, false, i, z);
    }

    public void setChecked(boolean z) {
        this.f.c(z, true);
    }

    public void setCompactLayout(boolean z) {
        this.W = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        i(z, true);
    }

    public void setImageLeft(int i) {
        this.y = i;
    }

    public void setNeedDivider(boolean z) {
        if (this.r != z) {
            this.r = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setOffsetFromImage(int i) {
        this.s = i;
    }

    public void setPrioritizeTitleOverValue(boolean z) {
        if (this.I != z) {
            this.I = z;
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        j4b j4bVar = this.b;
        if (isEmpty) {
            j4bVar.setVisibility(8);
        } else {
            j4bVar.setVisibility(0);
            j4bVar.l(charSequence, false);
        }
    }

    public void setTextColor(int i) {
        this.R = false;
        this.a.setTextColor(i);
    }

    public void setValueImageAlignedToValue(boolean z) {
        if (this.w != z) {
            this.w = z;
            requestLayout();
        }
    }

    public void setValueSticker(String str) {
        if (this.P == null) {
            nn nnVar = new nn(an.M(30.0f), this);
            this.P = nnVar;
            if (this.K) {
                nnVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.H();
        }
        addOnAttachStateChangeListener(new bx8(imageReceiver, (byte) 1));
        imageReceiver.d0(str, "30_30", null, null, 0L);
        this.P.g(new ks5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        j4b j4bVar = this.a;
        j4bVar.l(charSequence, false);
        j4bVar.i(null);
        this.V = charSequence2;
        ip ipVar = this.c;
        ipVar.c(charSequence2, false, true);
        ti9 ti9Var = this.e;
        ti9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof qi9) {
            ti9Var.setAnimation((qi9) drawable);
        } else {
            ti9Var.setImageDrawable(drawable);
        }
        ti9Var.setVisibility(0);
        ipVar.setVisibility(0);
        this.h.setVisibility(8);
        ti9Var.setPadding(0, an.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        j4b j4bVar = this.a;
        j4bVar.l(charSequence, false);
        j4bVar.i(null);
        ti9 ti9Var = this.e;
        ti9Var.setVisibility(0);
        ip ipVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, an.q.x - ((ls5.h(charSequence, j4bVar.getTextPaint()) + an.M(this.s)) + an.M(16.0f)));
            this.V = charSequence2;
            ipVar.c(TextUtils.ellipsize(charSequence2, ipVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            ipVar.c("", z, true);
        }
        ipVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        ti9Var.setTranslationX(0.0f);
        ti9Var.setTranslationY(0.0f);
        ti9Var.setPadding(0, an.M(7.0f), 0, 0);
        ti9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    @Override // ypd
    public final void updateColors() {
        bqd bqdVar = this.J;
        if (this.R || this.S) {
            try {
                a();
                return;
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        try {
            int u0 = fqd.u0(fqd.s6, bqdVar);
            int u02 = fqd.u0(fqd.C6, bqdVar);
            int e2 = e(u0);
            int e3 = e(u02);
            if (e2 == u0 && e3 == u02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            lk4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        j4b j4bVar = this.a;
        j4bVar.l(charSequence, false);
        j4bVar.i(null);
        this.V = null;
        ip ipVar = this.c;
        ipVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        ipVar.setVisibility(8);
        this.d.setVisibility(8);
        ti9 ti9Var = this.e;
        ti9Var.setVisibility(8);
        ti9Var.setPadding(0, an.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        ip ipVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.V = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, ipVar.getPaint(), an.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        ipVar.c(ellipsize, z, true);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.P == null) {
            nn nnVar = new nn(an.M(30.0f), this);
            this.P = nnVar;
            if (this.K) {
                nnVar.a();
            }
        }
        this.P.h(document, 1, true);
        invalidate();
    }

    public ymd(Context context, bqd bqdVar) {
        this(20, bqdVar, context, false, false);
    }

    public ymd(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public ymd(Context context) {
        this(20, null, context, false, false);
    }
}
