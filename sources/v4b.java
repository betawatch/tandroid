// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class v4b extends FrameLayout implements hg4, f38, e8c, zf7, d76 {
    public boolean A0;
    public boolean B0;
    public ao0 C0;
    public boolean D0;
    public ko0 E0;
    public ib5 F0;
    public int G0;
    public ImageView H;
    public final RectF H0;
    public View I;
    public final RectF I0;
    public boolean J;
    public float J0;
    public final RectF K;
    private final Path K0;
    public LinearLayout L;
    public final RectF L0;
    public final ArrayList M;
    public int M0;
    public c5b N;
    public final int[] N0;
    public CharSequence O;
    public boolean O0;
    public CharSequence P;
    public float P0;
    public boolean Q;
    public float Q0;
    public boolean R;
    public int R0;
    public io0 S;
    public int S0;
    public io0 T;
    public io0 U;
    public io0 V;
    public io0 W;
    public final h8c a;
    public boolean a0;
    public final r4b b;
    public final io b0;
    public final u4b c;
    public float c0;
    public b5b d;
    public ko0 d0;
    public b5b e;
    public no0 e0;
    public kp f;
    public ao0 f0;
    public ko0 g0;
    public kp h;
    public cyc h0;
    public e5b i0;
    public t7 j0;
    public final fp0 k0;
    public final fp0 l0;
    public final fp0 m0;
    public y4b n;
    public d6 n0;
    public boolean o0;
    public int p0;
    public boolean q0;
    public FrameLayout r;
    public boolean r0;
    public n7 s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public ImageView w;
    public int w0;
    public TextView x;
    public int x0;
    public LinearLayout y;
    public boolean y0;
    public boolean z0;

    public v4b(Context context, h8c h8cVar) {
        super(context);
        this.K = new RectF();
        this.M = new ArrayList();
        m93 m93Var = m93.h;
        this.b0 = new io(this, 0L, 380L, m93Var);
        this.c0 = -1.0f;
        this.k0 = new fp0(0, this, m93Var, 380L, false);
        this.l0 = new fp0(1, this, m93Var, 380L, false);
        this.m0 = new fp0(2, this, m93Var, 250L, false);
        this.o0 = true;
        this.D0 = true;
        this.G0 = -1;
        this.H0 = new RectF();
        this.I0 = new RectF();
        this.J0 = 1.0f;
        this.K0 = new Path();
        this.L0 = new RectF();
        this.M0 = -1;
        this.N0 = new int[2];
        this.P0 = 1.0f;
        this.a = h8cVar;
        setClipChildren(false);
        setWillNotDraw(false);
        X();
        u4b u4bVar = new u4b(this, context);
        this.c = u4bVar;
        addView(u4bVar, mgf.e(-1, -2, 51));
        r4b r4bVar = new r4b(this, context);
        this.b = r4bVar;
        r4bVar.setVisibility(8);
        r4bVar.setContentDescription(xo6.M0(2131754874, null));
        r4bVar.setOnClickListener(new q4b(this, (byte) 0));
        addView(r4bVar, mgf.e(46, 46, 51));
    }

    public static float H(float f, float f2, float f3, int i) {
        return (((i / 2.0f) - f2) * f3) + f + f2;
    }

    public static void Z(View view, float f) {
        view.setAlpha(f);
        view.setVisibility(f > 0.0f ? 0 : 4);
    }

    public static void d0(View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.rightMargin = i3;
    }

    private int getRowHeight() {
        int i = this.G0;
        return i >= 0 ? i : a.getCurrentActionBarHeight();
    }

    private int getRowTop() {
        if (!this.o0) {
            return 0;
        }
        int i = this.M0;
        return i >= 0 ? i : cn.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p7 getSearchListener() {
        c5b c5bVar = this.N;
        if (c5bVar != null) {
            return c5bVar.getSearchListener();
        }
        return null;
    }

    private float getSearchPillLeft() {
        return cn.M(((Drawable) this.b.b) != null ? 58.0f : 6.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getTitlePillLeft() {
        return I(this.c.a[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getTitlePillRight() {
        return J(this.c.a[0]);
    }

    private void setSearchCloseCircle(boolean z) {
        if (this.J == z) {
            return;
        }
        this.J = z;
        this.w.setVisibility(z ? 8 : 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.y.getLayoutParams();
        marginLayoutParams.rightMargin = cn.M(z ? 18.0f : 42.0f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A(RectF rectF) {
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (!this.J || actionModeFactor <= 0.0f) {
            return false;
        }
        int M = cn.M(6.0f);
        float M2 = cn.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float width = getWidth() - M;
        float f = width - (2.0f * M2);
        View view = this.I;
        if (view == 0 || view.getParent() != this || view.getVisibility() == 8) {
            rectF.set(f, rowHeight - M2, width, rowHeight + M2);
        } else {
            du9 du9Var = (du9) ((s4b) view);
            float M3 = cn.M(6.0f);
            rectF.set(M3, M3, du9Var.getWidth() - r0, du9Var.getHeight() - r0);
            rectF.offset(view.getX(), view.getY());
        }
        rectF.set(cn.V1(rectF.left, f, actionModeFactor), cn.V1(rectF.top, rowHeight - M2, actionModeFactor), cn.V1(rectF.right, width, actionModeFactor), cn.V1(rectF.bottom, rowHeight + M2, actionModeFactor));
        return true;
    }

    public final b5b B() {
        if (this.e == null) {
            b5b b5bVar = new b5b(getContext(), this, true);
            this.e = b5bVar;
            View view = this.b;
            addView(b5bVar, indexOfChild(view), mgf.e(-2, -2, 53));
            kp kpVar = new kp(getContext(), true, true, true);
            this.f = kpVar;
            kpVar.setTextSize(cn.M(18.0f));
            this.f.setTypeface(cn.o());
            this.f.setTextColor(this.v0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, m93.h);
            addView(this.f, indexOfChild(view), mgf.e(-1, -2, 51));
            s();
        }
        return this.e;
    }

    public final void C() {
        ko0 ko0Var = this.g0;
        if (ko0Var == null) {
            ko0Var = this.d0;
        }
        if (ko0Var == null) {
            return;
        }
        ao0 ao0Var = this.f0;
        if (ao0Var == null) {
            ao0Var = this.e0;
        }
        io0 io0Var = null;
        io0 c = ko0Var.c(this, null, false);
        c.q(ao0Var);
        j19.s(c, cn.M(23.0f), 6.0f);
        this.S = c;
        io0 c2 = ko0Var.c(this, null, false);
        c2.q(ao0Var);
        j19.s(c2, cn.M(23.0f), 6.0f);
        this.T = c2;
        io0 c3 = ko0Var.c(this, null, false);
        c3.q(ao0Var);
        j19.s(c3, cn.M(23.0f), 6.0f);
        this.U = c3;
        io0 c4 = ko0Var.c(this, null, false);
        c4.q(ao0Var);
        j19.s(c4, cn.M(23.0f), 6.0f);
        this.V = c4;
        if (this.a0) {
            io0Var = ko0Var.c(this, null, false);
            io0Var.q(ao0Var);
            j19.s(io0Var, cn.M(23.0f), 6.0f);
        }
        this.W = io0Var;
        this.c0 = cn.M(23.0f);
        invalidate();
    }

    public final y4b D(int i, String str, x4b x4bVar, w4b w4bVar) {
        v4b v4bVar;
        if (this.n == null) {
            Context context = getContext();
            if (x4bVar == null) {
                x4bVar = (x4b) s5e.h.a();
            }
            x4b x4bVar2 = x4bVar;
            if (w4bVar == null) {
                w4bVar = (w4b) s5e.i.a();
            }
            v4bVar = this;
            y4b y4bVar = new y4b(context, v4bVar, i, str, x4bVar2, w4bVar);
            v4bVar.n = y4bVar;
            v4bVar.addView(y4bVar, v4bVar.indexOfChild(v4bVar.b), mgf.e(-2, 46, 53));
            v4bVar.s();
        } else {
            v4bVar = this;
        }
        return v4bVar.n;
    }

    public final b5b E() {
        if (this.d == null) {
            b5b b5bVar = new b5b(getContext(), this, false);
            this.d = b5bVar;
            addView(b5bVar, indexOfChild(this.b), mgf.e(-2, -2, 53));
            s();
        }
        return this.d;
    }

    public final void F() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), mgf.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, mgf.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setClipChildren(false);
        this.y.addView(this.L, mgf.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        byte b = 1;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, cn.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, mgf.o(-2, -1));
        n7 n7Var = new n7((byte) 7, context, this);
        this.s = n7Var;
        n7Var.setTextSize(1, 17.0f);
        this.s.setSingleLine(true);
        this.s.setBackground(null);
        this.s.setPadding(0, 0, 0, 0);
        this.s.setGravity(19);
        n7 n7Var2 = this.s;
        n7Var2.setInputType(n7Var2.getInputType() | TLObject.FLAG_19);
        this.s.setImeOptions(33554435);
        this.s.setTextIsSelectable(false);
        this.s.setCursorSize(cn.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.O;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new t6(this, (byte) 27));
        this.s.addTextChangedListener(new os6(this, (byte) 17));
        this.y.addView(this.s, mgf.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(R.drawable.ic_close_white);
        this.w.setContentDescription(xo6.M0(2131752022, null));
        this.w.setOnClickListener(new q4b(this, b));
        this.r.addView(this.w, mgf.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        this.H.setImageResource(R.drawable.ic_close_white);
        this.H.setContentDescription(xo6.M0(2131751964, null));
        this.H.setVisibility(8);
        this.H.setOnClickListener(new q4b(this, (byte) 2));
        addView(this.H, mgf.e(46, 46, 53));
        h0();
        t();
        w(2, this.m0.e, 0.0f, null);
    }

    public final float G(boolean z) {
        float actionModeFactor;
        y4b y4bVar = this.n;
        if (y4bVar == null) {
            return 0.0f;
        }
        if (y4bVar.getVisibility() == 8 && z) {
            return 0.0f;
        }
        y4b y4bVar2 = this.n;
        if (z) {
            actionModeFactor = y4bVar2.getTargetVisibleFactor();
        } else {
            actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * y4bVar2.getVisibleFactor();
        }
        return (cn.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
    }

    public final float I(p5b p5bVar) {
        return (this.c.getX() + (p5bVar != null ? p5bVar.getTextStartX() : r1.getWidth() / 2.0f)) - cn.M(18.0f);
    }

    public final float J(p5b p5bVar) {
        return this.c.getX() + (p5bVar != null ? p5bVar.getTextStartX() : r2.getWidth() / 2.0f) + (p5bVar != null ? p5bVar.getSideDrawablesSize() + p5bVar.getTextWidth() : 0) + cn.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.M;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((nq4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        b5b b5bVar = this.e;
        if (b5bVar == null || !this.R) {
            return;
        }
        this.R = false;
        b5bVar.f();
        this.l0.a(false, N());
        s();
        this.b.b(false, N());
        j38.e().k(j38.A4, new Object[0]);
    }

    public final boolean M() {
        return this.e != null && this.R;
    }

    public final boolean N() {
        return this.q0 && this.r0;
    }

    public final boolean O(View view) {
        return view == this.b || view == this.c || view == this.d || view == this.e || view == this.f || view == this.h || view == this.r || view == this.n || view == this.H;
    }

    public final boolean P() {
        TextView textView = this.x;
        return textView != null && textView.getVisibility() == 0;
    }

    public final /* synthetic */ void Q(int i, KeyEvent keyEvent) {
        if (i != 3) {
            if (keyEvent == null) {
                return;
            }
            if ((keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 84) && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                return;
            }
        }
        cn.x1(this.s);
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean R() {
        if (this.i0 != null) {
            x(true);
            return true;
        }
        if (this.R || !this.Q) {
            return false;
        }
        y(true);
        return true;
    }

    public final void S() {
        ArrayList arrayList;
        s7 s7Var;
        LinearLayout linearLayout = this.L;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount() - 1;
        while (true) {
            arrayList = this.M;
            if (childCount < 0) {
                break;
            }
            if (!arrayList.contains(((s7) this.L.getChildAt(childCount)).getFilter())) {
                this.L.removeViewAt(childCount);
            }
            childCount--;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            nq4 nq4Var = (nq4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= this.L.getChildCount()) {
                    s7Var = null;
                    break;
                }
                s7Var = (s7) this.L.getChildAt(i2);
                if (s7Var.getFilter() == nq4Var) {
                    break;
                } else {
                    i2++;
                }
            }
            if (s7Var == null) {
                nq4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(nq4Var);
                s7Var2.setOnClickListener(new s69(this, s7Var2, (byte) 15));
                this.L.addView(s7Var2, i, mgf.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        int i3 = 0;
        while (i3 < this.L.getChildCount()) {
            ((s7) this.L.getChildAt(i3)).setExpanded(i3 == this.L.getChildCount() - 1);
            i3++;
        }
        t();
    }

    public final void T(c5b c5bVar, t7 t7Var) {
        e5b menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.U(null, null);
            return;
        }
        if (menuOverlay.d(c5bVar) && menuOverlay.L) {
            menuOverlay.a(true);
            return;
        }
        t7Var.z();
        q7 q7Var = t7Var.U;
        if (q7Var != null) {
            q7Var.t();
        }
        t7Var.A0 = menuOverlay;
        t7Var.B0 = c5bVar;
        t7Var.a0 = false;
        menuOverlay.f(this, c5bVar, t7Var.getPopupLayout());
    }

    public final boolean U(boolean z, boolean z2) {
        p7 searchListener;
        b5b b5bVar;
        boolean z3 = false;
        if (this.N == null || this.Q || this.R || !((searchListener = getSearchListener()) == null || searchListener.c())) {
            return false;
        }
        F();
        setSearchCloseCircle(this.I != null && ((b5bVar = this.d) == null || b5bVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f));
        this.Q = true;
        v();
        b5b b5bVar2 = this.d;
        if (b5bVar2 != null) {
            b5bVar2.f();
        }
        n7 n7Var = this.s;
        CharSequence charSequence = this.P;
        if (charSequence == null) {
            charSequence = "";
        }
        n7Var.setText(charSequence);
        this.P = null;
        this.s.requestFocus();
        if (z) {
            cn.I3(this.s);
        }
        b5b b5bVar3 = this.d;
        boolean z4 = (b5bVar3 == null || b5bVar3.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
        m93 m93Var = z4 ? m93.h : m93.f;
        fp0 fp0Var = this.k0;
        fp0Var.c = m93Var;
        ig4 ig4Var = fp0Var.h;
        if (ig4Var != null) {
            ig4Var.c = m93Var;
        }
        long j = z4 ? 380L : 220L;
        fp0Var.d = j;
        if (ig4Var != null) {
            ig4Var.d = j;
        }
        if (z2 && N()) {
            z3 = true;
        }
        fp0Var.a(true, z3);
        s();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void V() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            nq4 nq4Var = (nq4) arrayList.get(size);
            if (nq4Var.h) {
                W(nq4Var);
                return;
            }
        }
    }

    public final void W(nq4 nq4Var) {
        if (nq4Var.h && this.M.remove(nq4Var)) {
            S();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(nq4Var);
            searchListener.l(this.s);
        }
    }

    public final void X() {
        boolean z = this.y0;
        h8c h8cVar = this.a;
        if (!z) {
            this.s0 = l8c.u0(l8c.A6, h8cVar);
        }
        if (!this.z0) {
            this.t0 = l8c.u0(l8c.s6, h8cVar);
        }
        if (!this.A0) {
            this.u0 = l8c.u0(l8c.A6, h8cVar);
        }
        this.v0 = l8c.u0(l8c.A6, h8cVar);
        if (!this.B0) {
            this.w0 = l8c.u0(l8c.c6, h8cVar);
        }
        this.x0 = l8c.u0(l8c.c6, h8cVar);
    }

    public final void Y(int i, boolean z) {
        String E = xo6.E(i, ' ');
        B();
        this.f.c(E, z && N() && this.R, true);
    }

    @Override // zf7
    public final boolean a() {
        return false;
    }

    public final void a0(float f, int i, int i2) {
        if (this.Q0 == f && this.R0 == i && this.S0 == i2) {
            return;
        }
        this.Q0 = f;
        this.R0 = i;
        this.S0 = i2;
        r();
        invalidate();
    }

    @Override // zf7
    public final void b(e5b e5bVar, t7 t7Var) {
        this.i0 = e5bVar;
        this.j0 = t7Var;
        invalidate();
    }

    public final void b0(int i, boolean z) {
        this.B0 = true;
        this.w0 = i;
        updateColors();
    }

    @Override // zf7
    public final boolean c(t7 t7Var, RectF rectF) {
        if (t7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = cn.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        if (t7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            z(rectF);
            return true;
        }
        float M2 = cn.M(23.0f);
        View view = (View) t7Var.getParent();
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + (view != null ? view.getX() : 0.0f);
        float rowHeight2 = (getRowHeight() / 2.0f) + getRowTop();
        rectF.set(width - M2, rowHeight2 - M2, width + M2, rowHeight2 + M2);
        return false;
    }

    public final void c0(int i, boolean z) {
        this.A0 = true;
        this.u0 = i;
        updateColors();
    }

    @Override // zf7
    public final boolean d() {
        return false;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.w4) {
            updateColors();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        e5b e5bVar;
        float f3;
        y4b y4bVar;
        this.q0 = this.r0;
        int M = cn.M(6.0f);
        float f4 = 2.0f;
        if (this.S != null) {
            r4b r4bVar = this.b;
            if (r4bVar.getVisibility() == 0 && r4bVar.getAlpha() > 0.0f) {
                float width = (r4bVar.getWidth() / 2.0f) + r4bVar.getX();
                float height = (r4bVar.getHeight() / 2.0f) + r4bVar.getY();
                float scaleX = r4bVar.getScaleX() * (r4bVar.getWidth() / 2.0f);
                float scaleY = r4bVar.getScaleY() * (r4bVar.getHeight() / 2.0f);
                this.S.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.S.setAlpha((int) (r4bVar.getAlpha() * 255.0f));
                this.S.draw(canvas);
            }
        }
        if (this.U != null && (y4bVar = this.n) != null && y4bVar.c == x4b.a && y4bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float H = H(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float H2 = H(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.U.setBounds(((int) (H - scaleX2)) - M, ((int) (H2 - scaleY2)) - M, ((int) (H + scaleX2)) + M, ((int) (H2 + scaleY2)) + M);
            this.U.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.U.draw(canvas);
        }
        u4b u4bVar = this.c;
        Runnable runnable = u4bVar.h;
        int[] iArr = u4bVar.r;
        boolean z = false;
        float e = this.b0.e(runnable != null && iArr[0] == 1);
        if (this.W != null) {
            float alpha = u4bVar.getVisibility() == 0 ? u4bVar.getAlpha() : 0.0f;
            f = 255.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            float f7 = 0.0f;
            int i = 0;
            while (i < 2) {
                p5b p5bVar = u4bVar.a[i];
                if (p5bVar != null && p5bVar.getVisibility() == 0) {
                    if (i != 0) {
                        f3 = f4;
                        if (iArr[1] != 1) {
                            i++;
                            f4 = f3;
                        }
                    } else if (e > 0.0f) {
                        f3 = f4;
                    }
                    float alpha2 = p5bVar.getAlpha() * (i == 0 ? e : 1.0f);
                    if (alpha2 > 0.0f) {
                        f5 += alpha2;
                        f6 = (I(p5bVar) * alpha2) + f6;
                        f7 = (J(p5bVar) * alpha2) + f7;
                    }
                    i++;
                    f4 = f3;
                }
                f3 = f4;
                i++;
                f4 = f3;
            }
            f2 = f4;
            float min = Math.min(1.0f, f5) * alpha;
            if (f5 > 0.0f && min > 0.0f) {
                RectF rectF = this.I0;
                c(null, rectF);
                float f8 = f6 / f5;
                rectF.left = f8;
                float f9 = f7 / f5;
                rectF.right = f9;
                this.W.setBounds(((int) f8) - M, ((int) rectF.top) - M, ((int) f9) + M, ((int) rectF.bottom) + M);
                io0 io0Var = this.W;
                e5b e5bVar2 = this.i0;
                int i2 = (int) (min * 255.0f);
                if ((e5bVar2 != null && this.j0 == null) && e5bVar2 != null && e5bVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                io0Var.setAlpha(i2);
                this.W.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.T != null) {
            RectF rectF2 = this.H0;
            float z2 = z(rectF2);
            t7 t7Var = this.j0;
            if (t7Var != null && t7Var.getParent() == this.d) {
                z = true;
            }
            if (z2 > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.c0) > 0.5f) {
                    this.c0 = height2;
                    this.T.s(height2);
                }
                this.T.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                io0 io0Var2 = this.T;
                int i3 = (int) (z2 * f * this.J0);
                if (z && (e5bVar = this.i0) != null && e5bVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                io0Var2.setAlpha(i3);
                this.T.draw(canvas);
            }
        }
        if (this.V != null) {
            RectF rectF3 = this.K;
            if (A(rectF3)) {
                this.V.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
                this.V.setAlpha(j38.d4);
                this.V.draw(canvas);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t7 t7Var;
        if (view == this.d && (t7Var = this.j0) != null && t7Var.getParent() == this.d) {
            return false;
        }
        if (view == this.c && this.i0 != null && this.j0 == null) {
            return false;
        }
        if (view != this.r || getSearchFactor() >= 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        RectF rectF = this.H0;
        z(rectF);
        canvas.save();
        canvas.clipRect(rectF);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // d76
    public final void e(b76 b76Var) {
        y4b y4bVar;
        if (this.S != null) {
            r4b r4bVar = this.b;
            if (r4bVar.getVisibility() == 0 && r4bVar.getAlpha() > 0.0f) {
                q(r4bVar, b76Var);
            }
        }
        if (this.U != null && (y4bVar = this.n) != null && y4bVar.c == x4b.a && y4bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            q(this.n, b76Var);
        }
        io0 io0Var = this.T;
        RectF rectF = this.L0;
        if (io0Var != null && z(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            b76Var.a(this.K0);
        }
        if (this.V != null && A(rectF)) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            b76Var.a(this.K0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof io0) && (childAt != this.I || !this.J || getSearchFactor() <= 0.0f)) {
                this.K0.rewind();
                this.K0.addPath(((io0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                b76Var.a(this.K0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e0(int i, Runnable runnable) {
        u4b u4bVar = this.c;
        u4bVar.h = runnable;
        invalidate();
        if (u4bVar.n == i && u4bVar.r[0] == i) {
            return;
        }
        u4bVar.n = i;
        u4bVar.a(0);
        u4bVar.requestLayout();
    }

    @Override // zf7
    public final boolean f() {
        return true;
    }

    public final void f0() {
        if (this.e == null || this.R) {
            return;
        }
        this.R = true;
        b5b b5bVar = this.d;
        if (b5bVar != null) {
            b5bVar.f();
        }
        n7 n7Var = this.s;
        if (n7Var != null && this.Q) {
            cn.x1(n7Var);
        }
        this.l0.a(true, N());
        s();
        this.b.b(true, N());
        j38.e().k(j38.A4, new Object[0]);
    }

    @Override // zf7
    public final boolean g(t7 t7Var) {
        return t7Var == null;
    }

    public final void g0() {
        io0 io0Var = this.S;
        if (io0Var != null) {
            io0Var.updateColors();
            this.T.updateColors();
            this.U.updateColors();
            this.V.updateColors();
        }
        io0 io0Var2 = this.W;
        if (io0Var2 != null) {
            io0Var2.updateColors();
        }
        invalidate();
        e5b e5bVar = this.i0;
        if (e5bVar != null) {
            e5bVar.invalidate();
        }
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.n0;
    }

    public b5b getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.l0.e;
    }

    public kp getActionModeTitle() {
        B();
        return this.f;
    }

    public View getBackButton() {
        return this.b;
    }

    public Drawable getBackButtonDrawable() {
        return (Drawable) this.b.b;
    }

    @Override // zf7
    public int getButtonsGlassBackgroundColor() {
        ao0 ao0Var = this.f0;
        if (ao0Var == null) {
            ao0Var = this.e0;
        }
        if (ao0Var != null) {
            return ao0Var.i();
        }
        return 0;
    }

    @Override // zf7
    public ao0 getButtonsGlassColorProvider() {
        ao0 ao0Var = this.f0;
        return ao0Var != null ? ao0Var : this.e0;
    }

    public y4b getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.p0;
    }

    public b5b getMenu() {
        return this.d;
    }

    @Override // zf7
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // zf7
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // zf7
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // zf7
    public ao0 getMenuGlassColorProvider() {
        ao0 ao0Var = this.C0;
        return ao0Var != null ? ao0Var : this.e0;
    }

    @Override // zf7
    public int getMenuMaxHeight() {
        return 0;
    }

    public e5b getMenuOverlay() {
        cyc cycVar = this.h0;
        if (cycVar != null) {
            return (e5b) cycVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.H0;
        z(rectF);
        return rectF.left;
    }

    @Override // zf7
    public h8c getMenuResourcesProvider() {
        return this.a;
    }

    @Override // zf7
    public int getMenuRise() {
        return 0;
    }

    @Override // zf7
    public int getMenuShiftX() {
        return 0;
    }

    @Override // zf7
    public int getMenuShiftY() {
        return 0;
    }

    @Override // zf7
    public View getMenuView() {
        p5b p5bVar;
        return (this.i0 == null || this.j0 != null || (p5bVar = this.c.a[0]) == null) ? this.d : p5bVar;
    }

    public boolean getOccupyStatusBar() {
        return this.o0;
    }

    @Override // zf7
    public e5b getOpenMenuOverlay() {
        return this.i0;
    }

    public float getSearchFactor() {
        return this.k0.e;
    }

    public EditTextBoldCursor getSearchField() {
        F();
        return this.s;
    }

    public String getSubtitle() {
        CharSequence charSequence = this.c.d;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public p5b getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        p5b p5bVar = this.c.a[0];
        CharSequence text = p5bVar != null ? p5bVar.getText() : null;
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        u4b u4bVar = this.c;
        u4bVar.c(0);
        return u4bVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public p5b getTitleTextView() {
        return this.c.a[0];
    }

    public p5b getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.P0;
    }

    @Override // zf7
    public final boolean h() {
        return this.D0;
    }

    public final void h0() {
        n7 n7Var = this.s;
        int i = l8c.A6;
        h8c h8cVar = this.a;
        n7Var.setTextColor(l8c.u0(i, h8cVar));
        this.x.setTextColor(l8c.u0(i, h8cVar));
        this.s.setHintTextColor(l8c.u0(l8c.B6, h8cVar));
        this.s.setCursorColor(l8c.u0(i, h8cVar));
        this.s.setHighlightColor(l8c.u0(l8c.fg, h8cVar));
        this.s.setHandlesColor(l8c.u0(l8c.gg, h8cVar));
        ImageView imageView = this.w;
        int i2 = this.u0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(l8c.d0(this.w0, 1, -1));
        this.H.setColorFilter(new PorterDuffColorFilter(this.u0, mode));
        this.H.setBackground(l8c.d0(this.w0, 1, -1));
    }

    @Override // zf7
    public final boolean i() {
        return false;
    }

    @Override // zf7
    public final boolean j() {
        return false;
    }

    @Override // zf7
    public final boolean k(t7 t7Var) {
        return (t7Var == null && this.W == null) ? false : true;
    }

    @Override // zf7
    public final io0 l(e5b e5bVar) {
        ko0 ko0Var = this.E0;
        if (ko0Var == null) {
            ko0Var = this.d0;
        }
        if (ko0Var == null) {
            return null;
        }
        io0 c = ko0Var.c(e5bVar, null, false);
        c.q(this.e0);
        j19.s(c, cn.M(23.0f), 6.0f);
        return c;
    }

    @Override // zf7
    public final boolean m() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        j38.e().b(this, j38.w4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        this.q0 = false;
        j38.e().n(this, j38.w4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int h;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        if (this.Q0 > 0.0f) {
            r();
        }
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!O(childAt) && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.gravity, getLayoutDirection()) & 7;
                if (absoluteGravity == 5) {
                    h = i7 - measuredWidth;
                    i6 = layoutParams.rightMargin;
                } else {
                    int i9 = layoutParams.leftMargin;
                    if (absoluteGravity == 1) {
                        h = j19.h(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int h2 = (j19.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, h2, measuredWidth + i5, measuredHeight + h2);
                    }
                }
                i5 = h - i6;
                int h22 = (j19.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i5, h22, measuredWidth + i5, measuredHeight + h22);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int size = View.MeasureSpec.getSize(i);
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i8 = rowTop + rowHeight + this.p0;
        r4b r4bVar = this.b;
        int i9 = 0;
        int i10 = 1;
        boolean z = ((Drawable) r4bVar.b) != null;
        int M = ((rowHeight - cn.M(46.0f)) / 2) + rowTop;
        d0(r4bVar, cn.M(6.0f), M, 0);
        b5b b5bVar = this.d;
        int i11 = 8;
        float targetPillWidth = (b5bVar == null || b5bVar.getVisibility() == 8) ? 0.0f : this.d.getTargetPillWidth();
        float G = G(true);
        int[] iArr2 = this.N0;
        iArr2[1] = 0;
        iArr2[0] = 0;
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            int[] iArr3 = iArr2;
            View childAt = getChildAt(i12);
            if (O(childAt)) {
                i4 = childCount;
                i5 = i12;
                iArr = iArr3;
                i6 = i9;
                i7 = i10;
            } else {
                i7 = i10;
                if (childAt.getVisibility() == i11) {
                    i4 = childCount;
                    i5 = i12;
                    iArr = iArr3;
                    i6 = i9;
                } else {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    i6 = i9;
                    int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.gravity, getLayoutDirection()) & 7;
                    if (layoutParams.width == -1 || !(absoluteGravity == 3 || absoluteGravity == 5)) {
                        i4 = childCount;
                        i5 = i12;
                        iArr = iArr3;
                    } else {
                        i4 = childCount;
                        iArr = iArr3;
                        i5 = i12;
                        measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), 0);
                        int i13 = absoluteGravity == 3 ? i6 : i7;
                        iArr[i13] = yz6.c(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i13]);
                    }
                }
            }
            i12 = i5 + 1;
            i10 = i7;
            childCount = i4;
            i9 = i6;
            iArr2 = iArr;
            i11 = 8;
        }
        int[] iArr4 = iArr2;
        int i14 = i9;
        int i15 = i10;
        int max = Math.max(z ? cn.M(64.0f) : cn.M(18.0f), iArr4[i14]);
        int max2 = Math.max((targetPillWidth > 0.0f || G > 0.0f) ? ((int) (targetPillWidth + G)) + cn.M(18.0f) : cn.M(18.0f), iArr4[i15]);
        u4b u4bVar = this.c;
        if (u4bVar.e != max || u4bVar.f != max2) {
            u4bVar.e = max;
            u4bVar.f = max2;
            u4bVar.requestLayout();
        }
        d0(u4bVar, i14, rowTop, i14);
        u4bVar.getLayoutParams().height = rowHeight;
        b5b b5bVar2 = this.d;
        if (b5bVar2 != null) {
            d0(b5bVar2, i14, rowTop, cn.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        b5b b5bVar3 = this.e;
        if (b5bVar3 != null) {
            d0(b5bVar3, i14, rowTop, cn.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            b5b b5bVar4 = this.e;
            int M2 = cn.M(18.0f) + ((int) (b5bVar4 != null ? b5bVar4.getTargetPillWidth() : 0.0f));
            kp kpVar = this.h;
            int i16 = (kpVar == null || kpVar.getTag() == null) ? 0 : i15;
            kp kpVar2 = this.f;
            if (i16 != 0) {
                int i17 = (rowHeight / 2) + rowTop;
                d0(kpVar2, cn.M(66.0f), i17 - cn.M(22.0f), M2);
                this.f.getLayoutParams().height = cn.M(22.0f);
                d0(this.h, cn.M(66.0f), cn.M(1.0f) + i17, M2);
                this.h.getLayoutParams().height = cn.M(18.0f);
            } else {
                d0(kpVar2, cn.M(66.0f), rowTop, M2);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            d0(frameLayout, (int) getSearchPillLeft(), M, cn.M(6.0f) + (this.J ? cn.M(52.0f) : 0));
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            f = 6.0f;
            i3 = 0;
            d0(imageView, 0, M, cn.M(6.0f));
        } else {
            i3 = 0;
            f = 6.0f;
        }
        y4b y4bVar = this.n;
        if (y4bVar != null) {
            d0(y4bVar, i3, M, cn.M(f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.O0;
    }

    public final void q(View view, b76 b76Var) {
        float H = H(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float H2 = H(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.L0;
        rectF.set(H - scaleX, H2 - scaleY, H + scaleX, H2 + scaleY);
        this.K0.rewind();
        this.K0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        b76Var.a(this.K0);
    }

    public final void r() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        Z(this.n, visibleFactor);
        y4b y4bVar = this.n;
        if (y4bVar.c == x4b.a) {
            f = 0.6f;
        } else {
            visibleFactor = y4bVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float V1 = cn.V1(f, 1.0f, visibleFactor);
        if (this.Q0 > 0.0f && this.R0 > 0) {
            V1 *= cn.V1(1.0f, Math.min(1.0f, this.R0 / cn.M(46.0f)), this.Q0);
            this.n.setPivotX(r1.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(cn.V1(0.0f, this.S0 - ((getRowHeight() - r2) / 2.0f), this.Q0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            this.n.setPivotX(r1.getWidth() / 2.0f);
            this.n.setPivotY(r1.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(V1);
        this.n.setScaleY(V1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s() {
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f = 1.0f - actionModeFactor;
        float f2 = searchFactor * f;
        float f3 = (1.0f - searchFactor) * f;
        float f4 = this.P0 * f3;
        float V1 = cn.V1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        u4b u4bVar = this.c;
        Z(u4bVar, f4);
        u4bVar.setScaleX(V1);
        u4bVar.setScaleY(V1);
        r();
        b5b b5bVar = this.d;
        if (b5bVar != null) {
            b5bVar.setTranslationX(-G(false));
            Z(this.d, f3);
            float V12 = cn.V1(0.7f, 1.0f, f3);
            this.d.setPivotX(r10.getWidth() - cn.M(19.0f));
            this.d.setPivotY(r10.getHeight() / 2.0f);
            this.d.setScaleX(V12);
            this.d.setScaleY(V12);
        }
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() != 8) {
                if (childAt == this.I) {
                    float f5 = this.J ? f2 : 0.0f;
                    ((du9) ((s4b) childAt)).setSearchCloseMorph(f5);
                    if (this.J) {
                        Z(childAt, f5 < 1.0f ? 1.0f : 0.0f);
                    }
                }
                Z(childAt, f3);
            }
            i++;
        }
        b5b b5bVar2 = this.e;
        if (b5bVar2 != null) {
            Z(b5bVar2, actionModeFactor);
            float V13 = cn.V1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(r5.getWidth() - cn.M(19.0f));
            this.e.setPivotY(r5.getHeight() / 2.0f);
            this.e.setScaleX(V13);
            this.e.setScaleY(V13);
        }
        kp kpVar = this.f;
        if (kpVar != null) {
            Z(kpVar, actionModeFactor);
            this.f.setTranslationX((-cn.M(16.0f)) * f);
        }
        kp kpVar2 = this.h;
        if (kpVar2 != null) {
            Z(kpVar2, actionModeFactor);
            this.h.setTranslationX((-cn.M(16.0f)) * f);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            float f6 = this.J ? f2 : 0.0f;
            Z(imageView, f6);
            this.H.setScaleX(cn.V1(0.5f, 1.0f, f6));
            this.H.setScaleY(cn.V1(0.5f, 1.0f, f6));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            Z(frameLayout, f2);
            RectF rectF = this.H0;
            z(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        r4b r4bVar = this.b;
        if (((Drawable) r4bVar.b) != null) {
            r4bVar.setVisibility(0);
            r4bVar.setAlpha(1.0f);
            r4bVar.setScaleX(1.0f);
            r4bVar.setScaleY(1.0f);
        } else {
            r4bVar.setVisibility(actionModeFactor <= 0.0f ? 8 : 0);
            r4bVar.setAlpha(actionModeFactor);
            r4bVar.setScaleX(cn.V1(0.6f, 1.0f, actionModeFactor));
            r4bVar.setScaleY(cn.V1(0.6f, 1.0f, actionModeFactor));
        }
        r4bVar.invalidate();
        invalidate();
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.n0 = d6Var;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        this.b.setContentDescription(charSequence);
    }

    public void setBackButtonDrawable(Drawable drawable) {
        this.b.c(drawable);
        s();
        requestLayout();
    }

    public void setBackButtonImage(int i) {
        setBackButtonDrawable(i != 0 ? getContext().getDrawable(i).mutate() : null);
    }

    public void setBackButtonImageAnimated(int i) {
        Drawable mutate = getContext().getDrawable(i).mutate();
        r4b r4bVar = this.b;
        Drawable drawable = (Drawable) r4bVar.b;
        boolean z = drawable != null;
        ig4 ig4Var = (ig4) r4bVar.f;
        if (drawable == null || !((v4b) r4bVar.h).N()) {
            r4bVar.c(mutate);
        } else {
            Drawable drawable2 = (Drawable) r4bVar.b;
            r4bVar.c(mutate);
            r4bVar.c = drawable2;
            ig4Var.c(0.0f);
            ig4Var.a(1.0f);
        }
        if (z) {
            return;
        }
        s();
        requestLayout();
    }

    public void setButtonsGlass(ko0 ko0Var) {
        this.g0 = ko0Var;
        if (this.d0 != null) {
            C();
        }
    }

    public void setButtonsGlassColorProvider(ao0 ao0Var) {
        this.f0 = ao0Var;
        if (ao0Var == null) {
            ao0Var = this.e0;
        }
        io0 io0Var = this.S;
        if (io0Var != null) {
            io0Var.q(ao0Var);
            this.T.q(ao0Var);
            this.U.q(ao0Var);
            this.V.q(ao0Var);
        }
        io0 io0Var2 = this.W;
        if (io0Var2 != null) {
            io0Var2.q(ao0Var);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        b5b b5bVar = this.d;
        if (b5bVar != null) {
            b5bVar.setEnabled(z);
        }
        y4b y4bVar = this.n;
        if (y4bVar != null) {
            y4bVar.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        if (this.p0 != i) {
            this.p0 = i;
            requestLayout();
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.O0 = z;
    }

    public void setMenuGlassColorProvider(ao0 ao0Var) {
        this.C0 = ao0Var;
    }

    @Override // zf7
    public void setMenuGlassFrostedProgress(float f) {
        ib5 ib5Var = this.F0;
        if (ib5Var != null) {
            ib5Var.l(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.D0 = z;
    }

    public void setMenuOverlayProvider(cyc cycVar) {
        this.h0 = cycVar;
    }

    public void setMenuPillAlpha(float f) {
        if (this.J0 == f) {
            return;
        }
        this.J0 = f;
        invalidate();
    }

    public void setOccupyStatusBar(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            requestLayout();
        }
    }

    public void setRowHeight(int i) {
        if (this.G0 != i) {
            this.G0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSearchCloseAnchor(View view) {
        if (view != null && !(view instanceof s4b)) {
            wo6.j("the anchor must implement SearchCloseAnchor");
            return;
        }
        KeyEvent.Callback callback = this.I;
        if (callback != null && callback != view) {
            ((du9) ((s4b) callback)).setSearchCloseMorph(0.0f);
            Z(this.I, 1.0f);
        }
        this.I = view;
        s();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        F();
        this.x.setText(charSequence);
        this.x.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        t();
    }

    public void setSearchFieldHint(CharSequence charSequence) {
        this.O = charSequence;
        n7 n7Var = this.s;
        if (n7Var != null) {
            n7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        n7 n7Var = this.s;
        if (n7Var == null) {
            this.P = charSequence;
            return;
        }
        n7Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.s.setSelection(charSequence.length());
    }

    public void setSearchFilter(nq4 nq4Var) {
        F();
        this.M.add(nq4Var);
        S();
    }

    public void setSearchItem(c5b c5bVar) {
        if (c5bVar == null && this.N != null && this.Q) {
            y(true);
        }
        this.N = c5bVar;
    }

    public void setStatusBarInset(int i) {
        if (this.M0 != i) {
            this.M0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.e(charSequence);
    }

    public void setSubtitleAnimated(CharSequence charSequence) {
        if (!N()) {
            setSubtitle(charSequence);
            return;
        }
        u4b u4bVar = this.c;
        p5b p5bVar = u4bVar.b;
        if (p5bVar == null || p5bVar.getVisibility() == 8 || TextUtils.isEmpty(charSequence) || TextUtils.equals(u4bVar.d, charSequence)) {
            if (TextUtils.equals(u4bVar.d, charSequence)) {
                return;
            }
            u4bVar.e(charSequence);
            return;
        }
        u4bVar.d = charSequence;
        p5b p5bVar2 = u4bVar.c;
        if (p5bVar2 == null) {
            p5bVar2 = u4bVar.b();
            u4bVar.c = p5bVar2;
        }
        p5b p5bVar3 = u4bVar.b;
        u4bVar.b = p5bVar2;
        u4bVar.c = p5bVar3;
        p5bVar2.animate().cancel();
        u4bVar.b.l(charSequence, false);
        u4bVar.b.setVisibility(0);
        u4bVar.b.setAlpha(0.0f);
        u4bVar.b.setTranslationY(cn.M(6.0f));
        ViewPropertyAnimator duration = u4bVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
        m93 m93Var = m93.h;
        duration.setInterpolator(m93Var).start();
        p5bVar3.animate().cancel();
        p5bVar3.animate().alpha(0.0f).translationY(-cn.M(6.0f)).setDuration(380L).setInterpolator(m93Var).withEndAction(new t4b(p5bVar3, (byte) 0)).start();
        u4bVar.requestLayout();
    }

    public void setSubtitleColor(int i) {
        this.z0 = true;
        this.t0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        u4b u4bVar = this.c;
        u4bVar.c(0);
        p5b[] p5bVarArr = u4bVar.a;
        p5b p5bVar = p5bVarArr[1];
        if (p5bVar != null) {
            p5bVar.animate().cancel();
            p5bVarArr[1].setVisibility(8);
        }
        p5bVarArr[0].animate().cancel();
        p5bVarArr[0].setAlpha(1.0f);
        p5bVarArr[0].setTranslationY(0.0f);
        p5bVarArr[0].k(charSequence);
        p5bVarArr[0].setVisibility(TextUtils.isEmpty(charSequence) ? 4 : 0);
        u4bVar.requestLayout();
    }

    public void setTitleColor(int i) {
        this.y0 = true;
        this.s0 = i;
        this.c.g();
    }

    public void setTitleGlass(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            C();
        }
    }

    public void setTitlesAlpha(float f) {
        if (this.P0 != f) {
            this.P0 = f;
            s();
        }
    }

    public final void t() {
        if (this.s == null) {
            return;
        }
        p7 searchListener = getSearchListener();
        boolean z = this.s.length() > 0 || (P() && (searchListener == null || searchListener.m())) || K() || (searchListener != null && searchListener.d());
        this.m0.a(z, N() && this.Q);
        this.w.setEnabled(z);
    }

    public final void u() {
        p7 searchListener = getSearchListener();
        if (searchListener == null || searchListener.a()) {
            this.x.setVisibility(8);
            t();
            if (searchListener != null) {
                searchListener.f();
            }
        }
    }

    @Override // e8c
    public final void updateColors() {
        X();
        this.c.g();
        this.b.d();
        b5b b5bVar = this.d;
        if (b5bVar != null) {
            b5bVar.h();
        }
        b5b b5bVar2 = this.e;
        if (b5bVar2 != null) {
            b5bVar2.h();
        }
        kp kpVar = this.f;
        if (kpVar != null) {
            kpVar.setTextColor(this.v0);
        }
        y4b y4bVar = this.n;
        if (y4bVar != null) {
            y4bVar.d();
        }
        kp kpVar2 = this.h;
        if (kpVar2 != null) {
            kpVar2.setTextColor(this.t0);
        }
        if (this.s != null) {
            h0();
        }
        io0 io0Var = this.S;
        if (io0Var != null) {
            io0Var.updateColors();
        }
        io0 io0Var2 = this.T;
        if (io0Var2 != null) {
            io0Var2.updateColors();
        }
        io0 io0Var3 = this.W;
        if (io0Var3 != null) {
            io0Var3.updateColors();
        }
        invalidate();
    }

    public final void v() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((nq4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        S();
    }

    public void w(int i, float f, float f2, ig4 ig4Var) {
        if (i != 2) {
            s();
            return;
        }
        ImageView imageView = this.w;
        if (imageView != null) {
            imageView.setAlpha(f);
            float f3 = (f * 0.5f) + 0.5f;
            this.w.setScaleX(f3);
            this.w.setScaleY(f3);
            this.w.setVisibility(this.J ? 8 : f > 0.0f ? 0 : 4);
        }
    }

    public final void x(boolean z) {
        e5b e5bVar = this.i0;
        if (e5bVar != null) {
            e5bVar.a(z);
        }
    }

    public final void y(boolean z) {
        if (this.Q) {
            p7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.Q = false;
                this.s.clearFocus();
                if (z) {
                    cn.x1(this.s);
                }
                b5b b5bVar = this.d;
                boolean z2 = (b5bVar == null || b5bVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f) ? false : true;
                m93 m93Var = z2 ? m93.h : m93.f;
                fp0 fp0Var = this.k0;
                fp0Var.c = m93Var;
                ig4 ig4Var = fp0Var.h;
                if (ig4Var != null) {
                    ig4Var.c = m93Var;
                }
                long j = z2 ? 380L : 220L;
                fp0Var.d = j;
                if (ig4Var != null) {
                    ig4Var.d = j;
                }
                fp0Var.a(false, N());
                s();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.M;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((nq4) arrayList.get(i)).h) {
                            searchListener.j((nq4) arrayList.get(i));
                        }
                        i++;
                    }
                }
                v();
                if (searchListener != null) {
                    searchListener.h();
                }
            }
        }
    }

    public final float z(RectF rectF) {
        float f;
        float f2;
        float f3;
        int M = cn.M(6.0f);
        float M2 = cn.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        b5b b5bVar = this.d;
        float pillWidth = (b5bVar == null || b5bVar.getVisibility() == 8) ? 0.0f : this.d.getPillWidth();
        b5b b5bVar2 = this.e;
        float pillWidth2 = b5bVar2 != null ? b5bVar2.getPillWidth() : 0.0f;
        if (pillWidth <= 0.0f) {
            if (pillWidth2 <= 0.0f) {
                float f4 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f4) * cn.M(12.0f);
                float V1 = cn.V1(0.85f, 1.0f, f4) * M2;
                rectF.set(getSearchPillLeft() + M3, rowHeight - V1, ((getWidth() - M) - (this.J ? (M2 * 2.0f) + M : 0.0f)) - M3, rowHeight + V1);
                return f4;
            }
            f = actionModeFactor;
            pillWidth = pillWidth2;
        } else if (pillWidth2 <= 0.0f) {
            f = 1.0f - actionModeFactor;
        } else {
            pillWidth = cn.V1(pillWidth, pillWidth2, actionModeFactor);
            f = 1.0f;
        }
        float f5 = (1.0f - actionModeFactor) * searchFactor;
        float f6 = M2 * 2.0f;
        float f7 = pillWidth / f6;
        float V12 = cn.V1(0.8f, 1.0f, f) * Math.min(1.0f, f7);
        float width = (getWidth() - M) - G(false);
        float max = width - Math.max(pillWidth, f6);
        float f8 = rowHeight - M2;
        float f9 = rowHeight + M2;
        if (V12 < 1.0f) {
            float f10 = (max + width) / 2.0f;
            float d = dg9.d(1.0f, V12, M2, (width - max) / 2.0f);
            float f11 = f10 - d;
            width = f10 + d;
            float f12 = M2 * V12;
            float f13 = rowHeight - f12;
            f3 = rowHeight + f12;
            f2 = f13;
            max = f11;
        } else {
            f2 = f8;
            f3 = f9;
        }
        rectF.set(cn.V1(max, getSearchPillLeft(), f5), cn.V1(f2, f8, f5), cn.V1(width, getWidth() - M, f5), cn.V1(f3, f9, f5));
        return cn.V1(Math.min(1.0f, f7) * f, 1.0f, f5);
    }

    @Override // zf7
    public View getMenuHostView() {
        return this;
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
