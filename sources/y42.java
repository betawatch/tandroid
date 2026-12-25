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
import android.util.SparseArray;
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
import org.telegram.tlgen.TLMethod_messages_requestWebView;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class y42 extends o00 implements r28, c01, fg4 {
    public final ep0 A0;
    public w52 A1;
    public boolean A2;
    public int A3;
    public boolean A4;
    public final or9 B0;
    public ya2 B1;
    public final h42 B2;
    public boolean B3;
    public File B4;
    public ux1 C0;
    public f72 C1;
    public Object C2;
    public float C3;
    public double[] C4;
    public final kp D0;
    public f72 D1;
    public boolean D2;
    public ValueAnimator D3;
    public boolean D4;
    public final kp E0;
    public ob2 E1;
    public final s32 E2;
    public int E3;
    public boolean E4;
    public final ImageView F0;
    public r72 F1;
    public final t32 F2;
    public int F3;
    public o1 F4;
    public final ud G0;
    public boolean G1;
    public final bi6 G2;
    public boolean G3;
    public boolean G4;
    public final ImageView H0;
    public float H1;
    public final r42 H2;
    public RecyclerView H3;
    public ef H4;
    public final ud I0;
    public final m42[] I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public boolean J0;
    public final LongSparseArray J1;
    public final RadialProgressView J2;
    public int J3;
    public ne1 J4;
    public boolean K0;
    public m42 K1;
    public boolean K2;
    public int K3;
    public final x95 K4;
    public boolean L0;
    public m42 L1;
    public final kp L2;
    public int L3;
    public final ab5 L4;
    public int M0;
    public final ho0 M1;
    public float M2;
    public RecyclerView M3;
    public final fb5 M4;
    public c N0;
    public final ho0 N1;
    public int N2;
    public final x N3;
    public final jo0 N4;
    public int O0;
    public final u32 O1;
    public qh7 O2;
    public boolean O3;
    public final ud0 O4;
    public int P0;
    public final s32 P1;
    public boolean P2;
    public final int[] P3;
    public int P4;
    public boolean Q0;
    public final v32 Q1;
    public final int Q2;
    public final int[] Q3;
    public boolean R0;
    public final ImageView R1;
    public boolean R2;
    public final tn1 R3;
    public boolean S0;
    public final int[] S1;
    public boolean S2;
    public View S3;
    public boolean T0;
    public final s32 T1;
    public boolean T2;
    public final e42 T3;
    public g06 U0;
    public final a42 U1;
    public boolean U2;
    public h8b U3;
    public boolean V0;
    public final TextPaint V1;
    public boolean V2;
    public AnimatorSet V3;
    public final af8 W0;
    public final RectF W1;
    public boolean W2;
    public hr1 W3;
    public pb2 X0;
    public final Paint X1;
    public boolean X2;
    public ValueAnimator X3;
    public i06 Y0;
    public AnimatorSet Y1;
    public boolean Y2;
    public int Y3;
    public boolean Z0;
    public long Z1;
    public int Z2;
    public int Z3;
    public boolean a1;
    public final r32 a2;
    public boolean a3;
    public boolean a4;
    public u62 b1;
    public final y32 b2;
    public boolean b3;
    public int b4;
    public f52 c1;
    public byte c2;
    public float c3;
    public int c4;
    public long d1;
    public si0 d2;
    public float d3;
    public final gc d4;
    public boolean e1;
    public boolean e2;
    public ValueAnimator e3;
    public final c00 e4;
    public final oa5 f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public final oa5 g1;
    public boolean g2;
    public s42 g3;
    public final Paint g4;
    public final q32 h1;
    public final float h2;
    public ga2 h3;
    public final ArrayList h4;
    public final Rect i1;
    public long i2;
    public final p00 i3;
    public int i4;
    public final ArrayList j1;
    public final a j2;
    public boolean j3;
    public float j4;
    public boolean k1;
    public final v3b k2;
    public final boolean k3;
    public final ep0 k4;
    public float l1;
    public final s72 l2;
    public boolean l3;
    public boolean l4;
    public final e42 m1;
    public boolean m2;
    public final ArrayList m3;
    public m42 m4;
    public final e n1;
    public e4b n2;
    public final Rect n3;
    public CharSequence n4;
    public final boolean o1;
    public final c4b o2;
    public boolean o3;
    public Runnable o4;
    public r02 p1;
    public final c4b p2;
    public int p3;
    public byte p4;
    public h01 q1;
    public final c4b q2;
    public final ArrayList q3;
    public int q4;
    public boolean r1;
    public final c4b r2;
    public final u42 r3;
    public final RectF r4;
    public final ChatAttachAlertPhotoLayout s1;
    public AnimatorSet s2;
    public View[] s3;
    public final RectF s4;
    public l62 t1;
    public final t7 t2;
    public boolean t3;
    public boolean t4;
    public i52 u1;
    public final ru7 u2;
    public boolean u3;
    public float u4;
    public final ep0 v0;
    public ta2 v1;
    public final t7 v2;
    public boolean v3;
    public boolean v4;
    public final ep0 w0;
    public ta2 w1;
    public ss5 w2;
    public final tt0 w3;
    public boolean w4;
    public final ep0 x0;
    public f82 x1;
    public final t7 x2;
    public m42 x3;
    public boolean x4;
    public final ep0 y0;
    public e72 y1;
    public final zz0 y2;
    public boolean y3;
    public d82 y4;
    public final ep0 z0;
    public t92 z1;
    public final t7 z2;
    public int z3;
    public boolean z4;

    public y42(Context context, e eVar, boolean z, boolean z2, boolean z3, final z6c z6cVar) {
        super(context, z6cVar);
        jo0 jo0Var;
        jo0 jo0Var2;
        ab5 ab5Var;
        jb5 jb5Var;
        jb5 jb5Var2;
        x95 x95Var;
        int i;
        k93 k93Var = k93.h;
        this.v0 = new ep0(0, this, k93Var, 380L, false);
        this.w0 = new ep0(1, this, k93Var, 380L, false);
        this.x0 = new ep0(2, this, k93Var, 380L, false);
        this.y0 = new ep0(3, this, k93Var, 380L, false);
        this.z0 = new ep0(4, this, k93Var, 380L, true);
        this.A0 = new ep0(5, this, k93Var, 320L, false);
        or9 or9Var = new or9(new b32(this, (byte) 1), k93Var, 380L);
        this.B0 = or9Var;
        this.Q0 = false;
        this.R0 = false;
        this.S0 = false;
        this.T0 = false;
        this.i1 = new Rect();
        this.j1 = new ArrayList();
        this.l1 = 0.0f;
        this.m1 = new e42(this, (byte) 0);
        this.r1 = false;
        m42[] m42VarArr = new m42[14];
        this.I1 = m42VarArr;
        this.J1 = new LongSparseArray();
        this.S1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.V1 = textPaint;
        this.W1 = new RectF();
        this.X1 = new Paint(1);
        this.g2 = true;
        this.h2 = 1.0f;
        m3a m3aVar = new m3a((Object) this, (byte) 21);
        this.m2 = true;
        this.I2 = false;
        this.K2 = false;
        int i2 = yuc.w0;
        this.Q2 = i2;
        this.R2 = true;
        this.S2 = true;
        this.T2 = true;
        this.U2 = true;
        this.V2 = true;
        this.W2 = true;
        this.X2 = true;
        this.Z2 = -1;
        this.a3 = true;
        this.f3 = cn.M(85.0f);
        this.i3 = new p00();
        new Paint(1);
        this.l3 = false;
        ArrayList arrayList = new ArrayList();
        this.m3 = arrayList;
        Rect rect = new Rect();
        this.n3 = rect;
        this.q3 = new ArrayList();
        this.r3 = new u42();
        this.w3 = new tt0(this, (byte) 4);
        this.C3 = 1.0f;
        wvd wvdVar = new wvd((Object) this, (byte) 18);
        this.N3 = new x(this, (byte) 17);
        this.P3 = new int[2];
        this.Q3 = new int[2];
        this.R3 = new tn1(this, (byte) 3);
        this.T3 = new e42(this, (byte) 1);
        this.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.c4 = TLObject.FLAG_31;
        this.d4 = new gc(this, (byte) 5);
        this.g4 = new Paint();
        this.h4 = new ArrayList();
        this.k4 = new ep0(6, this, k93.f, 180L, false);
        this.r4 = new RectF();
        this.s4 = new RectF();
        this.u4 = Float.NaN;
        this.w4 = true;
        this.x4 = false;
        this.G4 = false;
        this.I4 = false;
        fb5 fb5Var = new fb5();
        this.M4 = fb5Var;
        fb5Var.a(d7c.u0(d7c.X5, this.a));
        this.e.G.add(new ga5(fb5Var, new b32(this, (byte) 10)));
        if (Build.VERSION.SDK_INT < 31 || !xwa.f()) {
            this.K4 = null;
            ab5 ab5Var2 = hb5.a;
            this.L4 = ab5Var2;
            jo0Var = new jo0(fb5Var, fb5Var, fb5Var);
            this.N4 = jo0Var;
            jo0Var2 = new jo0(fb5Var, fb5Var, fb5Var);
            ab5Var = ab5Var2;
            jb5Var = null;
            jb5Var2 = null;
            x95Var = null;
        } else {
            x95 x95Var2 = new x95();
            this.K4 = x95Var2;
            jb5 jb5Var3 = new jb5(fb5Var);
            jb5Var3.f = fb5Var;
            jb5Var3.h = x95Var2.d(2);
            jb5Var = new jb5(null);
            jb5Var.f = fb5Var;
            jb5Var.h = x95Var2.d(3);
            ab5 d = x95Var2.d(1);
            this.L4 = d;
            jo0Var = new jo0(jb5Var3, jb5Var, fb5Var);
            this.N4 = jo0Var;
            jo0Var.k = true;
            int M = ml6.e(262144) ? cn.M(8.0f) : cn.M(48.0f);
            jo0Var.d = M;
            jo0Var.e = M;
            jo0Var2 = new jo0(jb5Var, jb5Var, fb5Var);
            x95Var = x95Var2;
            jo0Var2.k = true;
            int M2 = cn.M(48.0f);
            jo0Var2.d = M2;
            jo0Var2.e = M2;
            ab5Var = d;
            jb5Var2 = jb5Var3;
        }
        this.O4 = new ud0(this, (byte) 4);
        this.e4 = new c00(this.s, this.r);
        this.i4 = d7c.u0(d7c.b5, this.a);
        this.k3 = z;
        this.o1 = (eVar instanceof wx1) && eVar.isInBubbleMode();
        this.I = new OvershootInterpolator(0.7f);
        this.n1 = eVar;
        this.x = this;
        v28.f(i2).b(this, v28.V0);
        v28.f(i2).b(this, v28.f5);
        v28.f(i2).b(this, v28.o5);
        v28.f(i2).b(this, v28.H1);
        arrayList.add(rect);
        h42 h42Var = new h42(this, context);
        this.B2 = h42Var;
        h42Var.setDelegate(new i42(this));
        this.d = h42Var;
        h42Var.addOnAttachStateChangeListener(new ke(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        h42 h42Var2 = this.d;
        int i3 = this.w;
        h42Var2.setPadding(i3, 0, i3, 0);
        a aVar = new a(context, z6cVar);
        this.j2 = aVar;
        aVar.g1 = true;
        aVar.setForcedMenuWidth(cn.M(46.0f));
        aVar.setBackButtonDrawable(new ag0(false));
        int i4 = d7c.d5;
        f8c.l(aVar, 1, i4, z6cVar);
        jb5 jb5Var4 = jb5Var;
        int i5 = d7c.C5;
        f8c.l(aVar, 3, i5, z6cVar);
        f8c.l(aVar, 5, i4, z6cVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new j42(this, (byte) 0));
        v3b v3bVar = new v3b(context, z6cVar);
        this.k2 = v3bVar;
        jo0 jo0Var3 = jo0Var;
        v3bVar.setBackButtonDrawable(new ag0(false));
        v3bVar.setTitleGlass(true);
        v3bVar.setAlpha(0.0f);
        v3bVar.setVisibility(4);
        v3bVar.setMenuOverlayProvider(new si0(this, (byte) 1));
        this.l2 = new s72(aVar, v3bVar, m3aVar);
        v3bVar.setActionBarMenuOnItemClick(new j42(this, (byte) 1));
        c4b a = v3bVar.F().a(-100, R.drawable.ic_ab_other);
        this.o2 = a;
        a.setContentDescription(uo6.M0(2131754834, null));
        a.Y(false, false);
        b4b menu = v3bVar.getMenu();
        ru7 ru7Var = new ru7();
        this.u2 = ru7Var;
        menu.getClass();
        c4b b = menu.b(-101, 0, null, ru7Var, cn.M(48.0f), null);
        this.p2 = b;
        b.setContentDescription(uo6.M0(2131754834, null));
        b.Y(false, false);
        c4b a2 = v3bVar.getMenu().a(-102, R.drawable.outline_header_search);
        this.q2 = a2;
        a2.setContentDescription(uo6.M0(2131745398, null));
        a2.Y(false, false);
        c4b a3 = v3bVar.getMenu().a(-103, R.drawable.ic_ab_other);
        this.r2 = a3;
        a3.setContentDescription(uo6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        jb5 jb5Var5 = jb5Var2;
        ab5 ab5Var3 = ab5Var;
        jo0 jo0Var4 = jo0Var2;
        t7 t7Var = new t7(context, null, 0, d7c.u0(i4, this.a), false, z6cVar);
        this.t2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(uo6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new b32(this, (byte) 11));
        t7Var.setAdditionalYOffset(cn.M(72.0f));
        t7Var.setTranslationX(cn.M(1.0f));
        k3a d0 = d7c.d0(d7c.u0(i5, this.a), 6, -1);
        b8c M3 = f8c.M(i5);
        t7Var.setBackground(d0);
        f8c.j(t7Var, d0, null, M3, z6cVar);
        t7 t7Var2 = new t7(context, null, 0, d7c.u0(i4, this.a), false, z6cVar);
        this.v2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new ru7());
        t7Var2.setContentDescription(uo6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(cn.M(72.0f));
        t7Var2.setTranslationX(-cn.M(3.0f));
        k3a d02 = d7c.d0(d7c.u0(i5, this.a), 6, -1);
        b8c M4 = f8c.M(i5);
        t7Var2.setBackground(d02);
        f8c.j(t7Var2, d02, null, M4, z6cVar);
        final byte b2 = 4;
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: f32
            public final /* synthetic */ y42 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s52 s52Var;
                byte b3 = b2;
                y42 y42Var = this.b;
                switch (b3) {
                    case 0:
                        long j = y42Var.i2;
                        if (j < 0 && (s52Var = (s52) y42Var.J1.get(-j)) != null) {
                            ly0 webViewContainer = s52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = y42Var.k1;
                        if (!z4) {
                            y42Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = y42Var.k1;
                        if (z5) {
                            y42Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        y42Var.H0();
                        break;
                    default:
                        if (y42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof l17) {
                                        l17 l17Var = (l17) entry.getValue();
                                        if (l17Var.d()) {
                                            l17Var.O = Boolean.valueOf(i0);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout.T.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout.T.getChildAt(i6);
                                                if (childAt instanceof yn8) {
                                                    yn8 yn8Var = (yn8) childAt;
                                                    if (yn8Var.getPhotoEntry() == l17Var) {
                                                        yn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                xwa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout.X0();
                            }
                            y42Var.r1(true);
                            c4b c4bVar = y42Var.p2;
                            v3b v3bVar2 = y42Var.k2;
                            ss5 ss5Var = y42Var.w2;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            ss5 ss5Var2 = new ss5(y42Var.getContext(), 1);
                            y42Var.w2 = ss5Var2;
                            ss5Var2.v(cn.W2(uo6.M0(!i0 ? 2131748471 : 2131748472, null)));
                            y42Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            y42Var.w2.q(1.0f, -((y42Var.d.getWidth() - ((c4bVar.getWidth() / 2.0f) + (c4bVar.getX() + (v3bVar2.getMenu().getTranslationX() + v3bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            y42Var.w2.setTranslationY(((v3bVar2.getTranslationY() + y42Var.i3.f) + y42Var.N0()) - cn.M(54.0f));
                            ss5 ss5Var3 = y42Var.w2;
                            ss5Var3.u0 = new a12(y42Var, ss5Var2, (byte) 5);
                            y42Var.d.addView(ss5Var3, eff.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            y42Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        if (eVar != null) {
            t7 t7Var3 = new t7(context, null, 0, d7c.u0(i4, this.a), false, z6cVar);
            this.x2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(R.drawable.outline_header_search);
            t7Var3.setContentDescription(uo6.M0(2131745398, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-cn.M(42.0f));
            k3a d03 = d7c.d0(d7c.u0(i5, this.a), 6, -1);
            b8c M5 = f8c.M(i5);
            t7Var3.setBackground(d03);
            f8c.j(t7Var3, d03, null, M5, z6cVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        }
        t7 t7Var4 = new t7(context, null, 0, d7c.u0(i4, this.a), false, z6cVar);
        this.z2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(R.drawable.ic_ab_other);
        t7Var4.setContentDescription(uo6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        k3a d04 = d7c.d0(d7c.u0(i5, this.a), 3, -1);
        b8c M6 = f8c.M(i5);
        t7Var4.setBackground(d04);
        f8c.j(t7Var4, d04, null, M6, z6cVar);
        final byte b3 = 0;
        t7Var4.e(1, R.drawable.msg_addbot, uo6.M0(2131744330, null)).setOnClickListener(new View.OnClickListener(this) { // from class: e32
            public final /* synthetic */ y42 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                z6c z6cVar2 = z6cVar;
                final y42 y42Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c = 1;
                char c2 = 1;
                switch (b4) {
                    case 0:
                        y42Var.k2.y(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = y42Var.n1;
                        r0.U1(null, eVar2, z6cVar2);
                        PhotoViewer.r0().V1(y42Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i6 = y42Var.Z2;
                        boolean z4 = y42Var.a3;
                        r02.h = i6;
                        r02.n = z4;
                        if (!y42Var.g3.K()) {
                            cn.x1(eVar2.getFragmentView().findFocus());
                            y42Var.j(y42Var.b.findFocus());
                        }
                        File w = crb.w(y42Var.Q2, "webp");
                        Point point = cn.q;
                        int i7 = point.x;
                        int i8 = point.y;
                        if (i7 > 1080 || i8 > 1080) {
                            float min = Math.min(i7, i8) / 1080.0f;
                            i7 = (int) (i7 * min);
                            i8 = (int) (i8 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            rk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        l17 l17Var = new l17(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(l17Var);
                        PhotoViewer.r0().p1(arrayList2, 0, 11, false, new p32(y42Var, l17Var), eVar2 instanceof wx1 ? (wx1) eVar2 : null);
                        if (y42Var.K0) {
                            PhotoViewer.r0().V(null, null, true, y42Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        v32 v32Var = y42Var.Q1;
                        if (v32Var != null) {
                            cq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(y42Var.getContext(), z6cVar2);
                            a1Var.l1(v32Var.getText());
                            final char c3 = c2 == true ? 1 : 0;
                            a1Var.d2 = new cxc() { // from class: g32
                                @Override // cxc
                                public final void a(Object obj) {
                                    byte b5 = c3;
                                    y42 y42Var2 = y42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            y32 y32Var = y42Var2.b2;
                                            y32Var.setText(charSequence);
                                            y32Var.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            v32 v32Var2 = y42Var2.Q1;
                                            v32Var2.setText(charSequence);
                                            v32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(y42Var.d1, y42Var.O2 != null, new h32(y42Var, c == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        y32 y32Var = y42Var.b2;
                        if (y32Var != null) {
                            cq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(y42Var.getContext(), z6cVar2);
                            a1Var2.l1(y32Var.getText());
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new cxc() { // from class: g32
                                @Override // cxc
                                public final void a(Object obj) {
                                    byte b5 = objArr3;
                                    y42 y42Var2 = y42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b5) {
                                        case 0:
                                            y32 y32Var2 = y42Var2.b2;
                                            y32Var2.setText(charSequence);
                                            y32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            v32 v32Var2 = y42Var2.Q1;
                                            v32Var2.setText(charSequence);
                                            v32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(y42Var.d1, y42Var.O2 != null, new h32(y42Var, objArr == true ? 1 : 0));
                            a1Var2.show();
                            break;
                        }
                        break;
                }
            }
        });
        t7Var4.setMenuYOffset(cn.M(-12.0f));
        t7Var4.setAdditionalXOffset(cn.M(12.0f));
        zz0 zz0Var = new zz0((byte) 2, context, this);
        this.y2 = zz0Var;
        zz0Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, z6cVar);
        this.s1 = chatAttachAlertPhotoLayout;
        m42VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.K1 = chatAttachAlertPhotoLayout;
        this.i2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, eff.c(-1.0f, -1));
        q32 q32Var = new q32(this, context, (byte) 0);
        this.h1 = q32Var;
        this.d.addView(q32Var, eff.g());
        r32 r32Var = new r32(context);
        this.a2 = r32Var;
        this.d.addView(r32Var, eff.e(-1, -2, 55));
        this.d.addView(aVar, eff.c(-2.0f, -1));
        this.d.addView(v3bVar, eff.c(-2.0f, -1));
        s32 s32Var = new s32(this, context, (byte) 0);
        this.E2 = s32Var;
        t32 t32Var = new t32(this, context);
        this.F2 = t32Var;
        t32Var.setClipChildren(true);
        t32Var.setClipToPadding(false);
        r42 r42Var = new r42(this, context);
        this.H2 = r42Var;
        t32Var.setAdapter(r42Var);
        bi6 bi6Var = new bi6(0, false);
        this.G2 = bi6Var;
        t32Var.setLayoutManager(bi6Var);
        t32Var.setVerticalScrollBarEnabled(false);
        t32Var.setHorizontalScrollBarEnabled(false);
        t32Var.setItemAnimator(null);
        t32Var.setLayoutAnimation(null);
        f8c.l(t32Var, 21, d7c.u5, z6cVar);
        t32Var.C2 = true;
        t32Var.setOverScrollMode(2);
        ia5 ia5Var = this.e;
        jo0Var3.j = ia5Var;
        jo0Var4.j = ia5Var;
        oa5 a4 = zi0.a(ia5Var, ab5Var3, fb5Var, q32Var);
        this.f1 = a4;
        oa5 c = zi0.c(this.e, ab5Var3, fb5Var, q32Var, cn.M(72.0f), cn.M(96.0f), cn.M(80.0f));
        this.g1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        ho0 c2 = jo0Var3.c(s32Var, che.g(z6cVar), false);
        c2.s(cn.M(28.0f));
        c2.r(cn.M(7.0f));
        s32Var.setBackground(c2);
        t32Var.setPadding(cn.M(11.0f), cn.M(11.0f), cn.M(11.0f), cn.M(11.0f));
        t32Var.setClipToOutline(true);
        int M7 = cn.M(11.0f);
        float M8 = cn.M(28.0f);
        tk tkVar = s3d.a;
        t32Var.setOutlineProvider(new q3d(M7, M8));
        t32Var.setImportantForAccessibility(1);
        s32Var.addView(t32Var, eff.g());
        this.d.addView(s32Var, eff.e(-1, 70, 81));
        t32Var.setOnItemClickListener(new k0(this, z6cVar, (byte) 8));
        t32Var.setOnItemLongClickListener(new b32(this, (byte) 2));
        final byte b4 = 0;
        kp kpVar = new kp(context, true, false, true);
        this.L2 = kpVar;
        kpVar.setVisibility(8);
        kpVar.setAlpha(0.0f);
        kpVar.setGravity(17);
        kpVar.setTypeface(cn.o());
        int M9 = cn.M(16.0f);
        kpVar.setPadding(M9, 0, M9, 0);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setOnClickListener(new View.OnClickListener(this) { // from class: f32
            public final /* synthetic */ y42 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s52 s52Var;
                byte b32 = b4;
                y42 y42Var = this.b;
                switch (b32) {
                    case 0:
                        long j = y42Var.i2;
                        if (j < 0 && (s52Var = (s52) y42Var.J1.get(-j)) != null) {
                            ly0 webViewContainer = s52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = y42Var.k1;
                        if (!z4) {
                            y42Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = y42Var.k1;
                        if (z5) {
                            y42Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        y42Var.H0();
                        break;
                    default:
                        if (y42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof l17) {
                                        l17 l17Var = (l17) entry.getValue();
                                        if (l17Var.d()) {
                                            l17Var.O = Boolean.valueOf(i0);
                                            for (int i6 = 0; i6 < chatAttachAlertPhotoLayout2.T.getChildCount(); i6++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i6);
                                                if (childAt instanceof yn8) {
                                                    yn8 yn8Var = (yn8) childAt;
                                                    if (yn8Var.getPhotoEntry() == l17Var) {
                                                        yn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                xwa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            y42Var.r1(true);
                            c4b c4bVar = y42Var.p2;
                            v3b v3bVar2 = y42Var.k2;
                            ss5 ss5Var = y42Var.w2;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            ss5 ss5Var2 = new ss5(y42Var.getContext(), 1);
                            y42Var.w2 = ss5Var2;
                            ss5Var2.v(cn.W2(uo6.M0(!i0 ? 2131748471 : 2131748472, null)));
                            y42Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            y42Var.w2.q(1.0f, -((y42Var.d.getWidth() - ((c4bVar.getWidth() / 2.0f) + (c4bVar.getX() + (v3bVar2.getMenu().getTranslationX() + v3bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            y42Var.w2.setTranslationY(((v3bVar2.getTranslationY() + y42Var.i3.f) + y42Var.N0()) - cn.M(54.0f));
                            ss5 ss5Var3 = y42Var.w2;
                            ss5Var3.u0 = new a12(y42Var, ss5Var2, (byte) 5);
                            y42Var.d.addView(ss5Var3, eff.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            y42Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        this.d.addView(kpVar, eff.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J2 = radialProgressView;
        radialProgressView.setSize(cn.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, eff.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.R1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i6 = d7c.t6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView, i6, z6cVar, mode);
        imageView.setImageResource(R.drawable.menu_link_above);
        imageView.setVisibility(8);
        final byte b5 = 1;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: f32
            public final /* synthetic */ y42 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s52 s52Var;
                byte b32 = b5;
                y42 y42Var = this.b;
                switch (b32) {
                    case 0:
                        long j = y42Var.i2;
                        if (j < 0 && (s52Var = (s52) y42Var.J1.get(-j)) != null) {
                            ly0 webViewContainer = s52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = y42Var.k1;
                        if (!z4) {
                            y42Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = y42Var.k1;
                        if (z5) {
                            y42Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        y42Var.H0();
                        break;
                    default:
                        if (y42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof l17) {
                                        l17 l17Var = (l17) entry.getValue();
                                        if (l17Var.d()) {
                                            l17Var.O = Boolean.valueOf(i0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof yn8) {
                                                    yn8 yn8Var = (yn8) childAt;
                                                    if (yn8Var.getPhotoEntry() == l17Var) {
                                                        yn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                xwa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            y42Var.r1(true);
                            c4b c4bVar = y42Var.p2;
                            v3b v3bVar2 = y42Var.k2;
                            ss5 ss5Var = y42Var.w2;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            ss5 ss5Var2 = new ss5(y42Var.getContext(), 1);
                            y42Var.w2 = ss5Var2;
                            ss5Var2.v(cn.W2(uo6.M0(!i0 ? 2131748471 : 2131748472, null)));
                            y42Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            y42Var.w2.q(1.0f, -((y42Var.d.getWidth() - ((c4bVar.getWidth() / 2.0f) + (c4bVar.getX() + (v3bVar2.getMenu().getTranslationX() + v3bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            y42Var.w2.setTranslationY(((v3bVar2.getTranslationY() + y42Var.i3.f) + y42Var.N0()) - cn.M(54.0f));
                            ss5 ss5Var3 = y42Var.w2;
                            ss5Var3.u0 = new a12(y42Var, ss5Var2, (byte) 5);
                            y42Var.d.addView(ss5Var3, eff.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            y42Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        s32 s32Var2 = new s32(this, context, b5);
        this.P1 = s32Var2;
        u32 u32Var = new u32(this, context);
        this.O1 = u32Var;
        s32Var2.addView(u32Var, eff.e(-1, -1, v28.D1));
        ho0 c3 = jo0Var4.c(h42Var, che.o(z6cVar), false);
        this.M1 = c3;
        c3.X = true;
        c3.t(cn.M(29.0f), cn.M(29.0f), 0.0f, 0.0f);
        c3.v(cn.M(32.0f));
        c3.V.g = 0.4f;
        c3.o();
        ho0 c4 = jo0Var3.c(u32Var, che.o(z6cVar), false);
        this.N1 = c4;
        c4.s(cn.M(22.0f));
        c4.r(cn.M(7.0f));
        u32Var.setPadding(cn.M(7.0f), cn.M(5.0f), cn.M(7.0f), cn.M(5.0f));
        s32Var2.setWillNotDraw(false);
        s32Var2.setVisibility(4);
        s32Var2.setAlpha(0.0f);
        this.d.addView(s32Var2, eff.e(-1, -2, 83));
        s32Var2.setOnTouchListener(new s8((byte) 28));
        kp kpVar2 = new kp(context, false, false, false);
        this.D0 = kpVar2;
        kpVar2.setAllowCancel(true);
        kpVar2.setScaleProperty(0.6f);
        kpVar2.setVisibility(8);
        kpVar2.setTextSize(cn.M(15.0f));
        int i7 = d7c.s6;
        f8c.U(kpVar2, i7, z6cVar);
        kpVar2.setTypeface(cn.o());
        kpVar2.setGravity(17);
        u32Var.addView(kpVar2, eff.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.F0 = imageView2;
        ud udVar = new ud(context);
        this.G0 = udVar;
        imageView2.setImageDrawable(udVar);
        imageView2.setScaleType(scaleType);
        int i8 = d7c.Fl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView2, i8, z6cVar, mode2);
        int i9 = d7c.c6;
        k3a d05 = d7c.d0(d7c.u0(i9, this.a), 1, cn.M(16.0f));
        b8c M10 = f8c.M(i9);
        imageView2.setBackground(d05);
        f8c.j(imageView2, d05, null, M10, z6cVar);
        u32Var.addView(imageView2, eff.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(uo6.M0(2131755003, null));
        slf.a(imageView2);
        final byte b6 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: e32
            public final /* synthetic */ y42 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                z6c z6cVar2 = z6cVar;
                final y42 y42Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c5 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        y42Var.k2.y(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = y42Var.n1;
                        r0.U1(null, eVar2, z6cVar2);
                        PhotoViewer.r0().V1(y42Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i62 = y42Var.Z2;
                        boolean z4 = y42Var.a3;
                        r02.h = i62;
                        r02.n = z4;
                        if (!y42Var.g3.K()) {
                            cn.x1(eVar2.getFragmentView().findFocus());
                            y42Var.j(y42Var.b.findFocus());
                        }
                        File w = crb.w(y42Var.Q2, "webp");
                        Point point = cn.q;
                        int i72 = point.x;
                        int i82 = point.y;
                        if (i72 > 1080 || i82 > 1080) {
                            float min = Math.min(i72, i82) / 1080.0f;
                            i72 = (int) (i72 * min);
                            i82 = (int) (i82 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i72, i82, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            rk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        l17 l17Var = new l17(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(l17Var);
                        PhotoViewer.r0().p1(arrayList2, 0, 11, false, new p32(y42Var, l17Var), eVar2 instanceof wx1 ? (wx1) eVar2 : null);
                        if (y42Var.K0) {
                            PhotoViewer.r0().V(null, null, true, y42Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        v32 v32Var = y42Var.Q1;
                        if (v32Var != null) {
                            cq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(y42Var.getContext(), z6cVar2);
                            a1Var.l1(v32Var.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            a1Var.d2 = new cxc() { // from class: g32
                                @Override // cxc
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    y42 y42Var2 = y42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            y32 y32Var2 = y42Var2.b2;
                                            y32Var2.setText(charSequence);
                                            y32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            v32 v32Var2 = y42Var2.Q1;
                                            v32Var2.setText(charSequence);
                                            v32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(y42Var.d1, y42Var.O2 != null, new h32(y42Var, c5 == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        y32 y32Var = y42Var.b2;
                        if (y32Var != null) {
                            cq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(y42Var.getContext(), z6cVar2);
                            a1Var2.l1(y32Var.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new cxc() { // from class: g32
                                @Override // cxc
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    y42 y42Var2 = y42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            y32 y32Var2 = y42Var2.b2;
                                            y32Var2.setText(charSequence);
                                            y32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            v32 v32Var2 = y42Var2.Q1;
                                            v32Var2.setText(charSequence);
                                            v32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(y42Var.d1, y42Var.O2 != null, new h32(y42Var, objArr == true ? 1 : 0));
                            a1Var2.show();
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
        this.O0 = cq7.w1(yuc.w0).J0();
        v32 v32Var = new v32(this, context, h42Var, z6cVar);
        this.Q1 = v32Var;
        v32Var.N = true;
        v32Var.setKeyboardHost(wvdVar);
        v32Var.setHint(uo6.M0(2131754447, "AddCaption"));
        v32Var.v();
        v32Var.getEditText().setLayoutParams(eff.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        v32Var.getEditText().addTextChangedListener(new w32(this, (byte) 0));
        u32Var.addView(v32Var, eff.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        u32Var.setClipChildren(false);
        s32Var2.setClipChildren(false);
        v32Var.setClipChildren(false);
        r32Var.setPadding(cn.M(10.0f), cn.M(2.0f), cn.M(10.0f), cn.M(10.0f));
        r32Var.setWillNotDraw(false);
        y32 y32Var = new y32(this, context, h42Var, z6cVar);
        this.b2 = y32Var;
        y32Var.N = true;
        y32Var.setKeyboardHost(wvdVar);
        y32Var.getEditText().addTextChangedListener(new z32(this, eVar));
        y32Var.getEditText().setPadding(0, cn.M(9.0f), 0, cn.M(9.0f));
        y32Var.getEditText().setLayoutParams(eff.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        y32Var.getEditText().setTextSize(1, 17.0f);
        y32Var.getEmojiButton().setLayoutParams(eff.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        y32Var.setHint(uo6.M0(2131754447, "AddCaption"));
        r32Var.addView(y32Var, eff.e(-1, -2, v28.D1));
        r32Var.setAlpha(0.0f);
        r32Var.setVisibility(8);
        v32Var.addView(imageView, eff.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        ho0 c5 = jo0Var3.c(r32Var, che.o(z6cVar), false);
        c5.s(cn.M(22.0f));
        c5.r(cn.M(7.0f));
        r32Var.setBackground(c5);
        r32Var.setPadding(cn.M(11.0f), cn.M(9.0f), cn.M(11.0f), cn.M(9.0f));
        kp kpVar3 = new kp(context, false, false, false);
        this.E0 = kpVar3;
        kpVar3.setScaleProperty(0.6f);
        kpVar3.setVisibility(8);
        kpVar3.setTextSize(cn.M(15.0f));
        f8c.U(kpVar3, i7, z6cVar);
        kpVar3.setTypeface(cn.o());
        kpVar3.setGravity(17);
        kpVar3.setAllowCancel(true);
        r32Var.addView(kpVar3, eff.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_link_below);
        f8c.s(imageView3, d7c.Ie, z6cVar, mode);
        y32Var.addView(imageView3, eff.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        final byte b7 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: f32
            public final /* synthetic */ y42 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s52 s52Var;
                byte b32 = b7;
                y42 y42Var = this.b;
                switch (b32) {
                    case 0:
                        long j = y42Var.i2;
                        if (j < 0 && (s52Var = (s52) y42Var.J1.get(-j)) != null) {
                            ly0 webViewContainer = s52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = y42Var.k1;
                        if (!z4) {
                            y42Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = y42Var.k1;
                        if (z5) {
                            y42Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        y42Var.H0();
                        break;
                    default:
                        if (y42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof l17) {
                                        l17 l17Var = (l17) entry.getValue();
                                        if (l17Var.d()) {
                                            l17Var.O = Boolean.valueOf(i0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof yn8) {
                                                    yn8 yn8Var = (yn8) childAt;
                                                    if (yn8Var.getPhotoEntry() == l17Var) {
                                                        yn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                xwa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            y42Var.r1(true);
                            c4b c4bVar = y42Var.p2;
                            v3b v3bVar2 = y42Var.k2;
                            ss5 ss5Var = y42Var.w2;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            ss5 ss5Var2 = new ss5(y42Var.getContext(), 1);
                            y42Var.w2 = ss5Var2;
                            ss5Var2.v(cn.W2(uo6.M0(!i0 ? 2131748471 : 2131748472, null)));
                            y42Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            y42Var.w2.q(1.0f, -((y42Var.d.getWidth() - ((c4bVar.getWidth() / 2.0f) + (c4bVar.getX() + (v3bVar2.getMenu().getTranslationX() + v3bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            y42Var.w2.setTranslationY(((v3bVar2.getTranslationY() + y42Var.i3.f) + y42Var.N0()) - cn.M(54.0f));
                            ss5 ss5Var3 = y42Var.w2;
                            ss5Var3.u0 = new a12(y42Var, ss5Var2, (byte) 5);
                            y42Var.d.addView(ss5Var3, eff.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            y42Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.H0 = imageView4;
        ud udVar2 = new ud(context);
        this.I0 = udVar2;
        imageView4.setImageDrawable(udVar2);
        imageView4.setScaleType(scaleType);
        f8c.s(imageView4, i8, z6cVar, mode2);
        k3a d06 = d7c.d0(d7c.u0(i9, this.a), 1, cn.M(16.0f));
        b8c M11 = f8c.M(i9);
        imageView4.setBackground(d06);
        f8c.j(imageView4, d06, null, M11, z6cVar);
        r32Var.addView(imageView4, eff.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(uo6.M0(2131755003, null));
        slf.a(imageView4);
        final byte b8 = 2;
        imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: e32
            public final /* synthetic */ y42 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b8;
                z6c z6cVar2 = z6cVar;
                final y42 y42Var = this.b;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                char c52 = 1;
                char c22 = 1;
                switch (b42) {
                    case 0:
                        y42Var.k2.y(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = y42Var.n1;
                        r0.U1(null, eVar2, z6cVar2);
                        PhotoViewer.r0().V1(y42Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i62 = y42Var.Z2;
                        boolean z4 = y42Var.a3;
                        r02.h = i62;
                        r02.n = z4;
                        if (!y42Var.g3.K()) {
                            cn.x1(eVar2.getFragmentView().findFocus());
                            y42Var.j(y42Var.b.findFocus());
                        }
                        File w = crb.w(y42Var.Q2, "webp");
                        Point point = cn.q;
                        int i72 = point.x;
                        int i82 = point.y;
                        if (i72 > 1080 || i82 > 1080) {
                            float min = Math.min(i72, i82) / 1080.0f;
                            i72 = (int) (i72 * min);
                            i82 = (int) (i82 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i72, i82, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            rk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        l17 l17Var = new l17(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(l17Var);
                        PhotoViewer.r0().p1(arrayList2, 0, 11, false, new p32(y42Var, l17Var), eVar2 instanceof wx1 ? (wx1) eVar2 : null);
                        if (y42Var.K0) {
                            PhotoViewer.r0().V(null, null, true, y42Var.N0);
                            break;
                        }
                        break;
                    case 1:
                        v32 v32Var2 = y42Var.Q1;
                        if (v32Var2 != null) {
                            cq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(y42Var.getContext(), z6cVar2);
                            a1Var.l1(v32Var2.getText());
                            final byte c32 = c22 == true ? 1 : 0;
                            a1Var.d2 = new cxc() { // from class: g32
                                @Override // cxc
                                public final void a(Object obj) {
                                    byte b52 = c32;
                                    y42 y42Var2 = y42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            y32 y32Var2 = y42Var2.b2;
                                            y32Var2.setText(charSequence);
                                            y32Var2.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            v32 v32Var22 = y42Var2.Q1;
                                            v32Var22.setText(charSequence);
                                            v32Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var.j1(y42Var.d1, y42Var.O2 != null, new h32(y42Var, c52 == true ? 1 : 0));
                            a1Var.show();
                            break;
                        }
                        break;
                    default:
                        y32 y32Var2 = y42Var.b2;
                        if (y32Var2 != null) {
                            cq7.g1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(y42Var.getContext(), z6cVar2);
                            a1Var2.l1(y32Var2.getText());
                            final byte objArr3 = objArr2 == true ? 1 : 0;
                            a1Var2.d2 = new cxc() { // from class: g32
                                @Override // cxc
                                public final void a(Object obj) {
                                    byte b52 = objArr3;
                                    y42 y42Var2 = y42Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b52) {
                                        case 0:
                                            y32 y32Var22 = y42Var2.b2;
                                            y32Var22.setText(charSequence);
                                            y32Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                        default:
                                            v32 v32Var22 = y42Var2.Q1;
                                            v32Var22.setText(charSequence);
                                            v32Var22.A(charSequence.length(), charSequence.length());
                                            break;
                                    }
                                }
                            };
                            a1Var2.j1(y42Var.d1, y42Var.O2 != null, new h32(y42Var, objArr == true ? 1 : 0));
                            a1Var2.show();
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
        s32 s32Var3 = new s32(this, context, b8);
        this.T1 = s32Var3;
        s32Var3.setFocusable(true);
        s32Var3.setFocusableInTouchMode(true);
        s32Var3.setVisibility(4);
        s32Var3.setScaleX(0.2f);
        s32Var3.setScaleY(0.2f);
        s32Var3.setAlpha(0.0f);
        s32Var3.setClipChildren(false);
        s32Var3.setClipToPadding(false);
        this.d.addView(s32Var3, eff.e(v28.u1, 50, 85));
        a42 a42Var = new a42(this, z6cVar, context);
        this.U1 = a42Var;
        a42Var.setImportantForAccessibility(2);
        s32Var3.addView(a42Var, eff.e(-1, -1, v28.D1));
        a42Var.setTranslationX(this.w);
        int M12 = cn.M(52.0f);
        int M13 = cn.M(38.0f);
        a42Var.O = M12;
        a42Var.P = M13;
        float M14 = cn.M(7.0f);
        float M15 = cn.M(6.0f);
        a42Var.S = M14;
        a42Var.T = M15;
        a42Var.w0 = true;
        final byte b9 = 3;
        a42Var.setOnClickListener(new View.OnClickListener(this) { // from class: f32
            public final /* synthetic */ y42 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s52 s52Var;
                byte b32 = b9;
                y42 y42Var = this.b;
                switch (b32) {
                    case 0:
                        long j = y42Var.i2;
                        if (j < 0 && (s52Var = (s52) y42Var.J1.get(-j)) != null) {
                            ly0 webViewContainer = s52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = y42Var.k1;
                        if (!z4) {
                            y42Var.T0(!z4, true);
                            break;
                        }
                        break;
                    case 2:
                        boolean z5 = y42Var.k1;
                        if (z5) {
                            y42Var.T0(!z5, true);
                            break;
                        }
                        break;
                    case 3:
                        y42Var.H0();
                        break;
                    default:
                        if (y42Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z6 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y42Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof l17) {
                                        l17 l17Var = (l17) entry.getValue();
                                        if (l17Var.d()) {
                                            l17Var.O = Boolean.valueOf(i0);
                                            for (int i62 = 0; i62 < chatAttachAlertPhotoLayout2.T.getChildCount(); i62++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i62);
                                                if (childAt instanceof yn8) {
                                                    yn8 yn8Var = (yn8) childAt;
                                                    if (yn8Var.getPhotoEntry() == l17Var) {
                                                        yn8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                xwa.e1 = z6;
                                edit.putBoolean("photoLiveDefault", z6).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            y42Var.r1(true);
                            c4b c4bVar = y42Var.p2;
                            v3b v3bVar2 = y42Var.k2;
                            ss5 ss5Var = y42Var.w2;
                            if (ss5Var != null) {
                                ss5Var.f(true);
                            }
                            ss5 ss5Var2 = new ss5(y42Var.getContext(), 1);
                            y42Var.w2 = ss5Var2;
                            ss5Var2.v(cn.W2(uo6.M0(!i0 ? 2131748471 : 2131748472, null)));
                            y42Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            y42Var.w2.q(1.0f, -((y42Var.d.getWidth() - ((c4bVar.getWidth() / 2.0f) + (c4bVar.getX() + (v3bVar2.getMenu().getTranslationX() + v3bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            y42Var.w2.setTranslationY(((v3bVar2.getTranslationY() + y42Var.i3.f) + y42Var.N0()) - cn.M(54.0f));
                            ss5 ss5Var3 = y42Var.w2;
                            ss5Var3.u0 = new a12(y42Var, ss5Var2, (byte) 5);
                            y42Var.d.addView(ss5Var3, eff.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            y42Var.w2.y();
                            break;
                        }
                        break;
                }
            }
        });
        a42Var.setOnLongClickListener(new ap1(this, context, z6cVar, eVar, (byte) 1));
        textPaint.setTextSize(cn.M(12.0f));
        textPaint.setTypeface(cn.o());
        q32 q32Var2 = new q32(this, context, (byte) 1);
        q32Var2.setAlpha(0.0f);
        q32Var2.setScaleX(0.2f);
        q32Var2.setScaleY(0.2f);
        if (z) {
            N();
        }
        af8 af8Var = new af8(context);
        this.W0 = af8Var;
        this.d.addView(af8Var, eff.c(-1.0f, -1));
        mo0 mo0Var = new mo0(z6cVar);
        mo0Var.e = new b32(this, (byte) 4);
        mo0Var.c = new b32(this, (byte) 5);
        mo0Var.d = new b32(this, (byte) 6);
        mo0Var.b = new b32(this, (byte) 7);
        float O = cn.O(3.3333333f);
        float O2 = cn.O(0.6666667f);
        mo0Var.n = O;
        mo0Var.r = O2;
        float O3 = cn.O(1.0f);
        float O4 = cn.O(0.6666667f);
        mo0Var.f = O3;
        mo0Var.h = O4;
        aVar.U(jo0Var3, mo0Var, false);
        v3bVar.d0 = jo0Var3;
        v3bVar.e0 = mo0Var;
        v3bVar.D();
        v3bVar.setMenuGlassColorProvider(che.m(z6cVar));
        chatAttachAlertPhotoLayout.T.getFastScroll().a(jo0Var3, mo0Var);
        if (jb5Var5 != null && jb5Var4 != null) {
            gb5 gb5Var = new gb5(jb5Var5, jb5Var4);
            jo0 jo0Var5 = new jo0(gb5Var, jb5Var4, fb5Var);
            jo0Var5.k = true;
            int M16 = cn.M(48.0f);
            jo0Var5.d = M16;
            jo0Var5.e = M16;
            jo0Var5.j = this.e;
            v3bVar.E0 = jo0Var5;
            v3bVar.F0 = gb5Var;
        }
        or9Var.c(1L, false);
        this.e.i(this.d);
        ia5 ia5Var2 = this.e;
        ia5Var2.a = new b32(this, (byte) 8);
        if (x95Var != null) {
            ia5Var2.p = new b32(this, (byte) 9);
            js jsVar = ia5Var2.q;
            if (jsVar == null) {
                jsVar = new js();
                jsVar.c = new float[64];
                jsVar.d = new float[64];
                i = -1;
                jsVar.b = -1;
                ia5Var2.q = jsVar;
            } else {
                i = -1;
            }
            jsVar.b = i;
        }
    }

    public static void A(p00 p00Var, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() != 0 || f2 <= 0.0f) {
            return;
        }
        float f3 = i + f;
        float height = (f + view.getHeight()) - i2;
        boolean isEmpty = p00Var.A.isEmpty();
        RectF rectF = p00Var.A;
        if (isEmpty) {
            rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
        } else {
            rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
        }
        p00Var.B = Math.max(p00Var.B, f2);
    }

    public static boolean I(m42 m42Var) {
        return (m42Var == null || m42Var.getImeMode() != 0 || m42Var.getKeyboardList() == null) ? false : true;
    }

    public static void O0(m42 m42Var) {
        if (m42Var != null) {
            int i = f8c.b;
            Object tag = m42Var.getTag(R.id.theme_generation);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            m42Var.setTag(R.id.theme_generation, Integer.valueOf(i));
            try {
                f8c.c0(m42Var, true);
                m42Var.i();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public static float j1(m42 m42Var) {
        return (m42Var == null || m42Var.Z()) ? 1.0f : 0.0f;
    }

    public static boolean z0(TLRPC.User user) {
        return (user == null || lvc.D(user) || lvc.v(user) || lvc.z(user) || lvc.C(user.id) || lvc.B(user) || lvc.u(user) || user.id == 489000 || cq7.O2(user)) ? false : true;
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        s42 s42Var = this.g3;
        if (s42Var == null || this.D2) {
            return;
        }
        boolean K = s42Var.K();
        this.D2 = true;
        cn.h3(new jn7((Object) this, (Object) editTextBoldCursor, z, (byte) 12), K ? 200L : 0L);
    }

    public final void B(m42 m42Var) {
        float j1 = j1(m42Var);
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        float f = this.C3;
        if (f == j1) {
            return;
        }
        if (this.r3.a == 0) {
            this.C3 = j1;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, j1);
        ofFloat.addUpdateListener(new c32(this, (byte) 2));
        ofFloat.addListener(new i00(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(k93.h);
        this.D3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable == null || this.d == null) {
            return;
        }
        int o0 = o0();
        d7c.B1(o0, drawable);
        this.i4 = o0;
        M(o0);
        E(true);
        this.d.invalidate();
    }

    public final void C() {
        if (i0().a.length() <= 0) {
            return;
        }
        this.K1.c(i0().getText());
    }

    public final void C0() {
        int i = 0;
        while (true) {
            m42[] m42VarArr = this.I1;
            if (i >= m42VarArr.length) {
                break;
            }
            m42 m42Var = m42VarArr[i];
            if (m42Var != null) {
                m42Var.x();
            }
            i++;
        }
        int i2 = this.Q2;
        v28.f(i2).n(this, v28.V0);
        v28.f(i2).n(this, v28.f5);
        v28.f(i2).n(this, v28.o5);
        v28.f(i2).n(this, v28.H1);
        this.Z0 = true;
        v32 v32Var = this.Q1;
        if (v32Var != null) {
            v32Var.q();
        }
        y32 y32Var = this.b2;
        if (y32Var != null) {
            y32Var.q();
        }
    }

    public final void D(p00 p00Var) {
        v3b v3bVar = this.k2;
        if (v3bVar != null) {
            v3bVar.setTranslationY(p00Var.D - p00Var.f);
            View backButton = v3bVar.getBackButton();
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = p00Var.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                int i = p00Var.l > 0.0f ? 0 : 4;
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            v3bVar.setForceSkipTouches(p00Var.l < 0.5f);
            if (v3bVar.getDoneButton() != null) {
                v3bVar.b0(1.0f - p00Var.l, l0() - cn.M(7.0f), cn.M(7.0f));
            }
        }
    }

    public final void D0() {
        if (this.Q || this.d == null || this.K1 == null) {
            return;
        }
        M0();
    }

    public final void E(boolean z) {
        m42 m42Var;
        CharSequence charSequence;
        t92 t92Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        v3b v3bVar = this.k2;
        if (v3bVar != null) {
            u3b u3bVar = v3bVar.c;
            s72 s72Var = this.l2;
            if (s72Var == null || (m42Var = this.K1) == null) {
                return;
            }
            m42 m42Var2 = this.L1;
            m42 m42Var3 = (m42Var2 == null || s72Var.d != 0.0f) ? m42Var : m42Var2;
            t42 headerSpec = m42Var3.getHeaderSpec();
            m42 m42Var4 = this.m4;
            boolean z2 = m42Var3 != m42Var4 && (m42Var4 == null || (t92Var = this.z1) == null || !((m42Var3 == (chatAttachAlertPhotoLayout = this.s1) && m42Var4 == t92Var) || (m42Var3 == t92Var && m42Var4 == chatAttachAlertPhotoLayout)));
            if (s72Var.d == 0.0f && this.j4 > 0.0f && (headerSpec.c == null || z2 || !m42Var3.a0())) {
                W0(false, z);
                if (this.j4 > 0.0f) {
                    return;
                }
            }
            m42 m42Var5 = this.m4;
            if (m42Var5 != m42Var3) {
                this.m4 = m42Var3;
                if (m42Var5 != null) {
                    m42Var5.B(false);
                }
                m42Var3.B(true);
            }
            boolean z3 = s72Var.d >= 0.5f;
            if (z3 || (charSequence = headerSpec.c) == null) {
                charSequence = headerSpec.a;
            }
            boolean z4 = (z3 || headerSpec.c == null) ? false : true;
            Runnable runnable = z4 ? headerSpec.d : headerSpec.b;
            byte b = runnable == null ? (byte) 0 : z4 ? headerSpec.e : (byte) 1;
            if (!TextUtils.equals(charSequence, this.n4)) {
                this.n4 = charSequence;
                if (!z || v3bVar.getAlpha() <= 0.0f) {
                    v3bVar.setTitle(charSequence);
                } else {
                    boolean z5 = !z3;
                    if (v3bVar.O()) {
                        u3bVar.n = b;
                        u3bVar.f(charSequence, z5, 150L, k93.h);
                        u3bVar.a(0);
                    } else {
                        v3bVar.setTitle(charSequence);
                        v3bVar.f0(b, u3bVar.h);
                    }
                    this.p4 = b;
                }
            }
            if (runnable != this.o4 || b != this.p4) {
                this.o4 = runnable;
                this.p4 = b;
                v3bVar.f0(b, runnable);
            }
            int i = headerSpec.f;
            if (i == 0) {
                i = R.drawable.ic_ab_back;
            }
            int i2 = this.q4;
            if (i != i2) {
                if (i2 == 0 || !z) {
                    v3bVar.setBackButtonImage(i);
                } else {
                    v3bVar.setBackButtonImageAnimated(i);
                }
                this.q4 = i;
            }
            this.o2.Y(headerSpec.g, z);
            this.p2.Y(headerSpec.h, z);
            this.q2.Y(false, z);
            this.r2.Y(headerSpec.i, z);
            if (headerSpec.j) {
                if (v3bVar.getDoneButton() == null) {
                    v3bVar.E(40, uo6.M0(2131751676, null), x3b.b, w3b.b);
                    v3bVar.b0(1.0f - this.i3.l, l0() - cn.M(7.0f), cn.M(7.0f));
                }
                v3bVar.getDoneButton().a(headerSpec.k, z);
            } else {
                y3b y3bVar = v3bVar.n;
                if (y3bVar != null) {
                    v3bVar.removeView(y3bVar);
                    v3bVar.n = null;
                    v3bVar.t();
                    v3bVar.requestLayout();
                }
            }
            W0(headerSpec.c != null && m42Var3.a0(), z);
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r = tL_attachMenuBot != null ? tL_attachMenuBot.short_name : lvc.r(user);
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = i57.e0(this.Q2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = uo6.a0("BotRemoveFromMenu", null, 2131752945, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = uo6.M0(2131752944, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        if (tL_attachMenuBot == null) {
            a0 = uo6.a0("BotRemoveInlineFromMenu", null, 2131752943, r);
        }
        efVar.X = cn.W2(a0);
        alertDialog$Builder.j(uo6.M0(2131747396, "OK"), new eg((Object) this, (Object) tL_attachMenuBot, (Object) user, (byte) 20));
        k09.z("Cancel", 2131752532, alertDialog$Builder, null);
    }

    public final void F(int i) {
        View[] f0 = f0();
        if (f0 != null) {
            if (i == 0 && this.D3 == null) {
                this.C3 = j1(this.K1);
            }
            int round = Math.round(i * this.C3);
            u42 u42Var = this.r3;
            if (i == u42Var.a && round == u42Var.b) {
                return;
            }
            int length = f0.length;
            for (int i2 = 0; i2 < length; i2++) {
                View view = f0[i2];
                s32 s32Var = this.E2;
                view.offsetTopAndBottom((view == s32Var ? u42Var.b : u42Var.a) - (view == s32Var ? round : i));
            }
            u42Var.a = i;
            u42Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            m42[] m42VarArr = this.I1;
            if (i >= m42VarArr.length) {
                this.j3 = true;
                return;
            }
            m42 m42Var = m42VarArr[i];
            if (m42Var != null) {
                m42Var.L();
            }
            i++;
        }
    }

    public final void G() {
        cn.s3(this, 0, false, null);
        cn.m3(this, ((double) cn.B(o0())) > 0.721d);
    }

    public final void G0() {
        int i = 0;
        this.j3 = false;
        while (true) {
            m42[] m42VarArr = this.I1;
            if (i >= m42VarArr.length) {
                break;
            }
            m42 m42Var = m42VarArr[i];
            if (m42Var != null) {
                m42Var.N();
            }
            i++;
        }
        if (isShowing()) {
            this.g3.K();
        }
        r42 r42Var = this.H2;
        if (r42Var != null) {
            r42Var.f();
        }
    }

    public final void H() {
        oa5 oa5Var;
        v82 v82Var;
        int i;
        p00 p00Var = this.i3;
        v3b v3bVar = this.k2;
        if (v3bVar != null) {
            v3bVar.setRowHeight(p00Var.C);
        }
        q32 q32Var = this.h1;
        if (q32Var != null && (oa5Var = this.f1) != null) {
            int left = q32Var.getLeft();
            int top = q32Var.getTop();
            int i2 = p00Var.h;
            int max = (int) Math.max(p00Var.u, 0.0f);
            int i3 = p00Var.i;
            int ceil = (int) Math.ceil(p00Var.E);
            Rect rect = this.i1;
            rect.set(i2, max, i3, ceil);
            int i4 = -left;
            int i5 = -top;
            rect.offset(i4, i5);
            oa5Var.setBounds(rect);
            oa5Var.setAlpha((int) (p00Var.F * 255.0f));
            rect.set(p00Var.h, (int) Math.floor(p00Var.G), p00Var.i, p00Var.e);
            rect.offset(i4, i5);
            oa5 oa5Var2 = this.g1;
            oa5Var2.setBounds(rect);
            oa5Var2.setAlpha((int) (p00Var.H * 255.0f));
            q32Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if (chatAttachAlertPhotoLayout != null && (v82Var = chatAttachAlertPhotoLayout.T) != null && v82Var.getFastScroll() != null && v82Var.getFastScroll().l0 != (i = ((int) (p00Var.E - p00Var.f)) + chatAttachAlertPhotoLayout.S1)) {
                v82Var.getFastScroll().l0 = i;
                if (v82Var.h1 != null && v82Var.getMeasuredHeight() != 0) {
                    v82Var.r1();
                    v82Var.q1(v82Var.getTop());
                    v82Var.h1.invalidate();
                }
            }
        }
        D(p00Var);
        r32 r32Var = this.a2;
        if (r32Var != null && r32Var.getVisibility() == 0) {
            u1();
        }
        if (p00Var.m && this.L1 != null) {
            m42 m42Var = this.K1;
            float f = p00Var.u - p00Var.q;
            if (m42Var.getTranslationY() != f) {
                m42Var.setTranslationY(f);
                m42Var.u();
            }
            m42 m42Var2 = this.L1;
            float f2 = p00Var.u - p00Var.k[1];
            if (m42Var2.getTranslationY() != f2) {
                m42Var2.setTranslationY(f2);
                m42Var2.u();
            }
        }
        int i6 = 0;
        while (i6 < 2) {
            m42 m42Var3 = i6 == 0 ? this.K1 : this.L1;
            if (m42Var3 != null) {
                m42Var3.R(p00Var);
            }
            i6++;
        }
        this.d.invalidate();
    }

    public final void H0() {
        qh7 qh7Var = this.O2;
        e eVar = this.n1;
        int i = this.Q2;
        if (qh7Var != null && qh7Var.D5() && !fh2.z(i, 24, qh7.E0(this.O2.k)) && (eVar instanceof wx1)) {
            wx1 wx1Var = (wx1) eVar;
            fk7 fk7Var = wx1Var.C5;
            if (fk7Var == null) {
                fk7Var = fk7.b(this.O2.k.suggested_post);
            }
            if (!zfb.R(i, fk7Var.a)) {
                wx1Var.Ic(fk7Var);
                return;
            }
        }
        if (this.O0 - this.P0 < 0) {
            cn.D3(this.D0);
            cn.D3(this.E0);
            try {
                this.U1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (cq7.w1(i).S3() || cq7.w1(i).r4.w1.f() <= this.P0) {
                return;
            }
            b1(eVar);
            return;
        }
        if (this.O2 == null && (eVar instanceof wx1)) {
            wx1 wx1Var2 = (wx1) eVar;
            if (wx1Var2.c8()) {
                wvd I = el.I(getContext(), wx1Var2.a(), new b32(this, (byte) 13), this.a);
                this.q1 = I != null ? (h01) I.b : null;
                return;
            }
        }
        m42 m42Var = this.K1;
        if (m42Var == this.s1 || m42Var == this.z1) {
            R0(true, 0, 0, this.Z1, w0());
        } else {
            if (m42Var.W(true, 0, 0, this.Z1, w0())) {
                return;
            }
            this.I4 = true;
            dismiss();
        }
    }

    public final void I0(int i) {
        e eVar = this.n1;
        if (i == 3) {
            if (this.U2 || !K()) {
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
        if (i == 6 && cn.L1(eVar)) {
            if (this.x1 == null) {
                f82 f82Var = new f82(this, getContext(), this.a, (this.L0 || this.Y2) ? false : true);
                this.x1 = f82Var;
                this.I1[5] = f82Var;
                d82 d82Var = this.y4;
                if (d82Var != null) {
                    f82Var.setDelegate(d82Var);
                } else if (eVar instanceof wx1) {
                    f82Var.setDelegate(new b32(this, (byte) 20));
                }
            }
            d1(this.x1);
        }
    }

    public final void J() {
        this.H3 = null;
        this.G3 = false;
        RecyclerView recyclerView = this.M3;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView != null) {
            recyclerView.w0(this.N3);
        }
        this.M3 = null;
    }

    public final void J0(boolean z) {
        boolean z2 = this.U2;
        z6c z6cVar = this.a;
        if (!z2 && z) {
            pb2 pb2Var = new pb2(3, this, z6cVar, getContext());
            this.X0 = pb2Var;
            d1(pb2Var);
        }
        int i = 1;
        if (this.u1 == null) {
            i52 i52Var = new i52(this, z6cVar, getContext());
            this.u1 = i52Var;
            this.I1[3] = i52Var;
            i52Var.setupBlurredSearchField(this.N4);
            this.u1.setDelegate(new b32(this, (byte) 19));
            if (this.L0) {
                this.u1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.n1;
        if (eVar instanceof wx1) {
            TLRPC.Chat chat = ((wx1) eVar).e;
            i52 i52Var2 = this.u1;
            if ((chat == null || fh2.N(chat) || !chat.slowmode_enabled) && this.O2 == null) {
                i = -1;
            }
            i52Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.u1);
        }
    }

    public final boolean K() {
        e eVar = this.n1;
        return (eVar instanceof wx1) && ((wx1) eVar).b5();
    }

    public final void K0() {
        boolean z = this.X2;
        z6c z6cVar = this.a;
        if (!z) {
            pb2 pb2Var = new pb2(5, this, z6cVar, getContext());
            this.X0 = pb2Var;
            d1(pb2Var);
        }
        if (this.t1 == null) {
            l62 l62Var = new l62(this, z6cVar, getContext());
            this.t1 = l62Var;
            this.I1[2] = l62Var;
            l62Var.setupBlurredSearchField(this.N4);
            this.t1.setDelegate(new f42(this));
        }
        e eVar = this.n1;
        if (eVar instanceof wx1) {
            TLRPC.Chat chat = ((wx1) eVar).e;
            this.t1.setMultipleSelectionAllowed(chat == null || fh2.N(chat) || !chat.slowmode_enabled);
        }
        d1(this.t1);
    }

    public final boolean L(CharSequence charSequence) {
        e eVar = this.n1;
        if (!(eVar instanceof wx1)) {
            return false;
        }
        return ChatActivityEnterView.O(this.Q2, ((wx1) eVar).a(), eVar, charSequence);
    }

    public final void L0(boolean z) {
        boolean z2 = this.R2;
        z6c z6cVar = this.a;
        if (!z2 && z) {
            pb2 pb2Var = new pb2(4, this, z6cVar, getContext());
            this.X0 = pb2Var;
            d1(pb2Var);
        }
        boolean z3 = false;
        if (this.y1 == null) {
            e72 e72Var = new e72(this.R0 ? 2 : 0, this, z6cVar, getContext());
            this.y1 = e72Var;
            this.I1[4] = e72Var;
            e72Var.setDelegate(new g42(this));
        }
        int i = 1;
        if (this.L0) {
            this.y1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.n1;
            if (eVar instanceof wx1) {
                TLRPC.Chat chat = ((wx1) eVar).e;
                e72 e72Var2 = this.y1;
                if ((chat == null || fh2.N(chat) || !chat.slowmode_enabled) && this.O2 == null) {
                    i = -1;
                }
                e72Var2.setMaxSelectedFiles(i);
            } else {
                this.y1.setMaxSelectedFiles(this.Z2);
                e72 e72Var3 = this.y1;
                if (!this.R0 && !this.a1) {
                    z3 = true;
                }
                e72Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        e72 e72Var4 = this.y1;
        e72Var4.u0 = this.R0;
        if (z) {
            d1(e72Var4);
        }
    }

    public final void M(int i) {
        int customActionBarColorKey;
        if (this.o3) {
            m42 m42Var = this.L1;
            if (m42Var == null) {
                m42Var = this.K1;
            }
            if ((m42Var instanceof s52) && (customActionBarColorKey = ((s52) m42Var).getCustomActionBarColorKey()) >= 0) {
                this.p3 = d7c.u0(customActionBarColorKey, this.a);
            }
            i = this.p3;
        }
        fb5 fb5Var = this.M4;
        if (fb5Var.b != i) {
            fb5Var.a(i);
            o1();
            q32 q32Var = this.h1;
            if (q32Var != null) {
                q32Var.invalidate();
            }
        }
    }

    public final void M0() {
        if (this.H3 == null && q0() > this.W.e && !this.V0 && this.L1 == null && I(this.K1)) {
            int currentItemTop = this.K1.getCurrentItemTop();
            int n0 = n0(this.K1);
            if (currentItemTop == Integer.MAX_VALUE || currentItemTop <= n0) {
                return;
            }
            this.K1.getKeyboardList().D0(currentItemTop - n0, v28.Y3, k93.h);
        }
    }

    public final void N() {
        t32 t32Var = this.F2;
        if (t32Var == null) {
            return;
        }
        int childCount = t32Var.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            t32Var.getChildAt(i2);
        }
        boolean z = this.k3;
        int i3 = z ? d7c.Qg : d7c.d5;
        zz0 zz0Var = this.y2;
        z6c z6cVar = this.a;
        f8c.X(zz0Var, i3, z6cVar);
        int u0 = d7c.u0(z ? d7c.Qg : d7c.d5, z6cVar);
        boolean z2 = (this.a4 && u0 == this.Z3) ? false : true;
        this.a4 = true;
        this.Z3 = u0;
        t7 t7Var = this.t2;
        if (z2) {
            t7Var.setIconColor(u0);
        }
        d7c.B1(d7c.u0(z ? d7c.Rg : d7c.C5, z6cVar), t7Var.getBackground());
        int i4 = d7c.y8;
        t7Var.O(d7c.u0(i4, z6cVar), false);
        t7Var.O(d7c.u0(i4, z6cVar), true);
        t7Var.I(d7c.u0(d7c.A8, z6cVar));
        t7 t7Var2 = this.v2;
        if (t7Var2 != null && z2) {
            t7Var2.setIconColor(u0);
        }
        t7 t7Var3 = this.x2;
        if (t7Var3 != null) {
            if (z2) {
                t7Var3.setIconColor(u0);
            }
            d7c.B1(d7c.u0(z ? d7c.Rg : d7c.C5, z6cVar), t7Var3.getBackground());
        }
        v32 v32Var = this.Q1;
        z6c z6cVar2 = v32Var.P;
        y04 y04Var = v32Var.a;
        int i5 = v32Var.O;
        if (i5 == 0) {
            y04Var.setHintTextColor(d7c.u0(d7c.B6, z6cVar2));
            int i6 = d7c.A6;
            y04Var.setCursorColor(d7c.u0(i6, z6cVar2));
            y04Var.setTextColor(d7c.u0(i6, z6cVar2));
        } else if (i5 == 2 || i5 == 3) {
            y04Var.setHintTextColor(-1929379841);
            y04Var.setTextColor(-1);
            y04Var.setCursorColor(-1);
            y04Var.setHandlesColor(-1);
            y04Var.setHighlightColor(822083583);
            y04Var.H = -1;
        } else {
            y04Var.setHintTextColor(d7c.u0(d7c.n5, z6cVar2));
            y04Var.setTextColor(d7c.u0(d7c.d5, z6cVar2));
        }
        v32Var.c.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.Ie, z6cVar2), PorterDuff.Mode.MULTIPLY));
        z04 z04Var = v32Var.d;
        if (z04Var != null) {
            z04Var.updateColors();
        }
        f8c.l(t32Var, 21, d7c.u5, z6cVar);
        int i7 = z ? d7c.Qg : d7c.d5;
        a aVar = this.j2;
        f8c.l(aVar, 1, i7, z6cVar);
        f8c.l(aVar, 3, z ? d7c.Rg : d7c.C5, z6cVar);
        f8c.l(aVar, 5, z ? d7c.Qg : d7c.d5, z6cVar);
        v1();
        int o0 = o0();
        d7c.B1(o0, this.r);
        this.i4 = o0;
        M(o0);
        this.d.invalidate();
        while (true) {
            m42[] m42VarArr = this.I1;
            if (i >= m42VarArr.length) {
                G();
                return;
            }
            m42 m42Var = m42VarArr[i];
            if (m42Var != null) {
                m42Var.i();
            }
            i++;
        }
    }

    public final int N0() {
        int i = this.j0;
        int i2 = this.k0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = cn.M(configuration.screenWidthDp);
            i2 = cn.M(configuration.screenHeightDp);
        }
        return cn.M(Math.min(i, i2) >= cn.M(600.0f) ? 58.0f : i > i2 ? 48.0f : 56.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2.getSelectedItemsCount() > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (qh7.o3(r0.k) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(boolean z) {
        boolean z2;
        e eVar = this.n1;
        if (eVar == null || !(eVar instanceof wx1)) {
            return;
        }
        wx1 wx1Var = (wx1) eVar;
        e14 e14Var = this.k1 ? this.b2 : this.Q1;
        String obj = e14Var != null ? e14Var.getText().toString() : null;
        if (this.O2 == null) {
            m42 m42Var = this.K1;
            z2 = true;
            if (m42Var != null) {
            }
            if (ob4.g(this.Q2).e(obj, wx1Var.B8) <= 0) {
                qh7 qh7Var = wx1Var.J5;
                if (qh7Var != null) {
                }
            }
            this.A0.a(z2, z);
            if (z2 || !w0()) {
            }
            T0(false, z);
            return;
        }
        z2 = false;
        this.A0.a(z2, z);
        if (z2) {
        }
    }

    public final void P() {
        uy4.d(this.R1, bxb.C(this.y0.e, this.z0.e, e9f.a(this.A0.e), this.Y2 ? 0.0f : 1.0f));
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        h42 h42Var = this.d;
        if (h42Var != null) {
            h42Var.setVisibility(4);
        }
        Object obj = this.C2;
        if (obj != null) {
            this.C2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof h8b) {
                ((h8b) obj).d();
            }
        }
        J();
        m42 m42Var = this.m4;
        this.m4 = null;
        if (m42Var != null) {
            m42Var.B(false);
        }
        R();
        v3b v3bVar = this.k2;
        if (v3bVar != null) {
            v3bVar.y(false);
        }
        this.t1 = null;
        this.B1 = null;
        this.u1 = null;
        this.v1 = null;
        this.w1 = null;
        this.x1 = null;
        this.y1 = null;
        this.F1 = null;
        this.D1 = null;
        this.C1 = null;
        this.E1 = null;
        this.A1 = null;
        int i = 0;
        while (true) {
            longSparseArray = this.J1;
            if (i >= longSparseArray.size()) {
                break;
            }
            s52 s52Var = (s52) longSparseArray.valueAt(i);
            if (s52Var != null) {
                ArrayList arrayList = this.q3;
                if (!arrayList.contains(s52Var)) {
                    arrayList.add(s52Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        U();
        int i2 = 1;
        while (true) {
            m42[] m42VarArr = this.I1;
            if (i2 >= m42VarArr.length) {
                break;
            }
            m42 m42Var2 = m42VarArr[i2];
            if (m42Var2 != null) {
                m42Var2.x();
                this.d.removeView(m42VarArr[i2]);
                m42VarArr[i2] = null;
            }
            i2++;
        }
        k1(false, false);
        super.d();
        if (this.G1) {
            this.G1 = false;
            this.H1 = 0.0f;
            e eVar = this.n1;
            if (eVar == null || eVar.getFragmentView() == null) {
                return;
            }
            View fragmentView = eVar.getFragmentView();
            WeakHashMap weakHashMap = b3d.a;
            r2d.c(fragmentView);
        }
    }

    public final void Q() {
        a42 a42Var = this.U1;
        s32 s32Var = this.T1;
        r32 r32Var = this.a2;
        if (r32Var == null || r32Var.getVisibility() != 0 || r32Var.getAlpha() == 0.0f) {
            s32Var.setTranslationY(0.0f);
            a42Var.setAlpha(1.0f);
            return;
        }
        float f = this.v0.e;
        float abs = Math.abs(cn.V1(-1.0f, 1.0f, f));
        a42Var.setAlpha(abs * abs * abs * abs);
        s32Var.setTranslationY(cn.V1(0.0f, ((r32Var.getTranslationY() + r32Var.getTop()) - s32Var.getTop()) + cn.M(8.0f), k93.j.getInterpolation(f)));
    }

    public final void Q0() {
        h42 h42Var;
        J();
        this.O3 = false;
        if (f0() != null) {
            F(0);
        }
        u42 u42Var = this.r3;
        u42Var.a = 0;
        u42Var.b = 0;
        u42Var.c = 0;
        u42Var.d = 0;
        u42Var.e = 0;
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        this.C3 = j1(this.K1);
        m42 m42Var = this.x3;
        if (m42Var != null) {
            this.x3 = null;
            m42Var.H();
        }
        this.y3 = false;
        m42 m42Var2 = this.K1;
        if (m42Var2 != null) {
            m42Var2.F();
        }
        m42 m42Var3 = this.L1;
        if (m42Var3 != null && m42Var3 != this.K1) {
            m42Var3.F();
        }
        this.t3 = false;
        this.u3 = false;
        if (this.v3 && (h42Var = this.d) != null) {
            h42Var.removeCallbacks(this.w3);
        }
        this.v3 = false;
        v32 v32Var = this.Q1;
        if (v32Var != null && this.J4 != null) {
            l1();
        }
        if (v32Var != null) {
            v32Var.s(false);
            v32Var.e();
        }
        y32 y32Var = this.b2;
        if (y32Var != null) {
            y32Var.s(false);
            y32Var.e();
        }
    }

    public final void R() {
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.t(true);
        }
        v3b v3bVar = this.k2;
        if (v3bVar == null || !v3bVar.Q) {
            return;
        }
        v3bVar.z(true);
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.P2) {
            return false;
        }
        e eVar = this.n1;
        if (eVar instanceof wx1) {
            wx1 wx1Var = (wx1) eVar;
            TLRPC.Chat chat = wx1Var.e;
            if (wx1Var.j() != null || ((fh2.T(chat) && chat.megagroup) || !fh2.T(chat))) {
                cq7.w1(this.Q2).c4.edit().putBoolean("silent_" + wx1Var.a(), !z).commit();
            }
        }
        if (L(i0().getText())) {
            return true;
        }
        C();
        if (this.A0.f) {
            this.P2 = true;
            this.g3.I0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long j0 = j0();
        m42 m42Var = this.K1;
        return el.Y(this.Q2, j0, e0() + (m42Var != null ? m42Var.getSelectedItemsCount() : 1), new cxc() { // from class: l32
            @Override // cxc
            public final void a(Object obj) {
                y42 y42Var = y42.this;
                y42Var.P2 = true;
                y42Var.g3.I0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v32 */
    public final void S() {
        float f;
        int i;
        boolean z;
        float f2;
        r32 r32Var;
        ?? r5;
        u32 u32Var;
        if (this.d == null || this.K1 == null || this.f4) {
            return;
        }
        p00 p00Var = this.i3;
        p00Var.K = 0;
        RectF rectF = p00Var.A;
        RectF rectF2 = p00Var.y;
        int[] iArr = p00Var.b;
        float[] fArr = p00Var.k;
        p00Var.C = N0();
        l00 l00Var = this.b;
        p00Var.a(l00Var.getWidth());
        p00Var.c = l00Var.getHeight();
        p00Var.d = this.d.getWidth();
        p00Var.e = this.d.getHeight();
        boolean z2 = this.o1;
        p00Var.f = z2 ? 0 : this.W.c;
        p00Var.g = this.W.e;
        int i2 = this.w;
        p00Var.h = i2;
        p00Var.i = this.d.getWidth() - i2;
        p00Var.j = p0();
        for (int i3 = 0; i3 < 2; i3++) {
            fArr[i3] = (p00Var.f + iArr[i3]) - p00Var.j;
        }
        m42 m42Var = this.L1;
        boolean z3 = m42Var != null && ((this.K1 instanceof t92) || (m42Var instanceof t92));
        p00Var.r = z3;
        p00Var.s = z3 ? this.l1 : 0.0f;
        s72 s72Var = this.l2;
        p00Var.l = s72Var != null ? s72Var.d : 0.0f;
        p00Var.a(this.j4);
        if (p00Var.m) {
            float f3 = p00Var.p;
            f = (cn.M(78.0f) * p00Var.o) + pl4.z(fArr[1], f3, p00Var.n, f3);
        } else if (p00Var.r) {
            float f4 = fArr[0];
            f = pl4.z(fArr[1], f4, p00Var.s, f4);
        } else {
            f = fArr[0];
        }
        float max = Math.max(f, 0.0f);
        float f5 = p00Var.l;
        p00Var.u = pl4.z(0.0f, max, f5, max) - p00Var.t;
        p00Var.v = 1.0f - f5;
        int i4 = this.i4;
        p00Var.w = i4;
        p00Var.x = Color.alpha(i4) == 255 && !z2;
        int M = cn.M(7.0f);
        rectF2.setEmpty();
        p00Var.z = 0.0f;
        r32 r32Var2 = this.a2;
        if (r32Var2 == null || r32Var2.getVisibility() != 0 || r32Var2.getAlpha() <= 0.0f) {
            i = 0;
            z = 1;
            f2 = 1.0f;
        } else {
            float r0 = r0(p00Var) + r32Var2.getTop();
            float f6 = M;
            i = 0;
            f2 = 1.0f;
            z = 1;
            rectF2.set(r32Var2.getX() + f6, r0 + f6, (r32Var2.getX() + r32Var2.getWidth()) - f6, (r0 + r32Var2.getHeight()) - f6);
            p00Var.z = r32Var2.getAlpha();
        }
        rectF.setEmpty();
        p00Var.B = 0.0f;
        s32 s32Var = this.E2;
        if (s32Var != null) {
            r32Var = r32Var2;
            A(p00Var, s32Var, s32Var.getY(), M, M, s32Var.getAlpha());
        } else {
            r32Var = r32Var2;
        }
        s32 s32Var2 = this.P1;
        if (s32Var2 != null && (u32Var = this.O1) != null && u32Var.getAlpha() > 0.0f) {
            A(p00Var, s32Var2, s32Var2.getY(), M + u32Var.getTop() + ((int) this.c3), 0, s32Var2.getAlpha() * u32Var.getAlpha());
        }
        s32 s32Var3 = this.T1;
        if (s32Var3 != null) {
            float f7 = (r32Var == null || r32Var.getVisibility() != 0 || r32Var.getAlpha() == 0.0f) ? 0.0f : this.v0.e;
            if (f7 < f2) {
                A(p00Var, s32Var3, s32Var3.getTop(), 0, 0, (f2 - f7) * s32Var3.getAlpha());
            }
        }
        kp kpVar = this.L2;
        if (kpVar != null) {
            int i5 = i;
            A(p00Var, kpVar, kpVar.getY(), i5 == true ? 1 : 0, i, kpVar.getAlpha());
            r5 = i5;
        } else {
            r5 = i;
        }
        p00Var.a((int) this.d0);
        p00Var.D = Math.max(p00Var.f, p00Var.u - cn.M(f2));
        m42 m42Var2 = this.L1;
        if (m42Var2 == null || s72Var == null || s72Var.d != 0.0f) {
            m42Var2 = this.K1;
        }
        float f8 = this.K1.k() ? 0.0f : f2;
        m42 m42Var3 = this.L1;
        if (m42Var3 != null) {
            f8 = pl4.z(m42Var3.k() ? 0.0f : f2, f8, p00Var.m ? p00Var.n : p00Var.r ? p00Var.s : f2, f8);
        }
        float M2 = cn.M(6.0f) + N0() + p00Var.f;
        if (!rectF2.isEmpty()) {
            M2 = pl4.z(rectF2.bottom + cn.M(5.33f), M2, p00Var.z, M2);
        }
        p00Var.E = M2;
        p00Var.F = (m42Var2.l() || s72Var == null || !s72Var.h || !s72Var.g) ? 0.0f : s72Var.d;
        p00Var.G = rectF.isEmpty() ? p00Var.e : rectF.top - cn.M(9.0f);
        p00Var.H = p00Var.B * f8;
        m42 m42Var4 = this.K1;
        m42 m42Var5 = this.L1;
        p00Var.a(iArr[r5]);
        p00Var.a(iArr[z]);
        p00Var.a(p00Var.c);
        p00Var.a(p00Var.d);
        p00Var.a(p00Var.e);
        p00Var.a(p00Var.f);
        p00Var.a(p00Var.g);
        p00Var.a(p00Var.h);
        p00Var.a(p00Var.i);
        p00Var.a(p00Var.j);
        p00Var.a(fArr[r5]);
        p00Var.a(fArr[z]);
        p00Var.a(p00Var.l);
        p00Var.a(p00Var.m ? f2 : 0.0f);
        p00Var.a(p00Var.n);
        p00Var.a(p00Var.o);
        p00Var.a(p00Var.p);
        p00Var.a(p00Var.q);
        p00Var.a(p00Var.r ? f2 : 0.0f);
        p00Var.a(p00Var.s);
        p00Var.a(p00Var.t);
        p00Var.a(p00Var.u);
        p00Var.a(p00Var.v);
        p00Var.a(p00Var.w >>> 16);
        p00Var.a(p00Var.w & 65535);
        p00Var.a(p00Var.x ? f2 : 0.0f);
        p00Var.a(rectF2.left);
        p00Var.a(rectF2.top);
        p00Var.a(rectF2.right);
        p00Var.a(rectF2.bottom);
        p00Var.a(p00Var.z);
        p00Var.a(rectF.left);
        p00Var.a(rectF.top);
        p00Var.a(rectF.right);
        p00Var.a(rectF.bottom);
        p00Var.a(p00Var.B);
        p00Var.a(p00Var.C);
        p00Var.a(p00Var.D);
        p00Var.a(p00Var.E);
        p00Var.a(p00Var.F);
        p00Var.a(p00Var.G);
        p00Var.a(p00Var.H);
        boolean z4 = (m42Var4 == p00Var.M && m42Var5 == p00Var.N && p00Var.K == p00Var.L) ? r5 : z;
        if (!z4) {
            int i6 = r5;
            while (true) {
                if (i6 >= p00Var.K) {
                    break;
                }
                if (Float.compare(p00Var.I[i6], p00Var.J[i6]) != 0) {
                    z4 = z;
                    break;
                }
                i6++;
            }
        }
        float[] fArr2 = p00Var.J;
        p00Var.J = p00Var.I;
        p00Var.I = fArr2;
        p00Var.L = p00Var.K;
        p00Var.M = m42Var4;
        p00Var.N = m42Var5;
        if (z4) {
            p00Var.a++;
            this.f4 = z;
            try {
                H();
            } finally {
                this.f4 = r5;
            }
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.S3;
        tn1 tn1Var = this.R3;
        if (view != null) {
            view.removeOnLayoutChangeListener(tn1Var);
            this.S3 = null;
        }
        if (!z || (eVar = this.n1) == null || eVar.getFragmentView() == null) {
            return;
        }
        View fragmentView = eVar.getFragmentView();
        this.S3 = fragmentView;
        fragmentView.addOnLayoutChangeListener(tn1Var);
    }

    public final void T() {
        ne1 ne1Var = new ne1(this, getContext(), this.d1, LaunchActivity.R(), this.a, (byte) 1);
        this.J4 = ne1Var;
        ne1Var.p(new ob5(this));
        h42 h42Var = this.d;
        h42Var.addView(this.J4, h42Var.indexOfChild(this.P1), eff.e(-1, -1, 83));
        ne1 ne1Var2 = this.J4;
        ne1Var2.getAdapter().c = false;
        ne1Var2.getAdapter().d = false;
        ne1Var2.getAdapter().e = false;
        e eVar = this.n1;
        if (eVar instanceof wx1) {
            ne1Var2.getAdapter().q0 = false;
            wx1 wx1Var = (wx1) eVar;
            ne7 adapter = ne1Var2.getAdapter();
            wx1Var.j();
            TLRPC.Chat chat = wx1Var.e;
            adapter.getClass();
            adapter.p0 = chat;
            ne1Var2.getAdapter().V(wx1Var.x8);
            ne1Var2.getAdapter().i0 = wx1Var.e != null;
        } else {
            ne1Var2.getAdapter().q0 = true;
            ne1Var2.getAdapter().V(null);
            ne1Var2.getAdapter().i0 = false;
        }
        ne1Var2.getAdapter().j0 = false;
        l1();
    }

    public final void T0(boolean z, boolean z2) {
        this.v0.a(z, z2);
        e14 i0 = i0();
        this.k1 = z;
        e14 i02 = i0();
        final byte b = 1;
        final boolean z3 = this.P1.getTag() != null;
        m42 m42Var = this.K1;
        final boolean z4 = this.k1 && (m42Var == this.s1 || m42Var == this.z1);
        r32 r32Var = this.a2;
        u32 u32Var = this.O1;
        if (z2) {
            r32Var.setVisibility(z3 ? 0 : 8);
            ViewPropertyAnimator duration = r32Var.animate().alpha((z4 && z3) ? 1.0f : 0.0f).setDuration(320L);
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).setUpdateListener(new c32(this, (byte) 4)).withEndAction(new Runnable(this) { // from class: d32
                public final /* synthetic */ y42 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    y42 y42Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                y42Var.O1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                y42Var.a2.setVisibility(8);
                            }
                            y42Var.w1();
                            break;
                    }
                }
            }).start();
            u32Var.setVisibility(0);
            u32Var.animate().translationY((z4 || !z3) ? u32Var.getMeasuredHeight() : 0.0f).alpha((z4 || !z3) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(k93Var).setUpdateListener(new c32(this, r3)).withEndAction(new Runnable(this) { // from class: d32
                public final /* synthetic */ y42 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r4;
                    boolean z5 = z3;
                    boolean z6 = z4;
                    y42 y42Var = this.b;
                    switch (b2) {
                        case 0:
                            if (z6 || !z5) {
                                y42Var.O1.setVisibility(8);
                                break;
                            }
                        default:
                            if (!z6 || !z5) {
                                y42Var.a2.setVisibility(8);
                            }
                            y42Var.w1();
                            break;
                    }
                }
            }).start();
        } else {
            r32Var.setVisibility((z4 && z3) ? 0 : 8);
            r32Var.setAlpha((z4 && z3) ? 1.0f : 0.0f);
            w1();
            u32Var.setAlpha((z4 || !z3) ? 0.0f : 1.0f);
            u32Var.setTranslationY((z4 || !z3) ? u32Var.getMeasuredHeight() : 0.0f);
            u32Var.setVisibility((z4 || !z3) ? (byte) 8 : (byte) 0);
        }
        if (i0 != i02) {
            i0.m(true);
            i02.setText(co.cloneSpans(i0.getText()));
            i02.getEditText().setAllowTextEntitiesIntersection(i0.getEditText().getAllowTextEntitiesIntersection());
            if (i0.getEditText().isFocused()) {
                i02.getEditText().requestFocus();
                i02.getEditText().setSelection(i0.getEditText().getSelectionStart(), i0.getEditText().getSelectionEnd());
            }
        }
        cn.g3(new tt0(this, b));
    }

    public final void U() {
        ArrayList arrayList = this.q3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            s52 s52Var = (s52) arrayList.get(size);
            if ((s52Var != this.K1 || this.Q) && s52Var != this.L1) {
                arrayList.remove(size);
                s52Var.x();
                ViewParent parent = s52Var.getParent();
                h42 h42Var = this.d;
                if (parent == h42Var) {
                    h42Var.removeView(s52Var);
                }
            }
        }
    }

    public final void U0(int i, qh7 qh7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (qh7Var != null && (chatAttachAlertPhotoLayout = this.s1) != null) {
            chatAttachAlertPhotoLayout.p0();
        }
        if (this.O2 == qh7Var && this.N2 == i) {
            return;
        }
        this.O2 = qh7Var;
        if (qh7Var != null && qh7Var.J2()) {
            i = this.O2.U3() ? 2 : this.O2.g3() ? 1 : 0;
        }
        this.N2 = i;
        if (this.O2 != null) {
            this.Z2 = 1;
            this.a3 = false;
        } else {
            this.Z2 = -1;
            this.a3 = true;
        }
        this.H2.f();
        m1(0);
    }

    public final void V(boolean z) {
        this.I4 = true;
        dismiss();
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.H1;
        this.H1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        r72 r72Var = this.F1;
        if (r72Var != null) {
            r72Var.setSendTransitionProgress(f);
        }
        if (this.h) {
            i = Math.round((1.0f - f) * this.n);
        } else {
            i = 0;
        }
        this.f.setAlpha(i);
        this.b.invalidate();
    }

    public final void W() {
        ef efVar = this.H4;
        if (efVar != null) {
            this.H4 = null;
            efVar.dismiss();
        }
        ta2 ta2Var = this.v1;
        if (ta2Var != null) {
            ef efVar2 = ta2Var.A1;
            if (efVar2 != null) {
                ta2Var.A1 = null;
                efVar2.dismiss();
            }
            d71 d71Var = ta2Var.z1;
            if (d71Var != null && d71Var.isShowing()) {
                d71Var.W();
                d71Var.C0();
            }
        }
        ta2 ta2Var2 = this.w1;
        if (ta2Var2 != null) {
            ef efVar3 = ta2Var2.A1;
            if (efVar3 != null) {
                ta2Var2.A1 = null;
                efVar3.dismiss();
            }
            d71 d71Var2 = ta2Var2.z1;
            if (d71Var2 != null && d71Var2.isShowing()) {
                d71Var2.W();
                d71Var2.C0();
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.r0().W0() && PhotoViewer.r0().e2 == this) {
            PhotoViewer.r0().C(false, true);
        }
        r02 r02Var = this.p1;
        if (r02Var != null) {
            this.p1 = null;
            r02Var.f(false);
        }
        h01 h01Var = this.q1;
        if (h01Var != null) {
            this.q1 = null;
            if (h01Var.isShowing()) {
                h01Var.dismiss();
            }
        }
        this.I4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.q0(false);
        }
        v32 v32Var = this.Q1;
        if (v32Var != null) {
            cn.x1(v32Var.getEditText());
        }
        y32 y32Var = this.b2;
        if (y32Var != null) {
            cn.x1(y32Var.getEditText());
        }
        c0();
        if (this.F4 != null) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = this.R;
            if (o1Var != null) {
                cn.r(o1Var);
                this.R = null;
            }
            this.S = false;
            c();
            if (!this.Q) {
                this.Q = true;
                DialogInterface.OnDismissListener onDismissListener = this.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                }
                p();
            }
            this.E4 = true;
            try {
                d();
            } finally {
                this.E4 = false;
            }
        }
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.A0(true);
        }
    }

    public final void W0(boolean z, boolean z2) {
        h42 h42Var;
        ep0 ep0Var = this.k4;
        if (ep0Var.f == z) {
            gg4 gg4Var = ep0Var.h;
            if (gg4Var != null && gg4Var.h) {
                return;
            }
            if (ep0Var.e == (z ? 1.0f : 0.0f)) {
                return;
            }
        }
        boolean z3 = z2 && (h42Var = this.d) != null && h42Var.isAttachedToWindow();
        this.l4 = !z3;
        try {
            ep0Var.a(z, z3);
        } finally {
            this.l4 = false;
        }
    }

    public final void X(int i) {
        if (!this.Q) {
            this.Q = true;
            c();
            this.H = (byte) 2;
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            h42 h42Var = this.d;
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(h42Var, (Property<h42, Float>) View.TRANSLATION_Y, cn.M(10.0f) + (h42Var != null ? h42Var.getMeasuredHeight() : 0)), ObjectAnimator.ofInt(this.f, up.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(k93.g);
            this.y.addListener(new i00(this, b));
            v28.e().k(v28.l1, 512);
            this.y.start();
        }
        this.K1.z(i);
    }

    public final void X0(int i, boolean z) {
        if (this.O2 != null) {
            return;
        }
        this.Z2 = i;
        this.a3 = z;
    }

    public final void Y(m42 m42Var) {
        t92 t92Var = this.z1;
        if (m42Var == t92Var) {
            t92Var.i0 = false;
            ViewPropertyAnimator viewPropertyAnimator = t92Var.g0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                t92Var.g0 = null;
            }
            t92Var.R.setAlpha(0.0f);
            t92Var.b0 = null;
            s92 s92Var = t92Var.P;
            ArrayList arrayList = s92Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((r92) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    q92 q92Var = (q92) arrayList2.get(i2);
                    y7b y7bVar = q92Var.s;
                    if (y7bVar != null) {
                        y7bVar.b(q92Var.O.z);
                        q92Var.s = null;
                    }
                }
            }
            arrayList.clear();
            s92Var.c.clear();
            s92Var.h = new ArrayList();
            s92Var.d = new HashMap();
            s92Var.requestLayout();
            t92Var.f0();
        }
        m42Var.setVisibility(8);
        if (m42Var != this.s1) {
            ViewParent parent = m42Var.getParent();
            h42 h42Var = this.d;
            if (parent == h42Var) {
                h42Var.removeView(m42Var);
            }
        }
        m42Var.C();
    }

    public final void Y0(String str) {
        this.c2 = (byte) 1;
        this.J0 = true;
        this.e2 = false;
        this.T2 = false;
        this.E2.setVisibility(8);
        this.y2.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            y42 y42Var = chatAttachAlertPhotoLayout.d;
            chatAttachAlertPhotoLayout.E1 = (y42Var.c2 == 0 || y42Var.J0) ? false : true;
        }
    }

    public final void Z(int i) {
        this.e2 = true;
        this.E2.setVisibility(0);
        this.L0 = true;
        this.M0 = i;
        this.c2 = (byte) 0;
        this.J0 = false;
        this.K0 = false;
        this.N0 = null;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            this.y2.setTranslationY(0.0f);
            t7Var.setVisibility(8);
        }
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
            e eVar = this.n1;
            if ((eVar instanceof wx1) && !((wx1) eVar).B()) {
                z2 = true;
                if (this.D4 == z2) {
                    if (z2) {
                        cq7.w1(this.Q2).U1().b();
                    }
                    this.D4 = z2;
                    ImageView imageView = this.F0;
                    imageView.setVisibility(0);
                    ImageView imageView2 = this.H0;
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator scaleY = imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f);
                    k93 k93Var = k93.h;
                    scaleY.setInterpolator(k93Var).setDuration(420L).withEndAction(new i32(this, z2, b2)).start();
                    imageView2.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(k93Var).setDuration(420L).withEndAction(new i32(this, z2, b)).start();
                    if (z2) {
                        ud udVar = this.G0;
                        Objects.requireNonNull(udVar);
                        imageView.postDelayed(new td(udVar, (byte) 1), 220L);
                        ud udVar2 = this.I0;
                        Objects.requireNonNull(udVar2);
                        imageView2.postDelayed(new td(udVar2, (byte) 1), 220L);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z2 = false;
        if (this.D4 == z2) {
        }
    }

    @Override // c01
    public final void a() {
        this.K1.K();
        if (this.k2 != null) {
            m0();
        }
        cn.k2(uo6.M0(2131754917, "AccDescrAttachButton"));
        if (this.T2 || this.S2) {
            return;
        }
        K();
    }

    public final void a0(c cVar) {
        String M0 = uo6.M0(2131752045, null);
        zz0 zz0Var = this.y2;
        zz0Var.setText(M0);
        this.e2 = false;
        this.E2.setVisibility(8);
        this.c2 = (byte) 1;
        this.J0 = true;
        this.K0 = true;
        this.r1 = false;
        this.N0 = cVar;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            zz0Var.setTranslationY(-cn.M(8.0f));
            t7Var.setVisibility(0);
            t7Var.setClickable(true);
            t7Var.setAlpha(1.0f);
            t7Var.setScaleX(1.0f);
            t7Var.setScaleY(1.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(long j, String str, boolean z, boolean z2) {
        long j2;
        TLRPC.Peer peer;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        LongSparseArray longSparseArray = this.J1;
        byte b = 0;
        if (longSparseArray.get(j) != null && Objects.equals(str, ((s52) longSparseArray.get(j)).getStartCommand())) {
            s52 s52Var = (s52) longSparseArray.get(j);
            if (s52Var.V) {
                s52Var.V = false;
            }
            if (longSparseArray.get(j) == null) {
                ((s52) longSparseArray.get(j)).a0.setSwipeOffsetAnimationDisallowed(true);
                e1((m42) longSparseArray.get(j), -j, z2);
                if (z) {
                    s52 s52Var2 = (s52) longSparseArray.get(j);
                    TLRPC.User b2 = cq7.w1(s52Var2.T).b2(Long.valueOf(s52Var2.O));
                    ArrayList<TLRPC.TL_attachMenuBot> arrayList = i57.e0(s52Var2.T).b.bots;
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
                        if (tL_attachMenuBot.bot_id == s52Var2.O) {
                            break;
                        }
                    }
                    if (tL_attachMenuBot != null) {
                        cn.h3(new a12(s52Var2, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? uo6.a0("BotAttachMenuShortcatAddedAttachAndSide", null, 2131753093, b2.first_name) : uo6.a0("BotAttachMenuShortcatAddedSide", null, 2131753092, b2.first_name) : uo6.a0("BotAttachMenuShortcatAddedAttach", null, 2131753094, b2.first_name), (byte) 12), 200L);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        e eVar = this.n1;
        if (eVar instanceof wx1) {
            s52 s52Var3 = new s52(this, this.a, getContext());
            s52 s52Var4 = (s52) longSparseArray.get(j);
            if (s52Var4 != null) {
                ArrayList arrayList2 = this.q3;
                if (!arrayList2.contains(s52Var4)) {
                    arrayList2.add(s52Var4);
                }
            }
            longSparseArray.put(j, s52Var3);
            ((s52) longSparseArray.get(j)).setDelegate(new x32(this, s52Var3, str, j));
            wx1 wx1Var = (wx1) eVar;
            qh7 replyingMessageObject = wx1Var.e0.getReplyingMessageObject();
            s52 s52Var5 = (s52) longSparseArray.get(j);
            long a = wx1Var.a();
            int i2 = replyingMessageObject != null ? replyingMessageObject.k.id : 0;
            long q7 = wx1Var.q7();
            jz0 jz0Var = s52Var5.M;
            int i3 = this.Q2;
            s52Var5.T = i3;
            s52Var5.P = a;
            s52Var5.O = j;
            s52Var5.R = i2;
            s52Var5.S = q7;
            s52Var5.U = str;
            c8 c8Var = s52Var5.d0;
            if (c8Var != null) {
                i57.e0(i3);
                c8Var.setVisibility(0);
            }
            jz0Var.setBotUser(cq7.w1(i3).b2(Long.valueOf(j)));
            jz0Var.p(i3, j);
            TLMethod_messages_requestWebView tLMethod_messages_requestWebView = new TLMethod_messages_requestWebView();
            tLMethod_messages_requestWebView.peer = cq7.w1(i3).n1(a);
            tLMethod_messages_requestWebView.bot = cq7.w1(i3).s1(j);
            tLMethod_messages_requestWebView.silent = false;
            tLMethod_messages_requestWebView.platform = "android";
            if (a < 0) {
                j2 = 0;
                TLRPC.ChatFull P0 = cq7.w1(i3).P0(-a);
                if (P0 != null && (peer = P0.default_send_as) != null) {
                    tLMethod_messages_requestWebView.send_as = cq7.w1(i3).q1(peer);
                }
            } else {
                j2 = 0;
            }
            if (str != null) {
                tLMethod_messages_requestWebView.start_param = str;
            }
            if (i2 != 0) {
                epa.B(i3);
                TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                tL_inputReplyToMessage.reply_to_msg_id = i2;
                tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                if (q7 != j2) {
                    tL_inputReplyToMessage.monoforum_peer_id = cq7.w1(i3).n1(q7);
                    tLMethod_messages_requestWebView.reply_to.flags |= 32;
                }
            } else if (q7 != j2) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = cq7.w1(i3).n1(q7);
            }
            JSONObject u = rz0.u(s52Var5.c, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_messages_requestWebView.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_requestWebView, new l52(s52Var5, i3, b));
            v28.f(i3).b(s52Var5, v28.B1);
        }
        if (longSparseArray.get(j) == null) {
        }
    }

    @Override // c01
    public final boolean b() {
        return true;
    }

    public final void b0(t42 t42Var, boolean z) {
        boolean z2;
        boolean z3 = this.c2 != 0 || this.f2 || this.J0 || this.R0;
        byte b = 3;
        byte b2 = 2;
        if (z) {
            t42Var.c = uo6.M0(2131753911, null);
            t42Var.d = new tt0(this, b2);
            t42Var.e = (byte) 3;
        } else if (this.A2 || z3) {
            zz0 zz0Var = this.y2;
            t42Var.c = zz0Var != null ? zz0Var.getText() : null;
            if (this.Q0 && this.c2 != 2 && this.A2 && !z3) {
                t42Var.d = new tt0(this, b);
                t42Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        boolean z4 = (z || chatAttachAlertPhotoLayout == null) ? false : true;
        t42Var.g = ((z4 || z) && this.A2 && this.c2 == 0 && !this.f2) || (z4 && !this.J0 && !this.f2 && (!(this.c2 == 0 && this.A2) && (this.S2 || this.T2)));
        if (z4 && this.A2 && this.r1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.z0()) {
                z2 = true;
                t42Var.h = z2;
                t42Var.i = (z4 || !this.K0 || this.z2 == null) ? false : true;
            }
        }
        z2 = false;
        t42Var.h = z2;
        t42Var.i = (z4 || !this.K0 || this.z2 == null) ? false : true;
    }

    public final void b1(e eVar) {
        if ((eVar instanceof wx1) && fh2.V(((wx1) eVar).e)) {
            new b61(this.B2, this.a).f(cq7.w1(this.Q2).r4.w1.f(), new a12(this, eVar, (byte) 6)).j();
        }
    }

    @Override // o00
    public final void c() {
        c0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            h8b h8bVar = this.U3;
            if (h8bVar != null) {
                h8bVar.d();
            }
            AnimatorSet animatorSet2 = this.V3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.H = (byte) 0;
        }
    }

    public final void c0() {
        m42 m42Var;
        if (this.H == 1) {
            p00 p00Var = this.i3;
            float f = p00Var.t;
            h8b h8bVar = this.U3;
            if (h8bVar != null) {
                this.U3 = null;
                h8bVar.d();
            }
            AnimatorSet animatorSet = this.V3;
            if (animatorSet != null) {
                this.V3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            e42 e42Var = this.T3;
            e42Var.getClass();
            e42Var.a(this, valueOf);
            this.H = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            hr1 hr1Var = this.W3;
            this.W3 = null;
            if (hr1Var != null) {
                hr1Var.run();
            }
            this.E2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.X3;
            if (valueAnimator != null) {
                this.X3 = null;
                valueAnimator.cancel();
            }
            if (f <= 0.0f || (m42Var = this.K1) == null) {
                p00Var.t = 0.0f;
                m42 m42Var2 = this.K1;
                if (m42Var2 != null) {
                    m42Var2.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.addUpdateListener(new gm(this, m42Var, (byte) 7));
            ofFloat.addListener(new v5((Object) this, (Object) m42Var, (byte) 15));
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(k93.f);
            this.X3 = ofFloat;
            ofFloat.start();
        }
    }

    public final boolean c1(boolean z, boolean z2) {
        v32 v32Var;
        float f;
        int i;
        m42 m42Var;
        this.w0.a(z, true);
        s32 s32Var = this.P1;
        if (z == (s32Var.getTag() != null)) {
            return false;
        }
        AnimatorSet animatorSet = this.Y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        s32Var.setTag(z ? 1 : null);
        v32 v32Var2 = this.Q1;
        if (v32Var2.getEditText().isFocused()) {
            j(v32Var2.getEditText());
        }
        v32Var2.m(true);
        this.b2.m(true);
        s72 s72Var = this.l2;
        s32 s32Var2 = this.E2;
        s32 s32Var3 = this.T1;
        if (z) {
            if (!this.R0) {
                s32Var.setVisibility(0);
            }
            s32Var3.setVisibility(0);
        } else if (this.e2 && !s72Var.f) {
            s32Var2.setVisibility(0);
        }
        m42 m42Var2 = this.K1;
        boolean z3 = (m42Var2 == this.s1 || m42Var2 == this.z1) && this.k1;
        r32 r32Var = this.a2;
        u32 u32Var = this.O1;
        a42 a42Var = this.U1;
        if (z2) {
            this.Y1 = new AnimatorSet();
            if (z3) {
                r32Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(s32Var, (Property<s32, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(u32Var, (Property<u32, Float>) property, (!z || z3) ? 0.0f : 1.0f));
            if (!z || z3) {
                v32Var = v32Var2;
            } else {
                u32Var.setVisibility(0);
                v32Var = v32Var2;
                arrayList.add(ObjectAnimator.ofFloat(u32Var, (Property<u32, Float>) View.TRANSLATION_Y, 0.0f));
            }
            arrayList.add(ObjectAnimator.ofFloat(r32Var, (Property<r32, Float>) property, (z && z3) ? 1.0f : 0.0f));
            Property property2 = View.SCALE_X;
            arrayList.add(ObjectAnimator.ofFloat(s32Var3, (Property<s32, Float>) property2, z ? 1.0f : 0.2f));
            Property property3 = View.SCALE_Y;
            arrayList.add(ObjectAnimator.ofFloat(s32Var3, (Property<s32, Float>) property3, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(s32Var3, (Property<s32, Float>) property, z ? 1.0f : 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(a42Var, (Property<a42, Float>) property2, z ? 1.0f : 0.2f));
            arrayList.add(ObjectAnimator.ofFloat(a42Var, (Property<a42, Float>) property3, z ? 1.0f : 0.2f));
            if (s72Var.f) {
                arrayList.add(ObjectAnimator.ofFloat(s32Var, (Property<s32, Float>) View.TRANSLATION_Y, z ? 0.0f : cn.M(48.0f)));
            } else if (this.e2) {
                arrayList.add(ObjectAnimator.ofFloat(s32Var2, (Property<s32, Float>) View.TRANSLATION_Y, z ? cn.M(36.0f) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(s32Var2, (Property<s32, Float>) property, z ? 0.0f : 1.0f));
            }
            byte b = 3;
            if (z3) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new c32(this, b));
                arrayList.add(ofFloat);
            }
            this.Y1.playTogether(arrayList);
            this.Y1.setInterpolator(new DecelerateInterpolator());
            this.Y1.setDuration(180L);
            this.Y1.addListener(new y5(this, z, z3, b));
            this.Y1.start();
            i = 0;
        } else {
            v32Var = v32Var2;
            s32Var.setAlpha(z ? 1.0f : 0.0f);
            u32Var.setAlpha((z && z3) ? 1.0f : 0.0f);
            if (!z || z3) {
                f = 0.0f;
                i = 0;
            } else {
                i = 0;
                u32Var.setVisibility(0);
                f = 0.0f;
                u32Var.setTranslationY(0.0f);
            }
            s32Var3.setScaleX(z ? 1.0f : 0.2f);
            s32Var3.setScaleY(z ? 1.0f : 0.2f);
            s32Var3.setAlpha(z ? 1.0f : f);
            r32Var.setVisibility((z && z3) ? i : 8);
            r32Var.setAlpha((z && z3) ? 1.0f : f);
            a42Var.setScaleX(z ? 1.0f : 0.2f);
            a42Var.setScaleY(z ? 1.0f : 0.2f);
            if (s72Var.f) {
                s32Var.setTranslationY(z ? f : cn.M(48.0f));
            } else if (this.e2 && ((m42Var = this.K1) == null || m42Var.X())) {
                s32Var2.setTranslationY(z ? cn.M(84.0f) : f);
            }
            if (!z) {
                s32Var.setVisibility(4);
                s32Var3.setVisibility(4);
            }
            if (z3) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.K1.getSelectedItemsCount());
        }
        a42Var.g(i, z2);
        a42Var.i(e0() + this.K1.getSelectedItemsCount(), this.O2 != null ? 0L : cq7.w1(this.Q2).Q1(j0()), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v32Var.getLayoutParams();
        int max = Math.max(cn.M(48.0f), a42Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            v32Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // o00
    public void d() {
        s42 s42Var = this.g3;
        if (s42Var == null || this.E4) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = new o1(this, (byte) 16);
            this.F4 = o1Var;
            s42Var.u(o1Var);
        }
    }

    public final void d0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (this.Q) {
            return;
        }
        if (!editTextBoldCursor.isFocusable() || !editTextBoldCursor.isShown()) {
            if (i > 0) {
                cn.h3(new kv1((Object) this, (Object) editTextBoldCursor, z, i, (byte) 1), 50L);
                return;
            } else {
                this.D2 = false;
                return;
            }
        }
        u(true, false);
        editTextBoldCursor.requestFocus();
        if (z) {
            cn.g3(new a12(this, editTextBoldCursor, (byte) 7));
        }
    }

    public final void d1(m42 m42Var) {
        long j = this.i2;
        pb2 pb2Var = this.X0;
        if (m42Var == pb2Var) {
            j = pb2Var.O;
        } else if (m42Var == this.s1) {
            j = 1;
        } else if (m42Var == this.u1) {
            j = 3;
        } else if (m42Var == this.y1) {
            j = 4;
        } else if (m42Var == this.t1) {
            j = 5;
        } else if (m42Var == this.x1) {
            j = 6;
        } else if (m42Var == this.v1) {
            j = 9;
        } else if (m42Var == this.A1) {
            j = 10;
        } else if (m42Var == this.B1) {
            j = 11;
        } else if (m42Var == this.w1) {
            j = 12;
        } else if (m42Var == this.C1) {
            j = 14;
        } else if (m42Var == this.D1) {
            j = 13;
        } else if (m42Var == this.E1) {
            j = 16;
        } else if (m42Var == this.F1) {
            j = 17;
        }
        e1(m42Var, j, true);
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v28.V0 && i != v28.f5 && i != v28.H1) {
            if (i == v28.o5) {
                this.O0 = cq7.w1(yuc.w0).J0();
            }
        } else {
            r42 r42Var = this.H2;
            if (r42Var != null) {
                r42Var.f();
            }
        }
    }

    @Override // o00, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        y32 y32Var;
        v32 v32Var;
        if (this.K1.y() || this.Q) {
            return;
        }
        m42 m42Var = this.K1;
        r72 r72Var = this.F1;
        byte b = 0;
        boolean z = (m42Var != r72Var || r72Var == null || r72Var.c0 || r72Var.d1 == null) ? false : true;
        this.G1 = z;
        if (!z && (v32Var = this.Q1) != null) {
            j(v32Var.getEditText());
        }
        if (!this.G1 && (y32Var = this.b2) != null) {
            j(y32Var.getEditText());
        }
        e eVar = this.n1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        boolean z2 = this.I4;
        byte b2 = 14;
        z6c z6cVar = this.a;
        if (z2 || eVar == null || this.K1.getSelectedItemsCount() <= 0 || this.J0) {
            int i = 0;
            while (true) {
                m42[] m42VarArr = this.I1;
                if (i >= m42VarArr.length) {
                    break;
                }
                m42 m42Var2 = m42VarArr[i];
                if (m42Var2 != null && this.K1 != m42Var2) {
                    m42Var2.y();
                }
                i++;
            }
            cn.s3(this, mr2.p(d7c.u0(d7c.U6, z6cVar), 0), true, new b32(this, b2));
            if (eVar != null) {
                cn.p3(this, eVar.isLightStatusBar());
            }
            this.l3 = false;
            super.dismiss();
            this.I4 = false;
            return;
        }
        if (this.G4) {
            return;
        }
        this.G4 = true;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, eVar.getParentActivity());
        String M0 = uo6.M0(2131751322, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131751323, null);
        alertDialog$Builder.j(uo6.M0(2131751329, null), new b32(this, b));
        byte b3 = 3;
        alertDialog$Builder.g(uo6.M0(2131752532, null), new b32(this, b3));
        efVar.setOnCancelListener(new yu0(this, b3));
        efVar.R = new n1(this, b2);
        this.H4 = efVar;
        efVar.show();
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, z6cVar);
        }
    }

    public final int e0() {
        uh7 uh7Var;
        sh7 sh7Var;
        e eVar = this.n1;
        if (!(eVar instanceof wx1) || (uh7Var = ((wx1) eVar).B5) == null || (sh7Var = uh7Var.b) == null) {
            return 0;
        }
        return sh7Var.g.size();
    }

    public final void e1(m42 m42Var, long j, boolean z) {
        g92 g92Var;
        g92 g92Var2;
        int i;
        y42 y42Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (y42Var.C2 == null && y42Var.L1 == null && y42Var.Y1 == null) {
            m42 m42Var2 = y42Var.K1;
            if (m42Var2 == m42Var) {
                m42Var2.V();
                return;
            }
            ta2 ta2Var = y42Var.w1;
            e eVar = y42Var.n1;
            if (m42Var == ta2Var && !yuc.h(y42Var.Q2).p()) {
                new a19(eVar, 39, false).show();
                return;
            }
            y42Var.z0.a(j == 1, z);
            y42Var.B0.c(Long.valueOf(j), z);
            y42Var.K2 = false;
            y42Var.I2 = false;
            y42Var.M2 = 0.0f;
            y42Var.L2.setVisibility(8);
            RadialProgressView radialProgressView = y42Var.J2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            s32 s32Var = y42Var.E2;
            s32Var.setAlpha(1.0f);
            s32Var.setTranslationY(y42Var.M2);
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = y42Var.J1;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((s52) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
                i2++;
            }
            y42Var.i2 = j;
            t32 t32Var = y42Var.F2;
            int childCount = t32Var.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = t32Var.getChildAt(i3);
                float f2 = f;
                if (childAt instanceof o42) {
                    ((o42) childAt).b(true);
                } else if (childAt instanceof n42) {
                    ((n42) childAt).a(true);
                }
                i3++;
                f = f2;
            }
            float f3 = f;
            y42Var.L1 = m42Var;
            v3b v3bVar = y42Var.k2;
            if (v3bVar != null) {
                v3bVar.y(false);
            }
            s72 s72Var = y42Var.l2;
            if (s72Var.d == f3) {
                y42Var.p1(y42Var.L1);
            }
            boolean z2 = y42Var.L1.r() != 0;
            if (s72Var.g != z2) {
                s72Var.g = z2;
                s72Var.a();
            }
            y42Var.R();
            y42Var.K1.D();
            m42 m42Var3 = y42Var.L1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
            if (m42Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            y42Var.L1.T(y42Var.K1);
            y42Var.L1.setVisibility(0);
            y42Var.B(y42Var.L1);
            y42Var.J();
            if (m42Var.getParent() != null) {
                y42Var.d.removeView(y42Var.L1);
            }
            int indexOfChild = y42Var.d.indexOfChild(y42Var.K1);
            if (y42Var.L1.getParent() != y42Var.d) {
                O0(y42Var.L1);
                h42 h42Var = y42Var.d;
                m42 m42Var4 = y42Var.L1;
                if (m42Var4 != y42Var.x1) {
                    indexOfChild++;
                }
                h42Var.addView(m42Var4, indexOfChild, eff.c(-1.0f, -1));
            }
            tt0 tt0Var = new tt0(y42Var, (byte) 7);
            m42 m42Var5 = y42Var.K1;
            boolean z3 = m42Var5 instanceof t92;
            e42 e42Var = y42Var.m1;
            if (z3 || (y42Var.L1 instanceof t92)) {
                int max = Math.max(y42Var.L1.getWidth(), y42Var.K1.getWidth());
                m42 m42Var6 = y42Var.L1;
                if (m42Var6 instanceof t92) {
                    m42Var6.setTranslationX(max);
                    m42 m42Var7 = y42Var.K1;
                    if ((m42Var7 instanceof ChatAttachAlertPhotoLayout) && (g92Var2 = ((ChatAttachAlertPhotoLayout) m42Var7).h0) != null) {
                        g92Var2.setVisibility(4);
                    }
                } else {
                    y42Var.K1.setTranslationX(-max);
                    m42 m42Var8 = y42Var.L1;
                    if (m42Var8 == chatAttachAlertPhotoLayout && (g92Var = ((ChatAttachAlertPhotoLayout) m42Var8).h0) != null) {
                        g92Var.setVisibility(0);
                    }
                }
                y42Var.L1.setAlpha(1.0f);
                y42Var.K1.setAlpha(1.0f);
                m42 m42Var9 = y42Var.K1;
                if (z) {
                    e42Var.getClass();
                    e42Var.a(m42Var9, valueOf);
                    y42Var.d.getViewTreeObserver().addOnPreDrawListener(new ui1(y42Var, m42Var, tt0Var, (byte) 1));
                } else {
                    m42Var9.E(1.0f);
                    y42Var.L1.E(1.0f);
                    y42Var.K1.u();
                    y42Var.L1.u();
                    y42Var.d.invalidate();
                    m42 m42Var10 = y42Var.K1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    e42Var.getClass();
                    e42Var.a(m42Var10, valueOf2);
                    tt0Var.run();
                }
            } else if (z) {
                AnimatorSet animatorSet = y42Var.s2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    y42Var.s2 = null;
                }
                y42Var.V0 = false;
                if (s72Var.f) {
                    s72Var.f = false;
                    y42Var.x0.a(false, true);
                    if (y42Var.e2 && y42Var.P1.getTag() == null) {
                        s32Var.setVisibility(0);
                    }
                    if (eVar != null) {
                        cn.p3(y42Var, eVar.isLightStatusBar());
                    }
                }
                y42Var.S();
                p00 p00Var = y42Var.i3;
                p00Var.p = Math.max(p00Var.k[0], f3);
                p00Var.q = p00Var.u;
                p00Var.n = f3;
                p00Var.o = f3;
                p00Var.m = true;
                y42Var.L1.setAlpha(f3);
                m42 m42Var11 = y42Var.K1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(y42Var.K1, e42Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(s72Var, s72.i, s72Var.d, 0.0f));
                animatorSet2.setDuration(180L);
                animatorSet2.setInterpolator(k93.f);
                y42Var = this;
                animatorSet2.addListener(new d42(y42Var, p00Var, tt0Var, m42Var11, (byte) 0));
                y42Var.C2 = animatorSet2;
                m42 m42Var12 = y42Var.K1;
                e42Var.getClass();
                e42Var.a(m42Var12, valueOf);
                animatorSet2.start();
            } else {
                m42Var5.setAlpha(f3);
                tt0Var.run();
                y42Var.u1();
                y42Var.d.invalidate();
            }
            a aVar = y42Var.j2;
            if (aVar != null) {
                boolean z4 = m42Var instanceof s52;
                s52 s52Var = z4 ? (s52) m42Var : null;
                if (s52Var == null || !s52Var.l0) {
                    i = 0;
                    if (y42Var.o3) {
                        y42Var.o3 = false;
                        y42Var.e1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        y42Var.v1();
                        y42Var.B0();
                    }
                } else {
                    int customActionBarColorKey = s52Var.getCustomActionBarColorKey();
                    z6c z6cVar = y42Var.a;
                    int u0 = customActionBarColorKey >= 0 ? d7c.u0(customActionBarColorKey, z6cVar) : s52Var.getCustomActionBarBackground();
                    boolean z5 = s52Var.o0;
                    y42Var.e1 = z5;
                    y42Var.p3 = u0;
                    y42Var.o3 = true;
                    my0 my0Var = new my0();
                    my0Var.c(my0Var.a, z5 ? u0 : 0, z6cVar);
                    my0Var.c(my0Var.b, z5 ? u0 : 0, z6cVar);
                    aVar.updateColors();
                    my0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (v3bVar != null) {
                        int a = my0Var.a(d7c.A6);
                        v3bVar.setTitleColor(a);
                        i = 0;
                        v3bVar.d0(a, false);
                        v3bVar.c0(my0Var.a(d7c.o8), false);
                        v3bVar.h0();
                    } else {
                        i = 0;
                    }
                    y42Var.M(u0);
                }
                aVar.setForcedMenuWidth((j == 1 || j == 6 || j == 17 || z4) ? cn.M(46.0f) : j == 4 ? cn.M(84.0f) : i);
            }
        }
    }

    public final View[] f0() {
        s32 s32Var;
        s32 s32Var2;
        s32 s32Var3;
        kp kpVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.s3;
        if (viewArr != null || (s32Var = this.P1) == null || (s32Var2 = this.T1) == null || (s32Var3 = this.E2) == null || (kpVar = this.L2) == null || (radialProgressView = this.J2) == null) {
            return viewArr;
        }
        View[] viewArr2 = {s32Var, s32Var2, s32Var3, kpVar, radialProgressView};
        this.s3 = viewArr2;
        return viewArr2;
    }

    public final void f1(boolean z, Boolean bool) {
        y42 y42Var;
        if (this.v1 == null) {
            y42Var = this;
            ta2 ta2Var = new ta2(y42Var, getContext(), false, this.a, bool);
            y42Var.v1 = ta2Var;
            y42Var.I1[1] = ta2Var;
            ta2Var.setDelegate(new b32(y42Var, (byte) 18));
        } else {
            y42Var = this;
        }
        y42Var.e1(y42Var.v1, 9L, z);
    }

    @Override // o00
    public final boolean g(Rect rect) {
        e eVar = this.n1;
        View fragmentView = eVar != null ? eVar.getFragmentView() : null;
        if (fragmentView == null || !fragmentView.isAttachedToWindow() || fragmentView.getWidth() <= 0) {
            return false;
        }
        int[] iArr = this.P3;
        fragmentView.getLocationOnScreen(iArr);
        View view = this.b;
        if (view.getWidth() <= 0) {
            view = fragmentView.getRootView();
        }
        int[] iArr2 = this.Q3;
        view.getLocationOnScreen(iArr2);
        int i = iArr[0] - iArr2[0];
        rect.set(i, 0, fragmentView.getWidth() + i, view.getHeight());
        return true;
    }

    public final TLRPC.Chat g0() {
        e eVar = this.n1;
        return eVar instanceof wx1 ? ((wx1) eVar).e : cq7.w1(this.Q2).O0(Long.valueOf(-this.d1));
    }

    public final void g1(int i) {
        u42 u42Var = this.r3;
        int i2 = u42Var.c - i;
        if (i2 > 0) {
            m42 m42Var = this.K1;
            RecyclerView keyboardList = m42Var != null ? m42Var.getKeyboardList() : null;
            if (keyboardList != null && keyboardList.isShown() && keyboardList.getLayoutManager() != null) {
                i2 = Math.min(i2, Math.max(0, keyboardList.canScrollVertically(1) ? (keyboardList.computeVerticalScrollRange() - keyboardList.computeVerticalScrollOffset()) - keyboardList.computeVerticalScrollExtent() : 0));
            }
            if (i2 > 0) {
                u42Var.c -= i2;
                this.d.requestLayout();
            }
        }
    }

    @Override // o00
    public final ArrayList h() {
        ArrayList<h8c> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            m42[] m42VarArr = this.I1;
            if (i >= m42VarArr.length) {
                arrayList.add(new h8c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.c5));
                return arrayList;
            }
            m42 m42Var = m42VarArr[i];
            if (m42Var != null && (themeDescriptions = m42Var.getThemeDescriptions()) != null) {
                arrayList.addAll(themeDescriptions);
            }
            i++;
        }
    }

    public final float h0() {
        return r3.getMeasuredHeight() - ((1.0f - this.P1.getAlpha()) * (r3.getMeasuredHeight() - cn.M(84.0f)));
    }

    public final void h1(boolean z) {
        this.y3 = false;
        m42 m42Var = this.x3;
        if (m42Var != null) {
            this.x3 = null;
            m42Var.H();
        }
        m42 m42Var2 = this.K1;
        if (m42Var2 == null) {
            return;
        }
        this.x3 = m42Var2;
        u42 u42Var = this.r3;
        int i = u42Var.a;
        int i2 = this.e0;
        if (i2 < 0) {
            i2 = this.W.g;
        }
        this.z3 = Math.max(i, Math.max(0, i2 - this.W.e));
        this.A3 = u42Var.a;
        this.B3 = z;
        if ((this.K1 instanceof s52) && !this.K2) {
            this.E2.setVisibility(z ? 8 : 0);
        }
        this.x3.I(z);
    }

    public final e14 i0() {
        m42 m42Var;
        return (this.k1 && ((m42Var = this.K1) == this.s1 || m42Var == this.z1)) ? this.b2 : this.Q1;
    }

    public final void i1() {
        m42 m42Var;
        int i;
        if (this.Q1 == null || this.b2 == null || (m42Var = this.K1) == null) {
            return;
        }
        if (m42Var.getOwnEmojiPanelView() != null) {
            i = this.K1.q() ? this.K1.getOwnEmojiPadding() : 0;
        } else {
            e14 i0 = i0();
            int emojiPadding = i0.e ? i0.getEmojiPadding() : 0;
            if (i0.Q) {
                this.t3 = true;
            }
            i = emojiPadding;
        }
        f00 f00Var = this.K;
        if (i <= 0) {
            if (f00Var.w == 0 || this.u3) {
                return;
            }
            this.u3 = true;
            f00Var.i(this.t3 && !this.J);
            return;
        }
        this.t3 = false;
        if (f00Var.w != i || f00Var.s == 1 || this.u3) {
            this.u3 = false;
            f00Var.g(i);
            s0(q0());
        }
    }

    public final long j0() {
        e eVar = this.n1;
        return eVar instanceof wx1 ? ((wx1) eVar).a() : this.d1;
    }

    public final int k0() {
        r32 r32Var;
        int N0 = N0() + cn.M(7.0f);
        return (!this.k1 || (r32Var = this.a2) == null || r32Var.getVisibility() != 0 || r32Var.getAlpha() <= 0.0f) ? N0 : cn.Y1(r32Var.getAlpha(), N0, r32Var.getMeasuredHeight() + cn.M(11.0f) + cn.M(1.0f) + l0());
    }

    public final void k1(boolean z, boolean z2) {
        m42 m42Var;
        this.x0.a(z, z2);
        s72 s72Var = this.l2;
        if (z != s72Var.f) {
            s72Var.f = z;
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.s2 = null;
            }
            s32 s32Var = this.E2;
            if (!z && this.e2 && this.P1.getTag() == null) {
                s32Var.setVisibility(0);
            }
            e eVar = this.n1;
            if (eVar != null) {
                if (z) {
                    cn.p3(this, mr2.h(d7c.u0(this.k3 ? d7c.ch : d7c.b5, this.a)) > 0.699999988079071d);
                } else {
                    cn.p3(this, eVar.isLightStatusBar());
                }
            }
            if (!z2) {
                if (z && this.e2 && ((m42Var = this.K1) == null || m42Var.X())) {
                    s32Var.setVisibility(4);
                }
                s72Var.b(z ? 1.0f : 0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.s2 = animatorSet2;
            animatorSet2.setDuration((long) (Math.abs((z ? 1.0f : 0.0f) - s72Var.d) * 180.0f));
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(s72Var, s72.i, z ? 1.0f : 0.0f));
            this.s2.playTogether(arrayList);
            this.s2.addListener(new a8((byte) 14, (Object) this, z));
            this.s2.setInterpolator(k93.g);
            this.s2.setDuration(220L);
            this.s2.start();
        }
    }

    public final int l0() {
        return (cn.M(6.0f) + (cn.M(23.0f) + ((N0() / 2) - cn.M(1.0f)))) - cn.M(11.0f);
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.S1;
        v32 v32Var = this.Q1;
        v32Var.getLocationOnScreen(iArr);
        if (this.J4 != null) {
            m42 m42Var = this.K1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if ((m42Var == chatAttachAlertPhotoLayout || m42Var == this.z1) && this.k1) {
                r32 r32Var = this.a2;
                alpha = (r32Var.getAlpha() * r32Var.getMeasuredHeight()) + (r32Var.getY() - this.J4.getTop());
            } else {
                alpha = (-v32Var.getHeight()) - this.r3.a;
            }
            if (Math.abs(this.J4.getTranslationY() - alpha) > 0.5f) {
                this.J4.setTranslationY(alpha);
                this.J4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                }
            }
        }
        Q();
    }

    public final e4b m0() {
        if (this.d == null) {
            return null;
        }
        if (this.n2 == null) {
            e4b e4bVar = new e4b(getContext());
            this.n2 = e4bVar;
            this.d.addView(e4bVar, eff.c(-1.0f, -1));
        }
        return this.n2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r6.f2 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r6.A2 == false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1(int i) {
        if (this.C2 == null) {
            int selectedItemsCount = this.K1.getSelectedItemsCount();
            a42 a42Var = this.U1;
            if (selectedItemsCount == 0) {
                a42Var.g(0, i != 0);
                c1(false, i != 0);
            } else {
                if (c1(true, i != 0) || i == 0) {
                    a42Var.g(selectedItemsCount, i != 0);
                    a42Var.a();
                } else {
                    a42Var.g(selectedItemsCount, true);
                    a42Var.a();
                }
            }
            this.K1.O(selectedItemsCount);
            O(i != 0);
            if (this.K1 == this.s1 && ((this.n1 instanceof wx1) || this.c2 != 0 || this.f2)) {
                if (selectedItemsCount == 0) {
                    if (!this.A2) {
                        if (this.c2 == 0) {
                        }
                    }
                    this.A2 = (selectedItemsCount == 0 && this.c2 == 0 && !this.f2) ? false : true;
                }
            }
            E(true);
            r1(i != 0);
            qh7 qh7Var = this.O2;
            long Q1 = (qh7Var == null || qh7Var.D5()) ? cq7.w1(this.Q2).Q1(j0()) : 0L;
            m42 m42Var = this.K1;
            a42Var.i(e0() + (m42Var != null ? m42Var.getSelectedItemsCount() : 0), Q1, true);
            v32 v32Var = this.Q1;
            if (v32Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v32Var.getLayoutParams();
                int max = Math.max(cn.M(48.0f), a42Var.l());
                if (marginLayoutParams.rightMargin != max) {
                    marginLayoutParams.rightMargin = max;
                    v32Var.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public final int n0(m42 m42Var) {
        int p0 = (p0() + m42Var.getButtonsHideOffset()) - cn.M(13.0f);
        return m42Var == this.s1 ? Math.min(p0, k0()) : p0;
    }

    public final void n1(float f) {
        int i = 0;
        while (i < 2) {
            e14 e14Var = i == 0 ? this.Q1 : this.b2;
            n94 emojiView = e14Var != null ? e14Var.getEmojiView() : null;
            if (emojiView != null && emojiView.getVisibility() == 0) {
                float top = f <= ((float) this.W.e) ? r2 - emojiView.getTop() : Math.max(0.0f, (this.d.getHeight() - f) - emojiView.getTop());
                if (emojiView.getTranslationY() != top) {
                    emojiView.setTranslationY(top);
                    this.d.invalidate();
                }
            }
            i++;
        }
    }

    public final int o0() {
        boolean z = this.k3;
        z6c z6cVar = this.a;
        if (z) {
            return d7c.u0(d7c.ch, z6cVar);
        }
        boolean a = z6cVar != null ? z6cVar.a() : d7c.I.o();
        Iterator it = this.B0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            ck6 ck6Var = (ck6) it.next();
            long longValue = ((Long) ck6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += ck6Var.c();
            }
        }
        return mr2.f(igf.a(f, 0.0f, 1.0f), d7c.u0(d7c.b5, z6cVar), d7c.u0(a ? d7c.U6 : d7c.c5, z6cVar));
    }

    public final void o1() {
        oa5 oa5Var = this.g1;
        if (oa5Var != null) {
            oa5Var.updateColors();
            oa5Var.invalidateSelf();
        }
        oa5 oa5Var2 = this.f1;
        if (oa5Var2 != null) {
            oa5Var2.updateColors();
            oa5Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j1;
            if (i >= arrayList.size()) {
                return;
            }
            ((oa5) arrayList.get(i)).updateColors();
            ((oa5) arrayList.get(i)).invalidateSelf();
            i++;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        v3b v3bVar;
        if (this.W0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        if (this.m2 && (v3bVar = this.k2) != null && v3bVar.S()) {
            return;
        }
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.t(true);
            return;
        }
        if (this.K1.s()) {
            return;
        }
        if (i0() == null || !i0().e) {
            super.onBackPressed();
        } else {
            i0().m(true);
        }
    }

    @Override // o00, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.n1;
        if (eVar != null) {
            cn.p3(this, eVar.isLightStatusBar());
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.K1.P(i)) {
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
            ((LaunchActivity) context).D0.add(this.W0);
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
            ((LaunchActivity) context).D0.remove(this.W0);
        }
    }

    public final int p0() {
        r32 r32Var = this.a2;
        return r0 + (r32Var != null ? (int) (r32Var.getAlpha() * r32Var.getMeasuredHeight()) : 0);
    }

    public final void p1(m42 m42Var) {
        v3b v3bVar;
        boolean z = m42Var == null || m42Var.a0();
        s72 s72Var = this.l2;
        if (s72Var != null && s72Var.h != z) {
            s72Var.h = z;
            s72Var.a();
        }
        if (this.m2 != z) {
            this.m2 = z;
            if (!z && (v3bVar = this.k2) != null) {
                v3bVar.y(false);
            }
            this.j2.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    @Override // o00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        float c;
        h42 h42Var;
        float a;
        int i;
        int i2;
        if (this.d == null || f0() == null || this.K1 == null) {
            return;
        }
        f00 f00Var = this.K;
        gg4 gg4Var = f00Var.a;
        oxc oxcVar = f00Var.d;
        float f = (gg4Var.h && f00Var.s != 1 && this.W.g == 0) ? oxcVar.d.a : f00Var.w;
        boolean z = this.Z;
        int i3 = this.e0;
        if (z) {
            if (i3 < 0) {
                i3 = this.W.g;
            }
            float max = Math.max(i3, f);
            float f2 = this.a0;
            c = ((max - f2) * this.b0) + f2;
        } else if (i3 >= 0) {
            c = Math.max(i3, f);
        } else if (Build.VERSION.SDK_INT < 30) {
            c = oxcVar.d.a;
        } else {
            if (f00Var.H != null && f00Var.K > 0) {
                float f3 = this.W.g;
                float f4 = f00Var.J;
                if (f3 < f4) {
                    c = Math.max(f4, Math.min(f00Var.w, oxcVar.d.a));
                }
            }
            c = f00Var.c();
        }
        this.d0 = c;
        int max2 = Math.max(0, Math.round(c) - this.W.e);
        F(max2);
        n1(c);
        l1();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null && this.K1 == chatAttachAlertPhotoLayout) {
            chatAttachAlertPhotoLayout.l0();
        }
        int max3 = Math.max(0, q0() - this.W.e);
        u42 u42Var = this.r3;
        boolean z2 = u42Var.e == 0 && max3 > 0;
        u42Var.e = max3;
        m42 m42Var = this.K1;
        RecyclerView keyboardList = (max3 <= 0 || !I(m42Var)) ? null : m42Var.getKeyboardList();
        RecyclerView recyclerView = this.M3;
        if (recyclerView != keyboardList) {
            x xVar = this.N3;
            if (recyclerView != null) {
                recyclerView.w0(xVar);
            }
            this.M3 = keyboardList;
            if (keyboardList != null) {
                keyboardList.l(xVar);
            }
        }
        if (z2 && this.H3 == null && !this.V0 && this.L1 == null && this.C2 == null && I(m42Var)) {
            int currentItemTop = m42Var.getCurrentItemTop();
            int n0 = n0(m42Var);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > n0) {
                RecyclerView keyboardList2 = m42Var.getKeyboardList();
                keyboardList2.I0();
                this.H3 = keyboardList2;
                this.I3 = currentItemTop;
                this.J3 = n0;
                this.K3 = Math.max(1, max3 - max2);
                this.L3 = max2;
                this.G3 = false;
                t1();
                if (!k() && !f00Var.a.h && Math.abs(this.d0 - q0()) < 1.0f) {
                    int i4 = this.J3;
                    if (currentItemTop <= i4) {
                        this.H3 = null;
                    } else {
                        this.G3 = true;
                        keyboardList2.D0(currentItemTop - i4, v28.Y3, k93.h);
                    }
                    if (this.x3 != null) {
                        if (!this.B3 || (i = this.z3) <= (i2 = this.A3)) {
                            int i5 = this.z3;
                            a = i5 > 0 ? igf.a(max2 / i5, 0.0f, 1.0f) : x0() ? 1.0f : 0.0f;
                        } else {
                            a = igf.a((max2 - i2) / (i - i2), 0.0f, 1.0f);
                        }
                        m42 m42Var2 = this.x3;
                        int i6 = this.e0;
                        if (i6 < 0) {
                            i6 = this.W.g;
                        }
                        m42Var2.G(a, Math.max(0, i6 - this.W.e) - u42Var.a);
                    }
                    int q0 = q0();
                    s0(q0);
                    if (this.y3 && (h42Var = this.d) != null && !h42Var.isLayoutRequested()) {
                        this.d.requestLayout();
                    }
                    if (!k() || Math.abs(c - q0) >= 1.0f) {
                    }
                    s0(q0);
                    if (f00Var.w == 0) {
                        boolean z3 = this.u3;
                        e14 e14Var = this.b2;
                        e14 e14Var2 = this.Q1;
                        if (z3) {
                            if (e14Var2 != null) {
                                e14Var2.e();
                            }
                            if (e14Var != null) {
                                e14Var.e();
                            }
                        }
                        int i7 = 0;
                        while (i7 < 2) {
                            e14 e14Var3 = i7 == 0 ? e14Var2 : e14Var;
                            if (e14Var3 != null && e14Var3.getEmojiView() != null && e14Var3.getEmojiView().getVisibility() != 8 && !e14Var3.e && !e14Var3.Q) {
                                e14Var3.k();
                                e14Var3.getEmojiView().setTranslationY(0.0f);
                            }
                            i7++;
                        }
                    }
                    g1(q0);
                    if (this.J) {
                        int i8 = u42Var.d;
                        int i9 = this.W.g;
                        if (i8 != i9) {
                            u42Var.d = i9;
                            this.d.requestLayout();
                            if ((this.K1 instanceof s52) && !this.K2) {
                                int i10 = 0;
                                while (true) {
                                    LongSparseArray longSparseArray = this.J1;
                                    if (i10 >= longSparseArray.size()) {
                                        break;
                                    }
                                    ((s52) longSparseArray.valueAt(i10)).setMeasureOffsetY(cn.M(84.0f));
                                    i10++;
                                }
                            }
                            m42 m42Var3 = this.K1;
                            if (m42Var3 != null) {
                                View findFocus = m42Var3.findFocus();
                                if (findFocus instanceof EditText) {
                                    findFocus.requestRectangleOnScreen(new Rect(0, 0, findFocus.getWidth(), findFocus.getHeight()), false);
                                }
                            }
                        }
                    }
                    m42 m42Var4 = this.x3;
                    if (m42Var4 != null) {
                        this.x3 = null;
                        m42Var4.H();
                        this.d.requestLayout();
                        return;
                    }
                    return;
                }
            }
        }
        RecyclerView recyclerView2 = this.H3;
        if (recyclerView2 != null && !this.G3) {
            if (m42Var != null && m42Var.getKeyboardList() == recyclerView2 && this.L1 == null && recyclerView2.K) {
                int currentItemTop2 = m42Var.getCurrentItemTop();
                if (currentItemTop2 != Integer.MAX_VALUE) {
                    if (max3 == 0) {
                        int i11 = this.J3;
                        if (currentItemTop2 <= i11) {
                            this.H3 = null;
                        } else {
                            this.G3 = true;
                            recyclerView2.D0(currentItemTop2 - i11, v28.Y3, k93.h);
                        }
                    } else {
                        float a2 = igf.a((max2 - this.L3) / this.K3, 0.0f, 1.0f);
                        int round = Math.round(cn.Y1(a2, this.I3, this.J3));
                        if (currentItemTop2 > round) {
                            recyclerView2.scrollBy(0, currentItemTop2 - round);
                        }
                        if (a2 >= 1.0f) {
                            this.H3 = null;
                        }
                    }
                }
            } else {
                this.H3 = null;
            }
        }
        if (this.x3 != null) {
        }
        int q02 = q0();
        s0(q02);
        if (this.y3) {
            this.d.requestLayout();
        }
        if (k()) {
        }
    }

    public final int q0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        return Math.max(i, this.K.w);
    }

    public final void q1(m42 m42Var, int i) {
        int currentItemTop;
        m42 m42Var2;
        if (m42Var == null || (currentItemTop = m42Var.getCurrentItemTop()) == Integer.MAX_VALUE) {
            return;
        }
        boolean z = false;
        if (m42Var == this.K1) {
            this.b4 = currentItemTop;
            RecyclerView recyclerView = this.H3;
            if (recyclerView != null && (currentItemTop <= this.J3 || (this.G3 && recyclerView.getScrollState() == 0))) {
                this.H3 = null;
                this.G3 = false;
            }
            t1();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) m42Var.getLayoutParams();
        int h = bs1.h(11.0f, layoutParams == null ? 0 : layoutParams.topMargin, currentItemTop);
        m42 m42Var3 = this.K1;
        char c = m42Var3 == m42Var ? (char) 0 : (char) 1;
        if ((m42Var3 instanceof t92) || (this.L1 instanceof t92)) {
            Object obj = this.C2;
            if ((obj instanceof h8b) && ((h8b) obj).f) {
                z = true;
            }
        }
        int[] iArr = this.i3.b;
        if (iArr[c] != h || z) {
            iArr[c] = h;
            this.d.invalidate();
        }
        if (i == 0 || m42Var != (m42Var2 = this.K1)) {
            return;
        }
        RecyclerView keyboardList = m42Var2 != null ? m42Var2.getKeyboardList() : null;
        if (keyboardList == null || keyboardList.getScrollState() == 0 || k() || this.r3.c <= q0()) {
            return;
        }
        g1(q0());
    }

    public final float r0(p00 p00Var) {
        float N0 = N0() - ((r0 - cn.M(46.0f)) / 2.0f);
        return Math.max(N0, (p00Var.u - this.a2.getTop()) + cn.V1(cn.Y1(this.j4, cn.M(13.0f), l0()) + cn.M(9.0f), N0 - cn.M(1.0f), this.j4));
    }

    public final void r1(boolean z) {
        ru7 ru7Var;
        if (this.s1 == null || (ru7Var = this.u2) == null) {
            return;
        }
        boolean z2 = !ChatAttachAlertPhotoLayout.i0();
        ru7Var.e = z2;
        if (!z) {
            ru7Var.f.a(z2);
        }
        ru7Var.invalidateSelf();
        E(true);
    }

    public final void s0(int i) {
        u42 u42Var = this.r3;
        if (i > u42Var.c) {
            u42Var.c = i;
            h42 h42Var = this.d;
            if (h42Var != null) {
                h42Var.requestLayout();
            }
        }
    }

    public final void s1(boolean z) {
        m42 m42Var = this.s1;
        if (!z) {
            d1(m42Var);
            return;
        }
        if (this.Q0) {
            if (this.z1 == null) {
                Context context = getContext();
                z6c z6cVar = this.C0;
                if (z6cVar == null) {
                    z6cVar = this.a;
                }
                t92 t92Var = new t92(this, z6cVar, context);
                t92Var.S = 0.0f;
                t92Var.T = 0.0f;
                t92Var.U = 0.0f;
                t92Var.V = 0.0f;
                t92Var.W = 0.0f;
                t92Var.a0 = 0.0f;
                t92Var.b0 = null;
                t92Var.c0 = false;
                t92Var.e0 = 0.0f;
                t92Var.i0 = false;
                t92Var.k0 = TLObject.FLAG_31;
                t92Var.l0 = false;
                y42 y42Var = t92Var.d;
                t92Var.m0 = !y42Var.o();
                t92Var.M = z6cVar;
                t92Var.n = true;
                t92Var.setWillNotDraw(false);
                TextView textView = new TextView(context);
                t92Var.R = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = d7c.d5;
                z6c z6cVar2 = t92Var.c;
                f8c.X(textView, i, z6cVar2);
                textView.setText(uo6.M0(2131753911, null));
                textView.setTypeface(cn.o());
                textView.setCompoundDrawablePadding(cn.M(4.0f));
                textView.setPadding(0, 0, cn.M(10.0f), 0);
                textView.setAlpha(0.0f);
                ew ewVar = new ew(t92Var, context, z6cVar2, (byte) 10);
                t92Var.N = ewVar;
                ewVar.setAdapter(new lt(t92Var, (byte) 3));
                bi6 bi6Var = new bi6(1, false);
                t92Var.O = bi6Var;
                ewVar.setLayoutManager(bi6Var);
                ewVar.setClipChildren(false);
                ewVar.setClipToPadding(false);
                ewVar.setOverScrollMode(2);
                ewVar.setVerticalScrollBarEnabled(false);
                s92 s92Var = new s92(t92Var, context);
                t92Var.P = s92Var;
                s92Var.setClipToPadding(true);
                s92Var.setClipChildren(true);
                t92Var.addView(ewVar, eff.c(-1.0f, -1));
                t92Var.setBlur3Capture(ewVar);
                t92Var.h0 = y42Var.s1;
                s92Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t92Var.h0;
                s92Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                s92Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                s92Var.c();
                UndoView undoView = new UndoView(context, null, false, y42Var.C0);
                t92Var.Q = undoView;
                undoView.setEnterOffsetMargin(cn.M(32.0f));
                t92Var.addView(undoView, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                t92Var.f0 = context.getResources().getDrawable(R.drawable.play_mini_video);
                this.z1 = t92Var;
                t92Var.bringToFront();
            }
            m42 m42Var2 = this.K1;
            t92 t92Var2 = this.z1;
            if (m42Var2 != t92Var2) {
                m42Var = t92Var2;
            }
            d1(m42Var);
        }
    }

    @Override // o00, android.app.Dialog
    public final void show() {
        super.show();
        this.P2 = false;
        E(true);
        G();
        if (this.o3) {
            this.o3 = false;
            this.e1 = false;
            a aVar = this.j2;
            aVar.updateColors();
            aVar.invalidate();
            v1();
            B0();
        }
    }

    public final void t0() {
        e14 i0;
        this.O3 = true;
        J();
        h42 h42Var = this.d;
        View findFocus = h42Var != null ? h42Var.findFocus() : null;
        if (findFocus != null && this.J) {
            j(findFocus);
        }
        m42 m42Var = this.K1;
        if ((m42Var == null || !m42Var.m()) && (i0 = i0()) != null && i0.e) {
            i0.m(true);
        }
    }

    public final void t1() {
        boolean z;
        m42 m42Var = this.K1;
        if (m42Var == null || this.l2 == null || this.b4 == Integer.MAX_VALUE || this.i3.m) {
            return;
        }
        m42 m42Var2 = this.L1;
        if (m42Var2 == null || !((m42Var instanceof t92) || (m42Var2 instanceof t92))) {
            this.c4 = p0();
            if (this.H3 == null) {
                if (hd9.f(13.0f, p0(), this.b4) > this.K1.getButtonsHideOffset()) {
                    z = false;
                    this.V0 = z;
                    k1(z, true);
                }
            }
            z = true;
            this.V0 = z;
            k1(z, true);
        }
    }

    @Override // fg4
    public final void u0(float f, int i) {
        if (i == 6 && f == 0.0f && !this.l4) {
            E(true);
        }
    }

    public final void u1() {
        r32 r32Var = this.a2;
        if (r32Var == null) {
            return;
        }
        r32Var.setTranslationY(r0(this.i3));
        if (this.k1) {
            l1();
        }
        Q();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0233 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x033e  */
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
        y42 y42Var;
        aa4 aa4Var;
        g92 g92Var;
        p25 p25Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        m42 m42Var;
        m42 m42Var2;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2;
        boolean isShowing = isShowing();
        s72 s72Var = this.l2;
        s32 s32Var = this.E2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = this.s1;
        if (!isShowing) {
            Object obj = this.C2;
            if (obj != null) {
                this.C2 = null;
                if (obj instanceof Animator) {
                    ((Animator) obj).cancel();
                } else if (obj instanceof h8b) {
                    ((h8b) obj).d();
                }
            }
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                this.s2 = null;
                animatorSet.cancel();
            }
            this.l4 = true;
            try {
                this.k4.a(false, false);
                this.l4 = false;
                ValueAnimator valueAnimator = this.D3;
                if (valueAnimator != null) {
                    this.D3 = null;
                    valueAnimator.cancel();
                }
                J();
                h8b h8bVar = this.U3;
                if (h8bVar != null) {
                    this.U3 = null;
                    h8bVar.d();
                }
                AnimatorSet animatorSet2 = this.V3;
                if (animatorSet2 != null) {
                    this.V3 = null;
                    animatorSet2.cancel();
                }
                m42 m42Var3 = this.L1;
                if (m42Var3 != null) {
                    this.L1 = null;
                    m42 m42Var4 = this.K1;
                    if (m42Var3 == chatAttachAlertPhotoLayout3) {
                        if (m42Var4 != null && m42Var4 != chatAttachAlertPhotoLayout3) {
                            Y(m42Var4);
                        }
                        this.K1 = chatAttachAlertPhotoLayout3;
                        this.v4 = true;
                    } else if (m42Var3 != m42Var4) {
                        Y(m42Var3);
                        if (this.K1 == chatAttachAlertPhotoLayout3) {
                            this.v4 = true;
                        }
                    }
                }
                m42 m42Var5 = this.K1;
                t92 t92Var = this.z1;
                if (m42Var5 == t92Var && t92Var != null) {
                    Y(t92Var);
                    this.K1 = chatAttachAlertPhotoLayout3;
                    this.v4 = true;
                }
                this.l1 = 0.0f;
                m42[] m42VarArr = {chatAttachAlertPhotoLayout3, this.z1};
                for (int i = 0; i < 2; i++) {
                    m42 m42Var6 = m42VarArr[i];
                    if (m42Var6 != null) {
                        m42Var6.setTranslationX(0.0f);
                        m42Var6.setTranslationY(0.0f);
                        m42Var6.setAlpha(1.0f);
                    }
                }
                R();
                v3b v3bVar = this.k2;
                if (v3bVar != null) {
                    v3bVar.y(false);
                }
                if (s72Var != null) {
                    s72Var.f = false;
                    s72Var.b(0.0f);
                    if (s72Var.e != 0.0f) {
                        s72Var.e = 0.0f;
                        s72Var.a();
                    }
                }
                this.x0.a(false, false);
                this.j4 = 0.0f;
                m42 m42Var7 = this.m4;
                this.m4 = null;
                if (m42Var7 != null) {
                    m42Var7.B(false);
                }
                this.n4 = null;
                this.o4 = null;
                this.p4 = (byte) 0;
                this.q4 = 0;
                if (this.e2 && s32Var != null) {
                    s32Var.setVisibility(0);
                }
                this.V0 = false;
                this.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                this.c4 = TLObject.FLAG_31;
                p00 p00Var = this.i3;
                p00Var.m = false;
                p00Var.r = false;
                p00Var.n = 0.0f;
                p00Var.o = 0.0f;
                p00Var.s = 0.0f;
                p00Var.t = 0.0f;
                int[] iArr = p00Var.b;
                iArr[0] = 0;
                iArr[1] = 0;
                this.G4 = false;
                this.I4 = false;
                this.l3 = false;
                if (this.K1 == chatAttachAlertPhotoLayout3 && !this.v4) {
                    E(false);
                }
                Q0();
            } catch (Throwable th) {
                this.l4 = false;
                throw th;
            }
        }
        this.Z1 = 0L;
        this.U1.setEffect(0L);
        this.K2 = false;
        this.I2 = false;
        this.M2 = 0.0f;
        this.L2.setVisibility(8);
        RadialProgressView radialProgressView = this.J2;
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        s32Var.setAlpha(1.0f);
        s32Var.setTranslationY(0.0f);
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.J1;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((s52) longSparseArray.valueAt(i2)).setMeasureOffsetY(0);
            i2++;
        }
        byte b = this.c2;
        e eVar = this.n1;
        if (b != 2) {
            if (eVar instanceof wx1) {
                wx1 wx1Var = (wx1) eVar;
                chat = wx1Var.e;
                user = wx1Var.j();
            } else {
                long j = this.d1;
                int i3 = this.Q2;
                if (j >= 0) {
                    user = cq7.w1(i3).b2(Long.valueOf(this.d1));
                    chat = null;
                } else if (j < 0) {
                    chat = cq7.w1(i3).O0(Long.valueOf(-this.d1));
                    user = null;
                }
            }
            z = eVar instanceof wx1;
            if ((z && this.c2 != 2) || chat != null || user != null) {
                if (chat != null) {
                    this.S2 = fh2.p(chat);
                    this.T2 = fh2.u(chat);
                    this.U2 = fh2.o(chat);
                    this.V2 = fh2.r(chat);
                    this.W2 = !fh2.V(chat) && fh2.r(chat);
                    this.X2 = fh2.q(chat);
                    this.R2 = fh2.l(chat);
                } else {
                    this.V2 = lvc.v(user) || lvc.D(user);
                    this.W2 = !z || ((wx1) eVar).h == null;
                }
            }
            if (this.K0) {
                this.S2 = true;
                this.T2 = true;
            }
            if (this.Y2) {
                this.V2 = false;
                this.W2 = false;
            }
            v32 v32Var = this.Q1;
            if (z || this.c2 == 2) {
                v32Var.setVisibility(this.a1 ? 0 : 4);
            }
            boolean z3 = this.T2;
            boolean z4 = this.S2;
            boolean z5 = this.R2;
            y42Var = chatAttachAlertPhotoLayout3.d;
            aa4Var = chatAttachAlertPhotoLayout3.W;
            boolean z6 = !z3 || z4;
            chatAttachAlertPhotoLayout3.K0 = z6;
            chatAttachAlertPhotoLayout3.L0 = z3;
            chatAttachAlertPhotoLayout3.M0 = z4;
            chatAttachAlertPhotoLayout3.O0 = z5;
            g92Var = chatAttachAlertPhotoLayout3.h0;
            if (g92Var != null) {
                g92Var.setAlpha(z6 ? 1.0f : 0.2f);
                chatAttachAlertPhotoLayout3.h0.setEnabled(chatAttachAlertPhotoLayout3.K0);
            }
            chatAttachAlertPhotoLayout3.r1 = v35.a().d;
            chatAttachAlertPhotoLayout3.s1 = null;
            cn.r(chatAttachAlertPhotoLayout3.t1);
            if (!((y42Var.n1 instanceof wx1) && y42Var.g0() == null) && y42Var.c2 == 0) {
                r35 r35Var = chatAttachAlertPhotoLayout3.r1;
                chatAttachAlertPhotoLayout3.p1 = r35Var != null ? r35Var.e : null;
                if (chatAttachAlertPhotoLayout3.K0) {
                    aa4Var.setText(uo6.M0(2131747749, null));
                    aa4Var.a(0, 0, 0);
                } else {
                    TLRPC.Chat g0 = y42Var.g0();
                    aa4Var.a(R.raw.media_forbidden, v28.f2, v28.f2);
                    if (fh2.P(7, g0)) {
                        aa4Var.setText(uo6.M0(2131749202, null));
                    } else if (cn.F1(g0.banned_rights)) {
                        aa4Var.setText(uo6.a0("AttachMediaRestrictedForever", null, 2131753908, new Object[0]));
                    } else {
                        aa4Var.setText(uo6.a0("AttachMediaRestricted", null, 2131753909, uo6.v(g0.banned_rights.until_date)));
                    }
                }
            } else {
                r35 r35Var2 = chatAttachAlertPhotoLayout3.r1;
                chatAttachAlertPhotoLayout3.p1 = r35Var2 == null ? null : chatAttachAlertPhotoLayout3.P0() ? r35Var2.e : r35Var2.f;
            }
            chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
            chatAttachAlertPhotoLayout3.p0();
            if (!PhotoViewer.r0().W0()) {
                ((SparseArray) ChatAttachAlertPhotoLayout.Y1.b).clear();
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.setText(uo6.M0(2131752162, null));
            chatAttachAlertPhotoLayout3.d.E(true);
            p25Var = chatAttachAlertPhotoLayout3.p1;
            chatAttachAlertPhotoLayout3.o1 = p25Var;
            if (p25Var == null || chatAttachAlertPhotoLayout3.r1 != null) {
                chatAttachAlertPhotoLayout3.v1 = false;
                if (aa4Var != null) {
                    aa4Var.c();
                }
            }
            chatAttachAlertPhotoLayout3.U0();
            v32Var.m(true);
            this.b2.m(true);
            this.D2 = false;
            u(false, false);
            if (!this.S0 || this.T0) {
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                if (this.x1 == null) {
                    f82 f82Var = new f82(this, getContext(), this.a, (this.L0 || this.T0 || this.Y2) ? false : true);
                    this.x1 = f82Var;
                    this.I1[5] = f82Var;
                    d82 d82Var = this.y4;
                    if (d82Var != null) {
                        f82Var.setDelegate(d82Var);
                    } else {
                        f82Var.setDelegate(new b32(this, (byte) 12));
                    }
                }
                this.i2 = 5L;
                m42Var = this.x1;
            } else if (this.R0) {
                L0(false);
                m42Var = this.y1;
                this.i2 = 4L;
                chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            } else {
                qh7 qh7Var = this.O2;
                if (qh7Var != null) {
                    int i4 = this.N2;
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    if (i4 == -1) {
                        this.e2 = true;
                        if (qh7Var.U3()) {
                            J0(false);
                            m42Var = this.u1;
                            this.i2 = 3L;
                        } else if (this.O2.g3()) {
                            L0(false);
                            m42Var = this.y1;
                            this.i2 = 4L;
                        } else {
                            this.i2 = 1L;
                        }
                    } else {
                        if (i4 == 2) {
                            J0(false);
                            m42Var = this.u1;
                            this.i2 = 3L;
                        } else if (i4 == 1) {
                            L0(false);
                            m42Var = this.y1;
                            this.i2 = 4L;
                        } else {
                            this.i2 = 1L;
                            m42Var = chatAttachAlertPhotoLayout;
                        }
                        this.e2 = false;
                    }
                } else {
                    chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
                    this.e2 = this.c2 == 0 && !this.f2;
                    this.i2 = 1L;
                }
                m42Var = chatAttachAlertPhotoLayout;
            }
            s32Var.setVisibility(this.e2 ? 0 : 8);
            if (this.K1 == m42Var || this.v4) {
                R();
                m42Var2 = this.K1;
                if (m42Var2 != m42Var) {
                    this.d.removeView(m42Var2);
                    this.K1.D();
                    this.K1.setVisibility(8);
                    this.K1.C();
                }
                this.v4 = false;
                this.K1 = m42Var;
                this.M = true;
                if (m42Var.getParent() == null) {
                    O0(this.K1);
                    this.d.addView(this.K1, 0, eff.c(-1.0f, -1));
                }
                m42Var.setAlpha(1.0f);
                m42Var.setVisibility(0);
                m42Var.T(null);
                m42Var.U();
                p1(m42Var);
                z2 = m42Var.r() != 0;
                if (s72Var.g != z2) {
                    s72Var.g = z2;
                    s72Var.a();
                }
                E(false);
                T0(this.k1, false);
                E(true);
            }
            this.C3 = j1(this.K1);
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.K1 != chatAttachAlertPhotoLayout2) {
                chatAttachAlertPhotoLayout2.setCheckCameraWhenShown(true);
            }
            m1(0);
            this.H2.f();
            i0().setText("");
            this.G2.g1(0, 1000000);
        }
        user = null;
        chat = null;
        z = eVar instanceof wx1;
        if (z) {
            if (chat != null) {
            }
            if (this.K0) {
            }
            if (this.Y2) {
            }
            v32 v32Var2 = this.Q1;
            if (z) {
            }
            v32Var2.setVisibility(this.a1 ? 0 : 4);
            boolean z32 = this.T2;
            boolean z42 = this.S2;
            boolean z52 = this.R2;
            y42Var = chatAttachAlertPhotoLayout3.d;
            aa4Var = chatAttachAlertPhotoLayout3.W;
            if (z32) {
            }
            chatAttachAlertPhotoLayout3.K0 = z6;
            chatAttachAlertPhotoLayout3.L0 = z32;
            chatAttachAlertPhotoLayout3.M0 = z42;
            chatAttachAlertPhotoLayout3.O0 = z52;
            g92Var = chatAttachAlertPhotoLayout3.h0;
            if (g92Var != null) {
            }
            chatAttachAlertPhotoLayout3.r1 = v35.a().d;
            chatAttachAlertPhotoLayout3.s1 = null;
            cn.r(chatAttachAlertPhotoLayout3.t1);
            if (y42Var.n1 instanceof wx1) {
            }
            r35 r35Var3 = chatAttachAlertPhotoLayout3.r1;
            chatAttachAlertPhotoLayout3.p1 = r35Var3 != null ? r35Var3.e : null;
            if (chatAttachAlertPhotoLayout3.K0) {
            }
            chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
            chatAttachAlertPhotoLayout3.p0();
            if (!PhotoViewer.r0().W0()) {
            }
            chatAttachAlertPhotoLayout3.a1(false);
            chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
            chatAttachAlertPhotoLayout3.R.setText(uo6.M0(2131752162, null));
            chatAttachAlertPhotoLayout3.d.E(true);
            p25Var = chatAttachAlertPhotoLayout3.p1;
            chatAttachAlertPhotoLayout3.o1 = p25Var;
            if (p25Var == null) {
            }
            chatAttachAlertPhotoLayout3.v1 = false;
            if (aa4Var != null) {
            }
            chatAttachAlertPhotoLayout3.U0();
            v32Var2.m(true);
            this.b2.m(true);
            this.D2 = false;
            u(false, false);
            if (this.S0) {
            }
            chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
            if (this.x1 == null) {
            }
            this.i2 = 5L;
            m42Var = this.x1;
            s32Var.setVisibility(this.e2 ? 0 : 8);
            if (this.K1 == m42Var) {
            }
            R();
            m42Var2 = this.K1;
            if (m42Var2 != m42Var) {
            }
            this.v4 = false;
            this.K1 = m42Var;
            this.M = true;
            if (m42Var.getParent() == null) {
            }
            m42Var.setAlpha(1.0f);
            m42Var.setVisibility(0);
            m42Var.T(null);
            m42Var.U();
            p1(m42Var);
            if (m42Var.r() != 0) {
            }
            if (s72Var.g != z2) {
            }
            E(false);
            T0(this.k1, false);
            E(true);
            this.C3 = j1(this.K1);
            chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
            if (this.K1 != chatAttachAlertPhotoLayout2) {
            }
            m1(0);
            this.H2.f();
            i0().setText("");
            this.G2.g1(0, 1000000);
        }
        if (chat != null) {
        }
        if (this.K0) {
        }
        if (this.Y2) {
        }
        v32 v32Var22 = this.Q1;
        if (z) {
        }
        v32Var22.setVisibility(this.a1 ? 0 : 4);
        boolean z322 = this.T2;
        boolean z422 = this.S2;
        boolean z522 = this.R2;
        y42Var = chatAttachAlertPhotoLayout3.d;
        aa4Var = chatAttachAlertPhotoLayout3.W;
        if (z322) {
        }
        chatAttachAlertPhotoLayout3.K0 = z6;
        chatAttachAlertPhotoLayout3.L0 = z322;
        chatAttachAlertPhotoLayout3.M0 = z422;
        chatAttachAlertPhotoLayout3.O0 = z522;
        g92Var = chatAttachAlertPhotoLayout3.h0;
        if (g92Var != null) {
        }
        chatAttachAlertPhotoLayout3.r1 = v35.a().d;
        chatAttachAlertPhotoLayout3.s1 = null;
        cn.r(chatAttachAlertPhotoLayout3.t1);
        if (y42Var.n1 instanceof wx1) {
        }
        r35 r35Var32 = chatAttachAlertPhotoLayout3.r1;
        chatAttachAlertPhotoLayout3.p1 = r35Var32 != null ? r35Var32.e : null;
        if (chatAttachAlertPhotoLayout3.K0) {
        }
        chatAttachAlertPhotoLayout3.k1 = chatAttachAlertPhotoLayout3.B0();
        chatAttachAlertPhotoLayout3.p0();
        if (!PhotoViewer.r0().W0()) {
        }
        chatAttachAlertPhotoLayout3.a1(false);
        chatAttachAlertPhotoLayout3.O.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.U.g1(0, 1000000);
        chatAttachAlertPhotoLayout3.R.setText(uo6.M0(2131752162, null));
        chatAttachAlertPhotoLayout3.d.E(true);
        p25Var = chatAttachAlertPhotoLayout3.p1;
        chatAttachAlertPhotoLayout3.o1 = p25Var;
        if (p25Var == null) {
        }
        chatAttachAlertPhotoLayout3.v1 = false;
        if (aa4Var != null) {
        }
        chatAttachAlertPhotoLayout3.U0();
        v32Var22.m(true);
        this.b2.m(true);
        this.D2 = false;
        u(false, false);
        if (this.S0) {
        }
        chatAttachAlertPhotoLayout = chatAttachAlertPhotoLayout3;
        if (this.x1 == null) {
        }
        this.i2 = 5L;
        m42Var = this.x1;
        s32Var.setVisibility(this.e2 ? 0 : 8);
        if (this.K1 == m42Var) {
        }
        R();
        m42Var2 = this.K1;
        if (m42Var2 != m42Var) {
        }
        this.v4 = false;
        this.K1 = m42Var;
        this.M = true;
        if (m42Var.getParent() == null) {
        }
        m42Var.setAlpha(1.0f);
        m42Var.setVisibility(0);
        m42Var.T(null);
        m42Var.U();
        p1(m42Var);
        if (m42Var.r() != 0) {
        }
        if (s72Var.g != z2) {
        }
        E(false);
        T0(this.k1, false);
        E(true);
        this.C3 = j1(this.K1);
        chatAttachAlertPhotoLayout2 = chatAttachAlertPhotoLayout;
        if (this.K1 != chatAttachAlertPhotoLayout2) {
        }
        m1(0);
        this.H2.f();
        i0().setText("");
        this.G2.g1(0, 1000000);
    }

    public final void v1() {
        v3b v3bVar = this.k2;
        if (v3bVar == null) {
            return;
        }
        boolean z = this.k3;
        int i = z ? d7c.Qg : d7c.d5;
        z6c z6cVar = this.a;
        int u0 = d7c.u0(i, z6cVar);
        v3bVar.setTitleColor(u0);
        v3bVar.d0(u0, false);
        v3bVar.c0(d7c.u0(z ? d7c.Rg : d7c.C5, z6cVar), false);
        v3bVar.updateColors();
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            Q();
            return;
        }
        if (i == 3) {
            P();
            return;
        }
        if (i == 4) {
            P();
            return;
        }
        if (i == 5) {
            P();
            a42 a42Var = this.U1;
            if (a42Var != null) {
                a42Var.setEphemeralFactor(f);
                a42Var.setSameWidthFactor(f);
                return;
            }
            return;
        }
        if (i == 6) {
            this.j4 = f;
            s72 s72Var = this.l2;
            if (s72Var != null && s72Var.e != f) {
                s72Var.e = f;
                s72Var.a();
            }
            h42 h42Var = this.d;
            if (h42Var != null) {
                h42Var.invalidate();
            }
        }
    }

    public final boolean w0() {
        if (!this.k1) {
            return false;
        }
        m42 m42Var = this.K1;
        return m42Var == this.s1 || m42Var == this.z1;
    }

    public final void w1() {
        u1();
        this.B2.invalidate();
        this.a2.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.l0();
        }
        l1();
        Q();
    }

    public final boolean x0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        return i > cn.M(20.0f);
    }

    public final boolean y0(View view) {
        m42 m42Var = this.K1;
        return q0() > this.W.e && this.L1 == null && I(m42Var) && m42Var.getKeyboardList() == view;
    }

    public y42(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
