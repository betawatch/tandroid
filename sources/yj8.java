// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yj8 extends e implements ap7, ipa {
    public TLRPC.MessageMedia A0;
    public boolean B0;
    public boolean C0;
    public int E;
    public CharSequence F;
    public Editable G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final byte O;
    public int P;
    public boolean Q;
    public qhb R;
    public x24 S;
    public sy5 T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public r7 a;
    public int a0;
    public wj8 b;
    public boolean b0;
    public frb c;
    public bk8 c0;
    public a66 d;
    public final boolean d0;
    public jy0 e;
    public final boolean e0;
    public final cv1 f;
    public xj8 f0;
    public boolean g0;
    public kh5 h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public final int n;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public int[] r;
    public int r0;
    public int s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public final CharSequence[] w;
    public int w0;
    public final boolean[] x;
    public int x0;
    public int y;
    public int y0;
    public final uj7 z0;

    public yj8(cv1 cv1Var) {
        super(null);
        this.E = 1;
        this.H = true;
        this.I = false;
        this.K = true;
        this.P = gl.M(3.0f);
        this.h0 = -1;
        this.z0 = new uj7(this, (byte) 8);
        this.e0 = true;
        int f = getMessagesController().l4.F3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = cv1Var;
        this.d0 = pdc.h(k5.a(this.currentAccount).a).p();
        this.M = false;
        this.O = (byte) 2;
    }

    @Override // ipa
    public final void K(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.d0) {
            if (i > gl.M(50.0f) && this.Z && !gl.E && !gl.P1()) {
                if (z) {
                    this.Y = i;
                    ce7.d1().edit().putInt("kbd_height_land3", this.Y).commit();
                } else {
                    this.X = i;
                    ce7.d1().edit().putInt("kbd_height", this.X).commit();
                }
            }
            if (this.Q) {
                int i2 = z ? this.Y : this.X;
                if (this.C0) {
                    i2 += gl.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = gl.q.x;
                if (i3 != i4 || layoutParams.height != i2 || this.B0 != this.C0) {
                    layoutParams.width = i4;
                    layoutParams.height = i2;
                    this.S.setLayoutParams(layoutParams);
                    this.W = layoutParams.height;
                    this.T.a();
                    this.e.requestLayout();
                    boolean z4 = this.B0;
                    if (z4 != this.C0) {
                        g0(z4 ? -gl.M(120.0f) : gl.M(120.0f));
                    }
                    this.B0 = this.C0;
                }
            }
            if (this.a0 == i && this.b0 == z) {
                return;
            }
            this.a0 = i;
            this.b0 = z;
            boolean z5 = this.Z;
            bk8 bk8Var = this.c0;
            if (bk8Var != null) {
                z2 = bk8Var.getEditField().isFocused() && this.T.c() && i > 0;
                this.Z = z2;
            } else {
                this.Z = false;
                z2 = false;
            }
            if (z2 && this.Q) {
                s0(0);
            }
            if (this.W != 0 && !(z3 = this.Z) && z3 != z5 && !this.Q) {
                this.W = 0;
                this.T.a();
                this.e.requestLayout();
            }
            if (this.Z && this.U) {
                this.U = false;
                gl.r(this.z0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.Mi));
        hashSet.add(Integer.valueOf(pqb.H6));
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String upperCase;
        nrb.h(pqb.d6, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i = pqb.G6;
        byte b = 1;
        nrb.l(aVar, 1, i, getResourceProvider());
        nrb.b(this.actionBar, i, getResourceProvider(), true);
        nrb.l(this.actionBar, 3, pqb.z8, getResourceProvider());
        byte b2 = 5;
        nrb.l(this.actionBar, 5, i, getResourceProvider());
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        kqb kqbVar = null;
        boolean z = this.e0;
        if (z) {
            this.actionBar.setTitle(sc6.M0(this.J ? 2131743751 : 2131743719, null));
        } else {
            a aVar2 = this.actionBar;
            if (this.O == 1) {
                aVar2.setTitle(sc6.M0(2131748010, null));
            } else {
                aVar2.setTitle(sc6.M0(2131748011, null));
            }
        }
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new qj8(this));
        r6 u = this.actionBar.u();
        if (z) {
            upperCase = sc6.M0(this.J ? 2131743752 : 2131743720, null);
        } else {
            upperCase = sc6.M0(2131751710, null).toUpperCase();
        }
        this.a = u.e(1, upperCase);
        this.b = new wj8(this, context);
        jy0 jy0Var = new jy0(this, context, (byte) 4);
        this.e = jy0Var;
        jy0Var.setDelegate(this);
        jy0 jy0Var2 = this.e;
        this.fragmentView = jy0Var2;
        nrb.h(pqb.a7, null, jy0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new frb(context, kqbVar, (byte) 10);
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.c.setItemAnimator(ic3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((ic3) this.c.getItemAnimator()).C = false;
        a66 a66Var = new a66(1, false);
        this.d = a66Var;
        this.c.setLayoutManager(a66Var);
        new mv5(new r10(this, b2)).h(this.c);
        frameLayout.addView(this.c, que.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new wh4(this, (byte) 20));
        this.c.setOnScrollListener(new cb8(this, b));
        kh5 kh5Var = new kh5(context, 4);
        this.h = kh5Var;
        kh5Var.setText(sc6.M0(2131746874, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, que.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.d0) {
            ep7.e().b(this, ep7.l4);
            qhb qhbVar = new qhb(context, this.currentAccount, null, this.resourceProvider);
            this.R = qhbVar;
            qhbVar.E = true;
            qhbVar.F = true;
            qhbVar.setHorizontalPadding(gl.M(24.0f));
            frameLayout.addView(this.R, que.e(-2, ep7.p2, 51));
        }
        this.T = new sy5(this.e, false, null);
        i0();
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l4) {
            x24 x24Var = this.S;
            if (x24Var != null) {
                x24Var.Q.k1();
            }
            bk8 bk8Var = this.c0;
            if (bk8Var != null) {
                int currentTextColor = bk8Var.getEditField().getCurrentTextColor();
                this.c0.getEditField().setTextColor(-1);
                this.c0.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void f0() {
        int i;
        qhb qhbVar = this.R;
        if (qhbVar != null) {
            qhbVar.setDelegate(null);
            this.R.f();
        }
        int i2 = this.E;
        this.x[i2] = false;
        int i3 = i2 + 1;
        this.E = i3;
        if (this.r != null) {
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                int[] iArr2 = this.r;
                if (i4 < iArr2.length) {
                    i = iArr2[i4];
                } else {
                    i = this.s + 1;
                    this.s = i;
                }
                iArr[i4] = i;
            }
            this.r = iArr;
        }
        if (this.E == this.w.length) {
            this.b.s(this.p0);
        }
        this.b.i(this.p0);
        t0();
        this.g0 = false;
        this.h0 = (this.o0 + this.E) - 1;
        this.b.g(this.q0);
    }

    public final void g0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new sm1(this, f, (byte) 6));
        ofFloat.addListener(new rj8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(gb.w);
        ofFloat.start();
    }

    public final boolean h0(boolean z) {
        TLRPC.MessageMedia messageMedia = this.A0;
        boolean z2 = messageMedia instanceof TLRPC.TL_messageMediaToDo;
        CharSequence[] charSequenceArr = this.w;
        boolean z3 = false;
        if (z2) {
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) messageMedia).todo;
            int i = 0;
            for (int i2 = 0; i2 < Math.min(this.E, charSequenceArr.length); i2++) {
                if (!TextUtils.isEmpty(charSequenceArr[i2])) {
                    i++;
                }
            }
            boolean z4 = (this.J || TextUtils.equals(todoList.title.text, g72.X(this.F))) && i == todoList.list.size();
            if (z4) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (!TextUtils.equals(charSequenceArr[i3].toString(), todoList.list.get(i3).title.text)) {
                        break;
                    }
                }
            }
            z3 = z4;
        } else {
            boolean isEmpty = TextUtils.isEmpty(g72.X(this.F));
            if (isEmpty) {
                for (int i4 = 0; i4 < this.E && (isEmpty = TextUtils.isEmpty(g72.X(charSequenceArr[i4]))); i4++) {
                }
            }
            z3 = isEmpty;
        }
        if (z && !z3) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.e0;
            String M0 = sc6.M0(z5 ? 2131752540 : 2131752546, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(z5 ? 2131752541 : 2131752547, null);
            alertDialog$Builder.j(sc6.M0(2131747299, null), new t08((Object) this, (byte) 10));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            showDialog(hdVar);
        }
        return z3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return this.h0 < 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i0() {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2 = this.M;
        CharSequence[] charSequenceArr = this.w;
        if (z2) {
            int i4 = 0;
            i = 0;
            while (true) {
                boolean[] zArr = this.x;
                if (i4 >= zArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(g72.X(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        boolean z3 = this.e0;
        if (z3) {
            i2 = getMessagesController().l4.P2.f();
            i3 = getMessagesController().l4.Q2.f();
        } else {
            i2 = ep7.d4;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(g72.X(this.G)) || this.G.length() <= 200) && !TextUtils.isEmpty(g72.X(this.F)) && this.F.length() <= i2) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(g72.X(charSequenceArr[i5]))) {
                    if (charSequenceArr[i5].length() > i3) {
                        i6 = 0;
                        break;
                    }
                    i6++;
                }
                i5++;
            }
            if (i6 >= (z3 ? 1 : 2) && (!this.M || i >= 1)) {
                z = true;
                this.a.setEnabled((this.M && i == 0) || z);
                this.a.setAlpha(z ? 1.0f : 0.5f);
            }
        }
        z = false;
        if (this.M) {
            this.a.setEnabled((this.M && i == 0) || z);
            this.a.setAlpha(z ? 1.0f : 0.5f);
        }
        this.a.setEnabled((this.M && i == 0) || z);
        this.a.setAlpha(z ? 1.0f : 0.5f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = pqb.w0(null, pqb.d6, false);
            if (this.actionBar.z()) {
                w0 = pqb.w0(null, pqb.w8, false);
            }
            if (en2.h(w0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    public final void j0() {
        if (this.C0) {
            this.S.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
            layoutParams.height -= gl.M(120.0f);
            this.S.setLayoutParams(layoutParams);
            this.W = layoutParams.height;
            this.B0 = this.C0;
            this.C0 = false;
            g0(-gl.M(120.0f));
        }
    }

    public final void k0(boolean z) {
        if (this.d0) {
            byte b = 1;
            if (this.Q) {
                x24 x24Var = this.S;
                x24Var.Q.F0();
                x24Var.J.scrollTo(0, 0);
                x24Var.D(1);
                x24Var.R.g1(0, 0);
                this.S.r(false);
                if (z) {
                    this.S.z();
                }
                this.C0 = false;
                s0(0);
            }
            if (z) {
                x24 x24Var2 = this.S;
                if (x24Var2 == null || x24Var2.getVisibility() != 0) {
                    l0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.S.getMeasuredHeight());
                ofFloat.addUpdateListener(new pj8(this, b));
                ofFloat.addListener(new rj8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(gb.w);
                ofFloat.start();
            }
        }
    }

    public final void l0() {
        x24 x24Var;
        lz1 emojiButton;
        if (!this.Q && (x24Var = this.S) != null && x24Var.getVisibility() != 8) {
            bk8 bk8Var = this.c0;
            if (bk8Var != null && (emojiButton = bk8Var.getEmojiButton()) != null) {
                emojiButton.j(jz1.e, false);
            }
            this.S.setVisibility(8);
        }
        int i = this.W;
        this.W = 0;
        if (i != 0) {
            this.T.a();
        }
    }

    public final void m0(bk8 bk8Var, boolean z) {
        if (this.d0 && z) {
            if (this.c0 == bk8Var && this.Q && this.C0) {
                j0();
                this.Q = false;
            }
            bk8 bk8Var2 = this.c0;
            this.c0 = bk8Var;
            bk8Var.setEmojiButtonVisibility(true);
            lz1 emojiButton = bk8Var.getEmojiButton();
            jz1 jz1Var = jz1.e;
            emojiButton.j(jz1Var, false);
            frb frbVar = this.c;
            View G = frbVar.G(bk8Var);
            na9 U = G == null ? null : frbVar.U(G);
            qhb qhbVar = this.R;
            if (qhbVar != null) {
                qhbVar.f();
                qhb qhbVar2 = this.R;
                if (qhbVar2 != null && U != null) {
                    View view = U.a;
                    if ((view instanceof bk8) && qhbVar2.getDelegate() != view) {
                        this.R.setDelegate((bk8) view);
                    }
                }
            }
            if (bk8Var2 == null || bk8Var2 == bk8Var) {
                return;
            }
            if (this.Q) {
                j0();
                k0(false);
                o0();
            }
            bk8Var2.setEmojiButtonVisibility(false);
            bk8Var2.getEmojiButton().j(jz1Var, false);
        }
    }

    public final void n0(bk8 bk8Var) {
        this.c0 = bk8Var;
        if (!this.Q) {
            s0(1);
        } else {
            j0();
            o0();
        }
    }

    public final void o0() {
        this.T.e = true;
        EditTextBoldCursor editField = this.c0.getEditField();
        editField.requestFocus();
        gl.F3(editField);
        s0(gl.D ? 0 : 2);
        if (gl.D || this.Z || gl.E || gl.P1()) {
            return;
        }
        this.U = true;
        uj7 uj7Var = this.z0;
        gl.r(uj7Var);
        gl.e3(uj7Var, 100L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.Q) {
            return h0(z);
        }
        if (!z) {
            return false;
        }
        k0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        if (!this.g0 || this.h0 < 0) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.c.getChildCount()) {
                view = null;
                break;
            }
            view = this.c.getChildAt(i);
            this.c.getClass();
            if (RecyclerView.S(view) == this.h0) {
                break;
            } else {
                i++;
            }
        }
        if (view instanceof bk8) {
            gl.e3(new l(((bk8) view).getTextView(), (byte) 5), 300L);
            this.h0 = -1;
        }
        this.g0 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        t0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.V = true;
        if (this.d0) {
            ep7.e().n(this, ep7.l4);
            x24 x24Var = this.S;
            if (x24Var != null) {
                this.e.removeView(x24Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.d0) {
            k0(false);
            qhb qhbVar = this.R;
            if (qhbVar != null) {
                qhbVar.f();
            }
            bk8 bk8Var = this.c0;
            if (bk8Var != null) {
                bk8Var.setEmojiButtonVisibility(false);
                this.c0.getTextView().clearFocus();
                gl.u1(this.c0.getEditField());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        wj8 wj8Var = this.b;
        if (wj8Var != null) {
            wj8Var.f();
        }
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int i;
        py pyVar;
        super.onThemeColorsChanged();
        try {
            frb frbVar = this.c;
            if (frbVar != null) {
                for (int i2 = 0; i2 < frbVar.getChildCount(); i2++) {
                    View childAt = frbVar.getChildAt(i2);
                    na9 U = frbVar.U(childAt);
                    if (U != null && (((i = U.f) == 4 || i == 5) && (childAt instanceof bk8) && (pyVar = ((bk8) childAt).d) != null)) {
                        pyVar.setTextColor(pqb.p1(pyVar.isEnabled() ? 1.0f : 0.6f, getThemedColor(pqb.G6)));
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p0(TLRPC.MessageMedia messageMedia, boolean z) {
        q0(messageMedia, z, -1);
    }

    public final void q0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        TLRPC.TodoList todoList;
        this.A0 = messageMedia;
        this.J = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(gl.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.F = spannableStringBuilder;
            CharSequence m = yv3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.F = m;
            Spannable A5 = y57.A5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.F = A5;
            y57.b(A5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
            int size = tL_messageMediaToDo.todo.list.size();
            this.E = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i3 = 0;
            while (true) {
                i2 = this.E;
                todoList = tL_messageMediaToDo.todo;
                if (i3 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = todoList.list.get(i3).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i3] = spannableStringBuilder2;
                CharSequence m2 = yv3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i3] = m2;
                Spannable A52 = y57.A5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i3] = A52;
                y57.b(A52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i3] = tL_messageMediaToDo.todo.list.get(i3).id;
                this.s = Math.max(this.s, this.r[i3]);
                i3++;
            }
            this.K = todoList.others_can_complete;
            this.I = todoList.others_can_append;
            if (this.J) {
                this.E = i2 + 1;
                t0();
                this.g0 = true;
                this.h0 = this.o0 + (i < 0 ? this.E - 1 : i);
            }
        }
    }

    public final void r0(int i, View view) {
        int length;
        int i2;
        if (view instanceof bk8) {
            bk8 bk8Var = (bk8) view;
            int i3 = this.j0;
            boolean z = this.e0;
            if (i == i3) {
                i2 = z ? getMessagesController().l4.P2.f() : ep7.d4;
                CharSequence charSequence = this.F;
                length = i2 - (charSequence != null ? charSequence.length() : 0);
            } else if (i == this.k0) {
                Editable editable = this.G;
                int length2 = editable != null ? editable.length() : 0;
                i2 = ep7.d3;
                length = 200 - length2;
            } else {
                int i4 = this.o0;
                if (i < i4 || i >= this.E + i4) {
                    return;
                }
                int i5 = i - i4;
                int f = z ? getMessagesController().l4.Q2.f() : 100;
                CharSequence charSequence2 = this.w[i5];
                length = f - (charSequence2 != null ? charSequence2.length() : 0);
                i2 = f;
            }
            float f2 = i2;
            if (length > f2 - (0.7f * f2)) {
                bk8Var.setText2("");
                return;
            }
            bk8Var.setText2(String.format("%d", Integer.valueOf(length)));
            qoa textView2 = bk8Var.getTextView2();
            int i6 = length < 0 ? pqb.p7 : pqb.A6;
            nrb.W(textView2, i6, null);
            textView2.setTag(Integer.valueOf(i6));
        }
    }

    public final void s0(int i) {
        bk8 bk8Var;
        if (this.d0) {
            byte b = 0;
            byte b2 = 1;
            if (i != 1) {
                lz1 emojiButton = this.c0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(jz1.e, true);
                }
                x24 x24Var = this.S;
                if (x24Var != null) {
                    this.Q = false;
                    this.C0 = false;
                    if (gl.D || gl.E) {
                        x24Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.W = 0;
                }
                this.T.a();
                this.e.requestLayout();
                return;
            }
            x24 x24Var2 = this.S;
            boolean z = x24Var2 != null && x24Var2.getVisibility() == 0;
            x24 x24Var3 = this.S;
            if (x24Var3 != null && x24Var3.d1 != pdc.t0) {
                this.e.removeView(x24Var3);
                x24Var3 = null;
                this.S = null;
            }
            if (x24Var3 == null) {
                x24 x24Var4 = new x24(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                this.S = x24Var4;
                x24Var4.x2 = false;
                x24Var4.V0 = false;
                x24Var4.setVisibility(8);
                if (gl.P1()) {
                    this.S.setForseMultiwindowLayout(true);
                }
                this.S.setDelegate(new sj8(this));
                this.e.addView(this.S);
            }
            this.S.setVisibility(0);
            this.Q = true;
            x24 x24Var5 = this.S;
            if (this.X <= 0) {
                if (gl.P1()) {
                    this.X = gl.M(150.0f);
                } else {
                    this.X = ce7.d1().getInt("kbd_height", gl.M(200.0f));
                }
            }
            int i2 = this.Y;
            if (i2 <= 0) {
                if (gl.P1()) {
                    i2 = gl.M(150.0f);
                    this.Y = i2;
                } else {
                    i2 = ce7.d1().getInt("kbd_height_land3", gl.M(200.0f));
                    this.Y = i2;
                }
            }
            Point point = gl.q;
            if (point.x <= point.y) {
                i2 = this.X;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x24Var5.getLayoutParams();
            layoutParams.height = i2;
            x24Var5.setLayoutParams(layoutParams);
            if (!gl.E && !gl.P1() && (bk8Var = this.c0) != null) {
                gl.u1(bk8Var.getEditField());
            }
            this.W = i2;
            this.T.a();
            this.e.requestLayout();
            lz1 emojiButton2 = this.c0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(jz1.d, true);
            }
            if (z || this.Z) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.W, 0.0f);
            ofFloat.addUpdateListener(new pj8(this, b));
            ofFloat.addListener(new rj8(this, b2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(gb.w);
            ofFloat.start();
        }
    }

    public final void t0() {
        this.i0 = -1;
        this.j0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.o0 = -1;
        this.p0 = -1;
        this.s0 = -1;
        this.t0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.u0 = -1;
        this.x0 = -1;
        this.r0 = -1;
        int i = 0;
        this.y0 = 0;
        boolean z = this.e0;
        if (!z || !this.J) {
            this.i0 = 0;
            this.j0 = 1;
            this.m0 = 2;
            this.y0 = 4;
            this.n0 = 3;
            i = 4;
        }
        int i2 = this.E;
        if (i2 != 0) {
            this.o0 = i;
            i += i2;
            this.y0 = i;
        }
        if (i2 != this.w.length) {
            int i3 = i + 1;
            this.y0 = i3;
            this.p0 = i;
            i = i3;
        }
        int i4 = i + 1;
        this.y0 = i4;
        this.q0 = i;
        if (z && this.J) {
            return;
        }
        int i5 = i + 2;
        this.y0 = i5;
        this.r0 = i4;
        if (z) {
            int i6 = i + 3;
            this.y0 = i6;
            this.w0 = i5;
            if (this.K) {
                this.y0 = i + 4;
                this.v0 = i6;
                return;
            }
            return;
        }
        TLRPC.Chat chat = this.f.e;
        if (!fd2.T(chat) || chat.megagroup) {
            int i7 = this.y0;
            this.y0 = i7 + 1;
            this.s0 = i7;
        }
        byte b = this.O;
        if (b != 1) {
            int i8 = this.y0;
            this.y0 = i8 + 1;
            this.t0 = i8;
        }
        if (b == 0) {
            int i9 = this.y0;
            this.y0 = i9 + 1;
            this.u0 = i9;
        }
        int i10 = this.y0;
        int i11 = i10 + 1;
        this.y0 = i11;
        this.x0 = i10;
        if (this.M) {
            this.k0 = i11;
            this.y0 = i10 + 3;
            this.l0 = i10 + 2;
        }
    }
}
