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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class zu3 extends FrameLayout implements fq7, fla {
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public final int O;
    public final ave P;
    public boolean Q;
    public boolean R;
    public final zq3 S;
    public yu3 T;
    public tu3 U;
    public ViewTreeObserver V;
    public int W;
    public final uu3 a;
    public boolean a0;
    public final d51 b;
    public float b0;
    public final tb9 c;
    public final la3 c0;
    public vu3 d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public gla f;
    public int f0;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public zu3(Context context, gla glaVar, e eVar, int i, boolean z, ave aveVar) {
        super(context);
        this.I = true;
        this.S = new zq3(this, (byte) 3);
        this.c0 = new la3((Object) this, (byte) 22);
        this.f0 = 2;
        this.M = z;
        this.P = aveVar;
        this.O = i;
        this.h = eVar;
        this.f = glaVar;
        glaVar.r.add(this);
        uu3 uu3Var = new uu3(this, context, aveVar, i);
        this.a = uu3Var;
        uu3Var.setImeOptions(TLObject.FLAG_28);
        uu3Var.setInputType(uu3Var.getInputType() | TLObject.FLAG_14);
        uu3Var.setFocusable(uu3Var.isEnabled());
        uu3Var.setCursorSize(pm.M(20.0f));
        uu3Var.setCursorWidth(1.5f);
        int i2 = eve.A6;
        fwe.l(uu3Var, 30, i2, aveVar);
        if (i == 0) {
            uu3Var.setTextSize(1, 18.0f);
            uu3Var.setMaxLines(4);
            uu3Var.setGravity((md6.a0 ? 5 : 3) | 16);
            uu3Var.setBackground(null);
            fwe.F(uu3Var, eve.e6, eve.f6, eve.j7, aveVar);
            fwe.D(uu3Var, eve.B6, aveVar);
            fwe.X(uu3Var, i2, aveVar);
            fwe.l(uu3Var, 36, eve.gg, aveVar);
            uu3Var.setPadding(md6.a0 ? pm.M(40.0f) : 0, 0, md6.a0 ? 0 : pm.M(40.0f), pm.M(11.0f));
            boolean z2 = md6.a0;
            addView(uu3Var, f2i.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            uu3Var.setTextSize(1, 16.0f);
            uu3Var.setMaxLines(8);
            uu3Var.setGravity(19);
            uu3Var.setAllowTextEntitiesIntersection(true);
            uu3Var.setHintTextColor(-1929379841);
            uu3Var.setTextColor(-1);
            uu3Var.setCursorColor(-1);
            uu3Var.setBackground(null);
            uu3Var.setClipToPadding(false);
            uu3Var.setPadding(0, pm.M(9.0f), 0, pm.M(9.0f));
            uu3Var.setHandlesColor(-1);
            uu3Var.setHighlightColor(822083583);
            uu3Var.setLinkTextColor(-12147733);
            uu3Var.H = -1;
            uu3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(uu3Var, f2i.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            uu3Var.setTextSize(1, 18.0f);
            uu3Var.setMaxLines(4);
            uu3Var.setGravity(19);
            fwe.D(uu3Var, eve.n5, aveVar);
            fwe.X(uu3Var, eve.d5, aveVar);
            uu3Var.setBackground(null);
            uu3Var.setPadding(0, pm.M(11.0f), 0, pm.M(12.0f));
            addView(uu3Var, f2i.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            uu3Var.setTextSize(1, 18.0f);
            uu3Var.setMaxLines(4);
            uu3Var.setGravity(19);
            fwe.D(uu3Var, eve.n5, aveVar);
            fwe.X(uu3Var, eve.d5, aveVar);
            uu3Var.setBackground(null);
            uu3Var.setPadding(0, pm.M(11.0f), 0, pm.M(12.0f));
            addView(uu3Var, f2i.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        d51 d51Var = new d51(this, context);
        this.b = d51Var;
        d51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        tb9 tb9Var = new tb9(context);
        this.c = tb9Var;
        d51Var.setImageDrawable(tb9Var);
        if (i == 0) {
            fwe.x(this, tb9Var, eve.Ie, aveVar, PorterDuff.Mode.MULTIPLY);
            tb9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(d51Var, f2i.d(48, 48.0f, (md6.a0 ? (byte) 3 : (byte) 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            tb9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            tb9Var.a(R.drawable.input_smile, false);
            addView(d51Var, f2i.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            fwe.x(this, tb9Var, eve.Ie, aveVar, PorterDuff.Mode.MULTIPLY);
            tb9Var.a(R.drawable.input_smile, false);
            addView(d51Var, f2i.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            fwe.x(this, tb9Var, eve.Z6, aveVar, PorterDuff.Mode.MULTIPLY);
            tb9Var.a(R.drawable.input_smile, false);
            addView(d51Var, f2i.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            fwe.x(this, tb9Var, eve.Ie, aveVar, PorterDuff.Mode.MULTIPLY);
            tb9Var.a(R.drawable.input_smile, false);
            addView(d51Var, f2i.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = eve.c6;
        km9 d0 = eve.d0(eve.u0(i3, aveVar), 1, -1);
        bwe M = fwe.M(i3);
        d51Var.setBackground(d0);
        fwe.j(d51Var, d0, null, M, aveVar);
        d51Var.setOnClickListener(new b0(this, glaVar, aveVar, (byte) 28));
        d51Var.setContentDescription(md6.M0(2131751119, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [tu3] */
    public final void B(int i) {
        int i2;
        tb9 tb9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.O == 0) {
                    tb9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    tb9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                r();
                if (this.T == null && (pm.D || pm.E)) {
                    this.d.setVisibility(8);
                    this.b0 = 0.0f;
                }
            }
            gla glaVar = this.f;
            if (glaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.b0 = 0.0f;
                }
                glaVar.requestLayout();
                y();
                return;
            }
            return;
        }
        vu3 vu3Var = this.d;
        if (vu3Var != null) {
            vu3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.b0 = 1.0f;
        vu3 vu3Var2 = this.d;
        yu3 yu3Var = this.T;
        if (yu3Var != null) {
            i2 = ((mm9) yu3Var).B1(this.y);
        } else {
            if (this.r <= 0) {
                if (pm.S1()) {
                    this.r = pm.M(150.0f);
                } else {
                    this.r = rd7.f1().getInt("kbd_height", pm.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (pm.S1()) {
                    i3 = pm.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = rd7.f1().getInt("kbd_height_land3", pm.M(200.0f));
                    this.s = i3;
                }
            }
            Point point = pm.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            i2 = i3 + (this.N ? pm.n : 0);
            if (this.y) {
                i2 = Math.min(pm.M(200.0f) + i2, point.y);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vu3Var2.getLayoutParams();
        layoutParams.height = i2;
        vu3Var2.setLayoutParams(layoutParams);
        if (this.T != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.W = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: tu3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    zu3 zu3Var = zu3.this;
                    tu3 tu3Var = zu3Var.U;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (tu3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = zu3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!zu3Var.e) {
                            zu3Var.d();
                            return true;
                        }
                        vu3 vu3Var3 = zu3Var.d;
                        if (vu3Var3 == null || !vu3Var3.isLaidOut() || zu3Var.d.getHeight() <= 0) {
                            int i4 = zu3Var.W + 1;
                            zu3Var.W = i4;
                        }
                        zu3Var.d();
                        zu3Var.l();
                    }
                    return true;
                }
            };
            this.U = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.V = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.U);
        } else if (this.T != null || (!pm.E && !pm.S1())) {
            d();
            l();
        }
        gla glaVar2 = this.f;
        if (glaVar2 != null) {
            this.x = i2;
            glaVar2.requestLayout();
            tb9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        yu3 yu3Var2 = this.T;
        vu3 vu3Var3 = this.d;
        if (yu3Var2 != null) {
            vu3Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
        } else {
            vu3Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
            c();
        }
    }

    @Override // fla
    public final void R(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.T == null && i > pm.M(50.0f) && ((this.w || (i3 = this.O) == 2 || i3 == 3) && !pm.E && !pm.S1())) {
            if (z) {
                this.s = i;
                rd7.f1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                rd7.f1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            yu3 yu3Var = this.T;
            if (yu3Var != null) {
                i2 = ((mm9) yu3Var).B1(this.y);
            } else {
                i2 = (z ? this.s : this.r) + (this.N ? pm.n : 0);
                if (this.y) {
                    i2 = Math.min(pm.M(200.0f) + i2, pm.q.y);
                }
            }
            int i4 = this.T != null ? -1 : pm.q.x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d.setLayoutParams(layoutParams);
                gla glaVar = this.f;
                if (glaVar != null) {
                    this.x = layoutParams.height;
                    glaVar.requestLayout();
                    y();
                    if (this.e0 != this.y) {
                        r();
                    }
                }
            }
        }
        this.e0 = this.y;
        if (this.T != null) {
            y();
            return;
        }
        int i5 = this.K;
        uu3 uu3Var = this.a;
        if (i5 == i && this.L == z) {
            if (b()) {
                if (uu3Var.isFocused() && i > 0) {
                    z3 = true;
                }
                this.w = z3;
            }
            y();
            return;
        }
        this.K = i;
        this.L = z;
        boolean z4 = this.w;
        boolean z5 = uu3Var.isFocused() && i > 0;
        this.w = z5;
        if (z5 && this.e) {
            B(0);
        }
        if (this.x != 0 && !(z2 = this.w) && z2 != z4 && !this.e) {
            this.x = 0;
            this.f.requestLayout();
        }
        if (this.w && this.Q) {
            this.Q = false;
            pm.r(this.S);
        }
        y();
    }

    public boolean a() {
        int i = this.O;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof na5;
    }

    public final void d() {
        if (this.U != null) {
            ViewTreeObserver viewTreeObserver = this.V;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                this.V.removeOnPreDrawListener(this.U);
            }
            this.U = null;
            this.V = null;
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
            vu3 vu3Var = this.d;
            if (vu3Var != null) {
                vu3Var.T.n1();
            }
            uu3 uu3Var = this.a;
            if (uu3Var != null) {
                int currentTextColor = uu3Var.getCurrentTextColor();
                uu3Var.setTextColor(-1);
                uu3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.T == null || !this.Q) {
            return;
        }
        this.Q = false;
        pm.r(this.c0);
        pm.r(this.S);
    }

    public void g() {
        vu3 vu3Var = this.d;
        if (vu3Var != null && vu3Var.g1 != yhf.w0) {
            this.f.removeView(vu3Var);
            vu3Var = null;
            this.d = null;
        }
        if (vu3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.O;
        vu3 vu3Var2 = new vu3(this, this.h, this.M, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.P, this.d0);
        this.d = vu3Var2;
        vu3Var2.c = this.f0;
        vu3Var2.Y0 = this.a0;
        vu3Var2.setVisibility(8);
        this.b0 = 0.0f;
        if (pm.S1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new ya3((Object) this, (byte) 4));
        this.f.addView(this.d);
    }

    public ou3 getEditText() {
        return this.a;
    }

    public View getEmojiButton() {
        return this.b;
    }

    public int getEmojiPadding() {
        return this.x;
    }

    public float getEmojiPaddingShown() {
        return this.b0;
    }

    public d24 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        yu3 yu3Var = this.T;
        if (yu3Var != null) {
            return ((mm9) yu3Var).B1(this.y);
        }
        Point point = pm.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.N ? pm.n : 0);
        return this.y ? Math.min(pm.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return en.f();
    }

    public final void k() {
        vu3 vu3Var;
        if (!this.e && (vu3Var = this.d) != null && vu3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.b0 = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            vu3 vu3Var2 = this.d;
            if (vu3Var2 != null) {
                vu3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        yu3 yu3Var = this.T;
        uu3 uu3Var = this.a;
        if (yu3Var != null) {
            ((f12) ((mm9) yu3Var).b).j(uu3Var);
        } else {
            pm.x1(uu3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.T == null) {
            vu3 vu3Var = this.d;
            if (vu3Var == null || vu3Var.getVisibility() != 0 || this.Q) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.b0 = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new dy0(this, measuredHeight, (byte) 1));
                this.R = true;
                ofFloat.addListener(new ve2((Object) this, (byte) 18));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            vu3 vu3Var2 = this.d;
            if (vu3Var2 != null) {
                vu3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        vu3 vu3Var = this.d;
        return vu3Var != null && vu3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.e().b(this, jq7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        jq7.e().n(this, jq7.r4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.H = true;
        vu3 vu3Var = this.d;
        if (vu3Var != null) {
            vu3Var.z();
        }
        gla glaVar = this.f;
        if (glaVar != null) {
            glaVar.r.remove(this);
        }
    }

    public final void s(boolean z) {
        boolean z2;
        if (this.T != null) {
            boolean z3 = this.w;
            boolean z4 = this.a.isFocused() && z;
            this.w = z4;
            if (z4 && this.e) {
                B(0);
            }
            if (this.x != 0 && !(z2 = this.w) && z2 != z3 && !this.e) {
                this.x = 0;
                gla glaVar = this.f;
                if (glaVar != null) {
                    glaVar.requestLayout();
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
        this.f0 = i;
        vu3 vu3Var = this.d;
        if (vu3Var != null) {
            vu3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        uu3 uu3Var = this.a;
        uu3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = pm.M(this.O == 0 ? 11.0f : 8.0f);
        if (z) {
            uu3Var.setPadding(md6.a0 ? pm.M(40.0f) : 0, 0, md6.a0 ? 0 : pm.M(40.0f), M);
        } else {
            uu3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(yu3 yu3Var) {
        this.T = yu3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(gla glaVar) {
        gla glaVar2 = this.f;
        if (glaVar2 != null) {
            glaVar2.r.remove(this);
        }
        this.f = glaVar;
        glaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        uu3 uu3Var = this.a;
        int inputType = uu3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (uu3Var.getInputType() != i) {
            uu3Var.setInputType(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final void u() {
        this.I = true;
        l();
    }

    public final void v() {
        this.I = false;
        if (this.J) {
            this.J = false;
            uu3 uu3Var = this.a;
            uu3Var.requestFocus();
            yu3 yu3Var = this.T;
            if (yu3Var != null) {
                ((f12) ((mm9) yu3Var).b).v(uu3Var);
            } else {
                pm.J3(uu3Var);
            }
            if (pm.D || this.w || pm.E || pm.S1()) {
                return;
            }
            this.Q = true;
            x();
            zq3 zq3Var = this.S;
            pm.r(zq3Var);
            pm.i3(zq3Var, 100L);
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
        B((pm.D || this.I) ? 0 : 2);
        uu3 uu3Var = this.a;
        uu3Var.requestFocus();
        yu3 yu3Var = this.T;
        if (yu3Var != null) {
            ((f12) ((mm9) yu3Var).b).v(uu3Var);
        } else {
            pm.J3(uu3Var);
        }
        if (this.I) {
            this.J = true;
            return;
        }
        yu3 yu3Var2 = this.T;
        zq3 zq3Var = this.S;
        if (yu3Var2 == null) {
            if (pm.D || this.w || pm.E || pm.S1()) {
                return;
            }
            this.Q = true;
            pm.r(zq3Var);
            pm.i3(zq3Var, 100L);
            return;
        }
        if (uu3Var.isFocused() && ((f12) ((mm9) this.T).b).J) {
            z = true;
        }
        this.w = z;
        if (pm.D || z) {
            return;
        }
        this.Q = true;
        la3 la3Var = this.c0;
        pm.r(la3Var);
        pm.i3(la3Var, 1500L);
        if (pm.E || pm.S1()) {
            return;
        }
        pm.r(zq3Var);
        pm.i3(zq3Var, 100L);
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void x() {
    }

    public void setDelegate(xu3 xu3Var) {
    }

    public void h(Canvas canvas, vu3 vu3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public zu3(Context context, jz0 jz0Var, b92 b92Var) {
        this(context, jz0Var, b92Var, 0, false, null);
    }
}
