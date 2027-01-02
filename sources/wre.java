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
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class wre extends FrameLayout implements xue {
    public static final /* synthetic */ int d0 = 0;
    public boolean H;
    public boolean I;
    public final ave J;
    public boolean K;
    public byte L;
    public boolean M;
    public float N;
    public float O;
    public cn P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public PorterDuffColorFilter U;
    public CharSequence V;
    public boolean W;
    public final nka a;
    public Paint a0;
    public final nka b;
    public boolean b0;
    public final xo c;
    public int c0;
    public final nka d;
    public final p39 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public wre(int i, ave aveVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.J = aveVar;
        this.n = i;
        nka nkaVar = new nka(context);
        this.a = nkaVar;
        fwe.W(nkaVar, z ? eve.d5 : eve.A6, aveVar);
        nkaVar.setTextSize(16);
        nkaVar.setGravity(md6.a0 ? 5 : 3);
        nkaVar.setImportantForAccessibility(2);
        addView(nkaVar, f2i.c(-1.0f, -2));
        nka nkaVar2 = new nka(context);
        this.b = nkaVar2;
        fwe.W(nkaVar2, z ? eve.j5 : eve.s6, aveVar);
        nkaVar2.setTextSize(13);
        nkaVar2.setGravity(md6.a0 ? 5 : 3);
        nkaVar2.setImportantForAccessibility(2);
        addView(nkaVar2, f2i.c(-1.0f, -2));
        xo xoVar = new xo(context, false, true, true);
        this.c = xoVar;
        fwe.U(xoVar, z ? eve.h5 : eve.C6, aveVar);
        xoVar.setPadding(0, pm.M(18.0f), 0, pm.M(18.0f));
        xoVar.setTextSize(pm.M(16.0f));
        xoVar.setGravity(md6.a0 ? 3 : 5);
        xoVar.setImportantForAccessibility(2);
        xoVar.setTranslationY(pm.M(-2.0f));
        addView(xoVar);
        nka nkaVar3 = new nka(context);
        this.d = nkaVar3;
        Boolean bool = Boolean.FALSE;
        if (!nkaVar3.T) {
            nkaVar3.s0 = true;
            nkaVar3.u0 = bool;
            nkaVar3.m();
            nkaVar3.b();
        }
        nkaVar3.v0 = 18;
        nkaVar3.m();
        fwe.W(nkaVar3, z ? eve.h5 : eve.C6, aveVar);
        nkaVar3.setGravity(md6.a0 ? 3 : 5);
        nkaVar3.setTextSize(16);
        nkaVar3.setImportantForAccessibility(2);
        nkaVar3.setVisibility(8);
        addView(nkaVar3);
        p39 p39Var = new p39(context);
        this.e = p39Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        p39Var.setScaleType(scaleType);
        fwe.s(p39Var, z ? eve.D5 : eve.g6, aveVar, PorterDuff.Mode.SRC_IN);
        addView(p39Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, aveVar);
            this.f = r3;
            int i2 = eve.G6;
            int i3 = eve.H6;
            int i4 = eve.X5;
            r3.d(i2, i3, i4, i4);
            addView(this.f, f2i.d(37, 20.0f, (md6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        dg4 dg4Var = new dg4();
        dg4Var.f = eve.v0(null, eve.uk, false);
        dg4Var.n = false;
        spannableStringBuilder.setSpan(dg4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        nka nkaVar = this.a;
        int intValue = nkaVar.getTag() instanceof Integer ? ((Integer) nkaVar.getTag()).intValue() : eve.A6;
        ave aveVar = this.J;
        int u0 = eve.u0(intValue, aveVar);
        if (intValue != eve.d5 && intValue != eve.A6) {
            u0 = e(u0);
        }
        if (this.R) {
            nkaVar.setTextColor(u0);
        }
        if (this.S) {
            p39 p39Var = this.e;
            if (p39Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) p39Var.getTag()).intValue();
                int u02 = eve.u0(intValue2, aveVar);
                if (intValue2 != eve.D5 && intValue2 != eve.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.T || p39Var.getColorFilter() != this.U) {
                    this.T = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.U = porterDuffColorFilter;
                    p39Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(eve.u0(eve.s6, aveVar)));
        int i = eve.C6;
        this.c.setTextColor(e(eve.u0(i, aveVar)));
        this.d.setTextColor(e(eve.u0(i, aveVar)));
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
                paint.setColor(eve.u0(eve.I5, this.J));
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
            RectF rectF = pm.P;
            rectF.set((getMeasuredWidth() - pm.M(21.0f)) - pm.M(this.L), measuredHeight - pm.M(3.0f), getMeasuredWidth() - pm.M(21.0f), pm.M(3.0f) + measuredHeight);
            if (md6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), this.a0);
            invalidate();
        }
        float f6 = 1.0f - this.O;
        cn cnVar = this.P;
        this.c.setAlpha(f6 * (cnVar == null ? 1.0f : 1.0f - cnVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.O;
        cn cnVar2 = this.P;
        this.d.setAlpha(f7 * (cnVar2 == null ? 1.0f : 1.0f - cnVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        cn cnVar3 = this.P;
        if (cnVar3 != null) {
            cnVar3.setBounds((getWidth() - this.P.s) - pm.M(18.0f), (getHeight() - this.P.s) / 2, getWidth() - pm.M(18.0f), (getHeight() + this.P.s) / 2);
            this.P.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        p39 p39Var = this.e;
        p39Var.setVisibility(0);
        p39Var.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        p39Var.setTranslationX(pm.M(md6.a0 ? 0.0f : -3.0f));
        p39Var.setImageResource(i3);
        this.S = false;
        p39Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ave aveVar = this.J;
        boolean a = aveVar != null ? aveVar.a() : eve.I.o();
        g67 g67Var = new g67((byte) 1);
        g67Var.b(i, i2);
        g67Var.b = a;
        p39Var.setBackground(g67Var);
    }

    public final void g(int i, int i2) {
        ave aveVar = this.J;
        int u0 = eve.u0(i2, aveVar);
        nka nkaVar = this.a;
        nkaVar.setTextColor(u0);
        nkaVar.setTag(Integer.valueOf(i2));
        this.R = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(eve.u0(i, aveVar), PorterDuff.Mode.SRC_IN);
            p39 p39Var = this.e;
            p39Var.setColorFilter(porterDuffColorFilter);
            p39Var.setTag(Integer.valueOf(i));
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

    public p39 getImageView() {
        return this.e;
    }

    public nka getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public xo getValueTextView() {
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
        nka nkaVar = this.a;
        if (i <= 0) {
            nkaVar.i(null);
            return;
        }
        nkaVar.i(new sd(i, this.J, getContext(), false));
        nkaVar.setDrawablePadding(pm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        nka nkaVar = this.a;
        nkaVar.l(charSequence, false);
        nkaVar.i(null);
        this.V = null;
        xo xoVar = this.c;
        xoVar.c(null, false, true);
        this.e.setVisibility(8);
        xoVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.i(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        nka nkaVar = this.a;
        nkaVar.l(charSequence, false);
        nkaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.i(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        nka nkaVar = this.a;
        nkaVar.l(str, false);
        nkaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.J);
            this.f = r11;
            int i3 = eve.G6;
            int i4 = eve.H6;
            int i5 = eve.X5;
            r11.d(i3, i4, i5, i5);
            addView(this.f, f2i.d(37, 20.0f, (md6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.i(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        nka nkaVar = this.a;
        nkaVar.l(str, false);
        nkaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        p39 p39Var = this.e;
        p39Var.setVisibility(0);
        p39Var.setPadding(0, pm.M(7.0f), 0, 0);
        p39Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.i(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        nka nkaVar = this.a;
        nkaVar.l(charSequence, false);
        nkaVar.i(null);
        this.V = null;
        xo xoVar = this.c;
        xoVar.c(null, false, true);
        p39 p39Var = this.e;
        p39Var.setImageResource(i);
        p39Var.setVisibility(0);
        xoVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        p39Var.setPadding(0, pm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.i(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            ave aveVar = this.J;
            Paint c = aveVar != null ? aveVar.c("paintDivider") : null;
            if (c == null) {
                c = eve.h0;
            }
            Paint paint = c;
            int M = pm.M(this.e.getVisibility() == 0 ? this.H ? 72 : this.s : this.n);
            float f = md6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!md6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        nka nkaVar = this.a;
        CharSequence text = nkaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        xo xoVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = xoVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(nkaVar.getText());
            if (!TextUtils.isEmpty(xoVar.getText())) {
                sb.append('\n');
                sb.append(xoVar.getText());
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
        nka nkaVar = this.d;
        int textHeight = nkaVar.getTextHeight();
        xo xoVar = this.c;
        int max = ((i5 - Math.max(textHeight, xoVar.getTextHeight())) / 2) + 1;
        int M2 = md6.a0 ? pm.M(this.n - 6) : (i6 - xoVar.getMeasuredWidth()) - pm.M(this.n - 6);
        if (this.I && !md6.a0) {
            M2 = (i6 - xoVar.getMeasuredWidth()) - pm.M(this.n);
        }
        xoVar.layout(M2, max, xoVar.getMeasuredWidth() + M2, xoVar.getMeasuredHeight() + max);
        int M3 = md6.a0 ? pm.M(this.n - 6) : (i6 - nkaVar.getMeasuredWidth()) - pm.M(this.n - 6);
        nkaVar.layout(M3, max, nkaVar.getMeasuredWidth() + M3, nkaVar.getMeasuredHeight() + max);
        boolean z2 = md6.a0;
        p39 p39Var = this.e;
        nka nkaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - nkaVar2.getMeasuredWidth()) - pm.M(p39Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = pm.M(p39Var.getVisibility() == 0 ? this.s : this.n);
        }
        nka nkaVar3 = this.b;
        if (nkaVar3.getVisibility() == 0) {
            float f = this.x > 50 ? 4 : 2;
            int M4 = pm.M(1.0f) + qm8.E(f, (i5 - nkaVar2.getTextHeight()) - nkaVar3.getTextHeight(), 2);
            nkaVar2.layout(M, M4, nkaVar2.getMeasuredWidth() + M, nkaVar2.getMeasuredHeight() + M4);
            int M5 = pm.M(f) + nkaVar2.getTextHeight() + M4;
            nkaVar3.layout(M, M5, nkaVar3.getMeasuredWidth() + M, nkaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = pm.M(1.0f) + ((i5 - nkaVar2.getTextHeight()) / 2);
            nkaVar2.layout(M, M6, nkaVar2.getMeasuredWidth() + M, nkaVar2.getMeasuredHeight() + M6);
        }
        if (p39Var.getVisibility() == 0) {
            int M7 = pm.M(1.0f) + ((((i5 - p39Var.getMeasuredHeight()) / 2) + pm.M(this.x > 50 ? 0.0f : 2.0f)) - p39Var.getPaddingTop());
            int M8 = !md6.a0 ? pm.M(this.y) : (i6 - p39Var.getMeasuredWidth()) - pm.M(this.y);
            p39Var.layout(M8, M7, p39Var.getMeasuredWidth() + M8, p39Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = pm.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = pm.M(this.w ? this.n - 6 : 23.0f);
            if (!md6.a0) {
                M10 = (i6 - imageView.getMeasuredWidth()) - M10;
            }
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = md6.a0 ? pm.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - pm.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = pm.M(this.x);
        int i3 = this.Q;
        xo xoVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.V) != null) {
            xoVar.c(TextUtils.ellipsize(charSequence, xoVar.getPaint(), pm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.Q = size;
        boolean z = this.I;
        byte b = this.n;
        nka nkaVar = this.b;
        nka nkaVar2 = this.d;
        nka nkaVar3 = this.a;
        if (z) {
            nkaVar3.measure(qm8.g(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
            nkaVar.measure(qm8.g(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
            xoVar.measure(View.MeasureSpec.makeMeasureSpec((size - pm.M(this.n + 103)) - nkaVar3.getTextWidth(), md6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
            nkaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - pm.M(this.n + 103)) - nkaVar3.getTextWidth(), md6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        } else {
            xoVar.measure(View.MeasureSpec.makeMeasureSpec(size - pm.M(b), md6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
            nkaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - pm.M(this.n), md6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(xoVar.getVisibility() == 0 ? xoVar.d() : 0, nkaVar2.getVisibility() == 0 ? nkaVar2.getTextWidth() : 0);
            nkaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - pm.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
            nkaVar.measure(View.MeasureSpec.makeMeasureSpec((size - pm.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        }
        p39 p39Var = this.e;
        if (p39Var.getVisibility() == 0) {
            p39Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(pm.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        nka nkaVar = this.a;
        nkaVar.l(charSequence, false);
        nkaVar.i(null);
        this.V = null;
        xo xoVar = this.c;
        xoVar.c(null, false, true);
        p39 p39Var = this.e;
        p39Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof n39) {
            p39Var.setAnimation((n39) drawable);
        } else {
            p39Var.setImageDrawable(drawable);
        }
        p39Var.setVisibility(0);
        xoVar.setVisibility(8);
        this.h.setVisibility(8);
        p39Var.setPadding(0, pm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.i(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        nka nkaVar = this.a;
        nkaVar.l(charSequence, false);
        nkaVar.i(null);
        this.V = charSequence2;
        xo xoVar = this.c;
        xoVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, xoVar.getPaint(), pm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        xoVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.i(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        nka nkaVar = this.a;
        nkaVar.l(str, false);
        nkaVar.i(null);
        this.V = str2;
        xo xoVar = this.c;
        xoVar.c(TextUtils.ellipsize(str2, xoVar.getPaint(), pm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        xoVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.i(null, false);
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
        nka nkaVar = this.b;
        if (isEmpty) {
            nkaVar.setVisibility(8);
        } else {
            nkaVar.setVisibility(0);
            nkaVar.l(charSequence, false);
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
            cn cnVar = new cn(pm.M(30.0f), this);
            this.P = cnVar;
            if (this.K) {
                cnVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.H();
        }
        addOnAttachStateChangeListener(new uj8(imageReceiver, (byte) 1));
        imageReceiver.c0(str, "30_30", null, null, 0L);
        this.P.i(new xh5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        nka nkaVar = this.a;
        nkaVar.l(charSequence, false);
        nkaVar.i(null);
        this.V = charSequence2;
        xo xoVar = this.c;
        xoVar.c(charSequence2, false, true);
        p39 p39Var = this.e;
        p39Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof n39) {
            p39Var.setAnimation((n39) drawable);
        } else {
            p39Var.setImageDrawable(drawable);
        }
        p39Var.setVisibility(0);
        xoVar.setVisibility(0);
        this.h.setVisibility(8);
        p39Var.setPadding(0, pm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.i(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        nka nkaVar = this.a;
        nkaVar.l(charSequence, false);
        nkaVar.i(null);
        p39 p39Var = this.e;
        p39Var.setVisibility(0);
        xo xoVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, pm.q.x - ((yh5.h(charSequence, nkaVar.getTextPaint()) + pm.M(this.s)) + pm.M(16.0f)));
            this.V = charSequence2;
            xoVar.c(TextUtils.ellipsize(charSequence2, xoVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            xoVar.c("", z, true);
        }
        xoVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        p39Var.setTranslationX(0.0f);
        p39Var.setTranslationY(0.0f);
        p39Var.setPadding(0, pm.M(7.0f), 0, 0);
        p39Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.i(null, false);
        }
    }

    @Override // xue
    public final void updateColors() {
        ave aveVar = this.J;
        if (this.R || this.S) {
            try {
                a();
                return;
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        try {
            int u0 = eve.u0(eve.s6, aveVar);
            int u02 = eve.u0(eve.C6, aveVar);
            int e2 = e(u0);
            int e3 = e(u02);
            if (e2 == u0 && e3 == u02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            xc4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        nka nkaVar = this.a;
        nkaVar.l(charSequence, false);
        nkaVar.i(null);
        this.V = null;
        xo xoVar = this.c;
        xoVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        xoVar.setVisibility(8);
        this.d.setVisibility(8);
        p39 p39Var = this.e;
        p39Var.setVisibility(8);
        p39Var.setPadding(0, pm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.i(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        xo xoVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.V = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, xoVar.getPaint(), pm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        xoVar.c(ellipsize, z, true);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(dsb dsbVar) {
        if (this.P == null) {
            cn cnVar = new cn(pm.M(30.0f), this);
            this.P = cnVar;
            if (this.K) {
                cnVar.a();
            }
        }
        this.P.g(dsbVar, 1, true);
        invalidate();
    }

    public wre(Context context, ave aveVar) {
        this(20, aveVar, context, false, false);
    }

    public wre(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public wre(Context context) {
        this(20, null, context, false, false);
    }
}
