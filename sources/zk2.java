// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zk2 extends FrameLayout {
    public final byte H;
    public final byte I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public View M;
    public View N;
    public int a;
    public final bqd b;
    public final rh1 c;
    public final xk2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final vk2 r;
    public View s;
    public final yk2 w;
    public final vg0 x;
    public final je0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public zk2(int i, int i2, bqd bqdVar, Context context, boolean z) {
        super(context);
        this.b = bqdVar;
        this.H = i;
        this.L = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            xk2 xk2Var = new xk2(this, context, b2);
            this.d = xk2Var;
            q28.i(xk2Var);
            xk2Var.setEllipsizeByGradient(true);
            xk2Var.setRightPadding(an.M(8.0f));
            xk2Var.getDrawable().r(true, false);
            xk2Var.setTag(Integer.valueOf(fqd.u0((i == 1 || i == 5) ? fqd.d5 : fqd.A6, bqdVar)));
            xk2Var.setTextSize(an.M(16.0f));
            if (i == 7) {
                xk2Var.setTypeface(an.o());
            }
            if (i == 3) {
                xk2Var.setGravity(19);
                addView(xk2Var, hyg.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                xk2Var.setPadding(0, 0, 0, an.M(3.0f));
            } else {
                xk2Var.setRightPadding(an.M(i2));
                xk2Var.setGravity((oo6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = oo6.a0;
                    addView(xk2Var, hyg.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = oo6.a0;
                    addView(xk2Var, hyg.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = xk2Var;
        } else {
            rh1 rh1Var = new rh1(b, context, this);
            this.c = rh1Var;
            q28.i(rh1Var);
            rh1Var.setTag(Integer.valueOf(fqd.u0((i == 1 || i == 5) ? fqd.d5 : fqd.A6, bqdVar)));
            rh1Var.setTextSize(1, 16.0f);
            rh1Var.setLines(1);
            rh1Var.setMaxLines(1);
            rh1Var.setSingleLine(true);
            rh1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                rh1Var.setTypeface(an.o());
            }
            if (i == 3) {
                rh1Var.setGravity(19);
                addView(rh1Var, hyg.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                rh1Var.setPadding(0, 0, 0, an.M(3.0f));
            } else {
                rh1Var.setGravity((oo6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = oo6.a0;
                    addView(rh1Var, hyg.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = oo6.a0;
                    addView(rh1Var, hyg.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = rh1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? fqd.g5 : fqd.C6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((oo6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, hyg.d(-2, -1.0f, (oo6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            vk2 vk2Var = new vk2(21, bqdVar, context);
            this.r = vk2Var;
            this.h = vk2Var;
            vk2Var.setDrawUnchecked(true);
            vk2Var.a(true, false);
            vk2Var.setDrawBackgroundAsArc(10);
            this.I = (byte) 21;
            boolean z7 = oo6.a0;
            addView(vk2Var, hyg.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(bqdVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.I = (byte) 18;
            if (i == 5) {
                boolean z8 = oo6.a0;
                addView(checkBoxSquare, hyg.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, hyg.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = oo6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, hyg.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, hyg.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            yk2 yk2Var = new yk2(this, context, R.drawable.msg_folders_groups);
            this.w = yk2Var;
            addView(yk2Var, hyg.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            yk2 yk2Var2 = new yk2(this, context, 0);
            this.w = yk2Var2;
            addView(yk2Var2, hyg.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new je0((bqd) null);
            vg0 vg0Var = new vg0(context);
            this.x = vg0Var;
            vg0Var.setRoundRadius(an.M(17.0f));
            addView(vg0Var, hyg.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.H;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        vk2 vk2Var = this.r;
        return vk2Var != null ? vk2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        vk2 vk2Var = this.r;
        if (vk2Var != null) {
            vk2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(s91 s91Var, s sVar) {
        View view = this.M;
        if (s91Var != null) {
            if (view == null) {
                View view2 = new View(getContext());
                this.M = view2;
                int i = fqd.c6;
                bqd bqdVar = this.b;
                f3a d0 = fqd.d0(fqd.u0(i, bqdVar), 2, -1);
                drd M = hrd.M(i);
                view2.setBackground(d0);
                hrd.j(view2, d0, null, M, bqdVar);
                addView(this.M, hyg.e(-1, -1, q28.D1));
            }
            this.M.setOnClickListener(s91Var);
        } else if (view != null) {
            removeView(view);
            this.M = null;
        }
        View view3 = this.N;
        if (sVar == null) {
            if (view3 != null) {
                removeView(view3);
                this.N = null;
                return;
            }
            return;
        }
        if (view3 == null) {
            View view4 = new View(getContext());
            this.N = view4;
            addView(view4, hyg.e(56, -1, oo6.a0 ? 5 : 3));
        }
        this.N.setOnClickListener(sVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.L) {
            xk2 xk2Var = this.d;
            xk2Var.c(o24.m(charSequence, xk2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        vk2 vk2Var = this.r;
        if (vk2Var != null) {
            vk2Var.a(z, z3);
        } else {
            this.n.a(z, z3);
        }
        this.f.setText(str);
        this.J = z2;
        setWillNotDraw(!z2);
    }

    public final void f() {
        float f;
        View view = this.e;
        if (this.s == null) {
            return;
        }
        try {
            f = view.getMeasuredWidth();
        } catch (Exception unused) {
            f = 0.0f;
        }
        this.s.setTranslationX(oo6.a0 ? (view.getRight() - f) - an.M(20.0f) : view.getLeft() + f + an.M(4.0f));
    }

    public final void g() {
        boolean z = this.L;
        bqd bqdVar = this.b;
        byte b = this.H;
        if (z) {
            hrd.U(this.d, (b == 1 || b == 5) ? fqd.d5 : fqd.A6, bqdVar);
        } else {
            int i = (b == 1 || b == 5) ? fqd.d5 : fqd.A6;
            rh1 rh1Var = this.c;
            hrd.X(rh1Var, i, bqdVar);
            hrd.G(rh1Var, (b == 1 || b == 5) ? fqd.e5 : fqd.D6, bqdVar);
        }
        hrd.X(this.f, (b == 1 || b == 5) ? fqd.g5 : fqd.C6, bqdVar);
    }

    public ip getAnimatedTextView() {
        return this.d;
    }

    public vk2 getCheckBoxRound() {
        return this.r;
    }

    public View getCheckBoxView() {
        return this.h;
    }

    public TextView getTextView() {
        return this.c;
    }

    public TextView getValueTextView() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.J) {
            int M = an.M(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.H == 7) {
                M += an.M(39.0f);
            }
            bqd bqdVar = this.b;
            Paint c = bqdVar != null ? bqdVar.c("paintDivider") : null;
            if (c == null) {
                c = fqd.h0;
            }
            Paint paint = c;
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
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        xk2 xk2Var = this.d;
        if (xk2Var != null) {
            accessibilityNodeInfo.setText(xk2Var.getText());
        } else {
            rh1 rh1Var = this.c;
            if (rh1Var != null) {
                accessibilityNodeInfo.setText(rh1Var.getText());
            }
        }
        accessibilityNodeInfo.setChecked(b());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        View view = this.h;
        byte b = this.I;
        View view2 = this.e;
        TextView textView = this.f;
        byte b2 = this.H;
        if (b2 == 3) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(an.M(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - an.M(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(an.M(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(f), TLObject.FLAG_30));
            setMeasuredDimension(an.M(29.0f) + view2.getMeasuredWidth(), an.M(50.0f));
        } else if (this.K) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(50.0f) + (this.J ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - an.M(a() ? 60.0f : 34.0f);
            if (this.L) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= an.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                measuredWidth -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = measuredWidth / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            int measuredWidth2 = textView.getMeasuredWidth();
            yk2 yk2Var = this.w;
            if (yk2Var != null) {
                yk2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = wr1.h(11.0f, yk2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(g09.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(g09.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            vg0 vg0Var = this.x;
            if (vg0Var != null) {
                vg0Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(an.M(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(f2), TLObject.FLAG_30));
        }
        View view3 = this.M;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.M.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.N;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(an.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(16.0f), TLObject.FLAG_30));
        }
    }

    public void setCollapsed(Boolean bool) {
        View view = this.s;
        if (bool == null) {
            if (view != null) {
                removeView(view);
                this.s = null;
                return;
            }
            return;
        }
        if (view == null) {
            this.s = new View(getContext());
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
            hrd.x(this, mutate, fqd.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, hyg.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(c93.h).start();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.e.setAlpha(z ? 1.0f : 0.5f);
        this.f.setAlpha(z ? 1.0f : 0.5f);
        this.h.setAlpha(z ? 1.0f : 0.5f);
    }

    public void setIcon(int i) {
        this.r.setIcon(i);
    }

    public void setMultiline(boolean z) {
        if (this.L) {
            return;
        }
        this.K = z;
        View view = this.e;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        View view2 = this.h;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
        boolean z2 = this.K;
        rh1 rh1Var = this.c;
        if (z2) {
            rh1Var.setLines(0);
            rh1Var.setMaxLines(0);
            rh1Var.setSingleLine(false);
            rh1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            rh1Var.setLines(1);
            rh1Var.setMaxLines(1);
            rh1Var.setSingleLine(true);
            rh1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = an.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.J = z;
    }

    public void setPad(int i) {
        int M = an.M(i * 40 * (oo6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        vg0 vg0Var = this.x;
        if (vg0Var != null) {
            vg0Var.setTranslationX(f);
        }
        View view2 = this.M;
        if (view2 != null) {
            view2.setTranslationX(f);
        }
        View view3 = this.N;
        if (view3 != null) {
            view3.setTranslationX(f);
        }
    }

    public void setTextColor(int i) {
        if (this.L) {
            xk2 xk2Var = this.d;
            hrd.q(xk2Var);
            xk2Var.setTextColor(i);
            return;
        }
        rh1 rh1Var = this.c;
        hrd.q(rh1Var);
        rh1Var.setTextColor(i);
        byte b = this.H;
        int i2 = (b == 1 || b == 5) ? fqd.e5 : fqd.D6;
        if (rh1Var.getLinkTextColors() != null) {
            int defaultColor = rh1Var.getLinkTextColors().getDefaultColor();
            bqd bqdVar = this.b;
            if (defaultColor == fqd.u0(i2, bqdVar)) {
                hrd.G(rh1Var, i2, bqdVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        je0 je0Var = this.y;
        je0Var.k(tLObject);
        this.x.g(tLObject, je0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? nee.r((TLRPC.User) tLObject) : a03.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == wp7.w1(aee.w0).R3) {
            r = oo6.M0(2131752397, null);
        }
        if (!this.L) {
            this.c.setText(r);
        } else {
            xk2 xk2Var = this.d;
            xk2Var.setText(o24.m(r, xk2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public zk2(Context context, int i) {
        this(i, 17, null, context, false);
    }

    public zk2(int i, bqd bqdVar, Context context) {
        this(i, 17, bqdVar, context, false);
    }
}
