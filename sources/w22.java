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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class w22 extends wy implements as7, fy0, ta4 {
    public final un A0;
    public d52 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public final un B0;
    public j92 B1;
    public final q12 B2;
    public int B3;
    public boolean B4;
    public final ImageView C0;
    public p52 C1;
    public final r12 C2;
    public int C3;
    public p1 C4;
    public final oc D0;
    public boolean D1;
    public final v86 D2;
    public boolean D3;
    public boolean D4;
    public final ImageView E0;
    public float E1;
    public final p22 E2;
    public RecyclerView E3;
    public pd E4;
    public final oc F0;
    public final k22[] F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public boolean G0;
    public final LongSparseArray G1;
    public final RadialProgressView G2;
    public int G3;
    public lc1 G4;
    public boolean H0;
    public k22 H1;
    public boolean H2;
    public int H3;
    public final s15 H4;
    public boolean I0;
    public k22 I1;
    public final un I2;
    public int I3;
    public final w25 I4;
    public int J0;
    public final gm0 J1;
    public float J2;
    public RecyclerView J3;
    public final y25 J4;
    public c K0;
    public final gm0 K1;
    public int K2;
    public final y K3;
    public final im0 K4;
    public int L0;
    public final s12 L1;
    public t87 L2;
    public boolean L3;
    public final js0 L4;
    public int M0;
    public final q12 M1;
    public boolean M2;
    public final int[] M3;
    public int M4;
    public boolean N0;
    public final t12 N1;
    public final int N2;
    public final int[] N3;
    public boolean O0;
    public final ImageView O1;
    public boolean O2;
    public final ql1 O3;
    public boolean P0;
    public final int[] P1;
    public boolean P2;
    public View P3;
    public boolean Q0;
    public final q12 Q1;
    public boolean Q2;
    public final c22 Q3;
    public rr5 R0;
    public final y12 R1;
    public boolean R2;
    public nva R3;
    public boolean S0;
    public final TextPaint S1;
    public boolean S2;
    public AnimatorSet S3;
    public final e48 T0;
    public final RectF T1;
    public boolean T2;
    public po1 T3;
    public k92 U0;
    public final Paint U1;
    public boolean U2;
    public ValueAnimator U3;
    public tr5 V0;
    public AnimatorSet V1;
    public boolean V2;
    public int V3;
    public boolean W0;
    public long W1;
    public int W2;
    public int W3;
    public boolean X0;
    public final p12 X1;
    public boolean X2;
    public boolean X3;
    public s42 Y0;
    public final w12 Y1;
    public boolean Y2;
    public int Y3;
    public d32 Z0;
    public byte Z1;
    public float Z2;
    public int Z3;
    public long a1;
    public vg0 a2;
    public float a3;
    public final et1 a4;
    public boolean b1;
    public boolean b2;
    public ValueAnimator b3;
    public final ly b4;
    public final k25 c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public final k25 d1;
    public boolean d2;
    public q22 d3;
    public final Paint d4;
    public final o12 e1;
    public final float e2;
    public c82 e3;
    public final ArrayList e4;
    public final Rect f1;
    public long f2;
    public final xy f3;
    public int f4;
    public final ArrayList g1;
    public final a g2;
    public boolean g3;
    public float g4;
    public boolean h1;
    public final bra h2;
    public final boolean h3;
    public final cn0 h4;
    public float i1;
    public final q52 i2;
    public boolean i3;
    public boolean i4;
    public final c22 j1;
    public boolean j2;
    public final ArrayList j3;
    public k22 j4;
    public final e k1;
    public kra k2;
    public final Rect k3;
    public CharSequence k4;
    public final boolean l1;
    public final ira l2;
    public boolean l3;
    public Runnable l4;
    public qy1 m1;
    public final ira m2;
    public int m3;
    public byte m4;
    public ky0 n1;
    public final ira n2;
    public final ArrayList n3;
    public int n4;
    public boolean o1;
    public final ira o2;
    public final s22 o3;
    public final RectF o4;
    public final ChatAttachAlertPhotoLayout p1;
    public AnimatorSet p2;
    public View[] p3;
    public final RectF p4;
    public j42 q1;
    public final r7 q2;
    public boolean q3;
    public boolean q4;
    public g32 r1;
    public final pl7 r2;
    public boolean r3;
    public float r4;
    public final cn0 s0;
    public o82 s1;
    public final r7 s2;
    public boolean s3;
    public boolean s4;
    public final cn0 t0;
    public o82 t1;
    public fk5 t2;
    public final sr0 t3;
    public boolean t4;
    public final cn0 u0;
    public c62 u1;
    public final r7 u2;
    public k22 u3;
    public boolean u4;
    public final cn0 v0;
    public c52 v1;
    public final cy0 v2;
    public boolean v3;
    public a62 v4;
    public final cn0 w0;
    public p72 w1;
    public final r7 w2;
    public int w3;
    public boolean w4;
    public final cn0 x0;
    public u32 x1;
    public boolean x2;
    public int x3;
    public boolean x4;
    public final hg9 y0;
    public t82 y1;
    public final f22 y2;
    public boolean y3;
    public File y4;
    public zv1 z0;
    public d52 z1;
    public Object z2;
    public float z3;
    public double[] z4;

    public w22(Context context, e eVar, boolean z, boolean z2, boolean z3, final stb stbVar) {
        super(context, stbVar);
        w25 w25Var;
        im0 im0Var;
        im0 im0Var2;
        b35 b35Var;
        b35 b35Var2;
        s15 s15Var;
        int i;
        int i2;
        j63 j63Var = j63.h;
        this.s0 = new cn0(0, this, j63Var, 380L, false);
        this.t0 = new cn0(1, this, j63Var, 380L, false);
        this.u0 = new cn0(2, this, j63Var, 380L, false);
        this.v0 = new cn0(3, this, j63Var, 380L, false);
        this.w0 = new cn0(4, this, j63Var, 380L, true);
        this.x0 = new cn0(5, this, j63Var, 320L, false);
        byte b = 1;
        hg9 hg9Var = new hg9(new y02(this, b), j63Var, 380L);
        this.y0 = hg9Var;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.f1 = new Rect();
        this.g1 = new ArrayList();
        this.i1 = 0.0f;
        this.j1 = new c22(this, (byte) 0);
        this.o1 = false;
        k22[] k22VarArr = new k22[14];
        this.F1 = k22VarArr;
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
        this.c3 = ol.M(85.0f);
        this.f3 = new xy();
        new Paint(1);
        this.i3 = false;
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        Rect rect = new Rect();
        this.k3 = rect;
        this.n3 = new ArrayList();
        this.o3 = new s22();
        this.t3 = new sr0(this, (byte) 4);
        this.z3 = 1.0f;
        sfd sfdVar = new sfd(this);
        this.K3 = new y(this, (byte) 16);
        this.M3 = new int[2];
        this.N3 = new int[2];
        this.O3 = new ql1(this, (byte) 2);
        this.Q3 = new c22(this, (byte) 1);
        this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Z3 = TLObject.FLAG_31;
        this.a4 = new et1(this, b);
        this.d4 = new Paint();
        this.e4 = new ArrayList();
        this.h4 = new cn0(6, this, j63.f, 180L, false);
        this.o4 = new RectF();
        this.p4 = new RectF();
        this.r4 = Float.NaN;
        this.t4 = true;
        this.u4 = false;
        this.D4 = false;
        this.F4 = false;
        y25 y25Var = new y25();
        this.J4 = y25Var;
        y25Var.a(xtb.v0(xtb.d6, this.a));
        this.e.G.add(new c25(y25Var, new y02(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !mka.f()) {
            this.H4 = null;
            w25Var = a35.a;
            this.I4 = w25Var;
            im0Var = new im0(y25Var, y25Var, y25Var);
            this.K4 = im0Var;
            im0Var2 = new im0(y25Var, y25Var, y25Var);
            b35Var = null;
            b35Var2 = null;
            s15Var = null;
        } else {
            s15 s15Var2 = new s15();
            this.H4 = s15Var2;
            b35 b35Var3 = new b35(y25Var);
            b35Var3.f = y25Var;
            b35Var3.h = s15Var2.d(2);
            b35 b35Var4 = new b35(null);
            b35Var4.f = y25Var;
            b35Var4.h = s15Var2.d(3);
            w25Var = s15Var2.d(1);
            this.I4 = w25Var;
            im0Var = new im0(b35Var3, b35Var4, y25Var);
            this.K4 = im0Var;
            im0Var.k = true;
            int M = gc6.e(262144) ? ol.M(8.0f) : ol.M(48.0f);
            im0Var.d = M;
            im0Var.e = M;
            im0Var2 = new im0(b35Var4, b35Var4, y25Var);
            s15Var = s15Var2;
            im0Var2.k = true;
            int M2 = ol.M(48.0f);
            im0Var2.d = M2;
            im0Var2.e = M2;
            b35Var = b35Var4;
            b35Var2 = b35Var3;
        }
        w25 w25Var2 = w25Var;
        this.L4 = new js0(this, (byte) 3);
        this.b4 = new ly(this.s, this.r);
        this.f4 = xtb.v0(xtb.h5, this.a);
        this.h3 = z;
        this.l1 = (eVar instanceof bw1) && eVar.isInBubbleMode();
        this.F = new OvershootInterpolator(0.7f);
        this.k1 = eVar;
        this.x = this;
        es7.f(i3).b(this, es7.T0);
        es7.f(i3).b(this, es7.Z4);
        es7.f(i3).b(this, es7.i5);
        es7.f(i3).b(this, es7.F1);
        arrayList.add(rect);
        f22 f22Var = new f22(this, context);
        this.y2 = f22Var;
        f22Var.setDelegate(new g22(this));
        this.d = f22Var;
        f22Var.addOnAttachStateChangeListener(new ed(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        f22 f22Var2 = this.d;
        int i4 = this.w;
        f22Var2.setPadding(i4, 0, i4, 0);
        a aVar = new a(context, stbVar);
        this.g2 = aVar;
        aVar.d1 = true;
        aVar.setForcedMenuWidth(ol.M(46.0f));
        aVar.setBackButtonDrawable(new de0(false));
        int i5 = xtb.j5;
        vub.l(aVar, 1, i5, stbVar);
        b35 b35Var5 = b35Var;
        int i6 = xtb.I5;
        vub.l(aVar, 3, i6, stbVar);
        vub.l(aVar, 5, i5, stbVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new h22(this, (byte) 0));
        bra braVar = new bra(context, stbVar);
        this.h2 = braVar;
        im0 im0Var3 = im0Var;
        braVar.setBackButtonDrawable(new de0(false));
        braVar.setTitleGlass(true);
        braVar.setAlpha(0.0f);
        braVar.setVisibility(4);
        braVar.setMenuOverlayProvider(new vg0(this, (byte) 1));
        this.i2 = new q52(aVar, braVar, ls9Var);
        braVar.setActionBarMenuOnItemClick(new h22(this, (byte) 1));
        ira a = braVar.E().a(-100, R.drawable.ic_ab_other);
        this.l2 = a;
        a.setContentDescription(pf6.M0(2131754834, null));
        a.Y(false, false);
        hra menu = braVar.getMenu();
        pl7 pl7Var = new pl7();
        this.r2 = pl7Var;
        menu.getClass();
        ira b2 = menu.b(-101, 0, null, pl7Var, ol.M(48.0f), null);
        this.m2 = b2;
        b2.setContentDescription(pf6.M0(2131754834, null));
        b2.Y(false, false);
        ira a2 = braVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.n2 = a2;
        a2.setContentDescription(pf6.M0(2131745551, null));
        a2.Y(false, false);
        ira a3 = braVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.o2 = a3;
        a3.setContentDescription(pf6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        im0 im0Var4 = im0Var2;
        r7 r7Var = new r7(context, null, 0, xtb.v0(i5, this.a), false, stbVar);
        this.q2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(pf6.M0(2131754834, null));
        r7Var.setVisibility(4);
        r7Var.setAlpha(0.0f);
        r7Var.setScaleX(0.6f);
        r7Var.setScaleY(0.6f);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new y02(this, (byte) 11));
        r7Var.setAdditionalYOffset(ol.M(72.0f));
        r7Var.setTranslationX(ol.M(1.0f));
        eg0 f0 = xtb.f0(xtb.v0(i6, this.a), 6, -1);
        rub M3 = vub.M(i6);
        r7Var.setBackground(f0);
        vub.j(r7Var, f0, null, M3, stbVar);
        r7 r7Var2 = new r7(context, null, 0, xtb.v0(i5, this.a), false, stbVar);
        this.s2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(new pl7());
        r7Var2.setContentDescription(pf6.M0(2131754834, null));
        r7Var2.setVisibility(8);
        r7Var2.setAlpha(0.0f);
        r7Var2.setScaleX(0.6f);
        r7Var2.setScaleY(0.6f);
        r7Var2.setAdditionalYOffset(ol.M(72.0f));
        r7Var2.setTranslationX(-ol.M(3.0f));
        eg0 f02 = xtb.f0(xtb.v0(i6, this.a), 6, -1);
        rub M4 = vub.M(i6);
        r7Var2.setBackground(f02);
        vub.j(r7Var2, f02, null, M4, stbVar);
        final byte b3 = 4;
        r7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r32 r32Var;
                byte b4 = b3;
                w22 w22Var = this.b;
                switch (b4) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            ow0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.h1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.h1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ls6) {
                                        ls6 ls6Var = (ls6) entry.getValue();
                                        if (ls6Var.d()) {
                                            ls6Var.O = Boolean.valueOf(h0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.Q.getChildAt(i7);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ls6Var) {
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
                            w22Var.r1(true);
                            ira iraVar = w22Var.m2;
                            bra braVar2 = w22Var.h2;
                            fk5 fk5Var = w22Var.t2;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            fk5 fk5Var2 = new fk5(w22Var.getContext(), 1);
                            w22Var.t2 = fk5Var2;
                            fk5Var2.u(ol.T2(pf6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            w22Var.t2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - ol.M(14.0f)));
                            w22Var.t2.setTranslationY(((braVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - ol.M(54.0f));
                            fk5 fk5Var3 = w22Var.t2;
                            fk5Var3.r0 = new fz1(w22Var, fk5Var2, (byte) 4);
                            w22Var.d.addView(fk5Var3, tye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            i = i5;
            r7 r7Var3 = new r7(context, null, 0, xtb.v0(i5, this.a), false, stbVar);
            this.u2 = r7Var3;
            r7Var3.setLongClickEnabled(false);
            r7Var3.setIcon(R.drawable.outline_header_search);
            r7Var3.setContentDescription(pf6.M0(2131745551, null));
            r7Var3.setVisibility(4);
            r7Var3.setAlpha(0.0f);
            r7Var3.setTranslationX(-ol.M(42.0f));
            eg0 f03 = xtb.f0(xtb.v0(i6, this.a), 6, -1);
            rub M5 = vub.M(i6);
            r7Var3.setBackground(f03);
            vub.j(r7Var3, f03, null, M5, stbVar);
            r7Var3.setOnClickListener(new v6((byte) 2, this, z2));
        } else {
            i = i5;
        }
        r7 r7Var4 = new r7(context, null, 0, xtb.v0(i, this.a), false, stbVar);
        this.w2 = r7Var4;
        r7Var4.setLongClickEnabled(false);
        r7Var4.setIcon(R.drawable.ic_ab_other);
        r7Var4.setContentDescription(pf6.M0(2131754834, null));
        r7Var4.setVisibility(8);
        eg0 f04 = xtb.f0(xtb.v0(i6, this.a), 3, -1);
        rub M6 = vub.M(i6);
        r7Var4.setBackground(f04);
        vub.j(r7Var4, f04, null, M6, stbVar);
        final byte b4 = 0;
        r7Var4.e(1, R.drawable.msg_addbot, pf6.M0(2131744520, null)).setOnClickListener(new View.OnClickListener(this) { // from class: b12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                stb stbVar2 = stbVar;
                final w22 w22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b5) {
                    case 0:
                        w22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = w22Var.k1;
                        r0.T1(null, eVar2, stbVar2);
                        PhotoViewer.r0().U1(w22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i7 = w22Var.W2;
                        boolean z4 = w22Var.X2;
                        r02.h = i7;
                        r02.n = z4;
                        if (!w22Var.d3.x()) {
                            ol.u1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = wdb.w(w22Var.N2, "webp");
                        Point point = ol.q;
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
                        ls6 ls6Var = new ls6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ls6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new n12(w22Var, ls6Var), eVar2 instanceof bw1 ? (bw1) eVar2 : null);
                        if (w22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, w22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        t12 t12Var = w22Var.N1;
                        if (t12Var != null) {
                            zg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(w22Var.getContext(), stbVar2);
                            b1Var.k1(t12Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            b1Var.a2 = new qic() { // from class: e12
                                @Override // qic
                                public final void a(Object obj) {
                                    byte b6 = c3;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b6) {
                                        case 0:
                                            w12 w12Var = w22Var2.Y1;
                                            w12Var.setText(charSequence);
                                            w12Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            t12 t12Var2 = w22Var2.N1;
                                            t12Var2.setText(charSequence);
                                            t12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(w22Var.a1, w22Var.L2 != null, new f12(w22Var, c == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        w12 w12Var = w22Var.Y1;
                        if (w12Var != null) {
                            zg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(w22Var.getContext(), stbVar2);
                            b1Var2.k1(w12Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new qic() { // from class: e12
                                @Override // qic
                                public final void a(Object obj) {
                                    byte b6 = objArr3;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b6) {
                                        case 0:
                                            w12 w12Var2 = w22Var2.Y1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            t12 t12Var2 = w22Var2.N1;
                                            t12Var2.setText(charSequence);
                                            t12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(w22Var.a1, w22Var.L2 != null, new f12(w22Var, objArr == true ? 1 : 0));
                            b1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        r7Var4.setMenuYOffset(ol.M(-12.0f));
        r7Var4.setAdditionalXOffset(ol.M(12.0f));
        cy0 cy0Var = new cy0((byte) 2, context, this);
        this.v2 = cy0Var;
        cy0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, stbVar);
        this.p1 = chatAttachAlertPhotoLayout;
        k22VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.H1 = chatAttachAlertPhotoLayout;
        this.f2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, tye.c(-1.0f, -1));
        o12 o12Var = new o12(this, context, (byte) 0);
        this.e1 = o12Var;
        this.d.addView(o12Var, tye.g());
        p12 p12Var = new p12(context);
        this.X1 = p12Var;
        this.d.addView(p12Var, tye.e(-1, -2, 55));
        this.d.addView(aVar, tye.c(-2.0f, -1));
        this.d.addView(braVar, tye.c(-2.0f, -1));
        q12 q12Var = new q12(this, context, (byte) 0);
        this.B2 = q12Var;
        r12 r12Var = new r12(this, context);
        this.C2 = r12Var;
        r12Var.setClipChildren(true);
        r12Var.setClipToPadding(false);
        p22 p22Var = new p22(this, context);
        this.E2 = p22Var;
        r12Var.setAdapter(p22Var);
        v86 v86Var = new v86(0, false);
        this.D2 = v86Var;
        r12Var.setLayoutManager(v86Var);
        r12Var.setVerticalScrollBarEnabled(false);
        r12Var.setHorizontalScrollBarEnabled(false);
        r12Var.setItemAnimator(null);
        r12Var.setLayoutAnimation(null);
        vub.l(r12Var, 21, xtb.A5, stbVar);
        r12Var.z2 = true;
        r12Var.setOverScrollMode(2);
        e25 e25Var = this.e;
        im0Var3.j = e25Var;
        im0Var4.j = e25Var;
        b35 b35Var6 = b35Var2;
        k25 a4 = ch0.a(e25Var, w25Var2, y25Var, o12Var);
        this.c1 = a4;
        k25 c = ch0.c(this.e, w25Var2, y25Var, o12Var, ol.M(72.0f), ol.M(96.0f), ol.M(80.0f));
        this.d1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        gm0 c2 = im0Var3.c(q12Var, i0e.g(stbVar), false);
        c2.s(ol.M(28.0f));
        c2.r(ol.M(7.0f));
        q12Var.setBackground(c2);
        r12Var.setPadding(ol.M(11.0f), ol.M(11.0f), ol.M(11.0f), ol.M(11.0f));
        r12Var.setClipToOutline(true);
        int M7 = ol.M(11.0f);
        float M8 = ol.M(28.0f);
        fj fjVar = aoc.a;
        r12Var.setOutlineProvider(new ync(M7, M8));
        r12Var.setImportantForAccessibility(1);
        q12Var.addView(r12Var, tye.g());
        this.d.addView(q12Var, tye.e(-1, 70, 81));
        r12Var.setOnItemClickListener(new l0(this, stbVar, (byte) 8));
        r12Var.setOnItemLongClickListener(new y02(this, (byte) 2));
        final byte b5 = 0;
        un unVar = new un(context, true, false, true);
        this.I2 = unVar;
        unVar.setVisibility(8);
        unVar.setAlpha(0.0f);
        unVar.setGravity(17);
        unVar.setTypeface(ol.o());
        int M9 = ol.M(16.0f);
        unVar.setPadding(M9, 0, M9, 0);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r32 r32Var;
                byte b42 = b5;
                w22 w22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            ow0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.h1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.h1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ls6) {
                                        ls6 ls6Var = (ls6) entry.getValue();
                                        if (ls6Var.d()) {
                                            ls6Var.O = Boolean.valueOf(h0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i7);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ls6Var) {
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
                            w22Var.r1(true);
                            ira iraVar = w22Var.m2;
                            bra braVar2 = w22Var.h2;
                            fk5 fk5Var = w22Var.t2;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            fk5 fk5Var2 = new fk5(w22Var.getContext(), 1);
                            w22Var.t2 = fk5Var2;
                            fk5Var2.u(ol.T2(pf6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            w22Var.t2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - ol.M(14.0f)));
                            w22Var.t2.setTranslationY(((braVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - ol.M(54.0f));
                            fk5 fk5Var3 = w22Var.t2;
                            fk5Var3.r0 = new fz1(w22Var, fk5Var2, (byte) 4);
                            w22Var.d.addView(fk5Var3, tye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(unVar, tye.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G2 = radialProgressView;
        radialProgressView.setSize(ol.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, tye.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.O1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = xtb.z6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vub.s(imageView, i7, stbVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b6 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r32 r32Var;
                byte b42 = b6;
                w22 w22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            ow0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.h1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.h1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ls6) {
                                        ls6 ls6Var = (ls6) entry.getValue();
                                        if (ls6Var.d()) {
                                            ls6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ls6Var) {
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
                            w22Var.r1(true);
                            ira iraVar = w22Var.m2;
                            bra braVar2 = w22Var.h2;
                            fk5 fk5Var = w22Var.t2;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            fk5 fk5Var2 = new fk5(w22Var.getContext(), 1);
                            w22Var.t2 = fk5Var2;
                            fk5Var2.u(ol.T2(pf6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            w22Var.t2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - ol.M(14.0f)));
                            w22Var.t2.setTranslationY(((braVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - ol.M(54.0f));
                            fk5 fk5Var3 = w22Var.t2;
                            fk5Var3.r0 = new fz1(w22Var, fk5Var2, (byte) 4);
                            w22Var.d.addView(fk5Var3, tye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        q12 q12Var2 = new q12(this, context, b6);
        this.M1 = q12Var2;
        s12 s12Var = new s12(this, context);
        this.L1 = s12Var;
        q12Var2.addView(s12Var, tye.e(-1, -1, es7.D1));
        gm0 c3 = im0Var4.c(f22Var, i0e.n(stbVar), false);
        this.J1 = c3;
        c3.U = true;
        c3.t(ol.M(29.0f), ol.M(29.0f), 0.0f, 0.0f);
        c3.v(ol.M(32.0f));
        c3.S.g = 0.4f;
        c3.o();
        gm0 c4 = im0Var3.c(s12Var, i0e.n(stbVar), false);
        this.K1 = c4;
        c4.s(ol.M(22.0f));
        c4.r(ol.M(7.0f));
        s12Var.setPadding(ol.M(7.0f), ol.M(5.0f), ol.M(7.0f), ol.M(5.0f));
        q12Var2.setWillNotDraw(false);
        q12Var2.setVisibility(4);
        q12Var2.setAlpha(0.0f);
        this.d.addView(q12Var2, tye.e(-1, -2, 83));
        q12Var2.setOnTouchListener(new d12((byte) 0));
        un unVar2 = new un(context, false, false, false);
        this.A0 = unVar2;
        unVar2.setAllowCancel(true);
        unVar2.setScaleProperty(0.6f);
        unVar2.setVisibility(8);
        unVar2.setTextSize(ol.M(15.0f));
        int i8 = xtb.y6;
        vub.U(unVar2, i8, stbVar);
        unVar2.setTypeface(ol.o());
        unVar2.setGravity(17);
        s12Var.addView(unVar2, tye.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.C0 = imageView2;
        oc ocVar = new oc(context);
        this.D0 = ocVar;
        imageView2.setImageDrawable(ocVar);
        imageView2.setScaleType(scaleType);
        int i9 = xtb.Nl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        vub.s(imageView2, i9, stbVar, mode2);
        int i10 = xtb.i6;
        eg0 f05 = xtb.f0(xtb.v0(i10, this.a), 1, ol.M(16.0f));
        rub M10 = vub.M(i10);
        imageView2.setBackground(f05);
        vub.j(imageView2, f05, null, M10, stbVar);
        s12Var.addView(imageView2, tye.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(pf6.M0(2131755003, null));
        e5f.a(imageView2);
        final byte b7 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: b12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b7;
                stb stbVar2 = stbVar;
                final w22 w22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b52) {
                    case 0:
                        w22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = w22Var.k1;
                        r0.T1(null, eVar2, stbVar2);
                        PhotoViewer.r0().U1(w22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = w22Var.W2;
                        boolean z4 = w22Var.X2;
                        r02.h = i72;
                        r02.n = z4;
                        if (!w22Var.d3.x()) {
                            ol.u1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = wdb.w(w22Var.N2, "webp");
                        Point point = ol.q;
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
                        ls6 ls6Var = new ls6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ls6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new n12(w22Var, ls6Var), eVar2 instanceof bw1 ? (bw1) eVar2 : null);
                        if (w22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, w22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        t12 t12Var = w22Var.N1;
                        if (t12Var != null) {
                            zg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(w22Var.getContext(), stbVar2);
                            b1Var.k1(t12Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new qic() { // from class: e12
                                @Override // qic
                                public final void a(Object obj) {
                                    byte b62 = c32;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            w12 w12Var2 = w22Var2.Y1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            t12 t12Var2 = w22Var2.N1;
                                            t12Var2.setText(charSequence);
                                            t12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(w22Var.a1, w22Var.L2 != null, new f12(w22Var, c5 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        w12 w12Var = w22Var.Y1;
                        if (w12Var != null) {
                            zg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(w22Var.getContext(), stbVar2);
                            b1Var2.k1(w12Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new qic() { // from class: e12
                                @Override // qic
                                public final void a(Object obj) {
                                    byte b62 = objArr3;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            w12 w12Var2 = w22Var2.Y1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            t12 t12Var2 = w22Var2.N1;
                                            t12Var2.setText(charSequence);
                                            t12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(w22Var.a1, w22Var.L2 != null, new f12(w22Var, objArr == true ? 1 : 0));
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
        this.L0 = zg7.s1(ygc.t0).H0();
        t12 t12Var = new t12(this, context, f22Var, stbVar);
        this.N1 = t12Var;
        t12Var.K = true;
        t12Var.setKeyboardHost(sfdVar);
        t12Var.setHint(pf6.M0(2131754447, "AddCaption"));
        t12Var.v();
        t12Var.getEditText().setLayoutParams(tye.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        t12Var.getEditText().addTextChangedListener(new u12(this, (byte) 0));
        s12Var.addView(t12Var, tye.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        s12Var.setClipChildren(false);
        q12Var2.setClipChildren(false);
        t12Var.setClipChildren(false);
        p12Var.setPadding(ol.M(10.0f), ol.M(2.0f), ol.M(10.0f), ol.M(10.0f));
        p12Var.setWillNotDraw(false);
        w12 w12Var = new w12(this, context, f22Var, stbVar);
        this.Y1 = w12Var;
        w12Var.K = true;
        w12Var.setKeyboardHost(sfdVar);
        w12Var.getEditText().addTextChangedListener(new x12(this, eVar));
        w12Var.getEditText().setPadding(0, ol.M(9.0f), 0, ol.M(9.0f));
        w12Var.getEditText().setLayoutParams(tye.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        w12Var.getEditText().setTextSize(1, 17.0f);
        w12Var.getEmojiButton().setLayoutParams(tye.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        w12Var.setHint(pf6.M0(2131754447, "AddCaption"));
        p12Var.addView(w12Var, tye.e(-1, -2, es7.D1));
        p12Var.setAlpha(0.0f);
        p12Var.setVisibility(8);
        t12Var.addView(imageView, tye.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        gm0 c5 = im0Var3.c(p12Var, i0e.n(stbVar), false);
        c5.s(ol.M(22.0f));
        c5.r(ol.M(7.0f));
        p12Var.setBackground(c5);
        p12Var.setPadding(ol.M(11.0f), ol.M(9.0f), ol.M(11.0f), ol.M(9.0f));
        un unVar3 = new un(context, false, false, false);
        this.B0 = unVar3;
        unVar3.setScaleProperty(0.6f);
        unVar3.setVisibility(8);
        unVar3.setTextSize(ol.M(15.0f));
        vub.U(unVar3, i8, stbVar);
        unVar3.setTypeface(ol.o());
        unVar3.setGravity(17);
        unVar3.setAllowCancel(true);
        p12Var.addView(unVar3, tye.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        vub.s(imageView3, xtb.Oe, stbVar, mode);
        w12Var.addView(imageView3, tye.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b8 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r32 r32Var;
                byte b42 = b8;
                w22 w22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            ow0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.h1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.h1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ls6) {
                                        ls6 ls6Var = (ls6) entry.getValue();
                                        if (ls6Var.d()) {
                                            ls6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ls6Var) {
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
                            w22Var.r1(true);
                            ira iraVar = w22Var.m2;
                            bra braVar2 = w22Var.h2;
                            fk5 fk5Var = w22Var.t2;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            fk5 fk5Var2 = new fk5(w22Var.getContext(), 1);
                            w22Var.t2 = fk5Var2;
                            fk5Var2.u(ol.T2(pf6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            w22Var.t2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - ol.M(14.0f)));
                            w22Var.t2.setTranslationY(((braVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - ol.M(54.0f));
                            fk5 fk5Var3 = w22Var.t2;
                            fk5Var3.r0 = new fz1(w22Var, fk5Var2, (byte) 4);
                            w22Var.d.addView(fk5Var3, tye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.E0 = imageView4;
        oc ocVar2 = new oc(context);
        this.F0 = ocVar2;
        imageView4.setImageDrawable(ocVar2);
        imageView4.setScaleType(scaleType);
        vub.s(imageView4, i9, stbVar, mode2);
        eg0 f06 = xtb.f0(xtb.v0(i10, this.a), 1, ol.M(16.0f));
        rub M11 = vub.M(i10);
        imageView4.setBackground(f06);
        vub.j(imageView4, f06, null, M11, stbVar);
        p12Var.addView(imageView4, tye.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(pf6.M0(2131755003, null));
        e5f.a(imageView4);
        final byte b9 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: b12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b9;
                stb stbVar2 = stbVar;
                final w22 w22Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b52) {
                    case 0:
                        w22Var.h2.v(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = w22Var.k1;
                        r0.T1(null, eVar2, stbVar2);
                        PhotoViewer.r0().U1(w22Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i72 = w22Var.W2;
                        boolean z4 = w22Var.X2;
                        r02.h = i72;
                        r02.n = z4;
                        if (!w22Var.d3.x()) {
                            ol.u1(eVar2.getFragmentView().findFocus());
                            w22Var.j(w22Var.b.findFocus());
                        }
                        File w = wdb.w(w22Var.N2, "webp");
                        Point point = ol.q;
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
                        ls6 ls6Var = new ls6(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(ls6Var);
                        PhotoViewer.r0().o1(arrayList2, 0, 11, false, new n12(w22Var, ls6Var), eVar2 instanceof bw1 ? (bw1) eVar2 : null);
                        if (w22Var.H0) {
                            PhotoViewer.r0().V(null, null, true, w22Var.K0);
                            break;
                        }
                        break;
                    case 1:
                        t12 t12Var2 = w22Var.N1;
                        if (t12Var2 != null) {
                            zg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var = new b1(w22Var.getContext(), stbVar2);
                            b1Var.k1(t12Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            b1Var.a2 = new qic() { // from class: e12
                                @Override // qic
                                public final void a(Object obj) {
                                    byte b62 = c32;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            w12 w12Var2 = w22Var2.Y1;
                                            w12Var2.setText(charSequence);
                                            w12Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            t12 t12Var22 = w22Var2.N1;
                                            t12Var22.setText(charSequence);
                                            t12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var.i1(w22Var.a1, w22Var.L2 != null, new f12(w22Var, c52 == true ? 1 : 0));
                            b1Var.show();
                            break;
                        }
                        break;
                    default:
                        w12 w12Var2 = w22Var.Y1;
                        if (w12Var2 != null) {
                            zg7.e1().edit().putInt("aihintshown", 3).apply();
                            b1 b1Var2 = new b1(w22Var.getContext(), stbVar2);
                            b1Var2.k1(w12Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            b1Var2.a2 = new qic() { // from class: e12
                                @Override // qic
                                public final void a(Object obj) {
                                    byte b62 = objArr3;
                                    w22 w22Var2 = w22Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b62) {
                                        case 0:
                                            w12 w12Var22 = w22Var2.Y1;
                                            w12Var22.setText(charSequence);
                                            w12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            t12 t12Var22 = w22Var2.N1;
                                            t12Var22.setText(charSequence);
                                            t12Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            b1Var2.i1(w22Var.a1, w22Var.L2 != null, new f12(w22Var, objArr == true ? 1 : 0));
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
        q12 q12Var3 = new q12(this, context, b9);
        this.Q1 = q12Var3;
        q12Var3.setFocusable(true);
        q12Var3.setFocusableInTouchMode(true);
        q12Var3.setVisibility(4);
        q12Var3.setScaleX(0.2f);
        q12Var3.setScaleY(0.2f);
        q12Var3.setAlpha(0.0f);
        q12Var3.setClipChildren(false);
        q12Var3.setClipToPadding(false);
        this.d.addView(q12Var3, tye.e(es7.u1, 50, 85));
        y12 y12Var = new y12(this, stbVar, context);
        this.R1 = y12Var;
        y12Var.setImportantForAccessibility(2);
        q12Var3.addView(y12Var, tye.e(-1, -1, es7.D1));
        y12Var.setTranslationX(this.w);
        int M12 = ol.M(52.0f);
        int M13 = ol.M(38.0f);
        y12Var.L = M12;
        y12Var.M = M13;
        float M14 = ol.M(7.0f);
        float M15 = ol.M(6.0f);
        y12Var.P = M14;
        y12Var.Q = M15;
        y12Var.t0 = true;
        final byte b10 = 3;
        y12Var.setOnClickListener(new View.OnClickListener(this) { // from class: c12
            public final /* synthetic */ w22 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r32 r32Var;
                byte b42 = b10;
                w22 w22Var = this.b;
                switch (b42) {
                    case 0:
                        long j = w22Var.f2;
                        if (j < 0 && (r32Var = (r32) w22Var.G1.get(-j)) != null) {
                            ow0 webViewContainer = r32Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.Q = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = w22Var.h1;
                        if (!z4) {
                            w22Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = w22Var.h1;
                        if (z5) {
                            w22Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        w22Var.H0();
                        break;
                    default:
                        if (w22Var.p1 != null) {
                            boolean h0 = ChatAttachAlertPhotoLayout.h0();
                            boolean z6 = !h0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w22Var.p1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof ls6) {
                                        ls6 ls6Var = (ls6) entry.getValue();
                                        if (ls6Var.d()) {
                                            ls6Var.O = Boolean.valueOf(h0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.Q.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.Q.getChildAt(i72);
                                                if (childAt instanceof dd8) {
                                                    dd8 dd8Var = (dd8) childAt;
                                                    if (dd8Var.getPhotoEntry() == ls6Var) {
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
                            w22Var.r1(true);
                            ira iraVar = w22Var.m2;
                            bra braVar2 = w22Var.h2;
                            fk5 fk5Var = w22Var.t2;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            fk5 fk5Var2 = new fk5(w22Var.getContext(), 1);
                            w22Var.t2 = fk5Var2;
                            fk5Var2.u(ol.T2(pf6.M0(!h0 ? 2131748575 : 2131748576, null)));
                            w22Var.t2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            w22Var.t2.p(1.0f, -((w22Var.d.getWidth() - ((iraVar.getWidth() / 2.0f) + (iraVar.getX() + (braVar2.getMenu().getTranslationX() + braVar2.getMenu().getX())))) - ol.M(14.0f)));
                            w22Var.t2.setTranslationY(((braVar2.getTranslationY() + w22Var.f3.f) + w22Var.N0()) - ol.M(54.0f));
                            fk5 fk5Var3 = w22Var.t2;
                            fk5Var3.r0 = new fz1(w22Var, fk5Var2, (byte) 4);
                            w22Var.d.addView(fk5Var3, tye.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            w22Var.t2.w();
                            break;
                        }
                        break;
                }
            }
        });
        y12Var.setOnLongClickListener(new bn1(this, context, stbVar, eVar, (byte) 1));
        textPaint.setTextSize(ol.M(12.0f));
        textPaint.setTypeface(ol.o());
        o12 o12Var2 = new o12(this, context, (byte) 1);
        o12Var2.setAlpha(0.0f);
        o12Var2.setScaleX(0.2f);
        o12Var2.setScaleY(0.2f);
        if (z) {
            O();
        }
        e48 e48Var = new e48(context);
        this.T0 = e48Var;
        this.d.addView(e48Var, tye.c(-1.0f, -1));
        lm0 lm0Var = new lm0(stbVar);
        lm0Var.e = new y02(this, (byte) 4);
        lm0Var.c = new y02(this, (byte) 5);
        lm0Var.d = new y02(this, (byte) 6);
        lm0Var.b = new y02(this, (byte) 7);
        float O = ol.O(3.3333333f);
        float O2 = ol.O(0.6666667f);
        lm0Var.n = O;
        lm0Var.r = O2;
        float O3 = ol.O(1.0f);
        float O4 = ol.O(0.6666667f);
        lm0Var.f = O3;
        lm0Var.h = O4;
        aVar.T(im0Var3, lm0Var, false);
        braVar.a0 = im0Var3;
        braVar.b0 = lm0Var;
        braVar.A();
        braVar.setMenuGlassColorProvider(i0e.l(stbVar));
        chatAttachAlertPhotoLayout.Q.getFastScroll().a(im0Var3, lm0Var);
        if (b35Var6 != null && b35Var5 != null) {
            z25 z25Var = new z25(b35Var6, b35Var5);
            im0 im0Var5 = new im0(z25Var, b35Var5, y25Var);
            im0Var5.k = true;
            int M16 = ol.M(48.0f);
            im0Var5.d = M16;
            im0Var5.e = M16;
            im0Var5.j = this.e;
            braVar.B0 = im0Var5;
            braVar.C0 = z25Var;
        }
        hg9Var.h(1L, false);
        this.e.i(this.d);
        e25 e25Var2 = this.e;
        e25Var2.a = new y02(this, (byte) 8);
        if (s15Var != null) {
            e25Var2.p = new y02(this, (byte) 9);
            uq uqVar = e25Var2.q;
            if (uqVar == null) {
                uqVar = new uq();
                uqVar.c = new float[64];
                uqVar.d = new float[64];
                i2 = -1;
                uqVar.b = -1;
                e25Var2.q = uqVar;
            } else {
                i2 = -1;
            }
            uqVar.b = i2;
        }
    }

    public static boolean J(k22 k22Var) {
        return (k22Var == null || k22Var.getImeMode() != 0 || k22Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(k22 k22Var) {
        if (k22Var != null) {
            int i = vub.b;
            Object tag = k22Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            k22Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                vub.c0(k22Var, true);
                k22Var.i();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public static float j1(k22 k22Var) {
        return (k22Var == null || k22Var.Z()) ? 1.0f : 0.0f;
    }

    public static void z(xy xyVar, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = xyVar.A.isEmpty();
        RectF rectF = xyVar.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        xyVar.B = Math.max(xyVar.B, f2);
    }

    public static boolean z0(TLRPC.User user) {
        return (user == null || mhc.D(user) || mhc.v(user) || mhc.z(user) || mhc.C(user.id) || mhc.B(user) || mhc.u(user) || user.id == 489000 || zg7.J2(user)) ? false : true;
    }

    public final void A(k22 k22Var) {
        float j1 = j1(k22Var);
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
        ofFloat.addUpdateListener(new z02(this, (byte) 2));
        ofFloat.addListener(new qy(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(j63.h);
        this.A3 = ofFloat;
        ofFloat.start();
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        q22 q22Var = this.d3;
        if (q22Var == null || this.A2) {
            return;
        }
        boolean x = q22Var.x();
        this.A2 = true;
        ol.e3(new de7((Object) this, (Object) editTextBoldCursor, z, (byte) 11), x ? 200L : 0L);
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
        xtb.A1(p0, drawable);
        this.f4 = p0;
        N(p0);
        E(true);
        this.d.invalidate();
    }

    public final void C(xy xyVar) {
        bra braVar = this.h2;
        if (braVar != null) {
            braVar.setTranslationY(xyVar.D - xyVar.f);
            View backButton = braVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = xyVar.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = xyVar.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            braVar.setForceSkipTouches(xyVar.l < 0.5f);
            if (braVar.getDoneButton() != null) {
                braVar.b0(1.0f - xyVar.l, m0() - ol.M(7.0f), ol.M(7.0f));
            }
        }
    }

    public final void C0() {
        int i = 0;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i >= k22VarArr.length) {
                break;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.v();
            }
            i++;
        }
        int i2 = this.N2;
        es7.f(i2).n(this, es7.T0);
        es7.f(i2).n(this, es7.Z4);
        es7.f(i2).n(this, es7.i5);
        es7.f(i2).n(this, es7.F1);
        this.W0 = true;
        t12 t12Var = this.N1;
        if (t12Var != null) {
            t12Var.q();
        }
        w12 w12Var = this.Y1;
        if (w12Var != null) {
            w12Var.q();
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
            y12 y12Var = this.R1;
            if (y12Var != null) {
                y12Var.setEphemeralFactor(f);
                y12Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.g4 = f;
            q52 q52Var = this.i2;
            if (q52Var != null && q52Var.e != f) {
                q52Var.e = f;
                q52Var.a();
            }
            f22 f22Var = this.d;
            if (f22Var != null) {
                f22Var.invalidate();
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
        k22 k22Var;
        CharSequence charSequence;
        p72 p72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        bra braVar = this.h2;
        if (braVar != null) {
            ara araVar = braVar.c;
            q52 q52Var = this.i2;
            if (q52Var == null || (k22Var = this.H1) == null) {
                return;
            }
            k22 k22Var2 = this.I1;
            k22 k22Var3 = (k22Var2 == null || q52Var.d != 0.0f) ? k22Var : k22Var2;
            r22 headerSpec = k22Var3.getHeaderSpec();
            k22 k22Var4 = this.j4;
            boolean z2 = k22Var3 != k22Var4 && (k22Var4 == null || (p72Var = this.w1) == null || !((k22Var3 == (chatAttachAlertPhotoLayout = this.p1) && k22Var4 == p72Var) || (k22Var3 == p72Var && k22Var4 == chatAttachAlertPhotoLayout)));
            if (q52Var.d == 0.0f && this.g4 > 0.0f && (headerSpec.c == null || z2 || !k22Var3.a0())) {
                W0(false, z);
                if (this.g4 > 0.0f) {
                    return;
                }
            }
            k22 k22Var5 = this.j4;
            if (k22Var5 != k22Var3) {
                this.j4 = k22Var3;
                if (k22Var5 != null) {
                    k22Var5.z(false);
                }
                k22Var3.z(true);
            }
            boolean z3 = q52Var.d >= 0.5f;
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
                    if (braVar.O()) {
                        araVar.h = b;
                        araVar.e(charSequence, z5, 150L, j63.h);
                        araVar.a(0);
                    } else {
                        braVar.setTitle(charSequence);
                        braVar.f0(b, araVar.f);
                    }
                    this.m4 = b;
                }
            }
            if (runnable != this.l4 || b != this.m4) {
                this.l4 = runnable;
                this.m4 = b;
                braVar.f0(b, runnable);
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
                    braVar.B(40, pf6.M0(2131751710, null), dra.b, cra.b);
                    braVar.b0(1.0f - this.f3.l, m0() - ol.M(7.0f), ol.M(7.0f));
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
            W0(headerSpec.c != null && k22Var3.a0(), z);
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r = tL_attachMenuBot != null ? tL_attachMenuBot.short_name : mhc.r(user);
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = hw6.d0(this.N2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = pf6.a0("BotRemoveFromMenu", null, 2131752975, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = pf6.M0(2131752974, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        if (tL_attachMenuBot == null) {
            a0 = pf6.a0("BotRemoveInlineFromMenu", null, 2131752973, r);
        }
        pdVar.U = ol.T2(a0);
        alertDialog$Builder.j(pf6.M0(2131747545, "OK"), new pe((Object) this, (Object) tL_attachMenuBot, (Object) user, (byte) 20));
        op8.y("Cancel", 2131752562, alertDialog$Builder, null);
    }

    public final void F(int i) {
        View[] g0 = g0();
        if (g0 != null) {
            if (i == 0 && this.A3 == null) {
                this.z3 = j1(this.H1);
            }
            int round = Math.round(i * this.z3);
            s22 s22Var = this.o3;
            if (i == s22Var.a && round == s22Var.b) {
                return;
            }
            int length = g0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = g0[i2];
                q12 q12Var = this.B2;
                view.offsetTopAndBottom((view == q12Var ? s22Var.b : s22Var.a) - (view == q12Var ? round : i));
            }
            s22Var.a = i;
            s22Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i >= k22VarArr.length) {
                this.g3 = true;
                return;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.L();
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
            k22[] k22VarArr = this.F1;
            if (i >= k22VarArr.length) {
                break;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.O();
            }
            i++;
        }
        if (isShowing()) {
            this.d3.x();
        }
        p22 p22Var = this.E2;
        if (p22Var != null) {
            p22Var.f();
        }
    }

    public final void H() {
        ol.p3(this, 0, false, null);
        ol.j3(this, ((double) ol.B(p0())) > 0.721d);
    }

    public final void H0() {
        t87 t87Var = this.L2;
        e eVar = this.k1;
        int i = this.N2;
        if (t87Var != null && t87Var.p5() && !ne2.z(i, 24, t87.B0(this.L2.k)) && (eVar instanceof bw1)) {
            bw1 bw1Var = (bw1) eVar;
            eb7 eb7Var = bw1Var.y5;
            if (eb7Var == null) {
                eb7Var = eb7.b(this.L2.k.suggested_post);
            }
            if (!c3b.R(i, eb7Var.a)) {
                bw1Var.wc(eb7Var);
                return;
            }
        }
        if (this.L0 - this.M0 < 0) {
            ol.A3(this.A0);
            ol.A3(this.B0);
            try {
                this.R1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (zg7.s1(i).L3() || zg7.s1(i).l4.q1.f() <= this.M0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.L2 == null && (eVar instanceof bw1)) {
            bw1 bw1Var2 = (bw1) eVar;
            if (bw1Var2.W7()) {
                sfd I = qj.I(getContext(), bw1Var2.a(), new y02(this, (byte) 13), this.a);
                this.n1 = I != null ? (ky0) I.a : null;
                return;
            }
        }
        k22 k22Var = this.H1;
        if (k22Var == this.p1 || k22Var == this.w1) {
            R0(true, 0, 0, this.W1, w0());
        } else {
            if (k22Var.W(true, 0, 0, this.W1, w0())) {
                return;
            }
            this.F4 = true;
            dismiss();
        }
    }

    public final void I() {
        k25 k25Var;
        s62 s62Var;
        int i;
        xy xyVar = this.f3;
        bra braVar = this.h2;
        if (braVar != null) {
            braVar.setRowHeight(xyVar.C);
        }
        o12 o12Var = this.e1;
        if (o12Var != null && (k25Var = this.c1) != null) {
            int left = o12Var.getLeft();
            int top = o12Var.getTop();
            int i2 = xyVar.h;
            int max = (int) Math.max(xyVar.u, 0.0f);
            int i3 = xyVar.i;
            int ceil = (int) Math.ceil(xyVar.E);
            Rect rect = this.f1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            k25Var.setBounds(rect);
            k25Var.setAlpha((int) (xyVar.F * 255.0f));
            rect.set(xyVar.h, (int) Math.floor(xyVar.G), xyVar.i, xyVar.e);
            rect.offset(i4, i5);
            k25 k25Var2 = this.d1;
            k25Var2.setBounds(rect);
            k25Var2.setAlpha((int) (xyVar.H * 255.0f));
            o12Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (chatAttachAlertPhotoLayout != null && (s62Var = chatAttachAlertPhotoLayout.Q) != null && s62Var.getFastScroll() != null && s62Var.getFastScroll().i0 != (i = ((int) (xyVar.E - xyVar.f)) + chatAttachAlertPhotoLayout.I1)) {
                s62Var.getFastScroll().i0 = i;
                if (s62Var.e1 != null && s62Var.getMeasuredHeight() != 0) {
                    s62Var.q1();
                    s62Var.p1(s62Var.getTop());
                    s62Var.e1.invalidate();
                }
            }
        }
        C(xyVar);
        p12 p12Var = this.X1;
        if (p12Var != null && p12Var.getVisibility() == 0) {
            u1();
        }
        if (xyVar.m && this.I1 != null) {
            k22 k22Var = this.H1;
            float f = xyVar.u - xyVar.q;
            if (k22Var.getTranslationY() != f) {
                k22Var.setTranslationY(f);
                k22Var.t();
            }
            k22 k22Var2 = this.I1;
            float f2 = xyVar.u - xyVar.k[1];
            if (k22Var2.getTranslationY() != f2) {
                k22Var2.setTranslationY(f2);
                k22Var2.t();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            k22 k22Var3 = i6 == 0 ? this.H1 : this.I1;
            if (k22Var3 != null) {
                k22Var3.R(xyVar);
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
        if (i == 6 && ol.I1(eVar)) {
            if (this.u1 == null) {
                c62 c62Var = new c62(this, getContext(), this.a, (this.I0 || this.V2) ? false : true);
                this.u1 = c62Var;
                this.F1[5] = c62Var;
                a62 a62Var = this.v4;
                if (a62Var != null) {
                    c62Var.setDelegate(a62Var);
                } else if (eVar instanceof bw1) {
                    c62Var.setDelegate(new y02(this, (byte) 20));
                }
            }
            d1(this.u1);
        }
    }

    public final void J0(boolean z) {
        boolean z2 = this.R2;
        stb stbVar = this.a;
        if (!z2 && z) {
            k92 k92Var = new k92(3, this, stbVar, getContext());
            this.U0 = k92Var;
            d1(k92Var);
        }
        int i = 1;
        if (this.r1 == null) {
            g32 g32Var = new g32(this, stbVar, getContext());
            this.r1 = g32Var;
            this.F1[3] = g32Var;
            g32Var.setupBlurredSearchField(this.K4);
            this.r1.setDelegate(new y02(this, (byte) 19));
            if (this.I0) {
                this.r1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            TLRPC.Chat chat = ((bw1) eVar).e;
            g32 g32Var2 = this.r1;
            if ((chat == null || ne2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                i = -1;
            }
            g32Var2.setMaxSelectedFiles(i);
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
            k92 k92Var = new k92(5, this, stbVar, getContext());
            this.U0 = k92Var;
            d1(k92Var);
        }
        if (this.q1 == null) {
            j42 j42Var = new j42(this, stbVar, getContext());
            this.q1 = j42Var;
            this.F1[2] = j42Var;
            j42Var.setupBlurredSearchField(this.K4);
            this.q1.setDelegate(new d22(this));
        }
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            TLRPC.Chat chat = ((bw1) eVar).e;
            this.q1.setMultipleSelectionAllowed(chat == null || ne2.N(chat) || !chat.slowmode_enabled);
        }
        d1(this.q1);
    }

    public final boolean L() {
        e eVar = this.k1;
        return (eVar instanceof bw1) && ((bw1) eVar).V4();
    }

    public final void L0(boolean z) {
        boolean z2 = this.O2;
        stb stbVar = this.a;
        if (!z2 && z) {
            k92 k92Var = new k92(4, this, stbVar, getContext());
            this.U0 = k92Var;
            d1(k92Var);
        }
        boolean z3 = false;
        if (this.v1 == null) {
            c52 c52Var = new c52(this.O0 ? 2 : 0, this, stbVar, getContext());
            this.v1 = c52Var;
            this.F1[4] = c52Var;
            c52Var.setDelegate(new e22(this));
        }
        int i = 1;
        if (this.I0) {
            this.v1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.k1;
            if (eVar instanceof bw1) {
                TLRPC.Chat chat = ((bw1) eVar).e;
                c52 c52Var2 = this.v1;
                if ((chat == null || ne2.N(chat) || !chat.slowmode_enabled) && this.L2 == null) {
                    i = -1;
                }
                c52Var2.setMaxSelectedFiles(i);
            } else {
                this.v1.setMaxSelectedFiles(this.W2);
                c52 c52Var3 = this.v1;
                if (!this.O0 && !this.X0) {
                    z3 = true;
                }
                c52Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        c52 c52Var4 = this.v1;
        c52Var4.r0 = this.O0;
        if (z) {
            d1(c52Var4);
        }
    }

    public final boolean M(CharSequence charSequence) {
        e eVar = this.k1;
        if (!(eVar instanceof bw1)) {
            return false;
        }
        return ChatActivityEnterView.O(this.N2, ((bw1) eVar).a(), eVar, charSequence);
    }

    public final void M0() {
        if (this.E3 == null && r0() > this.T.e && !this.S0 && this.I1 == null && J(this.H1)) {
            int currentItemTop = this.H1.getCurrentItemTop();
            int o0 = o0(this.H1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= o0) {
                return;
            }
            this.H1.getKeyboardList().B0(currentItemTop - o0, es7.Y3, j63.h);
        }
    }

    public final void N(int i) {
        int customActionBarColorKey;
        if (this.l3) {
            k22 k22Var = this.I1;
            if (k22Var == null) {
                k22Var = this.H1;
            }
            if ((k22Var instanceof r32) && (customActionBarColorKey = ((r32) k22Var).getCustomActionBarColorKey()) >= 0) {
                this.m3 = xtb.v0(customActionBarColorKey, this.a);
            }
            i = this.m3;
        }
        y25 y25Var = this.J4;
        if (y25Var.b != i) {
            y25Var.a(i);
            o1();
            o12 o12Var = this.e1;
            if (o12Var != null) {
                o12Var.invalidate();
            }
        }
    }

    public final int N0() {
        int i = this.g0;
        int i2 = this.h0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = ol.M(configuration.screenWidthDp);
            i2 = ol.M(configuration.screenHeightDp);
        }
        return ol.M(Math.min(i, i2) >= ol.M(600.0f) ? 58.0f : i > i2 ? 48.0f : 56.0f);
    }

    public final void O() {
        r12 r12Var = this.C2;
        if (r12Var == null) {
            return;
        }
        int childCount = r12Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            r12Var.getChildAt(i2);
        }
        boolean z = this.h3;
        int i3 = z ? xtb.Yg : xtb.j5;
        cy0 cy0Var = this.v2;
        stb stbVar = this.a;
        vub.X(cy0Var, i3, stbVar);
        int v0 = xtb.v0(z ? xtb.Yg : xtb.j5, stbVar);
        boolean z2 = (this.X3 && v0 == this.W3) ? false : true;
        this.X3 = true;
        this.W3 = v0;
        r7 r7Var = this.q2;
        if (z2) {
            r7Var.setIconColor(v0);
        }
        xtb.A1(xtb.v0(z ? xtb.Zg : xtb.I5, stbVar), r7Var.getBackground());
        int i4 = xtb.E8;
        r7Var.O(xtb.v0(i4, stbVar), false);
        r7Var.O(xtb.v0(i4, stbVar), true);
        r7Var.I(xtb.v0(xtb.G8, stbVar));
        r7 r7Var2 = this.s2;
        if (r7Var2 != null && z2) {
            r7Var2.setIconColor(v0);
        }
        r7 r7Var3 = this.u2;
        if (r7Var3 != null) {
            if (z2) {
                r7Var3.setIconColor(v0);
            }
            xtb.A1(xtb.v0(z ? xtb.Zg : xtb.I5, stbVar), r7Var3.getBackground());
        }
        t12 t12Var = this.N1;
        stb stbVar2 = t12Var.M;
        gw3 gw3Var = t12Var.a;
        int i5 = t12Var.L;
        if (i5 == 0) {
            gw3Var.setHintTextColor(xtb.v0(xtb.H6, stbVar2));
            int i6 = xtb.G6;
            gw3Var.setCursorColor(xtb.v0(i6, stbVar2));
            gw3Var.setTextColor(xtb.v0(i6, stbVar2));
        } else if (i5 == 2 || i5 == 3) {
            gw3Var.setHintTextColor(-1929379841);
            gw3Var.setTextColor(-1);
            gw3Var.setCursorColor(-1);
            gw3Var.setHandlesColor(-1);
            gw3Var.setHighlightColor(822083583);
            gw3Var.E = -1;
        } else {
            gw3Var.setHintTextColor(xtb.v0(xtb.t5, stbVar2));
            gw3Var.setTextColor(xtb.v0(xtb.j5, stbVar2));
        }
        t12Var.c.setColorFilter(new PorterDuffColorFilter(xtb.v0(xtb.Oe, stbVar2), PorterDuff.Mode.MULTIPLY));
        hw3 hw3Var = t12Var.d;
        if (hw3Var != null) {
            hw3Var.updateColors();
        }
        vub.l(r12Var, 21, xtb.A5, stbVar);
        int i7 = z ? xtb.Yg : xtb.j5;
        a aVar = this.g2;
        vub.l(aVar, 1, i7, stbVar);
        vub.l(aVar, 3, z ? xtb.Zg : xtb.I5, stbVar);
        vub.l(aVar, 5, z ? xtb.Yg : xtb.j5, stbVar);
        v1();
        int p0 = p0();
        xtb.A1(p0, this.r);
        this.f4 = p0;
        N(p0);
        this.d.invalidate();
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i >= k22VarArr.length) {
                H();
                return;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null) {
                k22Var.i();
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (t87.c3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(boolean z) {
        boolean z2;
        e eVar = this.k1;
        if (eVar == null || !(eVar instanceof bw1)) {
            return;
        }
        bw1 bw1Var = (bw1) eVar;
        nw3 nw3Var = this.h1 ? this.Y1 : this.N1;
        String obj = nw3Var != null ? nw3Var.getText().toString() : null;
        if (this.L2 == null) {
            k22 k22Var = this.H1;
            z2 = true;
            if (k22Var != null) {
            }
            if (q64.g(this.N2).e(obj, bw1Var.w8) <= 0) {
                t87 t87Var = bw1Var.F5;
                if (t87Var != null) {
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
        f22 f22Var = this.d;
        if (f22Var != null) {
            f22Var.setVisibility(4);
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
        k22 k22Var = this.j4;
        this.j4 = null;
        if (k22Var != null) {
            k22Var.z(false);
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
            r32 r32Var = (r32) longSparseArray.valueAt(i);
            if (r32Var != null) {
                ArrayList arrayList = this.n3;
                if (!arrayList.contains(r32Var)) {
                    arrayList.add(r32Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        V();
        int i2 = 1;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i2 >= k22VarArr.length) {
                break;
            }
            k22 k22Var2 = k22VarArr[i2];
            if (k22Var2 != null) {
                k22Var2.v();
                this.d.removeView(k22VarArr[i2]);
                k22VarArr[i2] = null;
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
        rs4.d(this.O1, utb.C(this.v0.e, this.w0.e, vre.a(this.x0.e), this.V2 ? 0.0f : 1.0f));
    }

    public final void Q0() {
        f22 f22Var;
        K();
        this.L3 = false;
        if (g0() != null) {
            F(0);
        }
        s22 s22Var = this.o3;
        s22Var.a = 0;
        s22Var.b = 0;
        s22Var.c = 0;
        s22Var.d = 0;
        s22Var.e = 0;
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            this.A3 = null;
            valueAnimator.cancel();
        }
        this.z3 = j1(this.H1);
        k22 k22Var = this.u3;
        if (k22Var != null) {
            this.u3 = null;
            k22Var.H();
        }
        this.v3 = false;
        k22 k22Var2 = this.H1;
        if (k22Var2 != null) {
            k22Var2.E();
        }
        k22 k22Var3 = this.I1;
        if (k22Var3 != null && k22Var3 != this.H1) {
            k22Var3.E();
        }
        this.q3 = false;
        this.r3 = false;
        if (this.s3 && (f22Var = this.d) != null) {
            f22Var.removeCallbacks(this.t3);
        }
        this.s3 = false;
        t12 t12Var = this.N1;
        if (t12Var != null && this.G4 != null) {
            l1();
        }
        if (t12Var != null) {
            t12Var.s(false);
            t12Var.e();
        }
        w12 w12Var = this.Y1;
        if (w12Var != null) {
            w12Var.s(false);
            w12Var.e();
        }
    }

    public final void R() {
        y12 y12Var = this.R1;
        q12 q12Var = this.Q1;
        p12 p12Var = this.X1;
        if (p12Var == null || p12Var.getVisibility() != 0 || p12Var.getAlpha() == 0.0f) {
            q12Var.setTranslationY(0.0f);
            y12Var.setAlpha(1.0f);
            return;
        }
        float f = this.s0.e;
        float abs = Math.abs(ol.S1(-1.0f, 1.0f, f));
        y12Var.setAlpha(abs * abs * abs * abs);
        q12Var.setTranslationY(ol.S1(0.0f, ((p12Var.getTranslationY() + p12Var.getTop()) - q12Var.getTop()) + ol.M(8.0f), j63.j.getInterpolation(f)));
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.M2) {
            return false;
        }
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            bw1 bw1Var = (bw1) eVar;
            TLRPC.Chat chat = bw1Var.e;
            if (bw1Var.i() != null || ((ne2.T(chat) && chat.megagroup) || !ne2.T(chat))) {
                zg7.s1(this.N2).X3.edit().putBoolean("silent_" + bw1Var.a(), !z).commit();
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
        k22 k22Var = this.H1;
        return qj.Y(this.N2, k0, f0() + (k22Var != null ? k22Var.getSelectedItemsCount() : 1), new qic() { // from class: j12
            @Override // qic
            public final void a(Object obj) {
                w22 w22Var = w22.this;
                w22Var.M2 = true;
                w22Var.d3.t0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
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
        ql1 ql1Var = this.O3;
        if (view != null) {
            view.removeOnLayoutChangeListener(ql1Var);
            this.P3 = null;
        }
        if (!z || (eVar = this.k1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.P3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(ql1Var);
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
        p12 p12Var;
        ?? r5;
        s12 s12Var;
        if (this.d == null || this.H1 == null || this.c4) {
            return;
        }
        xy xyVar = this.f3;
        xyVar.K = 0;
        RectF rectF = xyVar.A;
        RectF rectF2 = xyVar.y;
        int[] iArr = xyVar.b;
        float[] fArr = xyVar.k;
        xyVar.C = N0();
        ty tyVar = this.b;
        xyVar.a(tyVar.getWidth());
        xyVar.c = tyVar.getHeight();
        xyVar.d = this.d.getWidth();
        xyVar.e = this.d.getHeight();
        boolean z2 = this.l1;
        xyVar.f = z2 ? 0 : this.T.c;
        xyVar.g = this.T.e;
        int i2 = this.w;
        xyVar.h = i2;
        xyVar.i = this.d.getWidth() - i2;
        xyVar.j = q0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (xyVar.f + iArr[i3]) - xyVar.j;
        }
        k22 k22Var = this.I1;
        boolean z3 = k22Var != null && ((this.H1 instanceof p72) || (k22Var instanceof p72));
        xyVar.r = z3;
        xyVar.s = z3 ? this.i1 : 0.0f;
        q52 q52Var = this.i2;
        xyVar.l = q52Var != null ? q52Var.d : 0.0f;
        xyVar.a(this.g4);
        if (xyVar.m) {
            float f3 = xyVar.p;
            f = (ol.M(78.0f) * xyVar.o) + jg4.A(fArr[1], f3, xyVar.n, f3);
        } else if (xyVar.r) {
            float f4 = fArr[0];
            f = jg4.A(fArr[1], f4, xyVar.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = xyVar.l;
        xyVar.u = jg4.A(0.0f, max, f5, max) - xyVar.t;
        xyVar.v = 1.0f - f5;
        int i4 = this.f4;
        xyVar.w = i4;
        xyVar.x = Color.alpha(i4) == 255 && !z2;
        int M = ol.M(7.0f);
        rectF2.setEmpty();
        xyVar.z = 0.0f;
        p12 p12Var2 = this.X1;
        if (p12Var2 == null || p12Var2.getVisibility() != 0 || p12Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float s0 = s0(xyVar) + p12Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(p12Var2.getX() + f6, s0 + f6, (p12Var2.getX() + p12Var2.getWidth()) - f6, (s0 + p12Var2.getHeight()) - f6);
            xyVar.z = p12Var2.getAlpha();
        }
        rectF.setEmpty();
        xyVar.B = 0.0f;
        q12 q12Var = this.B2;
        if (q12Var != null) {
            p12Var = p12Var2;
            z(xyVar, q12Var, q12Var.getY(), M, M, q12Var.getAlpha());
        } else {
            p12Var = p12Var2;
        }
        q12 q12Var2 = this.M1;
        if (q12Var2 != null && (s12Var = this.L1) != null && s12Var.getAlpha() > 0.0f) {
            z(xyVar, q12Var2, q12Var2.getY(), M + s12Var.getTop() + ((int) this.Z2), 0, q12Var2.getAlpha() * s12Var.getAlpha());
        }
        q12 q12Var3 = this.Q1;
        if (q12Var3 != null) {
            float f7 = (p12Var == null || p12Var.getVisibility() != 0 || p12Var.getAlpha() == 0.0f) ? 0.0f : this.s0.e;
            if (f7 < f2) {
                z(xyVar, q12Var3, q12Var3.getTop(), 0, 0, (f2 - f7) * q12Var3.getAlpha());
            }
        }
        un unVar = this.I2;
        if (unVar != null) {
            int i5 = i;
            z(xyVar, unVar, unVar.getY(), i5 == true ? 1 : 0, i, unVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        xyVar.a((int) this.a0);
        xyVar.D = Math.max(xyVar.f, xyVar.u - ol.M(f2));
        k22 k22Var2 = this.I1;
        if (k22Var2 == null || q52Var == null || q52Var.d != 0.0f) {
            k22Var2 = this.H1;
        }
        float f8 = this.H1.k() ? 0.0f : f2;
        k22 k22Var3 = this.I1;
        if (k22Var3 != null) {
            f8 = jg4.A(k22Var3.k() ? 0.0f : f2, f8, xyVar.m ? xyVar.n : xyVar.r ? xyVar.s : f2, f8);
        }
        float M2 = ol.M(6.0f) + N0() + xyVar.f;
        if (!rectF2.isEmpty()) {
            M2 = jg4.A(rectF2.bottom + ol.M(5.33f), M2, xyVar.z, M2);
        }
        xyVar.E = M2;
        xyVar.F = (k22Var2.l() || q52Var == null || !q52Var.h || !q52Var.g) ? 0.0f : q52Var.d;
        xyVar.G = rectF.isEmpty() ? xyVar.e : rectF.top - ol.M(9.0f);
        xyVar.H = xyVar.B * f8;
        k22 k22Var4 = this.H1;
        k22 k22Var5 = this.I1;
        xyVar.a(iArr[r5]);
        xyVar.a(iArr[z]);
        xyVar.a(xyVar.c);
        xyVar.a(xyVar.d);
        xyVar.a(xyVar.e);
        xyVar.a(xyVar.f);
        xyVar.a(xyVar.g);
        xyVar.a(xyVar.h);
        xyVar.a(xyVar.i);
        xyVar.a(xyVar.j);
        xyVar.a(fArr[r5]);
        xyVar.a(fArr[z]);
        xyVar.a(xyVar.l);
        xyVar.a(xyVar.m ? f2 : 0.0f);
        xyVar.a(xyVar.n);
        xyVar.a(xyVar.o);
        xyVar.a(xyVar.p);
        xyVar.a(xyVar.q);
        xyVar.a(xyVar.r ? f2 : 0.0f);
        xyVar.a(xyVar.s);
        xyVar.a(xyVar.t);
        xyVar.a(xyVar.u);
        xyVar.a(xyVar.v);
        xyVar.a(xyVar.w >>> 16);
        xyVar.a(xyVar.w & 65535);
        xyVar.a(xyVar.x ? f2 : 0.0f);
        xyVar.a(rectF2.left);
        xyVar.a(rectF2.top);
        xyVar.a(rectF2.right);
        xyVar.a(rectF2.bottom);
        xyVar.a(xyVar.z);
        xyVar.a(rectF.left);
        xyVar.a(rectF.top);
        xyVar.a(rectF.right);
        xyVar.a(rectF.bottom);
        xyVar.a(xyVar.B);
        xyVar.a(xyVar.C);
        xyVar.a(xyVar.D);
        xyVar.a(xyVar.E);
        xyVar.a(xyVar.F);
        xyVar.a(xyVar.G);
        xyVar.a(xyVar.H);
        boolean z4 = (k22Var4 == xyVar.M && k22Var5 == xyVar.N && xyVar.K == xyVar.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= xyVar.K) {
                    break;
                }
                if (Float.compare(xyVar.I[i6], xyVar.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = xyVar.J;
        xyVar.J = xyVar.I;
        xyVar.I = fArr2;
        xyVar.L = xyVar.K;
        xyVar.M = k22Var4;
        xyVar.N = k22Var5;
        if (z4) {
            xyVar.a++;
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
        nw3 j0 = j0();
        this.h1 = z;
        nw3 j02 = j0();
        final byte b = 1;
        final boolean z3 = this.M1.getTag() != null;
        k22 k22Var = this.H1;
        final boolean z4 = this.h1 && (k22Var == this.p1 || k22Var == this.w1);
        p12 p12Var = this.X1;
        s12 s12Var = this.L1;
        if (z2) {
            p12Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = p12Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).setUpdateListener(new z02(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: a12
                public final /* synthetic */ w22 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    w22 w22Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                w22Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                w22Var.X1.setVisibility(8);
                            }
                            w22Var.w1();
                            break;
                    }
                }
            }).start();
            s12Var.setVisibility(0);
            s12Var.animate().translationY((z4 || !z3) ? s12Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(j63Var).setUpdateListener(new z02(this, r3)).withEndAction(new Runnable(this) { // from class: a12
                public final /* synthetic */ w22 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r4;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    w22 w22Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                w22Var.L1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                w22Var.X1.setVisibility(8);
                            }
                            w22Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            p12Var.setVisibility((z4 && z3) ? 0 : 8);
            p12Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            s12Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            s12Var.setTranslationY((z4 || !z3) ? s12Var.getMeasuredHeight() : 0.0f);
            s12Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (j0 != j02) {
            j0.m(true);
            j02.setText(om.cloneSpans(j0.getText()));
            j02.getEditText().setAllowTextEntitiesIntersection(j0.getEditText().getAllowTextEntitiesIntersection());
            if (j0.getEditText().isFocused()) {
                j02.getEditText().requestFocus();
                j02.getEditText().setSelection(j0.getEditText().getSelectionStart(), j0.getEditText().getSelectionEnd());
            }
        }
        ol.d3(new sr0(this, b));
    }

    public final void U() {
        lc1 lc1Var = new lc1(this, getContext(), this.a1, LaunchActivity.Q(), this.a, (byte) 1);
        this.G4 = lc1Var;
        lc1Var.p(new uu2(this));
        f22 f22Var = this.d;
        f22Var.addView(this.G4, f22Var.indexOfChild(this.M1), tye.e(-1, -1, 83));
        lc1 lc1Var2 = this.G4;
        lc1Var2.getAdapter().c = false;
        lc1Var2.getAdapter().d = false;
        lc1Var2.getAdapter().e = false;
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            lc1Var2.getAdapter().n0 = false;
            bw1 bw1Var = (bw1) eVar;
            p57 adapter = lc1Var2.getAdapter();
            bw1Var.i();
            TLRPC.Chat chat = bw1Var.e;
            adapter.getClass();
            adapter.m0 = chat;
            lc1Var2.getAdapter().V(bw1Var.s8);
            lc1Var2.getAdapter().f0 = bw1Var.e != null;
        } else {
            lc1Var2.getAdapter().n0 = true;
            lc1Var2.getAdapter().V(null);
            lc1Var2.getAdapter().f0 = false;
        }
        lc1Var2.getAdapter().g0 = false;
        l1();
    }

    public final void U0(int i, t87 t87Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (t87Var != null && (chatAttachAlertPhotoLayout = this.p1) != null) {
            chatAttachAlertPhotoLayout.o0();
        }
        if (this.L2 == t87Var && this.K2 == i) {
            return;
        }
        this.L2 = t87Var;
        if (t87Var != null && t87Var.z2()) {
            i = this.L2.I3() ? 2 : this.L2.U2() ? 1 : 0;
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
            r32 r32Var = (r32) arrayList.get(size);
            if ((r32Var != this.H1 || this.N) && r32Var != this.I1) {
                arrayList.remove(size);
                r32Var.v();
                ViewParent parent = r32Var.getParent();
                f22 f22Var = this.d;
                if (parent == f22Var) {
                    f22Var.removeView(r32Var);
                }
            }
        }
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.E1;
        this.E1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        p52 p52Var = this.C1;
        if (p52Var != null) {
            p52Var.setSendTransitionProgress(f);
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
        f22 f22Var;
        cn0 cn0Var = this.h4;
        if (cn0Var.f == z) {
            ua4 ua4Var = cn0Var.h;
            if (ua4Var != null && ua4Var.h) {
                return;
            }
            if (cn0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (f22Var = this.d) != null && f22Var.isAttachedToWindow();
        this.i4 = !z3;
        try {
            cn0Var.a(z, z3);
        } finally {
            this.i4 = false;
        }
    }

    public final void X() {
        pd pdVar = this.E4;
        if (pdVar != null) {
            this.E4 = null;
            pdVar.dismiss();
        }
        o82 o82Var = this.s1;
        if (o82Var != null) {
            pd pdVar2 = o82Var.x1;
            if (pdVar2 != null) {
                o82Var.x1 = null;
                pdVar2.dismiss();
            }
            d51 d51Var = o82Var.w1;
            if (d51Var != null && d51Var.isShowing()) {
                d51Var.X();
                d51Var.C0();
            }
        }
        o82 o82Var2 = this.t1;
        if (o82Var2 != null) {
            pd pdVar3 = o82Var2.x1;
            if (pdVar3 != null) {
                o82Var2.x1 = null;
                pdVar3.dismiss();
            }
            d51 d51Var2 = o82Var2.w1;
            if (d51Var2 != null && d51Var2.isShowing()) {
                d51Var2.X();
                d51Var2.C0();
            }
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0() && PhotoViewer.r0().b2 == this) {
            PhotoViewer.r0().z(false, true);
        }
        qy1 qy1Var = this.m1;
        if (qy1Var != null) {
            this.m1 = null;
            qy1Var.f(false);
        }
        ky0 ky0Var = this.n1;
        if (ky0Var != null) {
            this.n1 = null;
            if (ky0Var.isShowing()) {
                ky0Var.dismiss();
            }
        }
        this.F4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.p0(false);
        }
        t12 t12Var = this.N1;
        if (t12Var != null) {
            ol.u1(t12Var.getEditText());
        }
        w12 w12Var = this.Y1;
        if (w12Var != null) {
            ol.u1(w12Var.getEditText());
        }
        d0();
        if (this.C4 != null) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = this.O;
            if (p1Var != null) {
                ol.r(p1Var);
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
            f22 f22Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) View.TRANSLATION_Y, ol.M(10.0f) + (f22Var != null ? f22Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, fo.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(j63.g);
            this.y.addListener(new qy(this, b));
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
            w22 w22Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.v1 = (w22Var.Z1 == 0 || w22Var.G0) ? false : true;
        }
    }

    public final void Z(k22 k22Var) {
        p72 p72Var = this.w1;
        if (k22Var == p72Var) {
            p72Var.f0 = false;
            ViewPropertyAnimator viewPropertyAnimator = p72Var.d0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                p72Var.d0 = null;
            }
            p72Var.O.setAlpha(0.0f);
            p72Var.V = null;
            o72 o72Var = p72Var.M;
            ArrayList arrayList = o72Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((n72) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    m72 m72Var = (m72) arrayList2.get(i2);
                    eva evaVar = m72Var.s;
                    if (evaVar != null) {
                        evaVar.b(m72Var.O.z);
                        m72Var.s = null;
                    }
                }
            }
            arrayList.clear();
            o72Var.c.clear();
            o72Var.h = new ArrayList();
            o72Var.d = new HashMap();
            o72Var.requestLayout();
            p72Var.f0();
        }
        k22Var.setVisibility(8);
        if (k22Var != this.p1) {
            ViewParent parent = k22Var.getParent();
            f22 f22Var = this.d;
            if (parent == f22Var) {
                f22Var.removeView(k22Var);
            }
        }
        k22Var.A();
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
            if ((eVar instanceof bw1) && !((bw1) eVar).y()) {
                z2 = true;
                if (this.A4 == z2) {
                    if (z2) {
                        zg7.s1(this.N2).Q1().b();
                    }
                    this.A4 = z2;
                    ImageView imageView = this.C0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.E0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    j63 j63Var = j63.h;
                    scaleY.setInterpolator(j63Var).setDuration(420L).withEndAction(new g12(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(j63Var).setDuration(420L).withEndAction(new g12(this, z2, b)).start();
                    if (z2) {
                        oc ocVar = this.D0;
                        Objects.requireNonNull(ocVar);
                        imageView.postDelayed(new nc(ocVar, (byte) 1), 220L);
                        oc ocVar2 = this.F0;
                        Objects.requireNonNull(ocVar2);
                        imageView2.postDelayed(new nc(ocVar2, (byte) 1), 220L);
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

    @Override // fy0
    public final void a() {
        this.H1.K();
        if (this.h2 != null) {
            n0();
        }
        ol.h2(pf6.M0(2131754917, "AccDescrAttachButton"));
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
        if (longSparseArray.get(j) != null && Objects.equals(str, ((r32) longSparseArray.get(j)).getStartCommand())) {
            r32 r32Var = (r32) longSparseArray.get(j);
            if (r32Var.S) {
                r32Var.S = false;
            }
            z3 = true;
            if (longSparseArray.get(j) != null) {
                ((r32) longSparseArray.get(j)).U.setSwipeOffsetAnimationDisallowed(z3);
                e1((k22) longSparseArray.get(j), -j, z2);
                if (z) {
                    r32 r32Var2 = (r32) longSparseArray.get(j);
                    TLRPC.User X1 = zg7.s1(r32Var2.Q).X1(Long.valueOf(r32Var2.L));
                    ArrayList<TLRPC.TL_attachMenuBot> arrayList = hw6.d0(r32Var2.Q).b.bots;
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
                        if (tL_attachMenuBot.bot_id == r32Var2.L) {
                            break;
                        }
                    }
                    if (tL_attachMenuBot != null) {
                        ol.e3(new fz1(r32Var2, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? pf6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753123, X1.first_name) : pf6.a0("BotAttachMenuShortcatAddedSide", null, 2131753122, X1.first_name) : pf6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753124, X1.first_name), (byte) 11), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.k1;
        if (eVar instanceof bw1) {
            r32 r32Var3 = new r32(this, this.a, getContext());
            r32 r32Var4 = (r32) longSparseArray.get(j);
            if (r32Var4 != null) {
                ArrayList arrayList2 = this.n3;
                if (!arrayList2.contains(r32Var4)) {
                    arrayList2.add(r32Var4);
                }
            }
            longSparseArray.put(j, r32Var3);
            ((r32) longSparseArray.get(j)).setDelegate(new v12(this, r32Var3, str, j));
            bw1 bw1Var = (bw1) eVar;
            t87 replyingMessageObject = bw1Var.a0.getReplyingMessageObject();
            r32 r32Var5 = (r32) longSparseArray.get(j);
            long a = bw1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long j7 = bw1Var.j7();
            mx0 mx0Var = r32Var5.J;
            int i3 = this.N2;
            r32Var5.Q = i3;
            r32Var5.M = a;
            r32Var5.L = j;
            r32Var5.O = i2;
            r32Var5.P = j7;
            r32Var5.R = str;
            a8 a8Var = r32Var5.a0;
            if (a8Var != null) {
                hw6.d0(i3);
                a8Var.setVisibility(0);
            }
            z3 = true;
            mx0Var.setBotUser(zg7.s1(i3).X1(Long.valueOf(j)));
            mx0Var.p(i3, j);
            TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
            tL_messages_requestWebView.peer = zg7.s1(i3).j1(a);
            tL_messages_requestWebView.bot = zg7.s1(i3).o1(j);
            tL_messages_requestWebView.silent = false;
            tL_messages_requestWebView.platform = "android";
            if (a < 0 && (N0 = zg7.s1(i3).N0(-a)) != null && (peer = N0.default_send_as) != null) {
                tL_messages_requestWebView.send_as = zg7.s1(i3).m1(peer);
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
                    tL_inputReplyToMessage.monoforum_peer_id = zg7.s1(i3).j1(j7);
                    tL_messages_requestWebView.reply_to.flags |= 32;
                }
                tL_messages_requestWebView.flags |= 1;
            } else if (j7 != 0) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = zg7.s1(i3).j1(j7);
                tL_messages_requestWebView.flags |= 1;
            }
            JSONObject u = ux0.u(r32Var5.c, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_messages_requestWebView.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_messages_requestWebView.flags |= 4;
            }
            ConnectionsManager.getInstance(i3).sendRequest(tL_messages_requestWebView, new j32(r32Var5, i3, b));
            es7.f(i3).b(r32Var5, es7.z1);
            if (longSparseArray.get(j) != null) {
            }
        }
        z3 = true;
        if (longSparseArray.get(j) != null) {
        }
    }

    @Override // fy0
    public final boolean b() {
        return true;
    }

    public final void b0(c cVar) {
        String M0 = pf6.M0(2131752079, null);
        cy0 cy0Var = this.v2;
        cy0Var.setText(M0);
        this.b2 = false;
        this.B2.setVisibility(8);
        this.Z1 = (byte) 1;
        this.G0 = true;
        this.H0 = true;
        this.o1 = false;
        this.K0 = cVar;
        r7 r7Var = this.w2;
        if (r7Var != null) {
            cy0Var.setTranslationY(-ol.M(8.0f));
            r7Var.setVisibility(0);
            r7Var.setClickable(true);
            r7Var.setAlpha(1.0f);
            r7Var.setScaleX(1.0f);
            r7Var.setScaleY(1.0f);
        }
    }

    public final void b1(e eVar) {
        if ((eVar instanceof bw1) && ne2.V(((bw1) eVar).e)) {
            new b41(this.y2, this.a).f(zg7.s1(this.N2).l4.q1.f(), new fz1(this, eVar, (byte) 5)).j();
        }
    }

    @Override // wy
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

    public final void c0(r22 r22Var, boolean z) {
        boolean z2;
        boolean z3 = this.Z1 != 0 || this.c2 || this.G0 || this.O0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            r22Var.c = pf6.M0(2131753943, null);
            r22Var.d = new sr0(this, b2);
            r22Var.e = (byte) 3;
        } else if (this.x2 || z3) {
            cy0 cy0Var = this.v2;
            r22Var.c = cy0Var != null ? cy0Var.getText() : null;
            if (this.N0 && this.Z1 != 2 && this.x2 && !z3) {
                r22Var.d = new sr0(this, b);
                r22Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        r22Var.g = ((z4 || z) && this.x2 && this.Z1 == 0 && !this.c2) || (z4 && !this.G0 && !this.c2 && (!(this.Z1 == 0 && this.x2) && (this.P2 || this.Q2)));
        if (z4 && this.x2 && this.o1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.u0()) {
                z2 = true;
                r22Var.h = z2;
                r22Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
            }
        }
        z2 = false;
        r22Var.h = z2;
        r22Var.i = (z4 || !this.H0 || this.w2 == null) ? false : true;
    }

    public final boolean c1(boolean z, boolean z2) {
        t12 t12Var;
        float f;
        int i;
        k22 k22Var;
        this.t0.a(z, true);
        q12 q12Var = this.M1;
        if (z == (q12Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.V1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        q12Var.setTag(z ? 1 : null);
        t12 t12Var2 = this.N1;
        if (t12Var2.getEditText().isFocused()) {
            j(t12Var2.getEditText());
        }
        t12Var2.m(true);
        this.Y1.m(true);
        q52 q52Var = this.i2;
        q12 q12Var2 = this.B2;
        q12 q12Var3 = this.Q1;
        if (z) {
            if (!this.O0) {
                q12Var.setVisibility(0);
            }
            q12Var3.setVisibility(0);
        } else if (this.b2 && !q52Var.f) {
            q12Var2.setVisibility(0);
        }
        k22 k22Var2 = this.H1;
        boolean z3 = (k22Var2 == this.p1 || k22Var2 == this.w1) && this.h1;
        p12 p12Var = this.X1;
        s12 s12Var = this.L1;
        y12 y12Var = this.R1;
        if (z2) {
            this.V1 = new AnimatorSet();
            if (z3) {
                p12Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(q12Var, (Property<q12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(s12Var, (Property<s12, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                t12Var = t12Var2;
            } else {
                s12Var.setVisibility(0);
                t12Var = t12Var2;
                arrayList.add(ObjectAnimator.ofFloat(s12Var, (Property<s12, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(p12Var, (Property<p12, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(q12Var3, (Property<q12, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(q12Var3, (Property<q12, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(q12Var3, (Property<q12, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(y12Var, (Property<y12, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(y12Var, (Property<y12, Float>) property3, z ? 1.0f : 0.2f));
            if (q52Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(q12Var, (Property<q12, Float>) View.TRANSLATION_Y, z ? 0.0f : ol.M(48.0f)));
            } else if (this.b2) {
                arrayList.add(ObjectAnimator.ofFloat(q12Var2, (Property<q12, Float>) View.TRANSLATION_Y, z ? ol.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(q12Var2, (Property<q12, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new z02(this, b));
                arrayList.add(ofFloat);
            }
            this.V1.playTogether(arrayList);
            this.V1.setInterpolator(new DecelerateInterpolator());
            this.V1.setDuration(180L);
            this.V1.addListener(new y5(this, z, z3, b));
            this.V1.start();
            i = 0;
        } else {
            t12Var = t12Var2;
            q12Var.setAlpha(z ? 1.0f : 0.0f);
            s12Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                s12Var.setVisibility(0);
                f = 0.0f;
                s12Var.setTranslationY(0.0f);
            }
            q12Var3.setScaleX(z ? 1.0f : 0.2f);
            q12Var3.setScaleY(z ? 1.0f : 0.2f);
            q12Var3.setAlpha(z ? 1.0f : f);
            p12Var.setVisibility((z && z3) ? i : 8);
            p12Var.setAlpha((z && z3) ? 1.0f : f);
            y12Var.setScaleX(z ? 1.0f : 0.2f);
            y12Var.setScaleY(z ? 1.0f : 0.2f);
            if (q52Var.f) {
                q12Var.setTranslationY(z ? f : ol.M(48.0f));
            } else if (this.b2 && ((k22Var = this.H1) == null || k22Var.X())) {
                q12Var2.setTranslationY(z ? ol.M(84.0f) : f);
            }
            if (!z) {
                q12Var.setVisibility(4);
                q12Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.H1.getSelectedItemsCount());
        }
        y12Var.g(i, z2);
        y12Var.i(f0() + this.H1.getSelectedItemsCount(), this.L2 != null ? 0L : zg7.s1(this.N2).M1(k0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t12Var.getLayoutParams();
        int max = Math.max(ol.M(48.0f), y12Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            t12Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // wy
    public void d() {
        q22 q22Var = this.d3;
        if (q22Var == null || this.B4) {
            this.C4 = null;
            P0();
        } else {
            p1 p1Var = new p1(this, (byte) 16);
            this.C4 = p1Var;
            q22Var.n(p1Var);
        }
    }

    public final void d0() {
        k22 k22Var;
        if (this.E == 1) {
            xy xyVar = this.f3;
            float f = xyVar.t;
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
            c22 c22Var = this.Q3;
            c22Var.getClass();
            c22Var.b(this, valueOf.floatValue());
            this.E = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            po1 po1Var = this.T3;
            this.T3 = null;
            if (po1Var != null) {
                po1Var.run();
            }
            this.B2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.U3;
            if (valueAnimator != null) {
                this.U3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (k22Var = this.H1) == null) {
                xyVar.t = 0.0f;
                k22 k22Var2 = this.H1;
                if (k22Var2 != null) {
                    k22Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new sk(this, k22Var, (byte) 7));
            ofFloat.addListener(new v5(this, k22Var, (byte) 14));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(j63.f);
            this.U3 = ofFloat;
            ofFloat.start();
        }
    }

    public final void d1(k22 k22Var) {
        long j = this.f2;
        k92 k92Var = this.U0;
        if (k22Var == k92Var) {
            j = k92Var.L;
        } else if (k22Var == this.p1) {
            j = 1;
        } else if (k22Var == this.r1) {
            j = 3;
        } else if (k22Var == this.v1) {
            j = 4;
        } else if (k22Var == this.q1) {
            j = 5;
        } else if (k22Var == this.u1) {
            j = 6;
        } else if (k22Var == this.s1) {
            j = 9;
        } else if (k22Var == this.x1) {
            j = 10;
        } else if (k22Var == this.y1) {
            j = 11;
        } else if (k22Var == this.t1) {
            j = 12;
        } else if (k22Var == this.z1) {
            j = 14;
        } else if (k22Var == this.A1) {
            j = 13;
        } else if (k22Var == this.B1) {
            j = 16;
        } else if (k22Var == this.C1) {
            j = 17;
        }
        e1(k22Var, j, true);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != es7.T0 && i != es7.Z4 && i != es7.F1) {
            if (i == es7.i5) {
                this.L0 = zg7.s1(ygc.t0).H0();
            }
        } else {
            p22 p22Var = this.E2;
            if (p22Var != null) {
                p22Var.f();
            }
        }
    }

    @Override // wy, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        w12 w12Var;
        t12 t12Var;
        if (this.H1.w() || this.N) {
            return;
        }
        k22 k22Var = this.H1;
        p52 p52Var = this.C1;
        byte b = 0;
        boolean z = (k22Var != p52Var || p52Var == null || p52Var.W || p52Var.a1 == null) ? false : true;
        this.D1 = z;
        if (!z && (t12Var = this.N1) != null) {
            j(t12Var.getEditText());
        }
        if (!this.D1 && (w12Var = this.Y1) != null) {
            j(w12Var.getEditText());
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
                k22[] k22VarArr = this.F1;
                if (i >= k22VarArr.length) {
                    break;
                }
                k22 k22Var2 = k22VarArr[i];
                if (k22Var2 != null && this.H1 != k22Var2) {
                    k22Var2.w();
                }
                i++;
            }
            ol.p3(this, lo2.o(xtb.v0(xtb.a7, stbVar), 0), true, new y02(this, b2));
            if (eVar != null) {
                ol.m3(this, eVar.isLightStatusBar());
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
        String M0 = pf6.M0(2131751356, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131751357, null);
        alertDialog$Builder.j(pf6.M0(2131751363, null), new y02(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(pf6.M0(2131752562, null), new y02(this, b3));
        pdVar.setOnCancelListener(new at0(this, b3));
        pdVar.O = new o1(this, b2);
        this.E4 = pdVar;
        pdVar.show();
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            vub.X(textView, xtb.q7, stbVar);
        }
    }

    public final void e0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.N) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                ol.e3(new qt1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.A2 = false;
                return;
            }
        }
        u(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            ol.d3(new fz1(this, editTextBoldCursor, (byte) 6));
        }
    }

    public final void e1(k22 k22Var, long j, boolean z) {
        c72 c72Var;
        c72 c72Var2;
        int i;
        if (this.z2 == null && this.I1 == null && this.V1 == null) {
            k22 k22Var2 = this.H1;
            if (k22Var2 == k22Var) {
                k22Var2.V();
                return;
            }
            o82 o82Var = this.t1;
            e eVar = this.k1;
            if (k22Var == o82Var && !ygc.h(this.N2).p()) {
                new dq8(eVar, 39, false).show();
                return;
            }
            this.w0.a(j == 1, z);
            this.y0.h(Long.valueOf(j), z);
            this.H2 = false;
            this.F2 = false;
            this.J2 = 0.0f;
            this.I2.setVisibility(8);
            RadialProgressView radialProgressView = this.G2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            q12 q12Var = this.B2;
            q12Var.setAlpha(1.0f);
            q12Var.setTranslationY(this.J2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = this.G1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((r32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            this.f2 = j;
            r12 r12Var = this.C2;
            int childCount = r12Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = r12Var.getChildAt(i3);
                if (childAt instanceof m22) {
                    ((m22) childAt).b(true);
                } else if (childAt instanceof l22) {
                    ((l22) childAt).a(true);
                }
            }
            this.I1 = k22Var;
            bra braVar = this.h2;
            if (braVar != null) {
                braVar.v(false);
            }
            q52 q52Var = this.i2;
            if (q52Var.d == 0.0f) {
                p1(this.I1);
            }
            boolean z2 = this.I1.q() != 0;
            if (q52Var.g != z2) {
                q52Var.g = z2;
                q52Var.a();
            }
            S();
            this.H1.B();
            k22 k22Var3 = this.I1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if (k22Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            this.I1.T(this.H1);
            this.I1.setVisibility(0);
            A(this.I1);
            K();
            if (k22Var.getParent() != null) {
                this.d.removeView(this.I1);
            }
            int indexOfChild = this.d.indexOfChild(this.H1);
            if (this.I1.getParent() != this.d) {
                O0(this.I1);
                f22 f22Var = this.d;
                k22 k22Var4 = this.I1;
                if (k22Var4 != this.u1) {
                    indexOfChild++;
                }
                f22Var.addView(k22Var4, indexOfChild, tye.c(-1.0f, -1));
            }
            sr0 sr0Var = new sr0(this, (byte) 7);
            k22 k22Var5 = this.H1;
            boolean z3 = k22Var5 instanceof p72;
            c22 c22Var = this.j1;
            if (z3 || (this.I1 instanceof p72)) {
                int max = Math.max(this.I1.getWidth(), this.H1.getWidth());
                k22 k22Var6 = this.I1;
                if (k22Var6 instanceof p72) {
                    k22Var6.setTranslationX(max);
                    k22 k22Var7 = this.H1;
                    if ((k22Var7 instanceof ChatAttachAlertPhotoLayout) && (c72Var2 = ((ChatAttachAlertPhotoLayout) k22Var7).e0) != null) {
                        c72Var2.setVisibility(4);
                    }
                } else {
                    this.H1.setTranslationX(-max);
                    k22 k22Var8 = this.I1;
                    if (k22Var8 == chatAttachAlertPhotoLayout && (c72Var = ((ChatAttachAlertPhotoLayout) k22Var8).e0) != null) {
                        c72Var.setVisibility(0);
                    }
                }
                this.I1.setAlpha(1.0f);
                this.H1.setAlpha(1.0f);
                k22 k22Var9 = this.H1;
                if (z) {
                    c22Var.getClass();
                    c22Var.b(k22Var9, 0.0f);
                    this.d.getViewTreeObserver().addOnPreDrawListener(new tg1(this, k22Var, sr0Var, (byte) 1));
                } else {
                    k22Var9.C(1.0f);
                    this.I1.C(1.0f);
                    this.H1.t();
                    this.I1.t();
                    this.d.invalidate();
                    k22 k22Var10 = this.H1;
                    c22Var.getClass();
                    c22Var.b(k22Var10, 1.0f);
                    sr0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = this.p2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.p2 = null;
                }
                this.S0 = false;
                if (q52Var.f) {
                    q52Var.f = false;
                    this.u0.a(false, true);
                    if (this.b2 && this.M1.getTag() == null) {
                        q12Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        ol.m3(this, eVar.isLightStatusBar());
                    }
                }
                T();
                xy xyVar = this.f3;
                xyVar.p = Math.max(xyVar.k[0], 0.0f);
                xyVar.q = xyVar.u;
                xyVar.n = 0.0f;
                xyVar.o = 0.0f;
                xyVar.m = true;
                this.I1.setAlpha(0.0f);
                k22 k22Var11 = this.H1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.H1, c22Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(q52Var, q52.i, q52Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(j63.f);
                animatorSet2.addListener(new b22(this, xyVar, sr0Var, k22Var11, (byte) 0));
                this.z2 = animatorSet2;
                k22 k22Var12 = this.H1;
                c22Var.getClass();
                c22Var.b(k22Var12, 0.0f);
                animatorSet2.start();
            } else {
                k22Var5.setAlpha(0.0f);
                sr0Var.run();
                u1();
                this.d.invalidate();
            }
            a aVar = this.g2;
            if (aVar != null) {
                boolean z4 = k22Var instanceof r32;
                r32 r32Var = z4 ? (r32) k22Var : null;
                if (r32Var == null || !r32Var.i0) {
                    i = 0;
                    if (this.l3) {
                        this.l3 = false;
                        this.b1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        v1();
                        B0();
                    }
                } else {
                    int customActionBarColorKey = r32Var.getCustomActionBarColorKey();
                    stb stbVar = this.a;
                    int v0 = customActionBarColorKey >= 0 ? xtb.v0(customActionBarColorKey, stbVar) : r32Var.getCustomActionBarBackground();
                    boolean z5 = r32Var.l0;
                    this.b1 = z5;
                    this.m3 = v0;
                    this.l3 = true;
                    pw0 pw0Var = new pw0();
                    pw0Var.c(pw0Var.a, z5 ? v0 : 0, stbVar);
                    pw0Var.c(pw0Var.b, z5 ? v0 : 0, stbVar);
                    aVar.updateColors();
                    pw0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (braVar != null) {
                        int a = pw0Var.a(xtb.G6);
                        braVar.setTitleColor(a);
                        i = 0;
                        braVar.d0(a, false);
                        braVar.c0(pw0Var.a(xtb.u8), false);
                        braVar.h0();
                    } else {
                        i = 0;
                    }
                    N(v0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? ol.M(46.0f) : j == 4 ? ol.M(84.0f) : i);
            }
        }
    }

    public final int f0() {
        x87 x87Var;
        v87 v87Var;
        e eVar = this.k1;
        if (!(eVar instanceof bw1) || (x87Var = ((bw1) eVar).x5) == null || (v87Var = x87Var.b) == null) {
            return 0;
        }
        return v87Var.g.size();
    }

    public final void f1(boolean z, Boolean bool) {
        w22 w22Var;
        if (this.s1 == null) {
            w22Var = this;
            o82 o82Var = new o82(w22Var, getContext(), false, this.a, bool);
            w22Var.s1 = o82Var;
            w22Var.F1[1] = o82Var;
            o82Var.setDelegate(new y02(w22Var, (byte) 18));
        } else {
            w22Var = this;
        }
        w22Var.e1(w22Var.s1, 9L, z);
    }

    @Override // wy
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
        q12 q12Var;
        q12 q12Var2;
        q12 q12Var3;
        un unVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.p3;
        if (viewArr != null || (q12Var = this.M1) == null || (q12Var2 = this.Q1) == null || (q12Var3 = this.B2) == null || (unVar = this.I2) == null || (radialProgressView = this.G2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {q12Var, q12Var2, q12Var3, unVar, radialProgressView};
        this.p3 = viewArr2;
        return viewArr2;
    }

    public final void g1(int i) {
        s22 s22Var = this.o3;
        int i2 = s22Var.c - i;
        if (i2 > 0) {
            k22 k22Var = this.H1;
            RecyclerView keyboardList = k22Var != null ? k22Var.getKeyboardList() : null;
            if (keyboardList != null && keyboardList.isShown() && keyboardList.getLayoutManager() != null) {
                i2 = Math.min(i2, Math.max(0, keyboardList.canScrollVertically(1) ? (keyboardList.computeVerticalScrollRange() - keyboardList.computeVerticalScrollOffset()) - keyboardList.computeVerticalScrollExtent() : 0));
            }
            if (i2 > 0) {
                s22Var.c -= i2;
                this.d.requestLayout();
            }
        }
    }

    @Override // wy
    public final ArrayList h() {
        ArrayList<xub> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            k22[] k22VarArr = this.F1;
            if (i >= k22VarArr.length) {
                arrayList.add(new xub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.i5));
                return arrayList;
            }
            k22 k22Var = k22VarArr[i];
            if (k22Var != null && (themeDescriptions = k22Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final TLRPC.Chat h0() {
        e eVar = this.k1;
        return eVar instanceof bw1 ? ((bw1) eVar).e : zg7.s1(this.N2).M0(Long.valueOf(-this.a1));
    }

    public final void h1(boolean z) {
        this.v3 = false;
        k22 k22Var = this.u3;
        if (k22Var != null) {
            this.u3 = null;
            k22Var.H();
        }
        k22 k22Var2 = this.H1;
        if (k22Var2 == null) {
            return;
        }
        this.u3 = k22Var2;
        s22 s22Var = this.o3;
        int i = s22Var.a;
        int i2 = this.b0;
        if (i2 < 0) {
            i2 = this.T.g;
        }
        this.w3 = Math.max(i, Math.max(0, i2 - this.T.e));
        this.x3 = s22Var.a;
        this.y3 = z;
        if ((this.H1 instanceof r32) && !this.H2) {
            this.B2.setVisibility(z ? 8 : 0);
        }
        this.u3.I(z);
    }

    public final float i0() {
        return r3.getMeasuredHeight() - ((1.0f - this.M1.getAlpha()) * (r3.getMeasuredHeight() - ol.M(84.0f)));
    }

    public final void i1() {
        k22 k22Var;
        int i;
        if (this.N1 == null || this.Y1 == null || (k22Var = this.H1) == null) {
            return;
        }
        if (k22Var.getOwnEmojiPanelView() != null) {
            i = this.H1.p() ? this.H1.getOwnEmojiPadding() : 0;
        } else {
            nw3 j0 = j0();
            int emojiPadding = j0.e ? j0.getEmojiPadding() : 0;
            if (j0.N) {
                this.q3 = true;
            }
            i = emojiPadding;
        }
        oy oyVar = this.H;
        if (i <= 0) {
            if (oyVar.w == 0 || this.r3) {
                return;
            }
            this.r3 = true;
            oyVar.i(this.q3 && !this.G);
            return;
        }
        this.q3 = false;
        if (oyVar.w != i || oyVar.s == 1 || this.r3) {
            this.r3 = false;
            oyVar.g(i);
            t0(r0());
        }
    }

    public final nw3 j0() {
        k22 k22Var;
        return (this.h1 && ((k22Var = this.H1) == this.p1 || k22Var == this.w1)) ? this.Y1 : this.N1;
    }

    public final long k0() {
        e eVar = this.k1;
        return eVar instanceof bw1 ? ((bw1) eVar).a() : this.a1;
    }

    public final void k1(boolean z, boolean z2) {
        k22 k22Var;
        this.u0.a(z, z2);
        q52 q52Var = this.i2;
        if (z != q52Var.f) {
            q52Var.f = z;
            AnimatorSet animatorSet = this.p2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.p2 = null;
            }
            q12 q12Var = this.B2;
            if (!z && this.b2 && this.M1.getTag() == null) {
                q12Var.setVisibility(0);
            }
            e eVar = this.k1;
            if (eVar != null) {
                if (z) {
                    ol.m3(this, lo2.h(xtb.v0(this.h3 ? xtb.kh : xtb.h5, this.a)) > 0.699999988079071d);
                } else {
                    ol.m3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.b2 && ((k22Var = this.H1) == null || k22Var.X())) {
                    q12Var.setVisibility(4);
                }
                q52Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.p2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - q52Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(q52Var, q52.i, z ? 1.0f : 0.0f));
            this.p2.playTogether(arrayList);
            this.p2.addListener(new y7((byte) 15, (Object) this, z));
            this.p2.setInterpolator(j63.g);
            this.p2.setDuration(220L);
            this.p2.start();
        }
    }

    public final int l0() {
        p12 p12Var;
        int N0 = N0() + ol.M(7.0f);
        return (!this.h1 || (p12Var = this.X1) == null || p12Var.getVisibility() != 0 || p12Var.getAlpha() <= 0.0f) ? N0 : ol.V1(p12Var.getAlpha(), N0, p12Var.getMeasuredHeight() + ol.M(11.0f) + ol.M(1.0f) + m0());
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.P1;
        t12 t12Var = this.N1;
        t12Var.getLocationOnScreen(iArr);
        if (this.G4 != null) {
            k22 k22Var = this.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.p1;
            if ((k22Var == chatAttachAlertPhotoLayout || k22Var == this.w1) && this.h1) {
                p12 p12Var = this.X1;
                alpha = (p12Var.getAlpha() * p12Var.getMeasuredHeight()) + (p12Var.getY() - this.G4.getTop());
            } else {
                alpha = (-t12Var.getHeight()) - this.o3.a;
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
        return (ol.M(6.0f) + (ol.M(23.0f) + ((N0() / 2) - ol.M(1.0f)))) - ol.M(11.0f);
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
            y12 y12Var = this.R1;
            if (selectedItemsCount == 0) {
                y12Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    y12Var.g(selectedItemsCount, i != 0);
                    y12Var.a();
                } else {
                    y12Var.g(selectedItemsCount, true);
                    y12Var.a();
                }
            }
            this.H1.P(selectedItemsCount);
            P(i != 0);
            if (this.H1 == this.p1 && ((this.k1 instanceof bw1) || this.Z1 != 0 || this.c2)) {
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
            t87 t87Var = this.L2;
            long M1 = (t87Var == null || t87Var.p5()) ? zg7.s1(this.N2).M1(k0()) : 0L;
            k22 k22Var = this.H1;
            y12Var.i(f0() + (k22Var != null ? k22Var.getSelectedItemsCount() : 0), M1, true);
            t12 t12Var = this.N1;
            if (t12Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t12Var.getLayoutParams();
                int max = Math.max(ol.M(48.0f), y12Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    t12Var.setLayoutParams(marginLayoutParams);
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
            this.d.addView(kraVar, tye.c(-1.0f, -1));
        }
        return this.k2;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            nw3 nw3Var = i == 0 ? this.N1 : this.Y1;
            r44 emojiView = nw3Var != null ? nw3Var.getEmojiView() : null;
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

    public final int o0(k22 k22Var) {
        int q0 = (q0() + k22Var.getButtonsHideOffset()) - ol.M(13.0f);
        return k22Var == this.p1 ? Math.min(q0, l0()) : q0;
    }

    public final void o1() {
        k25 k25Var = this.d1;
        if (k25Var != null) {
            k25Var.updateColors();
            k25Var.invalidateSelf();
        }
        k25 k25Var2 = this.c1;
        if (k25Var2 != null) {
            k25Var2.updateColors();
            k25Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g1;
            if (i >= arrayList.size()) {
                return;
            }
            ((k25) arrayList.get(i)).updateColors();
            ((k25) arrayList.get(i)).invalidateSelf();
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
        if (this.j2 && (braVar = this.h2) != null && braVar.S()) {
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

    @Override // wy, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.k1;
        if (eVar != null) {
            ol.m3(this, eVar.isLightStatusBar());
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
            return xtb.v0(xtb.kh, stbVar);
        }
        boolean b = stbVar != null ? stbVar.b() : xtb.I.o();
        Iterator it = this.y0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            wa6 wa6Var = (wa6) it.next();
            long longValue = ((Long) wa6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += wa6Var.c();
            }
        }
        return lo2.f(zze.a(f, 0.0f, 1.0f), xtb.v0(xtb.h5, stbVar), xtb.v0(b ? xtb.a7 : xtb.i5, stbVar));
    }

    public final void p1(k22 k22Var) {
        bra braVar;
        boolean z = k22Var == null || k22Var.a0();
        q52 q52Var = this.i2;
        if (q52Var != null && q52Var.h != z) {
            q52Var.h = z;
            q52Var.a();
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
    @Override // wy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        float c;
        f22 f22Var;
        float a;
        int i;
        int i2;
        if (this.d == null || g0() == null || this.H1 == null) {
            return;
        }
        oy oyVar = this.H;
        ua4 ua4Var = oyVar.a;
        cjc cjcVar = oyVar.d;
        float f = (ua4Var.h && oyVar.s != 1 && this.T.g == 0) ? cjcVar.d.a : oyVar.w;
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
            if (oyVar.E != null && oyVar.H > 0) {
                float f3 = this.T.g;
                float f4 = oyVar.G;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(oyVar.w, cjcVar.d.a));
                }
            }
            c = oyVar.c();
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
        s22 s22Var = this.o3;
        boolean z2 = s22Var.e == 0 && max3 > 0;
        s22Var.e = max3;
        k22 k22Var = this.H1;
        RecyclerView keyboardList = (max3 <= 0 || !J(k22Var)) ? null : k22Var.getKeyboardList();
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
        if (z2 && this.E3 == null && !this.S0 && this.I1 == null && this.z2 == null && J(k22Var)) {
            int currentItemTop = k22Var.getCurrentItemTop();
            int o0 = o0(k22Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > o0) {
                RecyclerView keyboardList2 = k22Var.getKeyboardList();
                keyboardList2.G0();
                this.E3 = keyboardList2;
                this.F3 = currentItemTop;
                this.G3 = o0;
                this.H3 = Math.max(1, max3 - max2);
                this.I3 = max2;
                this.D3 = false;
                t1();
                if (!k() && !oyVar.a.h && Math.abs(this.a0 - r0()) < 1.0f) {
                    int i4 = this.G3;
                    if (currentItemTop <= i4) {
                        this.E3 = null;
                    } else {
                        this.D3 = true;
                        keyboardList2.B0(currentItemTop - i4, es7.Y3, j63.h);
                    }
                    if (this.u3 != null) {
                        if (!this.y3 || (i = this.w3) <= (i2 = this.x3)) {
                            int i5 = this.w3;
                            a = i5 > 0 ? zze.a(max2 / i5, 0.0f, 1.0f) : x0() ? 1.0f : 0.0f;
                        } else {
                            a = zze.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        k22 k22Var2 = this.u3;
                        int i6 = this.b0;
                        if (i6 < 0) {
                            i6 = this.T.g;
                        }
                        k22Var2.F(a, Math.max(0, i6 - this.T.e) - s22Var.a);
                    }
                    int r0 = r0();
                    t0(r0);
                    if (this.v3 && (f22Var = this.d) != null && !f22Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - r0) >= 1.0f) {
                    }
                    t0(r0);
                    if (oyVar.w == 0) {
                        boolean z3 = this.r3;
                        nw3 nw3Var = this.Y1;
                        nw3 nw3Var2 = this.N1;
                        if (z3) {
                            if (nw3Var2 != null) {
                                nw3Var2.e();
                            }
                            if (nw3Var != null) {
                                nw3Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            nw3 nw3Var3 = i7 == 0 ? nw3Var2 : nw3Var;
                            if (nw3Var3 != null && nw3Var3.getEmojiView() != null && nw3Var3.getEmojiView().getVisibility() != 8 && !nw3Var3.e && !nw3Var3.N) {
                                nw3Var3.k();
                                nw3Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(r0);
                    if (this.G) {
                        int i8 = s22Var.d;
                        int i9 = this.T.g;
                        if (i8 != i9) {
                            s22Var.d = i9;
                            this.d.requestLayout();
                            if ((this.H1 instanceof r32) && !this.H2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.G1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((r32) longSparseArray.valueAt(i10)).setMeasureOffsetY(ol.M(84.0f));
                                    i10++;
                                }
                            }
                            k22 k22Var3 = this.H1;
                            if (k22Var3 != null) {
                                View findFocus = k22Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    k22 k22Var4 = this.u3;
                    if (k22Var4 != null) {
                        this.u3 = null;
                        k22Var4.H();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.E3;
        if (recyclerView2 != null && !this.D3) {
            if (k22Var != null && k22Var.getKeyboardList() == recyclerView2 && this.I1 == null && recyclerView2.H) {
                int currentItemTop2 = k22Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.G3;
                        if (currentItemTop2 <= i11) {
                            this.E3 = null;
                        } else {
                            this.D3 = true;
                            recyclerView2.B0(currentItemTop2 - i11, es7.Y3, j63.h);
                        }
                    } else {
                        float a2 = zze.a((max2 - this.I3) / this.H3, 0.0f, 1.0f);
                        int round = Math.round(ol.V1(a2, this.F3, this.G3));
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
        p12 p12Var = this.X1;
        return r0 + (p12Var != null ? (int) (p12Var.getAlpha() * p12Var.getMeasuredHeight()) : 0);
    }

    public final void q1(k22 k22Var, int i) {
        int currentItemTop;
        k22 k22Var2;
        if (k22Var == null || (currentItemTop = k22Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (k22Var == this.H1) {
            this.Y3 = currentItemTop;
            RecyclerView recyclerView = this.E3;
            if (recyclerView != null && (currentItemTop <= this.G3 || (this.D3 && recyclerView.getScrollState() == 0))) {
                this.E3 = null;
                this.D3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) k22Var.getLayoutParams();
        int A = z00.A(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        k22 k22Var3 = this.H1;
        char c = k22Var3 == k22Var ? (char) 0 : (char) 1;
        if ((k22Var3 instanceof p72) || (this.I1 instanceof p72)) {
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
        if (i == 0 || k22Var != (k22Var2 = this.H1)) {
            return;
        }
        RecyclerView keyboardList = k22Var2 != null ? k22Var2.getKeyboardList() : null;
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

    public final float s0(xy xyVar) {
        float N0 = N0() - ((r0 - ol.M(46.0f)) / 2.0f);
        return Math.max(N0, (xyVar.u - this.X1.getTop()) + ol.S1(ol.V1(this.g4, ol.M(13.0f), m0()) + ol.M(9.0f), N0 - ol.M(1.0f), this.g4));
    }

    public final void s1(boolean z) {
        k22 k22Var = this.p1;
        if (!z) {
            d1(k22Var);
            return;
        }
        if (this.N0) {
            if (this.w1 == null) {
                Context context = getContext();
                stb stbVar = this.z0;
                if (stbVar == null) {
                    stbVar = this.a;
                }
                p72 p72Var = new p72(this, stbVar, context);
                p72Var.P = 0.0f;
                p72Var.Q = 0.0f;
                p72Var.R = 0.0f;
                p72Var.S = 0.0f;
                p72Var.T = 0.0f;
                p72Var.U = 0.0f;
                p72Var.V = null;
                p72Var.W = false;
                p72Var.b0 = 0.0f;
                p72Var.f0 = false;
                p72Var.h0 = TLObject.FLAG_31;
                p72Var.i0 = false;
                w22 w22Var = p72Var.d;
                p72Var.j0 = !w22Var.o();
                p72Var.J = stbVar;
                p72Var.n = true;
                p72Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                p72Var.O = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = xtb.j5;
                stb stbVar2 = p72Var.c;
                vub.X(textView, i, stbVar2);
                textView.setText(pf6.M0(2131753943, null));
                textView.setTypeface(ol.o());
                textView.setCompoundDrawablePadding(ol.M(4.0f));
                textView.setPadding(0, 0, ol.M(10.0f), 0);
                textView.setAlpha(0.0f);
                ru ruVar = new ru(p72Var, context, stbVar2, (byte) 10);
                p72Var.K = ruVar;
                ruVar.setAdapter(new vr(p72Var, (byte) 3));
                v86 v86Var = new v86(1, false);
                p72Var.L = v86Var;
                ruVar.setLayoutManager(v86Var);
                ruVar.setClipChildren(false);
                ruVar.setClipToPadding(false);
                ruVar.setOverScrollMode(2);
                ruVar.setVerticalScrollBarEnabled(false);
                o72 o72Var = new o72(p72Var, context);
                p72Var.M = o72Var;
                o72Var.setClipToPadding(true);
                o72Var.setClipChildren(true);
                p72Var.addView(ruVar, tye.c(-1.0f, -1));
                p72Var.setBlur3Capture(ruVar);
                p72Var.e0 = w22Var.p1;
                o72Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = p72Var.e0;
                o72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                o72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                o72Var.c();
                UndoView undoView = new UndoView(context, null, false, w22Var.z0);
                p72Var.N = undoView;
                undoView.setEnterOffsetMargin(ol.M(32.0f));
                p72Var.addView(undoView, tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                p72Var.c0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.w1 = p72Var;
                p72Var.bringToFront();
            }
            k22 k22Var2 = this.H1;
            p72 p72Var2 = this.w1;
            if (k22Var2 != p72Var2) {
                k22Var = p72Var2;
            }
            d1(k22Var);
        }
    }

    @Override // wy, android.app.Dialog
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
        s22 s22Var = this.o3;
        if (i > s22Var.c) {
            s22Var.c = i;
            f22 f22Var = this.d;
            if (f22Var != null) {
                f22Var.requestLayout();
            }
        }
    }

    public final void t1() {
        boolean z;
        k22 k22Var = this.H1;
        if (k22Var == null || this.i2 == null || this.Y3 == Integer.MAX_VALUE || this.f3.m) {
            return;
        }
        k22 k22Var2 = this.I1;
        if (k22Var2 == null || !((k22Var instanceof p72) || (k22Var2 instanceof p72))) {
            this.Z3 = q0();
            if (this.E3 == null) {
                if (dn9.f(13.0f, q0(), this.Y3) > this.H1.getButtonsHideOffset()) {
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
        nw3 j0;
        this.L3 = true;
        K();
        f22 f22Var = this.d;
        View findFocus = f22Var != null ? f22Var.findFocus() : null;
        if (findFocus != null && this.G) {
            j(findFocus);
        }
        k22 k22Var = this.H1;
        if ((k22Var == null || !k22Var.m()) && (j0 = j0()) != null && j0.e) {
            j0.m(true);
        }
    }

    public final void u1() {
        p12 p12Var = this.X1;
        if (p12Var == null) {
            return;
        }
        p12Var.setTranslationY(s0(this.f3));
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
        w22 w22Var;
        e54 e54Var;
        c72 c72Var;
        bw4 bw4Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        k22 k22Var;
        k22 k22Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        q52 q52Var = this.i2;
        q12 q12Var = this.B2;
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
                k22 k22Var3 = this.I1;
                if (k22Var3 != null) {
                    this.I1 = null;
                    k22 k22Var4 = this.H1;
                    if (k22Var3 == chatAttachAlertPhotoLayout3) {
                        if (k22Var4 != null && k22Var4 != chatAttachAlertPhotoLayout3) {
                            Z(k22Var4);
                        }
                        this.H1 = chatAttachAlertPhotoLayout3;
                        this.s4 = true;
                    } else if (k22Var3 != k22Var4) {
                        Z(k22Var3);
                        if (this.H1 == chatAttachAlertPhotoLayout3) {
                            this.s4 = true;
                        }
                    }
                }
                k22 k22Var5 = this.H1;
                p72 p72Var = this.w1;
                if (k22Var5 == p72Var && p72Var != null) {
                    Z(p72Var);
                    this.H1 = chatAttachAlertPhotoLayout3;
                    this.s4 = true;
                }
                this.i1 = 0.0f;
                k22[] k22VarArr = {chatAttachAlertPhotoLayout3, this.w1};
                for (int i = 0; i < 2; i++) {
                    k22 k22Var6 = k22VarArr[i];
                    if (k22Var6 != null) {
                        k22Var6.setTranslationX(0.0f);
                        k22Var6.setTranslationY(0.0f);
                        k22Var6.setAlpha(1.0f);
                    }
                }
                S();
                bra braVar = this.h2;
                if (braVar != null) {
                    braVar.v(false);
                }
                if (q52Var != null) {
                    q52Var.f = false;
                    q52Var.b(0.0f);
                    if (q52Var.e != 0.0f) {
                        q52Var.e = 0.0f;
                        q52Var.a();
                    }
                }
                this.u0.a(false, false);
                this.g4 = 0.0f;
                k22 k22Var7 = this.j4;
                this.j4 = null;
                if (k22Var7 != null) {
                    k22Var7.z(false);
                }
                this.k4 = null;
                this.l4 = null;
                this.m4 = (byte) 0;
                this.n4 = 0;
                if (this.b2 && q12Var != null) {
                    q12Var.setVisibility(0);
                }
                this.S0 = false;
                this.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.Z3 = TLObject.FLAG_31;
                xy xyVar = this.f3;
                xyVar.m = false;
                xyVar.r = false;
                xyVar.n = 0.0f;
                xyVar.o = 0.0f;
                xyVar.s = 0.0f;
                xyVar.t = 0.0f;
                int[] iArr = xyVar.b;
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
        q12Var.setAlpha(1.0f);
        q12Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.G1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((r32) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.Z1;
        e eVar = this.k1;
        if (b != 2) {
            if (eVar instanceof bw1) {
                bw1 bw1Var = (bw1) eVar;
                chat = bw1Var.e;
                user = bw1Var.i();
            } else {
                long j = this.a1;
                int i3 = this.N2;
                if (j >= 0) {
                    user = zg7.s1(i3).X1(Long.valueOf(this.a1));
                    chat = null;
                } else if (j < 0) {
                    chat = zg7.s1(i3).M0(Long.valueOf(-this.a1));
                    user = null;
                }
            }
            z = eVar instanceof bw1;
            if ((z && this.Z1 != 2) || chat != null || user != null) {
                if (chat != null) {
                    this.P2 = ne2.p(chat);
                    this.Q2 = ne2.u(chat);
                    this.R2 = ne2.o(chat);
                    this.S2 = ne2.r(chat);
                    this.T2 = !ne2.V(chat) && ne2.r(chat);
                    this.U2 = ne2.q(chat);
                    this.O2 = ne2.l(chat);
                } else {
                    this.S2 = mhc.v(user) || mhc.D(user);
                    this.T2 = !z || ((bw1) eVar).h == null;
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
            t12 t12Var = this.N1;
            if (z || this.Z1 == 2) {
                t12Var.setVisibility(this.X0 ? 0 : 4);
            }
            boolean z3 = this.Q2;
            boolean z4 = this.P2;
            boolean z5 = this.O2;
            w22Var = chatAttachAlertPhotoLayout3.d;
            e54Var = chatAttachAlertPhotoLayout3.T;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z3;
            chatAttachAlertPhotoLayout3.J0 = z4;
            chatAttachAlertPhotoLayout3.L0 = z5;
            c72Var = chatAttachAlertPhotoLayout3.e0;
            if (c72Var != null) {
                c72Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.e0.setEnabled(chatAttachAlertPhotoLayout3.H0);
            }
            chatAttachAlertPhotoLayout3.i1 = ix4.a().d;
            chatAttachAlertPhotoLayout3.j1 = null;
            ol.r(chatAttachAlertPhotoLayout3.k1);
            if (!((w22Var.k1 instanceof bw1) && w22Var.h0() == null) && w22Var.Z1 == 0) {
                ex4 ex4Var = chatAttachAlertPhotoLayout3.i1;
                chatAttachAlertPhotoLayout3.g1 = ex4Var != null ? ex4Var.e : null;
                if (chatAttachAlertPhotoLayout3.H0) {
                    e54Var.setText(pf6.M0(2131747898, null));
                    e54Var.a(0, 0, 0);
                } else {
                    TLRPC.Chat h0 = w22Var.h0();
                    e54Var.a(R.raw.media_forbidden, es7.f2, es7.f2);
                    if (ne2.P(7, h0)) {
                        e54Var.setText(pf6.M0(2131749306, null));
                    } else if (ol.C1(h0.banned_rights)) {
                        e54Var.setText(pf6.a0("AttachMediaRestrictedForever", null, 2131753940, new Object[0]));
                    } else {
                        e54Var.setText(pf6.a0("AttachMediaRestricted", null, 2131753941, pf6.v(h0.banned_rights.until_date)));
                    }
                }
            } else {
                ex4 ex4Var2 = chatAttachAlertPhotoLayout3.i1;
                chatAttachAlertPhotoLayout3.g1 = ex4Var2 == null ? null : chatAttachAlertPhotoLayout3.J0() ? ex4Var2.e : ex4Var2.f;
            }
            chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
            chatAttachAlertPhotoLayout3.o0();
            if (!PhotoViewer.r0().V0()) {
                ChatAttachAlertPhotoLayout.O1.a.clear();
            }
            chatAttachAlertPhotoLayout3.R0(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(pf6.M0(2131752195, null));
            chatAttachAlertPhotoLayout3.d.E(true);
            bw4Var = chatAttachAlertPhotoLayout3.g1;
            chatAttachAlertPhotoLayout3.f1 = bw4Var;
            if (bw4Var == null || chatAttachAlertPhotoLayout3.i1 != null) {
                chatAttachAlertPhotoLayout3.m1 = false;
                if (e54Var != null) {
                    e54Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.N0();
            t12Var.m(true);
            this.Y1.m(true);
            this.A2 = false;
            u(false, false);
            if (!this.P0 || this.Q0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.u1 == null) {
                    c62 c62Var = new c62(this, getContext(), this.a, (this.I0 || this.Q0 || this.V2) ? false : true);
                    this.u1 = c62Var;
                    this.F1[5] = c62Var;
                    a62 a62Var = this.v4;
                    if (a62Var != null) {
                        c62Var.setDelegate(a62Var);
                    } else {
                        c62Var.setDelegate(new y02(this, (byte) 12));
                    }
                }
                this.f2 = 5L;
                k22Var = this.u1;
            } else if (this.O0) {
                L0(false);
                k22Var = this.v1;
                this.f2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                t87 t87Var = this.L2;
                if (t87Var != null) {
                    int i4 = this.K2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.b2 = true;
                        if (t87Var.I3()) {
                            J0(false);
                            k22Var = this.r1;
                            this.f2 = 3L;
                        } else if (this.L2.U2()) {
                            L0(false);
                            k22Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            k22Var = this.r1;
                            this.f2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            k22Var = this.v1;
                            this.f2 = 4L;
                        } else {
                            this.f2 = 1L;
                            k22Var = chatAttachAlertPhotoLayout;
                        }
                        this.b2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.b2 = this.Z1 == 0 && !this.c2;
                    this.f2 = 1L;
                }
                k22Var = chatAttachAlertPhotoLayout;
            }
            q12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == k22Var || this.s4) {
                S();
                k22Var2 = this.H1;
                if (k22Var2 != k22Var) {
                    this.d.removeView(k22Var2);
                    this.H1.B();
                    this.H1.setVisibility(8);
                    this.H1.A();
                }
                this.s4 = false;
                this.H1 = k22Var;
                this.J = true;
                if (k22Var.getParent() == null) {
                    O0(this.H1);
                    this.d.addView(this.H1, 0, tye.c(-1.0f, -1));
                }
                k22Var.setAlpha(1.0f);
                k22Var.setVisibility(0);
                k22Var.T(null);
                k22Var.U();
                p1(k22Var);
                z2 = k22Var.q() != 0;
                if (q52Var.g != z2) {
                    q52Var.g = z2;
                    q52Var.a();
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
        z = eVar instanceof bw1;
        if (z) {
            if (chat != null) {
            }
            if (this.H0) {
            }
            if (this.V2) {
            }
            t12 t12Var2 = this.N1;
            if (z) {
            }
            t12Var2.setVisibility(this.X0 ? 0 : 4);
            boolean z32 = this.Q2;
            boolean z42 = this.P2;
            boolean z52 = this.O2;
            w22Var = chatAttachAlertPhotoLayout3.d;
            e54Var = chatAttachAlertPhotoLayout3.T;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.H0 = z6;
            chatAttachAlertPhotoLayout3.I0 = z32;
            chatAttachAlertPhotoLayout3.J0 = z42;
            chatAttachAlertPhotoLayout3.L0 = z52;
            c72Var = chatAttachAlertPhotoLayout3.e0;
            if (c72Var != null) {
            }
            chatAttachAlertPhotoLayout3.i1 = ix4.a().d;
            chatAttachAlertPhotoLayout3.j1 = null;
            ol.r(chatAttachAlertPhotoLayout3.k1);
            if (w22Var.k1 instanceof bw1) {
            }
            ex4 ex4Var3 = chatAttachAlertPhotoLayout3.i1;
            chatAttachAlertPhotoLayout3.g1 = ex4Var3 != null ? ex4Var3.e : null;
            if (chatAttachAlertPhotoLayout3.H0) {
            }
            chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
            chatAttachAlertPhotoLayout3.o0();
            if (!PhotoViewer.r0().V0()) {
            }
            chatAttachAlertPhotoLayout3.R0(false);
            chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.O.setText(pf6.M0(2131752195, null));
            chatAttachAlertPhotoLayout3.d.E(true);
            bw4Var = chatAttachAlertPhotoLayout3.g1;
            chatAttachAlertPhotoLayout3.f1 = bw4Var;
            if (bw4Var == null) {
            }
            chatAttachAlertPhotoLayout3.m1 = false;
            if (e54Var != null) {
            }
            chatAttachAlertPhotoLayout3.N0();
            t12Var2.m(true);
            this.Y1.m(true);
            this.A2 = false;
            u(false, false);
            if (this.P0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.u1 == null) {
            }
            this.f2 = 5L;
            k22Var = this.u1;
            q12Var.setVisibility(this.b2 ? 0 : 8);
            if (this.H1 == k22Var) {
            }
            S();
            k22Var2 = this.H1;
            if (k22Var2 != k22Var) {
            }
            this.s4 = false;
            this.H1 = k22Var;
            this.J = true;
            if (k22Var.getParent() == null) {
            }
            k22Var.setAlpha(1.0f);
            k22Var.setVisibility(0);
            k22Var.T(null);
            k22Var.U();
            p1(k22Var);
            if (k22Var.q() != 0) {
            }
            if (q52Var.g != z2) {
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
        t12 t12Var22 = this.N1;
        if (z) {
        }
        t12Var22.setVisibility(this.X0 ? 0 : 4);
        boolean z322 = this.Q2;
        boolean z422 = this.P2;
        boolean z522 = this.O2;
        w22Var = chatAttachAlertPhotoLayout3.d;
        e54Var = chatAttachAlertPhotoLayout3.T;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.H0 = z6;
        chatAttachAlertPhotoLayout3.I0 = z322;
        chatAttachAlertPhotoLayout3.J0 = z422;
        chatAttachAlertPhotoLayout3.L0 = z522;
        c72Var = chatAttachAlertPhotoLayout3.e0;
        if (c72Var != null) {
        }
        chatAttachAlertPhotoLayout3.i1 = ix4.a().d;
        chatAttachAlertPhotoLayout3.j1 = null;
        ol.r(chatAttachAlertPhotoLayout3.k1);
        if (w22Var.k1 instanceof bw1) {
        }
        ex4 ex4Var32 = chatAttachAlertPhotoLayout3.i1;
        chatAttachAlertPhotoLayout3.g1 = ex4Var32 != null ? ex4Var32.e : null;
        if (chatAttachAlertPhotoLayout3.H0) {
        }
        chatAttachAlertPhotoLayout3.b1 = chatAttachAlertPhotoLayout3.w0();
        chatAttachAlertPhotoLayout3.o0();
        if (!PhotoViewer.r0().V0()) {
        }
        chatAttachAlertPhotoLayout3.R0(false);
        chatAttachAlertPhotoLayout3.L.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.O.setText(pf6.M0(2131752195, null));
        chatAttachAlertPhotoLayout3.d.E(true);
        bw4Var = chatAttachAlertPhotoLayout3.g1;
        chatAttachAlertPhotoLayout3.f1 = bw4Var;
        if (bw4Var == null) {
        }
        chatAttachAlertPhotoLayout3.m1 = false;
        if (e54Var != null) {
        }
        chatAttachAlertPhotoLayout3.N0();
        t12Var22.m(true);
        this.Y1.m(true);
        this.A2 = false;
        u(false, false);
        if (this.P0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.u1 == null) {
        }
        this.f2 = 5L;
        k22Var = this.u1;
        q12Var.setVisibility(this.b2 ? 0 : 8);
        if (this.H1 == k22Var) {
        }
        S();
        k22Var2 = this.H1;
        if (k22Var2 != k22Var) {
        }
        this.s4 = false;
        this.H1 = k22Var;
        this.J = true;
        if (k22Var.getParent() == null) {
        }
        k22Var.setAlpha(1.0f);
        k22Var.setVisibility(0);
        k22Var.T(null);
        k22Var.U();
        p1(k22Var);
        if (k22Var.q() != 0) {
        }
        if (q52Var.g != z2) {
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
        int i = z ? xtb.Yg : xtb.j5;
        stb stbVar = this.a;
        int v0 = xtb.v0(i, stbVar);
        braVar.setTitleColor(v0);
        braVar.d0(v0, false);
        braVar.c0(xtb.v0(z ? xtb.Zg : xtb.I5, stbVar), false);
        braVar.updateColors();
    }

    public final boolean w0() {
        if (!this.h1) {
            return false;
        }
        k22 k22Var = this.H1;
        return k22Var == this.p1 || k22Var == this.w1;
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
        return i > ol.M(20.0f);
    }

    public final boolean y0(View view) {
        k22 k22Var = this.H1;
        return r0() > this.T.e && this.I1 == null && J(k22Var) && k22Var.getKeyboardList() == view;
    }

    public w22(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
