// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Editable;
import android.text.InputFilter;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class vu3 extends FrameLayout implements hq7, qqa {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public hb L;
    public final int M;
    public final trb N;
    public boolean O;
    public boolean P;
    public final p1 Q;
    public boolean R;
    public float S;
    public boolean T;
    public boolean U;
    public int V;
    public final qu3 a;
    public final e41 b;
    public final ne9 c;
    public ru3 d;
    public boolean e;
    public rqa f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public vu3(Context context, rqa rqaVar, e eVar, int i, boolean z, trb trbVar) {
        super(context);
        this.F = true;
        this.Q = new p1(this, (byte) 28);
        this.V = 2;
        this.J = z;
        this.N = trbVar;
        this.M = i;
        this.h = eVar;
        this.f = rqaVar;
        rqaVar.r.add(this);
        qu3 qu3Var = new qu3(this, context, trbVar, i);
        this.a = qu3Var;
        qu3Var.setImeOptions(TLObject.FLAG_28);
        qu3Var.setInputType(qu3Var.getInputType() | TLObject.FLAG_14);
        qu3Var.setFocusable(qu3Var.isEnabled());
        qu3Var.setCursorSize(hl.M(20.0f));
        qu3Var.setCursorWidth(1.5f);
        int i2 = xrb.G6;
        vsb.l(qu3Var, 30, i2, trbVar);
        if (i == 0) {
            qu3Var.setTextSize(1, 18.0f);
            qu3Var.setMaxLines(4);
            qu3Var.setGravity((xd6.a0 ? 5 : 3) | 16);
            qu3Var.setBackground(null);
            vsb.F(qu3Var, xrb.k6, xrb.l6, xrb.p7, trbVar);
            vsb.D(qu3Var, xrb.H6, trbVar);
            vsb.X(qu3Var, i2, trbVar);
            vsb.l(qu3Var, 36, xrb.mg, trbVar);
            qu3Var.setPadding(xd6.a0 ? hl.M(40.0f) : 0, 0, xd6.a0 ? 0 : hl.M(40.0f), hl.M(11.0f));
            boolean z2 = xd6.a0;
            addView(qu3Var, rwe.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            qu3Var.setTextSize(1, 16.0f);
            qu3Var.setMaxLines(8);
            qu3Var.setGravity(19);
            qu3Var.setAllowTextEntitiesIntersection(true);
            qu3Var.setHintTextColor(-1929379841);
            qu3Var.setTextColor(-1);
            qu3Var.setCursorColor(-1);
            qu3Var.setBackground(null);
            qu3Var.setClipToPadding(false);
            qu3Var.setPadding(0, hl.M(9.0f), 0, hl.M(9.0f));
            qu3Var.setHandlesColor(-1);
            qu3Var.setHighlightColor(822083583);
            qu3Var.setLinkTextColor(-12147733);
            qu3Var.E = -1;
            qu3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(qu3Var, rwe.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            qu3Var.setTextSize(1, 18.0f);
            qu3Var.setMaxLines(4);
            qu3Var.setGravity(19);
            vsb.D(qu3Var, xrb.t5, trbVar);
            vsb.X(qu3Var, xrb.j5, trbVar);
            qu3Var.setBackground(null);
            qu3Var.setPadding(0, hl.M(11.0f), 0, hl.M(12.0f));
            addView(qu3Var, rwe.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            qu3Var.setTextSize(1, 18.0f);
            qu3Var.setMaxLines(4);
            qu3Var.setGravity(19);
            vsb.D(qu3Var, xrb.t5, trbVar);
            vsb.X(qu3Var, xrb.j5, trbVar);
            qu3Var.setBackground(null);
            qu3Var.setPadding(0, hl.M(11.0f), 0, hl.M(12.0f));
            addView(qu3Var, rwe.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        e41 e41Var = new e41(this, context);
        this.b = e41Var;
        e41Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ne9 ne9Var = new ne9(context);
        this.c = ne9Var;
        e41Var.setImageDrawable(ne9Var);
        if (i == 0) {
            vsb.x(this, ne9Var, xrb.Oe, trbVar, PorterDuff.Mode.MULTIPLY);
            ne9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(e41Var, rwe.d(48, 48.0f, (xd6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            ne9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            ne9Var.a(R.drawable.input_smile, false);
            addView(e41Var, rwe.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            vsb.x(this, ne9Var, xrb.Oe, trbVar, PorterDuff.Mode.MULTIPLY);
            ne9Var.a(R.drawable.input_smile, false);
            addView(e41Var, rwe.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            vsb.x(this, ne9Var, xrb.f7, trbVar, PorterDuff.Mode.MULTIPLY);
            ne9Var.a(R.drawable.input_smile, false);
            addView(e41Var, rwe.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            vsb.x(this, ne9Var, xrb.Oe, trbVar, PorterDuff.Mode.MULTIPLY);
            ne9Var.a(R.drawable.input_smile, false);
            addView(e41Var, rwe.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i3, trbVar), 1, -1);
        rsb M = vsb.M(i3);
        e41Var.setBackground(f0);
        vsb.j(e41Var, f0, null, M, trbVar);
        e41Var.setOnClickListener(new c0(this, rqaVar, trbVar, (byte) 28));
        e41Var.setContentDescription(xd6.M0(2131751153, null));
    }

    @Override // qqa
    public final void K(int i, boolean z) {
        boolean z2;
        int i2;
        if (i > hl.M(50.0f) && ((this.w || (i2 = this.M) == 2 || i2 == 3) && !hl.E && !hl.P1())) {
            if (z) {
                this.s = i;
                ef7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                ef7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            int i3 = (z ? this.s : this.r) + (this.K ? hl.n : 0);
            if (this.y) {
                i3 = Math.min(hl.M(200.0f) + i3, hl.q.y);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            int i4 = layoutParams.width;
            int i5 = hl.q.x;
            if (i4 != i5 || layoutParams.height != i3) {
                layoutParams.width = i5;
                layoutParams.height = i3;
                this.d.setLayoutParams(layoutParams);
                rqa rqaVar = this.f;
                if (rqaVar != null) {
                    this.x = layoutParams.height;
                    rqaVar.requestLayout();
                    this.f.getHeight();
                    if (this.U != this.y) {
                        p();
                    }
                }
            }
        }
        this.U = this.y;
        int i6 = this.H;
        qu3 qu3Var = this.a;
        if (i6 == i && this.I == z) {
            if (b()) {
                if (qu3Var.isFocused() && i > 0) {
                    z3 = true;
                }
                this.w = z3;
            }
            this.f.getHeight();
            return;
        }
        this.H = i;
        this.I = z;
        boolean z4 = this.w;
        boolean z5 = qu3Var.isFocused() && i > 0;
        this.w = z5;
        if (z5 && this.e) {
            x(0);
        }
        if (this.x != 0 && !(z2 = this.w) && z2 != z4 && !this.e) {
            this.x = 0;
            this.f.requestLayout();
        }
        if (this.w && this.O) {
            this.O = false;
            hl.r(this.Q);
        }
        this.f.getHeight();
    }

    public boolean a() {
        int i = this.M;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof r95;
    }

    public final void d() {
        hl.u1(this.a);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.l4) {
            ru3 ru3Var = this.d;
            if (ru3Var != null) {
                ru3Var.Q.k1();
            }
            qu3 qu3Var = this.a;
            if (qu3Var != null) {
                int currentTextColor = qu3Var.getCurrentTextColor();
                qu3Var.setTextColor(-1);
                qu3Var.setTextColor(currentTextColor);
            }
        }
    }

    public void f() {
        ru3 ru3Var = this.d;
        if (ru3Var != null && ru3Var.d1 != wec.t0) {
            this.f.removeView(ru3Var);
            ru3Var = null;
            this.d = null;
        }
        if (ru3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.M;
        ru3 ru3Var2 = new ru3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.N, this.T);
        this.d = ru3Var2;
        ru3Var2.c = this.V;
        ru3Var2.V0 = this.R;
        ru3Var2.setVisibility(8);
        this.S = 0.0f;
        if (hl.P1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new tu3(this));
        this.f.addView(this.d);
    }

    public lu3 getEditText() {
        return this.a;
    }

    public View getEmojiButton() {
        return this.b;
    }

    public int getEmojiPadding() {
        return this.x;
    }

    public float getEmojiPaddingShown() {
        return this.S;
    }

    public a34 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        Point point = hl.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.K ? hl.n : 0);
        return this.y ? Math.min(hl.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int h() {
        return wl.f();
    }

    public final void j() {
        ru3 ru3Var;
        if (!this.e && (ru3Var = this.d) != null && ru3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.S = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            ru3 ru3Var2 = this.d;
            if (ru3Var2 != null) {
                ru3Var2.r(false);
            }
            y();
        }
    }

    public final void k(boolean z) {
        if (this.e) {
            x(0);
        }
        if (z) {
            ru3 ru3Var = this.d;
            if (ru3Var == null || ru3Var.getVisibility() != 0 || this.O) {
                j();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.S = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new dx0(this, measuredHeight, (byte) 1));
                this.P = true;
                ofFloat.addListener(new mn2(this, (byte) 14));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            ru3 ru3Var2 = this.d;
            if (ru3Var2 != null) {
                ru3Var2.r(false);
            }
            y();
        }
    }

    public final boolean l(View view) {
        return view == this.d;
    }

    public final boolean m() {
        ru3 ru3Var = this.d;
        return ru3Var != null && ru3Var.getVisibility() == 0;
    }

    public final int n() {
        return this.a.length();
    }

    public final void o() {
        this.E = true;
        ru3 ru3Var = this.d;
        if (ru3Var != null) {
            ru3Var.z();
        }
        rqa rqaVar = this.f;
        if (rqaVar != null) {
            rqaVar.r.remove(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.l4);
    }

    public final void r() {
        this.F = true;
        d();
    }

    public final void s() {
        this.F = false;
        if (this.G) {
            this.G = false;
            qu3 qu3Var = this.a;
            qu3Var.requestFocus();
            hl.F3(qu3Var);
            if (hl.D || this.w || hl.E || hl.P1()) {
                return;
            }
            this.O = true;
            u();
            p1 p1Var = this.Q;
            hl.r(p1Var);
            hl.e3(p1Var, 100L);
        }
    }

    public void setAdjustPanLayoutHelper(hb hbVar) {
        this.L = hbVar;
    }

    public void setEmojiViewCacheType(int i) {
        this.V = i;
        ru3 ru3Var = this.d;
        if (ru3Var != null) {
            ru3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        qu3 qu3Var = this.a;
        qu3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = hl.M(this.M == 0 ? 11.0f : 8.0f);
        if (z) {
            qu3Var.setPadding(xd6.a0 ? hl.M(40.0f) : 0, 0, xd6.a0 ? 0 : hl.M(40.0f), M);
        } else {
            qu3Var.setPadding(0, 0, 0, M);
        }
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        this.a.setFilters(inputFilterArr);
    }

    @Override // android.view.View
    public void setFocusable(boolean z) {
        this.a.setFocusable(z);
    }

    public void setHint(CharSequence charSequence) {
        this.a.setHint(charSequence);
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(rqa rqaVar) {
        rqa rqaVar2 = this.f;
        if (rqaVar2 != null) {
            rqaVar2.r.remove(this);
        }
        this.f = rqaVar;
        rqaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        qu3 qu3Var = this.a;
        int inputType = qu3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (qu3Var.getInputType() != i) {
            qu3Var.setInputType(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public boolean t(int i) {
        return true;
    }

    public final void v() {
        u();
        x((hl.D || this.F) ? 0 : 2);
        qu3 qu3Var = this.a;
        qu3Var.requestFocus();
        hl.F3(qu3Var);
        if (this.F) {
            this.G = true;
            return;
        }
        if (hl.D || this.w || hl.E || hl.P1()) {
            return;
        }
        this.O = true;
        p1 p1Var = this.Q;
        hl.r(p1Var);
        hl.e3(p1Var, 100L);
    }

    public final void w(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void x(int i) {
        ne9 ne9Var = this.c;
        if (i != 1) {
            if (this.b != null) {
                if (this.M == 0) {
                    ne9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    ne9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                p();
                if (hl.D || hl.E) {
                    this.d.setVisibility(8);
                    this.S = 0.0f;
                }
            }
            rqa rqaVar = this.f;
            if (rqaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.S = 0.0f;
                }
                rqaVar.requestLayout();
                this.f.getHeight();
                return;
            }
            return;
        }
        ru3 ru3Var = this.d;
        if (ru3Var != null) {
            ru3Var.getVisibility();
        }
        f();
        this.d.setVisibility(0);
        this.e = true;
        this.S = 1.0f;
        ru3 ru3Var2 = this.d;
        if (this.r <= 0) {
            if (hl.P1()) {
                this.r = hl.M(150.0f);
            } else {
                this.r = ef7.d1().getInt("kbd_height", hl.M(200.0f));
            }
        }
        int i2 = this.s;
        if (i2 <= 0) {
            if (hl.P1()) {
                i2 = hl.M(150.0f);
                this.s = i2;
            } else {
                i2 = ef7.d1().getInt("kbd_height_land3", hl.M(200.0f));
                this.s = i2;
            }
        }
        Point point = hl.q;
        if (point.x <= point.y) {
            i2 = this.r;
        }
        int i3 = i2 + (this.K ? hl.n : 0);
        if (this.y) {
            i3 = Math.min(hl.M(200.0f) + i3, point.y);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ru3Var2.getLayoutParams();
        layoutParams.height = i3;
        ru3Var2.setLayoutParams(layoutParams);
        if (!hl.E && !hl.P1()) {
            hl.u1(this.a);
        }
        rqa rqaVar2 = this.f;
        if (rqaVar2 != null) {
            this.x = i3;
            rqaVar2.requestLayout();
            ne9Var.a(R.drawable.input_keyboard, true);
            this.f.getHeight();
        }
        p();
        this.d.setAlpha(1.0f);
        this.S = 1.0f;
        c(0.0f);
    }

    public void c(float f) {
    }

    public void e() {
    }

    public void p() {
    }

    public void setDelegate(uu3 uu3Var) {
    }

    public void u() {
    }

    public void y() {
    }

    public void g(Canvas canvas, ru3 ru3Var) {
    }

    public void i(ActionMode actionMode, Menu menu) {
    }

    public void q(int i, int i2) {
    }

    public vu3(Context context, jy0 jy0Var, n92 n92Var) {
        this(context, jy0Var, n92Var, 0, false, null);
    }
}
