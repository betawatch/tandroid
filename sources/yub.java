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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class yub extends FrameLayout implements xxb {
    public static final /* synthetic */ int a0 = 0;
    public boolean E;
    public boolean F;
    public final ayb G;
    public boolean H;
    public byte I;
    public boolean J;
    public float K;
    public float L;
    public om M;
    public int N;
    public boolean O;
    public boolean P;
    public int Q;
    public PorterDuffColorFilter R;
    public CharSequence S;
    public boolean T;
    public Paint U;
    public boolean V;
    public int W;
    public final wva a;
    public final wva b;
    public final jo c;
    public final wva d;
    public final hb9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public yub(int i, ayb aybVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.G = aybVar;
        this.n = i;
        wva wvaVar = new wva(context);
        this.a = wvaVar;
        gzb.W(wvaVar, z ? eyb.d5 : eyb.A6, aybVar);
        wvaVar.setTextSize(16);
        wvaVar.setGravity(ii6.a0 ? 5 : 3);
        wvaVar.setImportantForAccessibility(2);
        addView(wvaVar, j3f.c(-1.0f, -2));
        wva wvaVar2 = new wva(context);
        this.b = wvaVar2;
        gzb.W(wvaVar2, z ? eyb.j5 : eyb.s6, aybVar);
        wvaVar2.setTextSize(13);
        wvaVar2.setGravity(ii6.a0 ? 5 : 3);
        wvaVar2.setImportantForAccessibility(2);
        addView(wvaVar2, j3f.c(-1.0f, -2));
        jo joVar = new jo(context, false, true, true);
        this.c = joVar;
        gzb.U(joVar, z ? eyb.h5 : eyb.C6, aybVar);
        joVar.setPadding(0, bm.M(18.0f), 0, bm.M(18.0f));
        joVar.setTextSize(bm.M(16.0f));
        joVar.setGravity(ii6.a0 ? 3 : 5);
        joVar.setImportantForAccessibility(2);
        joVar.setTranslationY(bm.M(-2.0f));
        addView(joVar);
        wva wvaVar3 = new wva(context);
        this.d = wvaVar3;
        Boolean bool = Boolean.FALSE;
        if (!wvaVar3.Q) {
            wvaVar3.p0 = true;
            wvaVar3.r0 = bool;
            wvaVar3.m();
            wvaVar3.b();
        }
        wvaVar3.s0 = 18;
        wvaVar3.m();
        gzb.W(wvaVar3, z ? eyb.h5 : eyb.C6, aybVar);
        wvaVar3.setGravity(ii6.a0 ? 3 : 5);
        wvaVar3.setTextSize(16);
        wvaVar3.setImportantForAccessibility(2);
        wvaVar3.setVisibility(8);
        addView(wvaVar3);
        hb9 hb9Var = new hb9(context);
        this.e = hb9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        hb9Var.setScaleType(scaleType);
        gzb.s(hb9Var, z ? eyb.D5 : eyb.g6, aybVar, PorterDuff.Mode.SRC_IN);
        addView(hb9Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, aybVar);
            this.f = r3;
            int i2 = eyb.G6;
            int i3 = eyb.H6;
            int i4 = eyb.X5;
            r3.d(i2, i3, i4, i4);
            addView(this.f, j3f.d(37, 20.0f, (ii6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        lj4 lj4Var = new lj4();
        lj4Var.f = eyb.v0(null, eyb.uk, false);
        lj4Var.n = false;
        spannableStringBuilder.setSpan(lj4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        wva wvaVar = this.a;
        int intValue = wvaVar.getTag() instanceof Integer ? ((Integer) wvaVar.getTag()).intValue() : eyb.A6;
        ayb aybVar = this.G;
        int u0 = eyb.u0(intValue, aybVar);
        if (intValue != eyb.d5 && intValue != eyb.A6) {
            u0 = e(u0);
        }
        if (this.O) {
            wvaVar.setTextColor(u0);
        }
        if (this.P) {
            hb9 hb9Var = this.e;
            if (hb9Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) hb9Var.getTag()).intValue();
                int u02 = eyb.u0(intValue2, aybVar);
                if (intValue2 != eyb.D5 && intValue2 != eyb.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.Q || hb9Var.getColorFilter() != this.R) {
                    this.Q = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.R = porterDuffColorFilter;
                    hb9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(eyb.u0(eyb.s6, aybVar)));
        int i = eyb.C6;
        this.c.setTextColor(e(eyb.u0(i, aybVar)));
        this.d.setTextColor(e(eyb.u0(i, aybVar)));
    }

    public final int c(boolean z) {
        return this.T ? z ? 52 : 58 : z ? 65 : 71;
    }

    public final boolean d() {
        Switch r0 = this.f;
        return r0 != null && r0.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f;
        if (this.J || this.L != 0.0f) {
            if (this.U == null) {
                Paint paint = new Paint(1);
                this.U = paint;
                paint.setColor(eyb.u0(eyb.I5, this.G));
            }
            boolean z = this.V;
            float f2 = this.K;
            if (z) {
                f = f2 + 0.016f;
                this.K = f;
                if (f > 1.0f) {
                    this.K = 1.0f;
                    this.V = false;
                    f = 1.0f;
                }
            } else {
                f = f2 - 0.016f;
                this.K = f;
                if (f < 0.0f) {
                    this.K = 0.0f;
                    this.V = true;
                    f = 0.0f;
                }
            }
            int i = this.W;
            if (i > 0) {
                this.W = i - 15;
            } else {
                boolean z2 = this.J;
                float f3 = this.L;
                if (z2) {
                    if (f3 != 1.0f) {
                        float f4 = f3 + 0.10666667f;
                        this.L = f4;
                        if (f4 > 1.0f) {
                            this.L = 1.0f;
                        }
                    }
                } else if (f3 != 0.0f) {
                    float f5 = f3 - 0.10666667f;
                    this.L = f5;
                    if (f5 < 0.0f) {
                        this.L = 0.0f;
                    }
                }
            }
            this.U.setAlpha((int) (((f * 0.4f) + 0.6f) * this.L * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = bm.P;
            rectF.set((getMeasuredWidth() - bm.M(21.0f)) - bm.M(this.I), measuredHeight - bm.M(3.0f), getMeasuredWidth() - bm.M(21.0f), bm.M(3.0f) + measuredHeight);
            if (ii6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), this.U);
            invalidate();
        }
        float f6 = 1.0f - this.L;
        om omVar = this.M;
        this.c.setAlpha(f6 * (omVar == null ? 1.0f : 1.0f - omVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.L;
        om omVar2 = this.M;
        this.d.setAlpha(f7 * (omVar2 == null ? 1.0f : 1.0f - omVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        om omVar3 = this.M;
        if (omVar3 != null) {
            omVar3.setBounds((getWidth() - this.M.s) - bm.M(18.0f), (getHeight() - this.M.s) / 2, getWidth() - bm.M(18.0f), (getHeight() + this.M.s) / 2);
            this.M.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        hb9 hb9Var = this.e;
        hb9Var.setVisibility(0);
        hb9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        hb9Var.setTranslationX(bm.M(ii6.a0 ? 0.0f : -3.0f));
        hb9Var.setImageResource(i3);
        this.P = false;
        hb9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ayb aybVar = this.G;
        boolean a = aybVar != null ? aybVar.a() : eyb.I.o();
        yb7 yb7Var = new yb7((byte) 1);
        yb7Var.b(i, i2);
        yb7Var.b = a;
        hb9Var.setBackground(yb7Var);
    }

    public final void g(int i, int i2) {
        ayb aybVar = this.G;
        int u0 = eyb.u0(i2, aybVar);
        wva wvaVar = this.a;
        wvaVar.setTextColor(u0);
        wvaVar.setTag(Integer.valueOf(i2));
        this.O = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(eyb.u0(i, aybVar), PorterDuff.Mode.SRC_IN);
            hb9 hb9Var = this.e;
            hb9Var.setColorFilter(porterDuffColorFilter);
            hb9Var.setTag(Integer.valueOf(i));
            this.P = true;
        }
        a();
    }

    public Switch getCheckBox() {
        return this.f;
    }

    public int getDefaultImageLeft() {
        return this.T ? 16 : 21;
    }

    public hb9 getImageView() {
        return this.e;
    }

    public wva getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public jo getValueTextView() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(int i, boolean z, boolean z2) {
        this.J = z;
        this.I = i;
        if (!z2) {
            this.L = z ? 1.0f : 0.0f;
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
        wva wvaVar = this.a;
        if (i <= 0) {
            wvaVar.i(null);
            return;
        }
        wvaVar.i(new sc(i, this.G, getContext(), false));
        wvaVar.setDrawablePadding(bm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        wva wvaVar = this.a;
        wvaVar.l(charSequence, false);
        wvaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        this.e.setVisibility(8);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        wva wvaVar = this.a;
        wvaVar.l(charSequence, false);
        wvaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        wva wvaVar = this.a;
        wvaVar.l(str, false);
        wvaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.G);
            this.f = r11;
            int i3 = eyb.G6;
            int i4 = eyb.H6;
            int i5 = eyb.X5;
            r11.d(i3, i4, i5, i5);
            addView(this.f, j3f.d(37, 20.0f, (ii6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        wva wvaVar = this.a;
        wvaVar.l(str, false);
        wvaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        hb9 hb9Var = this.e;
        hb9Var.setVisibility(0);
        hb9Var.setPadding(0, bm.M(7.0f), 0, 0);
        hb9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        wva wvaVar = this.a;
        wvaVar.l(charSequence, false);
        wvaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        hb9 hb9Var = this.e;
        hb9Var.setImageResource(i);
        hb9Var.setVisibility(0);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        hb9Var.setPadding(0, bm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = true;
        om omVar = this.M;
        if (omVar != null) {
            omVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        om omVar = this.M;
        if (omVar != null) {
            omVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            ayb aybVar = this.G;
            Paint c = aybVar != null ? aybVar.c("paintDivider") : null;
            if (c == null) {
                c = eyb.h0;
            }
            Paint paint = c;
            int M = bm.M(this.e.getVisibility() == 0 ? this.E ? 72 : this.s : this.n);
            float f = ii6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!ii6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        wva wvaVar = this.a;
        CharSequence text = wvaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        jo joVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = joVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(wvaVar.getText());
            if (!TextUtils.isEmpty(joVar.getText())) {
                sb.append('\n');
                sb.append(joVar.getText());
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
        wva wvaVar = this.d;
        int textHeight = wvaVar.getTextHeight();
        jo joVar = this.c;
        int max = ((i5 - Math.max(textHeight, joVar.getTextHeight())) / 2) + 1;
        int M2 = ii6.a0 ? bm.M(this.n - 6) : (i6 - joVar.getMeasuredWidth()) - bm.M(this.n - 6);
        if (this.F && !ii6.a0) {
            M2 = (i6 - joVar.getMeasuredWidth()) - bm.M(this.n);
        }
        joVar.layout(M2, max, joVar.getMeasuredWidth() + M2, joVar.getMeasuredHeight() + max);
        int M3 = ii6.a0 ? bm.M(this.n - 6) : (i6 - wvaVar.getMeasuredWidth()) - bm.M(this.n - 6);
        wvaVar.layout(M3, max, wvaVar.getMeasuredWidth() + M3, wvaVar.getMeasuredHeight() + max);
        boolean z2 = ii6.a0;
        hb9 hb9Var = this.e;
        wva wvaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - wvaVar2.getMeasuredWidth()) - bm.M(hb9Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = bm.M(hb9Var.getVisibility() == 0 ? this.s : this.n);
        }
        wva wvaVar3 = this.b;
        if (wvaVar3.getVisibility() == 0) {
            float f = this.x > 50 ? 4 : 2;
            int M4 = bm.M(1.0f) + dt8.E(f, (i5 - wvaVar2.getTextHeight()) - wvaVar3.getTextHeight(), 2);
            wvaVar2.layout(M, M4, wvaVar2.getMeasuredWidth() + M, wvaVar2.getMeasuredHeight() + M4);
            int M5 = bm.M(f) + wvaVar2.getTextHeight() + M4;
            wvaVar3.layout(M, M5, wvaVar3.getMeasuredWidth() + M, wvaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = bm.M(1.0f) + ((i5 - wvaVar2.getTextHeight()) / 2);
            wvaVar2.layout(M, M6, wvaVar2.getMeasuredWidth() + M, wvaVar2.getMeasuredHeight() + M6);
        }
        if (hb9Var.getVisibility() == 0) {
            int M7 = bm.M(1.0f) + ((((i5 - hb9Var.getMeasuredHeight()) / 2) + bm.M(this.x > 50 ? 0.0f : 2.0f)) - hb9Var.getPaddingTop());
            int M8 = !ii6.a0 ? bm.M(this.y) : (i6 - hb9Var.getMeasuredWidth()) - bm.M(this.y);
            hb9Var.layout(M8, M7, hb9Var.getMeasuredWidth() + M8, hb9Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = bm.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = bm.M(this.w ? this.n - 6 : 23.0f);
            if (!ii6.a0) {
                M10 = (i6 - imageView.getMeasuredWidth()) - M10;
            }
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = ii6.a0 ? bm.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - bm.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(this.x);
        int i3 = this.N;
        jo joVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.S) != null) {
            joVar.c(TextUtils.ellipsize(charSequence, joVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.N = size;
        boolean z = this.F;
        byte b = this.n;
        wva wvaVar = this.b;
        wva wvaVar2 = this.d;
        wva wvaVar3 = this.a;
        if (z) {
            wvaVar3.measure(dt8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            wvaVar.measure(dt8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            joVar.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 103)) - wvaVar3.getTextWidth(), ii6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            wvaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 103)) - wvaVar3.getTextWidth(), ii6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        } else {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(size - bm.M(b), ii6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            wvaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - bm.M(this.n), ii6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(joVar.d(), wvaVar2.getTextWidth());
            wvaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - bm.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            wvaVar.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        }
        hb9 hb9Var = this.e;
        if (hb9Var.getVisibility() == 0) {
            hb9Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        wva wvaVar = this.a;
        wvaVar.l(charSequence, false);
        wvaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        hb9 hb9Var = this.e;
        hb9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof eb9) {
            hb9Var.setAnimation((eb9) drawable);
        } else {
            hb9Var.setImageDrawable(drawable);
        }
        hb9Var.setVisibility(0);
        joVar.setVisibility(8);
        this.h.setVisibility(8);
        hb9Var.setPadding(0, bm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        wva wvaVar = this.a;
        wvaVar.l(charSequence, false);
        wvaVar.i(null);
        this.S = charSequence2;
        jo joVar = this.c;
        joVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, joVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        joVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        wva wvaVar = this.a;
        wvaVar.l(str, false);
        wvaVar.i(null);
        this.S = str2;
        jo joVar = this.c;
        joVar.c(TextUtils.ellipsize(str2, joVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        joVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void s(CharSequence charSequence, CharSequence charSequence2, int i, boolean z) {
        u(charSequence, charSequence2, false, i, z);
    }

    public void setChecked(boolean z) {
        this.f.c(z, true);
    }

    public void setCompactLayout(boolean z) {
        this.T = z;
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
        if (this.F != z) {
            this.F = z;
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        wva wvaVar = this.b;
        if (isEmpty) {
            wvaVar.setVisibility(8);
        } else {
            wvaVar.setVisibility(0);
            wvaVar.l(charSequence, false);
        }
    }

    public void setTextColor(int i) {
        this.O = false;
        this.a.setTextColor(i);
    }

    public void setValueImageAlignedToValue(boolean z) {
        if (this.w != z) {
            this.w = z;
            requestLayout();
        }
    }

    public void setValueSticker(String str) {
        if (this.M == null) {
            om omVar = new om(bm.M(30.0f), this);
            this.M = omVar;
            if (this.H) {
                omVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new aq8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.M.g(new um5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        wva wvaVar = this.a;
        wvaVar.l(charSequence, false);
        wvaVar.i(null);
        this.S = charSequence2;
        jo joVar = this.c;
        joVar.c(charSequence2, false, true);
        hb9 hb9Var = this.e;
        hb9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof eb9) {
            hb9Var.setAnimation((eb9) drawable);
        } else {
            hb9Var.setImageDrawable(drawable);
        }
        hb9Var.setVisibility(0);
        joVar.setVisibility(0);
        this.h.setVisibility(8);
        hb9Var.setPadding(0, bm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        wva wvaVar = this.a;
        wvaVar.l(charSequence, false);
        wvaVar.i(null);
        hb9 hb9Var = this.e;
        hb9Var.setVisibility(0);
        jo joVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, bm.q.x - ((vm5.h(charSequence, wvaVar.getTextPaint()) + bm.M(this.s)) + bm.M(16.0f)));
            this.S = charSequence2;
            joVar.c(TextUtils.ellipsize(charSequence2, joVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            joVar.c("", z, true);
        }
        joVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        hb9Var.setTranslationX(0.0f);
        hb9Var.setTranslationY(0.0f);
        hb9Var.setPadding(0, bm.M(7.0f), 0, 0);
        hb9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    @Override // xxb
    public final void updateColors() {
        ayb aybVar = this.G;
        if (this.O || this.P) {
            try {
                a();
                return;
            } catch (Exception e) {
                cg4.g(e, true);
                return;
            }
        }
        try {
            int u0 = eyb.u0(eyb.s6, aybVar);
            int u02 = eyb.u0(eyb.C6, aybVar);
            int e2 = e(u0);
            int e3 = e(u02);
            if (e2 == u0 && e3 == u02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            cg4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        wva wvaVar = this.a;
        wvaVar.l(charSequence, false);
        wvaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        hb9 hb9Var = this.e;
        hb9Var.setVisibility(8);
        hb9Var.setPadding(0, bm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        jo joVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.S = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, joVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        joVar.c(ellipsize, z, true);
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.M == null) {
            om omVar = new om(bm.M(30.0f), this);
            this.M = omVar;
            if (this.H) {
                omVar.a();
            }
        }
        this.M.h(document, 1, true);
        invalidate();
    }

    public yub(Context context, ayb aybVar) {
        this(20, aybVar, context, false, false);
    }

    public yub(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public yub(Context context) {
        this(20, null, context, false, false);
    }
}
