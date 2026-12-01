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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vh2 extends FrameLayout {
    public final byte E;
    public final byte F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public View J;
    public View K;
    public int a;
    public final atb b;
    public final hf1 c;
    public final th2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final qh2 r;
    public View s;
    public final uh2 w;
    public final ne0 x;
    public final bc0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public vh2(Context context, int i, int i2, boolean z, atb atbVar) {
        super(context);
        this.b = atbVar;
        this.E = i;
        this.I = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            th2 th2Var = new th2(this, context, b2);
            this.d = th2Var;
            or7.i(th2Var);
            th2Var.setEllipsizeByGradient(true);
            th2Var.setRightPadding(gl.M(8.0f));
            th2Var.getDrawable().r(true, false);
            th2Var.setTag(Integer.valueOf(etb.v0((i == 1 || i == 5) ? etb.j5 : etb.G6, atbVar)));
            th2Var.setTextSize(gl.M(16.0f));
            if (i == 7) {
                th2Var.setTypeface(gl.o());
            }
            if (i == 3) {
                th2Var.setGravity(19);
                addView(th2Var, vxe.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                th2Var.setPadding(0, 0, 0, gl.M(3.0f));
            } else {
                th2Var.setRightPadding(gl.M(i2));
                th2Var.setGravity((ue6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = ue6.a0;
                    addView(th2Var, vxe.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = ue6.a0;
                    addView(th2Var, vxe.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = th2Var;
        } else {
            hf1 hf1Var = new hf1(b, context, this);
            this.c = hf1Var;
            or7.i(hf1Var);
            hf1Var.setTag(Integer.valueOf(etb.v0((i == 1 || i == 5) ? etb.j5 : etb.G6, atbVar)));
            hf1Var.setTextSize(1, 16.0f);
            hf1Var.setLines(1);
            hf1Var.setMaxLines(1);
            hf1Var.setSingleLine(true);
            hf1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                hf1Var.setTypeface(gl.o());
            }
            if (i == 3) {
                hf1Var.setGravity(19);
                addView(hf1Var, vxe.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                hf1Var.setPadding(0, 0, 0, gl.M(3.0f));
            } else {
                hf1Var.setGravity((ue6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = ue6.a0;
                    addView(hf1Var, vxe.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = ue6.a0;
                    addView(hf1Var, vxe.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = hf1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? etb.m5 : etb.I6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ue6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, vxe.d(-2, -1.0f, (ue6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            qh2 qh2Var = new qh2(21, atbVar, context);
            this.r = qh2Var;
            this.h = qh2Var;
            qh2Var.setDrawUnchecked(true);
            qh2Var.a(true, false);
            qh2Var.setDrawBackgroundAsArc(10);
            this.F = (byte) 21;
            boolean z7 = ue6.a0;
            addView(qh2Var, vxe.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(atbVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.F = (byte) 18;
            if (i == 5) {
                boolean z8 = ue6.a0;
                addView(checkBoxSquare, vxe.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, vxe.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = ue6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, vxe.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, vxe.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            uh2 uh2Var = new uh2(this, context, R.drawable.msg_folders_groups);
            this.w = uh2Var;
            addView(uh2Var, vxe.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            uh2 uh2Var2 = new uh2(this, context, 0);
            this.w = uh2Var2;
            addView(uh2Var2, vxe.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new bc0((atb) null);
            ne0 ne0Var = new ne0(context);
            this.x = ne0Var;
            ne0Var.setRoundRadius(gl.M(17.0f));
            addView(ne0Var, vxe.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.E;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        qh2 qh2Var = this.r;
        return qh2Var != null ? qh2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        qh2 qh2Var = this.r;
        if (qh2Var != null) {
            qh2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(k1 k1Var, t tVar) {
        View view = this.J;
        if (k1Var != null) {
            if (view == null) {
                View view2 = new View(getContext());
                this.J = view2;
                int i = etb.i6;
                atb atbVar = this.b;
                rf0 f0 = etb.f0(etb.v0(i, atbVar), 2, -1);
                ytb M = cub.M(i);
                view2.setBackground(f0);
                cub.j(view2, f0, null, M, atbVar);
                addView(this.J, vxe.e(-1, -1, or7.D1));
            }
            this.J.setOnClickListener(k1Var);
        } else if (view != null) {
            removeView(view);
            this.J = null;
        }
        View view3 = this.K;
        if (tVar == null) {
            if (view3 != null) {
                removeView(view3);
                this.K = null;
                return;
            }
            return;
        }
        if (view3 == null) {
            View view4 = new View(getContext());
            this.K = view4;
            addView(view4, vxe.e(56, -1, ue6.a0 ? 5 : 3));
        }
        this.K.setOnClickListener(tVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.I) {
            th2 th2Var = this.d;
            th2Var.c(yw3.m(charSequence, th2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        qh2 qh2Var = this.r;
        if (qh2Var != null) {
            qh2Var.a(z, z3);
        } else {
            this.n.a(z, z3);
        }
        this.f.setText(str);
        this.G = z2;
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
        this.s.setTranslationX(ue6.a0 ? (view.getRight() - f) - gl.M(20.0f) : view.getLeft() + f + gl.M(4.0f));
    }

    public final void g() {
        boolean z = this.I;
        atb atbVar = this.b;
        byte b = this.E;
        if (z) {
            cub.U(this.d, (b == 1 || b == 5) ? etb.j5 : etb.G6, atbVar);
        } else {
            int i = (b == 1 || b == 5) ? etb.j5 : etb.G6;
            hf1 hf1Var = this.c;
            cub.X(hf1Var, i, atbVar);
            cub.G(hf1Var, (b == 1 || b == 5) ? etb.k5 : etb.J6, atbVar);
        }
        cub.X(this.f, (b == 1 || b == 5) ? etb.m5 : etb.I6, atbVar);
    }

    public hn getAnimatedTextView() {
        return this.d;
    }

    public qh2 getCheckBoxRound() {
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
        if (this.G) {
            int M = gl.M(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.E == 7) {
                M += gl.M(39.0f);
            }
            atb atbVar = this.b;
            Paint e = atbVar != null ? atbVar.e("paintDivider") : null;
            if (e == null) {
                e = etb.j0;
            }
            Paint paint = e;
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
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        th2 th2Var = this.d;
        if (th2Var != null) {
            accessibilityNodeInfo.setText(th2Var.getText());
        } else {
            hf1 hf1Var = this.c;
            if (hf1Var != null) {
                accessibilityNodeInfo.setText(hf1Var.getText());
            }
        }
        accessibilityNodeInfo.setChecked(b());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        View view = this.h;
        byte b = this.F;
        View view2 = this.e;
        TextView textView = this.f;
        byte b2 = this.E;
        if (b2 == 3) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(gl.M(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - gl.M(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(gl.M(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(f), TLObject.FLAG_30));
            setMeasuredDimension(gl.M(29.0f) + view2.getMeasuredWidth(), gl.M(50.0f));
        } else if (this.H) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(50.0f) + (this.G ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - gl.M(a() ? 60.0f : 34.0f);
            if (this.I) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= gl.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                measuredWidth -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = measuredWidth / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            int measuredWidth2 = textView.getMeasuredWidth();
            uh2 uh2Var = this.w;
            if (uh2Var != null) {
                uh2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = m00.A(11.0f, uh2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(zo8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(zo8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            ne0 ne0Var = this.x;
            if (ne0Var != null) {
                ne0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(gl.M(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(f2), TLObject.FLAG_30));
        }
        View view3 = this.J;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.J.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.K;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), TLObject.FLAG_30));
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
            cub.x(this, mutate, etb.G6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, vxe.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(q53.h).start();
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
        if (this.I) {
            return;
        }
        this.H = z;
        View view = this.e;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        View view2 = this.h;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
        boolean z2 = this.H;
        hf1 hf1Var = this.c;
        if (z2) {
            hf1Var.setLines(0);
            hf1Var.setMaxLines(0);
            hf1Var.setSingleLine(false);
            hf1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            hf1Var.setLines(1);
            hf1Var.setMaxLines(1);
            hf1Var.setSingleLine(true);
            hf1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = gl.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.G = z;
    }

    public void setPad(int i) {
        int M = gl.M(i * 40 * (ue6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        ne0 ne0Var = this.x;
        if (ne0Var != null) {
            ne0Var.setTranslationX(f);
        }
        View view2 = this.J;
        if (view2 != null) {
            view2.setTranslationX(f);
        }
        View view3 = this.K;
        if (view3 != null) {
            view3.setTranslationX(f);
        }
    }

    public void setTextColor(int i) {
        if (this.I) {
            th2 th2Var = this.d;
            cub.q(th2Var);
            th2Var.setTextColor(i);
            return;
        }
        hf1 hf1Var = this.c;
        cub.q(hf1Var);
        hf1Var.setTextColor(i);
        byte b = this.E;
        int i2 = (b == 1 || b == 5) ? etb.k5 : etb.J6;
        if (hf1Var.getLinkTextColors() != null) {
            int defaultColor = hf1Var.getLinkTextColors().getDefaultColor();
            atb atbVar = this.b;
            if (defaultColor == etb.v0(i2, atbVar)) {
                cub.G(hf1Var, i2, atbVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        bc0 bc0Var = this.y;
        bc0Var.k(tLObject);
        this.x.g(tLObject, bc0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? rgc.r((TLRPC.User) tLObject) : pw2.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == fg7.s1(dgc.t0).M3) {
            r = ue6.M0(2131752427, null);
        }
        if (!this.I) {
            this.c.setText(r);
        } else {
            th2 th2Var = this.d;
            th2Var.setText(yw3.m(r, th2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public vh2(Context context, int i) {
        this(context, i, 17, false, null);
    }

    public vh2(int i, atb atbVar, Context context) {
        this(context, i, 17, false, atbVar);
    }
}
