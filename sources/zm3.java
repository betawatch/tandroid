// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.LongSparseArray;
import android.util.Property;
import android.util.SparseArray;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class zm3 extends e implements uv7, vp4, kc4, cq6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final hj3 K4 = new hj3((byte) 1);
    public static float L4;
    public n02 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final kn0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final kn0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public tk3 C4;
    public nm3 D0;
    public tb2 D1;
    public boolean D2;
    public float D3;
    public final ArrayList D4;
    public boolean E0;
    public FrameLayout E1;
    public boolean E2;
    public boolean E3;
    public final RectF E4;
    public int F0;
    public FrameLayout F1;
    public boolean F2;
    public boolean F3;
    public final RectF F4;
    public hm3 G0;
    public jl3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public nqa H0;
    public ll3 H1;
    public tm3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public ql3 I0;
    public r7 I1;
    public ArrayList I2;
    public an I3;
    public boolean J;
    public an3 J0;
    public final TextPaint J1;
    public String J2;
    public lo J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public hl3 K1;
    public CharSequence K2;
    public tl3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public ana L2;
    public final il3 L3;
    public ValueAnimator M;
    public float M0;
    public hl3 M1;
    public zg3 M2;
    public final il3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public yd3 N3;
    public boolean O;
    public ub O0;
    public cn3 O1;
    public boolean O2;
    public fha O3;
    public boolean P;
    public g16 P0;
    public bn3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public vl3 Q0;
    public m9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public yn3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public z3f S1;
    public int S2;
    public final ewf S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final nk3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public hq2 V1;
    public int V2;
    public boolean V3;
    public n41 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final nk3 W3;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean Y;
    public int Y0;
    public ze Y1;
    public int Y2;
    public AnimatorSet Y3;
    public boolean Z;
    public boolean Z0;
    public boolean Z1;
    public int Z2;
    public boolean Z3;
    public final byte a;
    public boolean a0;
    public n38 a1;
    public boolean a2;
    public boolean a3;
    public db3 a4;
    public final fo0 b;
    public mm3 b0;
    public xi3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final fo0 c;
    public u4a c0;
    public xi3 c1;
    public TLObject c2;
    public zm3 c3;
    public ArrayList c4;
    public final fo0 d;
    public i4a d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final fo0 e;
    public sff e0;
    public boolean e1;
    public int e2;
    public tub e3;
    public CharSequence e4;
    public final fo0 f;
    public mm4 f0;
    public final ArrayList f1;
    public boolean f2;
    public vub f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public cg0 g3;
    public float g4;
    public final fo0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public sd0 h3;
    public boolean h4;
    public ym3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public r7 j0;
    public ff0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public r7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public ou5 k4;
    public du3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final fo0 n;
    public r7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public n41 n4;
    public r7 o0;
    public r7 o1;
    public boolean o2;
    public float o3;
    public int o4;
    public r7 p0;
    public r7 p1;
    public boolean p2;
    public boolean p3;
    public int p4;
    public r7 q0;
    public r7 q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final fo0 r;
    public r59 r0;
    public r7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final fo0 s;
    public a8 s0;
    public a8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public ym5 t0;
    public a8 t1;
    public String t2;
    public n41 t3;
    public int t4;
    public ym5 u0;
    public a8 u1;
    public final wl7 u2;
    public final cp u3;
    public final iu3 u4;
    public boolean v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final d75 v4;
    public final o0g w;
    public boolean w0;
    public a8 w1;
    public boolean w2;
    public boolean w3;
    public final d75 w4;
    public boolean x;
    public qu4 x0;
    public a8 x1;
    public boolean x2;
    public boolean x3;
    public final z65 x4;
    public int y;
    public qu4 y0;
    public a8 y1;
    public boolean y2;
    public boolean y3;
    public final kn0 y4;
    public v61 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final kn0 z4;

    public zm3(Bundle bundle) {
        super(bundle);
        kn0 kn0Var;
        kn0 kn0Var2;
        kn0 kn0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        h63 h63Var = h63.h;
        this.b = new fo0(1, this, h63Var, 350L, false);
        this.c = new fo0(2, this, h63Var, 350L, false);
        this.d = new fo0(3, this, h63Var, 350L, false);
        this.e = new fo0(4, this, h63Var, 350L, false);
        this.f = new fo0(5, this, h63Var, 350L, false);
        this.h = new fo0(6, this, h63Var, 350L, false);
        this.n = new fo0(7, this, h63Var, 350L, false);
        this.r = new fo0(8, this, h63Var, 350L, false);
        this.s = new fo0(9, this, h63Var, 350L, false);
        this.w = new o0g(new nk3(this, (byte) 7));
        this.y = -1;
        this.J = true;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.U = true;
        this.g0 = 1.0f;
        this.C0 = new UndoView[2];
        this.f1 = new ArrayList();
        this.k1 = new Paint();
        this.n1 = new ArrayList();
        new Paint(1);
        this.J1 = new TextPaint(1);
        this.Z1 = true;
        this.h2 = true;
        this.n2 = true;
        this.u2 = new wl7();
        this.N2 = new ArrayList();
        this.O2 = true;
        this.u3 = new cp((int[]) null);
        this.L3 = new il3(this, (byte) 0);
        this.M3 = new il3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = ue4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.S3 = new ewf(new as3((byte) 28), (HashSet) hashMap.get(Integer.valueOf(i2)), new xf(i2, (byte) 6));
        this.T3 = new nk3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new nk3(this, (byte) 9);
        this.X3 = -1;
        this.g4 = 1.0f;
        this.t4 = -1;
        ArrayList arrayList = new ArrayList();
        this.D4 = arrayList;
        RectF rectF = new RectF();
        this.E4 = rectF;
        RectF rectF2 = new RectF();
        this.F4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        z65 d = this.glassEngine.d(new hk3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            iu3 iu3Var = new iu3(false);
            this.u4 = iu3Var;
            d75 d75Var = new d75(d);
            this.w4 = d75Var;
            d75Var.f = d;
            d75Var.d = iu3Var;
            d75Var.e = -2;
            d75 d75Var2 = new d75(null);
            this.v4 = d75Var2;
            d75Var2.f = d;
            d75Var2.d = iu3Var;
            d75Var2.e = -3;
            kn0Var2 = new kn0(d75Var, d75Var, d75Var);
            this.A4 = kn0Var2;
            kn0Var2.k = true;
            int M = crh.e(262144) ? nm.M(8.0f) : nm.M(48.0f);
            kn0Var2.d = M;
            kn0Var2.e = M;
            kn0Var = new kn0(d75Var2, d75Var2, d75Var2);
            this.y4 = kn0Var;
            kn0Var.k = true;
            int M2 = nm.M(48.0f);
            kn0Var.d = M2;
            kn0Var.e = M2;
            kn0Var3 = new kn0(d75Var2, d75Var2, d75Var2);
            this.z4 = kn0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            kn0Var = new kn0(d, d, d);
            this.y4 = kn0Var;
            kn0Var2 = new kn0(d, d, d);
            this.A4 = kn0Var2;
            kn0Var3 = new kn0(d, d, d);
            this.z4 = kn0Var3;
        }
        kn0 kn0Var4 = new kn0(d, d, d);
        this.B4 = kn0Var4;
        c65 c65Var = this.glassEngine;
        kn0Var2.j = c65Var;
        kn0Var.j = c65Var;
        kn0Var3.j = c65Var;
        kn0Var4.j = c65Var;
    }

    public static void F4(j5 j5Var) {
        SharedPreferences.Editor editor;
        int i = j5Var.a;
        boolean[] zArr = J4;
        if (zArr[i]) {
            return;
        }
        gj7 w1 = gj7.w1(i);
        byte b = 7;
        byte b2 = 1;
        byte b3 = 0;
        if (w1.p2 == 0 && !w1.getUserConfig().W) {
            SharedPreferences sharedPreferences = gj7.w1(w1.currentAccount).c4;
            if (sharedPreferences.contains("EnableGroup")) {
                boolean z = sharedPreferences.getBoolean("EnableGroup", true);
                editor = sharedPreferences.edit();
                if (!z) {
                    editor.putInt("EnableGroup2", ConnectionsManager.DEFAULT_DATACENTER_ID);
                    editor.putInt("EnableChannel2", ConnectionsManager.DEFAULT_DATACENTER_ID);
                }
                editor.remove("EnableGroup").commit();
            } else {
                editor = null;
            }
            if (sharedPreferences.contains("EnableAll")) {
                boolean z2 = sharedPreferences.getBoolean("EnableAll", true);
                if (editor == null) {
                    editor = sharedPreferences.edit();
                }
                if (!z2) {
                    editor.putInt("EnableAll2", ConnectionsManager.DEFAULT_DATACENTER_ID);
                }
                editor.remove("EnableAll").commit();
            }
            if (editor != null) {
                editor.commit();
            }
            w1.p2 = 4;
            for (int i2 = 0; i2 < 3; i2++) {
                ukd ukdVar = new ukd();
                if (i2 == 0) {
                    ukdVar.peer = new d5c(b2);
                } else if (i2 == 1) {
                    ukdVar.peer = new d5c((byte) 2);
                } else {
                    ukdVar.peer = new d5c(b3);
                }
                w1.getConnectionsManager().sendRequest(ukdVar, new ie7(w1, i2, b2));
            }
            w1.getConnectionsManager().sendRequest(new hkd((byte) 9), new ld7(w1, b));
        }
        if (!w1.getUserConfig().X && !w1.q2) {
            w1.q2 = true;
            w1.getConnectionsManager().sendRequest(new pkd(), new ld7(w1, (byte) 14));
        }
        w1.i3(0, 0, 100, true, null);
        if (w1.s.isEmpty() && !TextUtils.isEmpty(w1.z3)) {
            cvd cvdVar = new cvd();
            cvdVar.referer = w1.z3;
            w1.getConnectionsManager().sendRequest(cvdVar, new ld7(w1, (byte) 6));
        }
        w1.t3(0, b6f.h(i).f(), false);
        hx2.r(i).f();
        sy6.e0(i).x(false);
        nm.i3(new ed3(j5Var, b), 200L);
        Iterator it = w1.E3.iterator();
        while (it.hasNext()) {
            sy6.e0(i).f1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public static void J3(yv1 yv1Var, xa7 xa7Var) {
        if (xa7Var == null || !xa7Var.B2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(xa7Var.z) ? xa7Var.z : xa7Var.v;
            CharSequence z1 = nm.z1(charSequence, xa7Var.b2, null);
            if (z1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) z1;
                at4[] at4VarArr = (at4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), at4.class);
                if (at4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(at4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(at4VarArr[0]);
                    for (int i = 1; i < at4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(at4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(at4VarArr[i]);
                        if (spanStart2 != spanEnd) {
                            if (spanStart2 > spanEnd) {
                                for (int i2 = spanEnd; i2 <= spanStart2; i2++) {
                                    if (Character.isWhitespace(spannableStringBuilder.charAt(i2))) {
                                    }
                                }
                            }
                        }
                        spanEnd = spanStart3;
                    }
                    yv1Var.Yb(xa7Var.Q1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public static xi3 u3(ym3 ym3Var) {
        vm3 vm3Var = ym3Var.a;
        for (int i = 0; i < vm3Var.getChildCount(); i++) {
            View childAt = vm3Var.getChildAt(i);
            if (childAt instanceof xi3) {
                xi3 xi3Var = (xi3) childAt;
                if (xi3Var.V()) {
                    return xi3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        tl3 tl3Var = this.K3;
        if (tl3Var == null || !tl3Var.c()) {
            return 0.0f;
        }
        return this.K3.e;
    }

    public final void A4() {
        gj7.w1(this.currentAccount).C4(0L, "PREMIUM_CHRISTMAS");
        y5();
        n41 G = u41.b0(this).G(R.raw.gift, 4, ki6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0308  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A5(boolean z, boolean z2) {
        ?? r5;
        int K0;
        ni7 ni7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.D0 == null || this.inPreviewMode || this.v3) {
            return;
        }
        tl3 tl3Var = this.K3;
        if (tl3Var == null || !tl3Var.c()) {
            g16 g16Var = this.P0;
            String str = null;
            if (g16Var != null) {
                g16Var.v();
                this.P0 = null;
            }
            ArrayList V0 = getMessagesController().V0();
            int size = V0.size();
            fo0 fo0Var = this.r;
            boolean z6 = false;
            if (size <= 1) {
                r5 = 0;
                if (this.D0.getVisibility() != 8) {
                    this.D0.setIsEditing(false);
                    l5(false);
                    this.s3 = false;
                    if (this.r3) {
                        this.r3 = false;
                        this.i0[0].setTranslationX(0.0f);
                        this.i0[1].setTranslationX(r2[0].getMeasuredWidth());
                    }
                    if (this.i0[0].h != this.D0.getDefaultTabId()) {
                        this.i0[0].h = this.D0.getDefaultTabId();
                        gl3 gl3Var = this.i0[0].d;
                        gl3Var.h = 0;
                        gl3Var.f();
                        ym3 ym3Var = this.i0[0];
                        ym3Var.s = this.W0;
                        ym3Var.d.f();
                    }
                    this.i0[1].setVisibility(8);
                    ym3 ym3Var2 = this.i0[1];
                    ym3Var2.h = 0;
                    gl3 gl3Var2 = ym3Var2.d;
                    gl3Var2.h = 0;
                    gl3Var2.f();
                    ym3 ym3Var3 = this.i0[1];
                    ym3Var3.s = this.W0;
                    ym3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.a4 != null) ? false : z2;
                        if (!this.v3) {
                            fo0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        ym3[] ym3VarArr = this.i0;
                        if (i >= ym3VarArr.length) {
                            break;
                        }
                        ym3 ym3Var4 = ym3VarArr[i];
                        if (ym3Var4.s == 0 && ym3Var4.w == 2 && F3() && ((K0 = this.i0[i].c.K0()) == 0 || K0 == 1)) {
                            this.i0[i].c.g1(1, (int) this.R);
                        }
                        this.i0[i].a.setScrollingTouchSlop(0);
                        this.i0[i].a.requestLayout();
                        this.i0[i].requestLayout();
                        i++;
                    }
                    this.D0.P = -1;
                    r5 = 0;
                }
            } else if (z || this.D0.getVisibility() != 0) {
                boolean z8 = this.D0.getVisibility() != 0 ? false : z2;
                this.x = true;
                boolean isEmpty = this.D0.h.isEmpty();
                if (this.fragmentView != null) {
                    boolean z9 = (this.isPaused || this.a4 != null) ? false : z2;
                    if (!this.v3) {
                        fo0Var.a(this.x, z9);
                    }
                }
                int currentTabId = this.D0.getCurrentTabId();
                int currentTabStableId = this.D0.getCurrentTabStableId();
                if (currentTabId == this.D0.getDefaultTabId() || currentTabId < V0.size()) {
                    objArr = false;
                } else {
                    this.D0.P = -1;
                    objArr = true;
                }
                nm3 nm3Var = this.D0;
                nm3Var.h.clear();
                nm3Var.o0.clear();
                nm3Var.q0.clear();
                nm3Var.r0.clear();
                nm3Var.s0.clear();
                nm3Var.t0.clear();
                nm3Var.Q = 0;
                int size2 = V0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((ni7) V0.get(i2)).d()) {
                        this.D0.b(i2, 0, ki6.M0(2131750730, str), null, false, true, ((ni7) V0.get(i2)).p);
                        z5 = z6;
                    } else {
                        ni7 ni7Var2 = (ni7) V0.get(i2);
                        z5 = z6;
                        this.D0.b(i2, ni7Var2.o, ni7Var2.b, ni7Var2.c, ni7Var2.n, false, ((ni7) V0.get(i2)).p);
                    }
                    i2++;
                    z6 = z5;
                    str = null;
                }
                boolean z10 = z6;
                if (currentTabStableId >= 0) {
                    if (objArr != false && !this.D0.k(currentTabStableId)) {
                        while (true) {
                            if (currentTabId < 0) {
                                currentTabId = z10 ? 1 : 0;
                                break;
                            }
                            nm3 nm3Var2 = this.D0;
                            if (nm3Var2.k(nm3Var2.p0.get(currentTabId, -1))) {
                                break;
                            } else {
                                currentTabId--;
                            }
                        }
                    }
                    if (this.D0.p0.get(this.i0[z10 ? 1 : 0].h, -1) != currentTabStableId) {
                        this.i0[z10 ? 1 : 0].h = currentTabId;
                        isEmpty = true;
                    }
                }
                int i3 = z10 ? 1 : 0;
                while (true) {
                    ym3[] ym3VarArr2 = this.i0;
                    if (i3 >= ym3VarArr2.length) {
                        break;
                    }
                    if (ym3VarArr2[i3].h >= V0.size()) {
                        this.i0[i3].h = V0.size() - 1;
                    }
                    this.i0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                nm3 nm3Var3 = this.D0;
                nm3Var3.J.setItemAnimator(z8 ? nm3Var3.x0 : null);
                nm3Var3.M.f();
                if (isEmpty) {
                    v5(z10);
                }
                nm3 nm3Var4 = this.D0;
                int currentTabId2 = nm3Var4.getCurrentTabId();
                ArrayList arrayList = nm3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((wk4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((wk4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    nm3 nm3Var5 = this.D0;
                    ArrayList arrayList2 = nm3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        nm3Var5.i((wk4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            x5(r5);
            int i5 = this.i0[r5].s;
            if ((i5 == 7 || i5 == 8) && (ni7Var = getMessagesController().Q[i5 - 7]) != null) {
                for (int i6 = 0; i6 < V0.size(); i6++) {
                    ni7 ni7Var3 = (ni7) V0.get(i6);
                    if (ni7Var3 == null || ni7Var3.a != ni7Var.a) {
                    }
                }
                z3 = false;
                v5(false);
                N5(-1, this.D0.getVisibility() != 0 ? z3 : true);
            }
            z3 = false;
            N5(-1, this.D0.getVisibility() != 0 ? z3 : true);
        }
    }

    public final float B3() {
        return -nm.Y1(this.b.e, nm.M(4.0f), nm.M(48.0f));
    }

    public final /* synthetic */ void B4() {
        gj7.w1(this.currentAccount).C4(0L, "PREMIUM_RESTORE");
        y5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        hm3 hm3Var;
        boolean z4;
        sff sffVar;
        if (!this.v3 || this.q2 || (hm3Var = this.G0) == null) {
            return;
        }
        ArrayList<km4> currentSearchFilters = hm3Var.getCurrentSearchFilters();
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        for (int i = 0; i < currentSearchFilters.size(); i++) {
            if (currentSearchFilters.get(i).a()) {
                z6 = true;
            } else if (currentSearchFilters.get(i).d == 4) {
                z7 = true;
            } else if (currentSearchFilters.get(i).d == 6) {
                z8 = true;
            } else if (currentSearchFilters.get(i).d == 7) {
                z5 = true;
            }
        }
        if (z5) {
            z2 = false;
        }
        boolean z9 = !(arrayList == null || arrayList.isEmpty()) || !(arrayList2 == null || arrayList2.isEmpty()) || z2;
        if ((z6 || z9 || !z) && z9) {
            if (arrayList == null || arrayList.isEmpty() || z7) {
                arrayList = null;
            }
            if (arrayList2 == null || arrayList2.isEmpty() || z8) {
                arrayList2 = null;
            }
            if (arrayList != null || arrayList2 != null || z2) {
                this.f0.M1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.f0.M1(null, null, false);
                }
                if (!z3) {
                    this.f0.getAdapter().f();
                }
                sffVar = this.e0;
                if (sffVar != null) {
                    sffVar.c(z4, true);
                }
                this.f0.setEnabled(z4);
                this.s.a(z4, true);
            }
        }
        z4 = false;
        if (!z4) {
        }
        if (!z3) {
        }
        sffVar = this.e0;
        if (sffVar != null) {
        }
        this.f0.setEnabled(z4);
        this.s.a(z4, true);
    }

    public final deb C3() {
        return getMessagesController().S1();
    }

    public final /* synthetic */ void C4() {
        gj7.w1(this.currentAccount).C4(0L, this.F3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        y5();
    }

    public final void C5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        qu4 qu4Var = this.x0;
        if (qu4Var != null) {
            qu4Var.setTranslationY(f);
        }
        qu4 qu4Var2 = this.y0;
        if (qu4Var2 != null) {
            qu4Var2.setTranslationY(f - nm.M(52.0f));
            ym5 ym5Var = this.t0;
            if (ym5Var != null) {
                ym5Var.setTranslationY(f - nm.M(52.0f));
            }
        }
    }

    public final UndoView D3() {
        q3();
        UndoView[] undoViewArr = this.C0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            sm3 sm3Var = (sm3) this.fragmentView;
            sm3Var.removeView(undoViewArr[0]);
            sm3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final /* synthetic */ void D4() {
        gj7.w1(this.currentAccount).C4(0L, "USERPIC_SETUP");
        y5();
    }

    public final void D5(boolean z) {
        boolean z2 = this.q2;
        boolean z3 = (!z2 || this.W0 == 10) && this.b3 == 0 && this.d3 == 0 && !this.inPreviewMode && (!this.o2 || z2) && !this.d4;
        qu4 qu4Var = this.x0;
        if (qu4Var != null) {
            qu4Var.e(z3, z);
        }
        qu4 qu4Var2 = this.y0;
        if (qu4Var2 != null) {
            qu4Var2.e(z3, z);
        }
    }

    public final ni7 E3() {
        ym3[] ym3VarArr = this.i0;
        if (ym3VarArr != null && ym3VarArr[0] != null) {
            ArrayList V0 = getMessagesController().V0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < V0.size()) {
                return (ni7) V0.get(i);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E4() {
        boolean e;
        int i;
        int size;
        int i2;
        int i3;
        float f;
        int i4;
        ym3 ym3Var;
        if (this.W0 != 0) {
            return;
        }
        nk3 nk3Var = this.T3;
        nm.r(nk3Var);
        nm.i3(nk3Var, 500L);
        ym3[] ym3VarArr = this.i0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        vm3 vm3Var = (ym3VarArr == null || (ym3Var = ym3VarArr[0]) == null) ? null : ym3Var.a;
        if (nm.S1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).u0;
        }
        ewf ewfVar = this.S3;
        if (vm3Var != null && !this.v3 && vm3Var.getScrollState() == 0) {
            di9 di9Var = ue4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof dq6) && ((dq6) eVar).k0() == this) {
                        e = ue4.e(eVar) && !ue4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = vm3Var.getPaddingTop() + this.R;
                            float height = vm3Var.getHeight() - vm3Var.getPaddingBottom();
                            i = 0;
                            while (i < vm3Var.getChildCount()) {
                                View childAt = vm3Var.getChildAt(i);
                                if ((childAt instanceof xi3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((xi3) childAt).getDialogId();
                                    yxb yxbVar = (yxb) getMessagesController().W.f(dialogId);
                                    if (yxbVar != null && yxbVar.unread_count > 0) {
                                        f = height;
                                        if (pe2.V(getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                            int i6 = yxbVar.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().X.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    xa7 xa7Var = (xa7) obj;
                                                    if (xa7Var.j1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, xa7Var.j1());
                                                    } else {
                                                        i4 = i5;
                                                    }
                                                    i5 = i4;
                                                }
                                            }
                                            i3 = i5;
                                            long y = (long) childAt.getY();
                                            long[] jArr = new long[3];
                                            jArr[i3] = dialogId;
                                            jArr[1] = i6;
                                            jArr[2] = y;
                                            arrayList.add(jArr);
                                        } else {
                                            i3 = i5;
                                        }
                                        i++;
                                        height = f;
                                        i5 = i3;
                                    }
                                }
                                i3 = i5;
                                f = height;
                                i++;
                                height = f;
                                i5 = i3;
                            }
                            int i8 = i5;
                            Object obj2 = ewfVar.b;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) ewfVar.e).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    ewfVar.g(uptimeMillis, jArr3);
                                }
                                String str = jArr2[i8] + ":" + jArr2[1];
                                if (jArr3 == null || jArr3[2] != jArr2[2]) {
                                    jArr3 = new long[4];
                                    jArr3[i8] = jArr2[i8];
                                    jArr3[1] = jArr2[1];
                                    jArr3[2] = jArr2[2];
                                    jArr3[3] = uptimeMillis;
                                }
                                linkedHashMap.put(str, jArr3);
                            }
                            ewfVar.w();
                            ewfVar.e = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = ue4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = vm3Var.getPaddingTop() + this.R;
                float height2 = vm3Var.getHeight() - vm3Var.getPaddingBottom();
                i = 0;
                while (i < vm3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = ewfVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                ewfVar.w();
                ewfVar.e = linkedHashMap2;
                return;
            }
        }
        ewfVar.w();
    }

    public final void E5(boolean z, boolean z2) {
        boolean z3;
        if (this.r0 != null) {
            r7 r7Var = this.q0;
            if (r7Var == null || r7Var.getVisibility() != 0) {
                int i = 0;
                while (true) {
                    if (i >= getDownloadController().K.size()) {
                        z3 = false;
                        break;
                    } else {
                        if (getFileLoader().V(((xa7) getDownloadController().K.get(i)).W0())) {
                            z3 = true;
                            break;
                        }
                        i++;
                    }
                }
                if (getDownloadController().M.size() > 0 || z3 || (this.k0.getVisibility() == 0 && this.k0.getAlpha() == 1.0f && !z2)) {
                    this.m0 = true;
                } else {
                    this.m0 = false;
                }
                a3();
                boolean z4 = a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i2 = this.i2;
                boolean z5 = i2 == 3 || i2 == 5;
                this.s0.setSubtext(ki6.M0(z4 ? z5 ? 2131748247 : 2131748246 : 2131748245, null));
                this.r0.b(z4, z5, z);
            }
        }
    }

    @Override // cq6
    public final d75 F() {
        return this.w4;
    }

    public final boolean F3() {
        if (this.q2 || this.W0 != 0 || this.d3 != 0 || this.b3 != 0) {
            return false;
        }
        gj7 messagesController = getMessagesController();
        messagesController.getClass();
        return fna.m1 && messagesController.W.f(2305843009213693953L) != null;
    }

    public final void F5() {
        if (!this.x3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.b3 == 0 && this.d3 == 0) ? aje.p8 : aje.I8);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = aje.s8;
        aVar.M(ro2.f(this.C1, themedColor, getThemedColor(i)), false);
        this.actionBar.M(ro2.f(this.C1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.L(ro2.f(this.C1, getThemedColor((this.b3 == 0 && this.d3 == 0) ? aje.n8 : aje.H8), getThemedColor(aje.t8)), false);
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            mm3 mm3Var = this.b0;
            fo0 fo0Var = this.b;
            mm3Var.setBlurredBackgroundVisibility(fo0Var.e);
            float a = qkh.a(fo0Var.e);
            cg0 cg0Var = this.g3;
            if (cg0Var != null) {
                cg0Var.setScaleX(a);
                this.g3.setScaleY(a);
                this.g3.setAlpha(a);
                this.g3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.z0 != null) {
                float V1 = nm.V1(0.9f, 1.0f, a);
                this.z0.setScaleX(V1);
                this.z0.setScaleY(V1);
                this.z0.setAlpha(a);
                this.z0.setVisibility(a > 0.0f ? 0 : 8);
                this.A0.setAlpha(a);
                this.A0.setVisibility(a > 0.0f ? 0 : 8);
                return;
            }
            return;
        }
        if (i == 2) {
            f3();
            h3();
            return;
        }
        if (i == 3) {
            d3();
            return;
        }
        if (i == 4) {
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
                return;
            }
            return;
        }
        if (i == 5) {
            c3();
            return;
        }
        if (i == 6) {
            f3();
            h3();
        } else {
            if (i == 7) {
                Y2();
                return;
            }
            if (i == 8) {
                X2();
                i3();
            } else if (i == 9) {
                i3();
            }
        }
    }

    public final boolean G3() {
        ArrayList arrayList = this.I2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final void G4(long j) {
        long j2 = j;
        yxb yxbVar = (yxb) getMessagesController().W.f(j2);
        int i = 0;
        if (yxbVar instanceof jyb) {
            ArrayList arrayList = (ArrayList) getMessagesController().x.f(yxbVar.community_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                G4(((yxb) obj).id);
            }
            return;
        }
        int i2 = -1;
        if ((!this.actionBar.D() || this.actionBar.E(null)) && P4(this.i0[0], yxbVar)) {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.W1.size()) {
                        break;
                    }
                    if (((yxb) this.W1.get(i3)).id == j2) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
                if (i2 < 0) {
                    c5(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().z2(j2) || getMessagesController().G2(j2)) {
            gj7 messagesController = getMessagesController();
            xl7 messagesStorage = messagesController.getMessagesStorage();
            cg7 cg7Var = new cg7(messagesController, j2);
            is3 is3Var = messagesStorage.a;
            ng2 ng2Var = new ng2((Object) messagesStorage, j2, (Object) cg7Var, (byte) 5);
            j2 = j2;
            is3Var.b(ng2Var);
        }
        getMessagesController().B3(j2, 0L);
        gj7 messagesController2 = getMessagesController();
        int i5 = yxbVar.top_message;
        messagesController2.w3(j2, i5, i5, yxbVar.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5() {
        ana anaVar;
        jl3 jl3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (jl3Var == null) {
            if (this.W0 == 10) {
                I3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        H5();
        if (arrayList.isEmpty()) {
            String M0 = ki6.M0((this.W0 == 3 && this.k2 == null) ? 2131750493 : 2131745225, null);
            boolean z = this.Z3;
            boolean isEmpty = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.S(M0, true, 350L, h63.h);
            }
            if (this.G1.getTag() != null) {
                this.G1.R0(false, false, false);
                this.G1.W();
                this.G1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.G1.getTag() == null) {
                if (!G3() && this.J2 == null) {
                    this.G1.setFieldText("");
                }
                this.G1.setTag(1);
                if (!this.f4 && (anaVar = this.L2) != null) {
                    this.f4 = true;
                    String M02 = ki6.M0(2131744985, null);
                    anaVar.j();
                    anaVar.J = M02;
                    ((hua) anaVar.a[0].f).l(M02, false);
                    i7a i7aVar = new i7a(anaVar, (byte) 18);
                    anaVar.K = i7aVar;
                    nm.i3(i7aVar, 1000L);
                }
            }
            this.H1.g(Math.max(1, arrayList.size()), true);
            int i = this.X0 + (!TextUtils.isEmpty(this.G1.getFieldText()) ? 1 : 0);
            int size = arrayList.size();
            int i2 = 0;
            long j = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long longValue = ((Long) obj).longValue();
                long Q1 = getMessagesController().Q1(longValue);
                if (Q1 <= 0 && longValue > 0) {
                    Q1 = fj3.j(getMessagesController().T2(longValue));
                }
                j += Q1;
            }
            this.H1.i(i, j, true);
            this.G1.Q2();
            boolean z2 = this.Z3;
            boolean isEmpty2 = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(ki6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.S(ki6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, h63.h);
            }
        }
        this.Z3 = arrayList.isEmpty();
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().z2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof xi3) {
                ((xi3) view).c0(false, true);
            } else if (view instanceof t39) {
                ((t39) view).v(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof xi3) {
            ((xi3) view).c0(true, true);
        } else if (view instanceof t39) {
            ((t39) view).v(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H3(boolean z) {
        boolean z2;
        this.actionBar.C();
        this.N2.clear();
        ff0 ff0Var = this.j1;
        if (ff0Var != null) {
            ff0Var.c(true, 0.0f);
        }
        nm3 nm3Var = this.D0;
        if (nm3Var != null) {
            nm3Var.c(aje.E8, aje.C8, aje.D8, aje.F8, aje.X5);
        }
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.A3 = null;
        }
        if (this.z3 == 0.0f) {
            return;
        }
        e5(-x3());
        byte b = 0;
        int i = 0;
        while (true) {
            ym3[] ym3VarArr = this.i0;
            if (i >= ym3VarArr.length) {
                break;
            }
            ym3 ym3Var = ym3VarArr[i];
            if (ym3Var != null) {
                ym3Var.a.P0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, nm.M((this.O ? 81 : 0) + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new pk3(this, max, (byte) 1));
        this.A3.addListener(new cm3(this, max, b));
        this.A3.setInterpolator(h63.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                ni7 ni7Var = (ni7) arrayList.get(i2);
                hk4.H0(ni7Var, ni7Var.g, ni7Var.b, ni7Var.c, ni7Var.n, ni7Var.m, ni7Var.h, ni7Var.i, ni7Var.j, false, false, true, true, false, this, null);
                i2++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.e1) {
            getMessagesController().E4(this.b3, 0L, null);
            z2 = 0;
            this.e1 = false;
        } else {
            z2 = 0;
        }
        x5(true);
        if (this.i0 != null) {
            int i3 = z2;
            while (true) {
                ym3[] ym3VarArr2 = this.i0;
                if (i3 >= ym3VarArr2.length) {
                    break;
                }
                ym3VarArr2[i3].d.L = z2;
                i3++;
            }
        }
        int i4 = gj7.A5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        O5(196608 | i5, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (pe2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H4(tub tubVar, qzc qzcVar) {
        Boolean bool;
        Boolean bool2;
        if (tubVar != null) {
            boolean V = pe2.V(tubVar);
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || tubVar.creator) && ((bool2 = this.K.bot_participant) == null || !bool2.booleanValue() || getMessagesController().D2(tubVar, qzcVar) || pe2.b(tubVar)))) {
                Boolean bool3 = this.K.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.K.forum;
                if ((bool4 == null || bool4.booleanValue() == pe2.c0(tubVar)) && ((this.K.user_admin_rights == null || getMessagesController().H3(tubVar, getUserConfig().f(), this.K.user_admin_rights)) && (this.K.bot_admin_rights == null || getMessagesController().H3(tubVar, qzcVar, this.K.bot_admin_rights) || pe2.w(4, tubVar)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void H5() {
        ana anaVar = this.L2;
        if (anaVar != null) {
            int i = this.currentAccount;
            anaVar.h(i);
            anaVar.d = b6f.h(j5.a(i).a).e();
            ArrayList arrayList = anaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            wz3 wz3Var = anaVar.a[0];
            if (anaVar.b == 1) {
                ((hua) wz3Var.e).l(anaVar.c(wz3Var), false);
            }
        }
    }

    public final void I2(km4 km4Var) {
        hm3 hm3Var;
        if (!this.v3 || (hm3Var = this.G0) == null) {
            return;
        }
        ArrayList arrayList = hm3Var.G0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (km4Var.b((km4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(km4Var);
        mm3 mm3Var = this.b0;
        mm3Var.K.add(km4Var);
        mm3Var.N = r1.size() - 1;
        mm3Var.f();
        this.b0.r.getText().clear();
        B5(true, null, null, false, true);
    }

    public final void I3(boolean z) {
        if (this.K3.c()) {
            z = true;
        }
        if (z && this.g2) {
            return;
        }
        this.d4 = z;
        D5(true);
        if (z) {
            ym5 ym5Var = this.t0;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            ym5 ym5Var2 = this.u0;
            if (ym5Var2 != null) {
                ym5Var2.f(true);
            }
        }
    }

    public final boolean I4(qzc qzcVar) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (qzcVar == null || n6f.B(qzcVar) || n6f.z(qzcVar)) {
            return false;
        }
        Boolean bool = tL_requestPeerTypeUser.bot;
        if (bool != null && bool.booleanValue() != qzcVar.bot) {
            return false;
        }
        Boolean bool2 = tL_requestPeerTypeUser.premium;
        return bool2 == null || bool2.booleanValue() == qzcVar.premium;
    }

    public final void I5(boolean z) {
        boolean z2;
        if (this.p0 == null) {
            return;
        }
        ArrayList arrayList = getDownloadController().K;
        int size = arrayList.size();
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z2 = false;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            xa7 xa7Var = (xa7) obj;
            if (xa7Var.I0() != null && xa7Var.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        ArrayList arrayList2 = getDownloadController().L;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i2);
            i2++;
            xa7 xa7Var2 = (xa7) obj2;
            if (xa7Var2.I0() != null && xa7Var2.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().T3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    @Override // vp4
    public final List J() {
        return Arrays.asList(new up4(ki6.M0(2131751571, null)), new up4(ki6.M0(2131751999, null), new bk3(this, (byte) 28)), new up4(ki6.M0(2131751572, null), new bk3(this, (byte) 29)));
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && ix7.A0(parentActivity)) {
                if (z) {
                    showDialog(new ix7(parentActivity, !nuh.a(), new ok3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ze zeVar = qk.v(parentActivity, new ak3(this, b)).a;
                    this.Y1 = zeVar;
                    showDialog(zeVar);
                    return;
                } else {
                    arrayList.add("android.permission.READ_CONTACTS");
                    arrayList.add("android.permission.WRITE_CONTACTS");
                    arrayList.add("android.permission.GET_ACCOUNTS");
                }
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 33) {
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_IMAGES");
                }
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_VIDEO");
                }
                if (parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            } else if ((i <= 28 || y21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (!arrayList.isEmpty()) {
                try {
                    parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
                } catch (Exception unused) {
                }
            } else if (this.E0) {
                this.E0 = false;
                m5();
            }
        }
    }

    public final void J4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        dz0 j = vs8.j(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().P != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, fna.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? ki6.M0(2131748321, null) : null, ki6.M0(fna.m1 ? 2131746810 : 2131748966, null)};
        s40 s40Var = new s40(this, b);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = s40Var;
        showDialog(j);
    }

    public final void J5(qzc qzcVar, boolean z) {
        an anVar;
        ql3 ql3Var = this.I0;
        byte b = 0;
        an anVar2 = null;
        if (ql3Var != null && (anVar = ql3Var.e0) != null && ql3Var.u0 != null) {
            Long h = n6f.h(qzcVar);
            if (h != null) {
                boolean z2 = qzcVar.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                anVar.j(h.longValue(), z);
                anVar.m(z2, z);
            } else {
                if (qzcVar != null) {
                    gj7.w1(ql3Var.f);
                    if (gj7.J2(qzcVar)) {
                        if (ql3Var.R0 == null) {
                            ql3Var.R0 = ql3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            ql3Var.R0 = new rj3(ql3Var.R0, nm.M(18.0f), nm.M(18.0f), b);
                        }
                        Drawable drawable = ql3Var.R0;
                        int i = aje.ii;
                        zm3 zm3Var = ql3Var.i0;
                        cke.x(ql3Var, drawable, i, zm3Var != null ? zm3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        anVar.g(ql3Var.R0, z);
                        anVar.m(false, z);
                    }
                }
                anVar.g(null, z);
                anVar.m(false, z);
            }
            anVar.k(Integer.valueOf(ql3Var.f(aje.ii)));
            ql3Var.d0.invalidate();
        }
        if (this.I3 == null || this.actionBar == null) {
            return;
        }
        Long h2 = n6f.h(qzcVar);
        this.G3 = null;
        if (h2 != null) {
            boolean z3 = qzcVar.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.I3.j(h2.longValue(), z);
            this.I3.m(z3, z);
            if (z3) {
                this.G3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) qzcVar.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new gk3(this, (byte) 2));
            v9a.r(this.currentAccount);
        } else {
            if (qzcVar != null) {
                gj7.w1(this.currentAccount);
                if (gj7.J2(qzcVar)) {
                    if (this.P3 == null) {
                        this.P3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.P3 = new rj3(this.P3, nm.M(18.0f), nm.M(18.0f), (byte) 1);
                    }
                    Drawable drawable2 = this.P3;
                    int themedColor = getThemedColor(aje.ii);
                    this.H4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.I3.g(this.P3, z);
                    this.I3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new gk3(this, (byte) 3));
                    v9a.r(this.currentAccount);
                }
            }
            this.I3.g(null, z);
            this.I3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        an anVar3 = this.I3;
        int i2 = aje.ii;
        anVar3.k(Integer.valueOf(getThemedColor(i2)));
        lo loVar = this.J3;
        if (loVar != null) {
            loVar.setColor(getThemedColor(i2));
        }
        vl3 vl3Var = this.Q0;
        if (vl3Var == null || !(vl3Var.getContentView() instanceof v9a)) {
            return;
        }
        hua titleTextView = this.actionBar.getTitleTextView();
        v9a v9aVar = (v9a) this.Q0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            an anVar4 = this.I3;
            if (rightDrawable == anVar4) {
                anVar2 = anVar4;
            }
        }
        v9aVar.x(anVar2, titleTextView);
    }

    public final void K2(CharSequence charSequence) {
        if (this.G1 != null) {
            if (this.I2 == null && this.J2 == null && this.K2 == null) {
                return;
            }
            if (this.L2 == null) {
                ana anaVar = new ana(getParentActivity(), getResourceProvider());
                this.L2 = anaVar;
                byte b = 11;
                anaVar.setLayoutClickListener(new gk3(this, b));
                this.L2.setOnModeChangeListener(new hk3(this, b));
                jl3 jl3Var = this.G1;
                ana anaVar2 = this.L2;
                if (anaVar2 == null) {
                    jl3Var.getClass();
                } else {
                    jl3Var.y2 = anaVar2;
                    jl3Var.addView(anaVar2, 0, nqh.e(-1, 48, 51));
                    jl3Var.Y3 = false;
                    jl3Var.U();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L2.getLayoutParams();
                layoutParams.rightMargin = -this.G1.getPaddingRight();
                this.L2.setLayoutParams(layoutParams);
            }
            if (G3()) {
                this.L2.i(this.currentAccount, this.I2);
            } else {
                String str = this.J2;
                if (str != null) {
                    ana anaVar3 = this.L2;
                    anaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        anaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        ana anaVar4 = this.L2;
                        anaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            anaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            this.G1.setOverrideHint(ki6.M0(G3() ? 2131754447 : 2131745018, null));
            Y2();
            if (this.L2.getMode() != 0) {
                this.G1.s2(false, false);
            }
            H5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K3(int i) {
        iu3 iu3Var;
        if (Build.VERSION.SDK_INT < 31 || (iu3Var = this.u4) == null) {
            return;
        }
        if (esg.a(i, 4)) {
            int M = nm.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.p4) - nm.M(8.0f);
            int M2 = measuredHeight - nm.M(56.0f);
            int M3 = nm.M(this.O ? 81.0f : 0.0f) + nm.M(48.0f) + this.actionBar.getMeasuredHeight();
            nm3 nm3Var = this.D0;
            boolean z = false;
            int measuredHeight2 = M3 + ((nm3Var == null || nm3Var.getVisibility() != 0) ? 0 : this.D0.getMeasuredHeight());
            cn3 cn3Var = this.O1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((cn3Var == null || cn3Var.getVisibility() != 0) ? 0 : this.O1.getSumHeightOfAllVisibleChild()) + ((int) this.R);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.E4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), nm.Y1(this.b.e, sumHeightOfAllVisibleChild, nm.M(30.0f) + measuredHeight3 + (this.d0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.a0;
            RectF rectF = this.F4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, crh.e(262144) ? 0.0f : -nm.M(48.0f));
            } else {
                if (this.G1 != null && this.D1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - M2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, crh.e(262144) ? 0.0f : -nm.M(48.0f));
                }
                iu3Var.g(z ? 2 : 1, this.D4);
            }
            z = true;
            iu3Var.g(z ? 2 : 1, this.D4);
        }
        iu3Var.e(this.C4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:321:0x00c6, code lost:
    
        if (r2.megagroup == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x00d5, code lost:
    
        if (r1 == null) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x00d7, code lost:
    
        r13 = -r1.id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x00d3, code lost:
    
        if (r1.megagroup == false) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K4(View view, int i, jf9 jf9Var) {
        jf9 jf9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        xa7 xa7Var;
        long j2;
        long j3;
        i5a i5aVar;
        tl3 tl3Var;
        long j4;
        long j5;
        int i5;
        xa7 xa7Var2;
        long E;
        long j6;
        long j7;
        tub O0;
        boolean z2;
        hm3 hm3Var;
        int i6;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i7;
        if (getParentActivity() != null) {
            boolean z3 = jf9Var instanceof kn3;
            if (z3) {
                kn3 kn3Var = (kn3) jf9Var;
                int i8 = kn3Var.h;
                if (i8 == 7 || i8 == 8) {
                    ni7 ni7Var = getMessagesController().Q[i8 == 7 ? (char) 0 : (char) 1];
                    if (ni7Var != null) {
                        i6 = ni7Var.a;
                        J = kn3Var.J(i);
                        if (this.H2 == null && kn3Var.n && jf9Var.d(i) == 21) {
                            this.H2.w(this);
                            return;
                        }
                        if (J instanceof qzc) {
                            if (J instanceof tub) {
                                j9 = ((tub) J).id;
                            } else if (J instanceof yxb) {
                                yxb yxbVar = (yxb) J;
                                i7 = yxbVar.folder_id;
                                if (yxbVar instanceof kyb) {
                                    if (this.actionBar.E(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((kyb) yxbVar).folder.id);
                                    presentFragment(new zm3(bundle));
                                    return;
                                }
                                j8 = yxbVar.id;
                                if (this.actionBar.E(null)) {
                                    p5(j8, view);
                                    return;
                                }
                                jf9Var2 = jf9Var;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                xa7Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            } else if (J instanceof glc) {
                                j9 = ((glc) J).chat_id;
                            } else if (J instanceof klc) {
                                j8 = ((klc) J).user_id;
                            } else {
                                if (!(J instanceof hlc)) {
                                    if (J instanceof ilc) {
                                        TLRPC.StickerSet stickerSet = ((ilc) J).set.set;
                                        f8c f8cVar = new f8c();
                                        f8cVar.id = stickerSet.id;
                                        f8cVar.access_hash = stickerSet.access_hash;
                                        showDialog(new tcb(getParentActivity(), this, f8cVar, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                hlc hlcVar = (hlc) J;
                                jf9Var2 = jf9Var;
                                dwb dwbVar = hlcVar.chat_invite;
                                tub tubVar = dwbVar.chat;
                                if (tubVar == null) {
                                    if (dwbVar.channel) {
                                    }
                                    String str = hlcVar.url;
                                    indexOf = str.indexOf(47);
                                    if (indexOf > 0) {
                                        str = str.substring(indexOf + 1);
                                    }
                                    showDialog(new g36(getParentActivity(), dwbVar, str, this, null));
                                    return;
                                }
                                if (pe2.T(tubVar)) {
                                    tubVar = dwbVar.chat;
                                }
                                String str2 = hlcVar.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new g36(getParentActivity(), dwbVar, str2, this, null));
                                return;
                                i7 = 0;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                xa7Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((qzc) J).id;
                        }
                        jf9Var2 = jf9Var;
                        i7 = 0;
                        i2 = i7;
                        z = false;
                        i3 = 0;
                        xa7Var = null;
                        i4 = i6;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i6 = 0;
                J = kn3Var.J(i);
                if (this.H2 == null) {
                }
                if (J instanceof qzc) {
                }
                jf9Var2 = jf9Var;
                i7 = 0;
                i2 = i7;
                z = false;
                i3 = 0;
                xa7Var = null;
                i4 = i6;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                jf9Var2 = jf9Var;
                hm3 hm3Var2 = this.G0;
                if (hm3Var2 == null || jf9Var2 != (i5aVar = hm3Var2.h0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    xa7Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = i5aVar.I(i);
                    z = this.G0.h0.N(i);
                    if (I instanceof qzc) {
                        qzc qzcVar = (qzc) I;
                        E = qzcVar.id;
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = qzcVar;
                        }
                    } else if (I instanceof tub) {
                        tub tubVar2 = (tub) I;
                        E = -tubVar2.id;
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = tubVar2;
                        }
                    } else if (I instanceof TLRPC.EncryptedChat) {
                        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) I;
                        E = fj3.E(encryptedChat.id);
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = encryptedChat;
                        }
                    } else {
                        if (I instanceof xa7) {
                            xa7Var2 = (xa7) I;
                            long E0 = xa7.E0(xa7Var2.k);
                            int j1 = xa7Var2.j1();
                            j = 0;
                            j5 = pe2.c0(getMessagesController().O0(Long.valueOf(-E0))) ? xa7.j2(xa7Var2.K1, xa7Var2.k, true, false) : 0L;
                            hm3 hm3Var3 = this.G0;
                            if (hm3Var3 != null) {
                                i5a i5aVar2 = hm3Var3.h0;
                                i5aVar2.n0.a(i5aVar2.d0);
                            }
                            i5 = j1;
                            j4 = E0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                hm3 hm3Var4 = this.G0;
                                if (hm3Var4 != null && !hm3Var4.h0.N.isEmpty()) {
                                    this.b0.r.setText(str3);
                                    this.b0.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    ls7 ls7Var = new ls7(this, getParentActivity());
                                    ls7Var.D0(str3, true);
                                    ls7Var.show();
                                }
                            } else if (I instanceof ex2) {
                                ex2 ex2Var = (ex2) I;
                                qk.u(this, ex2Var.i, ex2Var.j, (String) ex2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (tl3Var = this.K3) != null && (tl3Var.getFragment() instanceof uue)) {
                                j4 = -((uue) this.K3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                xa7Var2 = null;
                            }
                            i5 = 0;
                            xa7Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.D()) {
                            if (this.actionBar.E("search_dialogs_action_mode") && i5 == 0 && !z) {
                                p5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        xa7Var = xa7Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    xa7Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    xa7Var = xa7Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.q2) {
                    if (P5(j3)) {
                        if ((!getMessagesController().z2(j3) && !getMessagesController().r2(j3)) || O3(j3)) {
                            ArrayList arrayList = this.N2;
                            if (!arrayList.isEmpty() || (this.W0 == 3 && this.k2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || R2(j3)) {
                                    boolean H2 = H2(j3, view);
                                    hm3 hm3Var5 = this.G0;
                                    if (hm3Var5 != null && jf9Var2 == hm3Var5.h0) {
                                        this.actionBar.t(true);
                                        t3(j3, H2);
                                    }
                                    G5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.r2 && getMessagesController().r2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            zm3 zm3Var = new zm3(bundle2);
                            zm3Var.c3 = this;
                            zm3Var.H2 = this.H2;
                            presentFragment(zm3Var);
                            return;
                        }
                        if (!this.r2 || ((!getMessagesController().z2(j3) || O3(j3)) && !getMessagesController().G2(j3))) {
                            r3(j3, 0L, true, null);
                            return;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("chat_id", -j3);
                        bundle3.putBoolean("for_select", true);
                        bundle3.putBoolean("forward_to", true);
                        bundle3.putBoolean("bot_share_to", this.W0 == 1);
                        bundle3.putBoolean("quote", this.S0);
                        bundle3.putBoolean("reply_to", this.R0);
                        uue uueVar = new uue(bundle3);
                        uueVar.P0 = this;
                        presentFragment(uueVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (fj3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (fj3.D(j3)) {
                        bundle4.putLong("user_id", j3);
                    } else {
                        if (i3 == 0 || (O0 = getMessagesController().O0(Long.valueOf(-j3))) == null || O0.migrated_to == null) {
                            j7 = j3;
                        } else {
                            bundle4.putLong("migrated_to", j3);
                            j7 = -O0.migrated_to.channel_id;
                        }
                        bundle4.putLong("chat_id", -j7);
                    }
                }
                if (i3 != 0) {
                    bundle4.putInt("message_id", i3);
                } else if (z) {
                    TLObject tLObject = this.c2;
                    if (tLObject != null) {
                        hm3 hm3Var6 = this.G0;
                        if (hm3Var6 != null) {
                            hm3Var6.h0.Q(this.b2, tLObject);
                        }
                        this.c2 = null;
                    }
                } else {
                    m3();
                }
                boolean z4 = (ki6.a0 || this.o2 || (nm.S1() && i2 != 0) || !crh.e(64) || this.d3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (nm.S1() && ((!getMessagesController().z2(j3) || !z4) && this.u2.a == j3 && ((hm3Var = this.G0) == null || jf9Var2 != hm3Var.h0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.u0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (mq1.n(1, fragmentStack) instanceof yv1)) {
                            ((yv1) mq1.n(1, fragmentStack)).ua();
                            return;
                        }
                        if (fragmentStack.size() == 2) {
                            launchActivity.u0.k(true, false);
                            return;
                        } else {
                            if (getParentActivity() instanceof LaunchActivity) {
                                e eVar = (e) fragmentStack.get(0);
                                fragmentStack.clear();
                                fragmentStack.add(eVar);
                                launchActivity.u0.W(true, true);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                hm3 hm3Var7 = this.G0;
                if (hm3Var7 != null && hm3Var7.E0) {
                    hm3Var7.R(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().V3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", b6f.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    nqa nqaVar = this.H0;
                    if (nqaVar == null) {
                        nqaVar = new nqa(this);
                        this.H0 = nqaVar;
                    }
                    presentFragment(new zs6(bundle5, nqaVar));
                    return;
                }
                if (this.s2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(yv7.s, new Object[0]);
                        yv1 yv1Var = new yv1(bundle4);
                        J3(yv1Var, xa7Var);
                        presentFragment(yv1Var);
                        return;
                    }
                    return;
                }
                this.E3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    tub O02 = getMessagesController().O0(Long.valueOf(-j3));
                    yxb U0 = getMessagesController().U0(j3);
                    boolean V = pe2.V(O02);
                    boolean z5 = U0 != null && U0.view_forum_as_messages;
                    int b = (this.d3 == j || O02 == null) ? 0 : cr2.b(this.currentAccount, -O02.id);
                    if (b == 3) {
                        showDialog(new g36(getParentActivity(), O02, null, this, this.resourceProvider));
                        return;
                    }
                    if (b == 4) {
                        du2.v(null, V ? 2131751853 : 2131751850, u41.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (O02 == null || !(((z2 = O02.monoforum) || O02.forum) && j6 == j)) {
                        if (pe2.Y(O02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", O02.id);
                            presentFragment(new zm3(bundle6));
                            return;
                        }
                        yv1 yv1Var2 = new yv1(bundle4);
                        if (j6 != j) {
                            kt4.a(yv1Var2, wl7.a(j3, j6));
                        }
                        if (z3 && fj3.D(j3) && getMessagesController().W.f(j3) == null) {
                            sy6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.C0;
                            mediaDataController.q1();
                            if (document != null) {
                                yv1Var2.ka = document;
                                yv1Var2.la = true;
                            }
                        }
                        if (nm.S1()) {
                            tl3 tl3Var2 = this.K3;
                            if (tl3Var2.a != null) {
                                tl3Var2.a();
                            }
                        }
                        J3(yv1Var2, xa7Var);
                        presentFragment(yv1Var2);
                        return;
                    }
                    if (z2) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !pe2.A(this.currentAccount, O02, 24));
                        yv1 yv1Var3 = new yv1(bundle4);
                        J3(yv1Var3, xa7Var);
                        presentFragment(yv1Var3);
                        return;
                    }
                    if (pe2.a(O02)) {
                        yv1 yv1Var4 = new yv1(bundle4);
                        kt4.a(yv1Var4, wl7.a(-O02.id, getMessagesController().d4.getLong(ss6.n(O02.id, "forumlasttopic"), 1L)));
                        presentFragment(yv1Var4);
                        return;
                    }
                    if (!crh.e(64) || this.d3 != j) {
                        if (!z5) {
                            presentFragment(new uue(bundle4));
                            return;
                        }
                        yv1 yv1Var5 = new yv1(bundle4);
                        J3(yv1Var5, xa7Var);
                        presentFragment(yv1Var5);
                        return;
                    }
                    if (!z4) {
                        if (!z5) {
                            presentFragment(new uue(bundle4));
                            return;
                        }
                        yv1 yv1Var6 = new yv1(bundle4);
                        J3(yv1Var6, xa7Var);
                        presentFragment(yv1Var6);
                        return;
                    }
                    if (this.o2) {
                        return;
                    }
                    if (z5) {
                        yv1 yv1Var7 = new yv1(bundle4);
                        J3(yv1Var7, xa7Var);
                        presentFragment(yv1Var7);
                        return;
                    }
                    tl3 tl3Var3 = this.K3;
                    am3 am3Var = tl3Var3.a;
                    if (am3Var == null || (-am3Var.a) != j3) {
                        vm3 vm3Var = this.i0[0].a;
                        vm3Var.z3 = 0.0f;
                        vm3Var.A3 = vm3Var.y3;
                        vm3Var.B3 = vm3Var.s3 != 0.0f;
                        am3 am3Var2 = new am3(bundle4);
                        am3Var2.Q0 = this;
                        final tl3 tl3Var4 = this.K3;
                        jr5 parentLayout = getParentLayout();
                        cp cpVar = tl3Var4.n;
                        if (!tl3Var4.r) {
                            tl3Var4.x = parentLayout;
                            am3Var2.onFragmentCreate();
                            am3Var2.setInPreviewMode(true);
                            am3Var2.setParentLayout(parentLayout);
                            View performCreateView = am3Var2.performCreateView(tl3Var4.getContext());
                            am3Var2.onResume();
                            tl3Var4.b = performCreateView;
                            tl3Var4.addView(performCreateView);
                            final am3 am3Var3 = tl3Var4.a;
                            j1b j1bVar = am3Var2.e;
                            tl3Var4.c = j1bVar;
                            tl3Var4.addView(j1bVar);
                            tl3Var4.a = am3Var2;
                            ou9.U = j;
                            ou9.U = -am3Var2.a;
                            if (am3Var2.getActionBar() != null) {
                                org.telegram.ui.ActionBar.a actionBar = am3Var2.getActionBar();
                                tl3Var4.d = actionBar;
                                tl3Var4.addView(actionBar);
                                tl3Var4.d.i1 = new vm9(tl3Var4, (byte) 11);
                            }
                            byte b2 = 14;
                            if (am3Var3 != null) {
                                final am3 am3Var4 = tl3Var4.a;
                                if (fna.c()) {
                                    xxa xxaVar = tl3Var4.y;
                                    if (xxaVar != null) {
                                        xxaVar.d();
                                    }
                                    am3Var4.onTransitionAnimationStart(true, false);
                                    tl3Var4.I = am3Var3;
                                    tl3Var4.w = true;
                                    cpVar.d();
                                    xxa xxaVar2 = new xxa(new op4(0.0f));
                                    tl3Var4.y = xxaVar2;
                                    xxaVar2.m = mq1.k(1000.0f, 400.0f, 1.0f);
                                    ou9.f(am3Var3, am3Var4, 0.0f);
                                    tl3Var4.y.b(new j30(tl3Var4, (byte) 13));
                                    tl3Var4.y.a(new ew3() { // from class: mu9
                                        @Override // ew3
                                        public final void a(xxa xxaVar3, boolean z6, float f, float f2) {
                                            tl3 tl3Var5 = tl3.this;
                                            if (tl3Var5.y == null) {
                                                return;
                                            }
                                            tl3Var5.y = null;
                                            am3 am3Var5 = am3Var4;
                                            am3Var5.onTransitionAnimationEnd(true, false);
                                            am3 am3Var6 = am3Var3;
                                            ou9.f(am3Var6, am3Var5, 1.0f);
                                            tl3Var5.w = false;
                                            tl3Var5.I = null;
                                            am3Var6.onPause();
                                            am3Var6.onFragmentDestroy();
                                            tl3Var5.removeView(am3Var6.getFragmentView());
                                            tl3Var5.removeView(am3Var6.getActionBar());
                                            tl3Var5.n.e();
                                        }
                                    });
                                    tl3Var4.y.h();
                                } else {
                                    am3Var4.onTransitionAnimationStart(true, false);
                                    am3Var4.onTransitionAnimationEnd(true, false);
                                    ou9.f(am3Var3, am3Var4, 1.0f);
                                    tl3Var4.w = false;
                                    tl3Var4.I = null;
                                    am3Var3.onPause();
                                    am3Var3.onFragmentDestroy();
                                    tl3Var4.removeView(am3Var3.getFragmentView());
                                    tl3Var4.removeView(am3Var3.getActionBar());
                                    cpVar.e();
                                }
                            } else if (!tl3Var4.f) {
                                tl3Var4.f = true;
                                if (fna.c()) {
                                    cpVar.d();
                                    tl3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    tl3Var4.e = 0.0f;
                                    tl3Var4.e(true);
                                    tl3Var4.g();
                                    am3Var2.onTransitionAnimationStart(true, false);
                                    tl3Var4.h.addUpdateListener(new py8(tl3Var4, (byte) 19));
                                    tl3Var4.h.addListener(new e98(tl3Var4, am3Var2, b2));
                                    tl3Var4.h.setDuration(250L);
                                    tl3Var4.h.setInterpolator(h63.f);
                                    tl3Var4.h.setStartDelay(fna.o() >= 2 ? 50L : 150L);
                                    tl3Var4.h.start();
                                } else {
                                    tl3Var4.e(true);
                                    am3Var2.onTransitionAnimationStart(true, false);
                                    am3Var2.onTransitionAnimationEnd(true, false);
                                    tl3Var4.e = 1.0f;
                                    tl3Var4.g();
                                    tl3Var4.d(false);
                                }
                            }
                            am3Var2.setPreviewDelegate(new tb9(tl3Var4, b2));
                            WeakHashMap weakHashMap = fef.a;
                            vdf.c(tl3Var4);
                        }
                    } else {
                        tl3Var3.a();
                    }
                    hm3 hm3Var8 = this.G0;
                    if (hm3Var8 != null) {
                        hm3Var8.S();
                    }
                }
            }
        }
    }

    public final void K5() {
        boolean r5 = getMessagesController().r5();
        if (this.U3 != r5) {
            C5();
            if (!this.U3 && r5 && this.t0 != null && (hx2.w() || !getContactsController().i0.isEmpty())) {
                this.t0.y();
            }
            this.U3 = r5;
        }
        qu4 qu4Var = this.x0;
        if (qu4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            qu4Var.setImageResource(R.drawable.floating_check);
            this.x0.setContentDescription(ki6.M0(2131751277, null));
        } else {
            qu4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.x0.setContentDescription(ki6.M0(2131747904, null));
        }
    }

    public final String L2() {
        ArrayList arrayList = this.N2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return ki6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            if (longValue == getUserConfig().e()) {
                sb.append(ki6.M0(2131745463, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? fj3.k(i2, longValue) : fj3.r(i2, longValue));
            }
        }
        return ki6.a0(null, null, 2131744995, sb.toString());
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, jf9 jf9Var) {
        i5a i5aVar;
        i5a i5aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof yn3) && jf9Var.d(i) != 21) {
            if (!this.actionBar.D() && !nm.S1() && !this.q2 && (view instanceof xi3)) {
                xi3 xi3Var = (xi3) view;
                if (!getMessagesController().z2(xi3Var.getDialogId()) && !this.K3.c() && xi3Var.Y(f)) {
                    return k5(xi3Var);
                }
            }
            tl3 tl3Var = this.K3;
            if (tl3Var == null || !tl3Var.c()) {
                hm3 hm3Var = this.G0;
                char c = 1;
                if (hm3Var != null && jf9Var == (i5aVar2 = hm3Var.h0)) {
                    Object I = i5aVar2.I(i);
                    hm3 hm3Var2 = this.G0;
                    if (!hm3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ki6.M0(2131751977, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        if (I instanceof tub) {
                            tub tubVar = (tub) I;
                            if (tubVar.monoforum) {
                                zeVar.X = ki6.a0("ClearSearchSingleChatAlertText", null, 2131751976, kt4.i(this.currentAccount, tubVar, false));
                            } else {
                                zeVar.X = ki6.a0("ClearSearchSingleChatAlertText", null, 2131751976, tubVar.title);
                            }
                            E = -tubVar.id;
                        } else if (I instanceof qzc) {
                            qzc qzcVar = (qzc) I;
                            if (qzcVar.id == getUserConfig().n) {
                                zeVar.X = ki6.a0("ClearSearchSingleChatAlertText", null, 2131751976, ki6.M0(2131745463, null));
                            } else {
                                zeVar.X = ki6.a0("ClearSearchSingleUserAlertText", null, 2131751974, hx2.m(0, qzcVar.first_name, qzcVar.last_name));
                            }
                            E = qzcVar.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            qzc b2 = getMessagesController().b2(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            zeVar.X = ki6.a0("ClearSearchSingleUserAlertText", null, 2131751974, hx2.m(0, b2.first_name, b2.last_name));
                            E = fj3.E(r14.id);
                        }
                        alertDialog$Builder.j(ki6.M0(2131751978, null), new j12((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        showDialog(zeVar);
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            cke.X(textView, aje.k7, getResourceProvider());
                        }
                        return true;
                    }
                    hm3Var = hm3Var2;
                }
                if (hm3Var == null || jf9Var != (i5aVar = hm3Var.h0)) {
                    Object J = ((kn3) jf9Var).J(i);
                    if (J instanceof yxb) {
                        yxb yxbVar = (yxb) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && P5(yxbVar.id)) {
                                if (this.W0 != 1 || !l3() || !this.r2 || !getMessagesController().z2(yxbVar.id)) {
                                    H2(yxbVar.id, view);
                                    G5();
                                    return true;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -yxbVar.id);
                                bundle.putBoolean("for_select", true);
                                bundle.putBoolean("forward_to", true);
                                bundle.putBoolean("bot_share_to", this.W0 == 1);
                                bundle.putBoolean("quote", this.S0);
                                bundle.putBoolean("reply_to", this.R0);
                                uue uueVar = new uue(bundle);
                                uueVar.P0 = this;
                                presentFragment(uueVar);
                                return false;
                            }
                        } else {
                            if (yxbVar instanceof kyb) {
                                J4(view);
                                return false;
                            }
                            if (!this.actionBar.D() || !P3(yxbVar)) {
                                p5(yxbVar.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.q2) {
                        K4(view, i, jf9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof t39) || i5aVar.N(i)) ? 0L : ((t39) view).getDialogId();
                    if (dialogId != 0) {
                        p5(dialogId, view);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void L5(float f) {
        float f2;
        float f3;
        float i = Utilities.i(this.C1 * 2.0f, 1.0f, 0.0f);
        ql3 ql3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i;
        ql3Var.setAlpha(f4 * f5);
        if (this.O || this.Q) {
            float i2 = Utilities.i((-this.R) / nm.M(81.0f), 1.0f, 0.0f);
            if (this.z3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.I0.setClipTop(0);
            if (this.O || !this.Q) {
                this.I0.setTranslationY(((this.X / 2.0f) + (Math.max(this.R, -y3()) + this.B3)) - nm.M(8.0f));
                this.I0.l(!this.K3.c(), i2);
                if (this.Q) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.L0;
                }
            } else {
                this.I0.setTranslationY((-nm.M(81.0f)) - nm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                f3 = this.L0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.P) {
                this.I0.setTranslationY((Math.max(this.R, -y3()) + (-nm.M(81.0f))) - nm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                ql3 ql3Var2 = this.I0;
                ql3Var2.setClipTop((int) (nm.m - ql3Var2.getY()));
            }
            f2 = 1.0f - this.L0;
            this.actionBar.setTranslationY(0.0f);
        }
        float f6 = f2 * f5;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (f6 == 1.0f) {
            aVar.getTitlesContainer().setScaleY(1.0f);
            this.actionBar.getTitlesContainer().setScaleX(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(1.0f);
            float f7 = 1.0f - this.z3;
            this.actionBar.getTitlesContainer().setAlpha(f7);
            this.actionBar.getTitlesContainer().setVisibility(f7 > 0.0f ? 0 : 4);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f7 <= 0.0f ? 4 : 0);
            return;
        }
        aVar.getTitlesContainer().setPivotY(nm.m);
        this.actionBar.getTitlesContainer().setPivotX(nm.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-nm.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.z3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    public final int M2() {
        if (this.G1 != null) {
            return (int) (this.D1.getInputBubbleHeight() + this.w.d() + nm.M(9.0f) + nm.M(7.0f) + nm.M(2.0f));
        }
        long j = this.d3;
        int i = this.p4;
        return j != 0 ? nm.M(72.0f) + i : i + this.r4;
    }

    public final boolean M3() {
        return this.D0 != null && this.W0 == 0 && !this.q2 && this.b3 == 0 && this.d3 == 0 && getMessagesController().p2();
    }

    public final void M4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (b6f.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new a23((byte) 12));
        g16 K = g16.K(this, view);
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                int intValue = ((Integer) obj).intValue();
                boolean z = this.currentAccount == intValue;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(0);
                int i3 = aje.c6;
                Drawable W = aje.W(getThemedColor(i3), 0, 0);
                yje M = cke.M(i3);
                wie resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                cke.j(linearLayout, W, null, M, resourceProvider);
                qzc f = b6f.h(intValue).f();
                sd0 sd0Var = new sd0((wie) null);
                sd0Var.p(f);
                lm3 lm3Var = new lm3(this, getParentActivity(), z);
                linearLayout.addView(lm3Var, nqh.t(34, 34, 16, 12, 0, 0, 0));
                cg0 cg0Var = new cg0(getParentActivity());
                if (z) {
                    cg0Var.setScaleX(0.833f);
                    cg0Var.setScaleY(0.833f);
                }
                cg0Var.setRoundRadius(nm.M(16.0f));
                cg0Var.getImageReceiver().d = intValue;
                cg0Var.g(f, sd0Var);
                lm3Var.addView(cg0Var, nqh.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                cke.X(textView, aje.d5, getResourceProvider());
                textView.setText(n6f.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, nqh.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new yf((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, nqh.o(yv7.G3, 48));
            }
        }
        ShapeDrawable Z = aje.Z(nm.M(24.0f), getThemedColor(aje.X5));
        Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
        K.G.set(-nm.M(4.0f), -nm.M(4.0f), -nm.M(4.0f), -nm.M(4.0f));
        K.Z(Z);
        K.d0(0.0f, -nm.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        boolean z2;
        deb C3;
        ArrayList arrayList;
        if (this.I0 == null || this.M != null) {
            return;
        }
        tl3 tl3Var = this.K3;
        if ((tl3Var != null && tl3Var.c()) || this.v3 || (aVar = this.actionBar) == null || aVar.D() || this.q2) {
            return;
        }
        xjb xjbVar = xjb.K2;
        int i = 0;
        if ((xjbVar != null && xjbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
            z = false;
        }
        boolean z3 = !N3() && C3().H();
        if (this.d3 != 0) {
            z2 = false;
        } else if (N3()) {
            z2 = !C3().h.isEmpty();
        } else {
            z2 = !z3 && (((arrayList = (C3 = C3()).g) != null && arrayList.size() > 0) || C3.I());
            z3 = C3().H();
        }
        this.P = z3;
        boolean z4 = this.K0;
        boolean z5 = z3 || z2;
        this.K0 = z5;
        if (z2 || z5) {
            this.I0.p(z, z5 != z4);
        }
        boolean z6 = this.K0;
        byte b = 2;
        int i2 = 8;
        if (z6 != z4) {
            if (z) {
                ValueAnimator valueAnimator = this.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (this.K0 && !isInPreviewMode()) {
                    this.I0.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L0, this.K0 ? 1.0f : 0.0f);
                this.N = ofFloat;
                ofFloat.addUpdateListener(new bg0(this, (byte) 3));
                this.N.addListener(new ch2((Object) this, (byte) 12));
                this.N.setDuration(200L);
                this.N.setInterpolator(h63.f);
                this.N.start();
            } else {
                this.I0.setVisibility((!z6 || isInPreviewMode()) ? 8 : 0);
                this.L0 = this.K0 ? 1.0f : 0.0f;
                View view = this.fragmentView;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        if (z2 != this.Q) {
            this.Q = z2;
            if (z2) {
                this.I0.l(false, 1.0f);
            }
            if (z && !isInPreviewMode()) {
                this.I0.setVisibility(0);
                float f = -this.R;
                float x3 = z2 ? 0.0f : x3();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat2;
                ofFloat2.addUpdateListener(new fm3(this, f, z2, x3));
                this.M.addListener(new zl3(this, z2, b));
                this.M.setDuration(200L);
                this.M.setInterpolator(h63.f);
                this.M.start();
                return;
            }
            this.O = z2;
            ql3 ql3Var = this.I0;
            if ((z2 || this.P) && !isInPreviewMode()) {
                i2 = 0;
            }
            ql3Var.setVisibility(i2);
            if (z2) {
                this.D3 = -nm.M(81.0f);
                e5(-x3());
            } else {
                e5(0.0f);
            }
            while (true) {
                ym3[] ym3VarArr = this.i0;
                if (i >= ym3VarArr.length) {
                    break;
                }
                ym3 ym3Var = ym3VarArr[i];
                if (ym3Var != null) {
                    ym3Var.a.requestLayout();
                }
                i++;
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                view2.requestLayout();
                this.fragmentView.invalidate();
            }
        }
    }

    public final boolean N2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N2;
            if (i >= arrayList.size()) {
                return true;
            }
            tub O0 = getMessagesController().O0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (O0 != null && !pe2.l(O0)) {
                return false;
            }
            i++;
        }
    }

    public final boolean N3() {
        return this.b3 == 1;
    }

    public final void N4() {
        try {
            ((pa9) ((sd0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.k4 == null) {
            ou5 ou5Var = new ou5(0, true, true);
            this.k4 = ou5Var;
            ou5Var.L = true;
            ou5Var.a = this;
            ou5Var.b = new km3(this);
            getMediaDataController().A();
            getMessagesController().q3();
            getMessagesController().t3(this.classGuid, getUserConfig().f(), true);
        }
        qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(b6f.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = b6f.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        v22 v22Var = this.k4.c;
        if (v22Var != null) {
            v22Var.N();
        }
        ou5 ou5Var2 = this.k4;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        ou5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new bk3(this, (byte) 5), new dk3(this, b), 0);
    }

    public final void N5(int i, boolean z) {
        if (this.D0 == null || this.W0 != 0 || this.q2) {
            return;
        }
        this.X3 = i;
        ni7 E3 = E3();
        this.X3 = -1;
        boolean z2 = false;
        boolean z3 = E3 != null && getMessagesController().V0().size() > 1 && getMessagesController().y2(E3);
        nm3 nm3Var = this.D0;
        if (z && nm3Var.getVisibility() == 0) {
            z2 = true;
        }
        nm3Var.m(z3, z2);
    }

    public final void O2() {
        int themedColor;
        zr8 zr8Var;
        fl3 fl3Var;
        i5a i5aVar;
        qje qjeVar;
        hm3 hm3Var = this.G0;
        if (hm3Var != null && (i5aVar = hm3Var.h0) != null && (qjeVar = i5aVar.o0) != null) {
            int childCount = qjeVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = qjeVar.getChildAt(i);
                if (childAt instanceof sm5) {
                    sm5 sm5Var = (sm5) childAt;
                    sd0 sd0Var = sm5Var.c;
                    boolean D = fj3.D(sm5Var.f);
                    int i2 = sm5Var.h;
                    if (D) {
                        qzc b2 = gj7.w1(i2).b2(Long.valueOf(sm5Var.f));
                        sm5Var.e = b2;
                        sd0Var.p(b2);
                    } else {
                        sd0Var.o(gj7.w1(i2).O0(Long.valueOf(-sm5Var.f)));
                        sm5Var.e = null;
                    }
                    sm5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                ym3[] ym3VarArr = this.i0;
                if (i3 >= ym3VarArr.length) {
                    break;
                }
                ym3 ym3Var = ym3VarArr[i3];
                if (ym3Var != null && (fl3Var = ym3Var.n) != null) {
                    fl3Var.h();
                }
                i3++;
            }
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.N(getThemedColor(aje.A8), true);
            this.actionBar.O(getThemedColor(aje.y8), false, true);
            this.actionBar.O(getThemedColor(aje.z8), true, true);
            this.actionBar.P(getThemedColor(aje.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(aje.ii);
            Drawable drawable = this.P3;
            if (drawable != null && themedColor2 != this.H4) {
                this.H4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            an anVar = this.I3;
            if (anVar != null) {
                anVar.k(Integer.valueOf(themedColor2));
            }
            lo loVar = this.J3;
            if (loVar != null) {
                loVar.setColor(themedColor2);
            }
        }
        yn3 yn3Var = this.R1;
        if (yn3Var != null) {
            aje.G1(yn3Var.getBackground(), aje.v0(null, aje.c6, false), true);
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(aje.p8));
        }
        jl3 jl3Var = this.G1;
        if (jl3Var != null) {
            jl3Var.updateColors();
        }
        nm3 nm3Var = this.D0;
        if (nm3Var != null) {
            in0 in0Var = nm3Var.J0;
            if (in0Var != null) {
                in0Var.updateColors();
            }
            fq0 fq0Var = nm3Var.D0;
            if (fq0Var != null) {
                fq0Var.e();
            }
            nm3Var.invalidate();
        }
        mm4 mm4Var = this.f0;
        if (mm4Var != null) {
            mm4Var.updateColors();
        }
        hm3 hm3Var2 = this.G0;
        if (hm3Var2 != null && (zr8Var = hm3Var2.v0) != null) {
            zr8Var.c();
        }
        sff sffVar = this.e0;
        if (sffVar != null) {
            sffVar.updateColors();
        }
        i4a i4aVar = this.d0;
        if (i4aVar != null) {
            i4aVar.updateColors();
        }
        if (this.O0 != null) {
            int p = ro2.p(getThemedColor(aje.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            ub ubVar = this.O0;
            if (!z) {
                ubVar.setForeground(new ColorDrawable(p));
            } else if (((ColorDrawable) ubVar.getForeground()).getColor() != p) {
                ((ColorDrawable) this.O0.getForeground()).setColor(p);
            }
        }
        qu4 qu4Var = this.x0;
        if (qu4Var != null) {
            qu4Var.updateColors();
        }
        qu4 qu4Var2 = this.y0;
        if (qu4Var2 != null) {
            qu4Var2.updateColors();
        }
        int i4 = aje.X5;
        this.x4.a(getThemedColor(i4));
        cn3 cn3Var = this.O1;
        if (cn3Var != null) {
            cn3Var.updateColors();
        }
        bn3 bn3Var = this.P1;
        if (bn3Var != null) {
            bn3Var.setColor(aje.v0(null, i4, false));
        }
        hl3 hl3Var = this.M1;
        if (hl3Var != null) {
            hl3Var.updateColors();
        }
        hl3 hl3Var2 = this.K1;
        if (hl3Var2 != null) {
            hl3Var2.updateColors();
        }
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        ql3 ql3Var = this.I0;
        if (ql3Var != null) {
            ql3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(aje.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        mm3 mm3Var = this.b0;
        if (mm3Var != null) {
            mm3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        qzc b2 = getMessagesController().b2(Long.valueOf(j));
        if (!n6f.w(b2)) {
            return false;
        }
        ArrayList m = gj7.w1(this.currentAccount).m4.m(-b2.id);
        return (m == null || m.isEmpty()) && gj7.w1(this.currentAccount).m4.f(-b2.id);
    }

    public final void O4() {
        if (this.U3) {
            ym5 ym5Var = this.t0;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            iz n = gj7.w1(this.currentAccount).S1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new gb6(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                xjb D = xjb.D(getParentActivity(), this.currentAccount);
                D.y = new em3(this);
                D.R(null);
                return;
            }
        }
        ym5 ym5Var2 = this.u0;
        if (ym5Var2 != null) {
            if (ym5Var2.c0) {
                return;
            } else {
                nm.F2(ym5Var2);
            }
        }
        SpannableStringBuilder S2 = nm.S2(ki6.N0("StoriesPremiumHint2").replace('\n', ' '), aje.pj, 0, new nk3(this, (byte) 16), null);
        ym5 ym5Var3 = new ym5(getParentActivity(), 2);
        ym5Var3.s(8.0f);
        ym5Var3.d = 8000L;
        ym5Var3.j(true);
        ym5Var3.r(true);
        ym5Var3.h = nm.q.x - nm.M(148.0f);
        ym5Var3.v(S2);
        ym5Var3.p(1.0f, -40.0f);
        ym5Var3.i(getThemedColor(aje.oj));
        this.u0 = ym5Var3;
        ym5Var3.setTranslationY((-this.p4) - this.r4);
        ((ViewGroup) this.fragmentView).addView(this.u0, nqh.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
        this.u0.y();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O5(int i, boolean z) {
        RecyclerView recyclerView;
        int i2;
        int childCount;
        int i3;
        int i4 = 131072;
        if (this.X1) {
            int i5 = gj7.A5;
            if ((i & 131072) == 0) {
                return;
            }
        }
        if (this.isPaused) {
            return;
        }
        int i6 = 0;
        while (i6 < 3) {
            if (i6 == 2) {
                hm3 hm3Var = this.G0;
                recyclerView = hm3Var != null ? hm3Var.e0 : null;
            } else {
                ym3[] ym3VarArr = this.i0;
                if (ym3VarArr != null) {
                    vm3 vm3Var = i6 < ym3VarArr.length ? ym3VarArr[i6].a : null;
                    if (vm3Var != null) {
                        r6 = ym3VarArr[i6].getVisibility() == 0 ? this.i0[i6] : null;
                    }
                    recyclerView = vm3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = gj7.A5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof xi3;
                        ArrayList arrayList = this.N2;
                        if (z2 && (this.G0 == null || recyclerView.getAdapter() != this.G0.h0)) {
                            xi3 xi3Var = (xi3) childAt;
                            int i9 = gj7.A5;
                            if ((i & i4) != 0) {
                                xi3Var.Z(this.actionBar.D(), true);
                                if (this.X1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                xi3Var.c0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (xi3Var.j0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.i0[i6].a() && nm.S1()) {
                                    i2 = i6;
                                    xi3Var.setDialogSelected(xi3Var.getDialogId() == this.u2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    xi3Var.c0(arrayList.contains(Long.valueOf(xi3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof y5f)) {
                                    ((y5f) childAt).i(i);
                                } else if (childAt instanceof t39) {
                                    t39 t39Var = (t39) childAt;
                                    t39Var.x(i);
                                    if (arrayList != null) {
                                        t39Var.v(arrayList.contains(Long.valueOf(t39Var.getDialogId())), false);
                                    }
                                }
                                if (!this.X1 && (childAt instanceof kf9)) {
                                    kf9 kf9Var = (kf9) childAt;
                                    childCount = kf9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = kf9Var.getChildAt(i3);
                                        if (childAt2 instanceof sm5) {
                                            ((sm5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof y5f)) {
                        }
                        if (!this.X1) {
                            kf9 kf9Var2 = (kf9) childAt;
                            childCount = kf9Var2.getChildCount();
                            while (i3 < childCount) {
                            }
                        }
                        i8++;
                        i6 = i2;
                        i4 = 131072;
                    }
                }
            }
            i2 = i6;
            i6 = i2 + 1;
            i4 = 131072;
        }
    }

    public final void P2() {
        nm.i3(new bk3(this, (byte) 7), 300L);
    }

    public final boolean P3(yxb yxbVar) {
        if (yxbVar != null) {
            int i = this.i0[0].s;
            ni7 ni7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.D() || this.actionBar.E(null))) {
                ni7Var = getMessagesController().Q[this.i0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (ni7Var == null) {
                return yxbVar.pinned;
            }
            if (ni7Var.j.indexOfKey(yxbVar.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean P4(ym3 ym3Var, yxb yxbVar) {
        TLRPC.EncryptedChat c1;
        if (ym3Var != null && yxbVar != null) {
            if (!getMessagesController().v4.containsKey(Long.valueOf(yxbVar.id))) {
                if (S3(ym3Var)) {
                    return true;
                }
                ni7 z3 = z3(ym3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = gj7.A5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = yxbVar.id;
                        if (fj3.B(j) && (c1 = gj7.w1(i3).c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        if (!z3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean P5(long j) {
        tub O0;
        jl3 jl3Var;
        if ((this.X0 <= 1 && ((jl3Var = this.G1) == null || jl3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !fj3.y(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || pe2.N(O0) || !O0.slowmode_enabled) {
            return true;
        }
        qk.r0(this, ki6.M0(2131744837, null), ki6.M0(2131744829, null), null);
        return false;
    }

    public final boolean Q2(ym3 ym3Var) {
        if (this.K3.c()) {
            return false;
        }
        int i = (int) (-this.R);
        int x3 = x3();
        int y3 = y3();
        if (i == 0 || i == x3 || i == y3 || !ym3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (y3 >= i || i >= x3) {
            float i2 = this.z3 != 1.0f ? Utilities.i((-this.R) / nm.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.I0.F0;
            wq wqVar = ym3Var.b;
            if (i2 < f) {
                wqVar.z(-i);
                return true;
            }
            wqVar.z(y3 - i);
            return true;
        }
        int M = nm.M(48.0f);
        int i3 = i - y3;
        int i4 = M / 2;
        wq wqVar2 = ym3Var.b;
        if (i3 < i4) {
            wqVar2.z(-i3);
            return true;
        }
        wqVar2.z(M - i3);
        return true;
    }

    public final boolean Q3(int i) {
        if (i == 0) {
            return M3();
        }
        if ((i == 7 || i == 8) && this.W0 == 0) {
            if (getMessagesController().y2(getMessagesController().Q[i == 8 ? (char) 1 : (char) 0])) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q4(ym3 ym3Var) {
        if (ym3Var == null) {
            return false;
        }
        if (S3(ym3Var)) {
            return true;
        }
        ni7 z3 = z3(ym3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = gj7.A5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean R2(long j) {
        int i;
        int i2 = this.W0;
        if (i2 == 15 || i2 == 16 || this.m2 != null || !this.x2) {
            return true;
        }
        if (!fj3.y(j)) {
            if (!fj3.B(j)) {
                return true;
            }
            if (this.Y0 == 0 && !this.Z0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131745152, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            int i3 = this.Y0;
            if (i3 == 3) {
                zeVar.X = ki6.M0(2131743537, null);
            } else if (i3 != 0) {
                zeVar.X = ki6.M0(2131746740, null);
            } else {
                zeVar.X = ki6.M0(2131748746, null);
            }
            alertDialog$Builder.g(ki6.M0(2131747396, null), null);
            showDialog(zeVar);
            return false;
        }
        long j2 = -j;
        tub O0 = getMessagesController().O0(Long.valueOf(j2));
        if (!pe2.T(O0) || O0.megagroup) {
            return true;
        }
        if (!this.v2) {
            tub O02 = gj7.w1(this.currentAccount).O0(Long.valueOf(j2));
            if ((pe2.n(O02) || O02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M02 = ki6.M0(2131745152, null);
        ze zeVar2 = alertDialog$Builder2.a;
        zeVar2.V = M02;
        int i4 = this.Y0;
        if (i4 == 3) {
            zeVar2.X = ki6.M0(2131743538, null);
        } else if (i4 == 2) {
            zeVar2.X = ki6.M0(2131746151, null);
        } else {
            zeVar2.X = ki6.M0(2131752376, null);
        }
        alertDialog$Builder2.g(ki6.M0(2131747396, null), null);
        showDialog(zeVar2);
        return false;
    }

    public final boolean R3() {
        return this.H2 == null && this.s2 == null;
    }

    public final void R4(int i, long j, tub tubVar, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (tubVar == null) {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        } else if (pe2.r0(tubVar)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().f0(-j, getMessagesController().b2(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (nm.S1()) {
            getNotificationCenter().k(yv7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final void S2(boolean z) {
        hq2 hq2Var;
        vub vubVar;
        cn3 cn3Var = this.O1;
        if (cn3Var == null || (hq2Var = this.V1) == null || (vubVar = this.f3) == null) {
            return;
        }
        cn3Var.j(hq2Var, (this.d3 == 0 || vubVar.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.V1.setTitle(ki6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final boolean S3(ym3 ym3Var) {
        return ym3Var != null && Q3(ym3Var.s);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void S4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        /*
            Method dump skipped, instructions count: 2719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zm3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().Z1.get(r14.b3) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T2(ym3 ym3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = ym3Var.c.K0();
        int M0 = ym3Var.c.M0();
        if (this.m3 || this.r3) {
            return;
        }
        nm3 nm3Var = this.D0;
        if (nm3Var != null && nm3Var.getVisibility() == 0 && this.D0.T) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            kg9 N = ym3Var.a.N(M0);
            boolean z6 = N != null && N.f == 11;
            this.g2 = z6;
            if (z6) {
                I3(false);
            }
        } else {
            this.g2 = false;
        }
        int i3 = ym3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList V0 = getMessagesController().V0();
            int i4 = ym3Var.h;
            if (i4 >= 0 && i4 < V0.size()) {
                int i5 = ((ni7) V0.get(ym3Var.h)).g;
                int i6 = gj7.A5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= v3(this.currentAccount, ym3Var.s, 1, this.X1).size() - 10) || (abs == 0 && !getMessagesController().Z1.get(1)))) {
                    boolean z7 = getMessagesController().Z1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().a2.get(1)) ? false : true;
                    if (abs > 0 || M0 < v3(this.currentAccount, ym3Var.s, this.b3, this.X1).size() - 10) {
                        if (abs == 0 && ((i = ym3Var.s) == 7 || i == 8 || S3(ym3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = ym3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            nm.h3(new Runnable() { // from class: qk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    zm3 zm3Var = zm3.this;
                                    if (z3) {
                                        gj7 messagesController = zm3Var.getMessagesController();
                                        int i7 = zm3Var.b3;
                                        boolean z9 = z4;
                                        messagesController.i3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        zm3Var.getMessagesController().i3(1, -1, 100, z8, null);
                                    }
                                }
                            });
                        }
                        return;
                    }
                    boolean z9 = getMessagesController().Z1.get(this.b3);
                    z4 = !z9;
                    if (z9) {
                        if (getMessagesController().a2.get(this.b3)) {
                            z3 = false;
                            if (z3) {
                            }
                            i2 = ym3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            nm.h3(new Runnable() { // from class: qk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    zm3 zm3Var = zm3.this;
                                    if (z3) {
                                        gj7 messagesController = zm3Var.getMessagesController();
                                        int i7 = zm3Var.b3;
                                        boolean z92 = z4;
                                        messagesController.i3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        zm3Var.getMessagesController().i3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = ym3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    nm.h3(new Runnable() { // from class: qk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            zm3 zm3Var = zm3.this;
                            if (z3) {
                                gj7 messagesController = zm3Var.getMessagesController();
                                int i7 = zm3Var.b3;
                                boolean z92 = z4;
                                messagesController.i3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                zm3Var.getMessagesController().i3(1, -1, 100, z822, null);
                            }
                        }
                    });
                }
            }
        }
        z2 = false;
        z = false;
        if (abs > 0) {
        }
        if (abs == 0) {
        }
        z3 = false;
        z4 = false;
        if (z3) {
        }
        i2 = ym3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        nm.h3(new Runnable() { // from class: qk3
            @Override // java.lang.Runnable
            public final void run() {
                zm3 zm3Var = zm3.this;
                if (z3) {
                    gj7 messagesController = zm3Var.getMessagesController();
                    int i7 = zm3Var.b3;
                    boolean z92 = z4;
                    messagesController.i3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    zm3Var.getMessagesController().i3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void T3() {
        u31 u31Var = new u31(getParentActivity(), this.resourceProvider);
        u31Var.h(R.raw.email_check_inbox, new String[0]);
        u31Var.b.setText(ki6.M0(2131742157, null));
        n41.g(this, u31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, ni7 ni7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean R3;
        int i3 = 0;
        int i4 = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
        int K0 = this.i0[0].c.K0();
        if (ni7Var != null) {
            int i5 = ni7Var.j.get(j, TLObject.FLAG_31);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 > i4 || !z2) {
            z3 = true;
        } else {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                for (int i7 = 0; i7 < this.W1.size(); i7++) {
                    if (((yxb) this.W1.get(i7)).id == j) {
                        i2 = i7;
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = false;
        }
        i2 = -1;
        if (ni7Var != null) {
            LongSparseIntArray longSparseIntArray = ni7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().M3(ni7Var);
            }
            R3 = true;
        } else {
            R3 = getMessagesController().R3(j, z, null, -1L);
        }
        if (R3) {
            if (z3) {
                if (this.W0 != 10) {
                    I3(false);
                }
                Z4(true, false);
            } else {
                ArrayList v3 = v3(this.currentAccount, this.i0[0].s, this.b3, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= v3.size()) {
                        break;
                    }
                    if (((yxb) v3.get(i8)).id == j) {
                        i6 = i8;
                        break;
                    }
                    i8++;
                }
            }
        }
        if (z3) {
            return;
        }
        if (i2 >= 0) {
            ArrayList arrayList = this.W1;
            if (arrayList != null && i6 >= 0 && i2 != i6) {
                arrayList.add(i6, (yxb) arrayList.remove(i2));
                this.i0[0].y.D();
                this.i0[0].b(true);
                ym3 ym3Var = this.i0[0];
                cl3 cl3Var = ym3Var.c;
                if (ym3Var.s == 0 && F3() && this.i0[0].w == 2) {
                    i3 = 1;
                }
                cl3Var.g1(i3, (int) this.R);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                nm.i3(new bk3(this, (byte) 26), 200L);
                return;
            }
        }
        c5(false, true);
    }

    public final void U2() {
        getMessagesStorage().getClass();
    }

    public final void U3(int i) {
        d3f G = this.G0.u0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof qzc) {
            int i2 = this.currentAccount;
            long j = ((qzc) obj).id;
            e n0 = kt0.n0(i2, j);
            if (n0 == null) {
                n0 = ProfileActivity.m3(j);
            }
            presentFragment(n0);
            return;
        }
        if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            Bundle bundle = new Bundle();
            long E0 = xa7.E0(xa7Var.k);
            TLRPC.Message message = xa7Var.k;
            if (E0 >= 0) {
                bundle.putLong("user_id", xa7.E0(message));
            } else {
                bundle.putLong("chat_id", -xa7.E0(message));
            }
            bundle.putInt("message_id", xa7Var.j1());
            yv1 yv1Var = new yv1(bundle);
            J3(yv1Var, xa7Var);
            presentFragment(yv1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(aje.X5));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / yv7.J2));
        this.O0.setBackground(new BitmapDrawable(createBitmap));
        this.O0.setAlpha(0.0f);
        this.O0.setVisibility(0);
        e3();
    }

    public final void V2() {
        if (this.i0 == null) {
            return;
        }
        int M2 = M2();
        int i = 0;
        while (true) {
            ym3[] ym3VarArr = this.i0;
            if (i >= ym3VarArr.length) {
                return;
            }
            ym3 ym3Var = ym3VarArr[i];
            if (ym3Var != null) {
                vm3 vm3Var = ym3Var.a;
                vm3Var.setPadding(0, vm3Var.j3, 0, M2);
            }
            i++;
        }
    }

    public final void V3(int i) {
        Object obj;
        d5a d5aVar = this.G0.u0;
        if (i < d5aVar.d0 || i >= d5aVar.e0) {
            obj = Boolean.FALSE;
        } else {
            d3f G = d5aVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof qzc) {
            qzc qzcVar = (qzc) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = ki6.M0(2131754133, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.a0(null, null, 2131754132, "\"" + n6f.r(qzcVar) + "\"");
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            alertDialog$Builder.j(ki6.M0(2131745885, null), new e92((Object) this, (Object) qzcVar, (byte) 26));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        ym3[] ym3VarArr = this.i0;
        if (ym3VarArr != null && !this.X1) {
            for (ym3 ym3Var : ym3VarArr) {
                if (ym3Var.getVisibility() == 0) {
                    if (z) {
                        al3 al3Var = ym3Var.y;
                        al3Var.D();
                        al3Var.A = true;
                    }
                    ym3Var.b(z);
                    T2(ym3Var);
                }
            }
        }
        nm3 nm3Var = this.D0;
        if (nm3Var == null || nm3Var.getVisibility() != 0) {
            return;
        }
        this.D0.d();
    }

    public final void W2() {
        tb2 tb2Var = this.D1;
        if (tb2Var != null) {
            tb2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + nm.M(9.0f) + nm.M(7.0f));
        }
    }

    public final void W3(ym3 ym3Var, View view, int i) {
        int i2;
        if (view instanceof id5) {
            return;
        }
        boolean z = view instanceof xi3;
        if (z) {
            xi3 xi3Var = (xi3) view;
            if (xi3Var.r2) {
                q5(xi3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, ym3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof tfe)) {
            ym3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = du2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            nj5 nj5Var = new nj5(m);
            nj5Var.a0 = new dl3(this);
            presentFragment(nj5Var);
            return;
        }
        if ((view instanceof yn3) && ((i2 = ym3Var.s) == 7 || i2 == 8)) {
            in3 in3Var = (in3) ym3Var.d.Q.get(0);
            w6d w6dVar = (in3Var == null || in3Var.a != 17) ? null : in3Var.i;
            if (w6dVar != null) {
                ni7 ni7Var = getMessagesController().Q[ym3Var.s - 7];
                if (ni7Var != null) {
                    int i5 = ni7Var.a;
                    is4 is4Var = new is4(this, false);
                    is4Var.S1 = -1;
                    is4Var.W1 = "";
                    is4Var.X1 = new ArrayList();
                    is4Var.Z1 = "";
                    is4Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    is4Var.c2 = arrayList;
                    is4Var.t2 = -1;
                    is4Var.w2 = -5;
                    is4Var.S1 = i5;
                    is4Var.U1 = w6dVar;
                    arrayList.clear();
                    is4Var.a2 = w6dVar.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((ni7) arrayList2.get(i4)).a == i5) {
                                is4Var.W1 = ((ni7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    is4Var.W0();
                    showDialog(is4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.D() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((xi3) view).c2;
            nm.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, ym3Var.d);
    }

    public final void W4(ym3 ym3Var) {
        int i;
        if (ym3Var.getVisibility() != 0) {
            return;
        }
        int i2 = ym3Var.d.w;
        if (ym3Var.s == 0 && F3() && ym3Var.a.getChildCount() == 0 && ym3Var.w == 2) {
            ((tb6) ym3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        ym3Var.d.getClass();
        ym3Var.d.Q();
        int b = ym3Var.d.b();
        if (b == 1 && i2 == 1 && ym3Var.d.d(0) == 5) {
            ym3Var.b(true);
        } else {
            ym3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                ym3Var.H.b(i2);
            }
        }
        try {
            ym3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? ym3Var.x : null);
        } catch (Exception e) {
            tg4.g(e, true);
        }
        T2(ym3Var);
    }

    public final void X2() {
        ym3 ym3Var;
        float w3 = w3(true);
        nm3 nm3Var = this.D0;
        if (nm3Var != null) {
            boolean z = nm3Var.getAlpha() != w3;
            float V1 = nm.V1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(V1);
            this.D0.setScaleY(V1);
            this.D0.setVisibility(w3 > 0.0f ? 0 : 8);
            if (z && (ym3Var = this.i0[0]) != null) {
                ym3Var.a.requestLayout();
            }
        }
        w5();
    }

    public final void X3() {
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.W0 != 10) {
            if (gj7.w1(this.currentAccount).B2()) {
                jog.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(du2.m("destroyAfterSelect", true)));
                return;
            }
        }
        if (this.H2 != null) {
            ArrayList arrayList = this.N2;
            if (arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                arrayList2.add(wl7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.H2.t(this, arrayList2, null, false, this.O2, this.P2, this.Q2, null);
        }
    }

    public final void X4() {
        boolean z;
        if (this.R == 0.0f || (z = this.O)) {
            return;
        }
        float f = z ? -y3() : 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.L3, f));
        animatorSet.setInterpolator(h63.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Y2() {
        float f = this.n.e;
        float V1 = nm.V1(0.2f, 1.0f, f);
        ll3 ll3Var = this.H1;
        if (ll3Var != null) {
            ll3Var.setScaleX(V1);
            this.H1.setScaleY(V1);
            this.H1.setAlpha(f);
            this.H1.setVisibility(f > 0.0f ? 0 : 8);
        }
        tb2 tb2Var = this.D1;
        if (tb2Var != null) {
            tb2Var.setAlpha(f);
            this.D1.setVisibility(f > 0.0f ? 0 : 8);
            this.D1.getFadeView().setAlpha(f);
            this.D1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void Y3() {
        gj7.w1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y4(int i) {
        wk4 wk4Var;
        nm3 nm3Var = this.D0;
        if (nm3Var == null) {
            A5(true, true);
            nm3Var = this.D0;
            if (nm3Var == null) {
                return;
            }
        }
        int tabsCount = nm3Var.getTabsCount() - 1;
        ArrayList V0 = getMessagesController().V0();
        int i2 = 0;
        while (true) {
            if (i2 >= V0.size()) {
                break;
            }
            if (((ni7) V0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        nm3 nm3Var2 = this.D0;
        if (tabsCount < 0) {
            nm3Var2.getClass();
        } else if (tabsCount < nm3Var2.getTabsCount()) {
            wk4Var = (wk4) nm3Var2.h.get(tabsCount);
            if (wk4Var != null) {
                nm3 nm3Var3 = this.D0;
                ArrayList arrayList = nm3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                nm3Var3.i((wk4) h50.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            ym3[] ym3VarArr = this.i0;
            if (ym3VarArr == null || ym3VarArr.length <= 0 || ym3VarArr[0].h != wk4Var.a) {
                this.D0.i(wk4Var, tabsCount);
                return;
            }
            return;
        }
        wk4Var = null;
        if (wk4Var != null) {
        }
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float A3 = 1.0f - A3();
        qu4.d(this.actionBar.getBackButton(), Math.max(this.z3, f * A3 * (1.0f - this.c.e)));
    }

    public final /* synthetic */ void Z3(ze[] zeVarArr) {
        cr2.e(zeVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        tl3 tl3Var = this.K3;
        if (tl3Var == null || !tl3Var.c()) {
            int i = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
            int i2 = (!this.O || z2 || this.I0.g()) ? 0 : -nm.M(81.0f);
            ym3[] ym3VarArr = this.i0;
            if (!z) {
                ym3VarArr[0].c.g1(i, i2);
                X4();
            } else {
                m27 m27Var = ym3VarArr[0].r;
                m27Var.b = 1;
                m27Var.d(i, i2, false, false);
                X4();
            }
        }
    }

    @Override // kc4
    public final void a0(float f, int i) {
        r7 r7Var;
        if (i != 3 || (r7Var = this.p0) == null) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) r7Var.getIconView().getDrawable();
        if (!this.d.f) {
            animatedVectorDrawable.reset();
            return;
        }
        animatedVectorDrawable.start();
        if (fna.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = sy6.e0(this.currentAccount).H;
            String x0 = PremiumPreviewFragment.x0(2);
            if (tL_help_premiumPromo != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_help_premiumPromo.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (tL_help_premiumPromo.video_sections.get(i2).equals(x0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    og4.I(this.currentAccount).a0(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final void a3() {
        qu4.d(this.k0, emb.C(this.m0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(ze zeVar, TLObject tLObject, qzc qzcVar, tub tubVar, long j, TLRPC.TL_error tL_error, svd svdVar) {
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (tLObject == null) {
            qk.c0(this.currentAccount, tL_error, this, svdVar, new Object[0]);
            getNotificationCenter().k(yv7.x1, Long.valueOf(j), svdVar, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((xad) tLObject).confirm_text;
        tu tuVar = new tu((Object) this, j, (byte) 13);
        Pattern pattern = qk.a;
        if (getParentActivity() != null) {
            if (tubVar == null && qzcVar == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = b6f.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            cke.X(textView, aje.d5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((ki6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            sd0 sd0Var = new sd0((wie) null);
            sd0Var.s(nm.M(12.0f));
            cg0 cg0Var = new cg0(parentActivity);
            cg0Var.setRoundRadius(nm.M(20.0f));
            frameLayout.addView(cg0Var, nqh.d(40, 40.0f, (ki6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            rh4.w(textView2, aje.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((ki6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(ki6.M0(2131748887, null));
            boolean z = ki6.a0;
            frameLayout.addView(textView2, nqh.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, nqh.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (qzcVar == null) {
                sd0Var.o(tubVar);
                cg0Var.g(tubVar, sd0Var);
            } else if (n6f.B(qzcVar)) {
                sd0Var.p = 0.8f;
                sd0Var.f(12);
                cg0Var.m(null, null, sd0Var, qzcVar);
            } else if (qzcVar.id == e2) {
                sd0Var.p = 0.8f;
                sd0Var.f(1);
                cg0Var.m(null, null, sd0Var, qzcVar);
            } else {
                sd0Var.p = 1.0f;
                sd0Var.p(qzcVar);
                cg0Var.g(qzcVar, sd0Var);
            }
            textView.setText(nm.X2(str));
            alertDialog$Builder.j(ki6.M0(2131748907, null), new l0(tuVar, (byte) 14));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void a5(String str, boolean z) {
        s5(true, false, true, false);
        u4a u4aVar = this.c0;
        if (u4aVar != null) {
            u4aVar.b(true);
        }
        mm3 mm3Var = this.b0;
        if (mm3Var != null) {
            mm3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.Rk));
        hashSet.add(Integer.valueOf(aje.Qk));
        hashSet.add(Integer.valueOf(aje.Vk));
        hashSet.add(Integer.valueOf(aje.Uk));
        hashSet.add(Integer.valueOf(aje.Tk));
        hashSet.add(Integer.valueOf(aje.Sk));
        hashSet.add(Integer.valueOf(aje.Li));
        hashSet.add(Integer.valueOf(aje.a8));
        hashSet.add(Integer.valueOf(aje.He));
        hashSet.add(Integer.valueOf(aje.Bj));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.Ge));
        hashSet.add(Integer.valueOf(aje.Fe));
        hashSet.add(Integer.valueOf(aje.Ee));
        hashSet.add(Integer.valueOf(aje.De));
        hashSet.add(Integer.valueOf(aje.qj));
        hashSet.add(Integer.valueOf(aje.oj));
        hashSet.add(Integer.valueOf(aje.pj));
        hashSet.add(Integer.valueOf(aje.N8));
        hashSet.add(Integer.valueOf(aje.Z8));
        hashSet.add(Integer.valueOf(aje.Q8));
        hashSet.add(Integer.valueOf(aje.P8));
        hashSet.add(Integer.valueOf(aje.O8));
        hashSet.add(Integer.valueOf(aje.M9));
        hashSet.add(Integer.valueOf(aje.L9));
        hashSet.add(Integer.valueOf(aje.a9));
        hashSet.add(Integer.valueOf(aje.g9));
        hashSet.add(Integer.valueOf(aje.Rl));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.Y8));
        hashSet.add(Integer.valueOf(aje.X8));
        hashSet.add(Integer.valueOf(aje.W8));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.G7));
        hashSet.add(Integer.valueOf(aje.H7));
        hashSet.add(Integer.valueOf(aje.b9));
        hashSet.add(Integer.valueOf(aje.h9));
        hashSet.add(Integer.valueOf(aje.f9));
        hashSet.add(Integer.valueOf(aje.S8));
        hashSet.add(Integer.valueOf(aje.i9));
        hashSet.add(Integer.valueOf(aje.d9));
        hashSet.add(Integer.valueOf(aje.e9));
        hashSet.add(Integer.valueOf(aje.F7));
        hashSet.add(Integer.valueOf(aje.V7));
        hashSet.add(Integer.valueOf(aje.U7));
        hashSet.add(Integer.valueOf(aje.T7));
        hashSet.add(Integer.valueOf(aje.S7));
        hashSet.add(Integer.valueOf(aje.R7));
        hashSet.add(Integer.valueOf(aje.Q7));
        hashSet.add(Integer.valueOf(aje.P7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.E7));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.j6));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.e7));
        hashSet.add(Integer.valueOf(aje.ik));
        hashSet.add(Integer.valueOf(aje.T5));
        hashSet.add(Integer.valueOf(aje.v9));
        hashSet.add(Integer.valueOf(aje.t9));
        hashSet.add(Integer.valueOf(aje.u9));
        hashSet.add(Integer.valueOf(aje.s9));
        hashSet.add(Integer.valueOf(aje.r9));
        hashSet.add(Integer.valueOf(aje.q9));
        hashSet.add(Integer.valueOf(aje.p9));
        hashSet.add(Integer.valueOf(aje.o9));
        hashSet.add(Integer.valueOf(aje.n9));
        hashSet.add(Integer.valueOf(aje.m9));
        hashSet.add(Integer.valueOf(aje.l9));
        hashSet.add(Integer.valueOf(aje.k9));
        hashSet.add(Integer.valueOf(aje.j9));
        hashSet.add(Integer.valueOf(aje.c9));
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.V8));
        hashSet.add(Integer.valueOf(aje.U8));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.O9));
        hashSet.add(Integer.valueOf(aje.N9));
        hashSet.add(Integer.valueOf(aje.qi));
        hashSet.add(Integer.valueOf(aje.C5));
        hashSet.add(Integer.valueOf(aje.y8));
        hashSet.add(Integer.valueOf(aje.A8));
    }

    public final void b3() {
        qu4.d(this.j0, emb.C(fna.q.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void b4(float f, ValueAnimator valueAnimator) {
        this.i0[0].setTranslationY((1.0f - this.z3) * f);
        this.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.z3);
            }
        }
        h3();
        Z2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void b5(float f) {
        this.g0 = f;
        for (ym3 ym3Var : this.i0) {
            vm3 vm3Var = ym3Var.a;
            for (int i = 0; i < vm3Var.getChildCount(); i++) {
                View childAt = vm3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= ym3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void c3() {
        qu4.d(this.n0, emb.C(this.W0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        ql3 ql3Var = this.I0;
        if (ql3Var != null) {
            ql3Var.invalidate();
        }
    }

    public final /* synthetic */ void c4() {
        if (this.i0 == null) {
            return;
        }
        if (this.X1 || this.isPaused) {
            this.V3 = true;
            return;
        }
        this.V3 = false;
        getMessagesController().o5(null);
        V4(false);
    }

    public final void c5(boolean z, boolean z2) {
        if (this.i0 == null || this.X1 == z) {
            return;
        }
        byte b = 0;
        if (z) {
            this.W1 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        } else {
            this.W1 = null;
        }
        this.X1 = z;
        ym3 ym3Var = this.i0[0];
        ym3Var.d.K = z;
        if (z || !z2) {
            return;
        }
        boolean g0 = ym3Var.a.g0();
        ym3[] ym3VarArr = this.i0;
        if (g0) {
            ym3VarArr[0].a.post(new bk3(this, b));
        } else {
            ym3VarArr[0].d.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        nm3 nm3Var;
        if (this.K3.c()) {
            return false;
        }
        return this.W0 != 3 || (nm3Var = this.D0) == null || nm3Var.getVisibility() != 0 || this.D0.O <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.K3.c()) {
            return super.closeLastFragment();
        }
        this.K3.a();
        hm3 hm3Var = this.G0;
        if (hm3Var == null) {
            return true;
        }
        hm3Var.S();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        y30 y30Var = new y30(this, context, this.resourceProvider, (byte) 1);
        y30Var.setAllowOverlayTitle(true);
        y30Var.K0 = true;
        if (y30Var.J0 == null) {
            a6 a6Var = new a6(y30Var.getContext(), (byte) 0);
            y30Var.J0 = a6Var;
            y30Var.addView(a6Var);
        }
        cke.l(y30Var, 3, aje.n8, getResourceProvider());
        cke.a(y30Var, aje.t8, getResourceProvider(), true);
        cke.l(y30Var, 1, aje.p8, getResourceProvider());
        cke.b(y30Var, aje.s8, getResourceProvider(), true);
        if (y30Var.D1 == null) {
            b6 b6Var = new b6(y30Var, y30Var.getContext(), y30Var.N0, y30Var.S0);
            y30Var.D1 = b6Var;
            b6Var.setClipChildren(false);
            y30Var.addView(y30Var.D1);
        }
        y30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(nm.M(4.0f));
        y30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-nm.M(3.0f));
        if (!this.inPreviewMode && (!nm.S1() || this.b3 == 0 || N3())) {
            return y30Var;
        }
        y30Var.setOccupyStatusBar(false);
        return y30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c27  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c50  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c92  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0cd1  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d88  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0de6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e2b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0da2  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c58  */
    /* JADX WARN: Type inference failed for: r0v181, types: [kf9, vm3] */
    /* JADX WARN: Type inference failed for: r0v28, types: [tb2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r12v7, types: [kf9, vm3] */
    /* JADX WARN: Type inference failed for: r12v8, types: [kf9, vm3] */
    /* JADX WARN: Type inference failed for: r12v9, types: [androidx.recyclerview.widget.RecyclerView, vm3] */
    /* JADX WARN: Type inference failed for: r3v18, types: [l7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v283, types: [android.view.ViewGroup, r7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v23, types: [kn0] */
    /* JADX WARN: Type inference failed for: r9v34, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        byte b;
        float f;
        float f2;
        yv1 yv1Var;
        nm3 nm3Var;
        mm3 mm3Var;
        mm3 mm3Var2;
        cn3 cn3Var;
        tm3 tm3Var;
        int i;
        TLRPC.UserProfilePhoto userProfilePhoto;
        ?? r9;
        Context context2 = context;
        ?? r11 = 0;
        ?? r112 = 0;
        ?? r113 = 0;
        this.o2 = false;
        this.p2 = false;
        this.Z = false;
        this.a1 = null;
        this.D0 = null;
        ArrayList arrayList = this.N2;
        arrayList.clear();
        this.q3 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        byte b2 = 1;
        nm.h3(new qh1(context2, b2));
        this.S1 = null;
        this.Q1 = null;
        this.R1 = null;
        this.V1 = null;
        this.O1 = null;
        r6 y = this.actionBar.y();
        y.setTranslationX(-nm.M(5.0f));
        r7 a = y.a(0, R.drawable.outline_header_search);
        a.N();
        this.n0 = a;
        a.setOnClickListener(new gk3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.W0 == 2 || (N3() && v3(this.currentAccount, this.W0, this.b3, false).isEmpty())) {
            this.n0.setVisibility(8);
        }
        this.n0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.q2 && this.s2 == null && this.b3 == 0 && this.d3 == 0) {
            int i2 = aje.n8;
            int themedColor = getThemedColor(i2);
            int i3 = aje.p8;
            r7 r7Var = new r7(context2, themedColor, getThemedColor(i3));
            this.q0 = r7Var;
            r7Var.setText(ki6.L0(2131751277).toUpperCase());
            if (this.q0.getTextView() != null) {
                cke.X(this.q0.getTextView(), i3, getResourceProvider());
            }
            r7 r7Var2 = this.q0;
            cke.R(r7Var2, r7Var2.getBackground(), null, cke.M(i2), getResourceProvider());
            this.actionBar.addView(this.q0, nqh.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.q0.setOnClickListener(new gk3(this, b4));
            this.q0.setAlpha(0.0f);
            this.q0.setVisibility(8);
            this.r0 = new r59(context2);
            a8 a8Var = new a8(this.resourceProvider, context2, false, true);
            this.s0 = a8Var;
            a8Var.setItemHeight(56);
            this.s0.k(ki6.L0(2131748244), 0, this.r0);
            this.s0.setContentDescription(ki6.L0(2131746165));
            r7 a2 = y.a(1, R.drawable.outline_header_lock_24);
            this.j0 = a2;
            a2.setContentDescription(ki6.L0(2131754808));
            ?? c = y.c(3, new ColorDrawable(0));
            this.k0 = c;
            du3 du3Var = new du3(context2, this.currentAccount);
            this.l0 = du3Var;
            c.addView(du3Var);
            this.k0.setContentDescription(ki6.L0(2131751266));
            this.k0.setVisibility(8);
            E5(false, false);
        }
        mm3 mm3Var3 = new mm3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.b0 = mm3Var3;
        mm3Var3.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        if (this.W0 == 0) {
            r7 a3 = y.a(-47, R.drawable.avd_speed);
            this.p0 = a3;
            nm.F2(a3);
            this.p0.setOnClickListener(new gk3(this, b3));
            this.b0.a(this.p0);
            this.b0.updateColors();
        }
        byte b6 = 5;
        this.b0.setCloseButtonOnClickListener(new nk3(this, b6));
        this.b0.r.setOnFocusChangeListener(new lu0(this, b6));
        ?? r3 = this.b0.r;
        byte b7 = 10;
        u4a u4aVar = new u4a(r3, new s30(this, b7));
        this.c0 = u4aVar;
        r3.addTextChangedListener(u4aVar);
        this.b0.setSearchFiltersListener(new gm3(this));
        this.c0.a();
        if (this.W0 == 0) {
            r7 a4 = y.a(4, R.drawable.ic_ab_other);
            this.o0 = a4;
            a4.setContentDescription(ki6.L0(2131754834));
            this.o0.setOnClickListener(new gk3(this, (byte) 9));
            this.o0.setOnLongClickListener(new lk3(this, b5));
        }
        this.n0.setSearchFieldHint(ki6.L0(2131745398));
        this.n0.setContentDescription(ki6.L0(2131745398));
        if (this.q2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.W0;
            if (i4 == 16) {
                this.actionBar.setTitle(ki6.L0(2131753055));
            } else if (this.R0) {
                this.actionBar.setTitle(ki6.L0(2131745814));
            } else if (this.S0) {
                this.actionBar.setTitle(ki6.L0(2131745993));
            } else if (i4 == 3 && this.k2 == null) {
                this.actionBar.setTitle(ki6.L0(2131750493));
            } else if (i4 == 10) {
                this.actionBar.setTitle(ki6.L0(2131745224));
            } else if (i4 == 14) {
                boolean z = this.F2;
                if (!z || this.E2 || this.A2 || this.D2) {
                    boolean z2 = this.E2;
                    if (!z2 || z || this.A2 || this.D2) {
                        boolean z3 = this.A2;
                        if (z3 && !z2 && !z && !this.D2) {
                            this.actionBar.setTitle(ki6.L0(2131752048));
                        } else if (!this.D2 || z2 || z || z3) {
                            this.actionBar.setTitle(ki6.L0(2131745225));
                        } else {
                            this.actionBar.setTitle(ki6.L0(2131752058));
                        }
                    } else {
                        this.actionBar.setTitle(ki6.L0(2131752033));
                    }
                } else {
                    this.actionBar.setTitle(ki6.L0(2131752060));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.K;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        org.telegram.ui.ActionBar.a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(ki6.L0(2131752060));
                        } else {
                            aVar.setTitle(ki6.L0(2131752033));
                        }
                    } else {
                        this.actionBar.setTitle(ki6.L0(2131752033));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(ki6.L0(2131752058));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(ki6.L0(2131752048));
                    } else {
                        aVar2.setTitle(ki6.L0(2131745225));
                    }
                }
            }
            cke.h(aje.X5, getResourceProvider(), this.actionBar);
        } else {
            if (this.s2 != null || this.b3 != 0 || this.d3 != 0) {
                ?? r4 = this.actionBar;
                ff0 ff0Var = new ff0(false);
                this.j1 = ff0Var;
                r4.setBackButtonDrawable(ff0Var);
            }
            if (this.b3 != 0) {
                this.actionBar.setTitle(ki6.L0(2131754089));
            } else if (this.d3 != 0) {
                this.actionBar.setTitle(fj3.l(this.e3));
                this.actionBar.setAdditionalTextLeft(nm.M(28.0f));
                this.h3 = new sd0(this.e3);
                cg0 cg0Var = new cg0(getContext());
                this.g3 = cg0Var;
                cg0Var.setRoundRadius(nm.M(11.0f));
                this.g3.g(this.e3, this.h3);
                this.actionBar.addView(this.g3, nqh.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                an anVar = new an(nm.M(26.0f), null);
                this.I3 = anVar;
                anVar.a = true;
                Drawable e = h50.e(context2, R.drawable.telegram_logo_2);
                this.H3 = e;
                e.setBounds(0, nm.M(2.0f), this.H3.getIntrinsicWidth(), this.H3.getIntrinsicHeight() + nm.M(2.0f));
                Drawable drawable = this.H3;
                int themedColor2 = getThemedColor(aje.Pl);
                this.G4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.H3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.R(spannableStringBuilder, this.I3);
                J5(b6f.h(this.currentAccount).f(), false);
            }
            if (this.b3 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new nk3(this, (byte) 6));
        int i5 = this.W0;
        if (((i5 == 0 && !this.q2) || i5 == 3) && this.b3 == 0 && this.d3 == 0 && TextUtils.isEmpty(this.s2)) {
            nm3 nm3Var2 = new nm3(this, context2, this.resourceProvider);
            this.D0 = nm3Var2;
            nm3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.D0.setDelegate(new qm3(this, context2));
        }
        int i6 = 17;
        if (this.w2 && b6f.c() > 1) {
            this.I1 = y.f(11, 0, nm.M(56.0f));
            sd0 sd0Var = new sd0();
            sd0Var.s(nm.M(12.0f));
            cg0 cg0Var2 = new cg0(context2);
            cg0Var2.setRoundRadius(nm.M(18.0f));
            this.I1.addView(cg0Var2, nqh.e(36, 36, 17));
            this.I1.setOnClickListener(new gk3(this, b7));
            this.I1.setOnLongClickListener(new lk3(this, (byte) 2));
            qzc f3 = getUserConfig().f();
            sd0Var.p(f3);
            ImageReceiver imageReceiver = cg0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            cg0Var2.k(yt5.m(i7, 1, f3), "50_50", yt5.n(f3), "50_50", (f3 == null || (userProfilePhoto = f3.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? sd0Var : r9, f3);
        }
        byte b8 = 13;
        this.actionBar.setActionBarMenuOnItemClick(new fi2(this, b8));
        sm3 sm3Var = new sm3(this, context2);
        this.fragmentView = sm3Var;
        this.C4 = new tk3(this, sm3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.b3 == 0 && this.d3 == 0 && (((i = this.W0) == 0 && !this.q2) || i == 3)) ? 2 : 1;
        this.i0 = new ym3[i8];
        int i9 = 0;
        while (true) {
            byte b9 = 12;
            if (i9 >= i8) {
                break;
            }
            ym3 ym3Var = new ym3(this, context2);
            sm3Var.addView(ym3Var, nqh.c(-1.0f, -1));
            ym3Var.s = this.W0;
            this.i0[i9] = ym3Var;
            kp4 kp4Var = new kp4(context2);
            ym3Var.x = kp4Var;
            kp4Var.setViewType(7);
            ym3Var.x.setVisibility(b3);
            ym3Var.addView(ym3Var.x, nqh.e(-2, -2, i6));
            vm3 vm3Var = new vm3(this, context2, ym3Var);
            ym3Var.a = vm3Var;
            this.glassEngine.b(vm3Var);
            vm3 vm3Var2 = ym3Var.a;
            ym3Var.b = new wq(vm3Var2, b8);
            vm3Var2.setAllowStopHeaveOperations(true);
            ym3Var.a.setAccessibilityEnabled(r11);
            ym3Var.a.x1(r11, true);
            ym3Var.a.setClipToPadding(r11);
            ym3Var.a.setPivotY(0.0f);
            if (this.W0 == 15) {
                cke.h(aje.U6, getResourceProvider(), ym3Var.a);
            }
            ym3Var.y = new al3(ym3Var.a, ym3Var);
            ym3Var.a.setVerticalScrollBarEnabled(true);
            ym3Var.a.setInstantClick(true);
            cl3 cl3Var = new cl3(this, ym3Var);
            ym3Var.c = cl3Var;
            cl3Var.i1(1);
            ym3Var.a.setLayoutManager(ym3Var.c);
            ym3Var.a.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
            ym3Var.addView(ym3Var.a, nqh.c(-1.0f, -1));
            ym3Var.a.setOnItemClickListener(new e92((Object) this, (Object) ym3Var, (byte) 27));
            ym3Var.a.setOnItemLongClickListener(new fj2(this, ym3Var, r11, (byte) 29));
            ym3Var.f = new xm3(this, ym3Var);
            ym3Var.H = new pe9(ym3Var.a, r11);
            m16 m16Var = new m16(ym3Var.f);
            ym3Var.e = m16Var;
            m16Var.h(ym3Var.a);
            ym3Var.a.setOnScrollListener(new el3(this, ym3Var));
            ym3Var.w = fna.m1 ? (byte) 2 : r11;
            if (ym3Var.n == null && this.b3 == 0 && this.d3 == 0) {
                ym3Var.n = new fl3(ki6.L0(2131754715), ki6.L0(2131754717), ym3Var);
                boolean F3 = F3();
                fl3 fl3Var = ym3Var.n;
                if (F3) {
                    fl3Var.g();
                } else {
                    fl3Var.b();
                }
                ym3Var.n.X = ym3Var.w != 0 ? true : r11;
            }
            sm3 sm3Var2 = sm3Var;
            int i10 = i9;
            int i11 = i8;
            gl3 gl3Var = new gl3(this, this, context, ym3Var.s, this.b3, this.q2, arrayList, this.currentAccount, this.K, ym3Var);
            context2 = context;
            ym3Var.d = gl3Var;
            gl3Var.O = ym3Var.a;
            gl3Var.U = this.y2;
            if (ym3Var.s == 3) {
                gl3Var.n = getMessagesController().r5() && (tm3Var = this.H2) != null && tm3Var.K();
            }
            if (nm.S1()) {
                long j = this.u2.a;
                if (j != 0) {
                    ym3Var.d.s = j;
                }
            }
            gl3 gl3Var2 = ym3Var.d;
            gl3Var2.P = ym3Var.n;
            ym3Var.a.setAdapter(gl3Var2);
            ym3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? ym3Var.x : null);
            m27 m27Var = new m27(ym3Var.a, ym3Var.c);
            ym3Var.r = m27Var;
            m27Var.c = true;
            m27Var.d = true;
            m27Var.h = new hk3(this, b9);
            if (i10 != 0) {
                this.i0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            sm3Var = sm3Var2;
            i8 = i11;
            i6 = 17;
            b8 = 13;
            r11 = 0;
            b3 = 8;
        }
        sm3 sm3Var3 = sm3Var;
        byte b10 = 3;
        bn3 bn3Var = new bn3(context2);
        this.P1 = bn3Var;
        int i12 = aje.X5;
        bn3Var.setColor(aje.t0(i12));
        sm3Var3.addView(this.P1, nqh.e(-1, 100, 48));
        this.F0 = sm3Var3.getChildCount();
        i4a i4aVar = new i4a((Activity) getContext());
        this.d0 = i4aVar;
        sm3Var3.addView(i4aVar, nqh.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        i4a i4aVar2 = this.d0;
        nn0 o = ksg.o(this.resourceProvider);
        ?? r5 = this.A4;
        in0 b11 = r5.b(i4aVar2, o);
        vs8.s(b11, nm.M(18.0f), 6.666f);
        this.d0.setPadding(0, nm.M(7.0f), 0, nm.M(7.0f));
        this.d0.setBlurredBackground(b11);
        mm4 mm4Var = new mm4(getParentActivity(), null);
        this.f0 = mm4Var;
        mm4Var.setPadding(0, nm.M(3.0f), 0, nm.M(3.0f));
        mm4 mm4Var2 = this.f0;
        mm4Var2.l3 = false;
        mm4Var2.setOnItemClickListener(new ik3(this, b2));
        this.d0.addView(this.f0, nqh.e(-1, -1, 48));
        qu4 qu4Var = new qu4(this.resourceProvider, context2, true);
        this.y0 = qu4Var;
        qu4Var.setContentDescription(ki6.L0(2131744008));
        this.y0.setImageResource(R.drawable.outline_fab_story_24);
        this.y0.setOnClickListener(new gk3(this, (byte) 19));
        sm3Var3.addView(this.y0, qu4.c());
        qu4 qu4Var2 = new qu4(context2, this.resourceProvider);
        this.x0 = qu4Var2;
        sm3Var3.addView(qu4Var2, qu4.b());
        this.x0.setOnClickListener(new gk3(this, (byte) 28));
        if (!N3() && this.W0 == 0 && gj7.w1(this.currentAccount).d4.getBoolean("storyhint", true)) {
            ym5 ym5Var = new ym5(context2, 2);
            ym5Var.s(8.0f);
            ym5Var.d = 8000L;
            ym5Var.j(true);
            ym5Var.h = nm.M(165.0f);
            ym5Var.r(true);
            ym5Var.v(nm.L2(ki6.L0(2131744165), xjb.l(context2), "%s"));
            ym5Var.p(1.0f, -40.0f);
            ym5Var.i(getThemedColor(aje.oj));
            ym5Var.u0 = new nk3(this, (byte) 13);
            this.t0 = ym5Var;
            sm3Var3.addView(ym5Var, nqh.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        }
        K5();
        this.e0 = null;
        if (this.q2 || this.W0 != 0) {
            b = 4;
            f = 72.0f;
            if (this.W0 == 3 || l3()) {
                tb2 tb2Var = new tb2(context2);
                this.D1 = tb2Var;
                tb2Var.setClipChildren(false);
                ?? r0 = this.D1;
                o0g o0gVar = this.w;
                r0.setWindowInsetsProvider(o0gVar);
                tb2 tb2Var2 = this.D1;
                tb2Var2.setInputIslandBubbleDrawable(r5.b(tb2Var2, ksg.o(this.resourceProvider)));
                tb2 tb2Var3 = this.D1;
                tb2Var3.setUnderKeyboardBackgroundDrawable(this.y4.b(tb2Var3, ksg.o(this.resourceProvider)));
                rn0 rn0Var = new rn0(this.B4.b(this.D1, null));
                if (!fna.f() || crh.e(262144)) {
                    rn0Var.b(nm.M(72.0f), true);
                }
                this.D1.setBackgroundWithFadeDrawable(rn0Var);
                FrameLayout inputIslandBubbleContainer = this.D1.getInputIslandBubbleContainer();
                this.E1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.F1 = this.D1.getInAppKeyboardBubbleContainer();
                jl3 jl3Var = this.G1;
                if (jl3Var != null) {
                    jl3Var.m1();
                }
                jl3 jl3Var2 = new jl3(this, getParentActivity(), sm3Var3);
                this.G1 = jl3Var2;
                jl3Var2.setInAppInsetsController(o0gVar);
                this.G1.l6 = false;
                sm3Var3.setClipChildren(false);
                sm3Var3.setClipToPadding(false);
                jl3 jl3Var3 = this.G1;
                jl3Var3.getClass();
                jl3Var3.a3 = !nm.E && ((yv1Var = jl3Var3.H3) == null || !yv1Var.isInBubbleMode());
                this.G1.M1(false, false, false);
                this.G1.X1(true, false);
                this.G1.r2.setPadding(0, nm.M(1.0f), nm.M(20.0f), 0);
                f2 = 0.0f;
                this.G1.getSendButton().setAlpha(0.0f);
                this.G1.setViewParentForEmoji(this.F1);
                this.E1.addView(this.G1, nqh.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                sm3Var3.addView(this.D1.getFadeView(), nqh.c(-1.0f, -1));
                sm3Var3.addView(this.D1, nqh.c(-1.0f, -1));
                if (G3() || this.J2 != null || this.K2 != null) {
                    K2(this.e4);
                    this.e4 = null;
                }
                this.G1.setDelegate(new kl3(this));
                ll3 ll3Var = new ll3(this, context2, this.resourceProvider);
                this.H1 = ll3Var;
                int M = nm.M(52.0f);
                int M2 = nm.M(38.0f);
                ll3Var.O = M;
                ll3Var.P = M2;
                ll3 ll3Var2 = this.H1;
                float M3 = nm.M(7.0f);
                float M4 = nm.M(8.0f);
                ll3Var2.S = M3;
                ll3Var2.T = M4;
                ll3 ll3Var3 = this.H1;
                ll3Var3.w0 = true;
                sm3Var3.addView(ll3Var3, nqh.e(yv7.u1, 50, 85));
                this.H1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.H1.setOnClickListener(new gk3(this, b));
                this.H1.setOnLongClickListener(new lk3(this, (byte) 0));
                this.H1.setVisibility(8);
                this.H1.setScaleX(0.2f);
                this.H1.setScaleY(0.2f);
                this.H1.setAlpha(0.0f);
                g59.o(this.J1, nm.M(12.0f));
                nm3Var = this.D0;
                if (nm3Var != null) {
                    in0 b12 = r5.b(nm3Var, ksg.s(this.resourceProvider));
                    vs8.s(b12, nm.M(18.0f), 6.666f);
                    this.D0.setPadding(0, nm.M(7.0f), 0, nm.M(7.0f));
                    this.D0.setBlurredBackground(b12);
                    this.D0.l(new nk3(this, (byte) 2), new nk3(this, b));
                    sm3Var3.addView(this.D0, nqh.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                mm3Var = this.b0;
                if (mm3Var != null) {
                    mm3Var.setupBlurredBackground(r5.b(mm3Var, ksg.o(this.resourceProvider)));
                }
                ql3 ql3Var = new ql3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
                this.I0 = ql3Var;
                ql3Var.setActionBar(this.actionBar);
                this.I0.setMenuItemsOffset(!N3() ? nm.M(68.0f) : nm.O(16.66f));
                ql3 ql3Var2 = this.I0;
                ql3Var2.p0 = false;
                ql3Var2.setVisibility(8);
                this.Q = false;
                this.P = false;
                this.O = false;
                if (this.q2 && this.W0 == 3) {
                    gj7.w1(this.currentAccount).M1();
                }
                sm3Var3.addView(this.actionBar, nqh.c(-2.0f, -1));
                if (!this.q2) {
                    lo loVar = new lo(context2);
                    this.J3 = loVar;
                    sm3Var3.addView(loVar, nqh.e(20, 20, 51));
                }
                mm3Var2 = this.b0;
                if (mm3Var2 != null) {
                    sm3Var3.addView(mm3Var2, nqh.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.B0 = sm3Var3.getChildCount();
                UndoView[] undoViewArr = this.C0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.a0) {
                    this.actionBar.getTitlesContainer().setTranslationX(nm.M(4.0f));
                    cke.d(this.actionBar, aje.Pl, getResourceProvider());
                }
                if (this.b3 == 0 || this.d3 != 0) {
                    this.i0[0].a.setGlowColor(getThemedColor(i12));
                    cke.b(this.actionBar, aje.I8, getResourceProvider(), false);
                    cke.a(this.actionBar, aje.H8, getResourceProvider(), false);
                    this.actionBar.Q(getThemedColor(aje.K8), false);
                    this.actionBar.Q(getThemedColor(aje.L8), true);
                }
                if (!this.q2 && this.W0 == 0) {
                    ub ubVar = new ub((byte) 12, context2, this);
                    this.O0 = ubVar;
                    ubVar.setForeground(new ColorDrawable(ro2.p(getThemedColor(i12), 100)));
                    this.O0.setFocusable(false);
                    this.O0.setImportantForAccessibility(2);
                    this.O0.setOnClickListener(new gk3(this, (byte) 6));
                    this.O0.setVisibility(8);
                    sm3Var3.addView(this.O0, nqh.c(-1.0f, -1));
                }
                this.k1.setColor(getThemedColor(i12));
                this.v3 = false;
                if (this.s2 == null) {
                    s5(true, false, false, false);
                    this.b0.r.setText(this.s2);
                    this.b0.r.setSelection(this.s2.length());
                } else if (this.t2 != null) {
                    s5(true, false, false, true);
                    this.c0.b(true);
                    this.b0.r.setText(this.t2);
                    this.b0.r.setSelection(this.t2.length());
                    this.t2 = null;
                    mm3 mm3Var4 = this.b0;
                    if (mm3Var4 != null) {
                        mm3Var4.setTranslationY(B3() + (-nm.M(36.0f)));
                    }
                } else {
                    s5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                org.telegram.ui.ActionBar.a aVar3 = this.actionBar;
                sm3 sm3Var4 = (sm3) this.fragmentView;
                Objects.requireNonNull(sm3Var4);
                aVar3.setDrawBlurBackground(new zn2(sm3Var4, (byte) 26));
                this.K3 = new tl3(this, context2, sm3Var3, context2);
                A5(true, false);
                this.K3.setOpenProgress(f2);
                sm3Var3.addView(this.I0, nqh.c(81.0f, -1));
                sm3Var3.addView(this.K3, nqh.c(-1.0f, -1));
                this.J0 = new an3(context2);
                cn3Var = this.O1;
                if (cn3Var != null) {
                    sm3Var3.addView(cn3Var, nqh.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.d3 != 0 && this.W0 != 3 && pe2.c(this.e3)) {
                    so2 so2Var = new so2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) ki6.L0(2131751912));
                    spannableStringBuilder2.setSpan(so2Var, 0, 1, 33);
                    v61 v61Var = new v61(context2, this.resourceProvider);
                    this.z0 = v61Var;
                    v61Var.f();
                    this.z0.setText(spannableStringBuilder2);
                    this.z0.setOnClickListener(new uh3(this, new ze[1], b10));
                    n02 n02Var = new n02(getContext());
                    this.A0 = n02Var;
                    n02Var.setupColorKey(aje.U6);
                    this.A0.setFadeZoneBottom(nm.M(f) + nm.n);
                    this.A0.setFadeHeightBottom(nm.M(24.0f));
                    sm3Var3.addView(this.A0, nqh.g());
                    sm3Var3.addView(this.z0, nqh.f(48.0f, -1, 80, nm.M(12.0f), 0, nm.M(12.0f), nm.M(12.0f) + nm.n));
                }
                M5(false);
                D5(false);
                i3();
                f3();
                h3();
                g3();
                e3();
                Y2();
                this.b0.setBlurredBackgroundVisibility(this.b.e);
                this.glassEngine.a = new hk3(this, (byte) 6);
                View view = this.fragmentView;
                hk3 hk3Var = new hk3(this, (byte) 7);
                WeakHashMap weakHashMap = fef.a;
                xdf.i(view, hk3Var);
                return this.fragmentView;
            }
        } else {
            cn3 cn3Var2 = new cn3(context2);
            this.O1 = cn3Var2;
            byte b13 = 17;
            cn3Var2.setOnAnimatedHeightChangedListener(new nk3(this, b13));
            in0 a5 = r5.a(this.O1);
            a5.q(ksg.o(this.resourceProvider));
            a5.r(nm.M(7.0f));
            f = 72.0f;
            this.O1.setPadding(nm.M(11.0f), nm.M(21.0f), nm.M(11.0f), nm.M(21.0f));
            this.O1.setBlurredBackground(a5);
            this.O1.setDefaultRadiusDp(this.d3 != 0 ? 18 : 24);
            FrameLayout frameLayout = new FrameLayout(context2);
            this.L1 = frameLayout;
            this.O1.addView(frameLayout);
            this.O1.i(5, this.L1);
            this.O1.h(this.L1);
            this.O1.j(this.L1, true, false);
            FrameLayout frameLayout2 = new FrameLayout(context2);
            this.N1 = frameLayout2;
            this.O1.addView(frameLayout2);
            b = 4;
            this.O1.i(4, this.N1);
            this.O1.h(this.N1);
            this.O1.j(this.N1, true, false);
            hl3 hl3Var = new hl3(this, context2, this, (byte) 0);
            this.K1 = hl3Var;
            this.L1.addView(hl3Var);
            hl3 hl3Var2 = new hl3(this, context2, this, (byte) 1);
            this.M1 = hl3Var2;
            this.N1.addView(hl3Var2);
            this.O1.setCallFragmentContextView(this.M1);
            yn3 yn3Var = new yn3(context2);
            this.R1 = yn3Var;
            yn3Var.setBackground(aje.L0(false));
            y5();
            s81.l0(new ck3(this, (byte) 0));
            s81.u0(new fa2(this, b13));
            this.O1.addView(this.R1);
            if (this.d3 != 0) {
                hq2 hq2Var = new hq2(this.resourceProvider, context2, true);
                this.V1 = hq2Var;
                hq2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, ki6.L0(2131751818), null, false);
                this.V1.setUnreadMode(true);
                this.V1.setBackground(aje.L0(false));
                this.V1.setOnClickListener(new gk3(this, b2));
                this.O1.addView(this.V1);
                S2(false);
            }
        }
        f2 = 0.0f;
        nm3Var = this.D0;
        if (nm3Var != null) {
        }
        mm3Var = this.b0;
        if (mm3Var != null) {
        }
        ql3 ql3Var3 = new ql3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
        this.I0 = ql3Var3;
        ql3Var3.setActionBar(this.actionBar);
        this.I0.setMenuItemsOffset(!N3() ? nm.M(68.0f) : nm.O(16.66f));
        ql3 ql3Var22 = this.I0;
        ql3Var22.p0 = false;
        ql3Var22.setVisibility(8);
        this.Q = false;
        this.P = false;
        this.O = false;
        if (this.q2) {
            gj7.w1(this.currentAccount).M1();
        }
        sm3Var3.addView(this.actionBar, nqh.c(-2.0f, -1));
        if (!this.q2) {
        }
        mm3Var2 = this.b0;
        if (mm3Var2 != null) {
        }
        this.B0 = sm3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.C0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.a0) {
        }
        if (this.b3 == 0) {
        }
        this.i0[0].a.setGlowColor(getThemedColor(i12));
        cke.b(this.actionBar, aje.I8, getResourceProvider(), false);
        cke.a(this.actionBar, aje.H8, getResourceProvider(), false);
        this.actionBar.Q(getThemedColor(aje.K8), false);
        this.actionBar.Q(getThemedColor(aje.L8), true);
        if (!this.q2) {
            ub ubVar2 = new ub((byte) 12, context2, this);
            this.O0 = ubVar2;
            ubVar2.setForeground(new ColorDrawable(ro2.p(getThemedColor(i12), 100)));
            this.O0.setFocusable(false);
            this.O0.setImportantForAccessibility(2);
            this.O0.setOnClickListener(new gk3(this, (byte) 6));
            this.O0.setVisibility(8);
            sm3Var3.addView(this.O0, nqh.c(-1.0f, -1));
        }
        this.k1.setColor(getThemedColor(i12));
        this.v3 = false;
        if (this.s2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        org.telegram.ui.ActionBar.a aVar32 = this.actionBar;
        sm3 sm3Var42 = (sm3) this.fragmentView;
        Objects.requireNonNull(sm3Var42);
        aVar32.setDrawBlurBackground(new zn2(sm3Var42, (byte) 26));
        this.K3 = new tl3(this, context2, sm3Var3, context2);
        A5(true, false);
        this.K3.setOpenProgress(f2);
        sm3Var3.addView(this.I0, nqh.c(81.0f, -1));
        sm3Var3.addView(this.K3, nqh.c(-1.0f, -1));
        this.J0 = new an3(context2);
        cn3Var = this.O1;
        if (cn3Var != null) {
        }
        if (this.d3 != 0) {
            so2 so2Var2 = new so2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) ki6.L0(2131751912));
            spannableStringBuilder22.setSpan(so2Var2, 0, 1, 33);
            v61 v61Var2 = new v61(context2, this.resourceProvider);
            this.z0 = v61Var2;
            v61Var2.f();
            this.z0.setText(spannableStringBuilder22);
            this.z0.setOnClickListener(new uh3(this, new ze[1], b10));
            n02 n02Var2 = new n02(getContext());
            this.A0 = n02Var2;
            n02Var2.setupColorKey(aje.U6);
            this.A0.setFadeZoneBottom(nm.M(f) + nm.n);
            this.A0.setFadeHeightBottom(nm.M(24.0f));
            sm3Var3.addView(this.A0, nqh.g());
            sm3Var3.addView(this.z0, nqh.f(48.0f, -1, 80, nm.M(12.0f), 0, nm.M(12.0f), nm.M(12.0f) + nm.n));
        }
        M5(false);
        D5(false);
        i3();
        f3();
        h3();
        g3();
        e3();
        Y2();
        this.b0.setBlurredBackgroundVisibility(this.b.e);
        this.glassEngine.a = new hk3(this, (byte) 6);
        View view2 = this.fragmentView;
        hk3 hk3Var2 = new hk3(this, (byte) 7);
        WeakHashMap weakHashMap2 = fef.a;
        xdf.i(view2, hk3Var2);
        return this.fragmentView;
    }

    public final void d3() {
        qu4.d(this.p0, emb.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, g16 g16Var) {
        if (this.currentAccount != i) {
            g16Var.v();
            if (getParentActivity() == null) {
                return;
            }
            tm3 tm3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence = this.K2;
            jl3 jl3Var = this.G1;
            CharSequence fieldText = jl3Var != null ? jl3Var.getFieldText() : null;
            launchActivity.P0(i);
            zm3 zm3Var = new zm3(this.arguments);
            zm3Var.H2 = tm3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    zm3Var.g5(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        zm3Var.K2 = null;
                    } else {
                        zm3Var.K2 = charSequence;
                        zm3Var.J2 = null;
                        zm3Var.I2 = null;
                        if (zm3Var.G1 != null) {
                            zm3Var.K2(fieldText);
                        } else {
                            zm3Var.e4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                zm3Var.I2 = null;
            } else {
                zm3Var.I2 = arrayList;
                zm3Var.J2 = null;
                zm3Var.R2 = false;
                if (zm3Var.G1 != null) {
                    zm3Var.K2(fieldText);
                } else {
                    zm3Var.e4 = fieldText;
                }
            }
            launchActivity.v0(zm3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        ym3 ym3Var;
        if (fna.o() <= 1 || !crh.e(32768)) {
            return;
        }
        ym3[] ym3VarArr = this.i0;
        if (z) {
            if (ym3VarArr != null && (ym3Var = ym3VarArr[0]) != null) {
                ym3Var.setLayerType(2, null);
                this.i0[0].setClipChildren(false);
                this.i0[0].setClipToPadding(false);
                this.i0[0].a.setClipChildren(false);
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.setLayerType(2, null);
            }
            View view = this.fragmentView;
            if (view != null) {
                ((ViewGroup) view).setClipChildren(false);
                this.fragmentView.requestLayout();
                return;
            }
            return;
        }
        if (ym3VarArr != null) {
            int i = 0;
            while (true) {
                ym3[] ym3VarArr2 = this.i0;
                if (i >= ym3VarArr2.length) {
                    break;
                }
                ym3 ym3Var2 = ym3VarArr2[i];
                if (ym3Var2 != null) {
                    ym3Var2.setLayerType(0, null);
                    ym3Var2.setClipChildren(true);
                    ym3Var2.setClipToPadding(true);
                    ym3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        ql3 ql3Var = this.I0;
        if (ql3Var != null) {
            ql3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x0597, code lost:
    
        if (pe2.S(r1.N0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // uv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        ni7 ni7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        i5a i5aVar;
        i5a i5aVar2;
        int i5;
        boolean z2;
        byte b = 3;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == yv7.r) {
            if (this.i0 == null || this.X1) {
                return;
            }
            int i9 = 0;
            while (true) {
                ym3[] ym3VarArr = this.i0;
                if (i9 >= ym3VarArr.length) {
                    break;
                }
                ym3 ym3Var = ym3VarArr[i9];
                boolean Q4 = Q4(ym3Var);
                if (this.E3 && Q4) {
                    nm.i3(new u03(this, ym3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    W4(ym3Var);
                }
                i9++;
            }
            nm3 nm3Var = this.D0;
            if (nm3Var != null && nm3Var.getVisibility() == 0) {
                this.D0.d();
            }
            N5(-1, true);
            this.E3 = false;
            return;
        }
        if (i == yv7.z5) {
            O5(0, true);
            ym3[] ym3VarArr2 = this.i0;
            if (ym3VarArr2 != null) {
                for (ym3 ym3Var2 : ym3VarArr2) {
                    if (ym3Var2.getVisibility() == 0 && Q4(ym3Var2)) {
                        nk3 nk3Var = this.W3;
                        nm.r(nk3Var);
                        nm.i3(nk3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            if (this.d3 != vubVar.id) {
                return;
            }
            this.f3 = vubVar;
            S2(false);
            if (this.i0 == null || this.X1) {
                return;
            }
            while (true) {
                ym3[] ym3VarArr3 = this.i0;
                if (i6 >= ym3VarArr3.length) {
                    return;
                }
                W4(ym3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == yv7.f2) {
                nm3 nm3Var2 = this.D0;
                if (nm3Var2 == null || nm3Var2.getVisibility() != 0) {
                    return;
                }
                nm3 nm3Var3 = this.D0;
                int defaultTabId = nm3Var3.getDefaultTabId();
                ov ovVar = nm3Var3.J;
                ArrayList arrayList2 = nm3Var3.h;
                int i10 = nm3Var3.q0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                wk4 wk4Var = (wk4) arrayList2.get(i10);
                if (wk4Var.d == nm3Var3.N.l(wk4Var.a) || nm3Var3.N.l(wk4Var.a) < 0) {
                    return;
                }
                ovVar.n1();
                if (nm3Var3.r0.get(i10) != wk4Var.a(true) || nm3Var3.m0) {
                    nm3Var3.m0 = true;
                    nm3Var3.requestLayout();
                    ovVar.setItemAnimator(nm3Var3.x0);
                    m82 m82Var = nm3Var3.M;
                    if (m82Var != null) {
                        m82Var.f();
                    }
                    nm3Var3.Q = 0;
                    wk4 e = nm3Var3.e();
                    if (e != null) {
                        e.b(ki6.M0(2131750730, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        nm3Var3.Q = g59.v(24.0f, ((wk4) arrayList2.get(i11)).a(true), nm3Var3.Q);
                    }
                    return;
                }
                return;
            }
            if (i == yv7.i5) {
                O5(0, true);
                return;
            }
            if (i == yv7.h5) {
                O5(0, true);
                return;
            }
            if (i == yv7.r4) {
                if (this.i0 != null) {
                    int i12 = 0;
                    while (true) {
                        ym3[] ym3VarArr4 = this.i0;
                        if (i12 >= ym3VarArr4.length) {
                            break;
                        }
                        vm3 vm3Var = ym3VarArr4[i12].a;
                        if (vm3Var != null) {
                            for (int i13 = 0; i13 < vm3Var.getChildCount(); i13++) {
                                View childAt = vm3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                nm3 nm3Var4 = this.D0;
                if (nm3Var4 != null) {
                    nm3Var4.getTabsContainer().n1();
                    return;
                }
                return;
            }
            if (i == yv7.R4) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.t(true);
                    return;
                }
                return;
            }
            if (i == yv7.J4) {
                E5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                O5(num.intValue(), true);
                nm3 nm3Var5 = this.D0;
                if (nm3Var5 != null && nm3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = gj7.A5;
                    if ((intValue & 256) != 0) {
                        this.D0.d();
                    }
                }
                if (this.d3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = gj7.A5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        tub O0 = getMessagesController().O0(Long.valueOf(this.d3));
                        this.e3 = O0;
                        this.actionBar.setTitle(fj3.l(O0));
                        this.g3.g(this.e3, this.h3);
                    }
                }
                if (this.i0 != null) {
                    for (int i16 = 0; i16 < this.i0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = gj7.A5;
                        if ((intValue3 & 4) != 0) {
                            this.i0[i16].d.P(true);
                        }
                    }
                }
                J5(b6f.h(i2).f(), true);
                return;
            }
            int i18 = yv7.J2;
            boolean[] zArr = J4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == yv7.a0) {
                O5(0, true);
                return;
            }
            if (i == yv7.N) {
                if (this.i0 == null || this.X1) {
                    return;
                }
                qu4 qu4Var = this.x0;
                if (qu4Var != null) {
                    z2 = qu4Var.getProgressVisible();
                    this.x0.b.a(false, true);
                } else {
                    z2 = false;
                }
                for (ym3 ym3Var3 : this.i0) {
                    ym3Var3.d.e = false;
                }
                if (z2) {
                    b5(0.0f);
                    ValueAnimator valueAnimator = this.h0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.g0, 1.0f).setDuration(250L);
                    this.h0 = duration;
                    duration.setInterpolator(h63.f);
                    this.h0.addUpdateListener(new ek3(this, (byte) 0));
                    this.h0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    ym3[] ym3VarArr5 = this.i0;
                    if (i19 >= ym3VarArr5.length) {
                        break;
                    }
                    if (!ym3VarArr5[i19].a() || getMessagesController().F0() > 10) {
                        z4 = true;
                    } else {
                        this.i0[i19].d.f();
                    }
                    i19++;
                    z4 = z4;
                }
                if (z4) {
                    O5(0, true);
                    return;
                }
                return;
            }
            if (i != yv7.j0) {
                if (i == yv7.h0) {
                    O5(0, true);
                    return;
                }
                if (i == yv7.I || i == yv7.J || i == yv7.L) {
                    int i20 = gj7.A5;
                    O5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == yv7.p0) {
                    b3();
                    return;
                }
                byte b2 = 15;
                if (i == yv7.R0) {
                    hm3 hm3Var = this.G0;
                    if (hm3Var == null || (i5aVar2 = hm3Var.h0) == null || (i5 = i5aVar2.l0) == 15) {
                        return;
                    }
                    int i21 = i5aVar2.w0;
                    xl7.b0(i21).a.b(new mu(i21, i5, (Object) new po3(i5aVar2), (byte) 5));
                    return;
                }
                if (i == yv7.u0) {
                    int i22 = gj7.A5;
                    O5(32768, true);
                    return;
                }
                if (i == yv7.U0) {
                    hm3 hm3Var2 = this.G0;
                    if (hm3Var2 == null || (i5aVar = hm3Var2.h0) == null) {
                        return;
                    }
                    i5aVar.f();
                    return;
                }
                if (i == yv7.V1) {
                    int connectionState = ConnectionsManager.getInstance(j5.a(i2).a).getConnectionState();
                    if (this.i2 != connectionState) {
                        this.i2 = connectionState;
                        E5(true, false);
                        return;
                    }
                    return;
                }
                if (i == yv7.k5) {
                    E5(true, false);
                    hm3 hm3Var3 = this.G0;
                    if (hm3Var3 != null) {
                        int currentPosition = hm3Var3.getCurrentPosition();
                        ap0 ap0Var = hm3Var3.c0;
                        I5(ap0Var != null && ap0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == yv7.L2) {
                    if (this.fragmentView != null) {
                        long longValue = ((Long) objArr[0]).longValue();
                        qzc qzcVar = (qzc) objArr[1];
                        tub tubVar = (tub) objArr[2];
                        if (qzcVar == null || !qzcVar.bot) {
                            booleanValue = ((Boolean) objArr[3]).booleanValue();
                            z = false;
                        } else {
                            z = ((Boolean) objArr[3]).booleanValue();
                            booleanValue = false;
                        }
                        boolean z5 = booleanValue;
                        Runnable vk3Var = new vk3(this, tubVar, longValue, z5, qzcVar, z);
                        q3();
                        if (this.C0[0] == null) {
                            vk3Var.run();
                            return;
                        }
                        if (pe2.c0(tubVar)) {
                            vk3Var.run();
                            return;
                        }
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(z5 ? 1 : 95, longValue, vk3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == yv7.f0) {
                    int intValue4 = ((Integer) objArr[0]).intValue();
                    int i23 = this.b3;
                    if (i23 != intValue4 || i23 == 0) {
                        return;
                    }
                    if (isLastFragment()) {
                        finishFragment();
                        return;
                    } else {
                        removeSelfFromStack();
                        return;
                    }
                }
                if (i == yv7.P2) {
                    A5(true, true);
                    N5(-1, true);
                    return;
                }
                if (i == yv7.Q2) {
                    z3 = true;
                } else if (i != yv7.R2) {
                    if (i == yv7.S2) {
                        m5();
                        return;
                    }
                    if (i == yv7.u1) {
                        o5();
                        y5();
                        gj7 messagesController = getMessagesController();
                        if (!messagesController.s5 && messagesController.J4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.A3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                po6 po6Var = new po6();
                                nk3 nk3Var2 = new nk3(this, (byte) 14);
                                nk3 nk3Var3 = new nk3(this, b2);
                                boolean z6 = c == 2;
                                po6Var.J = (byte) 3;
                                po6Var.a = 12;
                                po6Var.j0 = nk3Var2;
                                po6Var.k0 = nk3Var3;
                                po6Var.m0 = z6;
                                po6Var.n0 = true;
                                presentFragment(po6Var);
                                getMessagesController().s5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == yv7.M) {
                            qu4 qu4Var2 = this.x0;
                            if (qu4Var2 != null) {
                                qu4Var2.b.a(true, true);
                            }
                            ym3[] ym3VarArr6 = this.i0;
                            if (ym3VarArr6 != null) {
                                for (ym3 ym3Var4 : ym3VarArr6) {
                                    gl3 gl3Var = ym3Var4.d;
                                    gl3Var.U = false;
                                    gl3Var.e = true;
                                    gl3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == yv7.v) {
                            if (!this.v3 || this.G0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            hm3 hm3Var4 = this.G0;
                            HashMap hashMap = hm3Var4.F0;
                            SparseArray sparseArray = hm3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof ul4) {
                                    ((ul4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < hm3Var4.getChildCount(); i25++) {
                                if (hm3Var4.getChildAt(i25) instanceof ul4) {
                                    ((ul4) hm3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            hm3Var4.S0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                nl4 nl4Var = (nl4) arrayList4.get(i26);
                                xa7 xa7Var = (xa7) hashMap.get(nl4Var);
                                if (xa7Var != null) {
                                    long E0 = xa7.E0(xa7Var.k);
                                    if (E0 < 0) {
                                        i4 = (int) (-E0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (xa7Var.j1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(nl4Var);
                                            }
                                        }
                                    }
                                }
                            }
                            if (arrayList != null) {
                                int size3 = arrayList.size();
                                for (int i28 = 0; i28 < size3; i28++) {
                                    hashMap.remove(arrayList.get(i28));
                                }
                                hm3Var4.D0.a(hashMap.size(), true);
                                r7 r7Var = hm3Var4.I0;
                                if (r7Var != null) {
                                    r7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == yv7.U4) {
                            if (this.i0 != null) {
                                while (true) {
                                    ym3[] ym3VarArr7 = this.i0;
                                    if (i7 >= ym3VarArr7.length) {
                                        break;
                                    }
                                    hn3 hn3Var = ym3VarArr7[i7].d.T;
                                    if (hn3Var != null) {
                                        hn3Var.a.clear();
                                        hn3Var.b.clear();
                                        hn3Var.c.clear();
                                        hn3Var.d.clear();
                                        nm.r(hn3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = yt1.m1;
                            return;
                        }
                        if (i == yv7.c6) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.d3 != longValue3 || booleanValue2) {
                                return;
                            }
                            jr5 jr5Var = this.parentLayout;
                            if (jr5Var == null || jr5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == yv7.b6) {
                            if (this.d3 == ((Long) objArr[0]).longValue()) {
                                S2(true);
                                return;
                            }
                            return;
                        }
                        if (i == yv7.b5) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                db3 db3Var = this.a4;
                                if (!booleanValue3) {
                                    if (db3Var == null || db3Var.getTag() == null) {
                                        return;
                                    }
                                    db3 db3Var2 = this.a4;
                                    db3Var2.animate().setListener(null).cancel();
                                    db3Var2.animate().setListener(new u5((Object) this, (Object) db3Var2, (byte) 20)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.a4.setTag(null);
                                    return;
                                }
                                if (db3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    db3 db3Var3 = new db3(context);
                                    LinearLayout j = g59.j(context, 1);
                                    sa9 sa9Var = new sa9(context);
                                    sa9Var.f(R.raw.db_migration_placeholder, yv7.f2, yv7.f2, null);
                                    sa9Var.getAnimatedDrawable().G(1);
                                    sa9Var.d();
                                    j.addView(sa9Var, nqh.r(yv7.f2, yv7.f2, 1));
                                    TextView textView = new TextView(context);
                                    du2.q(24.0f, 1, 2131747343, textView, null);
                                    int i30 = aje.A6;
                                    cke.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView l = g59.l(j, textView, nqh.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    l.setLineSpacing(nm.M(2.0f), 1.0f);
                                    du2.q(14.0f, 1, 2131747342, l, null);
                                    cke.X(l, i30, null);
                                    l.setGravity(1);
                                    TextView l2 = g59.l(j, l, nqh.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    du2.q(14.0f, 1, 2131747341, l2, null);
                                    cke.X(l2, i30, null);
                                    l2.setGravity(1);
                                    j.addView(l2, nqh.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    db3Var3.addView(j, nqh.e(-1, -2, 16));
                                    cke.h(aje.X5, null, db3Var3);
                                    db3Var3.setOnTouchListener(new cb3());
                                    this.a4 = db3Var3;
                                    db3Var3.setAlpha(0.0f);
                                    ((sm3) this.fragmentView).addView(this.a4);
                                    this.a4.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.a4.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == yv7.j5) {
                            U2();
                            return;
                        }
                        if (i == yv7.v5) {
                            J5((qzc) objArr[0], true);
                            return;
                        }
                        if (i == yv7.o5) {
                            J5(b6f.h(i2).f(), true);
                            K5();
                            return;
                        }
                        if (i == yv7.C5) {
                            zArr[this.currentAccount] = false;
                            F4(getAccountInstance());
                            getMessagesController().o3(this.b3);
                            return;
                        }
                        if (i == yv7.I5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                ym3[] ym3VarArr8 = this.i0;
                                if (i8 >= ym3VarArr8.length) {
                                    return;
                                }
                                ym3 ym3Var5 = ym3VarArr8[i8];
                                if (ym3Var5 != null && (((i3 = ym3Var5.s) == 7 || i3 == 8) && (ni7Var = getMessagesController().Q[ym3Var5.s - 7]) != null && intValue5 == ni7Var.a)) {
                                    ym3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != yv7.R1) {
                                if (i == yv7.E5) {
                                    M5(this.Z);
                                    O5(0, true);
                                    return;
                                }
                                if (i == yv7.c3) {
                                    K5();
                                    return;
                                }
                                if (i == yv7.g3) {
                                    y5();
                                    return;
                                }
                                if (i == yv7.p5) {
                                    y5();
                                    return;
                                }
                                if (i == yv7.E3 || i == yv7.G3) {
                                    y5();
                                    return;
                                } else if (i == yv7.W3) {
                                    y5();
                                    return;
                                } else {
                                    if (i == yv7.X3) {
                                        y5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i31 = 0;
                            while (true) {
                                ym3[] ym3VarArr9 = this.i0;
                                if (i31 >= ym3VarArr9.length) {
                                    return;
                                }
                                ym3 ym3Var6 = ym3VarArr9[i31];
                                if (ym3Var6.a != null) {
                                    int i32 = 0;
                                    while (true) {
                                        if (i32 < ym3Var6.a.getChildCount()) {
                                            View childAt2 = ym3Var6.a.getChildAt(i32);
                                            if (childAt2 instanceof xi3) {
                                                xi3 xi3Var = (xi3) childAt2;
                                                if (longValue4 == xi3Var.getDialogId()) {
                                                    xi3Var.w();
                                                    break;
                                                }
                                            }
                                            i32++;
                                        }
                                    }
                                }
                                i31++;
                            }
                        }
                    }
                }
                V4(z3);
                N5(-1, true);
                return;
            }
            if (this.i0 == null) {
                return;
            }
            int i33 = 0;
            while (true) {
                ym3[] ym3VarArr10 = this.i0;
                if (i33 >= ym3VarArr10.length) {
                    int i34 = gj7.A5;
                    O5(512, true);
                    return;
                }
                if (ym3VarArr10[i33].a() && nm.S1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    wl7 wl7Var = this.u2;
                    if (booleanValue4) {
                        long j2 = wl7Var.a;
                        if (longValue5 == j2 && longValue6 == wl7Var.b) {
                            wl7Var.a = 0L;
                            wl7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        wl7Var.a = longValue5;
                        wl7Var.b = longValue6;
                    }
                    this.i0[i33].d.s = longValue5;
                }
                i33++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof ny0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e, cq6
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        tl3 tl3Var;
        ub ubVar;
        nm3 nm3Var;
        if (!this.v3 && (((tl3Var = this.K3) == null || !tl3Var.c()) && (((ubVar = this.O0) == null || ubVar.getVisibility() != 0) && ((nm3Var = this.D0) == null || !nm3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                nm3 nm3Var2 = this.D0;
                boolean z2 = nm3Var2 == null || nm3Var2.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getFirstTabId();
                nm3 nm3Var3 = this.D0;
                boolean z3 = nm3Var3 == null || nm3Var3.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getLastTabId();
                fna.m(this.currentAccount);
                if (!z) {
                    return z2;
                }
                if (!z3 || z2) {
                }
            }
            return true;
        }
        return false;
    }

    public final void e3() {
        ub ubVar;
        boolean z = !this.o2 && ((ubVar = this.O0) == null || ubVar.getBackground() == null || this.O0.getAlpha() < 0.01f || this.O0.getVisibility() == 8);
        yd3 yd3Var = this.N3;
        if (yd3Var != null) {
            ((dq6) yd3Var.b).I.a(z, true);
        }
    }

    public final /* synthetic */ void e4() {
        gj7.w1(this.currentAccount).k0(null);
    }

    public final void e5(float f) {
        ym3[] ym3VarArr = this.i0;
        if (ym3VarArr != null) {
            int paddingTop = ym3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                ym3[] ym3VarArr2 = this.i0;
                if (i >= ym3VarArr2.length) {
                    break;
                }
                ym3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.R) {
            return;
        }
        this.R = f;
        n41 n41Var = this.t3;
        if (n41Var != null) {
            n41Var.l();
        }
        if (this.J3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            lo loVar = this.J3;
            float f2 = (int) f;
            float f3 = loVar.f;
            loVar.h = f2;
            loVar.setTranslationY(f3 + f2);
            this.J3.setAlpha(trh.a(currentActionBarHeight, 0.0f, 1.0f));
            this.J3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        h3();
        this.fragmentView.invalidate();
    }

    public final void f3() {
        Z2();
        qu4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final /* synthetic */ void f4() {
        if (this.k4.g()) {
            gj7.w1(this.currentAccount).C4(0L, "USERPIC_SETUP");
            y5();
        }
    }

    public final void f5(float f) {
        this.C1 = f;
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (fna.o() != 0) {
            crh.e(32768);
        }
        w5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        g16 g16Var = this.P0;
        if (g16Var != null) {
            g16Var.v();
        }
    }

    public final void g3() {
        String M0 = ki6.M0(A3() > 0.5f ? 2131745268 : 2131745375, null);
        this.b0.r.setContentDescription(M0);
        this.b0.r.setHint(M0);
    }

    public final void g4(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        if (i != 102) {
            S4(arrayList, i, false, false, null);
            return;
        }
        getMessagesController().o0 = true;
        S4(arrayList, i, false, false, z ? hashSet : null);
        gj7 messagesController = getMessagesController();
        messagesController.o0 = false;
        messagesController.getNotificationCenter().k(yv7.r, Boolean.TRUE);
        getMessagesController().H(this.b3);
        int i2 = this.b3;
        if (i2 == 0 || v3(this.currentAccount, this.i0[0].s, i2, false).size() != 0) {
            return;
        }
        this.i0[0].a.setEmptyView(null);
        this.i0[0].x.setVisibility(4);
        finishFragment();
    }

    public final void g5(CharSequence charSequence, String str) {
        if (str == null || str.isEmpty()) {
            this.J2 = null;
            this.K2 = null;
            return;
        }
        this.J2 = str;
        this.K2 = null;
        this.I2 = null;
        if (this.G1 != null) {
            K2(charSequence);
        } else {
            this.e4 = charSequence;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final er5 getBackButtonState() {
        return (N3() || this.K3.f) ? er5.a : er5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g4, 1.0f);
            this.j4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? yv7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.g4, 1.0f);
        this.j4 = ofFloat2;
        ofFloat2.addUpdateListener(new ek3(this, (byte) 1));
        this.j4.setInterpolator(h63.g);
        this.j4.setDuration(i);
        this.j4.start();
        return this.j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0246 A[SYNTHETIC] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList getThemeDescriptions() {
        int i;
        View view;
        View view2;
        ArrayList arrayList = new ArrayList();
        r7 r7Var = this.q0;
        if (r7Var != null) {
            arrayList.add(new eke(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.n8));
        }
        int i2 = this.b3;
        hm3 hm3Var = this.G0;
        if (i2 == 0) {
            if (hm3Var != null) {
                arrayList.add(new eke(hm3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
            }
            arrayList.add(new eke(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{aje.q1}, (dke) null, !this.a0 ? aje.u8 : aje.Pl));
            arrayList.add(new eke(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.w8));
            arrayList.add(new eke(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x8));
        } else {
            if (hm3Var != null) {
                arrayList.add(new eke(hm3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
            }
            arrayList.add(new eke(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{aje.q1}, (dke) null, !this.a0 ? aje.J8 : aje.Pl));
            arrayList.add(new eke(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.K8));
            arrayList.add(new eke(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.L8));
        }
        arrayList.add(new eke(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.r8));
        NumberTextView numberTextView = this.m1;
        int i3 = aje.s8;
        arrayList.add(new eke(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        if (this.D0 != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar == null || !aVar.D()) {
                arrayList.add(new eke(this.D0, 0, new Class[]{bl4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (dke) null, aje.E8));
                arrayList.add(new eke(this.D0.getTabsContainer(), 262148, new Class[]{yk4.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.C8));
                arrayList.add(new eke(this.D0.getTabsContainer(), 262148, new Class[]{yk4.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.D8));
                arrayList.add(new eke(this.D0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.F8));
            } else {
                arrayList.add(new eke(this.D0, 0, new Class[]{bl4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (dke) null, aje.pi));
                arrayList.add(new eke(this.D0.getTabsContainer(), 262148, new Class[]{yk4.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.oi));
                arrayList.add(new eke(this.D0.getTabsContainer(), 262148, new Class[]{yk4.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.ni));
            }
        }
        arrayList.addAll(sxh.a(new v20(this, (byte) 6), aje.q8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                hm3 hm3Var2 = this.G0;
                if (hm3Var2 != null) {
                    view = hm3Var2.e0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new eke(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.c6));
                        arrayList.add(new eke(view2, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, aje.b6));
                        int i5 = id5.h;
                        arrayList.add(new eke(view2, 4, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.i6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                ym3[] ym3VarArr = this.i0;
                if (ym3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < ym3VarArr.length ? ym3VarArr[i4].a : null;
                    view2 = view;
                    if (view2 == null) {
                    }
                    i4++;
                }
            }
        }
        if (this.i0 != null) {
            int i6 = 0;
            while (true) {
                ym3[] ym3VarArr2 = this.i0;
                if (i6 >= ym3VarArr2.length) {
                    break;
                }
                if (this.b3 == 0) {
                    vm3 vm3Var = ym3VarArr2[i6].a;
                    int i7 = aje.X5;
                    arrayList.add(new eke(vm3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i7));
                    i = i7;
                } else {
                    vm3 vm3Var2 = ym3VarArr2[i6].a;
                    int i8 = aje.X5;
                    arrayList.add(new eke(vm3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i8));
                    i = i8;
                }
                boolean z = fna.a;
                int i9 = aje.k6;
                arrayList.add(new eke(this.i0[i6].a, 0, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, i9));
                arrayList.add(new eke(this.i0[i6].a, 0, new Class[]{tfe.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, i9));
                arrayList.add(new eke(this.i0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
                this.i0[i6].d.getClass();
                arrayList.add(new eke((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.C0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new eke(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.oj));
            i10++;
        }
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.c5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.d5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.g5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.h5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.i5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.k7));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.j5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.k5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.l5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.D5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.j7));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.n5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.o5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.p5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.q5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.r5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.s5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.t5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.y5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.C5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.u5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.v5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.w5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.z5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.E5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.G5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.H5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.I5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.J5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.K5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.L5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.M5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.O5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.P5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.rj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.sj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.wj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.xj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.yj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.zj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Aj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Bj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Cj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Dj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ej));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Fj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Gj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ch));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Dh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Eh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Fh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Gh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Hh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ih));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Jh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Kh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Lh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Mh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Nh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Oh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Rh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Sh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Th));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ph));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Qh));
        mm4 mm4Var = this.f0;
        if (mm4Var != null) {
            arrayList.addAll(mm4Var.getThemeDescriptions());
            this.f0.updateColors();
        }
        du3 du3Var = this.l0;
        if (du3Var != null) {
            du3Var.updateColors();
            this.l0.invalidate();
        }
        hm3 hm3Var3 = this.G0;
        if (hm3Var3 != null) {
            c5a c5aVar = hm3Var3.f0;
            SparseArray sparseArray = hm3Var3.h;
            sc8 sc8Var = hm3Var3.e0;
            for (int i11 = 0; i11 < sc8Var.getChildCount(); i11++) {
                View childAt = sc8Var.getChildAt(i11);
                if ((childAt instanceof t39) || (childAt instanceof xi3) || (childAt instanceof ll5)) {
                    arrayList.add(new eke(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
                }
            }
            for (int i12 = 0; i12 < hm3Var3.getChildCount(); i12++) {
                if (hm3Var3.getChildAt(i12) instanceof ul4) {
                    arrayList.addAll(((ul4) hm3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof ul4) {
                    arrayList.addAll(((ul4) view3).getThemeDescriptions());
                }
            }
            ul4 ul4Var = hm3Var3.S0;
            if (ul4Var != null) {
                arrayList.addAll(ul4Var.getThemeDescriptions());
            }
            arrayList.add(new eke(c5aVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
            arrayList.add(new eke(c5aVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.s6));
            arrayList.addAll(sxh.a(new v20(hm3Var3, (byte) 17), aje.s8));
        }
        yn3 yn3Var = this.R1;
        byte b = 18;
        if (yn3Var != null) {
            arrayList.addAll(sxh.a(new v20(new ed3((Object) yn3Var, (byte) 8), b), aje.X5, aje.A6, aje.s6));
        }
        z3f z3fVar = this.S1;
        if (z3fVar != null) {
            arrayList.addAll(sxh.a(new v20(new ed3((Object) z3fVar, (byte) 9), b), aje.X5, aje.A6, aje.s6, aje.C6, aje.k7));
        }
        m9 m9Var = this.Q1;
        if (m9Var != null) {
            arrayList.addAll(sxh.a(new v20(new ed3((Object) m9Var, (byte) 10), b), aje.X5, aje.A6, aje.s6, aje.C6, aje.k7));
        }
        return arrayList;
    }

    public final void h3() {
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - trh.a(((-this.R) - y3()) / nm.M(48.0f), 0.0f, 1.0f);
        float max = (this.W0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.z3, this.h.e)) * Math.max(this.b.e, (1.0f - A3()) * a);
        this.b0.setAlpha(max);
        this.b0.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final void h4(int i, long j, tub tubVar, boolean z, boolean z2) {
        tub tubVar2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        H3(false);
        if (i == 103 && pe2.T(tubVar)) {
            tubVar2 = tubVar;
            if (!tubVar2.megagroup || pe2.t0(tubVar2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            tubVar2 = tubVar;
        }
        if (i == 102 && (i4 = this.b3) != 0 && v3(this.currentAccount, this.i0[0].s, i4, false).size() == 1) {
            this.i0[0].x.setVisibility(4);
        }
        int i5 = -1;
        if (i == 102) {
            c5(true, true);
            if (this.W1 != null) {
                i3 = 0;
                while (i3 < this.W1.size()) {
                    if (((yxb) this.W1.get(i3)).id == j) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            i3 = -1;
            P2();
            i2 = i3;
        } else {
            i2 = -1;
        }
        UndoView D3 = D3();
        if (D3 != null) {
            D3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new kk3(this, i, j, tubVar2, z, z2));
        }
        ArrayList arrayList2 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                break;
            }
            if (((yxb) arrayList2.get(i6)).id == j) {
                i5 = i6;
                break;
            }
            i6++;
        }
        if (i == 102) {
            if (i2 < 0 || i5 >= 0 || (arrayList = this.W1) == null) {
                c5(false, true);
                return;
            }
            arrayList.remove(i2);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void h5(float f) {
        if (fna.o() <= 0) {
            boolean z = y21.a;
            return;
        }
        if (this.g4 != f) {
            boolean z2 = true;
            if (fna.o() > 1 && crh.e(32768)) {
                z2 = false;
            }
            this.h4 = z2;
            this.g4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.h4) {
                float f2 = (1.0f - this.g4) * (-nm.M(40.0f));
                ql3 ql3Var = this.I0;
                if (ql3Var != null) {
                    ql3Var.setTranslationX(f2);
                }
                mm3 mm3Var = this.b0;
                if (mm3Var != null) {
                    mm3Var.setTranslationX(f2);
                }
                tl3 tl3Var = this.K3;
                if (tl3Var == null || tl3Var.getFragmentView() == null || this.H) {
                    return;
                }
                this.K3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -nm.M(4.0f);
            float f4 = 1.0f - this.g4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            ql3 ql3Var2 = this.I0;
            if (ql3Var2 != null) {
                ql3Var2.setScaleX(f6);
                this.I0.setScaleY(f6);
                this.I0.setTranslationX(f5);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            mm3 mm3Var2 = this.b0;
            if (mm3Var2 != null) {
                mm3Var2.setTranslationX(f5);
                this.b0.setScaleX(f6);
                this.b0.setScaleY(f6);
            }
            tl3 tl3Var2 = this.K3;
            if (tl3Var2 == null || tl3Var2.getFragmentView() == null) {
                return;
            }
            if (!this.H) {
                this.K3.getFragmentView().setScaleX(f6);
                this.K3.getFragmentView().setScaleY(f6);
                this.K3.getFragmentView().setTranslationX(f5);
            }
            this.K3.getFragmentView().setPivotX(0.0f);
            this.K3.getFragmentView().setPivotY(0.0f);
        }
    }

    public final void i3() {
        if (this.d0 != null) {
            float f = (this.e0 != null ? 1.0f : 0.0f) * this.b.e;
            float V1 = nm.V1(0.98f, 1.0f, f);
            this.d0.setScaleX(V1);
            this.d0.setScaleY(V1);
            this.d0.setAlpha(f);
            this.d0.setVisibility(f > 0.0f ? 0 : 8);
        }
        sff sffVar = this.e0;
        fo0 fo0Var = this.s;
        if (sffVar != null) {
            float f2 = 1.0f - fo0Var.e;
            sffVar.setAlpha(f2);
            this.e0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        mm4 mm4Var = this.f0;
        if (mm4Var != null) {
            float f3 = fo0Var.e;
            mm4Var.setAlpha(f3);
            this.f0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", b6f.h(this.currentAccount).e());
        presentFragment(new yv1(bundle));
    }

    public final void i5(ym3 ym3Var, float f) {
        if (this.X != f) {
            this.X = f;
            byte b = 0;
            if (f == 0.0f) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            ym3Var.a.setViewsOffset(f);
            ym3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= nm.M(90.0f) || this.Y) {
                return;
            }
            ql3 ql3Var = this.I0;
            ValueAnimator valueAnimator = ql3Var.L0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                ql3Var.i(ql3Var.t0, true);
                this.Y = true;
                getOrCreateStoryViewer().u(new nk3(this, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        tl3 tl3Var;
        return (this.o2 || (tl3Var = this.K3) == null || tl3Var.getFragment() == null) ? ro2.h(getThemedColor(aje.X5)) > 0.699999988079071d : this.K3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j3(boolean z) {
        if (this.G0 == null || this.actionBar == null) {
            return;
        }
        int i = nm.n;
        int M = nm.M(this.a);
        int i2 = this.t4;
        if (i2 < 0) {
            i2 = this.actionBar.getMeasuredHeight();
        }
        int M2 = M + i2 + (this.e0 != null ? nm.M(50.0f) : 0);
        cn3 cn3Var = this.O1;
        int c = M2 + (cn3Var != null ? (int) cn3Var.c(nm.M(7.0f)) : 0);
        hm3 hm3Var = this.G0;
        SparseArray sparseArray = hm3Var.h;
        hm3Var.Z0 = c;
        hm3Var.a1 = i;
        sc8 sc8Var = hm3Var.e0;
        if (z) {
            sc8Var.y1(0, c, 0, i);
        } else {
            sc8Var.setPadding(0, c, 0, i);
        }
        hm3Var.S0.j(hm3Var.Z0, hm3Var.a1, z);
        c5a c5aVar = hm3Var.f0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c5aVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = hm3Var.Z0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != hm3Var.a1) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = hm3Var.a1;
            c5aVar.requestLayout();
        }
        p5a.Q(hm3Var.l0, hm3Var.o0, hm3Var.Z0, hm3Var.a1, z);
        p5a.Q(hm3Var.q0, hm3Var.t0, hm3Var.Z0, hm3Var.a1, z);
        p5a.Q(hm3Var.x0, hm3Var.A0, hm3Var.Z0, hm3Var.a1, z);
        zr8 zr8Var = hm3Var.v0;
        int i5 = hm3Var.Z0;
        int i6 = hm3Var.a1;
        zr8Var.setClipToPadding(false);
        t4f t4fVar = zr8Var.c;
        zr8Var.N = z;
        zr8Var.setPadding(0, i5, 0, i6);
        if (z) {
            t4fVar.y1(0, i5, 0, i6);
        } else {
            t4fVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) t4fVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        zr8Var.N = false;
        e4a e4aVar = hm3Var.M0;
        if (e4aVar != null) {
            e4aVar.b(hm3Var.Z0, hm3Var.a1, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof ul4) {
                ((ul4) view).j(hm3Var.Z0, hm3Var.a1, z);
            }
        }
        for (int i8 = 0; i8 < hm3Var.getChildCount(); i8++) {
            if (hm3Var.getChildAt(i8) instanceof ul4) {
                ((ul4) hm3Var.getChildAt(i8)).j(hm3Var.Z0, hm3Var.a1, z);
            }
        }
    }

    public final void j4(ppb ppbVar, LaunchActivity launchActivity) {
        ppbVar.side_menu_disclaimer_needed = false;
        ppbVar.inactive = false;
        LaunchActivity.H0(launchActivity, this.currentAccount, ppbVar, null, true);
        sy6 e0 = sy6.e0(this.currentAccount);
        wpb wpbVar = e0.b;
        if (wpbVar != null) {
            e0.getMessagesStorage().a.b(new xd7((Object) e0, (Object) wpbVar, e0.a, e0.e, (byte) 8));
        }
    }

    public final void j5() {
        getContactsController().B();
        kt ktVar = new kt(getParentActivity(), this.currentAccount, getResourceProvider(), new zg3(this, r1, (byte) 3), new ed3((Object) r1, (byte) 6));
        dz0 j = vs8.j(getParentActivity(), false, 1, getResourceProvider());
        j.Q = ktVar;
        j.V0 = (byte) 49;
        j.show();
        dz0[] dz0VarArr = {j};
        j.F(aje.b5);
    }

    @Override // cq6
    public final d75 k() {
        return this.v4;
    }

    public final void k3() {
        if (this.O1 != null) {
            float V1 = nm.V1(0.98f, 1.0f, 1.0f);
            this.O1.setAlpha(1.0f);
            this.O1.setScaleX(V1);
            this.O1.setScaleY(V1);
            this.O1.setVisibility(0);
        }
    }

    public final void k4(ppb ppbVar, LaunchActivity launchActivity) {
        r3e r3eVar = new r3e();
        r3eVar.bot = gj7.w1(this.currentAccount).s1(ppbVar.bot_id);
        r3eVar.enabled = true;
        r3eVar.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(r3eVar, new dp0((Object) this, (Object) ppbVar, (Object) launchActivity, (byte) 22), 66);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0132, code lost:
    
        if ((r25.size() + r11.h.size()) > 100) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k5(xi3 xi3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        byte b2;
        LinearLayout linearLayout;
        zm3 zm3Var;
        char c;
        long j3;
        ni7 ni7Var;
        boolean[] zArr;
        ?? r5;
        zm3 zm3Var2;
        long j4;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        int i3;
        int i4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        final long j5;
        int i5;
        boolean z5;
        int i6;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
        ArrayList arrayList2;
        bm3 bm3Var;
        a8 a8Var;
        boolean z6;
        final zm3 zm3Var3 = this;
        int i7 = yv7.s;
        boolean Y = pe2.Y(xi3Var.k2);
        byte b3 = 0;
        if (!xi3Var.U()) {
            long dialogId = xi3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = xi3Var.getMessageId();
            if (!fj3.B(dialogId)) {
                if (fj3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (zm3Var3.d3 == 0 || ((b = cr2.b(zm3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        tub O0 = zm3Var3.getMessagesController().O0(Long.valueOf(-dialogId));
                        if (messageId == 0 || O0 == null || O0.migrated_to == null) {
                            j2 = dialogId;
                        } else {
                            bundle.putLong("migrated_to", dialogId);
                            j2 = -O0.migrated_to.channel_id;
                        }
                        bundle.putLong("chat_id", -j2);
                    }
                }
                if (messageId != 0) {
                    bundle.putInt("message_id", messageId);
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Long.valueOf(dialogId));
                boolean z7 = zm3Var3.d3 == j && zm3Var3.getMessagesController().r4.X0.f && zm3Var3.getMessagesController().Q0 && zm3Var3.getMessagesController().L0 != null && zm3Var3.getMessagesController().L0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(zm3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    bm3 bm3Var2 = new bm3(zm3Var3.getParentActivity(), b3);
                    LinearLayout linearLayout3 = new LinearLayout(zm3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    bm3Var2.addView(linearLayout3);
                    int size = zm3Var3.getMessagesController().L0.size();
                    int i8 = 0;
                    a8 a8Var2 = null;
                    while (i8 < size) {
                        final ni7 ni7Var2 = (ni7) zm3Var3.getMessagesController().L0.get(i8);
                        if (ni7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            final boolean a = ni7Var2.a(j5.a(zm3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList z0 = wl4.z0(zm3Var3, ni7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            a8 a8Var3 = new a8(2, null, zm3Var3.getParentActivity(), false, false);
                            a8Var3.setChecked(a);
                            String str = ni7Var2.b;
                            TextPaint paint = a8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            bm3 bm3Var3 = bm3Var2;
                            Spannable P5 = xa7.P5(nz3.m(str, paint.getFontMetricsInt(), false, null, 0), ni7Var2.c, a8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            a8Var3.setEmojiCacheType(ni7Var2.n ? 26 : 0);
                            i5 = size;
                            a8Var3.k(P5, 0, new js4(zm3Var3.getParentActivity(), R.drawable.msg_folders, ni7Var2.m));
                            a8Var3.getTextView().setEmojiColor(zm3Var3.getThemedColor(aje.xi));
                            a8Var3.setMinimumWidth(yv7.p2);
                            z5 = Y;
                            i6 = i8;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                            arrayList2 = arrayList4;
                            bm3Var = bm3Var3;
                            a8Var = a8Var3;
                            z6 = z7;
                            dialogId = j5;
                            a8Var.setOnClickListener(new View.OnClickListener() { // from class: uk3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    ni7 ni7Var3 = ni7Var2;
                                    LongSparseIntArray longSparseIntArray = ni7Var3.j;
                                    zm3 zm3Var4 = zm3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = z0;
                                    long j7 = j5;
                                    if (z8) {
                                        ni7Var3.h.remove(Long.valueOf(j7));
                                        ni7Var3.i.add(Long.valueOf(j7));
                                        hk4.H0(ni7Var3, ni7Var3.g, ni7Var3.b, ni7Var3.c, ni7Var3.n, ni7Var3.m, ni7Var3.h, ni7Var3.i, longSparseIntArray, false, false, true, true, false, zm3Var4, null);
                                        zm3Var4.D3().k(j7, 21, Integer.valueOf(arrayList6.size()), ni7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                                                ni7Var3.i.remove(arrayList6.get(i9));
                                            }
                                            ni7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            hk4.H0(ni7Var3, ni7Var3.g, ni7Var3.b, ni7Var3.c, ni7Var3.n, ni7Var3.m, ni7Var3.h, ni7Var3.i, longSparseIntArray, false, false, true, true, false, zm3Var4, null);
                                            ni7Var3 = ni7Var3;
                                        }
                                        zm3Var4.D3().k(j6, 20, Integer.valueOf(arrayList5.size()), ni7Var3, null, null);
                                    }
                                    zm3Var4.H3(true);
                                    zm3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(a8Var);
                            zm3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            bm3Var2 = bm3Var;
                            Y = z5;
                            z7 = z6;
                            size = i5;
                            a8Var2 = a8Var;
                            i8 = i6 + 1;
                            arrayList3 = arrayList2;
                        }
                        arrayList2 = arrayList3;
                        i5 = size;
                        z5 = Y;
                        i6 = i8;
                        a8Var = a8Var2;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                        bm3Var = bm3Var2;
                        z6 = z7;
                        dialogId = j5;
                        zm3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        bm3Var2 = bm3Var;
                        Y = z5;
                        z7 = z6;
                        size = i5;
                        a8Var2 = a8Var;
                        i8 = i6 + 1;
                        arrayList3 = arrayList2;
                    }
                    arrayList = arrayList3;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                    z = Y;
                    a8 a8Var4 = a8Var2;
                    bm3 bm3Var4 = bm3Var2;
                    z2 = z7;
                    b2 = 2;
                    if (a8Var4 != null) {
                        a8Var4.o(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        linearLayout = linearLayout2;
                    } else {
                        j8 j8Var = new j8(aje.B8, getResourceProvider(), getParentActivity());
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        a8 a8Var5 = new a8(getParentActivity(), true, false);
                        a8Var5.k(ki6.M0(2131753710, null), R.drawable.ic_ab_back, null);
                        a8Var5.setMinimumWidth(yv7.p2);
                        a8Var5.setOnClickListener(new th3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr5, b2));
                        linearLayout2.addView(a8Var5);
                        linearLayout2.addView(j8Var, nqh.o(-1, 8));
                        linearLayout2.addView(bm3Var4);
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        linearLayout = linearLayout2;
                    }
                } else {
                    arrayList = arrayList3;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                    z = Y;
                    z2 = z7;
                    b2 = 2;
                    linearLayout = null;
                }
                e[] eVarArr = new e[1];
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, z2 ? (byte) 3 : b2, getResourceProvider(), getParentActivity());
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0] = actionBarPopupWindow$ActionBarPopupWindowLayout;
                if (z2) {
                    int[] iArr = {actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout)};
                    a8 a8Var6 = new a8(getParentActivity(), true, false);
                    a8Var6.k(ki6.M0(2131750735, null), R.drawable.msg_addfolder, null);
                    a8Var6.setMinimumWidth(yv7.p2);
                    a8Var6.setOnClickListener(new uh3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new zn2(eVarArr, (byte) 27));
                }
                if (z) {
                    zm3Var = this;
                    c = 0;
                } else {
                    a8 a8Var7 = new a8(getParentActivity(), !z2, false);
                    if (xi3Var.getHasUnread()) {
                        a8Var7.k(ki6.M0(2131748320, null), R.drawable.msg_markread, null);
                    } else {
                        a8Var7.k(ki6.M0(2131748319, null), R.drawable.msg_markunread, null);
                    }
                    a8Var7.setMinimumWidth(yv7.p2);
                    zm3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    a8Var7.setOnClickListener(new uh(zm3Var, xi3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                yxb yxbVar = (yxb) zm3Var.getMessagesController().W.f(dialogId);
                int i9 = zm3Var.i0[c].s;
                boolean z8 = (i9 == 7 || i9 == 8) && (!zm3Var.actionBar.D() || zm3Var.actionBar.E(null));
                if (z8) {
                    j3 = dialogId;
                    ni7Var = zm3Var.getMessagesController().Q[zm3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    ni7Var = null;
                }
                if (zm3Var.P3(yxbVar)) {
                    zArr = zArr2;
                    r5 = 0;
                } else {
                    ArrayList Y0 = zm3Var.getMessagesController().Y0(zm3Var.b3);
                    int size2 = Y0.size();
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        if (i10 >= size2) {
                            zArr = zArr2;
                            z4 = z8;
                            break;
                        }
                        yxb yxbVar2 = (yxb) Y0.get(i10);
                        ArrayList arrayList5 = Y0;
                        if (!(yxbVar2 instanceof kyb)) {
                            zArr = zArr2;
                            if (!zm3Var.P3(yxbVar2)) {
                                z4 = z8;
                                if (!zm3Var.getMessagesController().K2(yxbVar2.id, false)) {
                                    break;
                                }
                                i10++;
                                Y0 = arrayList5;
                                zArr2 = zArr;
                                z8 = z4;
                            } else if (fj3.B(yxbVar2.id)) {
                                i12++;
                            } else {
                                i11++;
                            }
                        } else {
                            zArr = zArr2;
                        }
                        z4 = z8;
                        i10++;
                        Y0 = arrayList5;
                        zArr2 = zArr;
                        z8 = z4;
                    }
                    if (yxbVar == null || zm3Var.P3(yxbVar)) {
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                    } else {
                        boolean B = fj3.B(j3);
                        int i13 = !B ? 1 : 0;
                        if (ni7Var == null || !ni7Var.h.contains(Long.valueOf(j3))) {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 0;
                        } else {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 1;
                        }
                    }
                    int f = (!z4 || ni7Var == null) ? (zm3Var.b3 == 0 && ni7Var == null) ? zm3Var.getUserConfig().p() ? zm3Var.getMessagesController().r4.o1.f() : zm3Var.getMessagesController().r4.n1.f() : zm3Var.getUserConfig().p() ? zm3Var.getMessagesController().j3 : zm3Var.getMessagesController().i3 : 100 - ni7Var.h.size();
                    boolean z9 = i3 + i12 <= f && (i4 + i11) - i2 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                }
                if (zArr[r5]) {
                    a8 a8Var8 = new a8(zm3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (zm3Var.P3(yxbVar)) {
                        a8Var8.k(ki6.M0(2131743293, null), R.drawable.msg_unpin, null);
                    } else {
                        a8Var8.k(ki6.M0(2131746809, null), R.drawable.msg_pin, null);
                    }
                    a8Var8.setMinimumWidth(yv7.p2);
                    long j7 = j3;
                    wp0 wp0Var = new wp0(zm3Var, ni7Var, yxbVar, j7, (byte) 2);
                    zm3Var2 = zm3Var;
                    j4 = j7;
                    a8Var8.setOnClickListener(wp0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var8);
                } else {
                    zm3Var2 = zm3Var;
                    j4 = j3;
                }
                if (fj3.D(j4) && n6f.D(zm3Var2.getMessagesController().b2(Long.valueOf(j4)))) {
                    z3 = true;
                    i = 0;
                } else {
                    a8 a8Var9 = new a8(zm3Var2.getParentActivity(), false, false);
                    if (zm3Var2.getMessagesController().t2(j4, 0L, null)) {
                        a8Var9.k(ki6.M0(2131743298, null), R.drawable.msg_unmute, null);
                    } else {
                        a8Var9.k(ki6.M0(2131747948, null), R.drawable.msg_mute, null);
                    }
                    a8Var9.setMinimumWidth(yv7.p2);
                    z3 = true;
                    a8Var9.setOnClickListener(new l00(zm3Var2, j4, true ? 1 : 0));
                    i = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var9);
                }
                if (z) {
                    if (zm3Var2.s2 != null) {
                        zm3Var2.getNotificationCenter().k(i7, new Object[i]);
                    }
                    zm3Var2.U4();
                    zm3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    zm3 zm3Var4 = new zm3(bundle2);
                    Point point = nm.q;
                    if (point.x > point.y) {
                        eVarArr[0] = zm3Var4;
                        zm3Var2.presentFragmentAsPreview(zm3Var4);
                        return false;
                    }
                    eVarArr[0] = zm3Var4;
                    zm3Var2.presentFragmentAsPreviewWithMenu(zm3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                    return false;
                }
                a8 a8Var10 = new a8(zm3Var2.getParentActivity(), i, z3);
                a8Var10.setIconColor(zm3Var2.getThemedColor(aje.j7));
                int i14 = aje.k7;
                a8Var10.setTextColor(zm3Var2.getThemedColor(i14));
                a8Var10.i(0.12f, i14);
                a8Var10.k(ki6.M0(2131751521, null), R.drawable.msg_delete, null);
                a8Var10.setMinimumWidth(yv7.p2);
                a8Var10.setOnClickListener(new uh3(zm3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var10);
                if (!zm3Var2.getMessagesController().C(bundle, zm3Var2, null, null)) {
                    return false;
                }
                if (zm3Var2.s2 != null) {
                    zm3Var2.getNotificationCenter().k(i7, new Object[0]);
                }
                zm3Var2.U4();
                zm3Var2.parentLayout.setHighlightActionButtons(true);
                yv1 yv1Var = new yv1(bundle);
                Point point2 = nm.q;
                if (point2.x > point2.y) {
                    eVarArr[0] = yv1Var;
                    zm3Var2.presentFragmentAsPreview(yv1Var);
                    return true;
                }
                eVarArr[0] = yv1Var;
                zm3Var2.presentFragmentAsPreviewWithMenu(yv1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                yv1Var.sa = true;
                try {
                    yv1Var.t1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (xi3Var.getCurrentDialogFolderId() == 1) {
            J4(xi3Var);
            return false;
        }
        return false;
    }

    public boolean l3() {
        return this.W0 == 10;
    }

    public final void l4(ppb ppbVar, LaunchActivity launchActivity) {
        if (ppbVar.inactive || ppbVar.side_menu_disclaimer_needed) {
            wa7.U(getParentActivity(), new sh7(this, ppbVar, launchActivity, (byte) 15), null);
        } else {
            LaunchActivity.H0(launchActivity, this.currentAccount, ppbVar, null, true);
        }
    }

    public final void l5(boolean z) {
        byte b = 1;
        this.c.a(z, true);
        if (this.q0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.Y3;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Y3 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.Y3 = animatorSet2;
        animatorSet2.setDuration(180L);
        r7 r7Var = this.q0;
        if (z) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setSelected(false);
            Drawable background = this.q0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.q0, (Property<r7, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.Y3.playTogether(arrayList);
        this.Y3.addListener(new zl3(this, z, b));
        this.Y3.start();
    }

    public final void m3() {
        if (!nm.S1()) {
            this.a2 = true;
            return;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.t(true);
        }
        TLObject tLObject = this.c2;
        if (tLObject != null) {
            hm3 hm3Var = this.G0;
            if (hm3Var != null) {
                hm3Var.h0.Q(this.b2, tLObject);
            }
            this.c2 = null;
        }
    }

    public final /* synthetic */ void m4(ppb ppbVar) {
        ny0.l(this.currentAccount, ppbVar.bot_id, null);
    }

    public final void m5() {
        if (this.E0 || !getMessagesController().Q0 || !getMessagesController().s3 || this.D0 == null || !getMessagesController().V0().isEmpty() || this.isPaused || !getUserConfig().T || this.inPreviewMode) {
            return;
        }
        SharedPreferences g1 = gj7.g1();
        if (g1.getBoolean("filterhint", false)) {
            return;
        }
        g1.edit().putBoolean("filterhint", true).apply();
        nm.i3(new bk3(this, (byte) 2), 1000L);
    }

    public final void n3() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || !aVar.r0) {
            return;
        }
        aVar.t(true);
        this.v3 = false;
        A5(true, true);
    }

    public final /* synthetic */ void n4(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.z3 = floatValue;
        this.i0[0].setTranslationY((-f) * floatValue);
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.z3);
            }
        }
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        h3();
        Z2();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n5() {
        int i;
        int i2;
        ArrayList<ppb> arrayList;
        ArrayList<ppb> arrayList2;
        LaunchActivity launchActivity;
        byte b;
        float f;
        qpb qpbVar;
        fk3 fk3Var;
        zg3 zg3Var;
        a8 a8Var;
        wie wieVar;
        int intValue;
        Integer num;
        int i3;
        g16 K = g16.K(this, this.o0);
        int i4 = aje.u8;
        K.V(getThemedColor(i4), getThemedColor(i4));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.d3 != 0) {
            if (pe2.N(this.e3)) {
                K.b(R.drawable.msg_customize, ki6.M0(2131751836, null), new bk3(this, b2), false);
                K.k();
            }
            K.h(new bk3(this, (byte) 11), ki6.M0(2131751835, null), this.e3.collapsed_in_dialogs);
            K.h(new bk3(this, (byte) 12), ki6.M0(2131751834, null), !this.e3.collapsed_in_dialogs);
            K.c0();
            K.a0(-nm.M(64.0f));
            return;
        }
        if (N3()) {
            K.b(R.drawable.msg_customize, ki6.M0(2131754096, null), new bk3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, ki6.M0(2131748918, null), new bk3(this, (byte) 14), false);
            K.c0();
            K.a0(-nm.M(64.0f));
            return;
        }
        wie wieVar2 = this.resourceProvider;
        if (wieVar2 != null ? wieVar2.a() : aje.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743749;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743748;
        }
        K.b(i, ki6.M0(i2, null), new bk3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, ki6.M0(2131751703, null), new bk3(this, b4), false);
        K.b(R.drawable.msg_calls, ki6.M0(2131752539, null), new bk3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, ki6.M0(2131747907, null), new bk3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, ki6.M0(2131745463, null), new bk3(this, (byte) 19), false);
        a aVar = a.a;
        byte b5 = 2;
        if (getMessagesController().r4.C0.f) {
            K.b(R.drawable.ic_gram, ki6.M0(2131742638, null), new bk3(this, (byte) 9), false);
        } else {
            wpb wpbVar = sy6.e0(b6f.w0).b;
            if (launchActivity2 != null && wpbVar != null && (arrayList = wpbVar.bots) != null && !arrayList.isEmpty()) {
                ArrayList<ppb> arrayList3 = wpbVar.bots;
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    ppb ppbVar = arrayList3.get(i5);
                    i5++;
                    ppb ppbVar2 = ppbVar;
                    if (ppbVar2.show_in_side_menu) {
                        fk3 fk3Var2 = new fk3(this, ppbVar2, launchActivity2, b3);
                        zg3 zg3Var2 = new zg3(this, ppbVar2, b5);
                        wie wieVar3 = K.d;
                        b = b4;
                        if (K.e == null) {
                            arrayList2 = arrayList3;
                            launchActivity = launchActivity2;
                        } else {
                            int i6 = aje.z8;
                            f = f2;
                            int i7 = aje.y8;
                            a8 a8Var2 = new a8(0, K.d, K.e, false, false);
                            a8Var2.setPadding(nm.M(18.0f), b3, nm.M(18.0f), b3);
                            boolean z = ppbVar2.side_menu_disclaimer_needed;
                            String str = ppbVar2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = tfe.b(str);
                            }
                            Pattern pattern = sy6.X1;
                            ArrayList<qpb> arrayList4 = ppbVar2.icons;
                            int size2 = arrayList4.size();
                            arrayList2 = arrayList3;
                            int i8 = 0;
                            while (true) {
                                if (i8 >= size2) {
                                    launchActivity = launchActivity2;
                                    qpbVar = null;
                                    break;
                                }
                                qpb qpbVar2 = arrayList4.get(i8);
                                int i9 = i8 + 1;
                                qpb qpbVar3 = qpbVar2;
                                launchActivity = launchActivity2;
                                if (qpbVar3.name.equals("android_side_menu_static")) {
                                    qpbVar = qpbVar3;
                                    break;
                                } else {
                                    i8 = i9;
                                    launchActivity2 = launchActivity;
                                }
                            }
                            if (qpbVar != null) {
                                lob f3 = at3.f(qpbVar.icon, aje.W6, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.D0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : aje.u0(i6, wieVar3), PorterDuff.Mode.SRC_IN);
                                }
                                yt5 b6 = yt5.b(qpbVar.icon);
                                fk3Var = fk3Var2;
                                a8Var = a8Var2;
                                wieVar = wieVar3;
                                zg3Var = zg3Var2;
                                a8Var.l(charSequence, b6, "24_24", f3, ppbVar2);
                                cg0 cg0Var = a8Var.h;
                                if (cg0Var != null) {
                                    cg0Var.setLayoutParams(nqh.e(24, 24, (ki6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                fk3Var = fk3Var2;
                                zg3Var = zg3Var2;
                                a8Var = a8Var2;
                                wieVar = wieVar3;
                                a8Var.k(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.C0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.D0 == null) {
                                a8Var.c(i7, i6);
                                Integer num4 = K.D0;
                                a8Var.setIconColorImage(num4 == null ? num4.intValue() : aje.u0(i6, wieVar));
                                num = K.E0;
                                if (num == null) {
                                    a8Var.setSelectorColor(num.intValue());
                                } else {
                                    a8Var.i(0.12f, i7);
                                }
                                a8Var.setOnClickListener(new vy5(K, fk3Var, (byte) 1));
                                a8Var.setOnLongClickListener(new u0(K, zg3Var, (byte) 4));
                                i3 = K.j0;
                                if (i3 <= 0) {
                                    a8Var.setMinimumWidth(nm.M(i3));
                                    K.r(a8Var, nqh.o(K.j0, -2));
                                } else {
                                    K.r(a8Var, nqh.o(-1, -2));
                                }
                                b4 = b;
                                f2 = f;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                b5 = 2;
                                b3 = 0;
                            } else {
                                intValue = aje.u0(i7, wieVar);
                            }
                            Integer num5 = K.D0;
                            a8Var.d(intValue, num5 != null ? num5.intValue() : aje.u0(i6, wieVar));
                            Integer num42 = K.D0;
                            a8Var.setIconColorImage(num42 == null ? num42.intValue() : aje.u0(i6, wieVar));
                            num = K.E0;
                            if (num == null) {
                            }
                            a8Var.setOnClickListener(new vy5(K, fk3Var, (byte) 1));
                            a8Var.setOnLongClickListener(new u0(K, zg3Var, (byte) 4));
                            i3 = K.j0;
                            if (i3 <= 0) {
                            }
                            b4 = b;
                            f2 = f;
                            arrayList3 = arrayList2;
                            launchActivity2 = launchActivity;
                            b5 = 2;
                            b3 = 0;
                        }
                    } else {
                        arrayList2 = arrayList3;
                        launchActivity = launchActivity2;
                        b = b4;
                    }
                    f = f2;
                    b4 = b;
                    f2 = f;
                    arrayList3 = arrayList2;
                    launchActivity2 = launchActivity;
                    b5 = 2;
                    b3 = 0;
                }
            }
        }
        float f4 = f2;
        if (getMessagesController().w()) {
            K.b(R.drawable.msg_settings_old, ki6.M0(2131745051, null), new bk3(this, (byte) 10), false);
        }
        a8 a8Var3 = this.s0;
        if (a8Var3 != null) {
            cke.X(a8Var3.b, aje.Ji, getResourceProvider());
            this.s0.setOnClickListener(new uh3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().q3 && !fna.v1.isEmpty())) {
                K.k();
                K.c(this.s0);
            }
        }
        K.c0();
        K.a0(-nm.M(f4));
    }

    public final void o3(String str) {
        if (this.actionBar.e(str)) {
            return;
        }
        r6 v = this.actionBar.v(str);
        boolean z = this.a0;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new ff0(true));
            cke.s(this.l1, aje.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = aje.t8;
            cke.R(imageView2, aje.d0(getThemedColor(i), 1, -1), null, cke.M(i), getResourceProvider());
            this.l1.setOnClickListener(new gk3(this, b));
            v.addView(this.l1, nqh.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(v.getContext());
        this.m1 = numberTextView;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(nm.o());
        this.m1.setTextColor(getThemedColor(aje.s8));
        v.addView(this.m1, nqh.m(1.0f, 0, -1, this.a0 ? 18 : 72, 0, 0));
        this.m1.setOnTouchListener(new q52((byte) 3));
        this.p1 = v.f(100, R.drawable.msg_pin, nm.M(48.0f));
        this.q1 = v.f(yv7.o1, R.drawable.msg_mute, nm.M(48.0f));
        this.r1 = v.f(yv7.r1, R.drawable.msg_archive, nm.M(48.0f));
        this.o1 = v.g(yv7.m1, R.drawable.msg_delete, nm.M(48.0f), ki6.M0(2131751521, null));
        r7 g = v.g(0, R.drawable.ic_ab_other, nm.M(48.0f), ki6.M0(2131754834, null));
        v.addView(new View(getParentActivity()), nqh.o(5, -1));
        this.v1 = g.e(yv7.p1, R.drawable.msg_archive, ki6.M0(2131754125, null));
        this.s1 = g.e(yv7.s1, R.drawable.msg_pin, ki6.M0(2131751376, null));
        this.t1 = g.e(yv7.t1, R.drawable.msg_addfolder, ki6.M0(2131750735, null));
        this.u1 = g.e(yv7.u1, R.drawable.msg_removefolder, ki6.M0(2131750633, null));
        this.x1 = g.e(101, R.drawable.msg_markread, ki6.M0(2131748320, null));
        this.w1 = g.e(yv7.n1, R.drawable.msg_clear, ki6.M0(2131752012, null));
        this.y1 = g.e(yv7.q1, R.drawable.msg_block, ki6.M0(2131753646, null));
        this.q1.setOnLongClickListener(new lk3(this, b2));
        arrayList.add(this.p1);
        arrayList.add(this.r1);
        arrayList.add(this.q1);
        arrayList.add(this.o1);
        arrayList.add(g);
        x5(false);
    }

    public final /* synthetic */ void o4() {
        presentFragment(new PrivacySettingsActivity());
        nm.k3(this.parentLayout, "newChatsRow");
    }

    public final void o5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131748961, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(ki6.M0(2131748962, null));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    alertDialog$Builder.j(ki6.M0(2131749192, null), new hk3(this, (byte) 5));
                    showDialog(zeVar, new dk3(this, (byte) 1));
                    this.b4 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (!this.K3.c() || !this.K3.getFragment().onBackPressed(z)) {
            g16 g16Var = this.P0;
            if (g16Var == null) {
                nm3 nm3Var = this.D0;
                if (nm3Var == null || !nm3Var.n) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (aVar == null || !aVar.D()) {
                        if (!this.b.f) {
                            nm3 nm3Var2 = this.D0;
                            if (nm3Var2 != null && nm3Var2.getVisibility() == 0 && !this.m3) {
                                nm3 nm3Var3 = this.D0;
                                if (!nm3Var3.T && !this.r3) {
                                    ArrayList arrayList = nm3Var3.h;
                                    if (!arrayList.isEmpty() && nm3Var3.P != ((wk4) arrayList.get(0)).a) {
                                        if (z) {
                                            nm3 nm3Var4 = this.D0;
                                            ArrayList arrayList2 = nm3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                nm3Var4.i((wk4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            jl3 jl3Var = this.G1;
                            if (jl3Var == null || !jl3Var.Z0()) {
                                ql3 ql3Var = this.I0;
                                if (ql3Var.S != 0 || ql3Var.W.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                ql3Var.h.E0(0);
                                return false;
                            }
                            if (z) {
                                this.G1.Q0(true);
                            }
                        } else if (z) {
                            this.b0.r.getText().clear();
                            this.c0.b(false);
                            this.b0.r.clearFocus();
                            return false;
                        }
                    } else if (z) {
                        hm3 hm3Var = this.G0;
                        if (hm3Var != null && hm3Var.getVisibility() == 0) {
                            this.G0.R(false);
                        }
                        H3(true);
                        return false;
                    }
                } else if (z) {
                    nm3Var.setIsEditing(false);
                    l5(false);
                    return false;
                }
            } else if (z) {
                g16Var.v();
                this.P0 = null;
                return false;
            }
        } else if (z) {
            this.K3.a();
            hm3 hm3Var2 = this.G0;
            if (hm3Var2 != null) {
                hm3Var2.S();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        ub ubVar;
        nm3 nm3Var;
        if (this.a2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                hm3 hm3Var = this.G0;
                if (hm3Var != null) {
                    hm3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (nm3Var = this.D0) != null && nm3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.R);
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.i0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        if (!isInPreviewMode() && (ubVar = this.O0) != null && ubVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        e3();
        this.v0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (N3()) {
            SharedPreferences g1 = gj7.g1();
            boolean z = g1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                gj7.g1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                g1.edit().putBoolean("archivehint", false).commit();
                j5();
            }
        }
        if (this.v0 && !this.w0 && this.t0 != null && this.U3 && (hx2.w() || !getContactsController().i0.isEmpty())) {
            this.w0 = true;
            this.v0 = false;
            this.t0.y();
        }
        nm.i3(new nk3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g16 g16Var = this.P0;
        if (g16Var != null) {
            g16Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        ze zeVar;
        super.onDialogDismiss(dialog);
        if (this.b3 == 0 && this.d3 == 0 && (zeVar = this.Y1) != null && dialog == zeVar && getParentActivity() != null) {
            J2(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.q2 = bundle.getBoolean("onlySelect", false);
            this.r2 = this.arguments.getBoolean("canSelectTopics", false);
            this.v2 = this.arguments.getBoolean("cantSendToChannels", false);
            this.W0 = this.arguments.getInt("dialogsType", 0);
            this.S0 = this.arguments.getBoolean("quote", false);
            this.R0 = this.arguments.getBoolean("reply_to", false);
            this.T0 = this.arguments.getLong("reply_to_author", 0L);
            this.U0 = this.arguments.getLong("reply_to_channel_direct", 0L);
            this.V0 = this.arguments.getLong("forward_into_channel", 0L);
            this.k2 = this.arguments.getString("selectAlertString");
            this.l2 = this.arguments.getString("selectAlertStringGroup");
            this.m2 = this.arguments.getString("addToGroupAlertString");
            this.w2 = this.arguments.getBoolean("allowSwitchAccount");
            this.x2 = this.arguments.getBoolean("checkCanWrite", true);
            this.y2 = this.arguments.getBoolean("afterSignup", false);
            this.b3 = this.arguments.getInt("folderId", 0);
            long j = this.arguments.getLong("community_id", 0L);
            this.d3 = j;
            if (j != 0) {
                this.e3 = getMessagesController().O0(Long.valueOf(this.d3));
                this.f3 = getMessagesController().P0(this.d3);
            }
            this.n2 = this.arguments.getBoolean("resetDelegate", true);
            this.X0 = this.arguments.getInt("messagesCount", 0);
            this.Y0 = this.arguments.getInt("hasPoll", 0);
            this.Z0 = this.arguments.getBoolean("hasInvoice", false);
            this.z2 = this.arguments.getBoolean("showSetPasswordConfirm", this.z2);
            this.arguments.getInt("otherwiseRelogin");
            this.A2 = this.arguments.getBoolean("allowGroups", true);
            this.B2 = this.arguments.getBoolean("allowMegagroups", true);
            this.C2 = this.arguments.getBoolean("allowLegacyGroups", true);
            this.D2 = this.arguments.getBoolean("allowChannels", true);
            this.E2 = this.arguments.getBoolean("allowUsers", true);
            this.F2 = this.arguments.getBoolean("allowBots", true);
            this.G2 = this.arguments.getBoolean("closeFragment", true);
            this.J = this.arguments.getBoolean("allowGlobalSearch", true);
            this.a0 = this.arguments.getBoolean("hasMainTabs", false);
            byte[] byteArray = this.arguments.getByteArray("requestPeerType");
            if (byteArray != null) {
                try {
                    SerializedData serializedData = new SerializedData(byteArray);
                    this.K = TLRPC.RequestPeerType.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Exception unused) {
                }
            }
            this.L = this.arguments.getLong("requestPeerBotId", 0L);
        }
        if (this.W0 == 0) {
            this.Z1 = gj7.h1().getBoolean("askAboutContacts", true);
            fna.t();
        }
        yv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new fha(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.d(yv7.r4);
            if (!this.q2) {
                this.O3.d(yv7.R4);
                this.O3.d(yv7.J4);
                this.O3.b(yv7.S2);
                this.O3.b(yv7.f2);
            }
            fha fhaVar = this.O3;
            fhaVar.b(yv7.r);
            fhaVar.b(yv7.P2);
            fhaVar.b(yv7.Q2);
            fhaVar.b(yv7.R2);
            fhaVar.b(2);
            fhaVar.b(yv7.a0);
            fhaVar.b(yv7.N);
            fhaVar.b(yv7.J2);
            fhaVar.b(yv7.j0);
            fhaVar.b(yv7.h0);
            fhaVar.b(yv7.I);
            fhaVar.b(yv7.J);
            fhaVar.b(yv7.L);
            fhaVar.b(yv7.R0);
            fhaVar.b(yv7.u0);
            fhaVar.b(yv7.z5);
            fhaVar.b(yv7.U0);
            fhaVar.b(yv7.V1);
            fhaVar.b(yv7.k5);
            fhaVar.b(yv7.L2);
            fhaVar.b(yv7.f0);
            fhaVar.b(yv7.u1);
            fhaVar.b(yv7.h5);
            fhaVar.b(yv7.i5);
            fhaVar.b(yv7.M);
            fhaVar.b(yv7.v5);
            fhaVar.b(yv7.o5);
            this.O3.d(yv7.p0);
        }
        fha fhaVar2 = this.O3;
        fhaVar2.b(yv7.v);
        fhaVar2.b(yv7.b5);
        fhaVar2.b(yv7.j5);
        fhaVar2.b(yv7.V);
        fhaVar2.b(yv7.U4);
        fhaVar2.b(yv7.C5);
        fhaVar2.b(yv7.E5);
        fhaVar2.b(yv7.c3);
        fhaVar2.b(yv7.g3);
        fhaVar2.b(yv7.p5);
        fhaVar2.b(yv7.E3);
        fhaVar2.b(yv7.G3);
        fhaVar2.b(yv7.b6);
        fhaVar2.b(yv7.c6);
        fhaVar2.b(yv7.W3);
        fhaVar2.b(yv7.X3);
        if (this.W0 == 0) {
            this.O3.b(yv7.I5);
            this.O3.b(yv7.R1);
        }
        F4(getAccountInstance());
        deb S1 = getMessagesController().S1();
        if (!S1.A) {
            S1.V();
            if (!S1.s) {
                ConnectionsManager.getInstance(S1.a).sendRequest(new wxd((byte) 7), new hdb(S1, (byte) 4));
            }
        }
        getMessagesController().o3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            db3 db3Var = this.a4;
            if (db3Var.getParent() != null) {
                ((ViewGroup) db3Var.getParent()).removeView(db3Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            deb S12 = getMessagesController().S1();
            if (S12.z) {
                S12.S(true);
            }
        } else {
            getMessagesController().S1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            s1a J1 = getMessagesController().J1();
            if (!J1.e) {
                J1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().j3(0, this.d3, true);
        }
        ml0 a = ml0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = y21.a;
                z = j3 > 43200000;
            }
            if (!z) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(a.b);
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(currentTimeMillis);
                z = (calendar.get(5) == calendar2.get(5) && calendar.get(2) == calendar2.get(2) && calendar.get(1) == calendar2.get(1)) ? false : true;
            }
            if (z) {
                a.e = true;
                ConnectionsManager.getInstance(a.a).sendRequest(new hkd((byte) 22), new fg(a, (byte) 3));
            }
        }
        this.r4 = this.a0 ? nm.M(72.0f) : 0;
        this.s4 = this.a0 ? nm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        nm.r(this.W3);
        nm.r(this.T3);
        this.S3.w();
        super.onFragmentDestroy();
        fha fhaVar = this.O3;
        if (fhaVar != null) {
            fhaVar.a();
            this.O3 = null;
        }
        jl3 jl3Var = this.G1;
        if (jl3Var != null) {
            jl3Var.m1();
        }
        ana anaVar = this.L2;
        if (anaVar != null) {
            anaVar.j();
        }
        zg3 zg3Var = this.M2;
        if (zg3Var != null) {
            nm.r(zg3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.u3.e();
        this.H2 = null;
        int i = yt1.m1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            jl3 jl3Var = this.G1;
            int i = 0;
            if (jl3Var == null || !jl3Var.Z0()) {
                while (true) {
                    ym3[] ym3VarArr = this.i0;
                    if (i >= ym3VarArr.length) {
                        break;
                    }
                    ym3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(f);
                    n41 n41Var = this.t3;
                    if (n41Var != null) {
                        n41Var.l();
                    }
                }
                hm3 hm3Var = this.G0;
                if (hm3Var != null) {
                    hm3Var.setTranslationY(this.N0 + this.M0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                ym3[] ym3VarArr2 = this.i0;
                if (i >= ym3VarArr2.length) {
                    break;
                }
                ym3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(0.0f);
                n41 n41Var2 = this.t3;
                if (n41Var2 != null) {
                    n41Var2.l();
                }
            }
            hm3 hm3Var2 = this.G0;
            if (hm3Var2 != null) {
                hm3Var2.setTranslationY(this.M0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        nm.r(this.T3);
        this.S3.w();
        n41 n41Var = this.W;
        if (n41Var != null) {
            n41Var.b();
            this.W = null;
        }
        tl3 tl3Var = this.K3;
        if (tl3Var != null) {
            tl3Var.r = true;
            am3 am3Var = tl3Var.a;
            if (am3Var != null) {
                am3Var.onPause();
            }
        }
        g16 g16Var = this.P0;
        if (g16Var != null) {
            g16Var.v();
        }
        jl3 jl3Var = this.G1;
        if (jl3Var != null) {
            jl3Var.o1();
        }
        int i = 0;
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        setBulletinDelegate(null);
        if (this.i0 == null) {
            return;
        }
        while (true) {
            ym3[] ym3VarArr = this.i0;
            if (i >= ym3VarArr.length) {
                return;
            }
            ym3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        dd0 dd0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (dd0Var = FilesMigrationService.e) == null) {
                    return;
                }
                dd0Var.z0();
                return;
            }
            return;
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (iArr.length > i3) {
                String str = strArr[i3];
                str.getClass();
                switch (str) {
                    case "android.permission.POST_NOTIFICATIONS":
                        if (iArr[i3] == 0) {
                            xx7.n(this.currentAccount).Y();
                            break;
                        } else {
                            ix7.z0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            xt5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            nm.h3(new nk3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = gj7.h1().edit();
                            this.Z1 = false;
                            edit.putBoolean("askAboutContacts", false).commit();
                            break;
                        }
                }
            }
        }
        if (this.E0) {
            this.E0 = false;
            m5();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        zm3 zm3Var;
        ym3 ym3Var;
        gl3 gl3Var;
        i5a i5aVar;
        ub ubVar;
        super.onResume();
        E4();
        ql3 ql3Var = this.I0;
        if (ql3Var != null) {
            ArrayList arrayList = ql3Var.y;
            deb debVar = ql3Var.s;
            debVar.l(debVar.g);
            debVar.l(debVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                nic x = debVar.x(((wj3) arrayList.get(i)).c);
                if (x != null) {
                    debVar.Z(x);
                }
            }
        }
        tl3 tl3Var = this.K3;
        if (tl3Var != null) {
            tl3Var.r = false;
            am3 am3Var = tl3Var.a;
            if (am3Var != null) {
                am3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).w() && (ubVar = this.O0) != null && ubVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        if (this.i0 != null) {
            int i2 = 0;
            while (true) {
                ym3[] ym3VarArr = this.i0;
                if (i2 >= ym3VarArr.length) {
                    break;
                }
                ym3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().o5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    ym3[] ym3VarArr2 = this.i0;
                    if (i3 >= ym3VarArr2.length) {
                        break;
                    }
                    ym3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        N5(-1, false);
        jl3 jl3Var = this.G1;
        if (jl3Var != null) {
            jl3Var.p1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().E(4);
        }
        hm3 hm3Var = this.G0;
        if (hm3Var != null && (i5aVar = hm3Var.h0) != null) {
            i5aVar.f();
        }
        boolean z = this.y2 || getUserConfig().d0 == null;
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        if (z && this.b3 == 0 && this.d3 == 0 && this.h2 && !this.q2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.h2 = false;
                boolean z2 = parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0;
                int i4 = Build.VERSION.SDK_INT;
                boolean z3 = (i4 <= 28 || y21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                zm3Var = this;
                sw2 sw2Var = new sw2(zm3Var, z4, z2, z3, parentActivity);
                if (zm3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                nm.i3(sw2Var, j);
            } else {
                zm3Var = this;
            }
        } else {
            zm3Var = this;
            if (!zm3Var.q2 && zm3Var.b3 == 0 && zm3Var.d3 == 0 && v2i.b() && !v2i.a()) {
                if (zm3Var.getParentActivity() == null) {
                    return;
                }
                if (!gj7.h1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zm3Var.getParentActivity());
                    int i5 = aje.F5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, zm3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, zm3Var.getResourceProvider());
                    String M0 = ki6.M0(2131746863, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.X = M0;
                    alertDialog$Builder.j(ki6.M0(2131746865, null), new hk3(zm3Var, b));
                    alertDialog$Builder.g(ki6.M0(2131751695, null), new hc3((byte) 22));
                    zm3Var.showDialog(zeVar);
                }
            } else if (zm3Var.b3 == 0 && zm3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (zm3Var.getParentActivity() == null) {
                    return;
                }
                if (!gj7.h1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zm3Var.getParentActivity());
                    int i6 = aje.F5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, zm3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, zm3Var.getResourceProvider());
                    String M02 = ki6.M0(2131746879, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.X = M02;
                    alertDialog$Builder2.j(ki6.M0(2131746865, null), new hk3(zm3Var, (byte) 9));
                    alertDialog$Builder2.g(ki6.M0(2131751695, null), new hc3((byte) 23));
                    zm3Var.showDialog(zeVar2);
                }
            }
        }
        zm3Var.m5();
        if (zm3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                ym3[] ym3VarArr3 = zm3Var.i0;
                if (i7 >= ym3VarArr3.length) {
                    break;
                }
                ym3 ym3Var2 = ym3VarArr3[i7];
                if (ym3Var2.s == 0 && ym3Var2.w == 2 && ym3Var2.c.K0() == 0 && zm3Var.F3()) {
                    zm3Var.i0[i7].c.g1(1, (int) zm3Var.R);
                }
                ym3[] ym3VarArr4 = zm3Var.i0;
                if (i7 == 0) {
                    ym3VarArr4[i7].d.getClass();
                } else {
                    ym3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        zm3Var.o5();
        zm3Var.setBulletinDelegate(new tz(zm3Var, (byte) 10));
        if (zm3Var.v3) {
            nm.a3(zm3Var.getParentActivity(), zm3Var.classGuid);
        }
        zm3Var.O5(0, false);
        zm3Var.E5(false, true);
        zm3Var.M5(false);
        zm3Var.U2();
        zm3Var.e3();
        if (zm3Var.D0 == null || (ym3Var = zm3Var.i0[0]) == null || (gl3Var = ym3Var.d) == null) {
            return;
        }
        int i8 = gl3Var.h;
        if (i8 == 7 || i8 == 8) {
            ni7 ni7Var = zm3Var.getMessagesController().Q[i8 != 7 ? (char) 1 : (char) 0];
            if (ni7Var != null) {
                zm3Var.D0.k(ni7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (fna.o() <= 0) {
            boolean z2 = y21.a;
        } else if (this.i4 && this.j4 == null) {
            h5(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(aje.X5));
            O2();
            z5();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ub ubVar;
        zm3 zm3Var;
        tl3 tl3Var = this.K3;
        if (tl3Var == null || !tl3Var.c()) {
            if (z && (ubVar = this.O0) != null && ubVar.getVisibility() == 0) {
                this.O0.setVisibility(8);
                this.O0.setBackground(null);
            }
            if (z && this.y2) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                if (getParentActivity() instanceof LaunchActivity) {
                    ((LaunchActivity) getParentActivity()).z0.c(false);
                }
            }
        } else {
            this.K3.getFragment().onTransitionAnimationEnd(z, z2);
        }
        if (!z && (zm3Var = this.c3) != null) {
            zm3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        tl3 tl3Var = this.K3;
        if (tl3Var == null || !tl3Var.c()) {
            ub ubVar = this.O0;
            if (ubVar != null && ubVar.getVisibility() == 0) {
                ub ubVar2 = this.O0;
                if (z) {
                    ubVar2.setAlpha(1.0f - f);
                } else {
                    ubVar2.setAlpha(f);
                }
            }
        } else {
            this.K3.getFragment().onTransitionAnimationProgress(z, f);
        }
        e3();
    }

    public final void p3() {
        hm3 hm3Var = this.G0;
        if ((hm3Var != null && hm3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        hm3 hm3Var2 = new hm3(this, getParentActivity(), this, this.s2 != null ? 2 : !this.q2 ? 1 : 0, this.W0, this.b3, this.d3, new gm3(this));
        this.G0 = hm3Var2;
        this.glassEngine.c(hm3Var2);
        ((sm3) this.fragmentView).addView(this.G0, this.F0);
        hm3 hm3Var3 = this.G0;
        hm3Var3.h0.Y = new dl3(this);
        hm3Var3.o0.setOnItemClickListener(new hk3(this, b3));
        this.G0.t0.setOnItemClickListener(new hk3(this, b));
        this.G0.A0.setOnItemClickListener(new ik3(this, b3));
        this.G0.t0.setOnItemLongClickListener(new hk3(this, b2));
        this.G0.e0.setOnItemClickListener(new hk3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new kl3(this));
        this.G0.setFilteredSearchViewDelegate(new hk3(this, (byte) 4));
        this.G0.setAlpha(0.0f);
        this.G0.setScaleX(1.05f);
        this.G0.setScaleY(1.05f);
        this.G0.setVisibility(8);
        this.G0.setBlurredBackgroundDrawableFactory(this.z4);
    }

    public final void p4() {
        jog.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b5 A[EDGE_INSN: B:63:0x01b5->B:64:0x01b5 BREAK  A[LOOP:3: B:55:0x01a4->B:61:0x01b2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p5(long j, View view) {
        ArrayList v3;
        int i;
        TLRPC.EncryptedChat c1;
        ValueAnimator valueAnimator;
        int i2;
        ym3[] ym3VarArr;
        float max;
        nm3 nm3Var;
        ff0 ff0Var;
        H2(j, view);
        boolean D = this.actionBar.D();
        ArrayList arrayList = this.N2;
        boolean z = true;
        char c = 1;
        if (!D) {
            if (this.v3) {
                o3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof l87)) {
                    this.actionBar.setBackButtonDrawable(new ff0(false));
                }
            } else {
                o3(null);
            }
            nm.x1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(aje.X5));
            this.actionBar.W(null, null);
            int i3 = this.i0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.D() && !this.actionBar.E(null))) {
                v3 = getMessagesController().Y0(this.b3);
            } else if (S3(this.i0[0])) {
                ni7 z3 = z3(this.i0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    yxb yxbVar = (yxb) arrayList2.get(i4);
                    if (!(yxbVar instanceof kyb) && z3.j.get(yxbVar.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = yxbVar.id;
                        if (fj3.B(j2) && (c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = c1.user_id;
                        }
                        if (z3.b(getAccountInstance(), j2, yxbVar, false)) {
                            i++;
                        }
                    }
                }
                if (i > 1) {
                    if (this.i0 != null) {
                        int i5 = 0;
                        while (true) {
                            ym3[] ym3VarArr2 = this.i0;
                            if (i5 >= ym3VarArr2.length) {
                                break;
                            }
                            ym3VarArr2[i5].d.L = true;
                            i5++;
                        }
                    }
                    int i6 = gj7.A5;
                    O5(131072, true);
                }
                if (!this.v3) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList3 = new ArrayList();
                    int i7 = 0;
                    while (true) {
                        ArrayList arrayList4 = this.n1;
                        if (i7 >= arrayList4.size()) {
                            break;
                        }
                        View view2 = (View) arrayList4.get(i7);
                        view2.setPivotY(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2);
                        nm.y(view2);
                        arrayList3.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i7++;
                    }
                    animatorSet.playTogether(arrayList3);
                    animatorSet.setDuration(200L);
                    animatorSet.start();
                }
                valueAnimator = this.A3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.A3 = ValueAnimator.ofFloat(this.z3, 1.0f);
                i2 = 0;
                while (true) {
                    ym3VarArr = this.i0;
                    if (i2 < ym3VarArr.length) {
                        break;
                    }
                    ym3 ym3Var = ym3VarArr[i2];
                    if (ym3Var != null) {
                        ym3Var.a.P0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, nm.M((!this.O ? 81 : 0) + 48) + this.R);
                if (max != 0.0f) {
                    this.T = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.A3.addUpdateListener(new pk3(this, max, (byte) 0));
                this.A3.addListener(new cm3(this, max, c == true ? 1 : 0));
                this.A3.setInterpolator(h63.f);
                this.A3.setDuration(200L);
                this.A3.start();
                nm3Var = this.D0;
                if (nm3Var != null) {
                    nm3Var.c(aje.pi, aje.oi, aje.ni, aje.qi, aje.q8);
                }
                ff0Var = this.j1;
                if (ff0Var != null) {
                    ff0Var.c(true, 1.0f);
                }
                z = false;
            } else {
                v3 = v3(this.currentAccount, this.i0[0].s, this.b3, this.X1);
            }
            int size2 = v3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                yxb yxbVar2 = (yxb) v3.get(i8);
                if (!(yxbVar2 instanceof kyb)) {
                    if (!P3(yxbVar2)) {
                        if (!getMessagesController().K2(yxbVar2.id, false)) {
                            break;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (i > 1) {
            }
            if (!this.v3) {
            }
            valueAnimator = this.A3;
            if (valueAnimator != null) {
            }
            this.A3 = ValueAnimator.ofFloat(this.z3, 1.0f);
            i2 = 0;
            while (true) {
                ym3VarArr = this.i0;
                if (i2 < ym3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, nm.M((!this.O ? 81 : 0) + 48) + this.R);
            if (max != 0.0f) {
            }
            this.A3.addUpdateListener(new pk3(this, max, (byte) 0));
            this.A3.addListener(new cm3(this, max, c == true ? 1 : 0));
            this.A3.setInterpolator(h63.f);
            this.A3.setDuration(200L);
            this.A3.start();
            nm3Var = this.D0;
            if (nm3Var != null) {
            }
            ff0Var = this.j1;
            if (ff0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            H3(true);
            return;
        }
        x5(false);
        this.m1.a(arrayList.size(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.i4 = true;
            d5(true);
        } else {
            this.j4 = null;
            this.i4 = false;
            d5(false);
            h5(1.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.i0 != null) {
            int i = 0;
            while (true) {
                ym3[] ym3VarArr = this.i0;
                if (i >= ym3VarArr.length) {
                    break;
                }
                ym3VarArr[i].d.getClass();
                i++;
            }
        }
        ym5 ym5Var = this.t0;
        if (ym5Var != null) {
            ym5Var.f(true);
        }
        ym5 ym5Var2 = this.u0;
        if (ym5Var2 != null) {
            ym5Var2.f(true);
        }
        n41.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new nt1(this, parentActivity, (byte) 1);
            FrameLayout.LayoutParams d = nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
            sm3 sm3Var = (sm3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.B0 + 1;
            this.B0 = i2;
            sm3Var.addView(undoView, i2, d);
        }
    }

    public final void q4() {
        PasskeysActivity.n0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void q5(long j, View view) {
        int i = -this.Q3;
        this.Q3 = i;
        nm.F3(i, view, null);
        oy0.H.a();
        String r = j >= 0 ? n6f.r(gj7.w1(this.currentAccount).b2(Long.valueOf(j))) : "";
        (getMessagesController().T3() ? u41.b0(this).Q(R.raw.star_premium_2, 36, nm.X2(ki6.a0(null, null, 2131743209, r))) : u41.b0(this).K(R.raw.star_premium_2, nm.X2(ki6.a0(null, null, 2131743209, r)), ki6.M0(2131743208, null), new nk3(this, (byte) 3))).j();
    }

    public final void r3(final long j, final long j2, boolean z, final uue uueVar) {
        tub tubVar;
        qzc qzcVar;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic g;
        if (R2(j)) {
            int i = this.W0;
            if (i == 11 || i == 12 || i == 13) {
                if (fj3.D(j)) {
                    qzc b2 = getMessagesController().b2(Long.valueOf(j));
                    if (!b2.mutual_contact) {
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    qzcVar = b2;
                    tubVar = null;
                } else {
                    tub O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (!pe2.N(O0) || !pe2.w(1, O0)) {
                        UndoView D32 = D3();
                        if (D32 != null) {
                            D32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    tubVar = O0;
                    qzcVar = null;
                }
                ze zeVar = new ze(3, null, getParentActivity());
                svd svdVar = new svd();
                svdVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(svdVar, new yk3(this, zeVar, qzcVar, tubVar, j, svdVar));
                try {
                    zeVar.r(300L);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (!z || ((this.k2 == null || this.l2 == null) && this.m2 == null)) {
                if (i != 15) {
                    if (this.H2 == null) {
                        finishFragment();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(wl7.a(j, j2));
                    if (this.H2.t(this, arrayList, null, false, this.O2, this.P2, this.Q2, uueVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                }
                Runnable ng2Var = new ng2((Object) this, j, (Object) new p50((Object) this, j, j2, (Object) uueVar, (byte) 2), (byte) 22);
                if (j < 0) {
                    u5(getMessagesController().O0(Long.valueOf(-j)), ng2Var, null);
                    return;
                }
                qzc b22 = getMessagesController().b2(Long.valueOf(j));
                qzc b23 = getMessagesController().b2(Long.valueOf(this.L));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = ki6.a0(null, null, 2131754027, n6f.k(b22, true), n6f.k(b23, true));
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.V = a0;
                zeVar2.X = TextUtils.concat(nm.X2(ki6.a0(null, null, 2131754028, n6f.k(b22, true), n6f.k(b23, true))));
                alertDialog$Builder.j(ki6.a0("Send", null, 2131745196, new Object[0]), new zn2(ng2Var, (byte) 24));
                alertDialog$Builder.g(ki6.a0("Cancel", null, 2131752532, new Object[0]), new t6a((byte) 8));
                showDialog(zeVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (fj3.B(j)) {
                    qzc b24 = getMessagesController().b2(Long.valueOf(getMessagesController().c1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (b24 == null) {
                        return;
                    }
                    M0 = ki6.M0(2131745152, null);
                    b0 = ki6.b0(this.k2, n6f.r(b24));
                    M02 = ki6.M0(2131745196, null);
                } else if (!fj3.D(j)) {
                    tub O02 = getMessagesController().O0(Long.valueOf(-j));
                    if (O02 == null) {
                        return;
                    }
                    String str = O02.title;
                    if (j2 != 0 && (g = getMessagesController().m4.g(O02.id, j2)) != null) {
                        str = ((Object) str) + " " + g.title;
                    }
                    if (this.m2 != null) {
                        M0 = ki6.M0(2131754359, null);
                        b0 = ki6.b0(this.m2, str);
                        M02 = ki6.M0(2131754479, null);
                    } else {
                        M0 = ki6.M0(2131745152, null);
                        b0 = ki6.b0(this.l2, str);
                        M02 = ki6.M0(2131745196, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = ki6.M0(2131745152, null);
                    b0 = ki6.b0(this.l2, ki6.M0(2131745463, null));
                    M02 = ki6.M0(2131745196, null);
                } else {
                    qzc b25 = getMessagesController().b2(Long.valueOf(j));
                    if (b25 == null || this.k2 == null) {
                        return;
                    }
                    M0 = ki6.M0(2131745152, null);
                    b0 = ki6.b0(this.k2, n6f.r(b25));
                    M02 = ki6.M0(2131745196, null);
                }
                ze zeVar3 = alertDialog$Builder2.a;
                zeVar3.V = M0;
                zeVar3.X = nm.X2(b0);
                alertDialog$Builder2.j(M02, new re() { // from class: zk3
                    @Override // re
                    public final void u(ze zeVar4, int i2) {
                        zm3.this.r3(j, j2, false, uueVar);
                    }
                });
                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                if (showDialog(zeVar3) == null) {
                    zeVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void r4() {
        gj7.w1(this.currentAccount).C4(0L, "SETUP_PASSKEY");
        y5();
    }

    public final void r5(boolean z) {
        if (this.i0 == null || this.R3 == z) {
            return;
        }
        this.R3 = z;
        int i = 0;
        while (true) {
            ym3[] ym3VarArr = this.i0;
            if (i >= ym3VarArr.length) {
                return;
            }
            if (z) {
                ym3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.i0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.i0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void s3(Canvas canvas, int i) {
        jr5 jr5Var;
        if (this.parentLayout == null || this.actionBar == null) {
            return;
        }
        float max = Math.max(this.e.e, A3());
        float f = 1.0f;
        float f2 = 1.0f - this.C1;
        float f3 = max * f2 * f2;
        if (f3 != 0.0f) {
            if (-1 >= i) {
                f = 0.0f;
                i = -1;
            }
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (jr5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) jr5Var).o(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void s4() {
        gj7.w1(this.currentAccount).C4(0L, "PREMIUM_GRACE");
        y5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s5(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        hm3 hm3Var;
        boolean z6;
        sff sffVar;
        tub tubVar;
        tl3 tl3Var;
        hm3 hm3Var2;
        hm3 hm3Var3;
        float f;
        ql3 ql3Var;
        hm3 hm3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            p3();
        } else {
            I5(false);
        }
        int i = this.W0;
        if (i != 0 && i != 3) {
            z7 = false;
        }
        AnimatorSet animatorSet = this.B1;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.B1 = null;
        }
        this.v3 = z;
        this.glassEngine.g();
        if (z) {
            if (!this.y3 && !z4) {
                ArrayList arrayList = (ArrayList) getMessagesController().w.get(0);
                int size = arrayList != null ? arrayList.size() : 0;
                if (this.q2 || (size <= 10 && !this.O)) {
                    z5 = true;
                    hm3Var = this.G0;
                    if (hm3Var != null) {
                        hm3Var.U0 = z5;
                    }
                    z6 = z5 || this.O;
                    this.x3 = z6;
                    if (z6) {
                        this.y3 = true;
                    }
                    sffVar = this.e0;
                    if (sffVar != null && hm3Var != null && !z5 && this.d3 == 0) {
                        sff l = hm3Var.l(-2, false);
                        this.e0 = l;
                        this.d0.addView(l, 0, nqh.e(-1, -1, yv7.D1));
                    } else if (this.d0 != null && z5 && this.d3 == 0) {
                        nm.F2(sffVar);
                        this.e0 = null;
                    }
                    if (this.G0 != null) {
                        j3(false);
                        this.G0.setKeyboardHeight(((sm3) this.fragmentView).getKeyboardHeight());
                        hm3 hm3Var5 = this.G0;
                        hm3Var5.G0.clear();
                        hm3Var5.L();
                    }
                    tubVar = this.e3;
                    if (tubVar == null) {
                        km4 km4Var = new km4(R.drawable.search_users_filled, 4, fj3.t(tubVar));
                        km4Var.f = this.e3;
                        I2(km4Var);
                    } else if (this.b3 != 0 && ((tl3Var = this.K3) == null || !tl3Var.c())) {
                        I2(new km4(R.drawable.chats_archive, 2131754103, null, 7));
                    }
                }
            }
            z5 = false;
            hm3Var = this.G0;
            if (hm3Var != null) {
            }
            if (z5) {
            }
            this.x3 = z6;
            if (z6) {
            }
            sffVar = this.e0;
            if (sffVar != null) {
            }
            if (this.d0 != null) {
                nm.F2(sffVar);
                this.e0 = null;
            }
            if (this.G0 != null) {
            }
            tubVar = this.e3;
            if (tubVar == null) {
            }
        } else {
            A5(false, z7);
        }
        if (z7 && (hm3Var4 = this.G0) != null && hm3Var4.h0.M()) {
            nm.l3(getParentActivity(), this.classGuid);
        } else {
            nm.a3(getParentActivity(), this.classGuid);
        }
        if (!z && (ql3Var = this.I0) != null && this.K0) {
            ql3Var.setVisibility(0);
        }
        Object[] objArr = fna.o() == 0 || !crh.e(32768);
        if (z7) {
            if (z) {
                hm3 hm3Var6 = this.G0;
                if (hm3Var6 != null) {
                    hm3Var6.setVisibility(0);
                    hm3 hm3Var7 = this.G0;
                    hm3Var7.setPosition(0);
                    if (hm3Var7.h0.b() > 0) {
                        hm3Var7.i0.g1(0, 0);
                    }
                    tb6 tb6Var = hm3Var7.n0;
                    if (tb6Var != null) {
                        tb6Var.g1(0, 0);
                    }
                    tb6 tb6Var2 = hm3Var7.s0;
                    if (tb6Var2 != null) {
                        tb6Var2.g1(0, 0);
                    }
                    tb6 tb6Var3 = hm3Var7.z0;
                    if (tb6Var3 != null) {
                        tb6Var3.g1(0, 0);
                    }
                    hm3Var7.h.clear();
                }
                B5(true, null, null, false, false);
                sff sffVar2 = this.e0;
                if (sffVar2 != null) {
                    sffVar2.c(false, false);
                }
            } else {
                this.i0[0].a.setVisibility(0);
                this.i0[0].setVisibility(0);
            }
            c5(true, true);
            this.i0[0].a.setVerticalScrollBarEnabled(false);
            hm3 hm3Var8 = this.G0;
            if (hm3Var8 != null) {
                cke.h(aje.X5, getResourceProvider(), hm3Var8);
            }
            this.B1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            ym3 ym3Var = this.i0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(ym3Var, (Property<ym3, Float>) property, z ? 0.0f : 1.0f));
            ym3[] ym3VarArr = this.i0;
            if (objArr == true) {
                ym3VarArr[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(ym3VarArr[0], (Property<ym3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.i0[0], (Property<ym3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            tl3 tl3Var2 = this.K3;
            if (tl3Var2 != null) {
                tl3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.K3, (Property<tl3, Float>) property, z ? 0.0f : 1.0f));
            }
            hm3 hm3Var9 = this.G0;
            if (hm3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(hm3Var9, (Property<hm3, Float>) property, z ? 1.0f : 0.0f));
                if (this.O) {
                    float M = nm.M(81.0f) + this.R + nm.M(48.0f);
                    hm3 hm3Var10 = this.G0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(hm3Var10, this.M3, f, M));
                }
                hm3 hm3Var11 = this.G0;
                if (objArr == true) {
                    hm3Var11.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(hm3Var11, (Property<hm3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.G0, (Property<hm3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.k0 != null) {
                E5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new ek3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.B1.playTogether(arrayList2);
            this.B1.setDuration(z ? 200L : 180L);
            this.B1.setInterpolator(h63.g);
            if (!z) {
                this.B1.setStartDelay(20L);
            }
            this.B1.addListener(new zl3(this, z, b));
            this.u3.d();
            this.B1.start();
        } else {
            c5(false, true);
            ym3[] ym3VarArr2 = this.i0;
            if (z) {
                ym3VarArr2[0].a.i1();
            } else {
                vm3 vm3Var = ym3VarArr2[0].a;
                if (vm3Var.k1) {
                    vm3Var.k1 = false;
                    vm3Var.R0(false);
                }
            }
            this.i0[0].setAlpha(z ? 0.0f : 1.0f);
            ym3[] ym3VarArr3 = this.i0;
            if (objArr == true) {
                ym3VarArr3[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                ym3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.i0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            hm3 hm3Var12 = this.G0;
            if (hm3Var12 != null) {
                hm3Var12.setAlpha(z ? 1.0f : 0.0f);
                hm3 hm3Var13 = this.G0;
                if (objArr == true) {
                    hm3Var13.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    hm3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.G0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.G0.setVisibility(z ? 0 : 8);
            }
            mm3 mm3Var = this.b0;
            if (mm3Var != null) {
                mm3Var.setTranslationY(B3() + (z ? -nm.M(36.0f) : 0));
            }
            if (this.I0 != null) {
                if (!this.K0 || isInPreviewMode() || z) {
                    this.I0.setVisibility(8);
                } else {
                    this.I0.setVisibility(0);
                }
            }
            f5(z ? 1.0f : 0.0f);
            this.fragmentView.invalidate();
        }
        int i2 = this.y;
        if (i2 >= 0 && (hm3Var3 = this.G0) != null) {
            hm3Var3.setPosition(hm3Var3.N(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (hm3Var2 = this.G0) != null) {
            hm3Var2.setPosition((hm3Var2.w0 ? 1 : 0) + 5);
            I5(true);
        }
        i3();
        y5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        ql3 ql3Var = this.I0;
        if (ql3Var != null) {
            if (!this.K0 || z) {
                ql3Var.setVisibility(8);
            } else {
                ql3Var.setVisibility(0);
            }
        }
        D5(true);
        y5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != r3) goto L12;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        vl3 vl3Var;
        an anVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (vl3Var = this.Q0) != null && (vl3Var.getContentView() instanceof v9a)) {
            hua titleTextView = this.actionBar.getTitleTextView();
            v9a v9aVar = (v9a) this.Q0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                anVar = this.I3;
            }
            anVar = null;
            v9aVar.x(anVar, titleTextView);
        }
        ql3 ql3Var = this.I0;
        if (ql3Var != null) {
            vo voVar = ql3Var.a0;
            ql3Var.b0.a(i == 2131751728 ? nm.J2(ki6.M0(2131743560, null), true, nm.M(2.6666667f), nm.M(2.0f)) : null, true);
            if (str != null) {
                ql3Var.k0 = true;
                if (ql3Var.l0 != i) {
                    ql3Var.l0 = i;
                    voVar.c(ki6.M0(i, str), !ki6.a0, true);
                }
            } else {
                ql3Var.k0 = false;
                ql3Var.l0 = 0;
                voVar.c(ql3Var.j0, !ki6.a0, true);
            }
            ql3Var.a.a(ql3Var.k0, true);
            ql3Var.P0.J(voVar);
        }
    }

    public final void t3(long j, boolean z) {
        if (this.i0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            ym3[] ym3VarArr = this.i0;
            if (i >= ym3VarArr.length) {
                return;
            }
            int childCount = ym3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.i0[i].a.getChildAt(i2);
                    if (childAt instanceof xi3) {
                        xi3 xi3Var = (xi3) childAt;
                        if (xi3Var.getDialogId() == j) {
                            xi3Var.c0(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void t4(vic vicVar) {
        gj7.w1(this.currentAccount).C4(0L, vicVar.suggestion);
        y5();
    }

    public final void t5() {
        int i;
        int i2;
        if (this.Q0 != null || fna.v) {
            return;
        }
        if (!this.O || this.I0.g()) {
            m9a[] m9aVarArr = new m9a[1];
            qzc f = b6f.h(b6f.w0).f();
            hua titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.I3.f();
                Drawable drawable = this.I3.f[0];
                Rect rect = nm.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - nm.M(16.0f);
                i = nm.M(4.0f) + (rect.centerX() - nm.M(16.0f));
                lo loVar = this.J3;
                if (loVar != null) {
                    loVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            ul3 ul3Var = new ul3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), m9aVarArr);
            if (f != null && fj3.g(f.emoji_status) > 0) {
                ul3Var.setExpireDateHint(fj3.g(f.emoji_status));
            }
            Long l = this.G3;
            if (l != null) {
                ul3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.I3.f[0];
                ul3Var.setSelected(drawable2 instanceof cn ? Long.valueOf(((cn) drawable2).h()) : null);
            }
            ul3Var.setSaveState(1);
            ul3Var.x(this.I3, titleTextView);
            vl3 vl3Var = new vl3(this, ul3Var);
            this.Q0 = vl3Var;
            m9aVarArr[0] = vl3Var;
            vl3Var.showAsDropDown(this.actionBar, nm.M(16.0f), i2, 48);
            m9aVarArr[0].a();
        }
    }

    public final /* synthetic */ void u4() {
        gj7.w1(this.currentAccount).C4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        y5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0069, code lost:
    
        if (r13.K.bot_admin_rights != null) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [org.telegram.ui.ActionBar.e, zm3] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u5(tub tubVar, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        qzc b2 = getMessagesController().b2(Long.valueOf(this.L));
        boolean V = pe2.V(tubVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = ki6.a0(null, null, 2131754027, tubVar.title, n6f.k(b2, true));
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = a02;
        SpannableStringBuilder X2 = nm.X2(ki6.a0(null, null, 2131754028, tubVar.title, n6f.k(b2, true)));
        Boolean bool = this.K.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().D2(tubVar, b2)) {
            charSequence = r10;
        }
        if (this.K.bot_admin_rights == null) {
            a0 = ki6.a0(null, null, 2131754030, n6f.k(b2, true), tubVar.title);
        } else {
            String k = n6f.k(b2, true);
            String str = tubVar.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.K.bot_admin_rights;
            int i = fk9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                g59.n(1, V ? ki6.M0(2131751247, null) : ki6.M0(2131751246, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                g59.n(1, ki6.M0(2131751235, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                g59.n(1, ki6.M0(2131751242, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                g59.n(1, ki6.M0(V ? 2131751244 : 2131751239, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                g59.n(1, ki6.M0(2131751251, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                g59.n(1, ki6.M0(2131751253, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                g59.n(1, ki6.M0(2131751236, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                g59.n(1, ki6.M0(2131751254, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                g59.n(1, ki6.M0(2131751226, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                g59.n(1, ki6.M0(2131744354, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                g59.n(1, ki6.M0(2131748331, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((gk9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((gk9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = ki6.a0(null, null, 2131754029, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", nm.X2(a0));
        zeVar.X = TextUtils.concat(X2, charSequence);
        alertDialog$Builder.j(ki6.a0("Send", null, 2131745196, new Object[0]), new cg(runnable, (byte) 7));
        alertDialog$Builder.g(ki6.a0("Cancel", null, 2131752532, new Object[0]), new cg(runnable2, (byte) 8));
        showDialog(zeVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0216 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList v3(int i, int i2, int i3, boolean z) {
        boolean z2;
        long j;
        ArrayList arrayList;
        if (z && (arrayList = this.W1) != null) {
            return arrayList;
        }
        gj7 w1 = gj7.w1(j5.a(i).a);
        xo6 xo6Var = w1.W;
        ArrayList arrayList2 = w1.N;
        ArrayList arrayList3 = w1.M;
        ArrayList arrayList4 = w1.L;
        ArrayList arrayList5 = w1.K;
        ArrayList arrayList6 = w1.P;
        ArrayList arrayList7 = w1.J;
        if (i2 == 0) {
            return (i3 == 0 && M3()) ? w1.w4 : w1.Y0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return w1.I;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.D2) {
                arrayList8.add(new um3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.A2) {
                arrayList8.add(new um3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    yxb yxbVar = (yxb) arrayList7.get(i4);
                    if ((this.D2 && pe2.U(i, -yxbVar.id)) || (this.A2 && (pe2.m0(i, -yxbVar.id) || !pe2.S(i, -yxbVar.id)))) {
                        if (r9) {
                            arrayList8.add(new um3(2));
                            r9 = false;
                        }
                        arrayList8.add(yxbVar);
                    }
                }
            }
            return arrayList8;
        }
        if (i2 == 3) {
            return w1.H;
        }
        if (i2 == 4 || i2 == 12) {
            return arrayList2;
        }
        if (i2 == 5) {
            return arrayList3;
        }
        if (i2 == 6 || i2 == 11) {
            return arrayList6;
        }
        if (i2 == 7 || i2 == 8) {
            ni7 ni7Var = w1.Q[i2 != 7 ? 1 : 0];
            return ni7Var == null ? w1.Y0(i3) : this.W0 == 3 ? ni7Var.l : ni7Var.k;
        }
        if (i2 == 9) {
            return w1.O;
        }
        if (i2 != 1 && i2 != 16 && i2 != 14) {
            if (i2 != 15) {
                return new ArrayList();
            }
            ArrayList arrayList9 = new ArrayList();
            qzc b2 = w1.b2(Long.valueOf(this.L));
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                ConcurrentHashMap concurrentHashMap = w1.d;
                int size2 = arrayList2.size();
                while (r8 < size2) {
                    Object obj = arrayList2.get(r8);
                    r8++;
                    yxb yxbVar2 = (yxb) obj;
                    if (I4(getMessagesController().b2(Long.valueOf(yxbVar2.id)))) {
                        arrayList9.add(yxbVar2);
                    }
                }
                for (qzc qzcVar : concurrentHashMap.values()) {
                    if (qzcVar != null && !xo6Var.d(qzcVar.id) && I4(qzcVar)) {
                        iyb iybVar = new iyb();
                        tic ticVar = new tic();
                        iybVar.peer = ticVar;
                        long j2 = qzcVar.id;
                        ticVar.user_id = j2;
                        iybVar.id = j2;
                        arrayList9.add(iybVar);
                    }
                }
            } else {
                boolean z3 = requestPeerType instanceof TLRPC.TL_requestPeerTypeChat;
                if (z3 || (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
                    ConcurrentHashMap concurrentHashMap2 = w1.b;
                    if (z3) {
                        arrayList3 = arrayList6;
                    }
                    int size3 = arrayList3.size();
                    while (r8 < size3) {
                        Object obj2 = arrayList3.get(r8);
                        r8++;
                        yxb yxbVar3 = (yxb) obj2;
                        if (H4(getMessagesController().O0(Long.valueOf(-yxbVar3.id)), b2)) {
                            arrayList9.add(yxbVar3);
                        }
                    }
                    for (tub tubVar : concurrentHashMap2.values()) {
                        if (tubVar != null && !xo6Var.d(-tubVar.id) && H4(tubVar, b2)) {
                            iyb iybVar2 = new iyb();
                            if (pe2.T(tubVar)) {
                                pic picVar = new pic();
                                iybVar2.peer = picVar;
                                j = tubVar.id;
                                picVar.channel_id = j;
                            } else {
                                ric ricVar = new ric();
                                iybVar2.peer = ricVar;
                                j = tubVar.id;
                                ricVar.chat_id = j;
                            }
                            iybVar2.id = -j;
                            arrayList9.add(iybVar2);
                        }
                    }
                }
            }
            return arrayList9;
        }
        ArrayList arrayList10 = this.c4;
        if (arrayList10 != null) {
            return arrayList10;
        }
        this.c4 = new ArrayList();
        r9 = i2 == 16;
        if (this.E2 || this.F2 || r9) {
            int size4 = arrayList2.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj3 = arrayList2.get(i5);
                i5++;
                yxb yxbVar4 = (yxb) obj3;
                qzc b22 = w1.b2(Long.valueOf(yxbVar4.id));
                if (b22 != null && !n6f.z(b22)) {
                    if (!r9) {
                        if (b22.bot) {
                            if (this.F2) {
                                if (n6f.D(b22)) {
                                }
                            }
                        } else if (this.E2) {
                            if (n6f.D(b22)) {
                            }
                        }
                        this.c4.add(yxbVar4);
                    } else if (!n6f.C(b22.id) && !gj7.O2(b22)) {
                        this.c4.add(yxbVar4);
                    }
                }
            }
        }
        if (this.A2 || (((z2 = this.C2) && this.B2) || r9)) {
            int size5 = arrayList6.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj4 = arrayList6.get(i6);
                i6++;
                yxb yxbVar5 = (yxb) obj4;
                tub O0 = w1.O0(Long.valueOf(-yxbVar5.id));
                if (O0 != null && !pe2.V(O0)) {
                    if (r9) {
                        if (pe2.n0(O0)) {
                            this.c4.add(yxbVar5);
                        }
                    } else if (w1.x(yxbVar5)) {
                        this.c4.add(yxbVar5);
                    }
                }
            }
        } else if (z2 || this.B2 || r9) {
            int size6 = arrayList6.size();
            int i7 = 0;
            while (i7 < size6) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                yxb yxbVar6 = (yxb) obj5;
                tub O02 = w1.O0(Long.valueOf(-yxbVar6.id));
                if (O02 != null && !pe2.V(O02)) {
                    if (r9) {
                        if (pe2.n0(O02)) {
                            this.c4.add(yxbVar6);
                        }
                    } else if (w1.x(yxbVar6)) {
                        if (this.C2) {
                            if (!pe2.n0(O02)) {
                                this.c4.add(yxbVar6);
                            }
                        }
                        if (this.B2 && pe2.n0(O02)) {
                            this.c4.add(yxbVar6);
                        }
                    }
                }
            }
        }
        if (this.D2 || r9) {
            int size7 = arrayList3.size();
            while (r8 < size7) {
                Object obj6 = arrayList3.get(r8);
                r8++;
                yxb yxbVar7 = (yxb) obj6;
                tub O03 = w1.O0(Long.valueOf(-yxbVar7.id));
                if (r9) {
                    if (O03 instanceof xwb) {
                        this.c4.add(yxbVar7);
                    }
                } else if (w1.x(yxbVar7)) {
                    this.c4.add(yxbVar7);
                }
            }
        }
        gj7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.c4;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.z4);
        }
        return this.c4;
    }

    public final void v4(ewf ewfVar) {
        ArrayList arrayList = (ArrayList) ewfVar.d;
        if (arrayList.size() != 1) {
            z35.c1(false, ewfVar);
            return;
        }
        w45 w45Var = new w45(getParentActivity(), this.currentAccount, ((qzc) arrayList.get(0)).id, null, null);
        w45Var.W0(true);
        showDialog(w45Var);
    }

    public final void v5(boolean z) {
        ym3[] ym3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            ym3VarArr = this.i0;
            if (i2 >= ym3VarArr.length) {
                break;
            }
            ym3VarArr[i2].a.I0();
            i2++;
        }
        char c = (!z || ym3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = ym3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().V0().size()) {
            return;
        }
        ni7 ni7Var = (ni7) getMessagesController().V0().get(this.i0[c].h);
        boolean d = ni7Var.d();
        ym3[] ym3VarArr2 = this.i0;
        if (d) {
            ym3 ym3Var = ym3VarArr2[c];
            ym3Var.s = this.W0;
            vm3 vm3Var = ym3Var.a;
            int i4 = vm3.F3;
            vm3Var.M1();
        } else {
            if (ym3VarArr2[c ^ 1].s == 7) {
                ym3VarArr2[c].s = 8;
            } else {
                ym3VarArr2[c].s = 7;
            }
            ym3VarArr2[c].a.setScrollEnabled(true);
            gj7 messagesController = getMessagesController();
            char c2 = this.i0[c].s == 8 ? (char) 1 : (char) 0;
            ni7[] ni7VarArr = messagesController.Q;
            ni7 ni7Var2 = ni7VarArr[c2];
            if (ni7Var2 != ni7Var) {
                ni7VarArr[c2] = ni7Var;
                int i5 = c2 ^ 1;
                if (ni7VarArr[i5] == ni7Var) {
                    ni7VarArr[i5] = null;
                }
                if (ni7VarArr[c2] != null) {
                    messagesController.o5(null);
                } else if (ni7Var2 != null) {
                    ni7Var2.k.clear();
                    ni7Var2.l.clear();
                }
            }
        }
        ym3[] ym3VarArr3 = this.i0;
        if (ym3VarArr3.length > 1) {
            ym3VarArr3[1].I = ni7Var.p;
        }
        ym3 ym3Var2 = ym3VarArr3[c];
        gl3 gl3Var = ym3Var2.d;
        gl3Var.h = ym3Var2.s;
        gl3Var.f();
        ym3 ym3Var3 = this.i0[c];
        cl3 cl3Var = ym3Var3.c;
        if (ym3Var3.s == 0 && F3() && this.i0[c].w == 2) {
            i = 1;
        }
        cl3Var.g1(i, (int) this.R);
        T2(this.i0[c]);
    }

    public final float w3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - A3()) * this.r.e;
    }

    public final void w4() {
        ml0 a = ml0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        ewf ewfVar = a.c;
        if (ewfVar != null && !set.contains((String) ewfVar.b)) {
            set.add((String) a.c.b);
            SharedPreferences.Editor edit = gj7.w1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            yv7.f(i).k(yv7.p5, new Object[0]);
        }
        gj7.w1(this.currentAccount).C4(0L, "BIRTHDAY_CONTACTS_TODAY");
        y5();
        n41 G = u41.b0(this).G(R.raw.gift, 4, ki6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    public final void w5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        i4a i4aVar = this.d0;
        float measuredHeight = (i4aVar == null || i4aVar.getVisibility() == 8) ? 0.0f : this.d0.getMeasuredHeight();
        float M = this.O ? nm.M(81.0f) : 0.0f;
        boolean z = this.O;
        float f8 = this.R;
        float f9 = this.C1;
        if (z) {
            f = (measuredHeight * f9) + rh4.z(1.0f, f9, M, f8);
            f2 = this.C3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.C3;
        }
        float f10 = f + f2 + this.X;
        mm3 mm3Var = this.b0;
        float M2 = nm.M(4.0f) * ((mm3Var == null || mm3Var.getVisibility() != 0) ? 0.0f : this.b0.getAlpha());
        nm3 nm3Var = this.D0;
        if (nm3Var != null) {
            nm3Var.setTranslationY(f10 - M2);
            f4 = this.D0.getAlpha();
            f5 = (this.D0.getUnreadOnlyBannerHeight() + nm.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        cn3 cn3Var = this.O1;
        if (cn3Var != null) {
            cn3Var.setTranslationY(nm.V1(f3 - M2, (-nm.M(3.0f)) - (this.e0 == null ? nm.M(44.0f) : 0), this.b.e));
            f6 = this.O1.getMetadata().c.a;
            f7 = this.O1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        bn3 bn3Var = this.P1;
        if (bn3Var != null) {
            bn3Var.setTranslationY(f10 - M2);
            float Y1 = nm.Y1(Math.min(f6, f4), nm.M(7.0f), nm.M(50.0f));
            bn3 bn3Var2 = this.P1;
            float min = Math.min(nm.M(40.0f), (f7 + f5) - Y1);
            Matrix matrix = bn3Var2.b;
            if (bn3Var2.e != Y1 || bn3Var2.f != min) {
                bn3Var2.e = Y1;
                bn3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, Y1);
                LinearGradient linearGradient = bn3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                bn3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f4, f6));
        }
    }

    public final int x3() {
        if (!this.O) {
            return nm.M(48.0f);
        }
        return nm.M(48.0f) + nm.M(81.0f);
    }

    public final void x4(TLObject tLObject, rzc rzcVar, gqb gqbVar, TLRPC.TL_error tL_error) {
        String str;
        if (emb.d(hqb.b, tLObject)) {
            n41 I = u41.b0(this).I(R.raw.gift, ki6.M0(2131746422, null), ki6.M0(2131746421, null));
            I.j = 5000;
            I.j();
            return;
        }
        if (rzcVar != null) {
            int i = rzcVar.flags2;
            if (gqbVar == null) {
                rzcVar.flags2 = i & (-33);
            } else {
                rzcVar.flags2 = i | 32;
            }
            rzcVar.birthday = gqbVar;
            getMessagesStorage().q2(rzcVar, false);
        }
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            du2.v(null, 2131743328, u41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = ki6.M0(2131746418, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131746419, null);
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
            showDialog(zeVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:206:0x03ca, code lost:
    
        if (r1.isEmpty() != false) goto L205;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0408  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x5(boolean z) {
        boolean z2;
        r7 r7Var;
        ?? r5;
        a8 a8Var;
        r7 r7Var2;
        nm3 nm3Var;
        wk4 e;
        nm3 nm3Var2;
        wk4 e2;
        qzc b2;
        this.a3 = false;
        this.Y2 = 0;
        this.V2 = 0;
        this.U2 = 0;
        this.T2 = 0;
        this.S2 = 0;
        this.Z2 = 0;
        this.W2 = 0;
        this.X2 = 0;
        if (z) {
            return;
        }
        ArrayList arrayList = this.N2;
        int size = arrayList.size();
        long e3 = getUserConfig().e();
        SharedPreferences notificationsSettings = getNotificationsSettings();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i < size) {
            ArrayList arrayList2 = arrayList;
            yxb yxbVar = (yxb) getMessagesController().W.f(((Long) arrayList.get(i)).longValue());
            long j = e3;
            if (yxbVar != null) {
                long j2 = yxbVar.id;
                boolean P3 = P3(yxbVar);
                boolean z3 = yxbVar.unread_count != 0 || yxbVar.unread_mark;
                if (getMessagesController().z2(j2)) {
                    this.Z2++;
                }
                if (getMessagesController().t2(j2, 0L, null)) {
                    this.V2++;
                } else {
                    this.U2++;
                }
                if (z3) {
                    this.S2++;
                }
                if (this.b3 == 1 || yxbVar.folder_id == 1) {
                    this.Y2++;
                } else if (j2 != j && yxbVar.community_id == 0 && j2 != 777000 && !getMessagesController().K2(j2, false)) {
                    i5++;
                }
                if (yxbVar.community_id != 0) {
                    i3++;
                }
                if (!fj3.D(j2) || j2 == j || j2 == 489000 || gj7.O2(getMessagesController().b2(Long.valueOf(j2)))) {
                    i7++;
                } else if (ss6.y("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.X2++;
                }
                if (fj3.x(yxbVar)) {
                    tub O0 = getMessagesController().O0(Long.valueOf(-j2));
                    if (getMessagesController().K2(yxbVar.id, true)) {
                        this.W2++;
                        int i8 = getMessagesController().y2;
                        int i9 = gj7.A5;
                        if (i8 == 1) {
                            i2++;
                            this.a3 = true;
                        }
                    } else {
                        if (P3) {
                            i6++;
                        } else {
                            this.T2++;
                        }
                        if (O0 == null || !O0.megagroup) {
                            this.W2++;
                        } else if (pe2.t0(O0)) {
                            this.W2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = fj3.y(yxbVar.id);
                    if (y) {
                        getMessagesController().O0(Long.valueOf(-yxbVar.id));
                    }
                    if (fj3.B(yxbVar.id)) {
                        TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (yxbVar.id & 4294967295L)));
                        b2 = c1 != null ? getMessagesController().b2(Long.valueOf(c1.user_id)) : new z0d();
                    } else {
                        b2 = (y || !fj3.D(yxbVar.id)) ? null : getMessagesController().b2(Long.valueOf(yxbVar.id));
                    }
                    if (b2 != null && b2.bot) {
                        int i10 = gj7.A5;
                    }
                    if (P3) {
                        i6++;
                    } else {
                        this.T2++;
                    }
                }
                i4++;
                i2++;
            }
            i++;
            arrayList = arrayList2;
            e3 = j;
        }
        ArrayList arrayList3 = arrayList;
        r7 r7Var3 = this.o1;
        if (r7Var3 != null) {
            if (i2 != size || i3 > 0) {
                r7Var3.setVisibility(8);
            } else {
                r7Var3.setVisibility(0);
            }
        }
        a8 a8Var2 = this.w1;
        if (a8Var2 != null) {
            int i11 = this.W2;
            if ((i11 == 0 || i11 == size) && ((i4 == 0 || i4 == size) && i3 <= 0)) {
                a8Var2.setVisibility(0);
                int i12 = this.W2;
                a8 a8Var3 = this.w1;
                if (i12 != 0) {
                    a8Var3.setText(ki6.M0(2131752011, null));
                } else {
                    a8Var3.setText(ki6.M0(2131752012, null));
                }
            } else {
                a8Var2.setVisibility(8);
            }
        }
        a8 a8Var4 = this.v1;
        if (a8Var4 != null && this.r1 != null) {
            if (this.Y2 != 0 && i3 == 0 && this.d3 == 0) {
                String M0 = ki6.M0(2131743364, null);
                this.v1.k(M0, R.drawable.msg_unarchive, null);
                this.r1.setIcon(R.drawable.msg_unarchive);
                this.r1.setContentDescription(M0);
                nm3 nm3Var3 = this.D0;
                if (nm3Var3 == null || nm3Var3.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.d3 == 0) {
                String M02 = ki6.M0(2131754125, null);
                this.v1.k(M02, R.drawable.msg_archive, null);
                this.r1.setIcon(R.drawable.msg_archive);
                this.r1.setContentDescription(M02);
                nm3 nm3Var4 = this.D0;
                if (nm3Var4 == null || nm3Var4.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else {
                a8Var4.setVisibility(8);
                this.r1.setVisibility(8);
            }
        }
        r7 r7Var4 = this.p1;
        if (r7Var4 != null && this.s1 != null) {
            if (this.T2 + i6 == size && this.d3 == 0) {
                nm3 nm3Var5 = this.D0;
                if (nm3Var5 == null || nm3Var5.getVisibility() != 0) {
                    this.p1.setVisibility(0);
                    this.s1.setVisibility(8);
                } else {
                    this.s1.setVisibility(0);
                    this.p1.setVisibility(8);
                }
            } else {
                r7Var4.setVisibility(8);
                this.s1.setVisibility(8);
            }
        }
        a8 a8Var5 = this.y1;
        if (a8Var5 != null) {
            if (i7 != 0) {
                a8Var5.setVisibility(8);
            } else {
                a8Var5.setVisibility(0);
            }
        }
        if (this.u1 != null) {
            nm3 nm3Var6 = this.D0;
            boolean z4 = nm3Var6 == null || nm3Var6.getVisibility() != 0 || ((e2 = (nm3Var2 = this.D0).e()) != null && e2.a == nm3Var2.P);
            if (!z4) {
                try {
                    z4 = size >= v3(this.currentAccount, this.i0[0].d.h, this.b3, this.X1).size();
                } catch (Exception unused) {
                }
            }
            a8 a8Var6 = this.u1;
            if (!z4) {
                z2 = false;
                a8Var6.setVisibility(0);
                if (this.t1 != null) {
                    if (this.b3 != 1) {
                        if (this.D0 != null && w3(z2) > 0.5f && (e = (nm3Var = this.D0).e()) != null && e.a == nm3Var.P) {
                            int i13 = wl4.v1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().L0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                ni7 ni7Var = (ni7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!wl4.z0(this, ni7Var, arrayList6, true, true).isEmpty() && !ni7Var.d()) {
                                    arrayList4.add(ni7Var);
                                }
                                i14++;
                                arrayList3 = arrayList6;
                            }
                        }
                        this.t1.setVisibility(8);
                    }
                    this.t1.setVisibility(0);
                }
                r7Var = this.q1;
                if (r7Var != null) {
                    r5 = 0;
                } else if (this.V2 != 0) {
                    r7Var.setIcon(R.drawable.msg_unmute);
                    r5 = 0;
                    this.q1.setContentDescription(ki6.M0(2131752088, null));
                } else {
                    r5 = 0;
                    r7Var.setIcon(R.drawable.msg_mute);
                    this.q1.setContentDescription(ki6.M0(2131752098, null));
                }
                a8Var = this.x1;
                if (a8Var != 0) {
                    if (this.S2 != 0) {
                        a8Var.k(ki6.M0(2131748320, r5), R.drawable.msg_markread, r5);
                        this.x1.setVisibility(0);
                    } else if (this.Z2 == 0 && i3 == 0) {
                        a8Var.k(ki6.M0(2131748319, r5), R.drawable.msg_markunread, r5);
                        this.x1.setVisibility(0);
                    } else {
                        a8Var.setVisibility(8);
                    }
                }
                r7Var2 = this.p1;
                if (r7Var2 != null || this.s1 == null) {
                }
                if (this.T2 != 0) {
                    r7Var2.setIcon(R.drawable.msg_pin);
                    this.p1.setContentDescription(ki6.M0(2131746801, null));
                    this.s1.setText(ki6.M0(2131751376, null));
                    return;
                } else {
                    r7Var2.setIcon(R.drawable.msg_unpin);
                    this.p1.setContentDescription(ki6.M0(2131743294, null));
                    this.s1.setText(ki6.M0(2131751375, null));
                    return;
                }
            }
            a8Var6.setVisibility(8);
        }
        z2 = false;
        if (this.t1 != null) {
        }
        r7Var = this.q1;
        if (r7Var != null) {
        }
        a8Var = this.x1;
        if (a8Var != 0) {
        }
        r7Var2 = this.p1;
        if (r7Var2 != null) {
        }
    }

    @Override // cq6
    public final void y() {
        Z4(true, true);
    }

    public final int y3() {
        if (this.O) {
            return nm.M(81.0f);
        }
        return 0;
    }

    public final void y4(gqb gqbVar) {
        gqb gqbVar2;
        ymd ymdVar = new ymd();
        ymdVar.birthday = gqbVar;
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 != null) {
            gqbVar2 = c2.birthday;
            c2.flags2 |= 32;
            c2.birthday = gqbVar;
        } else {
            gqbVar2 = null;
        }
        getMessagesController().n2();
        getConnectionsManager().sendRequest(ymdVar, new dp0((Object) this, (Object) c2, (Object) gqbVar2, (byte) 21), 1024);
        gj7.w1(this.currentAccount).C4(0L, "BIRTHDAY_SETUP");
        y5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0a11  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0926  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0930  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y5() {
        boolean z;
        tl3 tl3Var;
        fo0 fo0Var;
        boolean z2;
        boolean z3;
        m9 m9Var;
        tl3 tl3Var2;
        c15 c15Var;
        dqc dqcVar;
        int i;
        boolean z4;
        z3f z3fVar;
        boolean z5;
        tl3 tl3Var3;
        long j;
        ewf b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.O1 == null || this.R1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        yn3 yn3Var = this.R1;
        final byte b2 = 0;
        String str = null;
        if (yn3Var != null) {
            try {
                ((pa9) ((sd0) yn3Var.h.getImageReceiver().q0).K).N(null);
            } catch (Exception unused) {
            }
            yn3 yn3Var2 = this.R1;
            yn3Var2.setCompact(false);
            yn3Var2.a(b6f.w0, null);
            cg0 cg0Var = yn3Var2.h;
            cg0Var.setVisibility(8);
            cg0Var.c();
        }
        byte b3 = 20;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().B2()) {
                this.R1.setOnClickListener(new gk3(this, b6));
                this.R1.c(ki6.M0(2131754696, null), ki6.M0(2131754697, null), false, true);
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("SETUP_PASSKEY")) {
                this.R1.setOnClickListener(new gk3(this, b3));
                this.R1.b(nz3.q(ki6.M0(2131747195, null), this.R1.c, new nk3(this, b6)), ki6.M0(2131747196, null));
                this.R1.setOnCloseListener(new gk3(this, (byte) 25));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("PREMIUM_GRACE")) {
                this.R1.setOnClickListener(new gk3(this, (byte) 26));
                this.R1.b(nz3.q(ki6.M0(2131749184, null), this.R1.c, new nk3(this, b6)), ki6.M0(2131749188, null));
                this.R1.setOnCloseListener(new gk3(this, (byte) 27));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().C3 != null) {
                final vic vicVar = getMessagesController().C3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vicVar.title.text);
                xa7.b(spannableStringBuilder, vicVar.title.entities, false, false, true, true, 0);
                Spannable P5 = xa7.P5(nz3.m(spannableStringBuilder, this.R1.c.getPaint().getFontMetricsInt(), false, null, 0), vicVar.title.entities, this.R1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(vicVar.description.text);
                xa7.b(spannableStringBuilder2, vicVar.description.entities, false, false, true, true, 0);
                this.R1.b(P5, xa7.P5(nz3.m(spannableStringBuilder2, this.R1.d.getPaint().getFontMetricsInt(), false, null, 0), vicVar.description.entities, this.R1.d.getPaint().getFontMetricsInt(), false));
                this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: wk3
                    public final /* synthetic */ zm3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        vic vicVar2 = vicVar;
                        zm3 zm3Var = this.b;
                        switch (b7) {
                            case 0:
                                e21.u(zm3Var.getParentActivity(), vicVar2.url);
                                break;
                            default:
                                zm3Var.t4(vicVar2);
                                break;
                        }
                    }
                });
                this.R1.setOnCloseListener(new View.OnClickListener(this) { // from class: wk3
                    public final /* synthetic */ zm3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        vic vicVar2 = vicVar;
                        zm3 zm3Var = this.b;
                        switch (b7) {
                            case 0:
                                e21.u(zm3Var.getParentActivity(), vicVar2.url);
                                break;
                            default:
                                zm3Var.t4(vicVar2);
                                break;
                        }
                    }
                });
            } else {
                if (this.b3 == 0 && this.d3 == 0 && gj7.w1(this.currentAccount).A3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    o5b v = o5b.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            qqc qqcVar = (qqc) arrayList.get(i2);
                            long j6 = j4;
                            long n = fj3.n(qqcVar.peer);
                            if (n >= j6) {
                                if (getMessagesController().b2(Long.valueOf(n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += qqcVar.pricing.amount;
                                i2++;
                                j4 = j6;
                            } else {
                                if (getMessagesController().O0(Long.valueOf(-n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += qqcVar.pricing.amount;
                                i2++;
                                j4 = j6;
                            }
                        }
                        j = j4;
                        if (j5 > j) {
                            o5b v2 = o5b.v(this.currentAccount, false);
                            ArrayList arrayList2 = v2.z;
                            StringBuilder sb2 = new StringBuilder();
                            if (arrayList2.isEmpty()) {
                                sb = sb2;
                                j2 = j;
                                j3 = j2;
                            } else {
                                int i3 = 0;
                                long j7 = j;
                                j3 = j7;
                                while (i3 < arrayList2.size()) {
                                    qqc qqcVar2 = (qqc) arrayList2.get(i3);
                                    int i4 = i3;
                                    long n2 = fj3.n(qqcVar2.peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        qzc b22 = getMessagesController().b2(Long.valueOf(n2));
                                        if (b22 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(n6f.r(b22));
                                            j7 += qqcVar2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    } else {
                                        tub O0 = getMessagesController().O0(Long.valueOf(-n2));
                                        if (O0 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(O0.title);
                                            j7 += qqcVar2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            final String sb3 = sb.toString();
                            this.R1.setOnClickListener(new View.OnClickListener() { // from class: xk3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    zm3 zm3Var = zm3.this;
                                    new h7b(zm3Var.getParentActivity(), zm3Var.getResourceProvider(), j2, 2, sb3, new bk3(zm3Var, (byte) 21), j3).show();
                                }
                            });
                            yn3 yn3Var3 = this.R1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            yn3Var3.b(s7b.j1(false, ki6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), ki6.M0(2131744442, null));
                            this.R1.setOnCloseListener(new gk3(this, (byte) 13));
                        }
                        if (this.b3 != 0 && this.d3 == j && !getMessagesController().U3() && (b = ml0.a(this.currentAccount).b()) != null && !((ArrayList) b.d).isEmpty() && !getMessagesController().B3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            ewf b7 = ml0.a(this.currentAccount).b();
                            ArrayList arrayList3 = (ArrayList) b7.d;
                            this.R1.setOnClickListener(new uh3(this, b7, (byte) 6));
                            this.R1.a(this.currentAccount, arrayList3);
                            this.R1.b(nz3.q(nm.S2(arrayList3.size() == 1 ? ki6.a0(null, null, 2131753660, n6f.l((qzc) arrayList3.get(0))) : ki6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), aje.C6, 2, null, null), this.R1.c, new nk3(this, b6)), ki6.a0(null, null, arrayList3.size() == 1 ? 2131753661 : 2131753664, new Object[0]));
                            this.R1.setOnCloseListener(new gk3(this, (byte) 14));
                            o5b.v(this.currentAccount, false).U();
                        } else if (this.b3 != 0 && this.d3 == j && gj7.w1(this.currentAccount).A3.contains("BIRTHDAY_SETUP") && getMessagesController().c2(getUserConfig().e()) != null && getMessagesController().c2(getUserConfig().e()).birthday == null) {
                            hx2.r(this.currentAccount).D(false);
                            this.R1.setOnClickListener(new gk3(this, (byte) 15));
                            this.R1.b(nz3.q(ki6.M0(2131753666, null), this.R1.c, new nk3(this, b6)), ki6.a0(null, null, 2131753667, new Object[0]));
                            this.R1.setOnCloseListener(new gk3(this, (byte) 16));
                        } else if (!((gj7.w1(this.currentAccount).T3() && this.b3 == 0 && this.d3 == j) ? gj7.w1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.R1.setOnClickListener(new z20((byte) 3));
                            this.R1.b(nz3.m(nm.S2(ki6.M0(2131749362, null), aje.C6, 2, null, null), null, false, null, 0), ki6.a0(null, null, 2131753286, new Object[0]));
                            this.R1.setOnCloseListener(new gk3(this, (byte) 17));
                        } else if (!gj7.w1(this.currentAccount).T3() && this.b3 == 0 && this.d3 == j && gj7.w1(this.currentAccount).A3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && sy6.e0(this.currentAccount).j0(false) != null) {
                            this.R1.setOnClickListener(new gk3(this, (byte) 18));
                            this.R1.b(nm.S2(ki6.a0(null, null, 2131745625, sy6.e0(this.currentAccount).j0(false)), aje.C6, 2, null, null), ki6.M0(2131745626, null));
                        } else if (gj7.w1(this.currentAccount).T3() || this.b3 != 0 || this.d3 != j || ((!(gj7.w1(this.currentAccount).A3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!gj7.w1(this.currentAccount).A3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!b6f.h(this.currentAccount).p() ? sy6.e0(this.currentAccount).j0(false) == null : y21.b() || sy6.e0(this.currentAccount).j0(true) == null))) {
                            if (this.T1 != null && this.U1 != null) {
                                if (r0.longValue() / this.U1.longValue() < 0.3f) {
                                    gj7.g1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > gj7.g1().getLong("cache_hint_showafter", j)) {
                                    this.R1.setOnClickListener(new gk3(this, (byte) 22));
                                    this.R1.b(nm.S2(ki6.a0(null, null, 2131751971, nm.j0(this.T1.longValue(), false, false)), aje.C6, 2, null, null), ki6.M0(2131751972, null));
                                }
                            }
                            if (this.b3 == 0 && this.d3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && gj7.w1(this.currentAccount).A3.contains("USERPIC_SETUP"))) {
                                this.R1.setOnClickListener(new gk3(this, (byte) 23));
                                this.R1.h.setVisibility(0);
                                sd0 sd0Var = new sd0((wie) null);
                                sd0Var.setBounds(0, 0, nm.M(36.0f), nm.M(36.0f));
                                long e = getUserConfig().e();
                                sd0Var.A = true;
                                sd0Var.b = true;
                                sd0Var.c = false;
                                int i5 = aje.j8[sd0.d(e)];
                                wie wieVar = sd0Var.z;
                                sd0Var.d = aje.u0(i5, wieVar);
                                sd0Var.e = aje.u0(aje.k8[sd0.d(e)], wieVar);
                                sd0Var.n = (byte) 0;
                                sd0Var.m = false;
                                sd0.a("", "", "", sd0Var.q);
                                sd0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.R1.h.setImageDrawable(sd0Var);
                                this.R1.b(nz3.q(ki6.M0(2131748943, null), this.R1.c, new nk3(this, b6)), ki6.M0(2131748942, null));
                                this.R1.setOnCloseListener(new gk3(this, (byte) 24));
                            } else if (this.b3 == 0 && this.d3 == 0 && a.a != null) {
                                for (String str2 : gj7.w1(this.currentAccount).A3) {
                                    a.a.getClass();
                                }
                            }
                        } else {
                            this.F3 = gj7.w1(this.currentAccount).A3.contains("PREMIUM_UPGRADE");
                            this.R1.setOnClickListener(new gk3(this, (byte) 21));
                            this.R1.b(nm.S2(ki6.a0(null, null, this.F3 ? 2131745496 : 2131743255, sy6.e0(this.currentAccount).j0(false)), aje.C6, 2, null, null), ki6.M0(this.F3 ? 2131743258 : 2131745497, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        l6e l6eVar = new l6e();
                        l6eVar.peer = new y5c();
                        l6eVar.missing_balance = true;
                        l6eVar.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(l6eVar, new t4b(v, b4));
                    }
                }
                j = 0;
                if (this.b3 != 0) {
                }
                if (this.b3 != 0) {
                }
                if (!((gj7.w1(this.currentAccount).T3() && this.b3 == 0 && this.d3 == j) ? gj7.w1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            tl3Var = this.K3;
            fo0Var = this.b;
            if ((tl3Var != null && tl3Var.c()) || fo0Var.f) {
                z = false;
            }
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null && this.O1 != null) {
                z4 = isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0 && !getMessagesController().V1().b.isEmpty() && ((tl3Var3 = this.K3) == null || !tl3Var3.c()) && !fo0Var.f;
                if (z4) {
                    if (this.S1 == null) {
                        z3f z3fVar2 = new z3f(getParentActivity());
                        this.S1 = z3fVar2;
                        this.O1.addView(z3fVar2);
                    }
                    z3f z3fVar3 = this.S1;
                    int i6 = this.currentAccount;
                    TextView textView = z3fVar3.c;
                    TextView textView2 = z3fVar3.b;
                    ArrayList arrayList4 = gj7.w1(i6).V1().b;
                    y3f y3fVar = z3fVar3.d;
                    y3fVar.setText(ki6.M0(2131743359, null));
                    y3fVar.a(false, false);
                    y3f y3fVar2 = z3fVar3.e;
                    y3fVar2.setText(ki6.M0(2131743349, null));
                    y3fVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            v3f v3fVar = (v3f) arrayList4.get(0);
                            boolean z6 = v3fVar.a;
                            String str3 = v3fVar.f;
                            textView2.setText(ki6.M0(z6 ? 2131743339 : 2131743340, null));
                            String valueOf = String.valueOf(v3fVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = h50.i(valueOf, str3);
                            if (v3fVar.a) {
                                textView.setText(ki6.a0(null, null, 2131743341, "@" + fj3.s(v3fVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(ki6.a0(null, null, 2131743342, i7));
                                z5 = false;
                            }
                            y3fVar.setOnClickListener(new hn1(this, z5, i6, arrayList4));
                            y3fVar2.setOnClickListener(new yf((Object) z3fVar3, i6, (Object) arrayList4, (byte) 20));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(ki6.M0(2131743340, null));
                            String str4 = ((v3f) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((v3f) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(ki6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(ki6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    y3fVar.setOnClickListener(new hn1(this, z5, i6, arrayList4));
                    y3fVar2.setOnClickListener(new yf((Object) z3fVar3, i6, (Object) arrayList4, (byte) 20));
                }
                z3fVar = this.S1;
                if (z3fVar != null) {
                    this.O1.j(z3fVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.O1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0) {
                g15 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().d4;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        x5e x5eVar = new x5e();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            d15 d15Var = (d15) longSparseArray.valueAt(i9);
                            c15 c15Var2 = d15Var.b;
                            if (c15Var2 != null && !c15Var2.f() && (dqcVar = (c15Var = d15Var.b).f) != null && (i = c15Var.e.bid_date) > 0) {
                                arrayList5.add(Long.valueOf((i << 32) | dqcVar.version));
                            }
                        }
                        Collections.sort(arrayList5);
                        int size2 = arrayList5.size();
                        long j9 = 0;
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj = arrayList5.get(i10);
                            i10++;
                            Long l = (Long) obj;
                            j9 = sy6.s(sy6.s(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        x5eVar.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(x5eVar, new lc(0 == true ? 1 : 0), new iz4((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((tl3Var2 = this.K3) == null || !tl3Var2.c()) && !fo0Var.f)) {
                            z3 = true;
                            if (z3 && this.Q1 == null) {
                                m9 m9Var2 = new m9(getParentActivity(), this.currentAccount);
                                this.Q1 = m9Var2;
                                this.O1.addView(m9Var2);
                            }
                            m9Var = this.Q1;
                            if (m9Var != null) {
                                this.O1.j(m9Var, z3, true);
                                return;
                            }
                            return;
                        }
                    }
                }
                z2 = false;
                if (!giftAuctionsController.c.isEmpty()) {
                    z3 = true;
                    if (z3) {
                        m9 m9Var22 = new m9(getParentActivity(), this.currentAccount);
                        this.Q1 = m9Var22;
                        this.O1.addView(m9Var22);
                    }
                    m9Var = this.Q1;
                    if (m9Var != null) {
                    }
                }
            } else {
                z2 = false;
            }
            z3 = z2;
            if (z3) {
            }
            m9Var = this.Q1;
            if (m9Var != null) {
            }
        }
        z = false;
        tl3Var = this.K3;
        fo0Var = this.b;
        if (tl3Var != null) {
            z = false;
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                z3fVar = this.S1;
                if (z3fVar != null) {
                }
            }
            if (this.fragmentView == null) {
                return;
            } else {
                return;
            }
        }
        z = false;
        this.O1.j(this.R1, z, true);
        S2(true);
        if (this.fragmentView != null) {
        }
        if (this.fragmentView == null) {
        }
    }

    public final ni7 z3(ym3 ym3Var) {
        if (ym3Var == null) {
            return null;
        }
        int i = ym3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().Q[ym3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void z4() {
        gj7.w1(this.currentAccount).C4(0L, "BIRTHDAY_SETUP");
        y5();
        n41 K = u41.b0(this).K(R.raw.chats_infotip, ki6.M0(2131753668, null), ki6.M0(2131745051, null), new bk3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void z5() {
        sc8 sc8Var;
        vm3 vm3Var;
        try {
            jl3 jl3Var = this.G1;
            if (jl3Var != null && jl3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(aje.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(aje.s8));
            }
            nm3 nm3Var = this.D0;
            int i = 0;
            if (nm3Var != null && (nm3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                ((GradientDrawable) this.D0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.D() ? aje.pi : aje.E8));
                this.D0.invalidate();
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.Q(getThemedColor(aje.K8), false);
                    this.actionBar.Q(getThemedColor(aje.L8), true);
                }
                if (this.actionBar.D()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(aje.X5));
                }
                F5();
            }
            if (this.i0 != null) {
                while (true) {
                    ym3[] ym3VarArr = this.i0;
                    if (i >= ym3VarArr.length) {
                        break;
                    }
                    ym3 ym3Var = ym3VarArr[i];
                    if (ym3Var != null && (vm3Var = ym3Var.a) != null) {
                        vm3Var.setGlowColor(getThemedColor(aje.X5));
                    }
                    i++;
                }
            }
            hm3 hm3Var = this.G0;
            if (hm3Var != null && (sc8Var = hm3Var.e0) != null) {
                sc8Var.setGlowColor(getThemedColor(aje.X5));
            }
            ll3 ll3Var = this.H1;
            if (ll3Var != null) {
                ll3Var.setScrimViewBackgroundColor(getThemedColor(aje.X5));
            }
            ym5 ym5Var = this.t0;
            if (ym5Var != null) {
                ym5Var.i(getThemedColor(aje.oj));
            }
            ym5 ym5Var2 = this.u0;
            if (ym5Var2 != null) {
                ym5Var2.i(getThemedColor(aje.oj));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // cq6
    public final void L() {
    }
}
