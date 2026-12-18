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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class yz3 extends FrameLayout implements r18, k4b {
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public final int O;
    public final f6c P;
    public boolean Q;
    public boolean R;
    public final rz3 S;
    public xz3 T;
    public qz3 U;
    public ViewTreeObserver V;
    public int W;
    public final sz3 a;
    public boolean a0;
    public final d61 b;
    public float b0;
    public final xq9 c;
    public final pi3 c0;
    public tz3 d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public l4b f;
    public int f0;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public yz3(Context context, l4b l4bVar, e eVar, int i, boolean z, f6c f6cVar) {
        super(context);
        this.I = true;
        this.S = new rz3(this, (byte) 0);
        this.c0 = new pi3((Object) this, (byte) 20);
        this.f0 = 2;
        this.M = z;
        this.P = f6cVar;
        this.O = i;
        this.h = eVar;
        this.f = l4bVar;
        l4bVar.r.add(this);
        sz3 sz3Var = new sz3(this, context, f6cVar, i);
        this.a = sz3Var;
        sz3Var.setImeOptions(TLObject.FLAG_28);
        sz3Var.setInputType(sz3Var.getInputType() | TLObject.FLAG_14);
        sz3Var.setFocusable(sz3Var.isEnabled());
        sz3Var.setCursorSize(cm.M(20.0f));
        sz3Var.setCursorWidth(1.5f);
        int i2 = j6c.A6;
        m7c.l(sz3Var, 30, i2, f6cVar);
        if (i == 0) {
            sz3Var.setTextSize(1, 18.0f);
            sz3Var.setMaxLines(4);
            sz3Var.setGravity((on6.a0 ? 5 : 3) | 16);
            sz3Var.setBackground(null);
            m7c.F(sz3Var, j6c.e6, j6c.f6, j6c.j7, f6cVar);
            m7c.D(sz3Var, j6c.B6, f6cVar);
            m7c.X(sz3Var, i2, f6cVar);
            m7c.l(sz3Var, 36, j6c.gg, f6cVar);
            sz3Var.setPadding(on6.a0 ? cm.M(40.0f) : 0, 0, on6.a0 ? 0 : cm.M(40.0f), cm.M(11.0f));
            boolean z2 = on6.a0;
            addView(sz3Var, zdf.d(-1, -2.0f, 19, z2 ? 11.0f : 0.0f, 1.0f, z2 ? 0.0f : 11.0f, 0.0f));
        } else if (i == 2 || i == 3) {
            sz3Var.setTextSize(1, 16.0f);
            sz3Var.setMaxLines(8);
            sz3Var.setGravity(19);
            sz3Var.setAllowTextEntitiesIntersection(true);
            sz3Var.setHintTextColor(-1929379841);
            sz3Var.setTextColor(-1);
            sz3Var.setCursorColor(-1);
            sz3Var.setBackground(null);
            sz3Var.setClipToPadding(false);
            sz3Var.setPadding(0, cm.M(9.0f), 0, cm.M(9.0f));
            sz3Var.setHandlesColor(-1);
            sz3Var.setHighlightColor(822083583);
            sz3Var.setLinkTextColor(-12147733);
            sz3Var.H = -1;
            sz3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(sz3Var, zdf.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        } else if (i == 4) {
            sz3Var.setTextSize(1, 18.0f);
            sz3Var.setMaxLines(4);
            sz3Var.setGravity(19);
            m7c.D(sz3Var, j6c.n5, f6cVar);
            m7c.X(sz3Var, j6c.d5, f6cVar);
            sz3Var.setBackground(null);
            sz3Var.setPadding(0, cm.M(11.0f), 0, cm.M(12.0f));
            addView(sz3Var, zdf.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
        } else {
            sz3Var.setTextSize(1, 18.0f);
            sz3Var.setMaxLines(4);
            sz3Var.setGravity(19);
            m7c.D(sz3Var, j6c.n5, f6cVar);
            m7c.X(sz3Var, j6c.d5, f6cVar);
            sz3Var.setBackground(null);
            sz3Var.setPadding(0, cm.M(11.0f), 0, cm.M(12.0f));
            addView(sz3Var, zdf.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        d61 d61Var = new d61(this, context);
        this.b = d61Var;
        d61Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        xq9 xq9Var = new xq9(context);
        this.c = xq9Var;
        d61Var.setImageDrawable(xq9Var);
        if (i == 0) {
            m7c.x(this, xq9Var, j6c.Ie, f6cVar, PorterDuff.Mode.MULTIPLY);
            xq9Var.a(R.drawable.smiles_tab_smiles, false);
            addView(d61Var, zdf.d(48, 48.0f, (on6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i == 2 || i == 3) {
            xq9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            xq9Var.a(R.drawable.input_smile, false);
            addView(d61Var, zdf.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 4) {
            m7c.x(this, xq9Var, j6c.Ie, f6cVar, PorterDuff.Mode.MULTIPLY);
            xq9Var.a(R.drawable.input_smile, false);
            addView(d61Var, zdf.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        } else if (i == 5) {
            m7c.x(this, xq9Var, j6c.Z6, f6cVar, PorterDuff.Mode.MULTIPLY);
            xq9Var.a(R.drawable.input_smile, false);
            addView(d61Var, zdf.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        } else {
            m7c.x(this, xq9Var, j6c.Ie, f6cVar, PorterDuff.Mode.MULTIPLY);
            xq9Var.a(R.drawable.input_smile, false);
            addView(d61Var, zdf.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i3 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i3, f6cVar), 1, -1);
        i7c M = m7c.M(i3);
        d61Var.setBackground(c0);
        m7c.j(d61Var, c0, null, M, f6cVar);
        d61Var.setOnClickListener(new b0(this, l4bVar, f6cVar, (byte) 28));
        d61Var.setContentDescription(on6.M0(2131751155, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [qz3] */
    public final void B(int i) {
        int i2;
        xq9 xq9Var = this.c;
        if (i != 1) {
            d();
            if (this.b != null) {
                if (this.O == 0) {
                    xq9Var.a(R.drawable.smiles_tab_smiles, true);
                } else {
                    xq9Var.a(R.drawable.input_smile, true);
                }
            }
            if (this.d != null) {
                this.e = false;
                r();
                if (this.T == null && (cm.D || cm.E)) {
                    this.d.setVisibility(8);
                    this.b0 = 0.0f;
                }
            }
            l4b l4bVar = this.f;
            if (l4bVar != null) {
                if (i == 0) {
                    this.x = 0;
                    this.b0 = 0.0f;
                }
                l4bVar.requestLayout();
                y();
                return;
            }
            return;
        }
        tz3 tz3Var = this.d;
        if (tz3Var != null) {
            tz3Var.getVisibility();
        }
        g();
        this.d.setVisibility(0);
        this.e = true;
        this.b0 = 1.0f;
        tz3 tz3Var2 = this.d;
        xz3 xz3Var = this.T;
        if (xz3Var != null) {
            i2 = ((sud) xz3Var).G(this.y);
        } else {
            if (this.r <= 0) {
                if (cm.R1()) {
                    this.r = cm.M(150.0f);
                } else {
                    this.r = ep7.d1().getInt("kbd_height", cm.M(200.0f));
                }
            }
            int i3 = this.s;
            if (i3 <= 0) {
                if (cm.R1()) {
                    i3 = cm.M(150.0f);
                    this.s = i3;
                } else {
                    i3 = ep7.d1().getInt("kbd_height_land3", cm.M(200.0f));
                    this.s = i3;
                }
            }
            Point point = cm.q;
            if (point.x <= point.y) {
                i3 = this.r;
            }
            i2 = i3 + (this.N ? cm.n : 0);
            if (this.y) {
                i2 = Math.min(cm.M(200.0f) + i2, point.y);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tz3Var2.getLayoutParams();
        layoutParams.height = i2;
        tz3Var2.setLayoutParams(layoutParams);
        if (this.T != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
            d();
            this.W = 0;
            final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
            ?? r5 = new ViewTreeObserver.OnPreDrawListener() { // from class: qz3
                /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
                
                    if (r5 > 10) goto L20;
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean onPreDraw() {
                    yz3 yz3Var = yz3.this;
                    qz3 qz3Var = yz3Var.U;
                    ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr2 = onPreDrawListenerArr;
                    if (qz3Var != onPreDrawListenerArr2[0]) {
                        ViewTreeObserver viewTreeObserver = yz3Var.a.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(onPreDrawListenerArr2[0]);
                            return true;
                        }
                    } else {
                        if (!yz3Var.e) {
                            yz3Var.d();
                            return true;
                        }
                        tz3 tz3Var3 = yz3Var.d;
                        if (tz3Var3 == null || !tz3Var3.isLaidOut() || yz3Var.d.getHeight() <= 0) {
                            int i4 = yz3Var.W + 1;
                            yz3Var.W = i4;
                        }
                        yz3Var.d();
                        yz3Var.l();
                    }
                    return true;
                }
            };
            this.U = r5;
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            this.V = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.U);
        } else if (this.T != null || (!cm.E && !cm.R1())) {
            d();
            l();
        }
        l4b l4bVar2 = this.f;
        if (l4bVar2 != null) {
            this.x = i2;
            l4bVar2.requestLayout();
            xq9Var.a(R.drawable.input_keyboard, true);
            y();
        }
        r();
        xz3 xz3Var2 = this.T;
        tz3 tz3Var3 = this.d;
        if (xz3Var2 != null) {
            tz3Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
        } else {
            tz3Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
            c();
        }
    }

    @Override // k4b
    public final void Q(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (this.T == null && i > cm.M(50.0f) && ((this.w || (i3 = this.O) == 2 || i3 == 3) && !cm.E && !cm.R1())) {
            if (z) {
                this.s = i;
                ep7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                ep7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            xz3 xz3Var = this.T;
            if (xz3Var != null) {
                i2 = ((sud) xz3Var).G(this.y);
            } else {
                i2 = (z ? this.s : this.r) + (this.N ? cm.n : 0);
                if (this.y) {
                    i2 = Math.min(cm.M(200.0f) + i2, cm.q.y);
                }
            }
            int i4 = this.T != null ? -1 : cm.q.x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d.setLayoutParams(layoutParams);
                l4b l4bVar = this.f;
                if (l4bVar != null) {
                    this.x = layoutParams.height;
                    l4bVar.requestLayout();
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
        sz3 sz3Var = this.a;
        if (i5 == i && this.L == z) {
            if (b()) {
                if (sz3Var.isFocused() && i > 0) {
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
        boolean z5 = sz3Var.isFocused() && i > 0;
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
            cm.r(this.S);
        }
        y();
    }

    public boolean a() {
        int i = this.O;
        return i == 2 || i == 3 || i == 5;
    }

    public boolean b() {
        return this instanceof wi5;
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

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            tz3 tz3Var = this.d;
            if (tz3Var != null) {
                tz3Var.T.m1();
            }
            sz3 sz3Var = this.a;
            if (sz3Var != null) {
                int currentTextColor = sz3Var.getCurrentTextColor();
                sz3Var.setTextColor(-1);
                sz3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.T == null || !this.Q) {
            return;
        }
        this.Q = false;
        cm.r(this.c0);
        cm.r(this.S);
    }

    public void g() {
        tz3 tz3Var = this.d;
        if (tz3Var != null && tz3Var.g1 != ztc.w0) {
            this.f.removeView(tz3Var);
            tz3Var = null;
            this.d = null;
        }
        if (tz3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.O;
        tz3 tz3Var2 = new tz3(this, this.h, this.M, context, b, (i == 2 || i == 3 || i == 5) ? false : true, this.P, this.d0);
        this.d = tz3Var2;
        tz3Var2.c = this.f0;
        tz3Var2.Y0 = this.a0;
        tz3Var2.setVisibility(8);
        this.b0 = 0.0f;
        if (cm.R1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new vz3(this));
        this.f.addView(this.d);
    }

    public lz3 getEditText() {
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

    public i84 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        xz3 xz3Var = this.T;
        if (xz3Var != null) {
            return ((sud) xz3Var).G(this.y);
        }
        Point point = cm.q;
        int i = (point.x > point.y ? this.s : this.r) + (this.N ? cm.n : 0);
        return this.y ? Math.min(cm.M(200.0f) + i, point.y) : i;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return rm.f();
    }

    public final void k() {
        tz3 tz3Var;
        if (!this.e && (tz3Var = this.d) != null && tz3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.b0 = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            tz3 tz3Var2 = this.d;
            if (tz3Var2 != null) {
                tz3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        xz3 xz3Var = this.T;
        sz3 sz3Var = this.a;
        if (xz3Var != null) {
            ((d42) ((sud) xz3Var).b).j(sz3Var);
        } else {
            cm.w1(sz3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.T == null) {
            tz3 tz3Var = this.d;
            if (tz3Var == null || tz3Var.getVisibility() != 0 || this.Q) {
                k();
            } else {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.b0 = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new zy0(this, measuredHeight, (byte) 1));
                this.R = true;
                ofFloat.addListener(new bk2(this, (byte) 17));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            tz3 tz3Var2 = this.d;
            if (tz3Var2 != null) {
                tz3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        return view == this.d;
    }

    public final boolean o() {
        tz3 tz3Var = this.d;
        return tz3Var != null && tz3Var.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        v18.e().n(this, v18.n4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.H = true;
        tz3 tz3Var = this.d;
        if (tz3Var != null) {
            tz3Var.z();
        }
        l4b l4bVar = this.f;
        if (l4bVar != null) {
            l4bVar.r.remove(this);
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
                l4b l4bVar = this.f;
                if (l4bVar != null) {
                    l4bVar.requestLayout();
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
        tz3 tz3Var = this.d;
        if (tz3Var != null) {
            tz3Var.c = i;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        sz3 sz3Var = this.a;
        sz3Var.setEnabled(z);
        this.b.setVisibility(z ? 0 : 8);
        int M = cm.M(this.O == 0 ? 11.0f : 8.0f);
        if (z) {
            sz3Var.setPadding(on6.a0 ? cm.M(40.0f) : 0, 0, on6.a0 ? 0 : cm.M(40.0f), M);
        } else {
            sz3Var.setPadding(0, 0, 0, M);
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

    public void setKeyboardHost(xz3 xz3Var) {
        this.T = xz3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(l4b l4bVar) {
        l4b l4bVar2 = this.f;
        if (l4bVar2 != null) {
            l4bVar2.r.remove(this);
        }
        this.f = l4bVar;
        l4bVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        sz3 sz3Var = this.a;
        int inputType = sz3Var.getInputType();
        int i = !z ? inputType | TLObject.FLAG_19 : inputType & (-524289);
        if (sz3Var.getInputType() != i) {
            sz3Var.setInputType(i);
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
            sz3 sz3Var = this.a;
            sz3Var.requestFocus();
            xz3 xz3Var = this.T;
            if (xz3Var != null) {
                ((d42) ((sud) xz3Var).b).v(sz3Var);
            } else {
                cm.H3(sz3Var);
            }
            if (cm.D || this.w || cm.E || cm.R1()) {
                return;
            }
            this.Q = true;
            x();
            rz3 rz3Var = this.S;
            cm.r(rz3Var);
            cm.g3(rz3Var, 100L);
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
        B((cm.D || this.I) ? 0 : 2);
        sz3 sz3Var = this.a;
        sz3Var.requestFocus();
        xz3 xz3Var = this.T;
        if (xz3Var != null) {
            ((d42) ((sud) xz3Var).b).v(sz3Var);
        } else {
            cm.H3(sz3Var);
        }
        if (this.I) {
            this.J = true;
            return;
        }
        xz3 xz3Var2 = this.T;
        rz3 rz3Var = this.S;
        if (xz3Var2 == null) {
            if (cm.D || this.w || cm.E || cm.R1()) {
                return;
            }
            this.Q = true;
            cm.r(rz3Var);
            cm.g3(rz3Var, 100L);
            return;
        }
        if (sz3Var.isFocused() && ((d42) ((sud) this.T).b).J) {
            z = true;
        }
        this.w = z;
        if (cm.D || z) {
            return;
        }
        this.Q = true;
        pi3 pi3Var = this.c0;
        cm.r(pi3Var);
        cm.g3(pi3Var, 1500L);
        if (cm.E || cm.R1()) {
            return;
        }
        cm.r(rz3Var);
        cm.g3(rz3Var, 100L);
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

    public void setDelegate(wz3 wz3Var) {
    }

    public void h(Canvas canvas, tz3 tz3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public yz3(Context context, f01 f01Var, ic2 ic2Var) {
        this(context, f01Var, ic2Var, 0, false, null);
    }
}
