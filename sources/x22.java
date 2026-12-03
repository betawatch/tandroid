// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class x22 extends xy implements as7, gy0, ta4 {
    public final vn A0;
    public e52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final vn B0;
    public k92 B1;
    public final r12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public q52 C1;
    public final s12 C2;
    public int C3;
    public p1 C4;
    public final pc D0;
    public boolean D1;
    public final w86 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final q22 E2;
    public RecyclerView E3;
    public qd E4;
    public final pc F0;
    public final l22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public mc1 G4;
    public boolean H0;
    public l22 H1;
    public boolean H2;
    public int H3;
    public final t15 H4;
    public boolean I0;
    public l22 I1;
    public final vn I2;
    public int I3;
    public final x25 I4;
    public int J0;
    public final hm0 J1;
    public float J2;
    public RecyclerView J3;
    public final z25 J4;
    public c K0;
    public final hm0 K1;
    public int K2;
    public final y K3;
    public final jm0 K4;
    public int L0;
    public final t12 L1;
    public u87 L2;
    public boolean L3;
    public final ks0 L4;
    public int M0;
    public final r12 M1;
    public boolean M2;
    public final int[] M3;
    public int M4;
    public boolean N0;
    public final u12 N1;
    public final int N2;
    public final int[] N3;
    public boolean O0;
    public final ImageView O1;
    public boolean O2;
    public final rl1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final r12 Q1;
    public boolean Q2;
    public final d22 Q3;
    public sr5 R0;
    public final z12 R1;
    public boolean R2;
    public nva R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final e48 T0;
    public final RectF T1;
    public boolean T2;
    public ko1 T3;
    public l92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public ur5 V0;
    public AnimatorSet V1;
    public boolean V2;
    public int V3;
    public boolean W0;
    public long W1;
    public int W2;
    public int W3;
    public boolean X0;
    public final q12 X1;
    public boolean X2;
    public boolean X3;
    public t42 Y0;
    public final x12 Y1;
    public boolean Y2;
    public int Y3;
    public e32 Z0;
    public byte Z1;
    public float Z2;
    public int Z3;
    public long a1;
    public wg0 a2;
    public float a3;
    public final ft1 a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final my b4;
    public final l25 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final l25 d1;
    public boolean d2;
    public r22 d3;
    public final Paint d4;
    public final p12 e1;
    public final float e2;
    public d82 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final yy f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final bra h2;
    public final boolean h3;
    public final dn0 h4;
    public float i1;
    public final r52 i2;
    public boolean i3;
    public boolean i4;
    public final d22 j1;
    public boolean j2;
    public final ArrayList j3;
    public l22 j4;
    public final e k1;
    public kra k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final ira l2;
    public boolean l3;
    public Runnable l4;
    public ry1 m1;
    public final ira m2;
    public int m3;
    public byte m4;
    public ly0 n1;
    public final ira n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final ira o2;
    public final t22 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public k42 q1;
    public final r7 q2;
    public boolean q3;
    public boolean q4;
    public h32 r1;
    public final pl7 r2;
    public boolean r3;
    public float r4;
    public final dn0 s0;
    public p82 s1;
    public final r7 s2;
    public boolean s3;
    public boolean s4;
    public final dn0 t0;
    public p82 t1;
    public gk5 t2;
    public final tr0 t3;
    public boolean t4;
    public final dn0 u0;
    public d62 u1;
    public final r7 u2;
    public l22 u3;
    public boolean u4;
    public final dn0 v0;
    public d52 v1;
    public final dy0 v2;
    public boolean v3;
    public b62 v4;
    public final dn0 w0;
    public q72 w1;
    public final r7 w2;
    public int w3;
    public boolean w4;
    public final dn0 x0;
    public v32 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final hg9 y0;
    public u82 y1;
    public final g22 y2;
    public boolean y3;
    public File y4;
    public aw1 z0;
    public e52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public x22(Context context, e eVar, boolean z, boolean z2, boolean z3, final stb stbVar) {
        super(context, stbVar);
        x25 x25Var;
        jm0 jm0Var;
        jm0 jm0Var2;
        c35 c35Var;
        c35 c35Var2;
        t15 t15Var;
        int i;
        int i2;
        k63 k63Var = k63.h;
        this.s0 = new dn0(0, this, k63Var, 380L, false);
        this.t0 = new dn0(1, this, k63Var, 380L, false);
        this.u0 = new dn0(2, this, k63Var, 380L, false);
        this.v0 = new dn0(3, this, k63Var, 380L, false);
        this.w0 = new dn0(4, this, k63Var, 380L, true);
        this.x0 = new dn0(5, this, k63Var, 320L, false);
        byte b = 1;
        hg9 hg9Var = new hg9(new z02(this, b), k63Var, 380L);
        this.y0 = hg9Var;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.f1 = new Rect();
        this.g1 = new ArrayList();
        this.i1 = 0.0f;
        this.j1 = new d22(this, (byte) 0);
        this.o1 = false;
        l22[] l22VarArr = new l22[14];
        this.F1 = l22VarArr;
        this.G1 = new LongSparseArray();
        this.P1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.S1 = textPaint;
        this.T1 = new RectF();
        this.U1 = new Paint(1);
        this.d2 = true;
        this.e2 = 1.0f;
        ls9 ls9Var = new ls9((Object) this, (byte) 19);
        this.j2 = true;
        this.F2 = false;
        this.H2 = false;
        int i3 = ygc.t0;
        this.N2 = i3;
        this.O2 = true;
        this.P2 = true;
        this.Q2 = true;
        this.R2 = true;
        this.S2 = true;
        this.T2 = true;
        this.U2 = true;
        this.W2 = -1;
        this.X2 = true;
        this.c3 = pl.M(85.0f);
        this.f3 = new yy();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new t22();
        this.t3 = new tr0(this, (byte) 4);
        this.z3 = 1.0f;
        rfd rfdVar = new rfd(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new rl1(this, (byte) 3);
        this.Q3 = new d22(this, (byte) 1);
        this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Z3 = TLObject.FLAG_31;
        this.a4 = new ft1(this, b);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new dn0(6, this, k63.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        z25 z25Var = new z25();
        this.J4 = z25Var;
        z25Var.a(wtb.v0(wtb.d6, this.a));
        this.e.G.add(new d25(z25Var, new z02(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !mka.f()) {
            this.H4 = null;
            x25Var = b35.a;
            this.I4 = x25Var;
            jm0Var = new jm0(z25Var, z25Var, z25Var);
            this.K4 = jm0Var;
            jm0Var2 = new jm0(z25Var, z25Var, z25Var);
            c35Var = null;
            c35Var2 = null;
            t15Var = null;
        } else {
            t15 t15Var2 = new t15();
            this.H4 = t15Var2;
            c35 c35Var3 = new c35(z25Var);
            c35Var3.f = z25Var;
            c35Var3.h = t15Var2.d(2);
            c35Var = new c35(null);
            c35Var.f = z25Var;
            c35Var.h = t15Var2.d(3);
            x25Var = t15Var2.d(1);
            this.I4 = x25Var;
            jm0Var = new jm0(c35Var3, c35Var, z25Var);
            this.K4 = jm0Var;
            jm0Var.k = true;
            int M = hc6.e(262144) ? pl.M(8.0f) : pl.M(48.0f);
            jm0Var.d = M;
            jm0Var.e = M;
            jm0 jm0Var3 = new jm0(c35Var, c35Var, z25Var);
            t15Var = t15Var2;
            jm0Var3.k = true;
            int M2 = pl.M(48.0f);
            jm0Var3.d = M2;
            jm0Var3.e = M2;
            jm0Var2 = jm0Var3;
            c35Var2 = c35Var3;
        }
        x25 x25Var2 = x25Var;
        this.L4 = new ks0(this, (byte) 3);
        this.b4 = new my(this.s, this.r);
        this.f4 = wtb.v0(wtb.h5, this.a);
        this.h3 = z;
        this.l1 = (eVar instanceof cw1) && eVar.isInBubbleMode();
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        es7.f(i3).b(this, es7.T0);
        es7.f(i3).b(this, es7.Z4);
        es7.f(i3).b(this, es7.i5);
        es7.f(i3).b(this, es7.F1);
        arrayList.add(rect);
        g22 g22Var = new g22(this, context);
        this.y2 = g22Var;
        g22Var.setDelegate(new h22(this));
        this.d = g22Var;
        g22Var.addOnAttachStateChangeListener(new fd(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        g22 g22Var2 = this.d;
        int i4 = this.w;
        g22Var2.setPadding(i4, 0, i4, 0);
        a aVar = new a(context, stbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(pl.M(46.0f));
        aVar.setBackButtonDrawable(new ee0(false));
        int i5 = wtb.j5;
        uub.l(aVar, 1, i5, stbVar);
        jm0 jm0Var4 = jm0Var2;
        int i6 = wtb.I5;
        uub.l(aVar, 3, i6, stbVar);
        uub.l(aVar, 5, i5, stbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new i22(this, (byte) 0));
        bra braVar = new bra(context, stbVar);
        this.h2 = braVar;
        jm0 jm0Var5 = jm0Var;
        braVar.setBackButtonDrawable(new ee0(false));
        braVar.setTitleGlass(true);
        braVar.setAlpha(0.0f);
        braVar.setVisibility(4);
        braVar.setMenuOverlayProvider(new wg0(this, (byte) 1));
        this.i2 = new r52(aVar, braVar, ls9Var);
        braVar.setActionBarMenuOnItemClick(new i22(this, (byte) 1));
        ira a = braVar.C().a(-100, R.drawable.ic_ab_other);
        this.l2 = a;
        a.setContentDescription(qf6.M0(2131754834, null));
        a.Y(false, false);
        hra menu = braVar.getMenu();
        pl7 pl7Var = new pl7();
        this.r2 = pl7Var;
        menu.getClass();
        ira b2 = menu.b(-101, 0, null, pl7Var, pl.M(48.0f), null);
        this.m2 = b2;
        b2.setContentDescription(qf6.M0(2131754834, null));
        b2.Y(false, false);
        ira a2 = braVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.n2 = a2;
        a2.setContentDescription(qf6.M0(2131745549, null));
        a2.Y(false, false);
        ira a3 = braVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.o2 = a3;
        a3.setContentDescription(qf6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        c35 c35Var4 = c35Var;
        r7 r7Var = new r7(context, null, 0, wtb.v0(i5, this.a), false, stbVar);
        this.q2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(qf6.M0(2131754834, null));
        r7Var.setVisibility(4);
        r7Var.setAlpha(0.0f);
        r7Var.setScaleX(0.6f);
        r7Var.setScaleY(0.6f);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new z02(this, (byte) 11));
        r7Var.setAdditionalYOffset(pl.M(72.0f));
        r7Var.setTranslationX(pl.M(1.0f));
        fg0 f0 = wtb.f0(wtb.v0(i6, this.a), 6, -1);
        qub M3 = uub.M(i6);
        r7Var.setBackground(f0);
        uub.j(r7Var, f0, null, M3, stbVar);
        r7 r7Var2 = new r7(context, null, 0, wtb.v0(i5, this.a), false, stbVar);
        this.s2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(new pl7());
        r7Var2.setContentDescription(qf6.M0(2131754834, null));
        r7Var2.setVisibility(8);
        r7Var2.setAlpha(0.0f);
        r7Var2.setScaleX(0.6f);
        r7Var2.setScaleY(0.6f);
        r7Var2.setAdditionalYOffset(pl.M(72.0f));
        r7Var2.setTranslationX(-pl.M(3.0f));
        fg0 f02 = wtb.f0(wtb.v0(i6, this.a), 6, -1);
        qub M4 = uub.M(i6);
        r7Var2.setBackground(f02);
        uub.j(r7Var2, f02, null, M4, stbVar);
        final byte b3 = 4;
        r7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: d12
            public final /* synthetic */ x22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s32 s32Var;
                byte b4 = b3;
                x22 x22Var = this.b;
                switch (b4) {
                    case 0:
                        long j = x22Var.f2;
                        if (j < 0 && (s32Var = (s32) x22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = s32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = x22Var.h1;
                        if (!z4) {
                            x22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = x22Var.h1;
                        if (z5) {
                            x22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        x22Var.H0();
                        break;
                    default:
                        if (x22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ms6) {
                                        ms6 ms6Var = (ms6) entry.getValue();
                                        if (ms6Var.d()) {
                                            ms6Var.O = Boolean.valueOf(h0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i7);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ms6Var) {
                                                        dd8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                mka.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.O0();
                            }
                            x22Var.r1(true);
                            ira iraVar = x22Var.m2;
                            bra braVar2 = x22Var.h2;
                            gk5 gk5Var = x22Var.t2;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            gk5 gk5Var2 = new gk5(x22Var.getContext(), 1);
                            x22Var.t2 = gk5Var2;
                            gk5Var2.u(pl.U2(qf6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            x22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            x22Var.t2.p(1.0f, -((x22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - pl.M(14.0f)));
                            x22Var.t2.setTranslationY(((braVar2.getTranslationY() + x22Var.f3.f) + x22Var.N0()) - pl.M(54.0f));
                            gk5 gk5Var3 = x22Var.t2;
                            gk5Var3.r0 = new gz1(x22Var, gk5Var2, (byte) 4);
                            x22Var.d.addView(gk5Var3, sye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            x22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            i = i5;
            r7 r7Var3 = new r7(context, null, 0, wtb.v0(i5, this.a), false, stbVar);
            this.u2 = r7Var3;
            r7Var3.setLongClickEnabled(false);
            r7Var3.setIcon(R.drawable.outline_header_search);
            r7Var3.setContentDescription(qf6.M0(2131745549, null));
            r7Var3.setVisibility(4);
            r7Var3.setAlpha(0.0f);
            r7Var3.setTranslationX(-pl.M(42.0f));
            fg0 f03 = wtb.f0(wtb.v0(i6, this.a), 6, -1);
            qub M5 = uub.M(i6);
            r7Var3.setBackground(f03);
            uub.j(r7Var3, f03, null, M5, stbVar);
            r7Var3.setOnClickListener(new v6((byte) 2, this, z2));
        } else {
            i = i5;
        }
        r7 r7Var4 = new r7(context, null, 0, wtb.v0(i, this.a), false, stbVar);
        this.w2 = r7Var4;
        r7Var4.setLongClickEnabled(false);
        r7Var4.setIcon(R.drawable.ic_ab_other);
        r7Var4.setContentDescription(qf6.M0(2131754834, null));
        r7Var4.setVisibility(8);
        fg0 f04 = wtb.f0(wtb.v0(i6, this.a), 3, -1);
        qub M6 = uub.M(i6);
        r7Var4.setBackground(f04);
        uub.j(r7Var4, f04, null, M6, stbVar);
        final byte b4 = 0;
        r7Var4.e(1, R.drawable.msg_addbot, qf6.M0(2131744518, null)).setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ x22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                stb stbVar2 = stbVar;
                final x22 x22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b5) {
                    case 0:
                        x22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = x22Var.k1;
                        r0.T1(null, eVar2, stbVar2);
                        PhotoViewer.r0().U1(x22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i7 = x22Var.W2;
                        boolean z4 = x22Var.X2;
                        r02.h = i7;
                        r02.n = z4;
                        if (!x22Var.d3.x()) {
                            pl.v1(eVar2.getFragmentView().findFocus());
                            x22Var.j(x22Var.b.findFocus());
                        }
                        File w = wdb.w(x22Var.N2, "webp");
                        Point point = pl.q;
                        int i8 = point.x;
                        int i9 = point.y;
                        if (i8 > 1080 || i9 > 1080) {
                            float min = Math.min(i8, i9) / 1080.0f;
                            i8 = (int) (i8 * min);
                            i9 = (int) (i9 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ve4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ms6 ms6Var = new ms6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ms6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new o12(x22Var, ms6Var), eVar2 instanceof cw1 ? (cw1) eVar2 : null);
                        if (x22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, x22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        u12 u12Var = x22Var.N1;
                        if (u12Var != null) {
                            ah7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(x22Var.getContext(), stbVar2);
                            b1Var.k1(u12Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            b1Var.a2 = new qic() { // from class: f12
                                @Override // qic
                                public final void a(Object obj) {
                                    byte b6 = c3;
                                    x22 x22Var2 = x22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b6) {
                                        case 0:
                                            x12 x12Var = x22Var2.Y1;
                                            x12Var.setText(charSequence);
                                            x12Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            u12 u12Var2 = x22Var2.N1;
                                            u12Var2.setText(charSequence);
                                            u12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(x22Var.a1, x22Var.L2 != null, new g12(x22Var, c == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        x12 x12Var = x22Var.Y1;
                        if (x12Var != null) {
                            ah7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(x22Var.getContext(), stbVar2);
                            b1Var2.k1(x12Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new qic() { // from class: f12
                                @Override // qic
                                public final void a(Object obj) {
                                    byte b6 = objArr3;
                                    x22 x22Var2 = x22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b6) {
                                        case 0:
                                            x12 x12Var2 = x22Var2.Y1;
                                            x12Var2.setText(charSequence);
                                            x12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            u12 u12Var2 = x22Var2.N1;
                                            u12Var2.setText(charSequence);
                                            u12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(x22Var.a1, x22Var.L2 != null, new g12(x22Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        r7Var4.setMenuYOffset(pl.M(-12.0f));
        r7Var4.setAdditionalXOffset(pl.M(12.0f));
        dy0 dy0Var = new dy0((byte) 2, context, this);
        this.v2 = dy0Var;
        dy0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, stbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        l22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, sye.c(-1.0f, -1));
        p12 p12Var = new p12(this, context, (byte) 0);
        this.e1 = p12Var;
        this.d.addView(p12Var, sye.g());
        q12 q12Var = new q12(context);
        this.X1 = q12Var;
        this.d.addView(q12Var, sye.e(-1, -2, 55));
        this.d.addView(aVar, sye.c(-2.0f, -1));
        this.d.addView(braVar, sye.c(-2.0f, -1));
        r12 r12Var = new r12(this, context, (byte) 0);
        this.B2 = r12Var;
        s12 s12Var = new s12(this, context);
        this.C2 = s12Var;
        s12Var.setClipChildren(true);
        s12Var.setClipToPadding(false);
        q22 q22Var = new q22(this, context);
        this.E2 = q22Var;
        s12Var.setAdapter(q22Var);
        w86 w86Var = new w86(0, false);
        this.D2 = w86Var;
        s12Var.setLayoutManager(w86Var);
        s12Var.setVerticalScrollBarEnabled(false);
        s12Var.setHorizontalScrollBarEnabled(false);
        s12Var.setItemAnimator(null);
        s12Var.setLayoutAnimation(null);
        uub.l(s12Var, 21, wtb.A5, stbVar);
        s12Var.z2 = true;
        s12Var.setOverScrollMode(2);
        f25 f25Var = this.e;
        jm0Var5.j = f25Var;
        jm0Var4.j = f25Var;
        c35 c35Var5 = c35Var2;
        l25 a4 = dh0.a(f25Var, x25Var2, z25Var, p12Var);
        this.c1 = a4;
        l25 c = dh0.c(this.e, x25Var2, z25Var, p12Var, pl.M(72.0f), pl.M(96.0f), pl.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        hm0 c2 = jm0Var5.c(r12Var, h0e.g(stbVar), false);
        c2.s(pl.M(28.0f));
        c2.r(pl.M(7.0f));
        r12Var.setBackground(c2);
        s12Var.setPadding(pl.M(11.0f), pl.M(11.0f), pl.M(11.0f), pl.M(11.0f));
        s12Var.setClipToOutline(true);
        int M7 = pl.M(11.0f);
        float M8 = pl.M(28.0f);
        gj gjVar = aoc.a;
        s12Var.setOutlineProvider(new ync(M7, M8));
        s12Var.setImportantForAccessibility(1);
        r12Var.addView(s12Var, sye.g());
        this.d.addView(r12Var, sye.e(-1, 70, 81));
        s12Var.setOnItemClickListener(new l0(this, stbVar, (byte) 8));
        s12Var.setOnItemLongClickListener(new z02(this, (byte) 2));
        final byte b5 = 0;
        vn vnVar = new vn(context, true, false, true);
        this.I2 = vnVar;
        vnVar.setVisibility(8);
        vnVar.setAlpha(0.0f);
        vnVar.setGravity(17);
        vnVar.setTypeface(pl.o());
        int M9 = pl.M(16.0f);
        vnVar.setPadding(M9, 0, M9, 0);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setOnClickListener(new View.OnClickListener(this) { // from class: d12
            public final /* synthetic */ x22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s32 s32Var;
                byte b42 = b5;
                x22 x22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = x22Var.f2;
                        if (j < 0 && (s32Var = (s32) x22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = s32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = x22Var.h1;
                        if (!z4) {
                            x22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = x22Var.h1;
                        if (z5) {
                            x22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        x22Var.H0();
                        break;
                    default:
                        if (x22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = x22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ms6) {
                                        ms6 ms6Var = (ms6) entry.getValue();
                                        if (ms6Var.d()) {
                                            ms6Var.O = Boolean.valueOf(h0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i7);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ms6Var) {
                                                        dd8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                mka.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            x22Var.r1(true);
                            ira iraVar = x22Var.m2;
                            bra braVar2 = x22Var.h2;
                            gk5 gk5Var = x22Var.t2;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            gk5 gk5Var2 = new gk5(x22Var.getContext(), 1);
                            x22Var.t2 = gk5Var2;
                            gk5Var2.u(pl.U2(qf6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            x22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            x22Var.t2.p(1.0f, -((x22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - pl.M(14.0f)));
                            x22Var.t2.setTranslationY(((braVar2.getTranslationY() + x22Var.f3.f) + x22Var.N0()) - pl.M(54.0f));
                            gk5 gk5Var3 = x22Var.t2;
                            gk5Var3.r0 = new gz1(x22Var, gk5Var2, (byte) 4);
                            x22Var.d.addView(gk5Var3, sye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            x22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(vnVar, sye.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(pl.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, sye.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = wtb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView, i7, stbVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b6 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: d12
            public final /* synthetic */ x22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s32 s32Var;
                byte b42 = b6;
                x22 x22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = x22Var.f2;
                        if (j < 0 && (s32Var = (s32) x22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = s32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = x22Var.h1;
                        if (!z4) {
                            x22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = x22Var.h1;
                        if (z5) {
                            x22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        x22Var.H0();
                        break;
                    default:
                        if (x22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = x22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ms6) {
                                        ms6 ms6Var = (ms6) entry.getValue();
                                        if (ms6Var.d()) {
                                            ms6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ms6Var) {
                                                        dd8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                mka.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            x22Var.r1(true);
                            ira iraVar = x22Var.m2;
                            bra braVar2 = x22Var.h2;
                            gk5 gk5Var = x22Var.t2;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            gk5 gk5Var2 = new gk5(x22Var.getContext(), 1);
                            x22Var.t2 = gk5Var2;
                            gk5Var2.u(pl.U2(qf6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            x22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            x22Var.t2.p(1.0f, -((x22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - pl.M(14.0f)));
                            x22Var.t2.setTranslationY(((braVar2.getTranslationY() + x22Var.f3.f) + x22Var.N0()) - pl.M(54.0f));
                            gk5 gk5Var3 = x22Var.t2;
                            gk5Var3.r0 = new gz1(x22Var, gk5Var2, (byte) 4);
                            x22Var.d.addView(gk5Var3, sye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            x22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        r12 r12Var2 = new r12(this, context, b6);
        this.M1 = r12Var2;
        t12 t12Var = new t12(this, context);
        this.L1 = t12Var;
        r12Var2.addView(t12Var, sye.e(-1, -1, es7.D1));
        hm0 c3 = jm0Var4.c(g22Var, h0e.n(stbVar), false);
        this.J1 = c3;
        c3.U = true;
        c3.t(pl.M(29.0f), pl.M(29.0f), 0.0f, 0.0f);
        c3.v(pl.M(32.0f));
        c3.S.g = 0.4f;
        c3.o();
        hm0 c4 = jm0Var5.c(t12Var, h0e.n(stbVar), false);
        this.K1 = c4;
        c4.s(pl.M(22.0f));
        c4.r(pl.M(7.0f));
        t12Var.setPadding(pl.M(7.0f), pl.M(5.0f), pl.M(7.0f), pl.M(5.0f));
        r12Var2.setWillNotDraw(false);
        r12Var2.setVisibility(4);
        r12Var2.setAlpha(0.0f);
        this.d.addView(r12Var2, sye.e(-1, -2, 83));
        r12Var2.setOnTouchListener(new e12((byte) 0));
        vn vnVar2 = new vn(context, false, false, false);
        this.A0 = vnVar2;
        vnVar2.setAllowCancel(true);
        vnVar2.setScaleProperty(0.6f);
        vnVar2.setVisibility(8);
        vnVar2.setTextSize(pl.M(15.0f));
        int i8 = wtb.y6;
        uub.U(vnVar2, i8, stbVar);
        vnVar2.setTypeface(pl.o());
        vnVar2.setGravity(17);
        t12Var.addView(vnVar2, sye.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        pc pcVar = new pc(context);
        this.D0 = pcVar;
        imageView2.setImageDrawable(pcVar);
        imageView2.setScaleType(scaleType);
        int i9 = wtb.Nl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView2, i9, stbVar, mode2);
        int i10 = wtb.i6;
        fg0 f05 = wtb.f0(wtb.v0(i10, this.a), 1, pl.M(16.0f));
        qub M10 = uub.M(i10);
        imageView2.setBackground(f05);
        uub.j(imageView2, f05, null, M10, stbVar);
        t12Var.addView(imageView2, sye.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(qf6.M0(2131755003, null));
        d5f.a(imageView2);
        final byte b7 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ x22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b7;
                stb stbVar2 = stbVar;
                final x22 x22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b52) {
                    case 0:
                        x22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = x22Var.k1;
                        r0.T1(null, eVar2, stbVar2);
                        PhotoViewer.r0().U1(x22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = x22Var.W2;
                        boolean z4 = x22Var.X2;
                        r02.h = i72;
                        r02.n = z4;
                        if (!x22Var.d3.x()) {
                            pl.v1(eVar2.getFragmentView().findFocus());
                            x22Var.j(x22Var.b.findFocus());
                        }
                        File w = wdb.w(x22Var.N2, "webp");
                        Point point = pl.q;
                        int i82 = point.x;
                        int i92 = point.y;
                        if (i82 > 1080 || i92 > 1080) {
                            float min = Math.min(i82, i92) / 1080.0f;
                            i82 = (int) (i82 * min);
                            i92 = (int) (i92 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i82, i92, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ve4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ms6 ms6Var = new ms6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ms6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new o12(x22Var, ms6Var), eVar2 instanceof cw1 ? (cw1) eVar2 : null);
                        if (x22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, x22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        u12 u12Var = x22Var.N1;
                        if (u12Var != null) {
                            ah7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(x22Var.getContext(), stbVar2);
                            b1Var.k1(u12Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new qic() { // from class: f12
                                @Override // qic
                                public final void a(Object obj) {
                                    byte b62 = c32;
                                    x22 x22Var2 = x22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            x12 x12Var2 = x22Var2.Y1;
                                            x12Var2.setText(charSequence);
                                            x12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            u12 u12Var2 = x22Var2.N1;
                                            u12Var2.setText(charSequence);
                                            u12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(x22Var.a1, x22Var.L2 != null, new g12(x22Var, c5 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        x12 x12Var = x22Var.Y1;
                        if (x12Var != null) {
                            ah7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(x22Var.getContext(), stbVar2);
                            b1Var2.k1(x12Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new qic() { // from class: f12
                                @Override // qic
                                public final void a(Object obj) {
                                    byte b62 = objArr3;
                                    x22 x22Var2 = x22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            x12 x12Var2 = x22Var2.Y1;
                                            x12Var2.setText(charSequence);
                                            x12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            u12 u12Var2 = x22Var2.N1;
                                            u12Var2.setText(charSequence);
                                            u12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(x22Var.a1, x22Var.L2 != null, new g12(x22Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.6f);
        imageView2.setScaleY(0.6f);
        this.L0 = ah7.s1(ygc.t0).H0();
        u12 u12Var = new u12(this, context, g22Var, stbVar);
        this.N1 = u12Var;
        u12Var.K = true;
        u12Var.setKeyboardHost(rfdVar);
        u12Var.setHint(qf6.M0(2131754447, "AddCaption"));
        u12Var.v();
        u12Var.getEditText().setLayoutParams(sye.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        u12Var.getEditText().addTextChangedListener(new v12(this, (byte) 0));
        t12Var.addView(u12Var, sye.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        t12Var.setClipChildren(false);
        r12Var2.setClipChildren(false);
        u12Var.setClipChildren(false);
        q12Var.setPadding(pl.M(10.0f), pl.M(2.0f), pl.M(10.0f), pl.M(10.0f));
        q12Var.setWillNotDraw(false);
        x12 x12Var = new x12(this, context, g22Var, stbVar);
        this.Y1 = x12Var;
        x12Var.K = true;
        x12Var.setKeyboardHost(rfdVar);
        x12Var.getEditText().addTextChangedListener(new y12(this, eVar));
        x12Var.getEditText().setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
        x12Var.getEditText().setLayoutParams(sye.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        x12Var.getEditText().setTextSize(1, 17.0f);
        x12Var.getEmojiButton().setLayoutParams(sye.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        x12Var.setHint(qf6.M0(2131754447, "AddCaption"));
        q12Var.addView(x12Var, sye.e(-1, -2, es7.D1));
        q12Var.setAlpha(0.0f);
        q12Var.setVisibility(8);
        u12Var.addView(imageView, sye.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        hm0 c5 = jm0Var5.c(q12Var, h0e.n(stbVar), false);
        c5.s(pl.M(22.0f));
        c5.r(pl.M(7.0f));
        q12Var.setBackground(c5);
        q12Var.setPadding(pl.M(11.0f), pl.M(9.0f), pl.M(11.0f), pl.M(9.0f));
        vn vnVar3 = new vn(context, false, false, false);
        this.B0 = vnVar3;
        vnVar3.setScaleProperty(0.6f);
        vnVar3.setVisibility(8);
        vnVar3.setTextSize(pl.M(15.0f));
        uub.U(vnVar3, i8, stbVar);
        vnVar3.setTypeface(pl.o());
        vnVar3.setGravity(17);
        vnVar3.setAllowCancel(true);
        q12Var.addView(vnVar3, sye.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        uub.s(imageView3, wtb.Oe, stbVar, mode);
        x12Var.addView(imageView3, sye.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b8 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: d12
            public final /* synthetic */ x22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s32 s32Var;
                byte b42 = b8;
                x22 x22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = x22Var.f2;
                        if (j < 0 && (s32Var = (s32) x22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = s32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = x22Var.h1;
                        if (!z4) {
                            x22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = x22Var.h1;
                        if (z5) {
                            x22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        x22Var.H0();
                        break;
                    default:
                        if (x22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = x22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ms6) {
                                        ms6 ms6Var = (ms6) entry.getValue();
                                        if (ms6Var.d()) {
                                            ms6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ms6Var) {
                                                        dd8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                mka.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            x22Var.r1(true);
                            ira iraVar = x22Var.m2;
                            bra braVar2 = x22Var.h2;
                            gk5 gk5Var = x22Var.t2;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            gk5 gk5Var2 = new gk5(x22Var.getContext(), 1);
                            x22Var.t2 = gk5Var2;
                            gk5Var2.u(pl.U2(qf6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            x22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            x22Var.t2.p(1.0f, -((x22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - pl.M(14.0f)));
                            x22Var.t2.setTranslationY(((braVar2.getTranslationY() + x22Var.f3.f) + x22Var.N0()) - pl.M(54.0f));
                            gk5 gk5Var3 = x22Var.t2;
                            gk5Var3.r0 = new gz1(x22Var, gk5Var2, (byte) 4);
                            x22Var.d.addView(gk5Var3, sye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            x22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.E0 = imageView4;
        pc pcVar2 = new pc(context);
        this.F0 = pcVar2;
        imageView4.setImageDrawable(pcVar2);
        imageView4.setScaleType(scaleType);
        uub.s(imageView4, i9, stbVar, mode2);
        fg0 f06 = wtb.f0(wtb.v0(i10, this.a), 1, pl.M(16.0f));
        qub M11 = uub.M(i10);
        imageView4.setBackground(f06);
        uub.j(imageView4, f06, null, M11, stbVar);
        q12Var.addView(imageView4, sye.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(qf6.M0(2131755003, null));
        d5f.a(imageView4);
        final byte b9 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ x22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b9;
                stb stbVar2 = stbVar;
                final x22 x22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b52) {
                    case 0:
                        x22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = x22Var.k1;
                        r0.T1(null, eVar2, stbVar2);
                        PhotoViewer.r0().U1(x22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = x22Var.W2;
                        boolean z4 = x22Var.X2;
                        r02.h = i72;
                        r02.n = z4;
                        if (!x22Var.d3.x()) {
                            pl.v1(eVar2.getFragmentView().findFocus());
                            x22Var.j(x22Var.b.findFocus());
                        }
                        File w = wdb.w(x22Var.N2, "webp");
                        Point point = pl.q;
                        int i82 = point.x;
                        int i92 = point.y;
                        if (i82 > 1080 || i92 > 1080) {
                            float min = Math.min(i82, i92) / 1080.0f;
                            i82 = (int) (i82 * min);
                            i92 = (int) (i92 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i82, i92, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            ve4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        ms6 ms6Var = new ms6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ms6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new o12(x22Var, ms6Var), eVar2 instanceof cw1 ? (cw1) eVar2 : null);
                        if (x22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, x22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        u12 u12Var2 = x22Var.N1;
                        if (u12Var2 != null) {
                            ah7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(x22Var.getContext(), stbVar2);
                            b1Var.k1(u12Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new qic() { // from class: f12
                                @Override // qic
                                public final void a(Object obj) {
                                    byte b62 = c32;
                                    x22 x22Var2 = x22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            x12 x12Var2 = x22Var2.Y1;
                                            x12Var2.setText(charSequence);
                                            x12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            u12 u12Var22 = x22Var2.N1;
                                            u12Var22.setText(charSequence);
                                            u12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(x22Var.a1, x22Var.L2 != null, new g12(x22Var, c52 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        x12 x12Var2 = x22Var.Y1;
                        if (x12Var2 != null) {
                            ah7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(x22Var.getContext(), stbVar2);
                            b1Var2.k1(x12Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new qic() { // from class: f12
                                @Override // qic
                                public final void a(Object obj) {
                                    byte b62 = objArr3;
                                    x22 x22Var2 = x22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            x12 x12Var22 = x22Var2.Y1;
                                            x12Var22.setText(charSequence);
                                            x12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            u12 u12Var22 = x22Var2.N1;
                                            u12Var22.setText(charSequence);
                                            u12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(x22Var.a1, x22Var.L2 != null, new g12(x22Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        r12 r12Var3 = new r12(this, context, b9);
        this.Q1 = r12Var3;
        r12Var3.setFocusable(true);
        r12Var3.setFocusableInTouchMode(true);
        r12Var3.setVisibility(4);
        r12Var3.setScaleX(0.2f);
        r12Var3.setScaleY(0.2f);
        r12Var3.setAlpha(0.0f);
        r12Var3.setClipChildren(false);
        r12Var3.setClipToPadding(false);
        this.d.addView(r12Var3, sye.e(es7.u1, 50, 85));
        z12 z12Var = new z12(this, stbVar, context);
        this.R1 = z12Var;
        z12Var.setImportantForAccessibility(2);
        r12Var3.addView(z12Var, sye.e(-1, -1, es7.D1));
        z12Var.setTranslationX(this.w);
        int M12 = pl.M(52.0f);
        int M13 = pl.M(38.0f);
        z12Var.L = M12;
        z12Var.M = M13;
        float M14 = pl.M(7.0f);
        float M15 = pl.M(6.0f);
        z12Var.P = M14;
        z12Var.Q = M15;
        z12Var.t0 = true;
        final byte b10 = 3;
        z12Var.setOnClickListener(new View.OnClickListener(this) { // from class: d12
            public final /* synthetic */ x22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s32 s32Var;
                byte b42 = b10;
                x22 x22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = x22Var.f2;
                        if (j < 0 && (s32Var = (s32) x22Var.G1.get(-j)) != null) {
                            pw0 webViewContainer = s32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = x22Var.h1;
                        if (!z4) {
                            x22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = x22Var.h1;
                        if (z5) {
                            x22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        x22Var.H0();
                        break;
                    default:
                        if (x22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = x22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ms6) {
                                        ms6 ms6Var = (ms6) entry.getValue();
                                        if (ms6Var.d()) {
                                            ms6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ms6Var) {
                                                        dd8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                mka.d1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.O0();
                            }
                            x22Var.r1(true);
                            ira iraVar = x22Var.m2;
                            bra braVar2 = x22Var.h2;
                            gk5 gk5Var = x22Var.t2;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            gk5 gk5Var2 = new gk5(x22Var.getContext(), 1);
                            x22Var.t2 = gk5Var2;
                            gk5Var2.u(pl.U2(qf6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            x22Var.t2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            x22Var.t2.p(1.0f, -((x22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - pl.M(14.0f)));
                            x22Var.t2.setTranslationY(((braVar2.getTranslationY() + x22Var.f3.f) + x22Var.N0()) - pl.M(54.0f));
                            gk5 gk5Var3 = x22Var.t2;
                            gk5Var3.r0 = new gz1(x22Var, gk5Var2, (byte) 4);
                            x22Var.d.addView(gk5Var3, sye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            x22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        z12Var.setOnLongClickListener(new cn1(this, context, stbVar, eVar, (byte) 1));
        textPaint.setTextSize(pl.M(12.0f));
        textPaint.setTypeface(pl.o());
        p12 p12Var2 = new p12(this, context, (byte) 1);
        p12Var2.setAlpha(0.0f);
        p12Var2.setScaleX(0.2f);
        p12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        e48 e48Var = new e48(context);
        this.T0 = e48Var;
        this.d.addView(e48Var, sye.c(-1.0f, -1));
        mm0 mm0Var = new mm0(stbVar);
        mm0Var.e = new z02(this, (byte) 4);
        mm0Var.c = new z02(this, (byte) 5);
        mm0Var.d = new z02(this, (byte) 6);
        mm0Var.b = new z02(this, (byte) 7);
        float O = pl.O(3.3333333f);
        float O2 = pl.O(0.6666667f);
        mm0Var.n = O;
        mm0Var.r = O2;
        float O3 = pl.O(1.0f);
        float O4 = pl.O(0.6666667f);
        mm0Var.f = O3;
        mm0Var.h = O4;
        aVar.T(jm0Var5, mm0Var, false);
        braVar.a0 = jm0Var5;
        braVar.b0 = mm0Var;
        braVar.A();
        braVar.setMenuGlassColorProvider(h0e.l(stbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(jm0Var5, mm0Var);
        if (c35Var5 != null && c35Var4 != null) {
            a35 a35Var = new a35(c35Var5, c35Var4);
            jm0 jm0Var6 = new jm0(a35Var, c35Var4, z25Var);
            jm0Var6.k = true;
            int M16 = pl.M(48.0f);
            jm0Var6.d = M16;
            jm0Var6.e = M16;
            jm0Var6.j = this.e;
            braVar.B0 = jm0Var6;
            braVar.C0 = a35Var;
        }
        hg9Var.h(1L, false);
        this.e.i(this.d);
        f25 f25Var2 = this.e;
        f25Var2.a = new z02(this, (byte) 8);
        if (t15Var != null) {
            f25Var2.p = new z02(this, (byte) 9);
            vq vqVar = f25Var2.q;
            if (vqVar == null) {
                vqVar = new vq();
                vqVar.c = new float[64];
                vqVar.d = new float[64];
                i2 = -1;
                vqVar.b = -1;
                f25Var2.q = vqVar;
            } else {
                i2 = -1;
            }
            vqVar.b = i2;
        }
    }

    public static boolean J(l22 l22Var) {
        return (l22Var == null || l22Var.getImeMode() != 0 || l22Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(l22 l22Var) {
        if (l22Var != null) {
            int i = uub.b;
            Object tag = l22Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            l22Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                uub.c0(l22Var, true);
                l22Var.i();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public static float j1(l22 l22Var) {
        return (l22Var == null || l22Var.Z()) ? 1.0f : 0.0f;
    }

    public static void z(yy yyVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = yyVar.A.isEmpty();
        RectF rectF = yyVar.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        yyVar.B = Math.max(yyVar.B, f2);
    }

    public static boolean z0(TLRPC.User user) {
        return (user == null || mhc.D(user) || mhc.v(user) || mhc.z(user) || mhc.C(user.id) || mhc.B(user) || mhc.u(user) || user.id == 489000 || ah7.K2(user)) ? false : true;
    }

    public final void A(l22 l22Var) {
        float j1 = j1(l22Var);
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        float f = this.z3;
        if (f == j1) {
            return;
        }
        if (this.o3.a == 0) {
            this.z3 = j1;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, j1);
        ofFloat.addUpdateListener(new a12(this, (byte) 2));
        ofFloat.addListener(new ry(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(k63.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        r22 r22Var = this.d3;
        if (r22Var == null || this.A2) {
            return;
        }
        boolean x = r22Var.x();
        this.A2 = true;
        pl.f3(new ie7((Object) this, (Object) editTextBoldCursor, z, (byte) 11), x ? 200L : 0L);
    }

    public final void B() {
        if (j0().a.length() <= 0) {
            return;
        }
        this.H1.c(j0().getText());
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable == null || this.d == null) {
            return;
        }
        int p0 = p0();
        wtb.A1(p0, drawable);
        this.f4 = p0;
        N(p0);
        E(true);
        this.d.invalidate();
    }

    public final void C(yy yyVar) {
        bra braVar = this.h2;
        if (braVar != null) {
            braVar.setTranslationY(yyVar.D - yyVar.f);
            View backButton = braVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = yyVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = yyVar.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            braVar.setForceSkipTouches(yyVar.l < 0.5f);
            if (braVar.getDoneButton() != null) {
                braVar.a0(1.0f - yyVar.l, m0() - pl.M(7.0f), pl.M(7.0f));
            }
        }
    }

    public final void C0() {
        int i = 0;
        while (true) {
            l22[] l22VarArr = this.F1;
            if (i >= l22VarArr.length) {
                break;
            }
            l22 l22Var = l22VarArr[i];
            if (l22Var != null) {
                l22Var.v();
            }
            i++;
        }
        int i2 = this.N2;
        es7.f(i2).n(this, es7.T0);
        es7.f(i2).n(this, es7.Z4);
        es7.f(i2).n(this, es7.i5);
        es7.f(i2).n(this, es7.F1);
        this.W0 = true;
        u12 u12Var = this.N1;
        if (u12Var != null) {
            u12Var.q();
        }
        x12 x12Var = this.Y1;
        if (x12Var != null) {
            x12Var.q();
        }
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            R();
            return;
        }
        if (i == 3) {
            Q();
            return;
        }
        if (i == 4) {
            Q();
            return;
        }
        if (i == 5) {
            Q();
            z12 z12Var = this.R1;
            if (z12Var != null) {
                z12Var.setEphemeralFactor(f);
                z12Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.g4 = f;
            r52 r52Var = this.i2;
            if (r52Var != null && r52Var.e != f) {
                r52Var.e = f;
                r52Var.a();
            }
            g22 g22Var = this.d;
            if (g22Var != null) {
                g22Var.invalidate();
            }
        }
    }

    public final void D0() {
        if (this.N || this.d == null || this.H1 == null) {
            return;
        }
        M0();
    }

    public final void E(boolean z) {
        l22 l22Var;
        CharSequence charSequence;
        q72 q72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        bra braVar = this.h2;
        if (braVar != null) {
            ara araVar = braVar.c;
            r52 r52Var = this.i2;
            if (r52Var == null || (l22Var = this.H1) == null) {
                return;
            }
            l22 l22Var2 = this.I1;
            l22 l22Var3 = (l22Var2 == null || r52Var.d != 0.0f) ? l22Var : l22Var2;
            s22 headerSpec = l22Var3.getHeaderSpec();
            l22 l22Var4 = this.j4;
            boolean z2 = l22Var3 != l22Var4 && (l22Var4 == null || (q72Var = this.w1) == null || !((l22Var3 == (chatAttachAlertPhotoLayout = this.p1) && l22Var4 == q72Var) || (l22Var3 == q72Var && l22Var4 == chatAttachAlertPhotoLayout)));
            if (r52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !l22Var3.a0())) {
                W0(false, z);
                if (this.g4 > 0.0f) {
                    return;
                }
            }
            l22 l22Var5 = this.j4;
            if (l22Var5 != l22Var3) {
                this.j4 = l22Var3;
                if (l22Var5 != null) {
                    l22Var5.z(false);
                }
                l22Var3.z(true);
            }
            boolean z3 = r52Var.d >= 0.5f;
            if (z3 || (charSequence = headerSpec.c) == null) {
                charSequence = headerSpec.a;
            }
            boolean z4 = (z3 || headerSpec.c == null) ? false : true;
            Runnable runnable = z4 ? headerSpec.d : headerSpec.b;
            byte b = runnable == null ? (byte) 0 : z4 ? headerSpec.e : (byte) 1;
            if (!TextUtils.equals(charSequence, this.k4)) {
                this.k4 = charSequence;
                if (!z || braVar.getAlpha() <= 0.0f) {
                    braVar.setTitle(charSequence);
                } else {
                    boolean z5 = !z3;
                    if (braVar.N()) {
                        araVar.h = b;
                        araVar.e(charSequence, z5, 150L, k63.h);
                        araVar.a(0);
                    } else {
                        braVar.setTitle(charSequence);
                        braVar.e0(b, araVar.f);
                    }
                    this.m4 = b;
                }
            }
            if (runnable != this.l4 || b != this.m4) {
                this.l4 = runnable;
                this.m4 = b;
                braVar.e0(b, runnable);
            }
            int i = headerSpec.f;
            if (i == 0) {
                i = R.drawable.ic_ab_back;
            }
            int i2 = this.n4;
            if (i != i2) {
                if (i2 == 0 || !z) {
                    braVar.setBackButtonImage(i);
                } else {
                    braVar.setBackButtonImageAnimated(i);
                }
                this.n4 = i;
            }
            this.l2.Y(headerSpec.g, z);
            this.m2.Y(headerSpec.h, z);
            this.n2.Y(false, z);
            this.o2.Y(headerSpec.i, z);
            if (headerSpec.j) {
                if (braVar.getDoneButton() == null) {
                    braVar.B(40, qf6.M0(2131751710, null), dra.b, cra.b);
                    braVar.a0(1.0f - this.f3.l, m0() - pl.M(7.0f), pl.M(7.0f));
                }
                braVar.getDoneButton().a(headerSpec.k, z);
            } else {
                era eraVar = braVar.n;
                if (eraVar != null) {
                    braVar.removeView(eraVar);
                    braVar.n = null;
                    braVar.r();
                    braVar.requestLayout();
                }
            }
            W0(headerSpec.c != null && l22Var3.a0(), z);
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r = tL_attachMenuBot != null ? tL_attachMenuBot.short_name : mhc.r(user);
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = iw6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = qf6.a0("BotRemoveFromMenu", null, 2131752975, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = qf6.M0(2131752974, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = qf6.a0("BotRemoveInlineFromMenu", null, 2131752973, r);
        }
        qdVar.U = pl.U2(a0);
        alertDialog$Builder.j(qf6.M0(2131747545, "OK"), new qe((Object) this, (Object) tL_attachMenuBot, (Object) user, (byte) 20));
        op8.y("Cancel", 2131752562, alertDialog$Builder, null);
    }

    public final void F(int i) {
        View[] g0 = g0();
        if (g0 != null) {
            if (i == 0 && this.A3 == null) {
                this.z3 = j1(this.H1);
            }
            int round = Math.round(i * this.z3);
            t22 t22Var = this.o3;
            if (i == t22Var.a && round == t22Var.b) {
                return;
            }
            int length = g0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = g0[i2];
                r12 r12Var = this.B2;
                view.offsetTopAndBottom((view == r12Var ? t22Var.b : t22Var.a) - (view == r12Var ? round : i));
            }
            t22Var.a = i;
            t22Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            l22[] l22VarArr = this.F1;
            if (i >= l22VarArr.length) {
                this.g3 = true;
                return;
            }
            l22 l22Var = l22VarArr[i];
            if (l22Var != null) {
                l22Var.L();
            }
            i++;
        }
    }

    @Override // ta4
    public final void G(float f, int i) {
        if (i == 6 && f == 0.0f && !this.i4) {
            E(true);
        }
    }

    public final void G0() {
        int i = 0;
        this.g3 = false;
        while (true) {
            l22[] l22VarArr = this.F1;
            if (i >= l22VarArr.length) {
                break;
            }
            l22 l22Var = l22VarArr[i];
            if (l22Var != null) {
                l22Var.O();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.x();
        }
        q22 q22Var = this.E2;
        if (q22Var != null) {
            q22Var.f();
        }
    }

    public final void H() {
        pl.q3(this, 0, false, null);
        pl.k3(this, ((double) pl.B(p0())) > 0.721d);
    }

    public final void H0() {
        u87 u87Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (u87Var != null && u87Var.q5() && !oe2.z(i, 24, u87.B0(this.L2.k)) && (eVar instanceof cw1)) {
            cw1 cw1Var = (cw1) eVar;
            fb7 fb7Var = cw1Var.y5;
            if (fb7Var == null) {
                fb7Var = fb7.b(this.L2.k.suggested_post);
            }
            if (!c3b.R(i, fb7Var.a)) {
                cw1Var.vc(fb7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            pl.B3(this.A0);
            pl.B3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (ah7.s1(i).N3() || ah7.s1(i).n4.r1.f() <= this.M0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.L2 == null && (eVar instanceof cw1)) {
            cw1 cw1Var2 = (cw1) eVar;
            if (cw1Var2.W7()) {
                rfd I = rj.I(getContext(), cw1Var2.a(), new z02(this, (byte) 13), this.a);
                this.n1 = I != null ? (ly0) I.a : null;
                return;
            }
        }
        l22 l22Var = this.H1;
        if (l22Var == this.p1 || l22Var == this.w1) {
            R0(true, 0, 0, this.W1, w0());
        } else {
            if (l22Var.W(true, 0, 0, this.W1, w0())) {
                return;
            }
            this.F4 = true;
            dismiss();
        }
    }

    public final void I() {
        l25 l25Var;
        t62 t62Var;
        int i;
        yy yyVar = this.f3;
        bra braVar = this.h2;
        if (braVar != null) {
            braVar.setRowHeight(yyVar.C);
        }
        p12 p12Var = this.e1;
        if (p12Var != null && (l25Var = this.c1) != null) {
            int left = p12Var.getLeft();
            int top = p12Var.getTop();
            int i2 = yyVar.h;
            int max = (int) Math.max(yyVar.u, 0.0f);
            int i3 = yyVar.i;
            int ceil = (int) Math.ceil(yyVar.E);
            Rect rect = this.f1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            l25Var.setBounds(rect);
            l25Var.setAlpha((int) (yyVar.F * 255.0f));
            rect.set(yyVar.h, (int) Math.floor(yyVar.G), yyVar.i, yyVar.e);
            rect.offset(i4, i5);
            l25 l25Var2 = this.d1;
            l25Var2.setBounds(rect);
            l25Var2.setAlpha((int) (yyVar.H * 255.0f));
            p12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (t62Var = chatAttachAlertPhotoLayout.Q) != null && t62Var.getFastScroll() != null && t62Var.getFastScroll().i0 != (i = ((int) (yyVar.E - yyVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                t62Var.getFastScroll().i0 = i;
                if (t62Var.e1 != null && t62Var.getMeasuredHeight() != 0) {
                    t62Var.q1();
                    t62Var.p1(t62Var.getTop());
                    t62Var.e1.invalidate();
                }
            }
        }
        C(yyVar);
        q12 q12Var = this.X1;
        if (q12Var != null && q12Var.getVisibility() == 0) {
            u1();
        }
        if (yyVar.m && this.I1 != null) {
            l22 l22Var = this.H1;
            float f = yyVar.u - yyVar.q;
            if (l22Var.getTranslationY() != f) {
                l22Var.setTranslationY(f);
                l22Var.t();
            }
            l22 l22Var2 = this.I1;
            float f2 = yyVar.u - yyVar.k[1];
            if (l22Var2.getTranslationY() != f2) {
                l22Var2.setTranslationY(f2);
                l22Var2.t();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            l22 l22Var3 = i6 == 0 ? this.H1 : this.I1;
            if (l22Var3 != null) {
                l22Var3.R(yyVar);
            }
            i6++;
        }
        this.d.invalidate();
    }

    public final void I0(int i) {
        e eVar = this.k1;
        if (i == 3) {
            if (this.R2 || !L()) {
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : null;
                if (parentActivity != null) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                            parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                            return;
                        }
                    } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                        parentActivity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                }
                J0(true);
                return;
            }
            return;
        }
        if (i == 6 && pl.J1(eVar)) {
            if (this.u1 == null) {
                d62 d62Var = new d62(this, getContext(), this.a, (this.I0 || this.V2) ? false : true);
                this.u1 = d62Var;
                this.F1[5] = d62Var;
                b62 b62Var = this.v4;
                if (b62Var != null) {
                    d62Var.setDelegate(b62Var);
                } else if (eVar instanceof cw1) {
                    d62Var.setDelegate(new z02(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        stb stbVar = this.a;
        if (!z2 && z) {
            l92 l92Var = new l92(3, this, stbVar, getContext());
            this.U0 = l92Var;
            d1(l92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            h32 h32Var = new h32(this, stbVar, getContext());
            this.r1 = h32Var;
            this.F1[3] = h32Var;
            h32Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new z02(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof cw1) {
            TLRPC.Chat chat = ((cw1) eVar).e;
            h32 h32Var2 = this.r1;
            if ((chat == null || oe2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                i = -1;
            }
            h32Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.r1);
        }
    }

    public final void K() {
        this.E3 = null;
        this.D3 = false;
        RecyclerView recyclerView = this.J3;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView != null) {
            recyclerView.u0(this.K3);
        }
        this.J3 = null;
    }

    public final void K0() {
        boolean z = this.U2;
        stb stbVar = this.a;
        if (!z) {
            l92 l92Var = new l92(5, this, stbVar, getContext());
            this.U0 = l92Var;
            d1(l92Var);
        }
        if (this.q1 == null) {
            k42 k42Var = new k42(this, stbVar, getContext());
            this.q1 = k42Var;
            this.F1[2] = k42Var;
            k42Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new e22(this));
        }
        e eVar = this.k1;
        if (eVar instanceof cw1) {
            TLRPC.Chat chat = ((cw1) eVar).e;
            this.q1.setMultipleSelectionAllowed(chat == null || oe2.N(chat) || !chat.slowmode_enabled);
        }
        d1(this.q1);
    }

    public final boolean L() {
        e eVar = this.k1;
        return (eVar instanceof cw1) && ((cw1) eVar).V4();
    }

    public final void L0(boolean z) {
        boolean z2 = this.O2;
        stb stbVar = this.a;
        if (!z2 && z) {
            l92 l92Var = new l92(4, this, stbVar, getContext());
            this.U0 = l92Var;
            d1(l92Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            d52 d52Var = new d52(this.O0 ? 2 : 0, this, stbVar, getContext());
            this.v1 = d52Var;
            this.F1[4] = d52Var;
            d52Var.setDelegate(new f22(this));
        }
        int i = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof cw1) {
                TLRPC.Chat chat = ((cw1) eVar).e;
                d52 d52Var2 = this.v1;
                if ((chat == null || oe2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                    i = -1;
                }
                d52Var2.setMaxSelectedFiles(i);
            } else {
                this.v1.setMaxSelectedFiles(this.W2);
                d52 d52Var3 = this.v1;
                if (!this.O0 && !this.X0) {
                    z3 = true;
                }
                d52Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        d52 d52Var4 = this.v1;
        d52Var4.r0 = this.O0;
        if (z) {
            d1(d52Var4);
        }
    }

    public final boolean M(CharSequence charSequence) {
        e eVar = this.k1;
        if (!(eVar instanceof cw1)) {
            return false;
        }
        return ChatActivityEnterView.O(this.N2, ((cw1) eVar).a(), eVar, charSequence);
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && J(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= o0) {
                return;
            }
            this.H1.getKeyboardList().B0(currentItemTop - o0, es7.Y3, k63.h);
        }
    }

    public final void N(int i) {
        int customActionBarColorKey;
        if (this.l3) {
            l22 l22Var = this.I1;
            if (l22Var == null) {
                l22Var = this.H1;
            }
            if ((l22Var instanceof s32) && (customActionBarColorKey = ((s32) l22Var).getCustomActionBarColorKey()) >= 0) {
                this.m3 = wtb.v0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        z25 z25Var = this.J4;
        if (z25Var.b != i) {
            z25Var.a(i);
            o1();
            p12 p12Var = this.e1;
            if (p12Var != null) {
                p12Var.invalidate();
            }
        }
    }

    public final int N0() {
        int i = this.g0;
        int i2 = this.h0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = pl.M(configuration.screenWidthDp);
            i2 = pl.M(configuration.screenHeightDp);
        }
        return pl.M(Math.min(i, i2) >= pl.M(600.0f) ? 58.0f : i > i2 ? 48.0f : 56.0f);
    }

    public final void O() {
        s12 s12Var = this.C2;
        if (s12Var == null) {
            return;
        }
        int childCount = s12Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            s12Var.getChildAt(i2);
        }
        boolean z = this.h3;
        int i3 = z ? wtb.Yg : wtb.j5;
        dy0 dy0Var = this.v2;
        stb stbVar = this.a;
        uub.X(dy0Var, i3, stbVar);
        int v0 = wtb.v0(z ? wtb.Yg : wtb.j5, stbVar);
        boolean z2 = (this.X3 && v0 == this.W3) ? false : true;
        this.X3 = true;
        this.W3 = v0;
        r7 r7Var = this.q2;
        if (z2) {
            r7Var.setIconColor(v0);
        }
        wtb.A1(wtb.v0(z ? wtb.Zg : wtb.I5, stbVar), r7Var.getBackground());
        int i4 = wtb.E8;
        r7Var.O(wtb.v0(i4, stbVar), false);
        r7Var.O(wtb.v0(i4, stbVar), true);
        r7Var.I(wtb.v0(wtb.G8, stbVar));
        r7 r7Var2 = this.s2;
        if (r7Var2 != null && z2) {
            r7Var2.setIconColor(v0);
        }
        r7 r7Var3 = this.u2;
        if (r7Var3 != null) {
            if (z2) {
                r7Var3.setIconColor(v0);
            }
            wtb.A1(wtb.v0(z ? wtb.Zg : wtb.I5, stbVar), r7Var3.getBackground());
        }
        u12 u12Var = this.N1;
        stb stbVar2 = u12Var.M;
        hw3 hw3Var = u12Var.a;
        int i5 = u12Var.L;
        if (i5 == 0) {
            hw3Var.setHintTextColor(wtb.v0(wtb.H6, stbVar2));
            int i6 = wtb.G6;
            hw3Var.setCursorColor(wtb.v0(i6, stbVar2));
            hw3Var.setTextColor(wtb.v0(i6, stbVar2));
        } else if (i5 == 2 || i5 == 3) {
            hw3Var.setHintTextColor(-1929379841);
            hw3Var.setTextColor(-1);
            hw3Var.setCursorColor(-1);
            hw3Var.setHandlesColor(-1);
            hw3Var.setHighlightColor(822083583);
            hw3Var.E = -1;
        } else {
            hw3Var.setHintTextColor(wtb.v0(wtb.t5, stbVar2));
            hw3Var.setTextColor(wtb.v0(wtb.j5, stbVar2));
        }
        u12Var.c.setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.Oe, stbVar2), PorterDuff.Mode.MULTIPLY));
        iw3 iw3Var = u12Var.d;
        if (iw3Var != null) {
            iw3Var.updateColors();
        }
        uub.l(s12Var, 21, wtb.A5, stbVar);
        int i7 = z ? wtb.Yg : wtb.j5;
        a aVar = this.g2;
        uub.l(aVar, 1, i7, stbVar);
        uub.l(aVar, 3, z ? wtb.Zg : wtb.I5, stbVar);
        uub.l(aVar, 5, z ? wtb.Yg : wtb.j5, stbVar);
        v1();
        int p0 = p0();
        wtb.A1(p0, this.r);
        this.f4 = p0;
        N(p0);
        this.d.invalidate();
        while (true) {
            l22[] l22VarArr = this.F1;
            if (i >= l22VarArr.length) {
                H();
                return;
            }
            l22 l22Var = l22VarArr[i];
            if (l22Var != null) {
                l22Var.i();
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (u87.d3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(boolean z) {
        boolean z2;
        e eVar = this.k1;
        if (eVar == null || !(eVar instanceof cw1)) {
            return;
        }
        cw1 cw1Var = (cw1) eVar;
        ow3 ow3Var = this.h1 ? this.Y1 : this.N1;
        String obj = ow3Var != null ? ow3Var.getText().toString() : null;
        if (this.L2 == null) {
            l22 l22Var = this.H1;
            z2 = true;
            if (l22Var != null) {
            }
            if (r64.g(this.N2).e(obj, cw1Var.w8) <= 0) {
                u87 u87Var = cw1Var.F5;
                if (u87Var != null) {
                }
            }
            this.x0.a(z2, z);
            if (z2 || !w0()) {
            }
            T0(false, z);
            return;
        }
        z2 = false;
        this.x0.a(z2, z);
        if (z2) {
        }
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        g22 g22Var = this.d;
        if (g22Var != null) {
            g22Var.setVisibility(4);
        }
        Object obj = this.z2;
        if (obj != null) {
            this.z2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof nva) {
                ((nva) obj).d();
            }
        }
        K();
        l22 l22Var = this.j4;
        this.j4 = null;
        if (l22Var != null) {
            l22Var.z(false);
        }
        S();
        bra braVar = this.h2;
        if (braVar != null) {
            braVar.v(false);
        }
        this.q1 = null;
        this.y1 = null;
        this.r1 = null;
        this.s1 = null;
        this.t1 = null;
        this.u1 = null;
        this.v1 = null;
        this.C1 = null;
        this.A1 = null;
        this.z1 = null;
        this.B1 = null;
        this.x1 = null;
        int i = 0;
        while (true) {
            longSparseArray = this.G1;
            if (i >= longSparseArray.size()) {
                break;
            }
            s32 s32Var = (s32) longSparseArray.valueAt(i);
            if (s32Var != null) {
                ArrayList arrayList = this.n3;
                if (!arrayList.contains(s32Var)) {
                    arrayList.add(s32Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        V();
        int i2 = 1;
        while (true) {
            l22[] l22VarArr = this.F1;
            if (i2 >= l22VarArr.length) {
                break;
            }
            l22 l22Var2 = l22VarArr[i2];
            if (l22Var2 != null) {
                l22Var2.v();
                this.d.removeView(l22VarArr[i2]);
                l22VarArr[i2] = null;
            }
            i2++;
        }
        k1(false, false);
        super.d();
        if (this.D1) {
            this.D1 = false;
            this.E1 = 0.0f;
            e eVar = this.k1;
            if (eVar == null || eVar.getFragmentView() == null) {
                return;
            }
            View fragmentView = eVar.getFragmentView();
            WeakHashMap weakHashMap = knc.a;
            anc.c(fragmentView);
        }
    }

    public final void Q() {
        ss4.d(this.O1, zzb.B(this.v0.e, this.w0.e, ure.a(this.x0.e), this.V2 ? 0.0f : 1.0f));
    }

    public final void Q0() {
        g22 g22Var;
        K();
        this.L3 = false;
        if (g0() != null) {
            F(0);
        }
        t22 t22Var = this.o3;
        t22Var.a = 0;
        t22Var.b = 0;
        t22Var.c = 0;
        t22Var.d = 0;
        t22Var.e = 0;
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        this.z3 = j1(this.H1);
        l22 l22Var = this.u3;
        if (l22Var != null) {
            this.u3 = null;
            l22Var.H();
        }
        this.v3 = false;
        l22 l22Var2 = this.H1;
        if (l22Var2 != null) {
            l22Var2.E();
        }
        l22 l22Var3 = this.I1;
        if (l22Var3 != null && l22Var3 != this.H1) {
            l22Var3.E();
        }
        this.q3 = false;
        this.r3 = false;
        if (this.s3 && (g22Var = this.d) != null) {
            g22Var.removeCallbacks(this.t3);
        }
        this.s3 = false;
        u12 u12Var = this.N1;
        if (u12Var != null && this.G4 != null) {
            l1();
        }
        if (u12Var != null) {
            u12Var.s(false);
            u12Var.e();
        }
        x12 x12Var = this.Y1;
        if (x12Var != null) {
            x12Var.s(false);
            x12Var.e();
        }
    }

    public final void R() {
        z12 z12Var = this.R1;
        r12 r12Var = this.Q1;
        q12 q12Var = this.X1;
        if (q12Var == null || q12Var.getVisibility() != 0 || q12Var.getAlpha() == 0.0f) {
            r12Var.setTranslationY(0.0f);
            z12Var.setAlpha(1.0f);
            return;
        }
        float f = this.s0.e;
        float abs = Math.abs(pl.T1(-1.0f, 1.0f, f));
        z12Var.setAlpha(abs * abs * abs * abs);
        r12Var.setTranslationY(pl.T1(0.0f, ((q12Var.getTranslationY() + q12Var.getTop()) - r12Var.getTop()) + pl.M(8.0f), k63.j.getInterpolation(f)));
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.M2) {
            return false;
        }
        e eVar = this.k1;
        if (eVar instanceof cw1) {
            cw1 cw1Var = (cw1) eVar;
            TLRPC.Chat chat = cw1Var.e;
            if (cw1Var.i() != null || ((oe2.T(chat) && chat.megagroup) || !oe2.T(chat))) {
                ah7.s1(this.N2).Z3.edit().putBoolean("silent_" + cw1Var.a(), !z).commit();
            }
        }
        if (M(j0().getText())) {
            return true;
        }
        B();
        if (this.x0.f) {
            this.M2 = true;
            this.d3.t0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long k0 = k0();
        l22 l22Var = this.H1;
        return rj.Y(this.N2, k0, f0() + (l22Var != null ? l22Var.getSelectedItemsCount() : 1), new qic() { // from class: k12
            @Override // qic
            public final void a(Object obj) {
                x22 x22Var = x22.this;
                x22Var.M2 = true;
                x22Var.d3.t0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
        }
        bra braVar = this.h2;
        if (braVar == null || !braVar.N) {
            return;
        }
        braVar.w(true);
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.P3;
        rl1 rl1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(rl1Var);
            this.P3 = null;
        }
        if (!z || (eVar = this.k1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.P3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(rl1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v32 */
    public final void T() {
        float f;
        int i;
        boolean z;
        float f2;
        q12 q12Var;
        ?? r5;
        t12 t12Var;
        if (this.d == null || this.H1 == null || this.c4) {
            return;
        }
        yy yyVar = this.f3;
        yyVar.K = 0;
        RectF rectF = yyVar.A;
        RectF rectF2 = yyVar.y;
        int[] iArr = yyVar.b;
        float[] fArr = yyVar.k;
        yyVar.C = N0();
        uy uyVar = this.b;
        yyVar.a(uyVar.getWidth());
        yyVar.c = uyVar.getHeight();
        yyVar.d = this.d.getWidth();
        yyVar.e = this.d.getHeight();
        boolean z2 = this.l1;
        yyVar.f = z2 ? 0 : this.T.c;
        yyVar.g = this.T.e;
        int i2 = this.w;
        yyVar.h = i2;
        yyVar.i = this.d.getWidth() - i2;
        yyVar.j = q0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (yyVar.f + iArr[i3]) - yyVar.j;
        }
        l22 l22Var = this.I1;
        boolean z3 = l22Var != null && ((this.H1 instanceof q72) || (l22Var instanceof q72));
        yyVar.r = z3;
        yyVar.s = z3 ? this.i1 : 0.0f;
        r52 r52Var = this.i2;
        yyVar.l = r52Var != null ? r52Var.d : 0.0f;
        yyVar.a(this.g4);
        if (yyVar.m) {
            float f3 = yyVar.p;
            f = (pl.M(78.0f) * yyVar.o) + en4.z(fArr[1], f3, yyVar.n, f3);
        } else if (yyVar.r) {
            float f4 = fArr[0];
            f = en4.z(fArr[1], f4, yyVar.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = yyVar.l;
        yyVar.u = en4.z(0.0f, max, f5, max) - yyVar.t;
        yyVar.v = 1.0f - f5;
        int i4 = this.f4;
        yyVar.w = i4;
        yyVar.x = Color.alpha(i4) == 255 && !z2;
        int M = pl.M(7.0f);
        rectF2.setEmpty();
        yyVar.z = 0.0f;
        q12 q12Var2 = this.X1;
        if (q12Var2 == null || q12Var2.getVisibility() != 0 || q12Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float s0 = s0(yyVar) + q12Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(q12Var2.getX() + f6, s0 + f6, (q12Var2.getX() + q12Var2.getWidth()) - f6, (s0 + q12Var2.getHeight()) - f6);
            yyVar.z = q12Var2.getAlpha();
        }
        rectF.setEmpty();
        yyVar.B = 0.0f;
        r12 r12Var = this.B2;
        if (r12Var != null) {
            q12Var = q12Var2;
            z(yyVar, r12Var, r12Var.getY(), M, M, r12Var.getAlpha());
        } else {
            q12Var = q12Var2;
        }
        r12 r12Var2 = this.M1;
        if (r12Var2 != null && (t12Var = this.L1) != null && t12Var.getAlpha() > 0.0f) {
            z(yyVar, r12Var2, r12Var2.getY(), M + t12Var.getTop() + ((int) this.Z2), 0, r12Var2.getAlpha() * t12Var.getAlpha());
        }
        r12 r12Var3 = this.Q1;
        if (r12Var3 != null) {
            float f7 = (q12Var == null || q12Var.getVisibility() != 0 || q12Var.getAlpha() == 0.0f) ? 0.0f : this.s0.e;
            if (f7 < f2) {
                z(yyVar, r12Var3, r12Var3.getTop(), 0, 0, (f2 - f7) * r12Var3.getAlpha());
            }
        }
        vn vnVar = this.I2;
        if (vnVar != null) {
            int i5 = i;
            z(yyVar, vnVar, vnVar.getY(), i5 == true ? 1 : 0, i, vnVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        yyVar.a((int) this.a0);
        yyVar.D = Math.max(yyVar.f, yyVar.u - pl.M(f2));
        l22 l22Var2 = this.I1;
        if (l22Var2 == null || r52Var == null || r52Var.d != 0.0f) {
            l22Var2 = this.H1;
        }
        float f8 = this.H1.k() ? 0.0f : f2;
        l22 l22Var3 = this.I1;
        if (l22Var3 != null) {
            f8 = en4.z(l22Var3.k() ? 0.0f : f2, f8, yyVar.m ? yyVar.n : yyVar.r ? yyVar.s : f2, f8);
        }
        float M2 = pl.M(6.0f) + N0() + yyVar.f;
        if (!rectF2.isEmpty()) {
            M2 = en4.z(rectF2.bottom + pl.M(5.33f), M2, yyVar.z, M2);
        }
        yyVar.E = M2;
        yyVar.F = (l22Var2.l() || r52Var == null || !r52Var.h || !r52Var.g) ? 0.0f : r52Var.d;
        yyVar.G = rectF.isEmpty() ? yyVar.e : rectF.top - pl.M(9.0f);
        yyVar.H = yyVar.B * f8;
        l22 l22Var4 = this.H1;
        l22 l22Var5 = this.I1;
        yyVar.a(iArr[r5]);
        yyVar.a(iArr[z]);
        yyVar.a(yyVar.c);
        yyVar.a(yyVar.d);
        yyVar.a(yyVar.e);
        yyVar.a(yyVar.f);
        yyVar.a(yyVar.g);
        yyVar.a(yyVar.h);
        yyVar.a(yyVar.i);
        yyVar.a(yyVar.j);
        yyVar.a(fArr[r5]);
        yyVar.a(fArr[z]);
        yyVar.a(yyVar.l);
        yyVar.a(yyVar.m ? f2 : 0.0f);
        yyVar.a(yyVar.n);
        yyVar.a(yyVar.o);
        yyVar.a(yyVar.p);
        yyVar.a(yyVar.q);
        yyVar.a(yyVar.r ? f2 : 0.0f);
        yyVar.a(yyVar.s);
        yyVar.a(yyVar.t);
        yyVar.a(yyVar.u);
        yyVar.a(yyVar.v);
        yyVar.a(yyVar.w >>> 16);
        yyVar.a(yyVar.w & 65535);
        yyVar.a(yyVar.x ? f2 : 0.0f);
        yyVar.a(rectF2.left);
        yyVar.a(rectF2.top);
        yyVar.a(rectF2.right);
        yyVar.a(rectF2.bottom);
        yyVar.a(yyVar.z);
        yyVar.a(rectF.left);
        yyVar.a(rectF.top);
        yyVar.a(rectF.right);
        yyVar.a(rectF.bottom);
        yyVar.a(yyVar.B);
        yyVar.a(yyVar.C);
        yyVar.a(yyVar.D);
        yyVar.a(yyVar.E);
        yyVar.a(yyVar.F);
        yyVar.a(yyVar.G);
        yyVar.a(yyVar.H);
        boolean z4 = (l22Var4 == yyVar.M && l22Var5 == yyVar.N && yyVar.K == yyVar.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= yyVar.K) {
                    break;
                }
                if (Float.compare(yyVar.I[i6], yyVar.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = yyVar.J;
        yyVar.J = yyVar.I;
        yyVar.I = fArr2;
        yyVar.L = yyVar.K;
        yyVar.M = l22Var4;
        yyVar.N = l22Var5;
        if (z4) {
            yyVar.a++;
            this.c4 = z;
            try {
                I();
            } finally {
                this.c4 = r5;
            }
        }
    }

    public final void T0(boolean z, boolean z2) {
        this.s0.a(z, z2);
        ow3 j0 = j0();
        this.h1 = z;
        ow3 j02 = j0();
        final byte b = 1;
        final boolean z3 = this.M1.getTag() != null;
        l22 l22Var = this.H1;
        final boolean z4 = this.h1 && (l22Var == this.p1 || l22Var == this.w1);
        q12 q12Var = this.X1;
        t12 t12Var = this.L1;
        if (z2) {
            q12Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = q12Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            k63 k63Var = k63.h;
            duration.setInterpolator(k63Var).setUpdateListener(new a12(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: b12
                public final /* synthetic */ x22 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    x22 x22Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                x22Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                x22Var.X1.setVisibility(8);
                            }
                            x22Var.w1();
                            break;
                    }
                }
            }).start();
            t12Var.setVisibility(0);
            t12Var.animate().translationY((z4 || !z3) ? t12Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(k63Var).setUpdateListener(new a12(this, r3)).withEndAction(new Runnable(this) { // from class: b12
                public final /* synthetic */ x22 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r4;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    x22 x22Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                x22Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                x22Var.X1.setVisibility(8);
                            }
                            x22Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            q12Var.setVisibility((z4 && z3) ? 0 : 8);
            q12Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            t12Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            t12Var.setTranslationY((z4 || !z3) ? t12Var.getMeasuredHeight() : 0.0f);
            t12Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(pm.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        pl.e3(new tr0(this, b));
    }

    public final void U() {
        mc1 mc1Var = new mc1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = mc1Var;
        mc1Var.p(new vu2(this));
        g22 g22Var = this.d;
        g22Var.addView(this.G4, g22Var.indexOfChild(this.M1), sye.e(-1, -1, 83));
        mc1 mc1Var2 = this.G4;
        mc1Var2.getAdapter().c = false;
        mc1Var2.getAdapter().d = false;
        mc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        if (eVar instanceof cw1) {
            mc1Var2.getAdapter().n0 = false;
            cw1 cw1Var = (cw1) eVar;
            q57 adapter = mc1Var2.getAdapter();
            cw1Var.i();
            TLRPC.Chat chat = cw1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            mc1Var2.getAdapter().V(cw1Var.s8);
            mc1Var2.getAdapter().f0 = cw1Var.e != null;
        } else {
            mc1Var2.getAdapter().n0 = true;
            mc1Var2.getAdapter().V(null);
            mc1Var2.getAdapter().f0 = false;
        }
        mc1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void U0(int i, u87 u87Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (u87Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == u87Var && this.K2 == i) {
            return;
        }
        this.L2 = u87Var;
        if (u87Var != null && u87Var.A2()) {
            i = this.L2.J3() ? 2 : this.L2.V2() ? 1 : 0;
        }
        this.K2 = i;
        if (this.L2 != null) {
            this.W2 = 1;
            this.X2 = false;
        } else {
            this.W2 = -1;
            this.X2 = true;
        }
        this.E2.f();
        m1(0);
    }

    public final void V() {
        ArrayList arrayList = this.n3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            s32 s32Var = (s32) arrayList.get(size);
            if ((s32Var != this.H1 || this.N) && s32Var != this.I1) {
                arrayList.remove(size);
                s32Var.v();
                ViewParent parent = s32Var.getParent();
                g22 g22Var = this.d;
                if (parent == g22Var) {
                    g22Var.removeView(s32Var);
                }
            }
        }
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.E1;
        this.E1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        q52 q52Var = this.C1;
        if (q52Var != null) {
            q52Var.setSendTransitionProgress(f);
        }
        if (this.h) {
            i = Math.round((1.0f - f) * this.n);
        } else {
            i = 0;
        }
        this.f.setAlpha(i);
        this.b.invalidate();
    }

    public final void W(boolean z) {
        this.F4 = true;
        dismiss();
    }

    public final void W0(boolean z, boolean z2) {
        g22 g22Var;
        dn0 dn0Var = this.h4;
        if (dn0Var.f == z) {
            ua4 ua4Var = dn0Var.h;
            if (ua4Var != null && ua4Var.h) {
                return;
            }
            if (dn0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (g22Var = this.d) != null && g22Var.isAttachedToWindow();
        this.i4 = !z3;
        try {
            dn0Var.a(z, z3);
        } finally {
            this.i4 = false;
        }
    }

    public final void X() {
        qd qdVar = this.E4;
        if (qdVar != null) {
            this.E4 = null;
            qdVar.dismiss();
        }
        p82 p82Var = this.s1;
        if (p82Var != null) {
            qd qdVar2 = p82Var.x1;
            if (qdVar2 != null) {
                p82Var.x1 = null;
                qdVar2.dismiss();
            }
            e51 e51Var = p82Var.w1;
            if (e51Var != null && e51Var.isShowing()) {
                e51Var.X();
                e51Var.C0();
            }
        }
        p82 p82Var2 = this.t1;
        if (p82Var2 != null) {
            qd qdVar3 = p82Var2.x1;
            if (qdVar3 != null) {
                p82Var2.x1 = null;
                qdVar3.dismiss();
            }
            e51 e51Var2 = p82Var2.w1;
            if (e51Var2 != null && e51Var2.isShowing()) {
                e51Var2.X();
                e51Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().z(false, true);
        }
        ry1 ry1Var = this.m1;
        if (ry1Var != null) {
            this.m1 = null;
            ry1Var.f(false);
        }
        ly0 ly0Var = this.n1;
        if (ly0Var != null) {
            this.n1 = null;
            if (ly0Var.isShowing()) {
                ly0Var.dismiss();
            }
        }
        this.F4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.p0(false);
        }
        u12 u12Var = this.N1;
        if (u12Var != null) {
            pl.v1(u12Var.getEditText());
        }
        x12 x12Var = this.Y1;
        if (x12Var != null) {
            pl.v1(x12Var.getEditText());
        }
        d0();
        if (this.C4 != null) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = this.O;
            if (p1Var != null) {
                pl.r(p1Var);
                this.O = null;
            }
            this.P = false;
            c();
            if (!this.N) {
                this.N = true;
                DialogInterface.OnDismissListener onDismissListener = this.R;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                }
                p();
            }
            this.B4 = true;
            try {
                d();
            } finally {
                this.B4 = false;
            }
        }
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.v0(true);
        }
    }

    public final void X0(int i, boolean z) {
        if (this.L2 != null) {
            return;
        }
        this.W2 = i;
        this.X2 = z;
    }

    public final void Y(int i) {
        if (!this.N) {
            this.N = true;
            c();
            this.E = (byte) 2;
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            g22 g22Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(g22Var, (Property<g22, Float>) View.TRANSLATION_Y, pl.M(10.0f) + (g22Var != null ? g22Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, go.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(k63.g);
            this.y.addListener(new ry(this, b));
            es7.e().k(es7.j1, 512);
            this.y.start();
        }
        this.H1.x(i);
    }

    public final void Y0(String str) {
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.b2 = false;
        this.Q2 = false;
        this.B2.setVisibility(8);
        this.v2.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            x22 x22Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.v1 = (x22Var.Z1 == 0 || x22Var.G0) ? false : true;
        }
    }

    public final void Z(l22 l22Var) {
        q72 q72Var = this.w1;
        if (l22Var == q72Var) {
            q72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = q72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                q72Var.d0 = null;
            }
            q72Var.O.setAlpha(0.0f);
            q72Var.V = null;
            p72 p72Var = q72Var.M;
            ArrayList arrayList = p72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((o72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    n72 n72Var = (n72) arrayList2.get(i2);
                    eva evaVar = n72Var.s;
                    if (evaVar != null) {
                        evaVar.b(n72Var.O.z);
                        n72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            p72Var.c.clear();
            p72Var.h = new ArrayList();
            p72Var.d = new HashMap();
            p72Var.requestLayout();
            q72Var.f0();
        }
        l22Var.setVisibility(8);
        if (l22Var != this.p1) {
            ViewParent parent = l22Var.getParent();
            g22 g22Var = this.d;
            if (parent == g22Var) {
                g22Var.removeView(l22Var);
            }
        }
        l22Var.A();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(boolean z) {
        boolean z2;
        byte b = 1;
        byte b2 = 0;
        if (z) {
            e eVar = this.k1;
            if ((eVar instanceof cw1) && !((cw1) eVar).y()) {
                z2 = true;
                if (this.A4 == z2) {
                    if (z2) {
                        ah7.s1(this.N2).Q1().b();
                    }
                    this.A4 = z2;
                    ImageView imageView = this.C0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.E0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    k63 k63Var = k63.h;
                    scaleY.setInterpolator(k63Var).setDuration(420L).withEndAction(new h12(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(k63Var).setDuration(420L).withEndAction(new h12(this, z2, b)).start();
                    if (z2) {
                        pc pcVar = this.D0;
                        Objects.requireNonNull(pcVar);
                        imageView.postDelayed(new oc(pcVar, (byte) 1), 220L);
                        pc pcVar2 = this.F0;
                        Objects.requireNonNull(pcVar2);
                        imageView2.postDelayed(new oc(pcVar2, (byte) 1), 220L);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z2 = false;
        if (this.A4 == z2) {
        }
    }

    @Override // gy0
    public final void a() {
        this.H1.K();
        if (this.h2 != null) {
            n0();
        }
        pl.i2(qf6.M0(2131754917, "AccDescrAttachButton"));
        if (this.Q2 || this.P2) {
            return;
        }
        L();
    }

    public final void a0(int i) {
        this.b2 = true;
        this.B2.setVisibility(0);
        this.I0 = true;
        this.J0 = i;
        this.Z1 = (byte) 0;
        this.G0 = false;
        this.H0 = false;
        this.K0 = null;
        r7 r7Var = this.w2;
        if (r7Var != null) {
            this.v2.setTranslationY(0.0f);
            r7Var.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(long j, String str, boolean z, boolean z2) {
        boolean z3;
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        LongSparseArray longSparseArray = this.G1;
        byte b = 0;
        if (longSparseArray.get(j) != null && Objects.equals(str, ((s32) longSparseArray.get(j)).getStartCommand())) {
            s32 s32Var = (s32) longSparseArray.get(j);
            if (s32Var.S) {
                s32Var.S = false;
            }
            z3 = true;
            if (longSparseArray.get(j) != null) {
                ((s32) longSparseArray.get(j)).U.setSwipeOffsetAnimationDisallowed(z3);
                e1((l22) longSparseArray.get(j), -j, z2);
                if (z) {
                    s32 s32Var2 = (s32) longSparseArray.get(j);
                    TLRPC.User X1 = ah7.s1(s32Var2.Q).X1(Long.valueOf(s32Var2.L));
                    ArrayList<TLRPC.TL_attachMenuBot> arrayList = iw6.d0(s32Var2.Q).b.bots;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            tL_attachMenuBot = null;
                            break;
                        }
                        TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
                        i++;
                        tL_attachMenuBot = tL_attachMenuBot2;
                        if (tL_attachMenuBot.bot_id == s32Var2.L) {
                            break;
                        }
                    }
                    if (tL_attachMenuBot != null) {
                        pl.f3(new gz1(s32Var2, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? qf6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753123, X1.first_name) : qf6.a0("BotAttachMenuShortcatAddedSide", null, 2131753122, X1.first_name) : qf6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753124, X1.first_name), (byte) 11), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.k1;
        if (eVar instanceof cw1) {
            s32 s32Var3 = new s32(this, this.a, getContext());
            s32 s32Var4 = (s32) longSparseArray.get(j);
            if (s32Var4 != null) {
                ArrayList arrayList2 = this.n3;
                if (!arrayList2.contains(s32Var4)) {
                    arrayList2.add(s32Var4);
                }
            }
            longSparseArray.put(j, s32Var3);
            ((s32) longSparseArray.get(j)).setDelegate(new w12(this, s32Var3, str, j));
            cw1 cw1Var = (cw1) eVar;
            u87 replyingMessageObject = cw1Var.a0.getReplyingMessageObject();
            s32 s32Var5 = (s32) longSparseArray.get(j);
            long a = cw1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long j7 = cw1Var.j7();
            nx0 nx0Var = s32Var5.J;
            int i3 = this.N2;
            s32Var5.Q = i3;
            s32Var5.M = a;
            s32Var5.L = j;
            s32Var5.O = i2;
            s32Var5.P = j7;
            s32Var5.R = str;
            a8 a8Var = s32Var5.a0;
            if (a8Var != null) {
                iw6.d0(i3);
                a8Var.setVisibility(0);
            }
            z3 = true;
            nx0Var.setBotUser(ah7.s1(i3).X1(Long.valueOf(j)));
            nx0Var.p(i3, j);
            TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
            tL_messages_requestWebView.peer = ah7.s1(i3).j1(a);
            tL_messages_requestWebView.bot = ah7.s1(i3).o1(j);
            tL_messages_requestWebView.silent = false;
            tL_messages_requestWebView.platform = "android";
            if (a < 0 && (N0 = ah7.s1(i3).N0(-a)) != null && (peer = N0.default_send_as) != null) {
                tL_messages_requestWebView.send_as = ah7.s1(i3).m1(peer);
                tL_messages_requestWebView.flags |= TLObject.FLAG_13;
            }
            if (str != null) {
                tL_messages_requestWebView.start_param = str;
                tL_messages_requestWebView.flags |= 8;
            }
            if (i2 != 0) {
                dda.B(i3);
                TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                tL_inputReplyToMessage.reply_to_msg_id = i2;
                tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                if (j7 != 0) {
                    tL_inputReplyToMessage.monoforum_peer_id = ah7.s1(i3).j1(j7);
                    tL_messages_requestWebView.reply_to.flags |= 32;
                }
                tL_messages_requestWebView.flags |= 1;
            } else if (j7 != 0) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = ah7.s1(i3).j1(j7);
                tL_messages_requestWebView.flags |= 1;
            }
            JSONObject u = vx0.u(s32Var5.c, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_messages_requestWebView.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_messages_requestWebView.flags |= 4;
            }
            ConnectionsManager.getInstance(i3).sendRequest(tL_messages_requestWebView, new k32(s32Var5, i3, b));
            es7.f(i3).b(s32Var5, es7.z1);
            if (longSparseArray.get(j) != null) {
            }
        }
        z3 = true;
        if (longSparseArray.get(j) != null) {
        }
    }

    @Override // gy0
    public final boolean b() {
        return true;
    }

    public final void b0(c cVar) {
        String M0 = qf6.M0(2131752079, null);
        dy0 dy0Var = this.v2;
        dy0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        r7 r7Var = this.w2;
        if (r7Var != null) {
            dy0Var.setTranslationY(-pl.M(8.0f));
            r7Var.setVisibility(0);
            r7Var.setClickable(true);
            r7Var.setAlpha(1.0f);
            r7Var.setScaleX(1.0f);
            r7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof cw1) && oe2.V(((cw1) eVar).e)) {
            new c41(this.y2, this.a).f(ah7.s1(this.N2).n4.r1.f(), new gz1(this, eVar, (byte) 5)).j();
        }
    }

    @Override // xy
    public final void c() {
        d0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            nva nvaVar = this.R3;
            if (nvaVar != null) {
                nvaVar.d();
            }
            AnimatorSet animatorSet2 = this.S3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.E = (byte) 0;
        }
    }

    public final void c0(s22 s22Var, boolean z) {
        boolean z2;
        boolean z3 = this.Z1 != 0 || this.c2 || this.G0 || this.O0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            s22Var.c = qf6.M0(2131753943, null);
            s22Var.d = new tr0(this, b2);
            s22Var.e = (byte) 3;
        } else if (this.x2 || z3) {
            dy0 dy0Var = this.v2;
            s22Var.c = dy0Var != null ? dy0Var.getText() : null;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z3) {
                s22Var.d = new tr0(this, b);
                s22Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        s22Var.g = ((z4 || z) && this.x2 && this.Z1 == 0 && !this.c2) || (z4 && !this.G0 && !this.c2 && (!(this.Z1 == 0 && this.x2) && (this.P2 || this.Q2)));
        if (z4 && this.x2 && this.o1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.u0()) {
                z2 = true;
                s22Var.h = z2;
                s22Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
            }
        }
        z2 = false;
        s22Var.h = z2;
        s22Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
    }

    public final boolean c1(boolean z, boolean z2) {
        u12 u12Var;
        float f;
        int i;
        l22 l22Var;
        this.t0.a(z, true);
        r12 r12Var = this.M1;
        if (z == (r12Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.V1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        r12Var.setTag(z ? 1 : null);
        u12 u12Var2 = this.N1;
        if (u12Var2.getEditText().isFocused()) {
            j(u12Var2.getEditText());
        }
        u12Var2.m(true);
        this.Y1.m(true);
        r52 r52Var = this.i2;
        r12 r12Var2 = this.B2;
        r12 r12Var3 = this.Q1;
        if (z) {
            if (!this.O0) {
                r12Var.setVisibility(0);
            }
            r12Var3.setVisibility(0);
        } else if (this.b2 && !r52Var.f) {
            r12Var2.setVisibility(0);
        }
        l22 l22Var2 = this.H1;
        boolean z3 = (l22Var2 == this.p1 || l22Var2 == this.w1) && this.h1;
        q12 q12Var = this.X1;
        t12 t12Var = this.L1;
        z12 z12Var = this.R1;
        if (z2) {
            this.V1 = new AnimatorSet();
            if (z3) {
                q12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(r12Var, (Property<r12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(t12Var, (Property<t12, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                u12Var = u12Var2;
            } else {
                t12Var.setVisibility(0);
                u12Var = u12Var2;
                arrayList.add(ObjectAnimator.ofFloat(t12Var, (Property<t12, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(q12Var, (Property<q12, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(r12Var3, (Property<r12, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(r12Var3, (Property<r12, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(r12Var3, (Property<r12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property3, z ? 1.0f : 0.2f));
            if (r52Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(r12Var, (Property<r12, Float>) View.TRANSLATION_Y, z ? 0.0f : pl.M(48.0f)));
            } else if (this.b2) {
                arrayList.add(ObjectAnimator.ofFloat(r12Var2, (Property<r12, Float>) View.TRANSLATION_Y, z ? pl.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(r12Var2, (Property<r12, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new a12(this, b));
                arrayList.add(ofFloat);
            }
            this.V1.playTogether(arrayList);
            this.V1.setInterpolator(new DecelerateInterpolator());
            this.V1.setDuration(180L);
            this.V1.addListener(new y5(this, z, z3, b));
            this.V1.start();
            i = 0;
        } else {
            u12Var = u12Var2;
            r12Var.setAlpha(z ? 1.0f : 0.0f);
            t12Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                t12Var.setVisibility(0);
                f = 0.0f;
                t12Var.setTranslationY(0.0f);
            }
            r12Var3.setScaleX(z ? 1.0f : 0.2f);
            r12Var3.setScaleY(z ? 1.0f : 0.2f);
            r12Var3.setAlpha(z ? 1.0f : f);
            q12Var.setVisibility((z && z3) ? i : 8);
            q12Var.setAlpha((z && z3) ? 1.0f : f);
            z12Var.setScaleX(z ? 1.0f : 0.2f);
            z12Var.setScaleY(z ? 1.0f : 0.2f);
            if (r52Var.f) {
                r12Var.setTranslationY(z ? f : pl.M(48.0f));
            } else if (this.b2 && ((l22Var = this.H1) == null || l22Var.X())) {
                r12Var2.setTranslationY(z ? pl.M(84.0f) : f);
            }
            if (!z) {
                r12Var.setVisibility(4);
                r12Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.H1.getSelectedItemsCount());
        }
        z12Var.g(i, z2);
        z12Var.i(f0() + this.H1.getSelectedItemsCount(), this.L2 != null ? 0L : ah7.s1(this.N2).M1(k0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) u12Var.getLayoutParams();
        int max = Math.max(pl.M(48.0f), z12Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            u12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // xy
    public void d() {
        r22 r22Var = this.d3;
        if (r22Var == null || this.B4) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = new p1(this, (byte) 16);
            this.C4 = p1Var;
            r22Var.n(p1Var);
        }
    }

    public final void d0() {
        l22 l22Var;
        if (this.E == 1) {
            yy yyVar = this.f3;
            float f = yyVar.t;
            nva nvaVar = this.R3;
            if (nvaVar != null) {
                this.R3 = null;
                nvaVar.d();
            }
            AnimatorSet animatorSet = this.S3;
            if (animatorSet != null) {
                this.S3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            d22 d22Var = this.Q3;
            d22Var.getClass();
            d22Var.a(this, valueOf);
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            ko1 ko1Var = this.T3;
            this.T3 = null;
            if (ko1Var != null) {
                ko1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (l22Var = this.H1) == null) {
                yyVar.t = 0.0f;
                l22 l22Var2 = this.H1;
                if (l22Var2 != null) {
                    l22Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new tk(this, l22Var, (byte) 7));
            ofFloat.addListener(new v5(this, l22Var, (byte) 14));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(k63.f);
            this.U3 = ofFloat;
            ofFloat.start();
        }
    }

    public final void d1(l22 l22Var) {
        long j = this.f2;
        l92 l92Var = this.U0;
        if (l22Var == l92Var) {
            j = l92Var.L;
        } else if (l22Var == this.p1) {
            j = 1;
        } else if (l22Var == this.r1) {
            j = 3;
        } else if (l22Var == this.v1) {
            j = 4;
        } else if (l22Var == this.q1) {
            j = 5;
        } else if (l22Var == this.u1) {
            j = 6;
        } else if (l22Var == this.s1) {
            j = 9;
        } else if (l22Var == this.x1) {
            j = 10;
        } else if (l22Var == this.y1) {
            j = 11;
        } else if (l22Var == this.t1) {
            j = 12;
        } else if (l22Var == this.z1) {
            j = 14;
        } else if (l22Var == this.A1) {
            j = 13;
        } else if (l22Var == this.B1) {
            j = 16;
        } else if (l22Var == this.C1) {
            j = 17;
        }
        e1(l22Var, j, true);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != es7.T0 && i != es7.Z4 && i != es7.F1) {
            if (i == es7.i5) {
                this.L0 = ah7.s1(ygc.t0).H0();
            }
        } else {
            q22 q22Var = this.E2;
            if (q22Var != null) {
                q22Var.f();
            }
        }
    }

    @Override // xy, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        x12 x12Var;
        u12 u12Var;
        if (this.H1.w() || this.N) {
            return;
        }
        l22 l22Var = this.H1;
        q52 q52Var = this.C1;
        byte b = 0;
        boolean z = (l22Var != q52Var || q52Var == null || q52Var.W || q52Var.a1 == null) ? false : true;
        this.D1 = z;
        if (!z && (u12Var = this.N1) != null) {
            j(u12Var.getEditText());
        }
        if (!this.D1 && (x12Var = this.Y1) != null) {
            j(x12Var.getEditText());
        }
        e eVar = this.k1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        boolean z2 = this.F4;
        byte b2 = 14;
        stb stbVar = this.a;
        if (z2 || eVar == null || this.H1.getSelectedItemsCount() <= 0 || this.G0) {
            int i = 0;
            while (true) {
                l22[] l22VarArr = this.F1;
                if (i >= l22VarArr.length) {
                    break;
                }
                l22 l22Var2 = l22VarArr[i];
                if (l22Var2 != null && this.H1 != l22Var2) {
                    l22Var2.w();
                }
                i++;
            }
            pl.q3(this, mo2.o(wtb.v0(wtb.a7, stbVar), 0), true, new z02(this, b2));
            if (eVar != null) {
                pl.n3(this, eVar.isLightStatusBar());
            }
            this.i3 = false;
            super.dismiss();
            this.F4 = false;
            return;
        }
        if (this.D4) {
            return;
        }
        this.D4 = true;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, eVar.getParentActivity());
        String M0 = qf6.M0(2131751356, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131751357, null);
        alertDialog$Builder.j(qf6.M0(2131751363, null), new z02(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(qf6.M0(2131752562, null), new z02(this, b3));
        qdVar.setOnCancelListener(new bt0(this, b3));
        qdVar.O = new o1(this, b2);
        this.E4 = qdVar;
        qdVar.show();
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, stbVar);
        }
    }

    public final void e0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.N) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                pl.f3(new rt1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.A2 = false;
                return;
            }
        }
        u(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            pl.e3(new gz1(this, editTextBoldCursor, (byte) 6));
        }
    }

    public final void e1(l22 l22Var, long j, boolean z) {
        d72 d72Var;
        d72 d72Var2;
        int i;
        x22 x22Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (x22Var.z2 == null && x22Var.I1 == null && x22Var.V1 == null) {
            l22 l22Var2 = x22Var.H1;
            if (l22Var2 == l22Var) {
                l22Var2.V();
                return;
            }
            p82 p82Var = x22Var.t1;
            e eVar = x22Var.k1;
            if (l22Var == p82Var && !ygc.h(x22Var.N2).p()) {
                new dq8(eVar, 39, false).show();
                return;
            }
            x22Var.w0.a(j == 1, z);
            x22Var.y0.h(Long.valueOf(j), z);
            x22Var.H2 = false;
            x22Var.F2 = false;
            x22Var.J2 = 0.0f;
            x22Var.I2.setVisibility(8);
            RadialProgressView radialProgressView = x22Var.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            r12 r12Var = x22Var.B2;
            r12Var.setAlpha(1.0f);
            r12Var.setTranslationY(x22Var.J2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = x22Var.G1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((s32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            x22Var.f2 = j;
            s12 s12Var = x22Var.C2;
            int childCount = s12Var.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = s12Var.getChildAt(i3);
                float f2 = f;
                if (childAt instanceof n22) {
                    ((n22) childAt).b(true);
                } else if (childAt instanceof m22) {
                    ((m22) childAt).a(true);
                }
                i3++;
                f = f2;
            }
            float f3 = f;
            x22Var.I1 = l22Var;
            bra braVar = x22Var.h2;
            if (braVar != null) {
                braVar.v(false);
            }
            r52 r52Var = x22Var.i2;
            if (r52Var.d == f3) {
                x22Var.p1(x22Var.I1);
            }
            boolean z2 = x22Var.I1.q() != 0;
            if (r52Var.g != z2) {
                r52Var.g = z2;
                r52Var.a();
            }
            x22Var.S();
            x22Var.H1.B();
            l22 l22Var3 = x22Var.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
            if (l22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            x22Var.I1.T(x22Var.H1);
            x22Var.I1.setVisibility(0);
            x22Var.A(x22Var.I1);
            x22Var.K();
            if (l22Var.getParent() != null) {
                x22Var.d.removeView(x22Var.I1);
            }
            int indexOfChild = x22Var.d.indexOfChild(x22Var.H1);
            if (x22Var.I1.getParent() != x22Var.d) {
                O0(x22Var.I1);
                g22 g22Var = x22Var.d;
                l22 l22Var4 = x22Var.I1;
                if (l22Var4 != x22Var.u1) {
                    indexOfChild++;
                }
                g22Var.addView(l22Var4, indexOfChild, sye.c(-1.0f, -1));
            }
            tr0 tr0Var = new tr0(x22Var, (byte) 7);
            l22 l22Var5 = x22Var.H1;
            boolean z3 = l22Var5 instanceof q72;
            d22 d22Var = x22Var.j1;
            if (z3 || (x22Var.I1 instanceof q72)) {
                int max = Math.max(x22Var.I1.getWidth(), x22Var.H1.getWidth());
                l22 l22Var6 = x22Var.I1;
                if (l22Var6 instanceof q72) {
                    l22Var6.setTranslationX(max);
                    l22 l22Var7 = x22Var.H1;
                    if ((l22Var7 instanceof ChatAttachAlertPhotoLayout) && (d72Var2 = ((ChatAttachAlertPhotoLayout) l22Var7).e0) != null) {
                        d72Var2.setVisibility(4);
                    }
                } else {
                    x22Var.H1.setTranslationX(-max);
                    l22 l22Var8 = x22Var.I1;
                    if (l22Var8 == chatAttachAlertPhotoLayout && (d72Var = ((ChatAttachAlertPhotoLayout) l22Var8).e0) != null) {
                        d72Var.setVisibility(0);
                    }
                }
                x22Var.I1.setAlpha(1.0f);
                x22Var.H1.setAlpha(1.0f);
                l22 l22Var9 = x22Var.H1;
                if (z) {
                    d22Var.getClass();
                    d22Var.a(l22Var9, valueOf);
                    x22Var.d.getViewTreeObserver().addOnPreDrawListener(new ug1(x22Var, l22Var, tr0Var, (byte) 1));
                } else {
                    l22Var9.C(1.0f);
                    x22Var.I1.C(1.0f);
                    x22Var.H1.t();
                    x22Var.I1.t();
                    x22Var.d.invalidate();
                    l22 l22Var10 = x22Var.H1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    d22Var.getClass();
                    d22Var.a(l22Var10, valueOf2);
                    tr0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = x22Var.p2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    x22Var.p2 = null;
                }
                x22Var.S0 = false;
                if (r52Var.f) {
                    r52Var.f = false;
                    x22Var.u0.a(false, true);
                    if (x22Var.b2 && x22Var.M1.getTag() == null) {
                        r12Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        pl.n3(x22Var, eVar.isLightStatusBar());
                    }
                }
                x22Var.T();
                yy yyVar = x22Var.f3;
                yyVar.p = Math.max(yyVar.k[0], f3);
                yyVar.q = yyVar.u;
                yyVar.n = f3;
                yyVar.o = f3;
                yyVar.m = true;
                x22Var.I1.setAlpha(f3);
                l22 l22Var11 = x22Var.H1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(x22Var.H1, d22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(r52Var, r52.i, r52Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(k63.f);
                x22Var = this;
                animatorSet2.addListener(new c22(x22Var, yyVar, tr0Var, l22Var11, (byte) 0));
                x22Var.z2 = animatorSet2;
                l22 l22Var12 = x22Var.H1;
                d22Var.getClass();
                d22Var.a(l22Var12, valueOf);
                animatorSet2.start();
            } else {
                l22Var5.setAlpha(f3);
                tr0Var.run();
                x22Var.u1();
                x22Var.d.invalidate();
            }
            a aVar = x22Var.g2;
            if (aVar != null) {
                boolean z4 = l22Var instanceof s32;
                s32 s32Var = z4 ? (s32) l22Var : null;
                if (s32Var == null || !s32Var.i0) {
                    i = 0;
                    if (x22Var.l3) {
                        x22Var.l3 = false;
                        x22Var.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        x22Var.v1();
                        x22Var.B0();
                    }
                } else {
                    int customActionBarColorKey = s32Var.getCustomActionBarColorKey();
                    stb stbVar = x22Var.a;
                    int v0 = customActionBarColorKey >= 0 ? wtb.v0(customActionBarColorKey, stbVar) : s32Var.getCustomActionBarBackground();
                    boolean z5 = s32Var.l0;
                    x22Var.b1 = z5;
                    x22Var.m3 = v0;
                    x22Var.l3 = true;
                    qw0 qw0Var = new qw0();
                    qw0Var.c(qw0Var.a, z5 ? v0 : 0, stbVar);
                    qw0Var.c(qw0Var.b, z5 ? v0 : 0, stbVar);
                    aVar.updateColors();
                    qw0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (braVar != null) {
                        int a = qw0Var.a(wtb.G6);
                        braVar.setTitleColor(a);
                        i = 0;
                        braVar.c0(a, false);
                        braVar.b0(qw0Var.a(wtb.u8), false);
                        braVar.g0();
                    } else {
                        i = 0;
                    }
                    x22Var.N(v0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? pl.M(46.0f) : j == 4 ? pl.M(84.0f) : i);
            }
        }
    }

    public final int f0() {
        y87 y87Var;
        w87 w87Var;
        e eVar = this.k1;
        if (!(eVar instanceof cw1) || (y87Var = ((cw1) eVar).x5) == null || (w87Var = y87Var.b) == null) {
            return 0;
        }
        return w87Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        x22 x22Var;
        if (this.s1 == null) {
            x22Var = this;
            p82 p82Var = new p82(x22Var, getContext(), false, this.a, bool);
            x22Var.s1 = p82Var;
            x22Var.F1[1] = p82Var;
            p82Var.setDelegate(new z02(x22Var, (byte) 18));
        } else {
            x22Var = this;
        }
        x22Var.e1(x22Var.s1, 9L, z);
    }

    @Override // xy
    public final boolean g(Rect rect) {
        e eVar = this.k1;
        View fragmentView = eVar != null ? eVar.getFragmentView() : null;
        if (fragmentView == null || !fragmentView.isAttachedToWindow() || fragmentView.getWidth() <= 0) {
            return false;
        }
        int[] iArr = this.M3;
        fragmentView.getLocationOnScreen(iArr);
        View view = this.b;
        if (view.getWidth() <= 0) {
            view = fragmentView.getRootView();
        }
        int[] iArr2 = this.N3;
        view.getLocationOnScreen(iArr2);
        int i = iArr[0] - iArr2[0];
        rect.set(i, 0, fragmentView.getWidth() + i, view.getHeight());
        return true;
    }

    public final View[] g0() {
        r12 r12Var;
        r12 r12Var2;
        r12 r12Var3;
        vn vnVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr != null || (r12Var = this.M1) == null || (r12Var2 = this.Q1) == null || (r12Var3 = this.B2) == null || (vnVar = this.I2) == null || (radialProgressView = this.G2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {r12Var, r12Var2, r12Var3, vnVar, radialProgressView};
        this.p3 = viewArr2;
        return viewArr2;
    }

    public final void g1(int i) {
        t22 t22Var = this.o3;
        int i2 = t22Var.c - i;
        if (i2 > 0) {
            l22 l22Var = this.H1;
            RecyclerView keyboardList = l22Var != null ? l22Var.getKeyboardList() : null;
            if (keyboardList != null && keyboardList.isShown() && keyboardList.getLayoutManager() != null) {
                i2 = Math.min(i2, Math.max(0, keyboardList.canScrollVertically(1) ? (keyboardList.computeVerticalScrollRange() - keyboardList.computeVerticalScrollOffset()) - keyboardList.computeVerticalScrollExtent() : 0));
            }
            if (i2 > 0) {
                t22Var.c -= i2;
                this.d.requestLayout();
            }
        }
    }

    @Override // xy
    public final ArrayList h() {
        ArrayList<wub> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            l22[] l22VarArr = this.F1;
            if (i >= l22VarArr.length) {
                arrayList.add(new wub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.i5));
                return arrayList;
            }
            l22 l22Var = l22VarArr[i];
            if (l22Var != null && (themeDescriptions = l22Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        return eVar instanceof cw1 ? ((cw1) eVar).e : ah7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        this.v3 = false;
        l22 l22Var = this.u3;
        if (l22Var != null) {
            this.u3 = null;
            l22Var.H();
        }
        l22 l22Var2 = this.H1;
        if (l22Var2 == null) {
            return;
        }
        this.u3 = l22Var2;
        t22 t22Var = this.o3;
        int i = t22Var.a;
        int i2 = this.b0;
        if (i2 < 0) {
            i2 = this.T.g;
        }
        this.w3 = Math.max(i, Math.max(0, i2 - this.T.e));
        this.x3 = t22Var.a;
        this.y3 = z;
        if ((this.H1 instanceof s32) && !this.H2) {
            this.B2.setVisibility(z ? 8 : 0);
        }
        this.u3.I(z);
    }

    public final float i0() {
        return r3.getMeasuredHeight() - ((1.0f - this.M1.getAlpha()) * (r3.getMeasuredHeight() - pl.M(84.0f)));
    }

    public final void i1() {
        l22 l22Var;
        int i;
        if (this.N1 == null || this.Y1 == null || (l22Var = this.H1) == null) {
            return;
        }
        if (l22Var.getOwnEmojiPanelView() != null) {
            i = this.H1.p() ? this.H1.getOwnEmojiPadding() : 0;
        } else {
            ow3 j0 = j0();
            int emojiPadding = j0.e ? j0.getEmojiPadding() : 0;
            if (j0.N) {
                this.q3 = true;
            }
            i = emojiPadding;
        }
        py pyVar = this.H;
        if (i <= 0) {
            if (pyVar.w == 0 || this.r3) {
                return;
            }
            this.r3 = true;
            pyVar.i(this.q3 && !this.G);
            return;
        }
        this.q3 = false;
        if (pyVar.w != i || pyVar.s == 1 || this.r3) {
            this.r3 = false;
            pyVar.g(i);
            t0(r0());
        }
    }

    public final ow3 j0() {
        l22 l22Var;
        return (this.h1 && ((l22Var = this.H1) == this.p1 || l22Var == this.w1)) ? this.Y1 : this.N1;
    }

    public final long k0() {
        e eVar = this.k1;
        return eVar instanceof cw1 ? ((cw1) eVar).a() : this.a1;
    }

    public final void k1(boolean z, boolean z2) {
        l22 l22Var;
        this.u0.a(z, z2);
        r52 r52Var = this.i2;
        if (z != r52Var.f) {
            r52Var.f = z;
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.p2 = null;
            }
            r12 r12Var = this.B2;
            if (!z && this.b2 && this.M1.getTag() == null) {
                r12Var.setVisibility(0);
            }
            e eVar = this.k1;
            if (eVar != null) {
                if (z) {
                    pl.n3(this, mo2.h(wtb.v0(this.h3 ? wtb.kh : wtb.h5, this.a)) > 0.699999988079071d);
                } else {
                    pl.n3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.b2 && ((l22Var = this.H1) == null || l22Var.X())) {
                    r12Var.setVisibility(4);
                }
                r52Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.p2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - r52Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(r52Var, r52.i, z ? 1.0f : 0.0f));
            this.p2.playTogether(arrayList);
            this.p2.addListener(new y7((byte) 15, (Object) this, z));
            this.p2.setInterpolator(k63.g);
            this.p2.setDuration(220L);
            this.p2.start();
        }
    }

    public final int l0() {
        q12 q12Var;
        int N0 = N0() + pl.M(7.0f);
        return (!this.h1 || (q12Var = this.X1) == null || q12Var.getVisibility() != 0 || q12Var.getAlpha() <= 0.0f) ? N0 : pl.W1(q12Var.getAlpha(), N0, q12Var.getMeasuredHeight() + pl.M(11.0f) + pl.M(1.0f) + m0());
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.P1;
        u12 u12Var = this.N1;
        u12Var.getLocationOnScreen(iArr);
        if (this.G4 != null) {
            l22 l22Var = this.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if ((l22Var == chatAttachAlertPhotoLayout || l22Var == this.w1) && this.h1) {
                q12 q12Var = this.X1;
                alpha = (q12Var.getAlpha() * q12Var.getMeasuredHeight()) + (q12Var.getY() - this.G4.getTop());
            } else {
                alpha = (-u12Var.getHeight()) - this.o3.a;
            }
            if (Math.abs(this.G4.getTranslationY() - alpha) > 0.5f) {
                this.G4.setTranslationY(alpha);
                this.G4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                }
            }
        }
        R();
    }

    public final int m0() {
        return (pl.M(6.0f) + (pl.M(23.0f) + ((N0() / 2) - pl.M(1.0f)))) - pl.M(11.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r6.c2 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r6.x2 == false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1(int i) {
        if (this.z2 == null) {
            int selectedItemsCount = this.H1.getSelectedItemsCount();
            z12 z12Var = this.R1;
            if (selectedItemsCount == 0) {
                z12Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    z12Var.g(selectedItemsCount, i != 0);
                    z12Var.a();
                } else {
                    z12Var.g(selectedItemsCount, true);
                    z12Var.a();
                }
            }
            this.H1.P(selectedItemsCount);
            P(i != 0);
            if (this.H1 == this.p1 && ((this.k1 instanceof cw1) || this.Z1 != 0 || this.c2)) {
                if (selectedItemsCount == 0) {
                    if (!this.x2) {
                        if (this.Z1 == 0) {
                        }
                    }
                    this.x2 = (selectedItemsCount == 0 && this.Z1 == 0 && !this.c2) ? false : true;
                }
            }
            E(true);
            r1(i != 0);
            u87 u87Var = this.L2;
            long M1 = (u87Var == null || u87Var.q5()) ? ah7.s1(this.N2).M1(k0()) : 0L;
            l22 l22Var = this.H1;
            z12Var.i(f0() + (l22Var != null ? l22Var.getSelectedItemsCount() : 0), M1, true);
            u12 u12Var = this.N1;
            if (u12Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) u12Var.getLayoutParams();
                int max = Math.max(pl.M(48.0f), z12Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    u12Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final kra n0() {
        if (this.d == null) {
            return null;
        }
        if (this.k2 == null) {
            kra kraVar = new kra(getContext());
            this.k2 = kraVar;
            this.d.addView(kraVar, sye.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            ow3 ow3Var = i == 0 ? this.N1 : this.Y1;
            s44 emojiView = ow3Var != null ? ow3Var.getEmojiView() : null;
            if (emojiView != null && emojiView.getVisibility() == 0) {
                float top = f <= ((float) this.T.e) ? r2 - emojiView.getTop() : Math.max(0.0f, (this.d.getHeight() - f) - emojiView.getTop());
                if (emojiView.getTranslationY() != top) {
                    emojiView.setTranslationY(top);
                    this.d.invalidate();
                }
            }
            i++;
        }
    }

    public final int o0(l22 l22Var) {
        int q0 = (q0() + l22Var.getButtonsHideOffset()) - pl.M(13.0f);
        return l22Var == this.p1 ? Math.min(q0, l0()) : q0;
    }

    public final void o1() {
        l25 l25Var = this.d1;
        if (l25Var != null) {
            l25Var.updateColors();
            l25Var.invalidateSelf();
        }
        l25 l25Var2 = this.c1;
        if (l25Var2 != null) {
            l25Var2.updateColors();
            l25Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i >= arrayList.size()) {
                return;
            }
            ((l25) arrayList.get(i)).updateColors();
            ((l25) arrayList.get(i)).invalidateSelf();
            i++;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        bra braVar;
        if (this.T0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        if (this.j2 && (braVar = this.h2) != null && braVar.R()) {
            return;
        }
        a aVar = this.g2;
        if (aVar.o0) {
            aVar.r(true);
            return;
        }
        if (this.H1.r()) {
            return;
        }
        if (j0() == null || !j0().e) {
            super.onBackPressed();
        } else {
            j0().m(true);
        }
    }

    @Override // xy, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.k1;
        if (eVar != null) {
            pl.n3(this, eVar.isLightStatusBar());
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.H1.Q(i)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.add(this.T0);
        }
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.remove(this.T0);
        }
    }

    public final int p0() {
        boolean z = this.h3;
        stb stbVar = this.a;
        if (z) {
            return wtb.v0(wtb.kh, stbVar);
        }
        boolean b = stbVar != null ? stbVar.b() : wtb.I.o();
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            xa6 xa6Var = (xa6) it.next();
            long longValue = ((Long) xa6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += xa6Var.c();
            }
        }
        return mo2.f(yze.a(f, 0.0f, 1.0f), wtb.v0(wtb.h5, stbVar), wtb.v0(b ? wtb.a7 : wtb.i5, stbVar));
    }

    public final void p1(l22 l22Var) {
        bra braVar;
        boolean z = l22Var == null || l22Var.a0();
        r52 r52Var = this.i2;
        if (r52Var != null && r52Var.h != z) {
            r52Var.h = z;
            r52Var.a();
        }
        if (this.j2 != z) {
            this.j2 = z;
            if (!z && (braVar = this.h2) != null) {
                braVar.v(false);
            }
            this.g2.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    @Override // xy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        float c;
        g22 g22Var;
        float a;
        int i;
        int i2;
        if (this.d == null || g0() == null || this.H1 == null) {
            return;
        }
        py pyVar = this.H;
        ua4 ua4Var = pyVar.a;
        cjc cjcVar = pyVar.d;
        float f = (ua4Var.h && pyVar.s != 1 && this.T.g == 0) ? cjcVar.d.a : pyVar.w;
        boolean z = this.W;
        int i3 = this.b0;
        if (z) {
            if (i3 < 0) {
                i3 = this.T.g;
            }
            float max = Math.max(i3, f);
            float f2 = this.X;
            c = ((max - f2) * this.Y) + f2;
        } else if (i3 >= 0) {
            c = Math.max(i3, f);
        } else if (Build.VERSION.SDK_INT < 30) {
            c = cjcVar.d.a;
        } else {
            if (pyVar.E != null && pyVar.H > 0) {
                float f3 = this.T.g;
                float f4 = pyVar.G;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(pyVar.w, cjcVar.d.a));
                }
            }
            c = pyVar.c();
        }
        this.a0 = c;
        int max2 = Math.max(0, Math.round(c) - this.T.e);
        F(max2);
        n1(c);
        l1();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null && this.H1 == chatAttachAlertPhotoLayout) {
            chatAttachAlertPhotoLayout.k0();
        }
        int max3 = Math.max(0, r0() - this.T.e);
        t22 t22Var = this.o3;
        boolean z2 = t22Var.e == 0 && max3 > 0;
        t22Var.e = max3;
        l22 l22Var = this.H1;
        RecyclerView keyboardList = (max3 <= 0 || !J(l22Var)) ? null : l22Var.getKeyboardList();
        RecyclerView recyclerView = this.J3;
        if (recyclerView != keyboardList) {
            y yVar = this.K3;
            if (recyclerView != null) {
                recyclerView.u0(yVar);
            }
            this.J3 = keyboardList;
            if (keyboardList != null) {
                keyboardList.j(yVar);
            }
        }
        if (z2 && this.E3 == null && !this.S0 && this.I1 == null && this.z2 == null && J(l22Var)) {
            int currentItemTop = l22Var.getCurrentItemTop();
            int o0 = o0(l22Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                RecyclerView keyboardList2 = l22Var.getKeyboardList();
                keyboardList2.G0();
                this.E3 = keyboardList2;
                this.F3 = currentItemTop;
                this.G3 = o0;
                this.H3 = Math.max(1, max3 - max2);
                this.I3 = max2;
                this.D3 = false;
                t1();
                if (!k() && !pyVar.a.h && Math.abs(this.a0 - r0()) < 1.0f) {
                    int i4 = this.G3;
                    if (currentItemTop <= i4) {
                        this.E3 = null;
                    } else {
                        this.D3 = true;
                        keyboardList2.B0(currentItemTop - i4, es7.Y3, k63.h);
                    }
                    if (this.u3 != null) {
                        if (!this.y3 || (i = this.w3) <= (i2 = this.x3)) {
                            int i5 = this.w3;
                            a = i5 > 0 ? yze.a(max2 / i5, 0.0f, 1.0f) : x0() ? 1.0f : 0.0f;
                        } else {
                            a = yze.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        l22 l22Var2 = this.u3;
                        int i6 = this.b0;
                        if (i6 < 0) {
                            i6 = this.T.g;
                        }
                        l22Var2.F(a, Math.max(0, i6 - this.T.e) - t22Var.a);
                    }
                    int r0 = r0();
                    t0(r0);
                    if (this.v3 && (g22Var = this.d) != null && !g22Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - r0) >= 1.0f) {
                    }
                    t0(r0);
                    if (pyVar.w == 0) {
                        boolean z3 = this.r3;
                        ow3 ow3Var = this.Y1;
                        ow3 ow3Var2 = this.N1;
                        if (z3) {
                            if (ow3Var2 != null) {
                                ow3Var2.e();
                            }
                            if (ow3Var != null) {
                                ow3Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            ow3 ow3Var3 = i7 == 0 ? ow3Var2 : ow3Var;
                            if (ow3Var3 != null && ow3Var3.getEmojiView() != null && ow3Var3.getEmojiView().getVisibility() != 8 && !ow3Var3.e && !ow3Var3.N) {
                                ow3Var3.k();
                                ow3Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(r0);
                    if (this.G) {
                        int i8 = t22Var.d;
                        int i9 = this.T.g;
                        if (i8 != i9) {
                            t22Var.d = i9;
                            this.d.requestLayout();
                            if ((this.H1 instanceof s32) && !this.H2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.G1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((s32) longSparseArray.valueAt(i10)).setMeasureOffsetY(pl.M(84.0f));
                                    i10++;
                                }
                            }
                            l22 l22Var3 = this.H1;
                            if (l22Var3 != null) {
                                View findFocus = l22Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    l22 l22Var4 = this.u3;
                    if (l22Var4 != null) {
                        this.u3 = null;
                        l22Var4.H();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.E3;
        if (recyclerView2 != null && !this.D3) {
            if (l22Var != null && l22Var.getKeyboardList() == recyclerView2 && this.I1 == null && recyclerView2.H) {
                int currentItemTop2 = l22Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.G3;
                        if (currentItemTop2 <= i11) {
                            this.E3 = null;
                        } else {
                            this.D3 = true;
                            recyclerView2.B0(currentItemTop2 - i11, es7.Y3, k63.h);
                        }
                    } else {
                        float a2 = yze.a((max2 - this.I3) / this.H3, 0.0f, 1.0f);
                        int round = Math.round(pl.W1(a2, this.F3, this.G3));
                        if (currentItemTop2 > round) {
                            recyclerView2.scrollBy(0, currentItemTop2 - round);
                        }
                        if (a2 >= 1.0f) {
                            this.E3 = null;
                        }
                    }
                }
            } else {
                this.E3 = null;
            }
        }
        if (this.u3 != null) {
        }
        int r02 = r0();
        t0(r02);
        if (this.v3) {
            this.d.requestLayout();
        }
        if (k()) {
        }
    }

    public final int q0() {
        q12 q12Var = this.X1;
        return r0 + (q12Var != null ? (int) (q12Var.getAlpha() * q12Var.getMeasuredHeight()) : 0);
    }

    public final void q1(l22 l22Var, int i) {
        int currentItemTop;
        l22 l22Var2;
        if (l22Var == null || (currentItemTop = l22Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (l22Var == this.H1) {
            this.Y3 = currentItemTop;
            RecyclerView recyclerView = this.E3;
            if (recyclerView != null && (currentItemTop <= this.G3 || (this.D3 && recyclerView.getScrollState() == 0))) {
                this.E3 = null;
                this.D3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) l22Var.getLayoutParams();
        int A = a10.A(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        l22 l22Var3 = this.H1;
        char c = l22Var3 == l22Var ? (char) 0 : (char) 1;
        if ((l22Var3 instanceof q72) || (this.I1 instanceof q72)) {
            Object obj = this.z2;
            if ((obj instanceof nva) && ((nva) obj).f) {
                z = true;
            }
        }
        int[] iArr = this.f3.b;
        if (iArr[c] != A || z) {
            iArr[c] = A;
            this.d.invalidate();
        }
        if (i == 0 || l22Var != (l22Var2 = this.H1)) {
            return;
        }
        RecyclerView keyboardList = l22Var2 != null ? l22Var2.getKeyboardList() : null;
        if (keyboardList == null || keyboardList.getScrollState() == 0 || k() || this.o3.c <= r0()) {
            return;
        }
        g1(r0());
    }

    public final int r0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        return Math.max(i, this.H.w);
    }

    public final void r1(boolean z) {
        pl7 pl7Var;
        if (this.p1 == null || (pl7Var = this.r2) == null) {
            return;
        }
        boolean z2 = !ChatAttachAlertPhotoLayout.h0();
        pl7Var.e = z2;
        if (!z) {
            pl7Var.f.a(z2);
        }
        pl7Var.invalidateSelf();
        E(true);
    }

    public final float s0(yy yyVar) {
        float N0 = N0() - ((r0 - pl.M(46.0f)) / 2.0f);
        return Math.max(N0, (yyVar.u - this.X1.getTop()) + pl.T1(pl.W1(this.g4, pl.M(13.0f), m0()) + pl.M(9.0f), N0 - pl.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        l22 l22Var = this.p1;
        if (!z) {
            d1(l22Var);
            return;
        }
        if (this.N0) {
            if (this.w1 == null) {
                Context context = getContext();
                stb stbVar = this.z0;
                if (stbVar == null) {
                    stbVar = this.a;
                }
                q72 q72Var = new q72(this, stbVar, context);
                q72Var.P = 0.0f;
                q72Var.Q = 0.0f;
                q72Var.R = 0.0f;
                q72Var.S = 0.0f;
                q72Var.T = 0.0f;
                q72Var.U = 0.0f;
                q72Var.V = null;
                q72Var.W = false;
                q72Var.b0 = 0.0f;
                q72Var.f0 = false;
                q72Var.h0 = TLObject.FLAG_31;
                q72Var.i0 = false;
                x22 x22Var = q72Var.d;
                q72Var.j0 = !x22Var.o();
                q72Var.J = stbVar;
                q72Var.n = true;
                q72Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                q72Var.O = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = wtb.j5;
                stb stbVar2 = q72Var.c;
                uub.X(textView, i, stbVar2);
                textView.setText(qf6.M0(2131753943, null));
                textView.setTypeface(pl.o());
                textView.setCompoundDrawablePadding(pl.M(4.0f));
                textView.setPadding(0, 0, pl.M(10.0f), 0);
                textView.setAlpha(0.0f);
                su suVar = new su(q72Var, context, stbVar2, (byte) 10);
                q72Var.K = suVar;
                suVar.setAdapter(new wr(q72Var, (byte) 3));
                w86 w86Var = new w86(1, false);
                q72Var.L = w86Var;
                suVar.setLayoutManager(w86Var);
                suVar.setClipChildren(false);
                suVar.setClipToPadding(false);
                suVar.setOverScrollMode(2);
                suVar.setVerticalScrollBarEnabled(false);
                p72 p72Var = new p72(q72Var, context);
                q72Var.M = p72Var;
                p72Var.setClipToPadding(true);
                p72Var.setClipChildren(true);
                q72Var.addView(suVar, sye.c(-1.0f, -1));
                q72Var.setBlur3Capture(suVar);
                q72Var.e0 = x22Var.p1;
                p72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q72Var.e0;
                p72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                p72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                p72Var.c();
                UndoView undoView = new UndoView(context, null, false, x22Var.z0);
                q72Var.N = undoView;
                undoView.setEnterOffsetMargin(pl.M(32.0f));
                q72Var.addView(undoView, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                q72Var.c0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.w1 = q72Var;
                q72Var.bringToFront();
            }
            l22 l22Var2 = this.H1;
            q72 q72Var2 = this.w1;
            if (l22Var2 != q72Var2) {
                l22Var = q72Var2;
            }
            d1(l22Var);
        }
    }

    @Override // xy, android.app.Dialog
    public final void show() {
        super.show();
        this.M2 = false;
        E(true);
        H();
        if (this.l3) {
            this.l3 = false;
            this.b1 = false;
            a aVar = this.g2;
            aVar.updateColors();
            aVar.invalidate();
            v1();
            B0();
        }
    }

    public final void t0(int i) {
        t22 t22Var = this.o3;
        if (i > t22Var.c) {
            t22Var.c = i;
            g22 g22Var = this.d;
            if (g22Var != null) {
                g22Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        l22 l22Var = this.H1;
        if (l22Var == null || this.i2 == null || this.Y3 == Integer.MAX_VALUE || this.f3.m) {
            return;
        }
        l22 l22Var2 = this.I1;
        if (l22Var2 == null || !((l22Var instanceof q72) || (l22Var2 instanceof q72))) {
            this.Z3 = q0();
            if (this.E3 == null) {
                if (ep9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
                    z = false;
                    this.S0 = z;
                    k1(z, true);
                }
            }
            z = true;
            this.S0 = z;
            k1(z, true);
        }
    }

    public final void u0() {
        ow3 j0;
        this.L3 = true;
        K();
        g22 g22Var = this.d;
        View findFocus = g22Var != null ? g22Var.findFocus() : null;
        if (findFocus != null && this.G) {
            j(findFocus);
        }
        l22 l22Var = this.H1;
        if ((l22Var == null || !l22Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        q12 q12Var = this.X1;
        if (q12Var == null) {
            return;
        }
        q12Var.setTranslationY(s0(this.f3));
        if (this.h1) {
            l1();
        }
        R();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0233 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0() {
        TLRPC.User user;
        TLRPC.Chat chat;
        boolean z;
        x22 x22Var;
        f54 f54Var;
        d72 d72Var;
        cw4 cw4Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        l22 l22Var;
        l22 l22Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        r52 r52Var = this.i2;
        r12 r12Var = this.B2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = this.p1;
        if (!isShowing) {
            Object obj = this.z2;
            if (obj != null) {
                this.z2 = null;
                if (obj instanceof Animator) {
                    ((Animator) obj).cancel();
                } else if (obj instanceof nva) {
                    ((nva) obj).d();
                }
            }
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                this.p2 = null;
                animatorSet.cancel();
            }
            this.i4 = true;
            try {
                this.h4.a(false, false);
                this.i4 = false;
                ValueAnimator valueAnimator = this.A3;
                if (valueAnimator != null) {
                    this.A3 = null;
                    valueAnimator.cancel();
                }
                K();
                nva nvaVar = this.R3;
                if (nvaVar != null) {
                    this.R3 = null;
                    nvaVar.d();
                }
                AnimatorSet animatorSet2 = this.S3;
                if (animatorSet2 != null) {
                    this.S3 = null;
                    animatorSet2.cancel();
                }
                l22 l22Var3 = this.I1;
                if (l22Var3 != null) {
                    this.I1 = null;
                    l22 l22Var4 = this.H1;
                    if (l22Var3 == chatAttachAlertPhotoLayout3) {
                        if (l22Var4 != null && l22Var4 != chatAttachAlertPhotoLayout3) {
                            Z(l22Var4);
                        }
                        this.H1 = chatAttachAlertPhotoLayout3;
                        this.s4 = true;
                    } else if (l22Var3 != l22Var4) {
                        Z(l22Var3);
                        if (this.H1 == chatAttachAlertPhotoLayout3) {
                            this.s4 = true;
                        }
                    }
                }
                l22 l22Var5 = this.H1;
                q72 q72Var = this.w1;
                if (l22Var5 == q72Var && q72Var != null) {
                    Z(q72Var);
                    this.H1 = chatAttachAlertPhotoLayout3;
                    this.s4 = true;
                }
                this.i1 = 0.0f;
                l22[] l22VarArr = {chatAttachAlertPhotoLayout3, this.w1};
                for (int i = 0; i < 2; i++) {
                    l22 l22Var6 = l22VarArr[i];
                    if (l22Var6 != null) {
                        l22Var6.setTranslationX(0.0f);
                        l22Var6.setTranslationY(0.0f);
                        l22Var6.setAlpha(1.0f);
                    }
                }
                S();
                bra braVar = this.h2;
                if (braVar != null) {
                    braVar.v(false);
                }
                if (r52Var != null) {
                    r52Var.f = false;
                    r52Var.b(0.0f);
                    if (r52Var.e != 0.0f) {
                        r52Var.e = 0.0f;
                        r52Var.a();
                    }
                }
                this.u0.a(false, false);
                this.g4 = 0.0f;
                l22 l22Var7 = this.j4;
                this.j4 = null;
                if (l22Var7 != null) {
                    l22Var7.z(false);
                }
                this.k4 = null;
                this.l4 = null;
                this.m4 = (byte) 0;
                this.n4 = 0;
                if (this.b2 && r12Var != null) {
                    r12Var.setVisibility(0);
                }
                this.S0 = false;
                this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.Z3 = TLObject.FLAG_31;
                yy yyVar = this.f3;
                yyVar.m = false;
                yyVar.r = false;
                yyVar.n = 0.0f;
                yyVar.o = 0.0f;
                yyVar.s = 0.0f;
                yyVar.t = 0.0f;
                int[] iArr = yyVar.b;
                iArr[0] = 0;
                iArr[1] = 0;
                this.D4 = false;
                this.F4 = false;
                this.i3 = false;
                if (this.H1 == chatAttachAlertPhotoLayout3 && !this.s4) {
                    E(false);
                }
                Q0();
            } catch (Throwable th) {
                this.i4 = false;
                throw th;
            }
        }
        this.W1 = 0L;
        this.R1.setEffect(0L);
        this.H2 = false;
        this.F2 = false;
        this.J2 = 0.0f;
        this.I2.setVisibility(8);
        RadialProgressView radialProgressView = this.G2;
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        r12Var.setAlpha(1.0f);
        r12Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.G1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((s32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.Z1;
        e eVar = this.k1;
        if (b != 2) {
            if (eVar instanceof cw1) {
                cw1 cw1Var = (cw1) eVar;
                chat = cw1Var.e;
                user = cw1Var.i();
            } else {
                long j = this.a1;
                int i3 = this.N2;
                if (j >= 0) {
                    user = ah7.s1(i3).X1(Long.valueOf(this.a1));
                    chat = null;
                } else if (j < 0) {
                    chat = ah7.s1(i3).M0(Long.valueOf(-this.a1));
                    user = null;
                }
            }
            z = eVar instanceof cw1;
            if ((z && this.Z1 != 2) || chat != null || user != null) {
                if (chat != null) {
                    this.P2 = oe2.p(chat);
                    this.Q2 = oe2.u(chat);
                    this.R2 = oe2.o(chat);
                    this.S2 = oe2.r(chat);
                    this.T2 = !oe2.V(chat) && oe2.r(chat);
                    this.U2 = oe2.q(chat);
                    this.O2 = oe2.l(chat);
                } else {
                    this.S2 = mhc.v(user) || mhc.D(user);
                    this.T2 = !z || ((cw1) eVar).h == null;
                }
            }
            if (this.H0) {
                this.P2 = true;
                this.Q2 = true;
            }
            if (this.V2) {
                this.S2 = false;
                this.T2 = false;
            }
            u12 u12Var = this.N1;
            if (z || this.Z1 == 2) {
                u12Var.setVisibility(this.X0 ? 0 : 4);
            }
            boolean z3 = this.Q2;
            boolean z4 = this.P2;
            boolean z5 = this.O2;
            x22Var = chatAttachAlertPhotoLayout3.d;
            f54Var = chatAttachAlertPhotoLayout3.T;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z3;
            chatAttachAlertPhotoLayout3.J0 = z4;
            chatAttachAlertPhotoLayout3.L0 = z5;
            d72Var = chatAttachAlertPhotoLayout3.e0;
            if (d72Var != null) {
                d72Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.e0.setEnabled(chatAttachAlertPhotoLayout3.H0);
            }
            chatAttachAlertPhotoLayout3.i1 = jx4.a().d;
            chatAttachAlertPhotoLayout3.j1 = null;
            pl.r(chatAttachAlertPhotoLayout3.k1);
            if (!((x22Var.k1 instanceof cw1) && x22Var.h0() == null) && x22Var.Z1 == 0) {
                fx4 fx4Var = chatAttachAlertPhotoLayout3.i1;
                chatAttachAlertPhotoLayout3.g1 = fx4Var != null ? fx4Var.e : null;
                if (chatAttachAlertPhotoLayout3.H0) {
                    f54Var.setText(qf6.M0(2131747898, null));
                    f54Var.a(0, 0, 0);
                } else {
                    TLRPC.Chat h0 = x22Var.h0();
                    f54Var.a(R.raw.media_forbidden, es7.f2, es7.f2);
                    if (oe2.P(7, h0)) {
                        f54Var.setText(qf6.M0(2131749306, null));
                    } else if (pl.D1(h0.banned_rights)) {
                        f54Var.setText(qf6.a0("AttachMediaRestrictedForever", null, 2131753940, new Object[0]));
                    } else {
                        f54Var.setText(qf6.a0("AttachMediaRestricted", null, 2131753941, qf6.v(h0.banned_rights.until_date)));
                    }
                }
            } else {
                fx4 fx4Var2 = chatAttachAlertPhotoLayout3.i1;
                chatAttachAlertPhotoLayout3.g1 = fx4Var2 == null ? null : chatAttachAlertPhotoLayout3.J0() ? fx4Var2.e : fx4Var2.f;
            }
            chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
            chatAttachAlertPhotoLayout3.o0();
            if (!PhotoViewer.r0().V0()) {
                ChatAttachAlertPhotoLayout.O1.a.clear();
            }
            chatAttachAlertPhotoLayout3.R0(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(qf6.M0(2131752195, null));
            chatAttachAlertPhotoLayout3.d.E(true);
            cw4Var = chatAttachAlertPhotoLayout3.g1;
            chatAttachAlertPhotoLayout3.f1 = cw4Var;
            if (cw4Var == null || chatAttachAlertPhotoLayout3.i1 != null) {
                chatAttachAlertPhotoLayout3.m1 = false;
                if (f54Var != null) {
                    f54Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.N0();
            u12Var.m(true);
            this.Y1.m(true);
            this.A2 = false;
            u(false, false);
            if (!this.P0 || this.Q0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.u1 == null) {
                    d62 d62Var = new d62(this, getContext(), this.a, (this.I0 || this.Q0 || this.V2) ? false : true);
                    this.u1 = d62Var;
                    this.F1[5] = d62Var;
                    b62 b62Var = this.v4;
                    if (b62Var != null) {
                        d62Var.setDelegate(b62Var);
                    } else {
                        d62Var.setDelegate(new z02(this, (byte) 12));
                    }
                }
                this.f2 = 5L;
                l22Var = this.u1;
            } else if (this.O0) {
                L0(false);
                l22Var = this.v1;
                this.f2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                u87 u87Var = this.L2;
                if (u87Var != null) {
                    int i4 = this.K2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.b2 = true;
                        if (u87Var.J3()) {
                            J0(false);
                            l22Var = this.r1;
                            this.f2 = 3L;
                        } else if (this.L2.V2()) {
                            L0(false);
                            l22Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            l22Var = this.r1;
                            this.f2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            l22Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                            l22Var = chatAttachAlertPhotoLayout;
                        }
                        this.b2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.b2 = this.Z1 == 0 && !this.c2;
                    this.f2 = 1L;
                }
                l22Var = chatAttachAlertPhotoLayout;
            }
            r12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == l22Var || this.s4) {
                S();
                l22Var2 = this.H1;
                if (l22Var2 != l22Var) {
                    this.d.removeView(l22Var2);
                    this.H1.B();
                    this.H1.setVisibility(8);
                    this.H1.A();
                }
                this.s4 = false;
                this.H1 = l22Var;
                this.J = true;
                if (l22Var.getParent() == null) {
                    O0(this.H1);
                    this.d.addView(this.H1, 0, sye.c(-1.0f, -1));
                }
                l22Var.setAlpha(1.0f);
                l22Var.setVisibility(0);
                l22Var.T(null);
                l22Var.U();
                p1(l22Var);
                z2 = l22Var.q() != 0;
                if (r52Var.g != z2) {
                    r52Var.g = z2;
                    r52Var.a();
                }
                E(false);
                T0(this.h1, false);
                E(true);
            }
            this.z3 = j1(this.H1);
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.H1 != chatAttachAlertPhotoLayout2) {
                chatAttachAlertPhotoLayout2.setCheckCameraWhenShown(true);
            }
            m1(0);
            this.E2.f();
            j0().setText("");
            this.D2.g1(0, 1000000);
        }
        user = null;
        chat = null;
        z = eVar instanceof cw1;
        if (z) {
            if (chat != null) {
            }
            if (this.H0) {
            }
            if (this.V2) {
            }
            u12 u12Var2 = this.N1;
            if (z) {
            }
            u12Var2.setVisibility(this.X0 ? 0 : 4);
            boolean z32 = this.Q2;
            boolean z42 = this.P2;
            boolean z52 = this.O2;
            x22Var = chatAttachAlertPhotoLayout3.d;
            f54Var = chatAttachAlertPhotoLayout3.T;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z32;
            chatAttachAlertPhotoLayout3.J0 = z42;
            chatAttachAlertPhotoLayout3.L0 = z52;
            d72Var = chatAttachAlertPhotoLayout3.e0;
            if (d72Var != null) {
            }
            chatAttachAlertPhotoLayout3.i1 = jx4.a().d;
            chatAttachAlertPhotoLayout3.j1 = null;
            pl.r(chatAttachAlertPhotoLayout3.k1);
            if (x22Var.k1 instanceof cw1) {
            }
            fx4 fx4Var3 = chatAttachAlertPhotoLayout3.i1;
            chatAttachAlertPhotoLayout3.g1 = fx4Var3 != null ? fx4Var3.e : null;
            if (chatAttachAlertPhotoLayout3.H0) {
            }
            chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
            chatAttachAlertPhotoLayout3.o0();
            if (!PhotoViewer.r0().V0()) {
            }
            chatAttachAlertPhotoLayout3.R0(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(qf6.M0(2131752195, null));
            chatAttachAlertPhotoLayout3.d.E(true);
            cw4Var = chatAttachAlertPhotoLayout3.g1;
            chatAttachAlertPhotoLayout3.f1 = cw4Var;
            if (cw4Var == null) {
            }
            chatAttachAlertPhotoLayout3.m1 = false;
            if (f54Var != null) {
            }
            chatAttachAlertPhotoLayout3.N0();
            u12Var2.m(true);
            this.Y1.m(true);
            this.A2 = false;
            u(false, false);
            if (this.P0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.u1 == null) {
            }
            this.f2 = 5L;
            l22Var = this.u1;
            r12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == l22Var) {
            }
            S();
            l22Var2 = this.H1;
            if (l22Var2 != l22Var) {
            }
            this.s4 = false;
            this.H1 = l22Var;
            this.J = true;
            if (l22Var.getParent() == null) {
            }
            l22Var.setAlpha(1.0f);
            l22Var.setVisibility(0);
            l22Var.T(null);
            l22Var.U();
            p1(l22Var);
            if (l22Var.q() != 0) {
            }
            if (r52Var.g != z2) {
            }
            E(false);
            T0(this.h1, false);
            E(true);
            this.z3 = j1(this.H1);
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.H1 != chatAttachAlertPhotoLayout2) {
            }
            m1(0);
            this.E2.f();
            j0().setText("");
            this.D2.g1(0, 1000000);
        }
        if (chat != null) {
        }
        if (this.H0) {
        }
        if (this.V2) {
        }
        u12 u12Var22 = this.N1;
        if (z) {
        }
        u12Var22.setVisibility(this.X0 ? 0 : 4);
        boolean z322 = this.Q2;
        boolean z422 = this.P2;
        boolean z522 = this.O2;
        x22Var = chatAttachAlertPhotoLayout3.d;
        f54Var = chatAttachAlertPhotoLayout3.T;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.H0 = z6;
        chatAttachAlertPhotoLayout3.I0 = z322;
        chatAttachAlertPhotoLayout3.J0 = z422;
        chatAttachAlertPhotoLayout3.L0 = z522;
        d72Var = chatAttachAlertPhotoLayout3.e0;
        if (d72Var != null) {
        }
        chatAttachAlertPhotoLayout3.i1 = jx4.a().d;
        chatAttachAlertPhotoLayout3.j1 = null;
        pl.r(chatAttachAlertPhotoLayout3.k1);
        if (x22Var.k1 instanceof cw1) {
        }
        fx4 fx4Var32 = chatAttachAlertPhotoLayout3.i1;
        chatAttachAlertPhotoLayout3.g1 = fx4Var32 != null ? fx4Var32.e : null;
        if (chatAttachAlertPhotoLayout3.H0) {
        }
        chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
        chatAttachAlertPhotoLayout3.o0();
        if (!PhotoViewer.r0().V0()) {
        }
        chatAttachAlertPhotoLayout3.R0(false);
        chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.O.setText(qf6.M0(2131752195, null));
        chatAttachAlertPhotoLayout3.d.E(true);
        cw4Var = chatAttachAlertPhotoLayout3.g1;
        chatAttachAlertPhotoLayout3.f1 = cw4Var;
        if (cw4Var == null) {
        }
        chatAttachAlertPhotoLayout3.m1 = false;
        if (f54Var != null) {
        }
        chatAttachAlertPhotoLayout3.N0();
        u12Var22.m(true);
        this.Y1.m(true);
        this.A2 = false;
        u(false, false);
        if (this.P0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.u1 == null) {
        }
        this.f2 = 5L;
        l22Var = this.u1;
        r12Var.setVisibility(this.b2 ? 0 : 8);
        if (this.H1 == l22Var) {
        }
        S();
        l22Var2 = this.H1;
        if (l22Var2 != l22Var) {
        }
        this.s4 = false;
        this.H1 = l22Var;
        this.J = true;
        if (l22Var.getParent() == null) {
        }
        l22Var.setAlpha(1.0f);
        l22Var.setVisibility(0);
        l22Var.T(null);
        l22Var.U();
        p1(l22Var);
        if (l22Var.q() != 0) {
        }
        if (r52Var.g != z2) {
        }
        E(false);
        T0(this.h1, false);
        E(true);
        this.z3 = j1(this.H1);
        chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
        if (this.H1 != chatAttachAlertPhotoLayout2) {
        }
        m1(0);
        this.E2.f();
        j0().setText("");
        this.D2.g1(0, 1000000);
    }

    public final void v1() {
        bra braVar = this.h2;
        if (braVar == null) {
            return;
        }
        boolean z = this.h3;
        int i = z ? wtb.Yg : wtb.j5;
        stb stbVar = this.a;
        int v0 = wtb.v0(i, stbVar);
        braVar.setTitleColor(v0);
        braVar.c0(v0, false);
        braVar.b0(wtb.v0(z ? wtb.Zg : wtb.I5, stbVar), false);
        braVar.updateColors();
    }

    public final boolean w0() {
        if (!this.h1) {
            return false;
        }
        l22 l22Var = this.H1;
        return l22Var == this.p1 || l22Var == this.w1;
    }

    public final void w1() {
        u1();
        this.y2.invalidate();
        this.X1.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.k0();
        }
        l1();
        R();
    }

    public final boolean x0() {
        int i = this.b0;
        if (i < 0) {
            i = this.T.g;
        }
        return i > pl.M(20.0f);
    }

    public final boolean y0(View view) {
        l22 l22Var = this.H1;
        return r0() > this.T.e && this.I1 == null && J(l22Var) && l22Var.getKeyboardList() == view;
    }

    public x22(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
