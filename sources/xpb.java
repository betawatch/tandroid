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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class xpb extends FrameLayout implements xsb {
    public static final /* synthetic */ int W = 0;
    public boolean E;
    public final atb F;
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
    public final era a;
    public final era b;
    public final hn c;
    public final era d;
    public final w69 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public xpb(int i, atb atbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.w = (byte) 50;
        this.x = 21;
        this.F = atbVar;
        this.n = i;
        era eraVar = new era(context);
        this.a = eraVar;
        cub.W(eraVar, z ? etb.j5 : etb.G6, atbVar);
        eraVar.setTextSize(16);
        eraVar.setGravity(ue6.a0 ? 5 : 3);
        eraVar.setImportantForAccessibility(2);
        addView(eraVar, vxe.c(-1.0f, -2));
        era eraVar2 = new era(context);
        this.b = eraVar2;
        cub.W(eraVar2, z ? etb.p5 : etb.y6, atbVar);
        eraVar2.setTextSize(13);
        eraVar2.setGravity(ue6.a0 ? 5 : 3);
        eraVar2.setImportantForAccessibility(2);
        addView(eraVar2, vxe.c(-1.0f, -2));
        hn hnVar = new hn(context, false, true, true);
        this.c = hnVar;
        cub.U(hnVar, z ? etb.n5 : etb.I6, atbVar);
        hnVar.setPadding(0, gl.M(18.0f), 0, gl.M(18.0f));
        hnVar.setTextSize(gl.M(16.0f));
        hnVar.setGravity(ue6.a0 ? 3 : 5);
        hnVar.setImportantForAccessibility(2);
        hnVar.setTranslationY(gl.M(-2.0f));
        addView(hnVar);
        era eraVar3 = new era(context);
        this.d = eraVar3;
        Boolean bool = Boolean.FALSE;
        if (!eraVar3.Q) {
            eraVar3.o0 = true;
            eraVar3.q0 = bool;
            eraVar3.m();
            eraVar3.b();
        }
        eraVar3.r0 = 18;
        eraVar3.m();
        cub.W(eraVar3, z ? etb.n5 : etb.I6, atbVar);
        eraVar3.setGravity(ue6.a0 ? 3 : 5);
        eraVar3.setTextSize(16);
        eraVar3.setImportantForAccessibility(2);
        eraVar3.setVisibility(8);
        addView(eraVar3);
        w69 w69Var = new w69(context);
        this.e = w69Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        w69Var.setScaleType(scaleType);
        cub.s(w69Var, z ? etb.J5 : etb.m6, atbVar, PorterDuff.Mode.SRC_IN);
        addView(w69Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, atbVar);
            this.f = r3;
            int i2 = etb.M6;
            int i3 = etb.N6;
            int i4 = etb.d6;
            r3.d(i2, i3, i4, i4);
            addView(this.f, vxe.d(37, 20.0f, (ue6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        jh4 jh4Var = new jh4();
        jh4Var.f = etb.w0(null, etb.Ck, false);
        jh4Var.n = false;
        spannableStringBuilder.setSpan(jh4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        era eraVar = this.a;
        int intValue = eraVar.getTag() instanceof Integer ? ((Integer) eraVar.getTag()).intValue() : etb.G6;
        atb atbVar = this.F;
        int v0 = etb.v0(intValue, atbVar);
        if (intValue != etb.j5 && intValue != etb.G6) {
            v0 = e(v0);
        }
        if (this.N) {
            eraVar.setTextColor(v0);
        }
        if (this.O) {
            w69 w69Var = this.e;
            if (w69Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) w69Var.getTag()).intValue();
                int v02 = etb.v0(intValue2, atbVar);
                if (intValue2 != etb.J5 && intValue2 != etb.m6) {
                    v02 = e(v02);
                }
                if (v02 != this.P || w69Var.getColorFilter() != this.Q) {
                    this.P = v02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    w69Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(etb.v0(etb.y6, atbVar)));
        int i = etb.I6;
        this.c.setTextColor(e(etb.v0(i, atbVar)));
        this.d.setTextColor(e(etb.v0(i, atbVar)));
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
                paint.setColor(etb.v0(etb.O5, this.F));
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
            if (ue6.a0) {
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
        w69 w69Var = this.e;
        w69Var.setVisibility(0);
        w69Var.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        w69Var.setTranslationX(gl.M(ue6.a0 ? 0.0f : -3.0f));
        w69Var.setImageResource(i3);
        this.O = false;
        w69Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        atb atbVar = this.F;
        boolean b = atbVar != null ? atbVar.b() : etb.I.o();
        w87 w87Var = new w87((byte) 1);
        w87Var.b(i, i2);
        w87Var.b = b;
        w69Var.setBackground(w87Var);
    }

    public final void g(int i, int i2) {
        atb atbVar = this.F;
        int v0 = etb.v0(i2, atbVar);
        era eraVar = this.a;
        eraVar.setTextColor(v0);
        eraVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(etb.v0(i, atbVar), PorterDuff.Mode.SRC_IN);
            w69 w69Var = this.e;
            w69Var.setColorFilter(porterDuffColorFilter);
            w69Var.setTag(Integer.valueOf(i));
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

    public w69 getImageView() {
        return this.e;
    }

    public era getTextView() {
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
        era eraVar = this.a;
        if (i <= 0) {
            eraVar.i(null);
            return;
        }
        eraVar.i(new gc(i, this.F, getContext(), false));
        eraVar.setDrawablePadding(gl.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        era eraVar = this.a;
        eraVar.l(charSequence, false);
        eraVar.i(null);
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
        era eraVar = this.a;
        eraVar.l(charSequence, false);
        eraVar.i(null);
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
        era eraVar = this.a;
        eraVar.l(str, false);
        eraVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i3 = etb.M6;
            int i4 = etb.N6;
            int i5 = etb.d6;
            r11.d(i3, i4, i5, i5);
            addView(this.f, vxe.d(37, 20.0f, (ue6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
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
        era eraVar = this.a;
        eraVar.l(str, false);
        eraVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        w69 w69Var = this.e;
        w69Var.setVisibility(0);
        w69Var.setPadding(0, gl.M(7.0f), 0, 0);
        w69Var.setImageResource(i);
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
        era eraVar = this.a;
        eraVar.l(charSequence, false);
        eraVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        w69 w69Var = this.e;
        w69Var.setImageResource(i);
        w69Var.setVisibility(0);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        w69Var.setPadding(0, gl.M(7.0f), 0, 0);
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
            atb atbVar = this.F;
            Paint e = atbVar != null ? atbVar.e("paintDivider") : null;
            if (e == null) {
                e = etb.j0;
            }
            Paint paint = e;
            int M = gl.M(this.e.getVisibility() == 0 ? this.y ? 72 : this.s : this.n);
            float f = ue6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!ue6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        era eraVar = this.a;
        CharSequence text = eraVar.getText();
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
            sb.append(eraVar.getText());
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
        era eraVar = this.d;
        int textHeight = eraVar.getTextHeight();
        hn hnVar = this.c;
        int max = ((i5 - Math.max(textHeight, hnVar.getTextHeight())) / 2) + 1;
        int M2 = ue6.a0 ? gl.M(this.n - 6) : (i6 - hnVar.getMeasuredWidth()) - gl.M(this.n - 6);
        if (this.E && !ue6.a0) {
            M2 = (i6 - hnVar.getMeasuredWidth()) - gl.M(this.n);
        }
        hnVar.layout(M2, max, hnVar.getMeasuredWidth() + M2, hnVar.getMeasuredHeight() + max);
        int M3 = ue6.a0 ? gl.M(this.n - 6) : (i6 - eraVar.getMeasuredWidth()) - gl.M(this.n - 6);
        eraVar.layout(M3, max, eraVar.getMeasuredWidth() + M3, eraVar.getMeasuredHeight() + max);
        boolean z2 = ue6.a0;
        w69 w69Var = this.e;
        era eraVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - eraVar2.getMeasuredWidth()) - gl.M(w69Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = gl.M(w69Var.getVisibility() == 0 ? this.s : this.n);
        }
        era eraVar3 = this.b;
        if (eraVar3.getVisibility() == 0) {
            float f = this.w > 50 ? 4 : 2;
            int M4 = gl.M(1.0f) + zo8.D(f, (i5 - eraVar2.getTextHeight()) - eraVar3.getTextHeight(), 2);
            eraVar2.layout(M, M4, eraVar2.getMeasuredWidth() + M, eraVar2.getMeasuredHeight() + M4);
            int M5 = gl.M(f) + eraVar2.getTextHeight() + M4;
            eraVar3.layout(M, M5, eraVar3.getMeasuredWidth() + M, eraVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = gl.M(1.0f) + ((i5 - eraVar2.getTextHeight()) / 2);
            eraVar2.layout(M, M6, eraVar2.getMeasuredWidth() + M, eraVar2.getMeasuredHeight() + M6);
        }
        if (w69Var.getVisibility() == 0) {
            int M7 = gl.M(1.0f) + ((((i5 - w69Var.getMeasuredHeight()) / 2) + gl.M(this.w > 50 ? 0.0f : 2.0f)) - w69Var.getPaddingTop());
            int M8 = !ue6.a0 ? gl.M(this.x) : (i6 - w69Var.getMeasuredWidth()) - gl.M(this.x);
            w69Var.layout(M8, M7, w69Var.getMeasuredWidth() + M8, w69Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = gl.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = ue6.a0 ? gl.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - gl.M(23.0f);
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = ue6.a0 ? gl.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - gl.M(22.0f);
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
        era eraVar = this.b;
        era eraVar2 = this.d;
        era eraVar3 = this.a;
        if (z) {
            eraVar3.measure(zo8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            eraVar.measure(zo8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            hnVar.measure(View.MeasureSpec.makeMeasureSpec((size - gl.M(this.n + 103)) - eraVar3.getTextWidth(), ue6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            eraVar2.measure(View.MeasureSpec.makeMeasureSpec((size - gl.M(this.n + 103)) - eraVar3.getTextWidth(), ue6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        } else {
            hnVar.measure(View.MeasureSpec.makeMeasureSpec(size - gl.M(b), ue6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            eraVar2.measure(View.MeasureSpec.makeMeasureSpec(size - gl.M(this.n), ue6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(hnVar.d(), eraVar2.getTextWidth());
            eraVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - gl.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            eraVar.measure(View.MeasureSpec.makeMeasureSpec((size - gl.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        }
        w69 w69Var = this.e;
        if (w69Var.getVisibility() == 0) {
            w69Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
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
        era eraVar = this.a;
        eraVar.l(charSequence, false);
        eraVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        w69 w69Var = this.e;
        w69Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof t69) {
            w69Var.setAnimation((t69) drawable);
        } else {
            w69Var.setImageDrawable(drawable);
        }
        w69Var.setVisibility(0);
        hnVar.setVisibility(8);
        this.h.setVisibility(8);
        w69Var.setPadding(0, gl.M(6.0f), 0, 0);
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
        era eraVar = this.a;
        eraVar.l(charSequence, false);
        eraVar.i(null);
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
        era eraVar = this.a;
        eraVar.l(str, false);
        eraVar.i(null);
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
        era eraVar = this.b;
        if (isEmpty) {
            eraVar.setVisibility(8);
        } else {
            eraVar.setVisibility(0);
            eraVar.l(charSequence, false);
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
        addOnAttachStateChangeListener(new vl8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new jj5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        era eraVar = this.a;
        eraVar.l(charSequence, false);
        eraVar.i(null);
        this.R = charSequence2;
        hn hnVar = this.c;
        hnVar.c(charSequence2, false, true);
        w69 w69Var = this.e;
        w69Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof t69) {
            w69Var.setAnimation((t69) drawable);
        } else {
            w69Var.setImageDrawable(drawable);
        }
        w69Var.setVisibility(0);
        hnVar.setVisibility(0);
        this.h.setVisibility(8);
        w69Var.setPadding(0, gl.M(6.0f), 0, 0);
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
        era eraVar = this.a;
        eraVar.l(charSequence, false);
        eraVar.i(null);
        w69 w69Var = this.e;
        w69Var.setVisibility(0);
        hn hnVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, gl.q.x - ((kj5.h(charSequence, eraVar.getTextPaint()) + gl.M(this.s)) + gl.M(16.0f)));
            this.R = charSequence2;
            hnVar.c(TextUtils.ellipsize(charSequence2, hnVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            hnVar.c("", z, true);
        }
        hnVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        w69Var.setTranslationX(0.0f);
        w69Var.setTranslationY(0.0f);
        w69Var.setPadding(0, gl.M(7.0f), 0, 0);
        w69Var.setImageResource(i);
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

    @Override // xsb
    public final void updateColors() {
        atb atbVar = this.F;
        if (this.N || this.O) {
            try {
                a();
                return;
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        try {
            int v0 = etb.v0(etb.y6, atbVar);
            int v02 = etb.v0(etb.I6, atbVar);
            int e2 = e(v0);
            int e3 = e(v02);
            if (e2 == v0 && e3 == v02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            zd4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        era eraVar = this.a;
        eraVar.l(charSequence, false);
        eraVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        w69 w69Var = this.e;
        w69Var.setVisibility(8);
        w69Var.setPadding(0, gl.M(7.0f), 0, 0);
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

    @Override // xsb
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

    public xpb(Context context, atb atbVar) {
        this(20, atbVar, context, false, false);
    }

    public xpb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public xpb(Context context) {
        this(20, null, context, false, false);
    }
}
