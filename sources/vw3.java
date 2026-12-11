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
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class vw3 extends FrameLayout implements nu7, ava {
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public final int L;
    public final ewb M;
    public boolean N;
    public boolean O;
    public final ow3 P;
    public uw3 Q;
    public nw3 R;
    public ViewTreeObserver S;
    public int T;
    public boolean U;
    public float V;
    public final kf3 W;
    public final pw3 a;
    public boolean a0;
    public final m51 b;
    public boolean b0;
    public final si9 c;
    public int c0;
    public qw3 d;
    public boolean e;
    public bva f;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public vw3(Context context, bva bvaVar, e eVar, int i, boolean z, ewb ewbVar) {
        super(context);
        this.F = true;
        this.P = new ow3(this, (byte) 0);
        this.W = new kf3(this, (byte) 21);
        this.c0 = 2;
        this.J = z;
        this.M = ewbVar;
        this.L = i;
        this.h = eVar;
        this.f = bvaVar;
        bvaVar.r.add(this);
        pw3 pw3Var = new pw3(this, context, ewbVar, i);
        this.a = pw3Var;
        pw3Var.setImeOptions(TLObject.FLAG_28);
        pw3Var.setInputType(pw3Var.getInputType() | TLObject.FLAG_14);
        pw3Var.setFocusable(pw3Var.isEnabled());
        pw3Var.setCursorSize(am.M(20.0f));
        pw3Var.setCursorWidth(1.5f);
        int i2 = jwb.G6;
        hxb.l(pw3Var, 30, i2, ewbVar);
        if (i == 0) {
            pw3Var.setTextSize(1, 18.0f);
            pw3Var.setMaxLines(4);
            pw3Var.setGravity((jh6.a0 ? 5 : 3) | 16);
            pw3Var.setBackground(null);
            hxb.F(pw3Var, jwb.k6, jwb.l6, jwb.p7, ewbVar);
            hxb.D(pw3Var, jwb.H6, ewbVar);
            hxb.X(pw3Var, i2, ewbVar);
            hxb.l(pw3Var, 36, jwb.mg, ewbVar);
            pw3Var.setPadding(jh6.a0 ? am.M(40.0f) : 0, 0, jh6.a0 ? 0 : am.M(40.0f), am.M(11.0f));
            boolean z2 = jh6.a0;
            addView(pw3Var, b1f.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            pw3Var.setTextSize(1, 16.0f);
            pw3Var.setMaxLines(8);
            pw3Var.setGravity(19);
            pw3Var.setAllowTextEntitiesIntersection(true);
            pw3Var.setHintTextColor(-1929379841);
            pw3Var.setTextColor(-1);
            pw3Var.setCursorColor(-1);
            pw3Var.setBackground(null);
            pw3Var.setClipToPadding(false);
            pw3Var.setPadding(0, am.M(9.0f), 0, am.M(9.0f));
            pw3Var.setHandlesColor(-1);
            pw3Var.setHighlightColor(822083583);
            pw3Var.setLinkTextColor(-12147733);
            pw3Var.E = -1;
            pw3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(pw3Var, b1f.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            pw3Var.setTextSize(1, 18.0f);
            pw3Var.setMaxLines(4);
            pw3Var.setGravity(19);
            hxb.D(pw3Var, jwb.t5, ewbVar);
            hxb.X(pw3Var, jwb.j5, ewbVar);
            pw3Var.setBackground(null);
            pw3Var.setPadding(0, am.M(11.0f), 0, am.M(12.0f));
            addView(pw3Var, b1f.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            pw3Var.setTextSize(1, 18.0f);
            pw3Var.setMaxLines(4);
            pw3Var.setGravity(19);
            hxb.D(pw3Var, jwb.t5, ewbVar);
            hxb.X(pw3Var, jwb.j5, ewbVar);
            pw3Var.setBackground(null);
            pw3Var.setPadding(0, am.M(11.0f), 0, am.M(12.0f));
            addView(pw3Var, b1f.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        m51 m51Var = new m51(this, context);
        this.b = m51Var;
        m51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        si9 si9Var = new si9(context);
        this.c = si9Var;
        m51Var.setImageDrawable(si9Var);
        if (i == 0) {
            hxb.x(this, si9Var, jwb.Oe, ewbVar, PorterDuff.Mode.MULTIPLY);
            si9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(m51Var, b1f.d(48, 48.0f, (jh6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            si9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            si9Var.a(R.drawable.input_smile, false);
            addView(m51Var, b1f.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            hxb.x(this, si9Var, jwb.Oe, ewbVar, PorterDuff.Mode.MULTIPLY);
            si9Var.a(R.drawable.input_smile, false);
            addView(m51Var, b1f.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            hxb.x(this, si9Var, jwb.f7, ewbVar, PorterDuff.Mode.MULTIPLY);
            si9Var.a(R.drawable.input_smile, false);
            addView(m51Var, b1f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            hxb.x(this, si9Var, jwb.Oe, ewbVar, PorterDuff.Mode.MULTIPLY);
            si9Var.a(R.drawable.input_smile, false);
            addView(m51Var, b1f.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i3, ewbVar), 1, -1);
        dxb M = hxb.M(i3);
        m51Var.setBackground(f0);
        hxb.j(m51Var, f0, null, M, ewbVar);
        m51Var.setOnClickListener(new c0(this, bvaVar, ewbVar, (byte) 28));
        m51Var.setContentDescription(jh6.M0(2131751155, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [nw3] */
    public final void B(int i) {
        int i2;
        si9 si9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.L == 0) {
                    si9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    si9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                r();
                if (this.Q == null && (am.D || am.E)) {
                    this.d.setVisibility(8);
                    this.V = 0.0f;
                }
            }
            bva bvaVar = this.f;
            if (bvaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.V = 0.0f;
                }
                bvaVar.requestLayout();
                y();
                return;
            }
            return;
        }
        qw3 qw3Var = this.d;
        if (qw3Var != null) {
            qw3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.V = 1.0f;
        qw3 qw3Var2 = this.d;
        uw3 uw3Var = this.Q;
        if (uw3Var != null) {
            i2 = ((xhd) uw3Var).F0(this.y);
        } else {
            if (this.r <= 0) {
                if (am.R1()) {
                    this.r = am.M(150.0f);
                } else {
                    this.r = li7.d1().getInt("kbd_height", am.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (am.R1()) {
                    i3 = am.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = li7.d1().getInt("kbd_height_land3", am.M(200.0f));
                    this.s = i3;
                }
            }
            Point point = am.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            i2 = i3 + (this.K ? am.n : 0);
            if (this.y) {
                i2 = Math.min(am.M(200.0f) + i2, point.y);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qw3Var2.getLayoutParams();
        layoutParams.height = i2;
        qw3Var2.setLayoutParams(layoutParams);
        if (this.Q != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.T = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: nw3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    vw3 vw3Var = vw3.this;
                    nw3 nw3Var = vw3Var.R;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (nw3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = vw3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!vw3Var.e) {
                            vw3Var.d();
                            return true;
                        }
                        qw3 qw3Var3 = vw3Var.d;
                        if (qw3Var3 == null || !qw3Var3.isLaidOut() || vw3Var.d.getHeight() <= 0) {
                            int i4 = vw3Var.T + 1;
                            vw3Var.T = i4;
                        }
                        vw3Var.d();
                        vw3Var.l();
                    }
                    return true;
                }
            };
            this.R = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.S = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.R);
        } else if (this.Q != null || (!am.E && !am.R1())) {
            d();
            l();
        }
        bva bvaVar2 = this.f;
        if (bvaVar2 != null) {
            this.x = i2;
            bvaVar2.requestLayout();
            si9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        uw3 uw3Var2 = this.Q;
        qw3 qw3Var3 = this.d;
        if (uw3Var2 != null) {
            qw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
        } else {
            qw3Var3.setAlpha(1.0f);
            this.V = 1.0f;
            c();
        }
    }

    @Override // ava
    public final void M(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.Q == null && i > am.M(50.0f) && ((this.w || (i3 = this.L) == 2 || i3 == 3) && !am.E && !am.R1())) {
            if (z) {
                this.s = i;
                li7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                li7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            uw3 uw3Var = this.Q;
            if (uw3Var != null) {
                i2 = ((xhd) uw3Var).F0(this.y);
            } else {
                i2 = (z ? this.s : this.r) + (this.K ? am.n : 0);
                if (this.y) {
                    i2 = Math.min(am.M(200.0f) + i2, am.q.y);
                }
            }
            int i4 = this.Q != null ? -1 : am.q.x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d.setLayoutParams(layoutParams);
                bva bvaVar = this.f;
                if (bvaVar != null) {
                    this.x = layoutParams.height;
                    bvaVar.requestLayout();
                    y();
                    if (this.b0 != this.y) {
                        r();
                    }
                }
            }
        }
        this.b0 = this.y;
        if (this.Q != null) {
            y();
            return;
        }
        int i5 = this.H;
        pw3 pw3Var = this.a;
        if (i5 == i && this.I == z) {
            if (b()) {
                if (pw3Var.isFocused() && i > 0) {
                    z3 = true;
                }
                this.w = z3;
            }
            y();
            return;
        }
        this.H = i;
        this.I = z;
        boolean z4 = this.w;
        boolean z5 = pw3Var.isFocused() && i > 0;
        this.w = z5;
        if (z5 && this.e) {
            B(0);
        }
        if (this.x != 0 && !(z2 = this.w) && z2 != z4 && !this.e) {
            this.x = 0;
            this.f.requestLayout();
        }
        if (this.w && this.N) {
            this.N = false;
            am.r(this.P);
        }
        y();
    }

    public boolean a() {
        int i = this.L;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof dd5;
    }

    public final void d() {
        if (this.R != null) {
            ViewTreeObserver viewTreeObserver = this.S;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                this.S.removeOnPreDrawListener(this.R);
            }
            this.R = null;
            this.S = null;
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.n4) {
            qw3 qw3Var = this.d;
            if (qw3Var != null) {
                qw3Var.Q.m1();
            }
            pw3 pw3Var = this.a;
            if (pw3Var != null) {
                int currentTextColor = pw3Var.getCurrentTextColor();
                pw3Var.setTextColor(-1);
                pw3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.Q == null || !this.N) {
            return;
        }
        this.N = false;
        am.r(this.W);
        am.r(this.P);
    }

    public void g() {
        qw3 qw3Var = this.d;
        if (qw3Var != null && qw3Var.d1 != djc.t0) {
            this.f.removeView(qw3Var);
            qw3Var = null;
            this.d = null;
        }
        if (qw3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.L;
        qw3 qw3Var2 = new qw3(this, this.h, this.J, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.M, this.a0);
        this.d = qw3Var2;
        qw3Var2.c = this.c0;
        qw3Var2.V0 = this.U;
        qw3Var2.setVisibility(8);
        this.V = 0.0f;
        if (am.R1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new sw3(this));
        this.f.addView(this.d);
    }

    public hw3 getEditText() {
        return this.a;
    }

    public View getEmojiButton() {
        return this.b;
    }

    public int getEmojiPadding() {
        return this.x;
    }

    public float getEmojiPaddingShown() {
        return this.V;
    }

    public y44 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        uw3 uw3Var = this.Q;
        if (uw3Var != null) {
            return ((xhd) uw3Var).F0(this.y);
        }
        Point point = am.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.K ? am.n : 0);
        return this.y ? Math.min(am.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return pm.f();
    }

    public final void k() {
        qw3 qw3Var;
        if (!this.e && (qw3Var = this.d) != null && qw3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.V = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            qw3 qw3Var2 = this.d;
            if (qw3Var2 != null) {
                qw3Var2.s(false);
            }
            C();
        }
    }

    public final void l() {
        uw3 uw3Var = this.Q;
        pw3 pw3Var = this.a;
        if (uw3Var != null) {
            ((b32) ((xhd) uw3Var).a).j(pw3Var);
        } else {
            am.w1(pw3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.Q == null) {
            qw3 qw3Var = this.d;
            if (qw3Var == null || qw3Var.getVisibility() != 0 || this.N) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.V = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new ly0(this, measuredHeight, (byte) 1));
                this.O = true;
                ofFloat.addListener(new ni2(this, (byte) 16));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(jb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            qw3 qw3Var2 = this.d;
            if (qw3Var2 != null) {
                qw3Var2.s(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        qw3 qw3Var = this.d;
        return qw3Var != null && qw3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.e().b(this, ru7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        ru7.e().n(this, ru7.n4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.E = true;
        qw3 qw3Var = this.d;
        if (qw3Var != null) {
            qw3Var.A();
        }
        bva bvaVar = this.f;
        if (bvaVar != null) {
            bvaVar.r.remove(this);
        }
    }

    public final void s(boolean z) {
        boolean z2;
        if (this.Q != null) {
            boolean z3 = this.w;
            boolean z4 = this.a.isFocused() && z;
            this.w = z4;
            if (z4 && this.e) {
                B(0);
            }
            if (this.x != 0 && !(z2 = this.w) && z2 != z3 && !this.e) {
                this.x = 0;
                bva bvaVar = this.f;
                if (bvaVar != null) {
                    bvaVar.requestLayout();
                }
            }
            if (this.w) {
                e();
            }
            if (this.f != null) {
                y();
            }
        }
    }

    public void setEmojiViewCacheType(int i) {
        this.c0 = i;
        qw3 qw3Var = this.d;
        if (qw3Var != null) {
            qw3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        pw3 pw3Var = this.a;
        pw3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = am.M(this.L == 0 ? 11.0f : 8.0f);
        if (z) {
            pw3Var.setPadding(jh6.a0 ? am.M(40.0f) : 0, 0, jh6.a0 ? 0 : am.M(40.0f), M);
        } else {
            pw3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(uw3 uw3Var) {
        this.Q = uw3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(bva bvaVar) {
        bva bvaVar2 = this.f;
        if (bvaVar2 != null) {
            bvaVar2.r.remove(this);
        }
        this.f = bvaVar;
        bvaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        pw3 pw3Var = this.a;
        int inputType = pw3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (pw3Var.getInputType() != i) {
            pw3Var.setInputType(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final void u() {
        this.F = true;
        l();
    }

    public final void v() {
        this.F = false;
        if (this.G) {
            this.G = false;
            pw3 pw3Var = this.a;
            pw3Var.requestFocus();
            uw3 uw3Var = this.Q;
            if (uw3Var != null) {
                ((b32) ((xhd) uw3Var).a).w(pw3Var);
            } else {
                am.H3(pw3Var);
            }
            if (am.D || this.w || am.E || am.R1()) {
                return;
            }
            this.N = true;
            x();
            ow3 ow3Var = this.P;
            am.r(ow3Var);
            am.g3(ow3Var, 100L);
        }
    }

    public boolean w(int i) {
        return true;
    }

    public final void y() {
        this.f.getHeight();
    }

    public final void z() {
        x();
        boolean z = false;
        B((am.D || this.F) ? 0 : 2);
        pw3 pw3Var = this.a;
        pw3Var.requestFocus();
        uw3 uw3Var = this.Q;
        if (uw3Var != null) {
            ((b32) ((xhd) uw3Var).a).w(pw3Var);
        } else {
            am.H3(pw3Var);
        }
        if (this.F) {
            this.G = true;
            return;
        }
        uw3 uw3Var2 = this.Q;
        ow3 ow3Var = this.P;
        if (uw3Var2 == null) {
            if (am.D || this.w || am.E || am.R1()) {
                return;
            }
            this.N = true;
            am.r(ow3Var);
            am.g3(ow3Var, 100L);
            return;
        }
        if (pw3Var.isFocused() && ((b32) ((xhd) this.Q).a).G) {
            z = true;
        }
        this.w = z;
        if (am.D || z) {
            return;
        }
        this.N = true;
        kf3 kf3Var = this.W;
        am.r(kf3Var);
        am.g3(kf3Var, 1500L);
        if (am.E || am.R1()) {
            return;
        }
        am.r(ow3Var);
        am.g3(ow3Var, 100L);
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void setDelegate(tw3 tw3Var) {
    }

    public void x() {
    }

    public void h(Canvas canvas, qw3 qw3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public vw3(Context context, rz0 rz0Var, cb2 cb2Var) {
        this(context, rz0Var, cb2Var, 0, false, null);
    }
}
