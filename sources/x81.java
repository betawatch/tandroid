// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x81 extends e implements jr7 {
    public long E;
    public boolean F;
    public boolean G;
    public boolean H;
    public qd0 I;
    public int J;
    public int K;
    public int L;
    public ir M;
    public qu8 N;
    public ov1 O;
    public lj5 P;
    public int Q;
    public int R;
    public ValueAnimator S;
    public final SparseArray T;
    public boolean U;
    public int V;
    public int W;
    public int X;
    public final byte Y;
    public boolean Z;
    public l81 a;
    public final int a0;
    public eu b;
    public final int b0;
    public b86 c;
    public o81 c0;
    public final TextPaint d;
    public int d0;
    public final TextPaint e;
    public boolean e0;
    public final TextPaint f;
    public int f0;
    public wab g0;
    public TextView h;
    public red h0;
    public int i0;
    public ng0 j0;
    public m81 k0;
    public View l0;
    private Path m0;
    public TextView n;
    public final lua n0;
    public int o0;
    public boolean p0;
    public int q0;
    public final Paint r;
    public int r0;
    public final Paint s;
    public int s0;
    public sb w;
    public final Paint x;
    public long y;

    /* JADX WARN: Multi-variable type inference failed */
    public x81(int i, int i2, Bundle bundle) {
        super(bundle);
        this.d = new TextPaint(1);
        this.e = new TextPaint(1);
        this.f = new TextPaint(1);
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.x = new Paint(1);
        this.T = new SparseArray();
        this.V = 0;
        this.m0 = new Path();
        this.n0 = new lua();
        this.Y = i;
        if (i2 != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(i2 * 1000);
            this.a0 = calendar.get(1);
            this.b0 = calendar.get(2);
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(gl.M(2.0f));
    }

    public final void A0(u81 u81Var, boolean z) {
        int i;
        int i2;
        if (this.Q == 0 || this.R == 0) {
            SparseArray sparseArray = u81Var.x;
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                u81Var.a(sparseArray.keyAt(i3), 0, 0, false, z);
            }
            return;
        }
        if (u81Var.n != null) {
            if (!z) {
                SparseArray sparseArray2 = u81Var.x;
                for (int i4 = 0; i4 < sparseArray2.size(); i4++) {
                    u81Var.a(sparseArray2.keyAt(i4), 0, 0, false, false);
                }
            }
            int i5 = u81Var.e;
            int i6 = -1;
            int i7 = -1;
            int i8 = 0;
            for (int i9 = 0; i9 < u81Var.d; i9++) {
                v81 v81Var = (v81) u81Var.n.get(i9, null);
                if (v81Var != null && (i2 = v81Var.h) >= this.Q && i2 <= this.R) {
                    if (i6 == -1) {
                        i6 = i5;
                    }
                    i7 = i5;
                }
                i5++;
                if (i5 >= 7) {
                    if (i6 == -1 || i7 == -1) {
                        i = i8;
                        u81Var.a(i, 0, 0, false, z);
                    } else {
                        i = i8;
                        u81Var.a(i, i6, i7, true, z);
                    }
                    i8 = i + 1;
                    i6 = -1;
                    i7 = -1;
                    i5 = 0;
                }
            }
            int i10 = i8;
            if (i6 == -1 || i7 == -1) {
                u81Var.a(i10, 0, 0, false, z);
            } else {
                u81Var.a(i10, i6, i7, true, z);
            }
        }
    }

    public final void B0() {
        String M0;
        lj5 lj5Var;
        if (!this.e0) {
            this.simpleActionBar.setTitle(ve6.M0(2131752615, null));
            this.I.c(true, 0.0f);
            return;
        }
        int i = this.Q;
        int i2 = this.R;
        int abs = (i == i2 && i == 0) ? 0 : (Math.abs(i - i2) / 86400) + 1;
        boolean z = this.p0;
        int i3 = this.o0;
        if (abs == i3 && z == this.H) {
            return;
        }
        boolean z2 = i3 > abs;
        this.o0 = abs;
        boolean z3 = this.H;
        this.p0 = z3;
        if (abs > 0) {
            M0 = ve6.G(abs, "Days", new Object[0]);
            this.I.c(true, 1.0f);
        } else if (z3) {
            M0 = ve6.M0(2131745380, null);
            this.I.c(true, 1.0f);
        } else {
            M0 = ve6.M0(2131752615, null);
            this.I.c(true, 0.0f);
        }
        String str = M0;
        if (abs > 1) {
            this.n.setText(ve6.a0("ClearHistoryForTheseDays", null, 2131752044, new Object[0]));
        } else if (abs > 0 || this.H) {
            this.n.setText(ve6.a0("ClearHistoryForThisDay", null, 2131752043, new Object[0]));
        }
        this.c0.a((abs > 0 || this.H) ? this.n : this.h, true);
        kqa kqaVar = this.simpleActionBar;
        kqaVar.getClass();
        q53 q53Var = q53.h;
        if (kqaVar.O()) {
            kqaVar.c.e(str, z2, 150L, q53Var);
        } else {
            kqaVar.setTitle(str);
        }
        if ((!this.H || abs > 0) && (lj5Var = this.P) != null) {
            lj5Var.f(true);
        }
        if (abs > 0 || this.H) {
            if (this.n.getVisibility() == 8) {
                this.n.setAlpha(0.0f);
                this.n.setTranslationY(-gl.M(20.0f));
            }
            this.n.setVisibility(0);
            this.h.animate().setListener(null).cancel();
            this.n.animate().setListener(null).cancel();
            this.h.animate().alpha(0.0f).translationY(gl.M(20.0f)).setDuration(150L).setListener(new fh4(this.h)).start();
            this.n.animate().alpha(abs == 0 ? 0.5f : 1.0f).translationY(0.0f).start();
            this.h.setEnabled(false);
            this.n.setEnabled(true);
            return;
        }
        if (this.h.getVisibility() == 8) {
            this.h.setAlpha(0.0f);
            this.h.setTranslationY(gl.M(20.0f));
        }
        this.h.setVisibility(0);
        this.h.animate().setListener(null).cancel();
        this.n.animate().setListener(null).cancel();
        this.h.animate().alpha(1.0f).translationY(0.0f).start();
        this.n.animate().alpha(0.0f).translationY(-gl.M(20.0f)).setDuration(150L).setListener(new fh4(this.n)).start();
        this.h.setEnabled(true);
        this.n.setEnabled(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float M = gl.M(16.0f);
        TextPaint textPaint = this.d;
        textPaint.setTextSize(M);
        Paint.Align align = Paint.Align.CENTER;
        textPaint.setTextAlign(align);
        float M2 = gl.M(11.0f);
        TextPaint textPaint2 = this.f;
        textPaint2.setTextSize(M2);
        textPaint2.setTextAlign(align);
        textPaint2.setTypeface(gl.o());
        float M3 = gl.M(16.0f);
        TextPaint textPaint3 = this.e;
        textPaint3.setTextSize(M3);
        textPaint3.setTypeface(gl.o());
        textPaint3.setTextAlign(align);
        l81 l81Var = new l81(this, context);
        this.a = l81Var;
        l81Var.setBackgroundColor(getThemedColor(ctb.a7));
        this.a.addView(this.simpleActionBar);
        this.simpleActionBar.setTitle(ve6.M0(2131752615, null));
        eu euVar = new eu((byte) 4, context, (Object) this);
        this.b = euVar;
        b86 b86Var = new b86();
        this.c = b86Var;
        euVar.setLayoutManager(b86Var);
        final byte b = 1;
        this.c.j1(true);
        eu euVar2 = this.b;
        ir irVar = new ir(this, (byte) 2);
        this.M = irVar;
        euVar2.setAdapter(irVar);
        this.b.j(new y(this, (byte) 12));
        final byte b2 = 0;
        boolean z = this.f0 == 0 && this.e0;
        this.a.addView(this.b, uxe.d(-1, -1.0f, 0, 0.0f, 36.0f, 0.0f, z ? 48.0f : 0.0f));
        m81 m81Var = new m81(this, context, new String[]{ve6.M0(2131752613, null), ve6.M0(2131752609, null), ve6.M0(2131752608, null), ve6.M0(2131752610, null), ve6.M0(2131752614, null), ve6.M0(2131752612, null), ve6.M0(2131752611, null)}, b2);
        this.k0 = m81Var;
        m81Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        m81 m81Var2 = this.k0;
        ul0 c = getBaseSimpleGlass().c.c(this.k0, null, false);
        c.q(hzd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        m81Var2.setBackground(c);
        this.k0.setTranslationY(pg0.h(0) - gl.M(9.66f));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 15));
        this.fragmentView = this.a;
        Calendar calendar = Calendar.getInstance();
        this.J = calendar.get(1);
        int i = calendar.get(2);
        this.K = i;
        int i2 = this.a0;
        if (i2 != 0) {
            int h = pp1.h(this.J, i2, 12, i) - this.b0;
            this.L = h + 1;
            this.c.g1(h, gl.M(120.0f));
        }
        if (this.L < 3) {
            this.L = 3;
        }
        qd0 qd0Var = new qd0(false);
        this.I = qd0Var;
        this.simpleActionBar.setBackButtonDrawable(qd0Var);
        this.I.c(false, 0.0f);
        w0();
        y0();
        textPaint3.setColor(-1);
        if (z) {
            this.c0 = new o81(this, context);
            TextView textView = new TextView(context);
            this.h = textView;
            textView.setGravity(17);
            this.h.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
            this.h.setSingleLine();
            this.h.setTextSize(1, 15.0f);
            this.h.setTypeface(gl.o());
            this.h.setOnClickListener(new View.OnClickListener(this) { // from class: k81
                public final /* synthetic */ x81 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (b2) {
                        case 0:
                            x81 x81Var = this.b;
                            x81Var.H = true;
                            x81Var.B0();
                            break;
                        default:
                            x81 x81Var2 = this.b;
                            int i3 = x81Var2.o0;
                            if (i3 != 0) {
                                ij.q(x81Var2, i3, x81Var2.getMessagesController().X1(Long.valueOf(x81Var2.y)), null, false, new tr9(x81Var2, (byte) 13), null);
                                break;
                            } else {
                                if (x81Var2.P == null) {
                                    lj5 lj5Var = new lj5(x81Var2.a.getContext(), 3);
                                    lj5Var.q(true);
                                    lj5Var.h = gl.M(310.0f);
                                    lj5Var.d = 2300L;
                                    lj5Var.U = true;
                                    lj5Var.e = true;
                                    lj5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                                    lj5Var.v0 = -gl.M(10.0f);
                                    x81Var2.P = lj5Var;
                                    lj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                                    x81Var2.P.l(x81Var2.getBaseSimpleGlass().c);
                                    x81Var2.a.addView(x81Var2.P, uxe.e(-1, nr7.f2, 55));
                                    x81Var2.P.u(ve6.M0(2131745379, null));
                                }
                                x81Var2.P.y(x81Var2.c0, true);
                                break;
                            }
                    }
                }
            });
            this.h.setText(ve6.M0(2131745380, null));
            this.c0.addView(this.h, uxe.e(-2, 38, 17));
            TextView textView2 = new TextView(context);
            this.n = textView2;
            textView2.setGravity(17);
            this.n.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
            this.n.setSingleLine();
            this.n.setTextSize(1, 15.0f);
            this.n.setTypeface(gl.o());
            this.n.setOnClickListener(new View.OnClickListener(this) { // from class: k81
                public final /* synthetic */ x81 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (b) {
                        case 0:
                            x81 x81Var = this.b;
                            x81Var.H = true;
                            x81Var.B0();
                            break;
                        default:
                            x81 x81Var2 = this.b;
                            int i3 = x81Var2.o0;
                            if (i3 != 0) {
                                ij.q(x81Var2, i3, x81Var2.getMessagesController().X1(Long.valueOf(x81Var2.y)), null, false, new tr9(x81Var2, (byte) 13), null);
                                break;
                            } else {
                                if (x81Var2.P == null) {
                                    lj5 lj5Var = new lj5(x81Var2.a.getContext(), 3);
                                    lj5Var.q(true);
                                    lj5Var.h = gl.M(310.0f);
                                    lj5Var.d = 2300L;
                                    lj5Var.U = true;
                                    lj5Var.e = true;
                                    lj5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                                    lj5Var.v0 = -gl.M(10.0f);
                                    x81Var2.P = lj5Var;
                                    lj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                                    x81Var2.P.l(x81Var2.getBaseSimpleGlass().c);
                                    x81Var2.a.addView(x81Var2.P, uxe.e(-1, nr7.f2, 55));
                                    x81Var2.P.u(ve6.M0(2131745379, null));
                                }
                                x81Var2.P.y(x81Var2.c0, true);
                                break;
                            }
                    }
                }
            });
            this.n.setVisibility(8);
            this.c0.addView(this.n, uxe.e(-2, 38, 17));
            this.a.addView(this.c0, uxe.e(-1, 50, 80));
            this.c0.a(this.h, false);
            int M4 = gl.M(19.0f);
            TextView textView3 = this.h;
            int i3 = ctb.sf;
            aub.R(textView3, ctb.Y(yn2.o(ctb.w0(null, i3, false), 51), M4, M4), null, aub.g(i3, 51), null);
            TextView textView4 = this.n;
            int i4 = ctb.q7;
            aub.R(textView4, ctb.Y(yn2.o(ctb.w0(null, i4, false), 51), M4, M4), null, aub.g(i4, 51), null);
            aub.X(this.h, i3, null);
            aub.X(this.n, i4, null);
        }
        View view = new View(context);
        this.l0 = view;
        this.a.addView(view, uxe.e(-1, 0, 48));
        this.l0.getLayoutParams().height = gl.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.addView(this.k0, uxe.d(-1, 56.0f, 0, -4.0f, 0.0f, -4.0f, 0.0f));
        return this.fragmentView;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.A5 && this.g0 == ((wab) objArr[0])) {
            z0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        int i = ctb.a;
        int i2 = ctb.a;
        int i3 = ctb.a;
        return super.getThemeDescriptions();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return yn2.h(ctb.w0(null, ctb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.H) {
            return super.onBackPressed(z);
        }
        if (z) {
            this.H = false;
            this.R = 0;
            this.Q = 0;
            B0();
            s0();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.y = getArguments().getLong("dialog_id");
        this.E = getArguments().getLong("topic_id");
        int i = getArguments().getInt(TeXSymbolParser.TYPE_ATTR);
        this.f0 = i;
        if (i == 2) {
            this.g0 = fg7.s1(this.currentAccount).O1().z(0, -1, this.y, true);
        } else if (i == 3) {
            this.g0 = fg7.s1(this.currentAccount).O1().z(1, -1, this.y, true);
        }
        wab wabVar = this.g0;
        if (wabVar != null) {
            this.h0 = new red(this);
        }
        if (this.y >= 0) {
            this.e0 = true;
        } else {
            this.e0 = false;
        }
        if (wabVar != null) {
            nr7.f(this.currentAccount).b(this, nr7.A5);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.g0 != null) {
            nr7.f(this.currentAccount).n(this, nr7.A5);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0.getLayoutParams().height = gl.M(44.0f) + a.getCurrentActionBarHeight() + i2;
        this.k0.setTranslationY(pg0.h(i2) - gl.M(9.66f));
        u0(i2, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        if (this.actionBar == null || this.I == null || this.d == null || this.f == null || this.e == null) {
            return;
        }
        int w0 = ctb.w0(null, ctb.d6, false);
        int w02 = ctb.w0(null, ctb.G6, false);
        int w03 = ctb.w0(null, ctb.i6, false);
        if (w0 == this.q0 && w02 == this.r0 && w03 == this.s0) {
            return;
        }
        this.q0 = w0;
        this.r0 = w02;
        this.s0 = w03;
        y0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        sb sbVar;
        if (z && (sbVar = this.w) != null && sbVar.getVisibility() == 0) {
            this.w.setVisibility(8);
            this.w.setBackground(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        sb sbVar = this.w;
        if (sbVar == null || sbVar.getVisibility() != 0) {
            return;
        }
        sb sbVar2 = this.w;
        if (z) {
            sbVar2.setAlpha(1.0f - f);
        } else {
            sbVar2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.Z = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        this.l0.setBackground(this.simpleActionBar.getBackground());
        this.simpleActionBar.setBackground(null);
        lt5 lt5Var = this.mSystemInsets;
        u0(lt5Var.b, lt5Var.d);
    }

    public final void s0() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(q53.f);
        duration.addUpdateListener(new g0(this, (byte) 24));
        duration.addListener(new n81((Object) this, (byte) 0));
        duration.start();
        this.S = duration;
        for (int i = 0; i < this.b.getChildCount(); i++) {
            A0((u81) this.b.getChildAt(i), true);
        }
        for (int i2 = 0; i2 < this.b.getCachedChildCount(); i2++) {
            u81 u81Var = (u81) this.b.Q(i2);
            A0(u81Var, false);
            int i3 = this.Q;
            int i4 = this.R;
            int i5 = u81.E;
            u81Var.c(i3, i4);
            u81Var.b(1.0f);
        }
        for (int i6 = 0; i6 < this.b.getHiddenChildCount(); i6++) {
            u81 u81Var2 = (u81) this.b.X(i6);
            A0(u81Var2, false);
            int i7 = this.Q;
            int i8 = this.R;
            int i9 = u81.E;
            u81Var2.c(i7, i8);
            u81Var2.b(1.0f);
        }
        for (int i10 = 0; i10 < this.b.getAttachedScrapChildCount(); i10++) {
            u81 u81Var3 = (u81) this.b.P(i10);
            A0(u81Var3, false);
            int i11 = this.Q;
            int i12 = this.R;
            int i13 = u81.E;
            u81Var3.c(i11, i12);
            u81Var3.b(1.0f);
        }
    }

    public final void t0() {
        if (this.F || this.U) {
            return;
        }
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            View childAt = this.b.getChildAt(i2);
            if (childAt instanceof u81) {
                u81 u81Var = (u81) childAt;
                int i3 = (u81Var.b * 100) + u81Var.c;
                if (i3 < i) {
                    i = i3;
                }
            }
        }
        int i4 = this.X;
        if ((i4 % 100) + ((i4 / 100) * 12) + 3 >= (i % 100) + ((i / 100) * 12)) {
            w0();
        }
    }

    public final void u0(int i, int i2) {
        pg0.i(this.b, i, i2, gl.M(42.0f) + a.getCurrentActionBarHeight(), this.c0 != null ? gl.M(50.0f) : 0);
        o81 o81Var = this.c0;
        if (o81Var != null) {
            o81Var.setTranslationY((-i2) - gl.M(6.0f));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final /* synthetic */ void v0(TLRPC.TL_error tL_error, TLObject tLObject, Calendar calendar) {
        SparseArray sparseArray;
        long j;
        long j2;
        if (tL_error == null) {
            TLRPC.TL_messages_searchResultsCalendar tL_messages_searchResultsCalendar = (TLRPC.TL_messages_searchResultsCalendar) tLObject;
            int i = 0;
            while (true) {
                int size = tL_messages_searchResultsCalendar.periods.size();
                sparseArray = this.T;
                j = 1000;
                if (i >= size) {
                    break;
                }
                calendar.setTimeInMillis(tL_messages_searchResultsCalendar.periods.get(i).date * 1000);
                int i2 = calendar.get(2) + (calendar.get(1) * 100);
                SparseArray sparseArray2 = (SparseArray) sparseArray.get(i2);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    sparseArray.put(i2, sparseArray2);
                }
                v81 v81Var = new v81();
                v81Var.a = new a87(this.currentAccount, tL_messages_searchResultsCalendar.messages.get(i), false, false);
                v81Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i3 = this.V + tL_messages_searchResultsCalendar.periods.get(i).count;
                this.V = i3;
                v81Var.c = i3;
                int i4 = calendar.get(5) - 1;
                if (sparseArray2.get(i4, null) == null || !((v81) sparseArray2.get(i4, null)).g) {
                    sparseArray2.put(i4, v81Var);
                }
                int i5 = this.X;
                if (i2 < i5 || i5 == 0) {
                    this.X = i2;
                }
                i++;
            }
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            int i6 = tL_messages_searchResultsCalendar.min_date;
            this.d0 = i6;
            while (true) {
                calendar.setTimeInMillis(i6 * j);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                j2 = j;
                if (calendar.getTimeInMillis() / j > currentTimeMillis) {
                    break;
                }
                int i7 = calendar.get(2) + (calendar.get(1) * 100);
                SparseArray sparseArray3 = (SparseArray) sparseArray.get(i7);
                if (sparseArray3 == null) {
                    sparseArray3 = new SparseArray();
                    sparseArray.put(i7, sparseArray3);
                }
                int i8 = calendar.get(5) - 1;
                if (sparseArray3.get(i8, null) == null) {
                    v81 v81Var2 = new v81();
                    v81Var2.g = false;
                    v81Var2.h = (int) (calendar.getTimeInMillis() / j2);
                    sparseArray3.put(i8, v81Var2);
                }
                i6 += 86400;
                j = j2;
            }
            this.F = false;
            if (tL_messages_searchResultsCalendar.messages.isEmpty()) {
                this.U = true;
            } else {
                this.W = ((TLRPC.Message) m00.g(1, tL_messages_searchResultsCalendar.messages)).id;
                this.U = false;
                t0();
            }
            if (this.Z) {
                this.G = true;
            }
            this.b.invalidate();
            int timeInMillis = ((int) (((calendar.getTimeInMillis() / j2) - tL_messages_searchResultsCalendar.min_date) / 2629800)) + 1;
            this.M.l(0, this.L);
            int i9 = this.L;
            if (timeInMillis > i9) {
                this.M.p(i9 + 1, timeInMillis);
                this.L = timeInMillis;
            }
            if (this.U) {
                resumeDelayedFragmentAnimation();
            }
        }
    }

    public final void w0() {
        if (this.F || this.U) {
            return;
        }
        if (this.g0 != null) {
            z0();
            this.g0.p(100, false);
            this.F = this.g0.k();
            return;
        }
        this.F = true;
        TLRPC.TL_messages_getSearchResultsCalendar tL_messages_getSearchResultsCalendar = new TLRPC.TL_messages_getSearchResultsCalendar();
        byte b = this.Y;
        if (b == 1) {
            tL_messages_getSearchResultsCalendar.filter = new TLRPC.TL_inputMessagesFilterPhotos();
        } else if (b == 2) {
            tL_messages_getSearchResultsCalendar.filter = new TLRPC.TL_inputMessagesFilterVideo();
        } else {
            tL_messages_getSearchResultsCalendar.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
        }
        tL_messages_getSearchResultsCalendar.peer = getMessagesController().j1(this.y);
        if (this.E != 0 && this.y == getUserConfig().e()) {
            tL_messages_getSearchResultsCalendar.flags |= 4;
            tL_messages_getSearchResultsCalendar.saved_peer_id = getMessagesController().j1(this.E);
        }
        tL_messages_getSearchResultsCalendar.offset_id = this.W;
        Calendar calendar = Calendar.getInstance();
        this.b.setItemAnimator(null);
        getConnectionsManager().sendRequest(tL_messages_getSearchResultsCalendar, new pl(this, calendar, (byte) 9));
    }

    public final void x0() {
        if (this.w == null) {
            return;
        }
        int measuredWidth = (int) (this.parentLayout.getView().getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (this.parentLayout.getView().getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        this.parentLayout.getView().draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / nr7.J2));
        this.w.setBackground(new BitmapDrawable(createBitmap));
        this.w.setAlpha(0.0f);
        this.w.setVisibility(0);
    }

    public final void y0() {
        this.e.setColor(-1);
        int i = ctb.G6;
        this.d.setColor(ctb.w0(null, i, false));
        this.f.setColor(ctb.w0(null, i, false));
        this.I.a(ctb.w0(null, i, false));
    }

    public final void z0() {
        this.F = this.g0.k();
        Calendar calendar = Calendar.getInstance();
        SparseArray sparseArray = this.T;
        sparseArray.clear();
        this.d0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i = 0; i < this.g0.i.size(); i++) {
            a87 a87Var = (a87) this.g0.i.get(i);
            this.d0 = Math.min(this.d0, a87Var.k.date);
            calendar.setTimeInMillis(a87Var.k.date * 1000);
            int i2 = calendar.get(2) + (calendar.get(1) * 100);
            SparseArray sparseArray2 = (SparseArray) sparseArray.get(i2);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                sparseArray.put(i2, sparseArray2);
            }
            int i3 = calendar.get(5) - 1;
            v81 v81Var = (v81) sparseArray2.get(i3);
            if (v81Var == null) {
                v81Var = new v81();
                v81Var.b = new ArrayList();
            }
            v81Var.b.add(Integer.valueOf(a87Var.e1()));
            v81Var.a = a87Var;
            v81Var.h = (int) (calendar.getTimeInMillis() / 1000);
            sparseArray2.put(i3, v81Var);
            int i4 = this.X;
            if (i2 < i4 || i4 == 0) {
                this.X = i2;
            }
        }
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        for (int i5 = this.d0; i5 < currentTimeMillis; i5 += 86400) {
            calendar.setTimeInMillis(i5 * 1000);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i6 = calendar.get(2) + (calendar.get(1) * 100);
            SparseArray sparseArray3 = (SparseArray) sparseArray.get(i6);
            if (sparseArray3 == null) {
                sparseArray3 = new SparseArray();
                sparseArray.put(i6, sparseArray3);
            }
            int i7 = calendar.get(5) - 1;
            if (sparseArray3.get(i7, null) == null) {
                v81 v81Var2 = new v81();
                v81Var2.g = false;
                v81Var2.h = (int) (calendar.getTimeInMillis() / 1000);
                sparseArray3.put(i7, v81Var2);
            }
        }
        this.U = this.g0.r;
        if (this.Z) {
            this.G = true;
        }
        this.b.invalidate();
        int timeInMillis = ((int) (((calendar.getTimeInMillis() / 1000) - this.d0) / 2629800)) + 1;
        this.M.l(0, this.L);
        int i8 = this.L;
        if (timeInMillis > i8) {
            this.M.p(i8 + 1, timeInMillis);
            this.L = timeInMillis;
        }
        if (this.U) {
            resumeDelayedFragmentAnimation();
        }
    }
}
