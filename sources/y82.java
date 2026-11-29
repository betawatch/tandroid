// default package

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class y82 extends g22 implements kp7 {
    public static final int[] R = {1, 2, 16, 8, 256, 4, TLObject.FLAG_14, 32768};
    public boolean E;
    public int F;
    public vi9 G;
    public int H;
    public bw5 I;
    public int J;
    public boolean K;
    public int L;
    public boolean M;
    public int N;
    public boolean O;
    public r87 P;
    public final n82 Q;
    public final int n;
    public final hl9 r;
    public final ml9 s;
    public ds2 w;
    public t34 x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public y82(int i, o22 o22Var, wqb wqbVar, Context context) {
        super(o22Var, wqbVar, context);
        u82 u82Var = new u82(this);
        this.K = true;
        this.Q = new n82(this, (byte) 3);
        this.n = i;
        this.h = true;
        this.f = true;
        Object[] objArr = 0;
        hl9 hl9Var = new hl9(context, i, wqbVar, new nz6(this, wqbVar, false, (byte) 14));
        this.r = hl9Var;
        hl9Var.setAdaptiveLinkDialogs(false);
        hl9Var.setAllowTapAboveContent(false);
        addView(hl9Var, dve.e(-1, -1, op7.D1));
        addView(hl9Var.getOverlayView(), dve.e(-1, -1, op7.D1));
        hl9Var.D4();
        uj9 uj9Var = hl9Var.R3;
        if (uj9Var != null) {
            uj9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        ml9 ml9Var = new ml9(context, u82Var);
        this.s = ml9Var;
        ml9Var.setBackVisible(false);
        ml9Var.setTopGradientVisible(false);
        d0();
        addView(ml9Var, dve.e(-1, -1, op7.D1));
        c0();
        e0();
        Z(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new r82(this, objArr == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void W(Context context, final String str, final rfc rfcVar, wqb wqbVar) {
        my0 h = mk9.h(1, wqbVar, context, true);
        LinearLayout j = mk9.j(context, 1);
        final String[] strArr = {str == null ? "" : str};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        int L = hm.L(8.0f);
        int i = brb.G6;
        ShapeDrawable b0 = brb.b0(L, brb.p1(0.05f, brb.v0(i, wqbVar)));
        wrb K = asb.K(0.05f, i);
        imageView.setBackground(b0);
        asb.j(imageView, b0, K, null, wqbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, dve.t(-1, -2, 49, 12, 2, 12, 0));
        c61 i2 = yqb.i(24, wqbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        no0 no0Var = new no0((Object) strArr, (Object) horizontalScrollView, (Object) i2, (Object) zArr2, (Object) new c(strArr, (byte) 29), (Object) imageView, (Object) wqbVar, (Object) new int[]{6}, (byte) 2);
        final iv3 iv3Var = new iv3(context, nd6.M0(2131753969, null), true, false, -1, wqbVar);
        hv3 hv3Var = iv3Var.d;
        hv3Var.setImeOptions(6);
        hv3Var.setMaxLines(5);
        int L2 = hm.L(24.0f);
        int i3 = brb.d6;
        ShapeDrawable b02 = brb.b0(L2, brb.v0(i3, wqbVar));
        wrb M = asb.M(i3);
        iv3Var.setBackground(b02);
        asb.j(iv3Var, b02, M, null, wqbVar);
        iv3Var.setText(strArr[0]);
        hv3Var.addTextChangedListener(new qz(strArr, no0Var, false, (byte) 3));
        j.addView(iv3Var, dve.t(-1, -2, 55, 12, 8, 12, 0));
        i2.setText(nd6.M0(2131751287, null));
        j.addView(i2, dve.t(-1, 48, 55, 12, 12, 12, 12));
        no0Var.run();
        h.O = j;
        h.I0 = new DialogInterface.OnDismissListener() { // from class: k82
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                hv3 hv3Var2 = iv3.this.d;
                hv3Var2.clearFocus();
                hm.t1(hv3Var2);
                boolean[] zArr3 = zArr;
                if (zArr3[0] || zArr2[0]) {
                    return;
                }
                String[] strArr2 = strArr;
                if (TextUtils.equals(str, strArr2[0])) {
                    return;
                }
                zArr3[0] = true;
                rfcVar.a(strArr2[0]);
            }
        };
        h.show();
        int i4 = brb.a7;
        h.u0(i4);
        h.L(i4);
        i2.setOnClickListener(new ni(i2, zArr, rfcVar, strArr, h, (byte) 6));
        hm.d3(new l82(iv3Var, 0 == true ? 1 : 0), 200L);
    }

    private int getEmojiPanelHeight() {
        int Q = this.b.o3.Q();
        if (Q <= 0) {
            SharedPreferences e1 = ye7.e1();
            Point point = hm.q;
            Q = e1.getInt(point.x > point.y ? "kbd_height_land3" : "kbd_height", hm.L(200.0f));
        }
        if (Q <= 0) {
            Q = hm.L(200.0f);
        }
        return Q + hm.n;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    @Override // g22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int L;
        int i3;
        bw5 bw5Var;
        boolean z = this.M;
        o22 o22Var = this.b;
        boolean z2 = o22Var.o3.Q() > hm.L(20.0f);
        this.M = z2;
        if (!z2 && z && (bw5Var = this.I) != null) {
            bw5Var.u();
            this.I = null;
        }
        if (this.M || this.F > hm.L(20.0f)) {
            L = hm.L(52.0f);
            o22Var.r0 = false;
        } else {
            if (!hm.O1()) {
                Point point = hm.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    L = i3 - hm.L(52.0f);
                    if (L < 0) {
                        L = 0;
                    }
                    o22Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            L = i3 - hm.L(52.0f);
            if (L < 0) {
            }
            o22Var.r0 = true;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + hm.m + L;
        hl9 hl9Var = this.r;
        int w = mk9.w(110.0f, (this.M || this.F > 0) ? 0 : hm.n, (hl9Var.i3() || this.y || !o22Var.P2) ? 0 : hm.L(62.0f)) + this.F;
        if (hl9Var.getPaddingTop() != currentActionBarHeight || hl9Var.getPaddingBottom() != w) {
            this.O = true;
            hl9Var.s1(0, currentActionBarHeight, 0, w);
            this.O = false;
        }
        f0();
    }

    @Override // g22
    public final void H(g22 g22Var) {
        this.b.U2.setTitle("");
        this.r.g3.O(false);
        Z(false);
        post(new n82(this, (byte) 4));
    }

    @Override // g22
    public final void J() {
        this.r.A0(0);
    }

    @Override // g22
    public final boolean K(boolean z, int i, int i2, long j, boolean z2) {
        s67 s67Var;
        ov1 ov1Var;
        u7a u7aVar;
        long j2;
        s67 s67Var2;
        ns1 ns1Var;
        xz1 xz1Var;
        ns1 ns1Var2;
        int i3 = this.n;
        boolean E4 = ye7.t1(i3).E4();
        byte b = 0;
        hl9 hl9Var = this.r;
        if (!E4 && !aec.h(i3).p() && mm9.d(hl9Var.t3, hl9Var.u3)) {
            qj9.r0(this.a, getContext(), new p82(hl9Var, b), new n82(this, (byte) 2));
            return false;
        }
        if (hl9Var.i3() && !hl9Var.k3()) {
            if (hl9Var.K3()) {
                boolean E42 = ye7.t1(i3).E4();
                o22 o22Var = this.b;
                if (E42) {
                    ArrayList X2 = hl9Var.X2();
                    if (!X2.isEmpty()) {
                        ArrayList z22 = hl9Var.z2();
                        ArrayList w2 = hl9Var.w2();
                        ArrayList a = lm9.a(i3, X2);
                        e eVar = o22Var.Z1;
                        if (eVar instanceof zv1) {
                            zv1 zv1Var = (zv1) eVar;
                            s67 s67Var3 = zv1Var.F5;
                            s67 s67Var4 = zv1Var.m4;
                            ov1 ov1Var2 = zv1Var.D5;
                            long k7 = zv1Var.k7();
                            u7aVar = zv1Var.X6();
                            s67Var = s67Var4;
                            ov1Var = ov1Var2;
                            j2 = k7;
                            s67Var2 = s67Var3;
                        } else {
                            s67Var = null;
                            ov1Var = null;
                            u7aVar = null;
                            j2 = 0;
                            s67Var2 = null;
                        }
                        jaa.Q(k5.a(o22Var.G3), X2, z22, w2, a, o22Var.W0(), s67Var2, s67Var, ov1Var, z, i, i2, u7aVar, j, j2, 0L);
                        e eVar2 = o22Var.Z1;
                        if ((eVar2 instanceof zv1) && (ns1Var = ((zv1) eVar2).a0) != null && (xz1Var = ns1Var.O3) != null) {
                            xz1Var.w(null, z, i, i2, 0L);
                        }
                        o22Var.a(true);
                        return true;
                    }
                } else {
                    e eVar3 = o22Var.Z1;
                    if ((eVar3 instanceof zv1) && (ns1Var2 = ((zv1) eVar3).a0) != null) {
                        ns1Var2.F1(mm9.g(hl9Var.t3), z, i, i2);
                        o22Var.a(true);
                        return true;
                    }
                }
            } else {
                ml9 ml9Var = this.s;
                if (ml9Var != null) {
                    ml9Var.setSendEnabled(hl9Var.K3());
                    return false;
                }
            }
        }
        return false;
    }

    @Override // g22
    public final boolean M() {
        return !this.r.i3();
    }

    public final void O(bw5 bw5Var, ml0 ml0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, bw5 bw5Var2) {
        bw5Var.i(ml0Var != null && ml0Var.b.getClass() == pageBlock.getClass(), i, null, str, new bp1(this, ml0Var, pageBlock, bw5Var2, (byte) 7));
        bw5Var.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        bw5Var.z().a.setTextSize(1, i2);
    }

    public final boolean P() {
        final byte b = 1;
        hl9 hl9Var = this.r;
        if (hl9Var == null || !hl9Var.i3()) {
            return true;
        }
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
        String M0 = nd6.M0(2131753954, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131753955, null);
        alertDialog$Builder.g(nd6.M0(2131751531, null), new fe(this) { // from class: s82
            public final /* synthetic */ y82 b;

            {
                this.b = this;
            }

            @Override // fe
            public final void v(ie ieVar2, int i) {
                byte b3 = b2;
                y82 y82Var = this.b;
                switch (b3) {
                    case 0:
                        y82Var.b.dismiss();
                        break;
                    default:
                        y82Var.T();
                        y82Var.b.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.j(nd6.M0(2131745642, null), new fe(this) { // from class: s82
            public final /* synthetic */ y82 b;

            {
                this.b = this;
            }

            @Override // fe
            public final void v(ie ieVar2, int i) {
                byte b3 = b;
                y82 y82Var = this.b;
                switch (b3) {
                    case 0:
                        y82Var.b.dismiss();
                        break;
                    default:
                        y82Var.T();
                        y82Var.b.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final void Q(boolean z) {
        if (this.E) {
            this.E = false;
            t34 t34Var = this.x;
            if (t34Var != null) {
                t34Var.r(false);
                if (!z) {
                    this.x.y();
                }
            }
        }
        this.G = null;
        t34 t34Var2 = this.x;
        if (t34Var2 != null) {
            t34Var2.setTranslationY(0.0f);
            this.x.setVisibility(8);
        }
        this.y = false;
        this.F = 0;
        ml9 ml9Var = this.s;
        if (ml9Var != null) {
            ml9Var.setEmojiOpened(false);
        }
        Z(false);
        requestLayout();
    }

    public final void R() {
        float f;
        float f2;
        int L = this.E ? hm.L(245.0f) : this.F;
        t34 t34Var = this.x;
        o22 o22Var = this.b;
        if (t34Var != null) {
            if (this.y) {
                f2 = (this.F - L) + (this.E ? -o22Var.i4 : 0.0f);
            } else {
                f2 = 0.0f;
            }
            t34Var.setTranslationY(f2);
        }
        ml9 ml9Var = this.s;
        if (ml9Var != null) {
            boolean z = this.y;
            if (z) {
                f = L;
            } else {
                f = (this.M || this.F > 0) ? 0 : hm.n;
            }
            if (!z || this.E) {
                f += o22Var.i4;
            }
            ml9Var.getBottomContainer().animate().cancel();
            ml9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.y;
            float f3 = z2 ? L : 0.0f;
            if (!z2 || this.E) {
                f3 += o22Var.i4;
            }
            ml9Var.setBottomGradientTranslationY(-f3);
            if (this.N != this.L) {
                ViewPropertyAnimator animate = ml9Var.getBottomInnerContainer().animate();
                this.N = this.L;
                animate.translationY(-r1).setDuration(320L).setInterpolator(r53.h).start();
            }
        }
    }

    public final void S(int i, int i2) {
        o22 o22Var = this.b;
        if (o22Var.Z1 == null) {
            return;
        }
        o22 o22Var2 = new o22(getContext(), o22Var.Z1, false, false, true, this.a);
        o22Var2.W3 = new v82(this, o22Var2);
        o22Var2.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        o22Var2.u1(1, true);
        o22Var2.Q0(i);
        o22Var2.t4 = new o82(this, o22Var2);
        o22Var2.S1 = new o82(this, o22Var2);
        o22Var2.R1 = new w82(this, o22Var2);
        o22Var2.a1();
        if (i2 != 0) {
            o22Var2.k1(i2);
        }
        o22Var2.w0(true);
        o22Var2.show();
    }

    public final boolean T() {
        e eVar = this.b.Z1;
        if (!(eVar instanceof zv1)) {
            return false;
        }
        zv1 zv1Var = (zv1) eVar;
        hl9 hl9Var = this.r;
        if (!hl9Var.o2()) {
            return false;
        }
        TL_iv.RichMessage g2 = hl9Var.g2();
        iu6.d0(k5.a(this.n).a).U1(zv1Var.a(), zv1Var.N5(zv1Var.F5), "", null, null, null, null, 0L, false, false, g2);
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var == null) {
            return true;
        }
        ns1Var.setRichDraftPreview(g2);
        return true;
    }

    public final vi9 U() {
        hl9 hl9Var = this.r;
        vi9 focusedEditTextOrNull = hl9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            vi9 vi9Var = this.G;
            return vi9Var != null ? vi9Var : hl9Var.N2();
        }
        this.G = focusedEditTextOrNull;
        this.H = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int V(vi9 vi9Var) {
        return (vi9Var != this.G || this.r.getFocusedEditTextOrNull() == vi9Var) ? Math.max(0, vi9Var.getSelectionEnd()) : Math.min(this.H, vi9Var.length());
    }

    public final void Y() {
        boolean z = this.y;
        hl9 hl9Var = this.r;
        if (z) {
            vi9 N2 = hl9Var.N2();
            if (N2 != null) {
                N2.O();
                hm.E3(N2);
            }
            Q(true);
            return;
        }
        if (this.x == null) {
            o22 o22Var = this.b;
            t34 t34Var = new t34(o22Var.Z1, true, false, false, getContext(), true, null, o22Var.o3, true, this.a, false, false);
            this.x = t34Var;
            t34Var.setVisibility(8);
            t34 t34Var2 = this.x;
            t34Var2.x2 = false;
            t34Var2.setBottomInset(hm.n);
            View view = this.x.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.x.setDelegate(new x82(this));
            addView(this.x, dve.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.x.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.x.setLayoutParams(layoutParams);
        this.x.setTranslationY(0.0f);
        this.x.setVisibility(0);
        this.y = true;
        this.F = emojiPanelHeight;
        vi9 N22 = hl9Var.N2();
        if (N22 != null) {
            hm.t1(N22);
        }
        ml9 ml9Var = this.s;
        if (ml9Var != null) {
            ml9Var.setEmojiOpened(true);
        }
        Z(false);
        requestLayout();
    }

    public final void Z(boolean z) {
        int i = 0;
        boolean z2 = this.r.i3() || this.y;
        o22 o22Var = this.b;
        l12 l12Var = o22Var.u3;
        if (o22Var.u4 != z2) {
            o22Var.u4 = z2;
            if (o22Var.P2) {
                l12Var.animate().cancel();
                if (!z2) {
                    l12Var.setVisibility(0);
                }
                if (z) {
                    l12Var.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? hm.L(48.0f) : 0.0f).setDuration(180L).withEndAction(new g12(o22Var, z2, (byte) 3)).start();
                } else {
                    l12Var.setAlpha(z2 ? 0.0f : 1.0f);
                    l12Var.setTranslationY(z2 ? hm.L(48.0f) : 0.0f);
                    l12Var.setVisibility(z2 ? 4 : 0);
                }
            }
        }
        if (!z2 && !o22Var.L1 && o22Var.P2) {
            i = hm.L(62.0f);
        }
        this.L = i;
        R();
        if (this.K == z2) {
            this.K = !z2;
            requestLayout();
        }
    }

    public final void a0() {
        int i = 0;
        if (!(this.r.i3() || this.y)) {
            o22 o22Var = this.b;
            if (!o22Var.L1 && o22Var.P2) {
                i = hm.L(62.0f);
            }
        }
        if (this.L != i) {
            this.L = i;
            R();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b9 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0() {
        int i;
        boolean z;
        boolean z2;
        int max;
        int max2;
        int i2;
        hl9 hl9Var = this.r;
        cpb textSelectionHelper = hl9Var.getTextSelectionHelper();
        ml9 ml9Var = this.s;
        if (ml9Var == null || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        int[] F4 = hl9Var.F4();
        ml9Var.setQuoteState(F4 != null && hl9Var.F3(F4[0], F4[1]));
        boolean J3 = hl9Var.J3();
        int[] iArr = R;
        if (J3) {
            cpb textSelectionHelper2 = hl9Var.getTextSelectionHelper();
            int i3 = textSelectionHelper2.p0;
            int i4 = textSelectionHelper2.q0;
            int i5 = textSelectionHelper2.t0;
            int i6 = textSelectionHelper2.r0;
            int i7 = textSelectionHelper2.u0;
            int i8 = 0;
            for (int i9 = 0; i9 < 8; i9++) {
                int i10 = iArr[i9];
                if (this.r.I3(i10, i3, i4, i6, i5, i7)) {
                    i8 |= i10;
                }
            }
            boolean z3 = i4 == i5;
            vi9 S4 = z3 ? hl9Var.S4(i3, i4) : null;
            int max3 = Math.max(0, Math.min(i6, i7));
            int max4 = S4 == null ? 0 : Math.max(0, Math.min(Math.max(i6, i7), S4.length()));
            this.s.c(i8, S4 != null && max3 < max4 && ep9.h(S4.getText(), max3, max4), S4 != null && max3 < max4 && ep9.g(S4.getText(), max3, max4), z3, hl9Var.i2(), true);
            return;
        }
        if (hl9Var.u3()) {
            cpb textSelectionHelper3 = hl9Var.getTextSelectionHelper();
            vi9 q2 = hl9Var.q2(textSelectionHelper3.p0);
            int i11 = textSelectionHelper3.r0;
            int i12 = textSelectionHelper3.u0;
            if (q2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i11, i12), q2.length()));
                max2 = Math.max(0, Math.min(Math.max(i11, i12), q2.length()));
            }
            if (q2 == null || max >= max2) {
                i2 = 0;
            } else {
                int i13 = 0;
                for (int i14 = 0; i14 < 8; i14++) {
                    int i15 = iArr[i14];
                    if ((q2.c(max, max2) & i15) != 0) {
                        i13 |= i15;
                    }
                }
                i2 = i13;
            }
            this.s.c(i2, q2 != null && max < max2 && ep9.h(q2.getText(), max, max2), q2 != null && max < max2 && ep9.g(q2.getText(), max, max2), true, hl9Var.i2(), true);
            return;
        }
        int i16 = textSelectionHelper.p0;
        int i17 = textSelectionHelper.s0;
        int i18 = textSelectionHelper.r0;
        int i19 = textSelectionHelper.u0;
        boolean z4 = i16 >= 0 && i17 >= 0 && i17 >= i16 && i17 < hl9Var.x4.size();
        if (z4) {
            int i20 = 0;
            int i21 = 0;
            while (i20 < 8) {
                int i22 = iArr[i20];
                int i23 = i19;
                if (this.r.H3(i22, i16, i18, i17, i23)) {
                    i21 |= i22;
                }
                i20++;
                i19 = i23;
            }
            i = i21;
        } else {
            i = 0;
        }
        int i24 = i19;
        if (z4) {
            Editable L4 = hl9Var.L4(i16, i18, i17, i24);
            if (L4 == null ? false : ep9.h(L4, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                z = true;
                if (z4) {
                    Editable L42 = hl9Var.L4(i16, i18, i17, i24);
                    if (L42 == null ? false : ep9.g(L42, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                        z2 = true;
                        this.s.c(i, z, z2, !z4 && i16 == i17, hl9Var.i2(), !hl9Var.G3());
                    }
                }
                z2 = false;
                if (z4) {
                }
                this.s.c(i, z, z2, !z4 && i16 == i17, hl9Var.i2(), !hl9Var.G3());
            }
        }
        z = false;
        if (z4) {
        }
        z2 = false;
        if (z4) {
        }
        this.s.c(i, z, z2, !z4 && i16 == i17, hl9Var.i2(), !hl9Var.G3());
    }

    public final void c0() {
        ml9 ml9Var = this.s;
        if (ml9Var != null) {
            hl9 hl9Var = this.r;
            boolean o2 = hl9Var.o2();
            uj9 uj9Var = hl9Var.R3;
            boolean z = (uj9Var == null || uj9Var.c.isEmpty()) ? false : true;
            ImageView imageView = ml9Var.r;
            ImageView imageView2 = ml9Var.n;
            imageView2.setEnabled(o2);
            imageView2.setAlpha(o2 ? 1.0f : 0.35f);
            imageView.setEnabled(z);
            imageView.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void d0() {
        ml9 ml9Var = this.s;
        if (ml9Var != null) {
            int i = this.n;
            boolean z = false;
            boolean z2 = (ye7.t1(i).E4() || aec.h(i).p()) ? false : true;
            a02 sendButton = ml9Var.getSendButton();
            if (z2) {
                hl9 hl9Var = this.r;
                if (mm9.d(hl9Var.t3, hl9Var.u3)) {
                    z = true;
                }
            }
            sendButton.setLocked(z);
            ml9Var.setPremiumLocked(z2);
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.i5) {
            d0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        hl9 hl9Var = this.r;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.b.Z1 instanceof zv1) && hl9Var.o2() && T()) {
                ht2.v(null, 2131745698, new d41(this.s, this.a), R.raw.contact_check, 36);
                return true;
            }
        } else if (!hl9Var.f3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        t34 t34Var;
        hl9 hl9Var = this.r;
        vk9 vk9Var = hl9Var.v3;
        npb npbVar = hl9Var.w3;
        if (vk9Var.w() && npbVar.onTouchEvent(motionEvent)) {
            return true;
        }
        int height = (((!this.E || (t34Var = this.x) == null) ? getHeight() - this.F : (int) t34Var.getY()) - hm.L(60.0f)) - this.L;
        if (motionEvent.getAction() == 0 && this.y && motionEvent.getY() < height) {
            Q(false);
        }
        if ((motionEvent.getAction() != 0 || (motionEvent.getY() > hm.L(60.0f) && motionEvent.getY() < height)) && npbVar.b(motionEvent)) {
            motionEvent.setAction(3);
        }
        if (motionEvent.getY() >= height || !hl9Var.g3(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // g22
    public final boolean e() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if ((r7 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockPullquote) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0() {
        ml0 O2;
        ml9 ml9Var = this.s;
        if (ml9Var == null) {
            return;
        }
        hl9 hl9Var = this.r;
        cpb textSelectionHelper = hl9Var.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            O2 = hl9Var.O2();
        } else {
            int i = textSelectionHelper.p0;
            O2 = i == textSelectionHelper.s0 ? hl9Var.C4(i) : null;
        }
        int i2 = 4;
        int i3 = 0;
        if (hl9Var.P2() == null) {
            if (O2 != null) {
                if (!O2.a() && !O2.b() && !O2.c()) {
                    TL_iv.PageBlock pageBlock = O2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
                            if (pageBlock instanceof TL_iv.pageBlockMath) {
                                i2 = 7;
                            } else {
                                if (!hl9.A3(pageBlock)) {
                                    TL_iv.PageBlock pageBlock2 = O2.b;
                                    if (!(pageBlock2 instanceof TL_iv.pageBlockParagraph)) {
                                        if (!(pageBlock2 instanceof TL_iv.pageBlockPreformatted)) {
                                            if (!(pageBlock2 instanceof TL_iv.pageBlockBlockquote)) {
                                            }
                                        }
                                    }
                                }
                                i2 = 1;
                            }
                        }
                    }
                }
                i2 = 2;
            }
            i2 = 0;
        }
        if (O2 != null) {
            if (i2 == 1) {
                TL_iv.PageBlock pageBlock3 = O2.b;
                if (pageBlock3 instanceof TL_iv.pageBlockHeading1) {
                    i3 = R.drawable.iv_h1;
                } else if (pageBlock3 instanceof TL_iv.pageBlockHeading2) {
                    i3 = R.drawable.iv_h2;
                } else if (pageBlock3 instanceof TL_iv.pageBlockHeading3) {
                    i3 = R.drawable.iv_h3;
                } else if (pageBlock3 instanceof TL_iv.pageBlockHeading4) {
                    i3 = R.drawable.iv_h4;
                } else if (pageBlock3 instanceof TL_iv.pageBlockHeading5) {
                    i3 = R.drawable.iv_h5;
                } else if (pageBlock3 instanceof TL_iv.pageBlockHeading6) {
                    i3 = R.drawable.iv_h6;
                } else if (pageBlock3 instanceof TL_iv.pageBlockPreformatted) {
                    i3 = R.drawable.iv_code;
                } else if (pageBlock3 instanceof TL_iv.pageBlockBlockquote) {
                    i3 = R.drawable.iv_quote;
                } else if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                    i3 = R.drawable.iv_pullquote;
                } else if (pageBlock3 instanceof TL_iv.pageBlockFooter) {
                    i3 = R.drawable.iv_footer;
                }
            } else if (i2 == 2) {
                if (O2.a()) {
                    i3 = R.drawable.iv_todo;
                } else if (O2.c()) {
                    i3 = R.drawable.iv_ordered_list;
                }
            }
        }
        ml9Var.d(i2, i3);
    }

    public final void f0() {
        int paddingTop;
        ml9 ml9Var = this.s;
        if (ml9Var == null) {
            return;
        }
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - hm.L(44.0f)) / 2) + hm.m) - hm.L(8.0f);
        hl9 hl9Var = this.r;
        if (hl9Var.getChildCount() <= 0) {
            paddingTop = hl9Var.getPaddingTop();
        } else {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < hl9Var.getChildCount(); i2++) {
                View childAt = hl9Var.getChildAt(i2);
                if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                    i = childAt.getTop();
                }
            }
            paddingTop = i == Integer.MAX_VALUE ? hl9Var.getPaddingTop() : i;
        }
        ml9Var.setTopButtonsOffset(Math.max(currentActionBarHeight, paddingTop));
    }

    @Override // g22
    public int getCurrentItemTop() {
        hl9 hl9Var = this.r;
        if (hl9Var.getChildCount() <= 0) {
            int paddingTop = hl9Var.getPaddingTop();
            this.J = paddingTop;
            hl9Var.setTopGlowOffset(paddingTop);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < hl9Var.getChildCount(); i2++) {
            View childAt = hl9Var.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S == 0) {
                z = true;
            }
            if (S >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        hl9Var.setTopGlowOffset(Math.max(0, i));
        int i3 = i - hm.m;
        int L = hm.L(7.0f);
        if (i3 < hm.L(7.0f) || !z) {
            i3 = L;
        }
        this.J = i3;
        return i3;
    }

    @Override // g22
    public int getFirstOffset() {
        return hm.L(56.0f) + getListTopPadding();
    }

    @Override // g22
    public int getListTopPadding() {
        return (this.r.getPaddingTop() - hm.m) - a.getCurrentActionBarHeight();
    }

    public cpb getTextSelectionHelper() {
        return this.r.getTextSelectionHelper();
    }

    @Override // g22
    public final int j() {
        return 0;
    }

    @Override // g22
    public final boolean k() {
        boolean z = this.E;
        if (z) {
            if (z) {
                this.E = false;
                t34 t34Var = this.x;
                if (t34Var != null) {
                    t34Var.r(false);
                    this.x.y();
                }
                R();
                return false;
            }
        } else {
            if (this.y) {
                Q(false);
                return false;
            }
            if (!this.r.D2() && !P()) {
                return true;
            }
        }
        return false;
    }

    @Override // g22
    public final void m(float f) {
        R();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.n).b(this, op7.i5);
        d0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.n).n(this, op7.i5);
    }

    @Override // g22
    public final void p() {
        r87 r87Var = this.P;
        if (r87Var != null) {
            r87Var.g();
            this.P = null;
        }
        ds2 ds2Var = this.w;
        if (ds2Var != null) {
            ds2Var.m();
        }
        hl9 hl9Var = this.r;
        if (hl9Var != null) {
            hl9Var.t2();
        }
        t34 t34Var = this.x;
        if (t34Var != null) {
            t34Var.z();
        }
    }

    @Override // g22
    public final boolean q() {
        hl9 hl9Var = this.r;
        if (hl9Var == null) {
            return false;
        }
        hl9Var.t2();
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.O) {
            return;
        }
        super.requestLayout();
    }

    @Override // g22
    public final boolean s() {
        return P();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }

    @Override // g22
    public final void u() {
        ds2 ds2Var = this.w;
        if (ds2Var != null) {
            ds2Var.m();
        }
        if (this.y) {
            Q(false);
        }
    }

    @Override // g22
    public final void y() {
        this.M = this.b.o3.Q() > hm.L(20.0f);
        R();
        f0();
    }

    @Override // g22
    public final void z(int i, boolean z) {
        this.M = z;
        R();
        if (z && this.y && !this.E) {
            Q(false);
        }
        f0();
    }

    @Override // g22
    public final void t() {
    }
}
