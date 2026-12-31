// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class zk9 extends e implements ss7 {
    public d79 A0;
    public wx5 B0;
    public wj3 C0;
    public o4f D0;
    public w34 E0;
    public boolean F0;
    public boolean G0;
    public RectF H;
    public int H0;
    public boolean I;
    public int I0;
    public final int[] J;
    public int J0;
    public int[] K;
    public boolean K0;
    public int[] L;
    public nk9 L0;
    public float M;
    public int M0;
    public wu1 N;
    public boolean N0;
    public Runnable O;
    public int O0;
    public Runnable P;
    public boolean P0;
    public boolean Q;
    public final Runnable Q0;
    public final ArrayList R;
    public ok9 R0;
    public tk9 S;
    public w97 S0;
    public om9 T;
    public ValueAnimator T0;
    public View U;
    public float U0;
    public View V;
    public gk9 V0;
    public FrameLayout W;
    public int W0;
    public ImageView X;
    public int X0;
    public LinearLayout Y;
    public int Y0;
    public ImageView Z;
    public boolean Z0;
    public final Editable a;
    public ImageView a0;
    public int a1;
    public final trc b;
    public FrameLayout b0;
    public int b1;
    public int c;
    public FrameLayout c0;
    public int c1;
    public int d;
    public FrameLayout d0;
    public boolean d1;
    public boolean e;
    public LinearLayout e0;
    public final String f;
    public jz1 f0;
    public ImageView g0;
    public CharSequence h;
    public ob4 h0;
    public LinearLayout i0;
    public final ArrayList j0;
    public ImageView k0;
    public nve l0;
    public LinearLayout m0;
    public CharSequence n;
    public uk9 n0;
    public int o0;
    public final ArrayList p0;
    public LinearLayout q0;
    public z77 r;
    public LinearLayout r0;
    public ma2 s;
    public LinearLayout s0;
    public vk9 t0;
    public vk9 u0;
    public vk9 v0;
    public xr1 w;
    public vk9 w0;
    public final Rect x;
    public vk9 x0;
    public cn0 y;
    public vk9 y0;
    public FrameLayout z0;

    public zk9(trc trcVar) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new jk9(this, (byte) 0);
        this.b = trcVar;
    }

    public static String k0(int i) {
        if (i == 1) {
            return rf6.M0(2131754849, null);
        }
        if (i == 2) {
            return rf6.M0(2131754855, null);
        }
        if (i == 4) {
            return rf6.M0(2131754850, null);
        }
        if (i == 7) {
            return rf6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return rf6.M0(2131754864, null);
    }

    public static String m0(int i) {
        if (i == 1) {
            return rf6.M0(2131753626, null);
        }
        if (i == 2) {
            return rf6.M0(2131748729, null);
        }
        if (i == 16) {
            return rf6.M0(2131743302, null);
        }
        if (i == 8) {
            return rf6.M0(2131743850, null);
        }
        if (i == 256) {
            return rf6.M0(2131744680, null);
        }
        if (i == 4) {
            return rf6.M0(2131747951, null);
        }
        if (i == 65536) {
            return rf6.M0(2131748945, null);
        }
        if (i == 16384) {
            return rf6.M0(2131743838, null);
        }
        if (i == 32768) {
            return rf6.M0(2131743740, null);
        }
        return null;
    }

    public static void y0(wue wueVar, Context context, Runnable runnable, Runnable runnable2) {
        sy0 g = dd8.g(1, wueVar, context, false);
        LinearLayout j = dd8.j(context, 1);
        g.Q = j;
        ImageView m = of4.m(context, R.drawable.large_article);
        m.setScaleType(ImageView.ScaleType.CENTER);
        int M = pm.M(80.0f);
        int i = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        m.setBackground(I);
        bwe.j(m, I, M2, null, wueVar);
        j.addView(m, g2i.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131753994, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        int i2 = ave.A6;
        bwe.X(textView, i2, wueVar);
        TextView l = dd8.l(j, textView, g2i.t(-1, -2, 49, 25, 16, 25, 0), context);
        l.setText(pm.X2(rf6.M0(2131753995, null)));
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        bwe.X(l, i2, wueVar);
        j.addView(l, g2i.t(-1, -2, 49, 25, 11, 25, 0));
        k61 i3 = loa.i(24, wueVar, context, true);
        i3.setText(rf6.M0(2131753996, null));
        j.addView(i3, g2i.t(-1, 48, 49, 14, 31, 14, 0));
        k61 i4 = loa.i(24, wueVar, context, false);
        i4.setText(rf6.M0(2131753997, null));
        j.addView(i4, g2i.t(-1, 48, 49, 14, 2, 14, 6));
        g.show();
        i3.setOnClickListener(new kk9(g, runnable2, (byte) 0));
        i4.setOnClickListener(new kk9(g, runnable, (byte) 1));
    }

    public final gk9 A0() {
        gk9 focusedEditTextOrNull = this.T.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            gk9 gk9Var = this.V0;
            return gk9Var != null ? gk9Var : this.T.U2();
        }
        this.V0 = focusedEditTextOrNull;
        this.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int B0(gk9 gk9Var) {
        return (gk9Var != this.V0 || this.T.getFocusedEditTextOrNull() == gk9Var) ? Math.max(0, gk9Var.getSelectionEnd()) : Math.min(this.W0, gk9Var.length());
    }

    public final void C0() {
        byte b = 0;
        if (!q0()) {
            if (p0()) {
                sk.I(getParentActivity(), this.N.a(), new fx6((Object) this, (byte) 21), getResourceProvider());
                return;
            } else {
                D0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        om9 om9Var = this.T;
        Objects.requireNonNull(om9Var);
        y0(getResourceProvider(), parentActivity, new v72(om9Var, b), new jk9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [ok9] */
    public final void D0(final int i, final int i2, final boolean z) {
        xr1 xr1Var;
        vy1 vy1Var;
        if (q0()) {
            Activity parentActivity = getParentActivity();
            om9 om9Var = this.T;
            Objects.requireNonNull(om9Var);
            y0(getResourceProvider(), parentActivity, new v72(om9Var, (byte) 0), new jk9(this, (byte) 4));
            return;
        }
        if (this.N == null || !this.T.p3() || this.T.r3()) {
            return;
        }
        if (!this.T.R3()) {
            O0();
            return;
        }
        if (!gg7.w1(this.currentAccount).I4()) {
            xr1 xr1Var2 = this.N.e0;
            if (xr1Var2 != null) {
                this.Q = true;
                Runnable runnable = this.O;
                if (runnable != null) {
                    runnable.run();
                }
                xr1Var2.K1(tn9.g(this.T.w3), z, i, i2);
                finishFragment();
                return;
            }
            return;
        }
        this.Q = true;
        final ArrayList e3 = this.T.e3();
        if (e3.isEmpty()) {
            return;
        }
        final ArrayList G2 = this.T.G2();
        final ArrayList D2 = this.T.D2();
        final ArrayList a = sn9.a(this.currentAccount, e3);
        final long a2 = this.N.a();
        wu1 wu1Var = this.N;
        final z77 z77Var = wu1Var.K5;
        final z77 z77Var2 = wu1Var.q4;
        final nu1 nu1Var = wu1Var.I5;
        final long t7 = wu1Var.t7();
        final v8a h7 = this.N.h7();
        final z77 z77Var3 = this.r;
        ?? r0 = new Runnable() { // from class: ok9
            @Override // java.lang.Runnable
            public final void run() {
                zk9.this.t0(z77Var3, e3, G2, D2, a, a2, z77Var, z77Var2, nu1Var, z, i, i2, h7, t7);
            }
        };
        Runnable runnable2 = this.O;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (z77Var3 == null && (xr1Var = this.N.e0) != null && (vy1Var = xr1Var.R3) != null) {
            vy1Var.K(null, z, i, i2, 0L);
        }
        if (i == 0 || z77Var3 != null) {
            r0.run();
            finishFragment();
        } else {
            this.R0 = r0;
            finishFragment();
        }
    }

    public final void E0(boolean z) {
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vk9 vk9Var = (vk9) obj;
            if (((Integer) vk9Var.getTag()).intValue() == 1) {
                vk9Var.setEnabled(z);
            }
        }
    }

    public final void F0(boolean z, boolean z2) {
        vk9 vk9Var = this.u0;
        if (vk9Var != null) {
            vk9Var.setEnabled(z);
        }
        vk9 vk9Var2 = this.v0;
        if (vk9Var2 != null) {
            vk9Var2.setEnabled(z2);
        }
        vk9 vk9Var3 = this.w0;
        if (vk9Var3 != null) {
            vk9Var3.setEnabled(z);
        }
        vk9 vk9Var4 = this.x0;
        if (vk9Var4 != null) {
            vk9Var4.setEnabled(z);
        }
    }

    public final void H0(boolean z, boolean z2) {
        if (this.N0 == z && z2) {
            return;
        }
        this.N0 = z;
        float f = z ? 1.15f : 1.0f;
        d79 d79Var = this.A0;
        if (z2) {
            d79Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(t43.h).start();
        } else {
            d79Var.animate().cancel();
            this.A0.setScaleX(f);
            this.A0.setScaleY(f);
        }
        bwe.s(this.A0, z ? ave.k7 : ave.A6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        a79 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            if (z) {
                if (animatedDrawable.e0 > 34) {
                    animatedDrawable.J(0, false, false);
                }
                animatedDrawable.L(33);
            } else {
                animatedDrawable.L(0);
            }
            animatedDrawable.start();
        }
    }

    public final void I0() {
        this.s.getLocationInWindow(this.J);
        if (this.H == null) {
            this.H = new RectF();
        }
        RectF rectF = new RectF(this.y.getBounds());
        this.H = rectF;
        rectF.offset(r1[0], r1[1]);
        int[] iArr = this.K;
        if (iArr == null) {
            iArr = new int[2];
            this.K = iArr;
        }
        this.w.getLocationInWindow(iArr);
        int[] iArr2 = this.L;
        if (iArr2 == null) {
            iArr2 = new int[2];
            this.L = iArr2;
        }
        iArr2[0] = this.T.getPaddingLeft();
        this.L[1] = this.T.getPaddingTop();
        this.L[0] = (int) (r0[0] - (this.w.I0.getX() - pm.M(16.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        hm0 V2;
        int i;
        int size;
        int i2;
        ate textSelectionHelper = this.T.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            V2 = this.T.V2();
        } else {
            int i3 = textSelectionHelper.p0;
            V2 = i3 == textSelectionHelper.s0 ? this.T.J4(i3) : null;
        }
        if (this.T.W2() == null) {
            if (V2 != null) {
                if (!V2.a() && !V2.b() && !V2.c()) {
                    wjc wjcVar = V2.b;
                    if (!(wjcVar instanceof mkc)) {
                        if (!(wjcVar instanceof slc)) {
                            if (wjcVar instanceof nkc) {
                                i = 8;
                            } else if ((wjcVar instanceof wkc) || (wjcVar instanceof xkc) || (wjcVar instanceof ykc) || (wjcVar instanceof zkc) || (wjcVar instanceof alc) || (wjcVar instanceof blc) || (wjcVar instanceof ilc) || (wjcVar instanceof llc) || (wjcVar instanceof dkc) || (wjcVar instanceof mlc) || (wjcVar instanceof tkc)) {
                                i = 1;
                            } else if ((wjcVar instanceof jlc) || (wjcVar instanceof wlc) || (wjcVar instanceof jkc) || (wjcVar instanceof olc)) {
                                i = 3;
                            } else if ((wjcVar instanceof zjc) || (wjcVar instanceof okc)) {
                                i = 5;
                            } else if (wjcVar instanceof elc) {
                                i = 6;
                            } else if (wjcVar instanceof flc) {
                                i = 7;
                            }
                            ArrayList arrayList = this.j0;
                            size = arrayList.size();
                            i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                vk9 vk9Var = (vk9) obj;
                                int intValue = ((Integer) vk9Var.getTag()).intValue();
                                vk9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    vk9Var.setEnabled(true);
                                    if (V2 == null) {
                                        vk9Var.a();
                                    } else if (i == 1) {
                                        wjc wjcVar2 = V2.b;
                                        if (wjcVar2 instanceof wkc) {
                                            vk9Var.e(R.drawable.iv_h1);
                                        } else if (wjcVar2 instanceof xkc) {
                                            vk9Var.e(R.drawable.iv_h2);
                                        } else if (wjcVar2 instanceof ykc) {
                                            vk9Var.e(R.drawable.iv_h3);
                                        } else if (wjcVar2 instanceof zkc) {
                                            vk9Var.e(R.drawable.iv_h4);
                                        } else if (wjcVar2 instanceof alc) {
                                            vk9Var.e(R.drawable.iv_h5);
                                        } else if (wjcVar2 instanceof blc) {
                                            vk9Var.e(R.drawable.iv_h6);
                                        } else if (wjcVar2 instanceof llc) {
                                            vk9Var.e(R.drawable.iv_code);
                                        } else if (wjcVar2 instanceof dkc) {
                                            vk9Var.e(R.drawable.iv_quote);
                                        } else if (wjcVar2 instanceof mlc) {
                                            vk9Var.e(R.drawable.iv_pullquote);
                                        } else if (wjcVar2 instanceof tkc) {
                                            vk9Var.e(R.drawable.iv_footer);
                                        } else {
                                            vk9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (V2.a()) {
                                            vk9Var.e(R.drawable.iv_todo);
                                        } else if (V2.c()) {
                                            vk9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            vk9Var.a();
                                        }
                                    } else if (i == 8) {
                                        vk9Var.e(R.drawable.iv_details);
                                    } else {
                                        vk9Var.a();
                                    }
                                } else {
                                    vk9Var.setEnabled(i != 4);
                                    vk9Var.a();
                                }
                            }
                        }
                    }
                }
                i = 2;
                ArrayList arrayList2 = this.j0;
                size = arrayList2.size();
                i2 = 0;
                while (i2 < size) {
                }
            }
            i = 0;
            ArrayList arrayList22 = this.j0;
            size = arrayList22.size();
            i2 = 0;
            while (i2 < size) {
            }
        }
        i = 4;
        ArrayList arrayList222 = this.j0;
        size = arrayList222.size();
        i2 = 0;
        while (i2 < size) {
        }
    }

    public final void K0(int i, boolean z) {
        if (this.O0 == i) {
            return;
        }
        this.O0 = i;
        LinearLayout linearLayout = this.e0;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = this.e0.animate().alpha(this.O0 == 0 ? 1.0f : 0.0f).scaleX(this.O0 == 0 ? 1.0f : 0.8f).scaleY(this.O0 == 0 ? 1.0f : 0.8f).translationY(this.O0 == 0 ? 0.0f : pm.M(30.0f)).setDuration(420L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).withEndAction(new jk9(this, (byte) 1)).start();
            this.l0.setVisibility(0);
            this.l0.animate().alpha(this.O0 == 1 ? 1.0f : 0.0f).scaleX(this.O0 == 1 ? 1.0f : 0.8f).scaleY(this.O0 == 1 ? 1.0f : 0.8f).translationY(this.O0 == 1 ? 0.0f : pm.M(30.0f)).setDuration(420L).setInterpolator(t43Var).withEndAction(new jk9(this, (byte) 2)).start();
            this.z0.setVisibility(0);
            this.z0.animate().alpha(this.O0 == 2 ? 1.0f : 0.0f).scaleX(this.O0 == 2 ? 1.0f : 0.8f).scaleY(this.O0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(t43Var).withEndAction(new jk9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.e0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.e0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.e0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.e0.setTranslationY(i == 0 ? 0.0f : pm.M(30.0f));
        this.l0.setVisibility(i == 1 ? 0 : 8);
        this.l0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.l0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.l0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.l0.setTranslationY(i == 1 ? 0.0f : pm.M(30.0f));
        this.z0.setVisibility(i != 2 ? 8 : 0);
        this.z0.setAlpha(i == 2 ? 1.0f : 0.0f);
        this.z0.setScaleX(i == 2 ? 1.0f : 0.8f);
        this.z0.setScaleY(i == 2 ? 1.0f : 0.8f);
    }

    public final void L0() {
        boolean z;
        boolean z2;
        int max;
        int max2;
        ate textSelectionHelper = this.T.getTextSelectionHelper();
        ArrayList arrayList = this.p0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        vk9 vk9Var = this.y0;
        boolean z3 = false;
        if (vk9Var != null) {
            om9 om9Var = this.T;
            int[] M4 = om9Var.M4();
            vk9Var.setSelected(M4 != null && om9Var.M3(M4[0], M4[1]));
        }
        boolean Q3 = this.T.Q3();
        om9 om9Var2 = this.T;
        if (Q3) {
            ate textSelectionHelper2 = om9Var2.getTextSelectionHelper();
            int i = textSelectionHelper2.p0;
            int i2 = textSelectionHelper2.q0;
            int i3 = textSelectionHelper2.t0;
            int i4 = textSelectionHelper2.r0;
            int i5 = textSelectionHelper2.u0;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                vk9 vk9Var2 = (vk9) obj;
                vk9Var2.setSelected(this.T.P3(((Integer) vk9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            gk9 Z4 = z4 ? this.T.Z4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = Z4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), Z4.length()));
            vk9 vk9Var3 = this.u0;
            if (vk9Var3 != null) {
                vk9Var3.setSelected(Z4 != null && max3 < max4 && eq9.h(Z4.getText(), max3, max4));
            }
            vk9 vk9Var4 = this.w0;
            if (vk9Var4 != null) {
                if (Z4 != null && max3 < max4 && eq9.g(Z4.getText(), max3, max4)) {
                    z3 = true;
                }
                vk9Var4.setSelected(z3);
            }
            E0(true);
            F0(z4, this.T.p2());
            return;
        }
        if (om9Var2.B3()) {
            ate textSelectionHelper3 = this.T.getTextSelectionHelper();
            gk9 x2 = this.T.x2(textSelectionHelper3.p0);
            int i7 = textSelectionHelper3.r0;
            int i8 = textSelectionHelper3.u0;
            if (x2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i7, i8), x2.length()));
                max2 = Math.max(0, Math.min(Math.max(i7, i8), x2.length()));
            }
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                vk9 vk9Var5 = (vk9) obj2;
                vk9Var5.setSelected((x2 == null || max >= max2 || (x2.c(max, max2) & ((Integer) vk9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            vk9 vk9Var6 = this.u0;
            if (vk9Var6 != null) {
                vk9Var6.setSelected(x2 != null && max < max2 && eq9.h(x2.getText(), max, max2));
            }
            vk9 vk9Var7 = this.w0;
            if (vk9Var7 != null) {
                if (x2 != null && max < max2 && eq9.g(x2.getText(), max, max2)) {
                    z3 = true;
                }
                vk9Var7.setSelected(z3);
            }
            E0(true);
            F0(true, this.T.p2());
            return;
        }
        int i10 = textSelectionHelper.p0;
        int i11 = textSelectionHelper.s0;
        int i12 = textSelectionHelper.r0;
        int i13 = textSelectionHelper.u0;
        boolean z5 = i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.T.A4.size();
        int size3 = arrayList.size();
        int i14 = 0;
        while (i14 < size3) {
            int i15 = i14 + 1;
            vk9 vk9Var8 = (vk9) arrayList.get(i14);
            vk9Var8.setSelected(z5 && this.T.O3(((Integer) vk9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        E0(!this.T.N3());
        vk9 vk9Var9 = this.u0;
        if (vk9Var9 != null) {
            if (z5) {
                Editable S4 = this.T.S4(i10, i12, i11, i13);
                if (S4 == null ? false : eq9.h(S4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    vk9Var9.setSelected(z2);
                }
            }
            z2 = false;
            vk9Var9.setSelected(z2);
        }
        vk9 vk9Var10 = this.w0;
        if (vk9Var10 != null) {
            if (z5) {
                Editable S42 = this.T.S4(i10, i12, i11, i13);
                if (S42 == null ? false : eq9.g(S42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    vk9Var10.setSelected(z);
                }
            }
            z = false;
            vk9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        F0(z3, this.T.p2());
    }

    public final void M0() {
        boolean v2 = this.T.v2();
        dl9 dl9Var = this.T.U3;
        boolean z = (dl9Var == null || dl9Var.c.isEmpty()) ? false : true;
        ImageView imageView = this.Z;
        if (imageView != null) {
            imageView.setEnabled(v2);
            this.Z.setAlpha(v2 ? 1.0f : 0.35f);
        }
        ImageView imageView2 = this.a0;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
            this.a0.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void N0() {
        int i = 0;
        boolean z = (gg7.w1(this.currentAccount).I4() || zhf.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vk9) obj).setPremiumLocked(z);
        }
    }

    public final void O0() {
        if (this.C0 == null) {
            return;
        }
        boolean R3 = this.T.R3();
        this.C0.setEnabled(R3);
        qp8.t(this.C0.animate(), R3 ? 1.0f : 0.5f, 150L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.R;
        arrayList.clear();
        this.S = new tk9(this, context);
        byte b2 = 1;
        setHasOwnBackground(true);
        this.S.setFocusable(true);
        this.S.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.S.setDefaultFocusHighlightEnabled(false);
        }
        this.I0 = gg7.f1().getInt("kbd_height", pm.M(200.0f));
        this.J0 = gg7.f1().getInt("kbd_height_land3", pm.M(200.0f));
        nk9 nk9Var = new nk9();
        this.L0 = nk9Var;
        this.S.r.add(nk9Var);
        om9 om9Var = new om9(context, this.currentAccount, getResourceProvider(), new je8(this, (byte) 12));
        this.T = om9Var;
        om9Var.setFileRefParentObject(this.r);
        this.S.addView(this.T, g2i.e(-1, -1, ws7.D1));
        this.S.addView(this.T.getOverlayView(), g2i.c(-1.0f, -1));
        trc trcVar = this.b;
        if (trcVar != null) {
            om9 om9Var2 = this.T;
            ArrayList arrayList2 = om9Var2.w3;
            om9Var2.v3 = trcVar;
            om9.b3(arrayList2, trcVar.blocks, om9Var2.x3);
            om9Var2.b4();
            for (int i = 0; i < arrayList2.size(); i++) {
                om9Var2.F4((hm0) arrayList2.get(i));
            }
            om9Var2.j3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                om9 om9Var3 = this.T;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = om9Var3.x3;
                ArrayList arrayList3 = om9Var3.w3;
                if (!TextUtils.isEmpty(charSequence)) {
                    om9.b3(arrayList3, tn9.b(charSequence), hashMap);
                }
                arrayList3.addAll(om9Var3.G4(vm9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    om9.b3(arrayList3, tn9.b(charSequence2), hashMap);
                }
                om9Var3.b4();
                om9Var3.j3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.T.setInitialText(editable);
                }
            }
        }
        dl9 dl9Var = this.T.U3;
        if (dl9Var != null) {
            dl9Var.j();
        }
        View view = new View(context);
        this.U = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = ave.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), ave.q1(0.0f, getThemedColor(i2))}));
        this.S.addView(this.U, g2i.e(-1, 68, 55));
        View view2 = new View(context);
        this.V = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{ave.q1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.S.addView(this.V, g2i.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClipChildren(false);
        this.W.setClipToPadding(false);
        this.S.addView(this.W, g2i.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.X = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.X;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.X;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = ave.c6;
        imageView3.setBackground(new yk9(ave.X(themedColor, ave.s(themedColor2, getThemedColor(i3)), pm.M(22.0f), pm.M(22.0f))));
        ImageView imageView4 = this.X;
        int i4 = ave.A6;
        wue resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView4, i4, resourceProvider, mode);
        u8i.a(this.X);
        this.X.setContentDescription(rf6.M0(2131754874, null));
        this.X.setOnClickListener(new ik9(this, (byte) 2));
        this.W.addView(this.X, g2i.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(0);
        this.Y.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i2))));
        this.W.addView(this.Y, g2i.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.Z = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.Z.setScaleType(scaleType);
        bwe.R(this.Z, ave.d0(getThemedColor(i3), 1, -1), null, bwe.M(i3), getResourceProvider());
        bwe.s(this.Z, i4, getResourceProvider(), mode);
        u8i.a(this.Z);
        this.Z.setContentDescription(rf6.M0(2131743300, null));
        this.Z.setOnClickListener(new ik9(this, (byte) 3));
        this.Y.addView(this.Z, g2i.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.a0.setScaleType(scaleType);
        bwe.R(this.a0, ave.d0(getThemedColor(i3), 1, -1), null, bwe.M(i3), getResourceProvider());
        bwe.s(this.a0, i4, getResourceProvider(), mode);
        u8i.a(this.a0);
        this.a0.setContentDescription(rf6.M0(2131745873, null));
        this.a0.setOnClickListener(new ik9(this, (byte) 4));
        this.Y.addView(this.a0, g2i.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.c0 = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.c0.setClipToPadding(false);
        this.S.addView(this.c0, g2i.e(-1, ws7.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.d0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.c0.addView(this.d0, g2i.e(-1, ws7.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.e0.setClipChildren(false);
        this.e0.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.d0.addView(this.e0, g2i.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.b0 = frameLayout4;
        this.d0.addView(frameLayout4, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.g0 = imageView7;
        imageView7.setImageDrawable(new sd(context));
        this.g0.setScaleType(scaleType);
        bwe.s(this.g0, i4, getResourceProvider(), mode);
        this.g0.setBackground(new yk9(ave.X(getThemedColor(i2), ave.s(getThemedColor(i2), getThemedColor(i3)), pm.M(22.0f), pm.M(22.0f))));
        this.e0.addView(this.g0, g2i.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        u8i.a(this.g0);
        this.g0.setContentDescription(rf6.M0(2131755003, null));
        this.g0.setOnClickListener(new ik9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, g2i.e(-2, 44, 81));
        ob4 ob4Var = new ob4(context, (byte) 1);
        this.h0 = ob4Var;
        ob4Var.setClipToOutline(true);
        this.h0.setOutlineProvider(new jk((byte) 12));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.i0 = linearLayout3;
        linearLayout3.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.i0.setOrientation(0);
        this.h0.addView(this.i0);
        frameLayout6.addView(this.h0, g2i.c(-1.0f, -1));
        jz1 jz1Var = new jz1(context, 24);
        this.f0 = jz1Var;
        jz1Var.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        bwe.s(this.f0, i4, getResourceProvider(), mode);
        bwe.R(this.f0, ave.X(getThemedColor(i2), getThemedColor(i3), pm.M(20.0f), pm.M(20.0f)), bwe.M(i2), bwe.M(i3), getResourceProvider());
        this.f0.j(hz1.e, false);
        this.i0.addView(this.f0, g2i.r(38, 38, 16));
        u8i.a(this.f0);
        this.f0.setContentDescription(rf6.M0(2131754880, null));
        this.f0.setOnClickListener(new ik9(this, (byte) 6));
        byte b3 = 7;
        e0(R.drawable.iv_text, 1, false).setOnClickListener(new su8(this, context, b3));
        e0(R.drawable.iv_lists, 2, true).setOnClickListener(new ik9(this, b3));
        e0(R.drawable.iv_table, 4, true).setOnClickListener(new ik9(this, (byte) 8));
        e0(R.drawable.iv_math, 7, true).setOnClickListener(new ik9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.k0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.k0.setScaleType(scaleType);
        bwe.s(this.k0, i4, getResourceProvider(), mode);
        bwe.R(this.k0, ave.X(getThemedColor(i2), getThemedColor(i3), pm.M(20.0f), pm.M(20.0f)), bwe.M(i2), bwe.M(i3), getResourceProvider());
        this.i0.addView(this.k0, g2i.t(38, 38, 16, 2, 0, 0, 0));
        u8i.a(this.k0);
        this.k0.setContentDescription(rf6.M0(2131754917, null));
        this.k0.setOnClickListener(new ik9(this, (byte) 11));
        this.e0.addView(frameLayout5, g2i.l(1.0f, 0, 44));
        nve nveVar = new nve((byte) 14, context, this);
        this.l0 = nveVar;
        nveVar.setOrientation(0);
        this.l0.setClipToPadding(false);
        this.l0.setClipChildren(false);
        this.l0.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.c0.addView(this.l0, g2i.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.z0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.z0.setClipToPadding(false);
        this.z0.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.c0.addView(this.z0, g2i.e(80, 60, 81));
        d79 d79Var = new d79(context);
        this.A0 = d79Var;
        d79Var.f(R.raw.group_pip_delete_icon, pm.M(16.0f), pm.M(16.0f), null);
        a79 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.A0.setScaleType(scaleType);
        bwe.s(this.A0, i4, getResourceProvider(), mode);
        this.A0.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i2))));
        this.z0.addView(this.A0, g2i.e(-1, -1, ws7.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(frameLayout8, g2i.c(44.0f, -2));
        uk9 uk9Var = new uk9(this, context);
        this.n0 = uk9Var;
        uk9Var.setHorizontalScrollBarEnabled(false);
        this.n0.setClipToOutline(true);
        byte b4 = 13;
        this.n0.setOutlineProvider(new jk(b4));
        frameLayout8.addView(this.n0, g2i.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.m0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.m0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.n0.addView(this.m0, new FrameLayout.LayoutParams(-2, -1));
        f0(context, R.drawable.formatting_bold, 1, false);
        f0(context, R.drawable.formatting_italic, 2, false);
        f0(context, R.drawable.formatting_underline, 16, false);
        f0(context, R.drawable.formatting_strikethrough, 8, false);
        f0(context, R.drawable.formatting_spoiler, 256, false);
        f0(context, R.drawable.iv_code, 4, false);
        f0(context, R.drawable.formatting_marked, 65536, true);
        f0(context, R.drawable.iv_sub, TLObject.FLAG_14, true);
        f0(context, R.drawable.iv_super, 32768, true);
        vk9 vk9Var = new vk9(R.drawable.iv_quote, getResourceProvider(), context);
        this.y0 = vk9Var;
        vk9Var.setContentDescription(rf6.M0(2131745971, null));
        this.y0.setOnClickListener(new ik9(this, (byte) 12));
        LinearLayout linearLayout5 = this.m0;
        linearLayout5.addView(this.y0, g2i.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        vk9 vk9Var2 = new vk9(R.drawable.iv_button, getResourceProvider(), context);
        this.v0 = vk9Var2;
        vk9Var2.setContentDescription(rf6.M0(2131745539, null));
        this.v0.setOnClickListener(new ik9(this, b4));
        LinearLayout linearLayout6 = this.m0;
        linearLayout6.addView(this.v0, g2i.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.r0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.r0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.r0.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.r0, g2i.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        vk9 vk9Var3 = new vk9(R.drawable.media_link_24, getResourceProvider(), context);
        this.u0 = vk9Var3;
        vk9Var3.setContentDescription(rf6.M0(2131751667, null));
        this.u0.setOnClickListener(new ik9(this, (byte) 14));
        this.r0.addView(this.u0, g2i.r(38, 38, 16));
        vk9 vk9Var4 = new vk9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.w0 = vk9Var4;
        vk9Var4.setContentDescription(rf6.M0(2131754857, null));
        this.w0.setOnClickListener(new ik9(this, (byte) 15));
        this.r0.addView(this.w0, g2i.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.s0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.s0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.s0.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.s0, g2i.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        vk9 vk9Var5 = new vk9(R.drawable.iv_math, getResourceProvider(), context);
        this.x0 = vk9Var5;
        vk9Var5.d();
        arrayList.add(this.x0);
        this.x0.setContentDescription(rf6.M0(2131754859, null));
        this.x0.setOnClickListener(new ik9(this, (byte) 16));
        this.s0.addView(this.x0, g2i.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.q0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.q0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.q0.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.q0, 0, g2i.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        vk9 vk9Var6 = new vk9(0, getResourceProvider(), context);
        this.t0 = vk9Var6;
        vk9Var6.setImageDrawable(new sd(context));
        this.t0.setContentDescription(rf6.M0(2131755003, null));
        this.t0.setOnClickListener(new ik9(this, b));
        this.q0.addView(this.t0, g2i.r(38, 38, 16));
        wj3 wj3Var = new wj3(this, context, this.r != null ? R.drawable.input_done : p0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.C0 = wj3Var;
        wj3Var.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(ave.Je))));
        u8i.a(this.C0);
        this.e0.addView(this.C0, g2i.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.C0.setContentDescription(rf6.M0(2131745163, null));
        this.C0.setOnClickListener(new ik9(this, b2));
        this.C0.setOnLongClickListener(new lu(this, (byte) 14));
        wj3 wj3Var2 = this.C0;
        if (wj3Var2 != null) {
            wj3Var2.setLocked(q0());
        }
        this.S.setPadding(0, pm.m, 0, 0);
        l0();
        K0(0, false);
        M0();
        this.S.getViewTreeObserver().addOnGlobalFocusChangeListener(new x72(this, (byte) 2));
        N0();
        if (this.e) {
            this.T.H2();
            this.e = false;
        }
        tk9 tk9Var = this.S;
        this.fragmentView = tk9Var;
        return tk9Var;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.o5) {
            wj3 wj3Var = this.C0;
            if (wj3Var != null) {
                wj3Var.setLocked(q0());
            }
            N0();
        }
    }

    public final vk9 e0(int i, int i2, boolean z) {
        vk9 vk9Var = new vk9(i, getResourceProvider(), this.i0.getContext());
        if (z) {
            vk9Var.d();
            this.R.add(vk9Var);
        }
        vk9Var.setTag(Integer.valueOf(i2));
        vk9Var.setContentDescription(k0(i2));
        this.j0.add(vk9Var);
        LinearLayout linearLayout = this.i0;
        linearLayout.addView(vk9Var, g2i.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return vk9Var;
    }

    public final void f0(Context context, int i, int i2, boolean z) {
        vk9 vk9Var = new vk9(i, getResourceProvider(), context);
        if (z) {
            vk9Var.d();
            this.R.add(vk9Var);
        }
        vk9Var.setTag(Integer.valueOf(i2));
        vk9Var.setContentDescription(m0(i2));
        vk9Var.setOnClickListener(new v0(this, i2, (byte) 24));
        this.p0.add(vk9Var);
        LinearLayout linearLayout = this.m0;
        linearLayout.addView(vk9Var, g2i.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(boolean z) {
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U0, z ? 1.0f : 0.0f);
        this.T0 = ofFloat;
        ofFloat.addUpdateListener(new lk9(this, (byte) 1));
        this.T0.setInterpolator(t43.h);
        this.T0.setDuration(250L);
        this.T0.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        om9 om9Var = this.T;
        if (om9Var == null || !om9Var.y3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0() {
        FrameLayout.LayoutParams layoutParams;
        w34 w34Var = this.E0;
        if (w34Var == null || (layoutParams = (FrameLayout.LayoutParams) w34Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.S == null ? n0() : Math.max(n0(), ((r2.getMeasuredHeight() - this.S.getPaddingTop()) - pm.M(240.0f)) - this.X0)) - r1) * this.U0) + n0());
        if (layoutParams.height != round) {
            layoutParams.height = round;
            this.E0.setLayoutParams(layoutParams);
        }
    }

    public final void l0() {
        FrameLayout.LayoutParams layoutParams;
        w34 w34Var = this.E0;
        if (w34Var != null && (layoutParams = (FrameLayout.LayoutParams) w34Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.X0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.E0.setLayoutParams(layoutParams);
            }
        }
        j0();
        int max = Math.max(Math.max(this.H0, this.X0), this.Y0);
        this.T.setPadding(0, pm.M(60.0f), 0, pm.M(110.0f) + max);
        om9 om9Var = this.T;
        int i3 = this.X0;
        int i4 = this.Y0;
        int i5 = this.H0;
        om9Var.Z3 = i3;
        om9Var.a4 = i4;
        om9Var.b4 = i5;
        this.c0.setTranslationY(-max);
        this.V.setTranslationY(r0 + this.X0);
    }

    public final int n0() {
        Point point = pm.q;
        int i = point.x > point.y ? this.J0 : this.I0;
        return i <= 0 ? pm.M(200.0f) : i;
    }

    public final void o0(boolean z) {
        if (this.G0) {
            this.G0 = false;
            w34 w34Var = this.E0;
            if (w34Var != null) {
                w34Var.r(false);
                this.E0.y();
            }
        }
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        this.U0 = 0.0f;
        this.V0 = null;
        w34 w34Var2 = this.E0;
        if (w34Var2 != null) {
            w34Var2.setTranslationY(0.0f);
            this.E0.setVisibility(8);
        }
        if (this.F0 || this.H0 != 0) {
            this.F0 = false;
            this.H0 = 0;
            l0();
        }
        jz1 jz1Var = this.f0;
        if (jz1Var != null) {
            jz1Var.j(hz1.e, z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            byte b = 1;
            if (i == 21) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                om9 om9Var = this.T;
                Uri data = intent.getData();
                if (data == null) {
                    om9Var.getClass();
                    return;
                } else {
                    if (om9Var.getContext() != null) {
                        Utilities.e.b(new cj9(om9Var, data, b));
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                this.T.i2(intent.getData());
                return;
            }
        }
        super.onActivityResultFragment(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.G0;
        if (z2) {
            if (z2) {
                this.G0 = false;
                w34 w34Var = this.E0;
                if (w34Var != null) {
                    w34Var.r(false);
                    this.E0.y();
                }
                i0(false);
                return false;
            }
        } else {
            if (this.F0) {
                o0(true);
                return false;
            }
            if (!this.T.K2()) {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!z && !this.Z0) {
            z0();
            this.Z0 = true;
        }
        if (pm.S1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ma2 ma2Var = this.s;
        this.y = ma2Var.r;
        byte b = 0;
        ma2Var.e = false;
        ma2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.s2.setVisibility(4);
        I0();
        float f = z ? 0.0f : 1.0f;
        this.M = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.I = true;
        this.S.invalidate();
        ofFloat.addUpdateListener(new lk9(this, b));
        ofFloat.addListener(new j68((Object) this, (Object) runnable, (byte) 12));
        FrameLayout frameLayout = this.W;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.W;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -pm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property2, pm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<om9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.W;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -pm.M(16.0f)), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property4, pm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<om9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(t43.h);
        this.S.post(new mu(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.o5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        nk9 nk9Var;
        ws7.f(this.currentAccount).n(this, ws7.o5);
        if (!this.Z0) {
            z0();
            this.Z0 = true;
        }
        ok9 ok9Var = this.R0;
        if (ok9Var != null) {
            this.R0 = null;
            pm.h3(ok9Var);
        }
        w97 w97Var = this.S0;
        if (w97Var != null) {
            w97Var.g();
            this.S0 = null;
        }
        om9 om9Var = this.T;
        if (om9Var != null) {
            om9Var.L2();
        }
        o4f o4fVar = this.D0;
        if (o4fVar != null) {
            o4fVar.b();
        }
        super.onFragmentDestroy();
        w34 w34Var = this.E0;
        if (w34Var != null) {
            w34Var.z();
        }
        tk9 tk9Var = this.S;
        if (tk9Var == null || (nk9Var = this.L0) == null) {
            return;
        }
        tk9Var.r.remove(nk9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.X0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
        layoutParams.height = pm.M(68.0f) + this.X0;
        this.V.setLayoutParams(layoutParams);
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final qbg onInsetsInternal(View view, qbg qbgVar) {
        wx5 wx5Var;
        ut5 f = qbgVar.a.f(3);
        int i = qbgVar.a.f(8).d;
        this.Y0 = i;
        int i2 = i - f.d;
        boolean z = this.K0;
        boolean z2 = i2 > pm.M(20.0f);
        this.K0 = z2;
        if (z2 && i2 > pm.M(50.0f) && !pm.E && !pm.S1()) {
            Point point = pm.q;
            if (point.x > point.y) {
                this.J0 = i2;
                gg7.f1().edit().putInt("kbd_height_land3", this.J0).commit();
            } else {
                this.I0 = i2;
                gg7.f1().edit().putInt("kbd_height", this.I0).commit();
            }
        }
        if (this.K0 && !z && this.F0 && !this.G0) {
            o0(false);
        }
        if (!this.K0 && z && (wx5Var = this.B0) != null) {
            wx5Var.v();
            this.B0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return qbg.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = ave.X5;
            int themedColor = getThemedColor(i);
            int i2 = ave.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = ave.Je;
            int themedColor3 = getThemedColor(i3);
            if (this.d1 && themedColor == this.a1 && themedColor2 == this.b1 && themedColor3 == this.c1) {
                return;
            }
            this.d1 = true;
            this.a1 = themedColor;
            this.b1 = themedColor2;
            this.c1 = themedColor3;
            View view = this.U;
            if (view != null) {
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), ave.q1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.V;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.X;
            if (imageView != null) {
                imageView.setBackground(new yk9(ave.X(getThemedColor(i), ave.s(getThemedColor(i), getThemedColor(i2)), pm.M(22.0f), pm.M(22.0f))));
            }
            LinearLayout linearLayout = this.Y;
            if (linearLayout != null) {
                linearLayout.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.g0;
            if (imageView2 != null) {
                imageView2.setBackground(new yk9(ave.X(getThemedColor(i), ave.s(getThemedColor(i), getThemedColor(i2)), pm.M(22.0f), pm.M(22.0f))));
            }
            d79 d79Var = this.A0;
            if (d79Var != null) {
                d79Var.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.r0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.s0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.q0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i))));
            }
            wj3 wj3Var = this.C0;
            if (wj3Var != null) {
                wj3Var.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        om9 om9Var;
        int i;
        om9 om9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (om9Var2 = this.T) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (om9Var2.d2(i, i2)) {
                return;
            }
            om9Var2.post(new nl9(om9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (om9Var = this.T) == null || om9Var.f3()) {
            return;
        }
        om9Var.post(new v72(om9Var, (byte) 5));
    }

    public final boolean p0() {
        wu1 wu1Var;
        return this.r == null && (wu1Var = this.N) != null && wu1Var.f8();
    }

    public final boolean q0() {
        if (gg7.w1(this.currentAccount).I4() || zhf.h(this.currentAccount).p()) {
            return false;
        }
        om9 om9Var = this.T;
        return tn9.d(om9Var.w3, om9Var.x3);
    }

    public final void r0(Context context, View view) {
        wx5 wx5Var = this.B0;
        if (wx5Var != null) {
            wx5Var.v();
            this.B0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (gg7.w1(this.currentAccount).I4() || zhf.h(this.currentAccount).p()) ? false : true;
        final hm0 V2 = this.T.V2();
        final wx5 L = wx5.L(this, view);
        L.h0 = true;
        wx5 M = L.M();
        M.b(R.drawable.ic_ab_back, rf6.M0(2131753710, null), new po1(L, (byte) 7), false);
        M.k();
        M.i(V2 != null && (V2.b instanceof wkc), R.drawable.iv_h1, null, rf6.M0(2131753983, null), new Runnable(this) { // from class: mk9
            public final /* synthetic */ zk9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                wx5 wx5Var2 = L;
                hm0 hm0Var = V2;
                zk9 zk9Var = this.b;
                switch (b3) {
                    case 0:
                        zk9Var.T.h5(hm0Var, new wkc());
                        wx5Var2.v();
                        break;
                    case 1:
                        zk9Var.T.h5(hm0Var, new xkc());
                        wx5Var2.v();
                        break;
                    case 2:
                        zk9Var.T.h5(hm0Var, new ykc());
                        wx5Var2.v();
                        break;
                    case 3:
                        zk9Var.T.h5(hm0Var, new zkc());
                        wx5Var2.v();
                        break;
                    case 4:
                        zk9Var.T.h5(hm0Var, new alc());
                        wx5Var2.v();
                        break;
                    default:
                        zk9Var.T.h5(hm0Var, new blc());
                        wx5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        final byte b3 = 2;
        M.B().a.setTextSize(1, oia.S0 + 2);
        M.i(V2 != null && (V2.b instanceof xkc), R.drawable.iv_h2, null, rf6.M0(2131753982, null), new Runnable(this) { // from class: mk9
            public final /* synthetic */ zk9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                wx5 wx5Var2 = L;
                hm0 hm0Var = V2;
                zk9 zk9Var = this.b;
                switch (b32) {
                    case 0:
                        zk9Var.T.h5(hm0Var, new wkc());
                        wx5Var2.v();
                        break;
                    case 1:
                        zk9Var.T.h5(hm0Var, new xkc());
                        wx5Var2.v();
                        break;
                    case 2:
                        zk9Var.T.h5(hm0Var, new ykc());
                        wx5Var2.v();
                        break;
                    case 3:
                        zk9Var.T.h5(hm0Var, new zkc());
                        wx5Var2.v();
                        break;
                    case 4:
                        zk9Var.T.h5(hm0Var, new alc());
                        wx5Var2.v();
                        break;
                    default:
                        zk9Var.T.h5(hm0Var, new blc());
                        wx5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, oia.S0 + 1);
        M.i(V2 != null && (V2.b instanceof ykc), R.drawable.iv_h3, null, rf6.M0(2131753981, null), new Runnable(this) { // from class: mk9
            public final /* synthetic */ zk9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                wx5 wx5Var2 = L;
                hm0 hm0Var = V2;
                zk9 zk9Var = this.b;
                switch (b32) {
                    case 0:
                        zk9Var.T.h5(hm0Var, new wkc());
                        wx5Var2.v();
                        break;
                    case 1:
                        zk9Var.T.h5(hm0Var, new xkc());
                        wx5Var2.v();
                        break;
                    case 2:
                        zk9Var.T.h5(hm0Var, new ykc());
                        wx5Var2.v();
                        break;
                    case 3:
                        zk9Var.T.h5(hm0Var, new zkc());
                        wx5Var2.v();
                        break;
                    case 4:
                        zk9Var.T.h5(hm0Var, new alc());
                        wx5Var2.v();
                        break;
                    default:
                        zk9Var.T.h5(hm0Var, new blc());
                        wx5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, oia.S0);
        final byte b4 = 3;
        M.i(V2 != null && (V2.b instanceof zkc), R.drawable.iv_h4, null, rf6.M0(2131753980, null), new Runnable(this) { // from class: mk9
            public final /* synthetic */ zk9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                wx5 wx5Var2 = L;
                hm0 hm0Var = V2;
                zk9 zk9Var = this.b;
                switch (b32) {
                    case 0:
                        zk9Var.T.h5(hm0Var, new wkc());
                        wx5Var2.v();
                        break;
                    case 1:
                        zk9Var.T.h5(hm0Var, new xkc());
                        wx5Var2.v();
                        break;
                    case 2:
                        zk9Var.T.h5(hm0Var, new ykc());
                        wx5Var2.v();
                        break;
                    case 3:
                        zk9Var.T.h5(hm0Var, new zkc());
                        wx5Var2.v();
                        break;
                    case 4:
                        zk9Var.T.h5(hm0Var, new alc());
                        wx5Var2.v();
                        break;
                    default:
                        zk9Var.T.h5(hm0Var, new blc());
                        wx5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, oia.S0 - 1);
        final byte b5 = 4;
        M.i(V2 != null && (V2.b instanceof alc), R.drawable.iv_h5, null, rf6.M0(2131753979, null), new Runnable(this) { // from class: mk9
            public final /* synthetic */ zk9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b5;
                wx5 wx5Var2 = L;
                hm0 hm0Var = V2;
                zk9 zk9Var = this.b;
                switch (b32) {
                    case 0:
                        zk9Var.T.h5(hm0Var, new wkc());
                        wx5Var2.v();
                        break;
                    case 1:
                        zk9Var.T.h5(hm0Var, new xkc());
                        wx5Var2.v();
                        break;
                    case 2:
                        zk9Var.T.h5(hm0Var, new ykc());
                        wx5Var2.v();
                        break;
                    case 3:
                        zk9Var.T.h5(hm0Var, new zkc());
                        wx5Var2.v();
                        break;
                    case 4:
                        zk9Var.T.h5(hm0Var, new alc());
                        wx5Var2.v();
                        break;
                    default:
                        zk9Var.T.h5(hm0Var, new blc());
                        wx5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, oia.S0 - 2);
        final byte b6 = 5;
        M.i(V2 != null && (V2.b instanceof blc), R.drawable.iv_h6, null, rf6.M0(2131753978, null), new Runnable(this) { // from class: mk9
            public final /* synthetic */ zk9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b6;
                wx5 wx5Var2 = L;
                hm0 hm0Var = V2;
                zk9 zk9Var = this.b;
                switch (b32) {
                    case 0:
                        zk9Var.T.h5(hm0Var, new wkc());
                        wx5Var2.v();
                        break;
                    case 1:
                        zk9Var.T.h5(hm0Var, new xkc());
                        wx5Var2.v();
                        break;
                    case 2:
                        zk9Var.T.h5(hm0Var, new ykc());
                        wx5Var2.v();
                        break;
                    case 3:
                        zk9Var.T.h5(hm0Var, new zkc());
                        wx5Var2.v();
                        break;
                    case 4:
                        zk9Var.T.h5(hm0Var, new alc());
                        wx5Var2.v();
                        break;
                    default:
                        zk9Var.T.h5(hm0Var, new blc());
                        wx5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, oia.S0 - 3);
        boolean z2 = V2 != null && om9.H3(V2.b);
        xk9 xk9Var = new xk9(context, R.drawable.iv_h);
        xk9Var.a(z);
        int i = ave.A8;
        xk9Var.d = i;
        L.i(z2, 0, xk9Var, rf6.M0(2131753984, null), new y20(L, M, (byte) 10));
        L.B().a.setTypeface(pm.o());
        L.B().setPadding(pm.M(rf6.a0 ? 18.0f : 9.0f), 0, pm.M(rf6.a0 ? 9.0f : 18.0f), 0);
        L.i(V2 != null && (V2.b instanceof ilc), R.drawable.iv_text2, null, rf6.M0(2131753941, null), new hk9(this, V2, b5));
        L.i(V2 != null && (V2.b instanceof dkc), R.drawable.iv_quote, null, rf6.M0(2131753949, null), new hk9(this, V2, (byte) 5));
        boolean z3 = V2 != null && (V2.b instanceof mlc);
        xk9 xk9Var2 = new xk9(context, R.drawable.iv_pullquote);
        xk9Var2.a(z);
        xk9Var2.d = i;
        L.i(z3, 0, xk9Var2, rf6.M0(2131753950, null), new hk9(this, V2, b2));
        L.B().setPadding(pm.M(rf6.a0 ? 18.0f : 9.0f), 0, pm.M(rf6.a0 ? 9.0f : 18.0f), 0);
        L.i(V2 != null && (V2.b instanceof llc), R.drawable.iv_code, null, rf6.M0(2131754008, null), new hk9(this, V2, b3));
        boolean z4 = V2 != null && (V2.b instanceof tkc);
        xk9 xk9Var3 = new xk9(context, R.drawable.iv_footer);
        xk9Var3.a(z);
        xk9Var3.d = i;
        L.i(z4, 0, xk9Var3, rf6.M0(2131753985, null), new hk9(this, V2, b4));
        L.B().setPadding(pm.M(rf6.a0 ? 18.0f : 9.0f), 0, pm.M(rf6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.B0 = L;
    }

    public final void s0() {
        cm9 cm9Var = this.T.y3;
        if (cm9Var != null && cm9Var.w()) {
            v0();
        } else {
            new dj9(this.currentAccount, getResourceProvider(), new pk9(this, (byte) 0), getParentActivity()).show();
        }
    }

    public final void t0(z77 z77Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, z77 z77Var2, z77 z77Var3, nu1 nu1Var, boolean z, int i, int i2, v8a v8aVar, long j2) {
        int i3 = this.currentAccount;
        if (z77Var == null) {
            hba.Q(l5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, z77Var2, z77Var3, nu1Var, z, i, i2, v8aVar, 0L, j2, 0L);
            return;
        }
        l5 a = l5.a(i3);
        wu1 wu1Var = this.N;
        tq3 tq3Var = hba.M;
        if (arrayList.isEmpty()) {
            return;
        }
        trc trcVar = new trc();
        int i4 = 0;
        trcVar.rtl = false;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            wjc wjcVar = (wjc) obj;
            if (wjcVar != null) {
                trcVar.blocks.add(wjcVar);
            }
        }
        if (trcVar.blocks.isEmpty()) {
            return;
        }
        if (!arrayList2.isEmpty()) {
            trcVar.photos.addAll(arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            trcVar.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<wjc> arrayList5 = trcVar.blocks;
        int size2 = arrayList5.size();
        while (i4 < size2) {
            wjc wjcVar2 = arrayList5.get(i4);
            i4++;
            hba.j(wjcVar2, identityHashMap);
        }
        hba.B(a.a).u(z77Var, trcVar, arrayList4, wu1Var, false);
    }

    public final /* synthetic */ void u0() {
        if (zhf.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new gq8((e) this, 43, true));
    }

    public final void v0() {
        fm9 l2 = this.T.l2();
        if (l2 != null) {
            trc a = l2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            a1 a1Var = new a1(getParentActivity(), getResourceProvider());
            a1Var.k1(a);
            a1Var.e2 = new af2(l2, (byte) 20);
            a1Var.show();
        }
    }

    public final boolean w0(View view) {
        wu1 wu1Var = this.N;
        if (wu1Var != null && this.r == null && !wu1Var.f8() && this.T.p3() && !this.T.r3()) {
            if (!this.T.R3()) {
                O0();
                return false;
            }
            ArrayList<wjc> e3 = this.T.e3();
            if (!e3.isEmpty()) {
                w97 w97Var = this.S0;
                if (w97Var != null) {
                    w97Var.f(false);
                    this.S0 = null;
                }
                w97 w97Var2 = new w97(getParentActivity(), getResourceProvider());
                this.S0 = w97Var2;
                byte b = 5;
                w97Var2.setOnDismissListener(new of8(this, b));
                long a = this.N.a();
                z77 z77Var = this.N.K5;
                thc thcVar = new thc();
                thcVar.id = 0;
                thcVar.out = true;
                thcVar.peer_id = gg7.w1(this.currentAccount).C1(a);
                thcVar.from_id = gg7.w1(this.currentAccount).C1(zhf.h(this.currentAccount).e());
                thcVar.flags2 |= TLObject.FLAG_13;
                trc trcVar = new trc();
                thcVar.rich_message = trcVar;
                trcVar.blocks = e3;
                trcVar.photos = this.T.G2();
                thcVar.rich_message.documents = this.T.D2();
                if (z77Var != null && !z77Var.p) {
                    jhc jhcVar = new jhc();
                    jhcVar.flags |= 16;
                    jhcVar.reply_to_msg_id = z77Var.j1();
                    thcVar.reply_to = jhcVar;
                }
                z77 z77Var2 = new z77(this.currentAccount, thcVar, false, false);
                if (z77Var != null && !z77Var.p) {
                    z77Var2.C = z77Var;
                }
                z77Var2.B0 = true;
                z77Var2.d3 = Boolean.TRUE;
                z77Var2.o0(null);
                z77Var2.w1 = true;
                this.S0.r(zo6.t(z77Var2));
                this.C0.setScaleX(1.0f);
                this.C0.setScaleY(1.0f);
                bz1 s = this.S0.s(this.C0, true, new ik9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new yk9(ave.Z(pm.M(22.0f), getThemedColor(ave.xi))));
                    w97 w97Var3 = this.S0;
                    int M = pm.M(44.0f);
                    w97Var3.s0 = true;
                    w97Var3.b0 = M;
                }
                wx5 K = wx5.K(this, this.C0);
                boolean D = iif.D(this.N.h());
                if (this.N.T4()) {
                    K.b(R.drawable.msg_calendar2, rf6.M0(D ? 2131745037 : 2131745388, null), new uu((Object) this, a, (byte) 29), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, rf6.M0(2131745109, null), new jk9(this, b), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, rf6.M0(2131745106, null), new jk9(this, (byte) 6), false);
                }
                K.b0();
                this.S0.q(K);
                this.S0.show();
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                return true;
            }
        }
        return false;
    }

    public final void x0(int i, int i2) {
        om9 om9Var = this.T;
        om9Var.n4 = om9Var.V2();
        s12 s12Var = new s12(getParentActivity(), this, false, false, true, getResourceProvider());
        s12Var.g3 = new k49(this, s12Var, false, (byte) 4);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.C0();
        s12Var.X0(1, true);
        s12Var.Z(i);
        s12Var.y4 = new rk9(this, s12Var);
        s12Var.c1 = new rk9(this, s12Var);
        s12Var.b1 = new z72(this, s12Var, (byte) 1);
        s12Var.u0();
        if (i2 != 0) {
            s12Var.I0(i2);
        }
        s12Var.u(true, false);
        s12Var.show();
    }

    public final boolean z0() {
        Runnable runnable;
        if (this.N == null || this.r != null || !this.T.v2()) {
            return false;
        }
        trc n2 = this.Q ? null : this.T.n2();
        if (n2 == null && (runnable = this.P) != null) {
            runnable.run();
        }
        xr1 xr1Var = this.N.e0;
        if (n2 != null && !this.Q) {
            om9 om9Var = this.T;
            if (om9Var.p3() && !tn9.d(om9Var.w3, om9Var.x3) && xr1Var != null) {
                SpannableStringBuilder g = tn9.g(this.T.w3);
                wu1 wu1Var = xr1Var.H3;
                if (xr1Var.I0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                wx3.m(spannableStringBuilder, xr1Var.I0.getPaint().getFontMetricsInt(), false, null, 0);
                pn[] pnVarArr = (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class);
                if (pnVarArr != null) {
                    for (pn pnVar : pnVarArr) {
                        pnVar.applyFontMetrics(xr1Var.I0.getPaint().getFontMetricsInt(), en.f());
                    }
                }
                q69.c(spannableStringBuilder);
                if (wu1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    cw6.e0(xr1Var.U).W1(wu1Var.a(), wu1Var.U5(wu1Var.K5), charSequenceArr[0], cw6.e0(xr1Var.U).Z(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                xr1Var.setRichDraftPreview(null);
                if (xr1Var.I0.getText() != null) {
                    xr1Var.I0.getText().clear();
                }
                xr1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        cw6 mediaDataController = getMediaDataController();
        long a = this.N.a();
        wu1 wu1Var2 = this.N;
        mediaDataController.W1(a, wu1Var2.U5(wu1Var2.K5), "", null, null, null, null, 0L, false, false, n2);
        trc trcVar = n2;
        if (xr1Var == null) {
            return true;
        }
        xr1Var.setRichDraftPreview(trcVar);
        return true;
    }

    public zk9(Editable editable) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new jk9(this, (byte) 0);
        this.a = editable;
    }

    public zk9(String str) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new jk9(this, (byte) 0);
        this.f = str;
    }
}
