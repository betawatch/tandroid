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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class zx3 extends FrameLayout implements uv7, yua {
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public final int O;
    public final wie P;
    public boolean Q;
    public boolean R;
    public final qu3 S;
    public yx3 T;
    public sx3 U;
    public ViewTreeObserver V;
    public int W;
    public final tx3 a;
    public boolean a0;
    public final u51 b;
    public float b0;
    public final fj9 c;
    public final ed3 c0;
    public ux3 d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public zua f;
    public int f0;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public zx3(Context context, zua zuaVar, e eVar, int i, boolean z, wie wieVar) {
        super(context);
        this.I = true;
        this.S = new qu3(this, (byte) 2);
        this.c0 = new ed3((Object) this, (byte) 25);
        this.f0 = 2;
        this.M = z;
        this.P = wieVar;
        this.O = i;
        this.h = eVar;
        this.f = zuaVar;
        zuaVar.r.add(this);
        tx3 tx3Var = new tx3(this, context, wieVar, i);
        this.a = tx3Var;
        tx3Var.setImeOptions(TLObject.FLAG_28);
        tx3Var.setInputType(tx3Var.getInputType() | TLObject.FLAG_14);
        tx3Var.setFocusable(tx3Var.isEnabled());
        tx3Var.setCursorSize(nm.M(20.0f));
        tx3Var.setCursorWidth(1.5f);
        int i2 = aje.A6;
        cke.l(tx3Var, 30, i2, wieVar);
        if (i == 0) {
            tx3Var.setTextSize(1, 18.0f);
            tx3Var.setMaxLines(4);
            tx3Var.setGravity((ki6.a0 ? 5 : 3) | 16);
            tx3Var.setBackground(null);
            cke.F(tx3Var, aje.e6, aje.f6, aje.j7, wieVar);
            cke.D(tx3Var, aje.B6, wieVar);
            cke.X(tx3Var, i2, wieVar);
            cke.l(tx3Var, 36, aje.gg, wieVar);
            tx3Var.setPadding(ki6.a0 ? nm.M(40.0f) : 0, 0, ki6.a0 ? 0 : nm.M(40.0f), nm.M(11.0f));
            boolean z2 = ki6.a0;
            addView(tx3Var, nqh.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            tx3Var.setTextSize(1, 16.0f);
            tx3Var.setMaxLines(8);
            tx3Var.setGravity(19);
            tx3Var.setAllowTextEntitiesIntersection(true);
            tx3Var.setHintTextColor(-1929379841);
            tx3Var.setTextColor(-1);
            tx3Var.setCursorColor(-1);
            tx3Var.setBackground(null);
            tx3Var.setClipToPadding(false);
            tx3Var.setPadding(0, nm.M(9.0f), 0, nm.M(9.0f));
            tx3Var.setHandlesColor(-1);
            tx3Var.setHighlightColor(822083583);
            tx3Var.setLinkTextColor(-12147733);
            tx3Var.H = -1;
            tx3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(tx3Var, nqh.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            tx3Var.setTextSize(1, 18.0f);
            tx3Var.setMaxLines(4);
            tx3Var.setGravity(19);
            cke.D(tx3Var, aje.n5, wieVar);
            cke.X(tx3Var, aje.d5, wieVar);
            tx3Var.setBackground(null);
            tx3Var.setPadding(0, nm.M(11.0f), 0, nm.M(12.0f));
            addView(tx3Var, nqh.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            tx3Var.setTextSize(1, 18.0f);
            tx3Var.setMaxLines(4);
            tx3Var.setGravity(19);
            cke.D(tx3Var, aje.n5, wieVar);
            cke.X(tx3Var, aje.d5, wieVar);
            tx3Var.setBackground(null);
            tx3Var.setPadding(0, nm.M(11.0f), 0, nm.M(12.0f));
            addView(tx3Var, nqh.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        u51 u51Var = new u51(this, context);
        this.b = u51Var;
        u51Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        fj9 fj9Var = new fj9(context);
        this.c = fj9Var;
        u51Var.setImageDrawable(fj9Var);
        if (i == 0) {
            cke.x(this, fj9Var, aje.Ie, wieVar, PorterDuff.Mode.MULTIPLY);
            fj9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(u51Var, nqh.d(48, 48.0f, (ki6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            fj9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            fj9Var.a(R.drawable.input_smile, false);
            addView(u51Var, nqh.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            cke.x(this, fj9Var, aje.Ie, wieVar, PorterDuff.Mode.MULTIPLY);
            fj9Var.a(R.drawable.input_smile, false);
            addView(u51Var, nqh.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            cke.x(this, fj9Var, aje.Z6, wieVar, PorterDuff.Mode.MULTIPLY);
            fj9Var.a(R.drawable.input_smile, false);
            addView(u51Var, nqh.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            cke.x(this, fj9Var, aje.Ie, wieVar, PorterDuff.Mode.MULTIPLY);
            fj9Var.a(R.drawable.input_smile, false);
            addView(u51Var, nqh.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i3, wieVar), 1, -1);
        yje M = cke.M(i3);
        u51Var.setBackground(d0);
        cke.j(u51Var, d0, null, M, wieVar);
        u51Var.setOnClickListener(new b0(this, zuaVar, wieVar, (byte) 28));
        u51Var.setContentDescription(ki6.M0(2131751119, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [sx3] */
    public final void B(int i) {
        int i2;
        fj9 fj9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.O == 0) {
                    fj9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    fj9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                r();
                if (this.T == null && (nm.D || nm.E)) {
                    this.d.setVisibility(8);
                    this.b0 = 0.0f;
                }
            }
            zua zuaVar = this.f;
            if (zuaVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.b0 = 0.0f;
                }
                zuaVar.requestLayout();
                y();
                return;
            }
            return;
        }
        ux3 ux3Var = this.d;
        if (ux3Var != null) {
            ux3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.b0 = 1.0f;
        ux3 ux3Var2 = this.d;
        yx3 yx3Var = this.T;
        if (yx3Var != null) {
            i2 = ((pp6) yx3Var).q(this.y);
        } else {
            if (this.r <= 0) {
                if (nm.S1()) {
                    this.r = nm.M(150.0f);
                } else {
                    this.r = gj7.f1().getInt("kbd_height", nm.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (nm.S1()) {
                    i3 = nm.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = gj7.f1().getInt("kbd_height_land3", nm.M(200.0f));
                    this.s = i3;
                }
            }
            Point point = nm.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            i2 = i3 + (this.N ? nm.n : 0);
            if (this.y) {
                i2 = Math.min(nm.M(200.0f) + i2, point.y);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ux3Var2.getLayoutParams();
        layoutParams.height = i2;
        ux3Var2.setLayoutParams(layoutParams);
        if (this.T != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.W = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: sx3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    zx3 zx3Var = zx3.this;
                    sx3 sx3Var = zx3Var.U;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (sx3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = zx3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!zx3Var.e) {
                            zx3Var.d();
                            return true;
                        }
                        ux3 ux3Var3 = zx3Var.d;
                        if (ux3Var3 == null || !ux3Var3.isLaidOut() || zx3Var.d.getHeight() <= 0) {
                            int i4 = zx3Var.W + 1;
                            zx3Var.W = i4;
                        }
                        zx3Var.d();
                        zx3Var.l();
                    }
                    return true;
                }
            };
            this.U = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.V = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.U);
        } else if (this.T != null || (!nm.E && !nm.S1())) {
            d();
            l();
        }
        zua zuaVar2 = this.f;
        if (zuaVar2 != null) {
            this.x = i2;
            zuaVar2.requestLayout();
            fj9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        yx3 yx3Var2 = this.T;
        ux3 ux3Var3 = this.d;
        if (yx3Var2 != null) {
            ux3Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
        } else {
            ux3Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
            c();
        }
    }

    @Override // yua
    public final void R(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.T == null && i > nm.M(50.0f) && ((this.w || (i3 = this.O) == 2 || i3 == 3) && !nm.E && !nm.S1())) {
            if (z) {
                this.s = i;
                gj7.f1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                gj7.f1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            yx3 yx3Var = this.T;
            if (yx3Var != null) {
                i2 = ((pp6) yx3Var).q(this.y);
            } else {
                i2 = (z ? this.s : this.r) + (this.N ? nm.n : 0);
                if (this.y) {
                    i2 = Math.min(nm.M(200.0f) + i2, nm.q.y);
                }
            }
            int i4 = this.T != null ? -1 : nm.q.x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d.setLayoutParams(layoutParams);
                zua zuaVar = this.f;
                if (zuaVar != null) {
                    this.x = layoutParams.height;
                    zuaVar.requestLayout();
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
        tx3 tx3Var = this.a;
        if (i5 == i && this.L == z) {
            if (b()) {
                if (tx3Var.isFocused() && i > 0) {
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
        boolean z5 = tx3Var.isFocused() && i > 0;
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
            nm.r(this.S);
        }
        y();
    }

    public boolean a() {
        int i = this.O;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof cf5;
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

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            ux3 ux3Var = this.d;
            if (ux3Var != null) {
                ux3Var.T.n1();
            }
            tx3 tx3Var = this.a;
            if (tx3Var != null) {
                int currentTextColor = tx3Var.getCurrentTextColor();
                tx3Var.setTextColor(-1);
                tx3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.T == null || !this.Q) {
            return;
        }
        this.Q = false;
        nm.r(this.c0);
        nm.r(this.S);
    }

    public void g() {
        ux3 ux3Var = this.d;
        if (ux3Var != null && ux3Var.g1 != b6f.w0) {
            this.f.removeView(ux3Var);
            ux3Var = null;
            this.d = null;
        }
        if (ux3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.O;
        ux3 ux3Var2 = new ux3(this, this.h, this.M, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.P, this.d0);
        this.d = ux3Var2;
        ux3Var2.c = this.f0;
        ux3Var2.Y0 = this.a0;
        ux3Var2.setVisibility(8);
        this.b0 = 0.0f;
        if (nm.S1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new wx3(this));
        this.f.addView(this.d);
    }

    public nx3 getEditText() {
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

    public t54 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        yx3 yx3Var = this.T;
        if (yx3Var != null) {
            return ((pp6) yx3Var).q(this.y);
        }
        Point point = nm.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.N ? nm.n : 0);
        return this.y ? Math.min(nm.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return cn.f();
    }

    public final void k() {
        ux3 ux3Var;
        if (!this.e && (ux3Var = this.d) != null && ux3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.b0 = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            ux3 ux3Var2 = this.d;
            if (ux3Var2 != null) {
                ux3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        yx3 yx3Var = this.T;
        tx3 tx3Var = this.a;
        if (yx3Var != null) {
            ((v22) ((pp6) yx3Var).b).j(tx3Var);
        } else {
            nm.x1(tx3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.T == null) {
            ux3 ux3Var = this.d;
            if (ux3Var == null || ux3Var.getVisibility() != 0 || this.Q) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.b0 = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new ty0(this, measuredHeight, (byte) 1));
                this.R = true;
                ofFloat.addListener(new ch2((Object) this, (byte) 18));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(ib.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            ux3 ux3Var2 = this.d;
            if (ux3Var2 != null) {
                ux3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        ux3 ux3Var = this.d;
        return ux3Var != null && ux3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        yv7.e().n(this, yv7.r4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.H = true;
        ux3 ux3Var = this.d;
        if (ux3Var != null) {
            ux3Var.z();
        }
        zua zuaVar = this.f;
        if (zuaVar != null) {
            zuaVar.r.remove(this);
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
                zua zuaVar = this.f;
                if (zuaVar != null) {
                    zuaVar.requestLayout();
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
        ux3 ux3Var = this.d;
        if (ux3Var != null) {
            ux3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        tx3 tx3Var = this.a;
        tx3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = nm.M(this.O == 0 ? 11.0f : 8.0f);
        if (z) {
            tx3Var.setPadding(ki6.a0 ? nm.M(40.0f) : 0, 0, ki6.a0 ? 0 : nm.M(40.0f), M);
        } else {
            tx3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(yx3 yx3Var) {
        this.T = yx3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(zua zuaVar) {
        zua zuaVar2 = this.f;
        if (zuaVar2 != null) {
            zuaVar2.r.remove(this);
        }
        this.f = zuaVar;
        zuaVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        tx3 tx3Var = this.a;
        int inputType = tx3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (tx3Var.getInputType() != i) {
            tx3Var.setInputType(i);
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
            tx3 tx3Var = this.a;
            tx3Var.requestFocus();
            yx3 yx3Var = this.T;
            if (yx3Var != null) {
                ((v22) ((pp6) yx3Var).b).v(tx3Var);
            } else {
                nm.J3(tx3Var);
            }
            if (nm.D || this.w || nm.E || nm.S1()) {
                return;
            }
            this.Q = true;
            x();
            qu3 qu3Var = this.S;
            nm.r(qu3Var);
            nm.i3(qu3Var, 100L);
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
        B((nm.D || this.I) ? 0 : 2);
        tx3 tx3Var = this.a;
        tx3Var.requestFocus();
        yx3 yx3Var = this.T;
        if (yx3Var != null) {
            ((v22) ((pp6) yx3Var).b).v(tx3Var);
        } else {
            nm.J3(tx3Var);
        }
        if (this.I) {
            this.J = true;
            return;
        }
        yx3 yx3Var2 = this.T;
        qu3 qu3Var = this.S;
        if (yx3Var2 == null) {
            if (nm.D || this.w || nm.E || nm.S1()) {
                return;
            }
            this.Q = true;
            nm.r(qu3Var);
            nm.i3(qu3Var, 100L);
            return;
        }
        if (tx3Var.isFocused() && ((v22) ((pp6) this.T).b).J) {
            z = true;
        }
        this.w = z;
        if (nm.D || z) {
            return;
        }
        this.Q = true;
        ed3 ed3Var = this.c0;
        nm.r(ed3Var);
        nm.i3(ed3Var, 1500L);
        if (nm.E || nm.S1()) {
            return;
        }
        nm.r(qu3Var);
        nm.i3(qu3Var, 100L);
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

    public void setDelegate(xx3 xx3Var) {
    }

    public void h(Canvas canvas, ux3 ux3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public zx3(Context context, zz0 zz0Var, ab2 ab2Var) {
        this(context, zz0Var, ab2Var, 0, false, null);
    }
}
