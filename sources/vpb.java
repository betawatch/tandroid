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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class vpb extends FrameLayout implements vsb {
    public static final /* synthetic */ int W = 0;
    public boolean E;
    public final ysb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public tl L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public PorterDuffColorFilter Q;
    public CharSequence R;
    public boolean S;
    public Paint T;
    public boolean U;
    public int V;
    public final dra a;
    public final dra b;
    public final hn c;
    public final dra d;
    public final u69 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public vpb(int i, ysb ysbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.w = (byte) 50;
        this.x = 21;
        this.F = ysbVar;
        this.n = i;
        dra draVar = new dra(context);
        this.a = draVar;
        aub.W(draVar, z ? ctb.j5 : ctb.G6, ysbVar);
        draVar.setTextSize(16);
        draVar.setGravity(ve6.a0 ? 5 : 3);
        draVar.setImportantForAccessibility(2);
        addView(draVar, uxe.c(-1.0f, -2));
        dra draVar2 = new dra(context);
        this.b = draVar2;
        aub.W(draVar2, z ? ctb.p5 : ctb.y6, ysbVar);
        draVar2.setTextSize(13);
        draVar2.setGravity(ve6.a0 ? 5 : 3);
        draVar2.setImportantForAccessibility(2);
        addView(draVar2, uxe.c(-1.0f, -2));
        hn hnVar = new hn(context, false, true, true);
        this.c = hnVar;
        aub.U(hnVar, z ? ctb.n5 : ctb.I6, ysbVar);
        hnVar.setPadding(0, gl.M(18.0f), 0, gl.M(18.0f));
        hnVar.setTextSize(gl.M(16.0f));
        hnVar.setGravity(ve6.a0 ? 3 : 5);
        hnVar.setImportantForAccessibility(2);
        hnVar.setTranslationY(gl.M(-2.0f));
        addView(hnVar);
        dra draVar3 = new dra(context);
        this.d = draVar3;
        Boolean bool = Boolean.FALSE;
        if (!draVar3.Q) {
            draVar3.o0 = true;
            draVar3.q0 = bool;
            draVar3.m();
            draVar3.b();
        }
        draVar3.r0 = 18;
        draVar3.m();
        aub.W(draVar3, z ? ctb.n5 : ctb.I6, ysbVar);
        draVar3.setGravity(ve6.a0 ? 3 : 5);
        draVar3.setTextSize(16);
        draVar3.setImportantForAccessibility(2);
        draVar3.setVisibility(8);
        addView(draVar3);
        u69 u69Var = new u69(context);
        this.e = u69Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        u69Var.setScaleType(scaleType);
        aub.s(u69Var, z ? ctb.J5 : ctb.m6, ysbVar, PorterDuff.Mode.SRC_IN);
        addView(u69Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, ysbVar);
            this.f = r3;
            int i2 = ctb.M6;
            int i3 = ctb.N6;
            int i4 = ctb.d6;
            r3.d(i2, i3, i4, i4);
            addView(this.f, uxe.d(37, 20.0f, (ve6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        kh4 kh4Var = new kh4();
        kh4Var.f = ctb.w0(null, ctb.Ck, false);
        kh4Var.n = false;
        spannableStringBuilder.setSpan(kh4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        dra draVar = this.a;
        int intValue = draVar.getTag() instanceof Integer ? ((Integer) draVar.getTag()).intValue() : ctb.G6;
        ysb ysbVar = this.F;
        int v0 = ctb.v0(intValue, ysbVar);
        if (intValue != ctb.j5 && intValue != ctb.G6) {
            v0 = e(v0);
        }
        if (this.N) {
            draVar.setTextColor(v0);
        }
        if (this.O) {
            u69 u69Var = this.e;
            if (u69Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) u69Var.getTag()).intValue();
                int v02 = ctb.v0(intValue2, ysbVar);
                if (intValue2 != ctb.J5 && intValue2 != ctb.m6) {
                    v02 = e(v02);
                }
                if (v02 != this.P || u69Var.getColorFilter() != this.Q) {
                    this.P = v02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    u69Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(ctb.v0(ctb.y6, ysbVar)));
        int i = ctb.I6;
        this.c.setTextColor(e(ctb.v0(i, ysbVar)));
        this.d.setTextColor(e(ctb.v0(i, ysbVar)));
    }

    public final int c(boolean z) {
        return this.S ? z ? 52 : 58 : z ? 65 : 71;
    }

    public final boolean d() {
        Switch r0 = this.f;
        return r0 != null && r0.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f;
        if (this.I || this.K != 0.0f) {
            if (this.T == null) {
                Paint paint = new Paint(1);
                this.T = paint;
                paint.setColor(ctb.v0(ctb.O5, this.F));
            }
            boolean z = this.U;
            float f2 = this.J;
            if (z) {
                f = f2 + 0.016f;
                this.J = f;
                if (f > 1.0f) {
                    this.J = 1.0f;
                    this.U = false;
                    f = 1.0f;
                }
            } else {
                f = f2 - 0.016f;
                this.J = f;
                if (f < 0.0f) {
                    this.J = 0.0f;
                    this.U = true;
                    f = 0.0f;
                }
            }
            int i = this.V;
            if (i > 0) {
                this.V = i - 15;
            } else {
                boolean z2 = this.I;
                float f3 = this.K;
                if (z2) {
                    if (f3 != 1.0f) {
                        float f4 = f3 + 0.10666667f;
                        this.K = f4;
                        if (f4 > 1.0f) {
                            this.K = 1.0f;
                        }
                    }
                } else if (f3 != 0.0f) {
                    float f5 = f3 - 0.10666667f;
                    this.K = f5;
                    if (f5 < 0.0f) {
                        this.K = 0.0f;
                    }
                }
            }
            this.T.setAlpha((int) (((f * 0.4f) + 0.6f) * this.K * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = gl.P;
            rectF.set((getMeasuredWidth() - gl.M(21.0f)) - gl.M(this.H), measuredHeight - gl.M(3.0f), getMeasuredWidth() - gl.M(21.0f), gl.M(3.0f) + measuredHeight);
            if (ve6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, gl.M(3.0f), gl.M(3.0f), this.T);
            invalidate();
        }
        float f6 = 1.0f - this.K;
        tl tlVar = this.L;
        this.c.setAlpha(f6 * (tlVar == null ? 1.0f : 1.0f - tlVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.K;
        tl tlVar2 = this.L;
        this.d.setAlpha(f7 * (tlVar2 == null ? 1.0f : 1.0f - tlVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        tl tlVar3 = this.L;
        if (tlVar3 != null) {
            tlVar3.setBounds((getWidth() - this.L.s) - gl.M(18.0f), (getHeight() - this.L.s) / 2, getWidth() - gl.M(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        u69 u69Var = this.e;
        u69Var.setVisibility(0);
        u69Var.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        u69Var.setTranslationX(gl.M(ve6.a0 ? 0.0f : -3.0f));
        u69Var.setImageResource(i3);
        this.O = false;
        u69Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ysb ysbVar = this.F;
        boolean b = ysbVar != null ? ysbVar.b() : ctb.I.o();
        x87 x87Var = new x87((byte) 1);
        x87Var.b(i, i2);
        x87Var.b = b;
        u69Var.setBackground(x87Var);
    }

    public final void g(int i, int i2) {
        ysb ysbVar = this.F;
        int v0 = ctb.v0(i2, ysbVar);
        dra draVar = this.a;
        draVar.setTextColor(v0);
        draVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(ctb.v0(i, ysbVar), PorterDuff.Mode.SRC_IN);
            u69 u69Var = this.e;
            u69Var.setColorFilter(porterDuffColorFilter);
            u69Var.setTag(Integer.valueOf(i));
            this.O = true;
        }
        a();
    }

    public Switch getCheckBox() {
        return this.f;
    }

    public int getDefaultImageLeft() {
        return this.S ? 16 : 21;
    }

    public u69 getImageView() {
        return this.e;
    }

    public dra getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public hn getValueTextView() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(int i, boolean z, boolean z2) {
        this.I = z;
        this.H = i;
        if (!z2) {
            this.K = z ? 1.0f : 0.0f;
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
        dra draVar = this.a;
        if (i <= 0) {
            draVar.i(null);
            return;
        }
        draVar.i(new gc(i, this.F, getContext(), false));
        draVar.setDrawablePadding(gl.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        dra draVar = this.a;
        draVar.l(charSequence, false);
        draVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        this.e.setVisibility(8);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        dra draVar = this.a;
        draVar.l(charSequence, false);
        draVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        dra draVar = this.a;
        draVar.l(str, false);
        draVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i3 = ctb.M6;
            int i4 = ctb.N6;
            int i5 = ctb.d6;
            r11.d(i3, i4, i5, i5);
            addView(this.f, uxe.d(37, 20.0f, (ve6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        dra draVar = this.a;
        draVar.l(str, false);
        draVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        u69 u69Var = this.e;
        u69Var.setVisibility(0);
        u69Var.setPadding(0, gl.M(7.0f), 0, 0);
        u69Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        dra draVar = this.a;
        draVar.l(charSequence, false);
        draVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        u69 u69Var = this.e;
        u69Var.setImageResource(i);
        u69Var.setVisibility(0);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        u69Var.setPadding(0, gl.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            ysb ysbVar = this.F;
            Paint e = ysbVar != null ? ysbVar.e("paintDivider") : null;
            if (e == null) {
                e = ctb.j0;
            }
            Paint paint = e;
            int M = gl.M(this.e.getVisibility() == 0 ? this.y ? 72 : this.s : this.n);
            float f = ve6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!ve6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        dra draVar = this.a;
        CharSequence text = draVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        hn hnVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = hnVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(draVar.getText());
            if (!TextUtils.isEmpty(hnVar.getText())) {
                sb.append('\n');
                sb.append(hnVar.getText());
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
        dra draVar = this.d;
        int textHeight = draVar.getTextHeight();
        hn hnVar = this.c;
        int max = ((i5 - Math.max(textHeight, hnVar.getTextHeight())) / 2) + 1;
        int M2 = ve6.a0 ? gl.M(this.n - 6) : (i6 - hnVar.getMeasuredWidth()) - gl.M(this.n - 6);
        if (this.E && !ve6.a0) {
            M2 = (i6 - hnVar.getMeasuredWidth()) - gl.M(this.n);
        }
        hnVar.layout(M2, max, hnVar.getMeasuredWidth() + M2, hnVar.getMeasuredHeight() + max);
        int M3 = ve6.a0 ? gl.M(this.n - 6) : (i6 - draVar.getMeasuredWidth()) - gl.M(this.n - 6);
        draVar.layout(M3, max, draVar.getMeasuredWidth() + M3, draVar.getMeasuredHeight() + max);
        boolean z2 = ve6.a0;
        u69 u69Var = this.e;
        dra draVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - draVar2.getMeasuredWidth()) - gl.M(u69Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = gl.M(u69Var.getVisibility() == 0 ? this.s : this.n);
        }
        dra draVar3 = this.b;
        if (draVar3.getVisibility() == 0) {
            float f = this.w > 50 ? 4 : 2;
            int M4 = gl.M(1.0f) + yo8.D(f, (i5 - draVar2.getTextHeight()) - draVar3.getTextHeight(), 2);
            draVar2.layout(M, M4, draVar2.getMeasuredWidth() + M, draVar2.getMeasuredHeight() + M4);
            int M5 = gl.M(f) + draVar2.getTextHeight() + M4;
            draVar3.layout(M, M5, draVar3.getMeasuredWidth() + M, draVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = gl.M(1.0f) + ((i5 - draVar2.getTextHeight()) / 2);
            draVar2.layout(M, M6, draVar2.getMeasuredWidth() + M, draVar2.getMeasuredHeight() + M6);
        }
        if (u69Var.getVisibility() == 0) {
            int M7 = gl.M(1.0f) + ((((i5 - u69Var.getMeasuredHeight()) / 2) + gl.M(this.w > 50 ? 0.0f : 2.0f)) - u69Var.getPaddingTop());
            int M8 = !ve6.a0 ? gl.M(this.x) : (i6 - u69Var.getMeasuredWidth()) - gl.M(this.x);
            u69Var.layout(M8, M7, u69Var.getMeasuredWidth() + M8, u69Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = gl.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = ve6.a0 ? gl.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - gl.M(23.0f);
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = ve6.a0 ? gl.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - gl.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = gl.M(this.w);
        int i3 = this.M;
        hn hnVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.R) != null) {
            hnVar.c(TextUtils.ellipsize(charSequence, hnVar.getPaint(), gl.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        dra draVar = this.b;
        dra draVar2 = this.d;
        dra draVar3 = this.a;
        if (z) {
            draVar3.measure(yo8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            draVar.measure(yo8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            hnVar.measure(View.MeasureSpec.makeMeasureSpec((size - gl.M(this.n + 103)) - draVar3.getTextWidth(), ve6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            draVar2.measure(View.MeasureSpec.makeMeasureSpec((size - gl.M(this.n + 103)) - draVar3.getTextWidth(), ve6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        } else {
            hnVar.measure(View.MeasureSpec.makeMeasureSpec(size - gl.M(b), ve6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            draVar2.measure(View.MeasureSpec.makeMeasureSpec(size - gl.M(this.n), ve6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(hnVar.d(), draVar2.getTextWidth());
            draVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - gl.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            draVar.measure(View.MeasureSpec.makeMeasureSpec((size - gl.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        }
        u69 u69Var = this.e;
        if (u69Var.getVisibility() == 0) {
            u69Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        dra draVar = this.a;
        draVar.l(charSequence, false);
        draVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        u69 u69Var = this.e;
        u69Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof r69) {
            u69Var.setAnimation((r69) drawable);
        } else {
            u69Var.setImageDrawable(drawable);
        }
        u69Var.setVisibility(0);
        hnVar.setVisibility(8);
        this.h.setVisibility(8);
        u69Var.setPadding(0, gl.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        dra draVar = this.a;
        draVar.l(charSequence, false);
        draVar.i(null);
        this.R = charSequence2;
        hn hnVar = this.c;
        hnVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, hnVar.getPaint(), gl.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        hnVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        dra draVar = this.a;
        draVar.l(str, false);
        draVar.i(null);
        this.R = str2;
        hn hnVar = this.c;
        hnVar.c(TextUtils.ellipsize(str2, hnVar.getPaint(), gl.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        hnVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void s(CharSequence charSequence, CharSequence charSequence2, int i, boolean z) {
        u(charSequence, charSequence2, false, i, z);
    }

    public void setChecked(boolean z) {
        this.f.c(z, true);
    }

    public void setCompactLayout(boolean z) {
        this.S = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        i(z, true);
    }

    public void setImageLeft(int i) {
        this.x = i;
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
        if (this.E != z) {
            this.E = z;
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        dra draVar = this.b;
        if (isEmpty) {
            draVar.setVisibility(8);
        } else {
            draVar.setVisibility(0);
            draVar.l(charSequence, false);
        }
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            tl tlVar = new tl(gl.M(30.0f), this);
            this.L = tlVar;
            if (this.G) {
                tlVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new ul8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new kj5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        dra draVar = this.a;
        draVar.l(charSequence, false);
        draVar.i(null);
        this.R = charSequence2;
        hn hnVar = this.c;
        hnVar.c(charSequence2, false, true);
        u69 u69Var = this.e;
        u69Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof r69) {
            u69Var.setAnimation((r69) drawable);
        } else {
            u69Var.setImageDrawable(drawable);
        }
        u69Var.setVisibility(0);
        hnVar.setVisibility(0);
        this.h.setVisibility(8);
        u69Var.setPadding(0, gl.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        dra draVar = this.a;
        draVar.l(charSequence, false);
        draVar.i(null);
        u69 u69Var = this.e;
        u69Var.setVisibility(0);
        hn hnVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, gl.q.x - ((lj5.h(charSequence, draVar.getTextPaint()) + gl.M(this.s)) + gl.M(16.0f)));
            this.R = charSequence2;
            hnVar.c(TextUtils.ellipsize(charSequence2, hnVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            hnVar.c("", z, true);
        }
        hnVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        u69Var.setTranslationX(0.0f);
        u69Var.setTranslationY(0.0f);
        u69Var.setPadding(0, gl.M(7.0f), 0, 0);
        u69Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    @Override // vsb
    public final void updateColors() {
        ysb ysbVar = this.F;
        if (this.N || this.O) {
            try {
                a();
                return;
            } catch (Exception e) {
                ae4.g(e, true);
                return;
            }
        }
        try {
            int v0 = ctb.v0(ctb.y6, ysbVar);
            int v02 = ctb.v0(ctb.I6, ysbVar);
            int e2 = e(v0);
            int e3 = e(v02);
            if (e2 == v0 && e3 == v02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            ae4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        dra draVar = this.a;
        draVar.l(charSequence, false);
        draVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        u69 u69Var = this.e;
        u69Var.setVisibility(8);
        u69Var.setPadding(0, gl.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        hn hnVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, hnVar.getPaint(), gl.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        hnVar.c(ellipsize, z, true);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.L == null) {
            tl tlVar = new tl(gl.M(30.0f), this);
            this.L = tlVar;
            if (this.G) {
                tlVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public vpb(Context context, ysb ysbVar) {
        this(20, ysbVar, context, false, false);
    }

    public vpb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public vpb(Context context) {
        this(20, null, context, false, false);
    }
}
