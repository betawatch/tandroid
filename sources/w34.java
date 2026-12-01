// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class w34 extends FrameLayout implements xsb, y94, kr7, es5 {
    public static final /* synthetic */ int U2 = 0;
    public final r34 A0;
    public final LongSparseArray A1;
    public int A2;
    public final s04 B0;
    public int B1;
    public ArrayList B2;
    public final j14 C0;
    public final ky3 C1;
    public int C2;
    public final k14 D0;
    public final int D1;
    public long D2;
    public final ImageView E;
    public final e14 E0;
    public final int[] E1;
    public final qm0 E2;
    public final ImageView F;
    public final f14 F0;
    public int F1;
    public ArrayList F2;
    public AnimatorSet G;
    public u34 G0;
    public int G1;
    public Drawable G2;
    public AnimatorSet H;
    public final i14 H0;
    public int H1;
    public int H2;
    public float I;
    public final ar4 I0;
    public int I1;
    public int I2;
    public final b24 J;
    public boolean J0;
    public int J1;
    public int J2;
    public final w14 K;
    public boolean K0;
    public TLRPC.ChatFull K1;
    public int K2;
    public final rt L;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final yq4 M;
    public final q24 M0;
    public int M1;
    public sda M2;
    public final rt N;
    public AnimatorSet N0;
    public final xr9 N1;
    public sda N2;
    public final yq4 O;
    public final wb O0;
    public boolean O1;
    public boolean O2;
    public final View P;
    public d24 P0;
    public int P1;
    public AnimatorSet P2;
    public final j24 Q;
    public boolean Q0;
    public boolean Q1;
    public u04 Q2;
    public final x14 R;
    public final int[] R0;
    public boolean R1;
    public final o04 R2;
    public final g24 S;
    public final ObjectAnimator[] S0;
    public f34 S1;
    public boolean S2;
    public final w24 T;
    public boolean T0;
    public float T1;
    public boolean T2;
    public u34 U;
    public p14 U0;
    public float U1;
    public final ar4 V;
    public boolean V0;
    public float V1;
    public final w04 W;
    public boolean W0;
    public float W1;
    public String[] X0;
    public float X1;
    public final Drawable[] Y0;
    public boolean Y1;
    public final Drawable[] Z0;
    public final e Z1;
    public final qm0 a;
    public AnimatorSet a0;
    public final Drawable[] a1;
    public final atb a2;
    public final qm0 b;
    public final kz6 b0;
    public final String[] b1;
    public final tsb b2;
    public int c;
    public final kz6 c0;
    public final int c1;
    public final tsb c2;
    public final ArrayList d;
    public boolean d0;
    public final int d1;
    public final boolean d2;
    public final ArrayList e;
    public final boolean e0;
    public final ArrayList e1;
    public LongSparseArray e2;
    public boolean f;
    public boolean f0;
    public int f1;
    public PorterDuffColorFilter f2;
    public boolean g0;
    public int g1;
    public final lv3 g2;
    public final l14 h;
    public final y04 h0;
    public boolean h1;
    public final s14 h2;
    public final z04 i0;
    public TLRPC.TL_messages_stickerSet i1;
    public boolean i2;
    public final c34 j0;
    public ArrayList j1;
    public final boolean j2;
    public final b34 k0;
    public ArrayList k1;
    public final as3 k2;
    public final e34 l0;
    public ArrayList l1;
    public final xr0 l2;
    public final HashMap m0;
    public ArrayList m1;
    public final d25 m2;
    public final FrameLayout n;
    public final s04 n0;
    public final ArrayList n1;
    public final j15 n2;
    public final b34 o0;
    public final ArrayList o1;
    public boolean o2;
    public final b14 p0;
    public final ArrayList p1;
    public boolean p2;
    public final e24 q0;
    public final ArrayList q1;
    public int q2;
    public final FrameLayout r;
    public boolean r0;
    public final ArrayList r1;
    public float r2;
    public final FrameLayout s;
    public int s0;
    public final HashMap s1;
    public View s2;
    public int t0;
    public final Paint t1;
    public int t2;
    public int u0;
    public x24 u1;
    public int u2;
    public boolean v0;
    public long v1;
    public long v2;
    public final View w;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final gz7 x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public final m14 y;
    public final c14 y0;
    public final TLRPC.StickerSetCovered[] y1;
    public final Rect y2;
    public final o34 z0;
    public final LongSparseArray z1;
    public final GradientDrawable z2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v75, types: [ib9, s04] */
    /* JADX WARN: Type inference failed for: r6v120, types: [ib9, s04] */
    public w34(e eVar, boolean z, boolean z2, boolean z3, Context context, boolean z4, TLRPC.ChatFull chatFull, ViewGroup viewGroup, boolean z5, final atb atbVar, boolean z6, boolean z7) {
        super(context);
        int y;
        int y2;
        int y3;
        int y4;
        int y5;
        int y6;
        int y7;
        int y8;
        int y9;
        int y10;
        int y11;
        int y12;
        int y13;
        int y14;
        int y15;
        int y16;
        int y17;
        int y18;
        o04 o04Var;
        boolean z8;
        int i;
        w14 w14Var;
        boolean z9;
        Context context2;
        final atb atbVar2;
        d25 d25Var;
        ArrayList arrayList;
        j15 j15Var;
        g24 g24Var;
        int i2;
        int i3;
        boolean z10;
        g24 g24Var2;
        boolean z11;
        boolean z12;
        wl0 wl0Var;
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 320L, false);
        this.b = new qm0(1, this, q53Var, 320L, false);
        this.c = 2;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new ArrayList();
        this.d0 = true;
        this.l0 = new e34(this);
        this.m0 = new HashMap();
        this.r0 = true;
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        this.v0 = true;
        this.x0 = true;
        this.J0 = true;
        this.R0 = new int[3];
        this.S0 = new ObjectAnimator[3];
        int i4 = dgc.t0;
        this.d1 = i4;
        this.e1 = new ArrayList();
        this.j1 = new ArrayList();
        this.k1 = new ArrayList();
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new ArrayList();
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        this.r1 = new ArrayList();
        this.s1 = new HashMap();
        this.y1 = new TLRPC.StickerSetCovered[10];
        this.z1 = new LongSparseArray();
        this.A1 = new LongSparseArray();
        this.E1 = new int[2];
        this.G1 = -2;
        this.H1 = -2;
        this.I1 = -2;
        this.J1 = -2;
        this.M1 = -1;
        this.g2 = new lv3(this, (byte) 2);
        this.h2 = new s14(this);
        this.i2 = true;
        j15 j15Var2 = new j15();
        this.n2 = j15Var2;
        this.r2 = -1.0f;
        this.t2 = -1;
        this.u2 = -1;
        this.v2 = -1L;
        this.w2 = false;
        this.x2 = true;
        this.y2 = new Rect();
        this.z2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.E2 = new qm0(0, new p04(this, (byte) 3), q53Var, 380L, true);
        this.R2 = new o04(this, (byte) 1);
        this.S2 = false;
        this.v0 = z5;
        this.Z1 = eVar;
        this.d2 = z;
        this.a2 = atbVar;
        this.j2 = z7;
        d25 d25Var2 = new d25();
        this.m2 = d25Var2;
        d25Var2.a(y(etb.d6));
        if (z6) {
            s(true);
        }
        yn2.o(y(etb.Nl), 30);
        int M = gl.M(50.0f);
        this.c1 = M;
        this.e0 = z4;
        if (z7) {
            y = t(0.4f);
            y2 = t(0.8f);
        } else {
            y = y(etb.Jf);
            y2 = y(etb.Gf);
        }
        tsb V = etb.V(context, R.drawable.smiles_tab_smiles, y, y2);
        if (z7) {
            y3 = t(0.4f);
            y4 = t(0.8f);
        } else {
            y3 = y(etb.Jf);
            y4 = y(etb.Gf);
        }
        tsb V2 = etb.V(context, R.drawable.smiles_tab_gif, y3, y4);
        if (z7) {
            y5 = t(0.4f);
            y6 = t(0.8f);
        } else {
            y5 = y(etb.Jf);
            y6 = y(etb.Gf);
        }
        this.Y0 = new Drawable[]{V, V2, etb.V(context, R.drawable.smiles_tab_stickers, y5, y6)};
        if (z7) {
            y7 = t(0.4f);
            y8 = t(0.8f);
        } else {
            y7 = y(etb.Ef);
            y8 = y(etb.Gf);
        }
        tsb V3 = etb.V(context, R.drawable.msg_emoji_recent, y7, y8);
        if (z7) {
            y9 = t(0.4f);
            y10 = t(0.8f);
        } else {
            y9 = y(etb.Ef);
            y10 = y(etb.Gf);
        }
        tsb V4 = etb.V(context, R.drawable.emoji_tabs_faves, y9, y10);
        if (z7) {
            y11 = t(0.4f);
            y12 = t(0.8f);
        } else {
            y11 = y(etb.Ef);
            y12 = y(etb.Gf);
        }
        tsb V5 = etb.V(context, R.drawable.emoji_tabs_new3, y11, y12);
        if (z7) {
            y13 = t(0.4f);
            y14 = t(0.8f);
        } else {
            y13 = y(etb.Ef);
            y14 = y(etb.Gf);
        }
        tsb V6 = etb.V(context, R.drawable.emoji_tabs_new1, y13, y14);
        this.b2 = V6;
        int i5 = etb.If;
        tsb V7 = etb.V(context, R.drawable.emoji_tabs_new2, y(i5), y(i5));
        this.c2 = V7;
        this.Z0 = new Drawable[]{V3, V4, V5, new LayerDrawable(new Drawable[]{V6, V7})};
        if (z7) {
            y15 = t(0.4f);
            y16 = t(0.8f);
        } else {
            y15 = y(etb.Ef);
            y16 = y(etb.Gf);
        }
        tsb V8 = etb.V(context, R.drawable.msg_emoji_recent, y15, y16);
        if (z7) {
            y17 = t(0.4f);
            y18 = t(0.8f);
        } else {
            y17 = y(etb.Ef);
            y18 = y(etb.Gf);
        }
        this.a1 = new Drawable[]{V8, etb.V(context, R.drawable.stickers_gifs_trending, y17, y18)};
        this.b1 = new String[]{ue6.M0(2131751152, null), ue6.M0(2131751151, null), ue6.M0(2131751150, null), ue6.M0(2131751149, null), ue6.M0(2131751148, null), ue6.M0(2131751147, null), ue6.M0(2131751146, null), ue6.M0(2131751145, null)};
        this.K1 = chatFull;
        Paint paint = new Paint(1);
        this.t1 = paint;
        paint.setColor(y(etb.Sf));
        float M2 = gl.M(6.0f);
        xi xiVar = fnc.a;
        this.N1 = new xr9(M2);
        w14 w14Var2 = new w14(this, context);
        this.K = w14Var2;
        s34 s34Var = new s34();
        s34Var.a = (byte) 0;
        s34Var.b = w14Var2;
        arrayList2.add(s34Var);
        if (z) {
            nv6.d0(i4).D(5);
            nv6.d0(i4).y();
            this.f2 = new PorterDuffColorFilter(y(etb.Fi), PorterDuff.Mode.SRC_IN);
        }
        j24 j24Var = new j24(this, context);
        this.Q = j24Var;
        j15Var2.b(j24Var);
        fd3 fd3Var = new fd3();
        fd3Var.c = (short) 220;
        fd3Var.e = (short) 220;
        fd3Var.f = (short) 160;
        fd3Var.g = (short) 160;
        fd3Var.i = q53.g;
        j24Var.setItemAnimator(fd3Var);
        final byte b = 0;
        j24Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: q04
            public final /* synthetic */ w34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                byte b2 = b;
                w34 w34Var = this.b;
                switch (b2) {
                    case 0:
                        vx2 e = vx2.e();
                        j24 j24Var2 = w34Var.Q;
                        w34Var.getMeasuredHeight();
                        return e.i(motionEvent, j24Var2, null, w34Var.h2, atbVar);
                    case 1:
                        return vx2.e().i(motionEvent, w34Var.i0, w34Var.n0, w34Var.h2, atbVar);
                    default:
                        vx2 e2 = vx2.e();
                        e14 e14Var = w34Var.E0;
                        w34Var.getMeasuredHeight();
                        return e2.i(motionEvent, e14Var, w34Var.B0, w34Var.h2, atbVar);
                }
            }
        });
        j24Var.setOnItemLongClickListener(new p04(this, (byte) 1));
        j24Var.setInstantClick(true);
        x14 x14Var = new x14(this);
        this.R = x14Var;
        j24Var.setLayoutManager(x14Var);
        j24Var.setTopGlowOffset(gl.M(38.0f));
        j24Var.setBottomGlowOffset(gl.M(36.0f));
        j24Var.setPadding(gl.M(5.0f), gl.M(36.0f), gl.M(5.0f), gl.M(44.0f));
        int i6 = etb.zf;
        cub.l(j24Var, 21, i6, atbVar);
        j24Var.setItemSelectorColorProvider(new dt3((byte) 8));
        j24Var.setClipToPadding(false);
        x14Var.O = new y14(this);
        g24 g24Var3 = new g24(this);
        this.S = g24Var3;
        j24Var.setAdapter(g24Var3);
        j24Var.i(new jr(this, (byte) 5));
        this.T = new w24(this, context);
        w14Var2.addView(j24Var, vxe.c(-1.0f, -1));
        kz6 kz6Var = new kz6(j24Var, x14Var);
        this.c0 = kz6Var;
        kz6Var.r = new z14(this);
        j24Var.setOnScrollListener(new a24(this));
        if (eVar != null) {
            o04Var = new o04(this, (byte) 2);
            i = -1;
            w14Var = w14Var2;
            z9 = z7;
            context2 = context;
            atbVar2 = atbVar;
            d25Var = d25Var2;
            arrayList = arrayList2;
            j15Var = j15Var2;
            g24Var = g24Var3;
            i2 = i5;
            i3 = 5;
            z8 = z;
        } else {
            o04Var = null;
            z8 = z;
            i = -1;
            w14Var = w14Var2;
            z9 = z7;
            context2 = context;
            atbVar2 = atbVar;
            d25Var = d25Var2;
            arrayList = arrayList2;
            j15Var = j15Var2;
            g24Var = g24Var3;
            i2 = i5;
            i3 = 5;
        }
        b24 b24Var = new b24(this, context2, atbVar2, z8, o04Var, z9);
        this.J = b24Var;
        if (z4) {
            w04 w04Var = new w04(this, context2);
            this.W = w04Var;
            w14Var.addView(w04Var, new FrameLayout.LayoutParams(i, gl.f1() + M));
            w04Var.d.setOnFocusChangeListener(new x04(this));
            ar4 ar4Var = new ar4(context2, atbVar2);
            this.V = ar4Var;
            ar4Var.setVisibility(8);
            final byte b2 = 0;
            ar4Var.setOnBackClickListener(new View.OnClickListener(this) { // from class: r04
                public final /* synthetic */ w34 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    w34 w34Var = this.b;
                    switch (b3) {
                        case 0:
                            w24 w24Var = w34Var.T;
                            r24 r24Var = w24Var.c;
                            int childCount = r24Var.getChildCount();
                            for (int i7 = 0; i7 < childCount; i7++) {
                                ((zq4) r24Var.getChildAt(i7)).a(false, true);
                            }
                            w24Var.d = 0L;
                            w24Var.G.b.a(false, true);
                            w24Var.f();
                            break;
                        case 1:
                            r34 r34Var = w34Var.A0;
                            r24 r24Var2 = r34Var.c;
                            int childCount2 = r24Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((zq4) r24Var2.getChildAt(i8)).a(false, true);
                            }
                            r34Var.d = 0L;
                            r34Var.R.a.a(false, true);
                            r34Var.f();
                            break;
                        case 2:
                            x24 x24Var = w34Var.u1;
                            if (x24Var != null) {
                                x24Var.v();
                                break;
                            }
                            break;
                        default:
                            int currentItem = w34Var.h.getCurrentItem();
                            k34 k34Var = currentItem == 0 ? w34Var.W : currentItem == 1 ? w34Var.p0 : w34Var.H0;
                            if (k34Var != null) {
                                i34 i34Var = k34Var.d;
                                i34Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                i34Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                i34Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
            w14Var.addView(ar4Var, new FrameLayout.LayoutParams(i, M));
        }
        if (Color.alpha(y(i6)) >= 255) {
            cub.h(i6, atbVar2, b24Var);
        }
        g24Var.G(true);
        b24Var.p(getEmojipacks());
        w14Var.addView(b24Var, vxe.c(36.0f, i));
        View view = new View(context2);
        this.P = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        int i7 = etb.Cf;
        cub.h(i7, atbVar2, view);
        g24 g24Var4 = g24Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, gl.f1(), 51);
        layoutParams.topMargin = gl.M(36.0f);
        w14Var.addView(view, layoutParams);
        yq4 yq4Var = new yq4(context2, atbVar2);
        this.M = yq4Var;
        rt rtVar = new rt(context2, atbVar2, (byte) 15);
        this.L = rtVar;
        rtVar.setVisibility(8);
        rtVar.addView(yq4Var, vxe.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
        w14Var.addView(rtVar, vxe.e(i, -2, 80));
        if (z2) {
            qz9 qz9Var = qz9.b;
            if (z3) {
                y04 y04Var = new y04(this, context2);
                this.h0 = y04Var;
                s34 s34Var2 = new s34();
                s34Var2.a = (byte) 1;
                s34Var2.b = y04Var;
                arrayList.add(s34Var2);
                z04 z04Var = new z04(this, context2);
                this.i0 = z04Var;
                j15Var.b(z04Var);
                z04Var.setClipToPadding(false);
                c34 c34Var = new c34(this);
                this.j0 = c34Var;
                z04Var.setLayoutManager(c34Var);
                z04Var.i(new a14(this));
                z04Var.setPadding(0, M, 0, gl.M(44.0f) + this.q2);
                ((cra) z04Var.getItemAnimator()).m = false;
                b34 b34Var = new b34(this, context2, true, ConnectionsManager.DEFAULT_DATACENTER_ID);
                this.o0 = b34Var;
                z04Var.setAdapter(b34Var);
                this.k0 = new b34(this, context2, false, 0);
                z04Var.setOnScrollListener(new v34(this, 2));
                final byte b3 = 1;
                z04Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: q04
                    public final /* synthetic */ w34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        byte b22 = b3;
                        w34 w34Var = this.b;
                        switch (b22) {
                            case 0:
                                vx2 e = vx2.e();
                                j24 j24Var2 = w34Var.Q;
                                w34Var.getMeasuredHeight();
                                return e.i(motionEvent, j24Var2, null, w34Var.h2, atbVar2);
                            case 1:
                                return vx2.e().i(motionEvent, w34Var.i0, w34Var.n0, w34Var.h2, atbVar2);
                            default:
                                vx2 e2 = vx2.e();
                                e14 e14Var = w34Var.E0;
                                w34Var.getMeasuredHeight();
                                return e2.i(motionEvent, e14Var, w34Var.B0, w34Var.h2, atbVar2);
                        }
                    }
                });
                final byte b4 = 0;
                ?? r6 = new ib9(this) { // from class: s04
                    public final /* synthetic */ w34 b;

                    {
                        this.b = this;
                    }

                    @Override // ib9
                    public final void c(int i8, View view2) {
                        byte b5 = b4;
                        w34 w34Var = this.b;
                        switch (b5) {
                            case 0:
                                z04 z04Var2 = w34Var.i0;
                                b34 b34Var2 = w34Var.k0;
                                b34 b34Var3 = w34Var.o0;
                                if (w34Var.u1 != null) {
                                    b34Var3.getClass();
                                    ArrayList arrayList3 = b34Var3.y;
                                    if (z04Var2.getAdapter() != b34Var3) {
                                        if (z04Var2.getAdapter() == b34Var2 && i8 >= 0 && i8 < b34Var2.y.size()) {
                                            w34Var.u1.u(view2, b34Var2.y.get(i8), b34Var2.x, b34Var2.n, true, 0, 0);
                                            w34Var.X();
                                            break;
                                        }
                                    } else if (i8 >= 0) {
                                        int i9 = b34Var3.I;
                                        if (i8 >= i9) {
                                            int i10 = i9 > 0 ? (i8 - i9) - 1 : i8;
                                            if (i10 >= 0 && i10 < arrayList3.size()) {
                                                w34Var.u1.u(view2, arrayList3.get(i10), null, b34Var3.n, true, 0, 0);
                                                break;
                                            }
                                        } else {
                                            w34Var.u1.u(view2, w34Var.j1.get(i8), null, "gif", true, 0, 0);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                cc9 adapter = w34Var.E0.getAdapter();
                                r34 r34Var = w34Var.A0;
                                String str = adapter == r34Var ? r34Var.O : null;
                                if (view2 instanceof y7b) {
                                    y7b y7bVar = (y7b) view2;
                                    if (y7bVar.getSticker() != null && z77.W3(y7bVar.getSticker()) && !dgc.h(k5.a(w34Var.d1).a).p()) {
                                        vx2.e().n(y7bVar);
                                        break;
                                    } else {
                                        vx2.e().k();
                                        if (!y7bVar.r) {
                                            y7bVar.r = true;
                                            y7bVar.n = 0.5f;
                                            y7bVar.y = 0L;
                                            x7b x7bVar = y7bVar.a;
                                            x7bVar.setAlpha(0.5f * y7bVar.I);
                                            x7bVar.invalidate();
                                            y7bVar.s = System.currentTimeMillis();
                                            y7bVar.invalidate();
                                            w34Var.u1.x(y7bVar, y7bVar.getSticker(), str, y7bVar.getParentObject(), y7bVar.getSendAnimationData(), true, 0);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                };
                this.n0 = r6;
                z04Var.setOnItemClickListener((ib9) r6);
                y04Var.addView(z04Var, vxe.c(-1.0f, -1));
                b14 b14Var = new b14(this, context2);
                this.p0 = b14Var;
                y04Var.addView(b14Var, new FrameLayout.LayoutParams(-1, gl.f1() + M));
                e24 e24Var = new e24(this, context2, atbVar2);
                this.q0 = e24Var;
                e24Var.setType(qz9Var);
                e24Var.setUnderlineHeight(gl.f1());
                e24Var.setIndicatorColor(y(i2));
                e24Var.setUnderlineColor(y(i7));
                cub.h(i6, atbVar2, e24Var);
                W();
                e24Var.setDelegate(new p04(this, (byte) 2));
                b34Var.F("", "", true, true, true);
            }
            c14 c14Var = new c14(this, context2, z5);
            this.y0 = c14Var;
            nv6.d0(i4).D(0);
            nv6.d0(i4).z();
            e14 e14Var = new e14(this, context2);
            this.E0 = e14Var;
            j15Var.b(e14Var);
            f14 f14Var = new f14(this);
            this.F0 = f14Var;
            e14Var.setLayoutManager(f14Var);
            f14Var.O = new g14(this);
            e14Var.setPadding(0, gl.M(36.0f), 0, gl.M(44.0f));
            e14Var.setClipToPadding(false);
            s34 s34Var3 = new s34();
            final byte b5 = 2;
            s34Var3.a = (byte) 2;
            s34Var3.b = c14Var;
            arrayList.add(s34Var3);
            this.A0 = new r34(this, context2);
            o34 o34Var = new o34(this, context2);
            this.z0 = o34Var;
            e14Var.setAdapter(o34Var);
            e14Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: q04
                public final /* synthetic */ w34 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    byte b22 = b5;
                    w34 w34Var = this.b;
                    switch (b22) {
                        case 0:
                            vx2 e = vx2.e();
                            j24 j24Var2 = w34Var.Q;
                            w34Var.getMeasuredHeight();
                            return e.i(motionEvent, j24Var2, null, w34Var.h2, atbVar2);
                        case 1:
                            return vx2.e().i(motionEvent, w34Var.i0, w34Var.n0, w34Var.h2, atbVar2);
                        default:
                            vx2 e2 = vx2.e();
                            e14 e14Var2 = w34Var.E0;
                            w34Var.getMeasuredHeight();
                            return e2.i(motionEvent, e14Var2, w34Var.B0, w34Var.h2, atbVar2);
                    }
                }
            });
            final byte b6 = 1;
            ?? r4 = new ib9(this) { // from class: s04
                public final /* synthetic */ w34 b;

                {
                    this.b = this;
                }

                @Override // ib9
                public final void c(int i8, View view2) {
                    byte b52 = b6;
                    w34 w34Var = this.b;
                    switch (b52) {
                        case 0:
                            z04 z04Var2 = w34Var.i0;
                            b34 b34Var2 = w34Var.k0;
                            b34 b34Var3 = w34Var.o0;
                            if (w34Var.u1 != null) {
                                b34Var3.getClass();
                                ArrayList arrayList3 = b34Var3.y;
                                if (z04Var2.getAdapter() != b34Var3) {
                                    if (z04Var2.getAdapter() == b34Var2 && i8 >= 0 && i8 < b34Var2.y.size()) {
                                        w34Var.u1.u(view2, b34Var2.y.get(i8), b34Var2.x, b34Var2.n, true, 0, 0);
                                        w34Var.X();
                                        break;
                                    }
                                } else if (i8 >= 0) {
                                    int i9 = b34Var3.I;
                                    if (i8 >= i9) {
                                        int i10 = i9 > 0 ? (i8 - i9) - 1 : i8;
                                        if (i10 >= 0 && i10 < arrayList3.size()) {
                                            w34Var.u1.u(view2, arrayList3.get(i10), null, b34Var3.n, true, 0, 0);
                                            break;
                                        }
                                    } else {
                                        w34Var.u1.u(view2, w34Var.j1.get(i8), null, "gif", true, 0, 0);
                                        break;
                                    }
                                }
                            }
                            break;
                        default:
                            cc9 adapter = w34Var.E0.getAdapter();
                            r34 r34Var = w34Var.A0;
                            String str = adapter == r34Var ? r34Var.O : null;
                            if (view2 instanceof y7b) {
                                y7b y7bVar = (y7b) view2;
                                if (y7bVar.getSticker() != null && z77.W3(y7bVar.getSticker()) && !dgc.h(k5.a(w34Var.d1).a).p()) {
                                    vx2.e().n(y7bVar);
                                    break;
                                } else {
                                    vx2.e().k();
                                    if (!y7bVar.r) {
                                        y7bVar.r = true;
                                        y7bVar.n = 0.5f;
                                        y7bVar.y = 0L;
                                        x7b x7bVar = y7bVar.a;
                                        x7bVar.setAlpha(0.5f * y7bVar.I);
                                        x7bVar.invalidate();
                                        y7bVar.s = System.currentTimeMillis();
                                        y7bVar.invalidate();
                                        w34Var.u1.x(y7bVar, y7bVar.getSticker(), str, y7bVar.getParentObject(), y7bVar.getSendAnimationData(), true, 0);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            };
            this.B0 = r4;
            e14Var.setOnItemClickListener((ib9) r4);
            cub.l(e14Var, 21, i6, atbVar2);
            c14Var.addView(e14Var);
            this.b0 = new kz6(e14Var, f14Var);
            i14 i14Var = new i14(this, context2);
            this.H0 = i14Var;
            c14Var.addView(i14Var, new FrameLayout.LayoutParams(-1, gl.f1() + M));
            ar4 ar4Var2 = new ar4(context2, atbVar2);
            this.I0 = ar4Var2;
            ar4Var2.setVisibility(8);
            final byte b7 = 1;
            ar4Var2.setOnBackClickListener(new View.OnClickListener(this) { // from class: r04
                public final /* synthetic */ w34 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b32 = b7;
                    w34 w34Var = this.b;
                    switch (b32) {
                        case 0:
                            w24 w24Var = w34Var.T;
                            r24 r24Var = w24Var.c;
                            int childCount = r24Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((zq4) r24Var.getChildAt(i72)).a(false, true);
                            }
                            w24Var.d = 0L;
                            w24Var.G.b.a(false, true);
                            w24Var.f();
                            break;
                        case 1:
                            r34 r34Var = w34Var.A0;
                            r24 r24Var2 = r34Var.c;
                            int childCount2 = r24Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((zq4) r24Var2.getChildAt(i8)).a(false, true);
                            }
                            r34Var.d = 0L;
                            r34Var.R.a.a(false, true);
                            r34Var.f();
                            break;
                        case 2:
                            x24 x24Var = w34Var.u1;
                            if (x24Var != null) {
                                x24Var.v();
                                break;
                            }
                            break;
                        default:
                            int currentItem = w34Var.h.getCurrentItem();
                            k34 k34Var = currentItem == 0 ? w34Var.W : currentItem == 1 ? w34Var.p0 : w34Var.H0;
                            if (k34Var != null) {
                                i34 i34Var = k34Var.d;
                                i34Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                i34Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                i34Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
            c14Var.addView(ar4Var2, new FrameLayout.LayoutParams(-1, M));
            z10 = z5;
            j14 j14Var = new j14(this, context2, atbVar2, eVar, z10);
            this.C0 = j14Var;
            j14Var.setDragEnabled(true);
            j14Var.setWillNotDraw(false);
            j14Var.setType(qz9Var);
            j14Var.setUnderlineHeight(e14Var.canScrollVertically(-1) ? gl.f1() : 0);
            j14Var.setIndicatorColor(y(i2));
            j14Var.setUnderlineColor(y(i7));
            if (viewGroup == null || !z10) {
                c14Var.addView(j14Var, vxe.e(-1, 36, 51));
            } else {
                k14 k14Var = new k14(this, context2);
                this.D0 = k14Var;
                k14Var.addView(j14Var, vxe.e(-1, 36, 51));
                viewGroup.addView(k14Var, vxe.c(-2.0f, -1));
            }
            Y(true);
            j14Var.setDelegate(new p04(this, (byte) 4));
            e14Var.setOnScrollListener(new v34(this, 0));
            yq4 yq4Var2 = new yq4(context2, atbVar2);
            this.O = yq4Var2;
            rt rtVar2 = new rt(context2, atbVar2, (byte) 15);
            this.N = rtVar2;
            rtVar2.setVisibility(8);
            rtVar2.addView(yq4Var2, vxe.d(-1, 48.0f, 80, 10.0f, 5.0f, 10.0f, 10.0f));
            c14Var.addView(rtVar2, vxe.e(-1, -2, 80));
        } else {
            z10 = z5;
        }
        this.e.clear();
        this.e.addAll(this.d);
        l14 l14Var = new l14(this, context2);
        this.h = l14Var;
        l14Var.b(new b15(j15Var, l14Var));
        l14Var.setOverScrollMode(2);
        q24 q24Var = new q24(this);
        this.M0 = q24Var;
        l14Var.setAdapter(q24Var);
        m14 m14Var = new m14(this, context2);
        this.y = m14Var;
        m14Var.setHapticFeedbackEnabled(true);
        m14Var.setImageResource(R.drawable.smiles_tab_clear);
        int t = z7 ? t(0.6f) : y(etb.Jf);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m14Var.setColorFilter(new PorterDuffColorFilter(t, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        m14Var.setScaleType(scaleType);
        m14Var.setContentDescription(ue6.M0(2131754916, null));
        m14Var.setFocusable(true);
        m14Var.setOnClickListener(new n14());
        g4f.a(m14Var);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.r = frameLayout;
        if (z4) {
            addView(frameLayout, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, (gl.f1() / gl.p) + 40.0f));
        } else {
            addView(frameLayout, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.s = frameLayout2;
        addView(frameLayout2, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n = frameLayout3;
        View view2 = new View(context2);
        this.w = view2;
        frameLayout3.addView(view2, new FrameLayout.LayoutParams(-1, gl.M(40.0f), 83));
        if (z4) {
            addView(frameLayout3, vxe.e(-1, 48, 80));
            frameLayout3.addView(m14Var, vxe.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
            if (z2) {
                ImageView imageView = new ImageView(context2);
                this.E = imageView;
                imageView.setImageResource(R.drawable.smiles_tab_settings);
                imageView.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(etb.Jf), mode));
                imageView.setScaleType(scaleType);
                imageView.setFocusable(true);
                imageView.setContentDescription(ue6.M0(2131745213, null));
                g4f.a(imageView);
                frameLayout3.addView(imageView, vxe.d(48, 48.0f, 85, 2.0f, 0.0f, 2.0f, 0.0f));
                final byte b8 = 2;
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: r04
                    public final /* synthetic */ w34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b8;
                        w34 w34Var = this.b;
                        switch (b32) {
                            case 0:
                                w24 w24Var = w34Var.T;
                                r24 r24Var = w24Var.c;
                                int childCount = r24Var.getChildCount();
                                for (int i72 = 0; i72 < childCount; i72++) {
                                    ((zq4) r24Var.getChildAt(i72)).a(false, true);
                                }
                                w24Var.d = 0L;
                                w24Var.G.b.a(false, true);
                                w24Var.f();
                                break;
                            case 1:
                                r34 r34Var = w34Var.A0;
                                r24 r24Var2 = r34Var.c;
                                int childCount2 = r24Var2.getChildCount();
                                for (int i8 = 0; i8 < childCount2; i8++) {
                                    ((zq4) r24Var2.getChildAt(i8)).a(false, true);
                                }
                                r34Var.d = 0L;
                                r34Var.R.a.a(false, true);
                                r34Var.f();
                                break;
                            case 2:
                                x24 x24Var = w34Var.u1;
                                if (x24Var != null) {
                                    x24Var.v();
                                    break;
                                }
                                break;
                            default:
                                int currentItem = w34Var.h.getCurrentItem();
                                k34 k34Var = currentItem == 0 ? w34Var.W : currentItem == 1 ? w34Var.p0 : w34Var.H0;
                                if (k34Var != null) {
                                    i34 i34Var = k34Var.d;
                                    i34Var.requestFocus();
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                    i34Var.onTouchEvent(obtain);
                                    obtain.recycle();
                                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                    i34Var.onTouchEvent(obtain2);
                                    obtain2.recycle();
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            gz7 gz7Var = new gz7(context2, atbVar2);
            this.x = gz7Var;
            gz7Var.setViewPager(l14Var);
            gz7Var.setShouldExpand(false);
            gz7Var.setIndicatorHeight(gl.M(3.0f));
            gz7Var.setIndicatorColor(yn2.o(y(etb.Gf), 20));
            gz7Var.setUnderlineHeight(0);
            gz7Var.setTabPaddingLeftRight(gl.M(11.0f));
            gz7Var.setPadding(gl.M(4.0f), gl.M(11.0f), gl.M(4.0f), gl.M(11.0f));
            frameLayout3.addView(gz7Var, vxe.e(-2, 48, 81));
            gz7Var.setOnPageChangeListener(new o14(this, z10));
            ImageView imageView2 = new ImageView(context2);
            this.F = imageView2;
            imageView2.setImageResource(R.drawable.smiles_tab_search);
            imageView2.setColorFilter(new PorterDuffColorFilter(z7 ? t(0.6f) : y(etb.Jf), mode));
            imageView2.setScaleType(scaleType);
            imageView2.setContentDescription(ue6.M0(2131745554, null));
            imageView2.setFocusable(true);
            imageView2.setVisibility(8);
            frameLayout3.addView(imageView2, vxe.d(48, 48.0f, 83, 2.0f, 0.0f, 2.0f, 0.0f));
            final byte b9 = 3;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: r04
                public final /* synthetic */ w34 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view22) {
                    byte b32 = b9;
                    w34 w34Var = this.b;
                    switch (b32) {
                        case 0:
                            w24 w24Var = w34Var.T;
                            r24 r24Var = w24Var.c;
                            int childCount = r24Var.getChildCount();
                            for (int i72 = 0; i72 < childCount; i72++) {
                                ((zq4) r24Var.getChildAt(i72)).a(false, true);
                            }
                            w24Var.d = 0L;
                            w24Var.G.b.a(false, true);
                            w24Var.f();
                            break;
                        case 1:
                            r34 r34Var = w34Var.A0;
                            r24 r24Var2 = r34Var.c;
                            int childCount2 = r24Var2.getChildCount();
                            for (int i8 = 0; i8 < childCount2; i8++) {
                                ((zq4) r24Var2.getChildAt(i8)).a(false, true);
                            }
                            r34Var.d = 0L;
                            r34Var.R.a.a(false, true);
                            r34Var.f();
                            break;
                        case 2:
                            x24 x24Var = w34Var.u1;
                            if (x24Var != null) {
                                x24Var.v();
                                break;
                            }
                            break;
                        default:
                            int currentItem = w34Var.h.getCurrentItem();
                            k34 k34Var = currentItem == 0 ? w34Var.W : currentItem == 1 ? w34Var.p0 : w34Var.H0;
                            if (k34Var != null) {
                                i34 i34Var = k34Var.d;
                                i34Var.requestFocus();
                                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
                                i34Var.onTouchEvent(obtain);
                                obtain.recycle();
                                MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
                                i34Var.onTouchEvent(obtain2);
                                obtain2.recycle();
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            addView(frameLayout3, vxe.d(56, 48.0f, (ue6.a0 ? 3 : i3) | 80, 0.0f, 0.0f, 2.0f, 0.0f));
            rf0 h0 = etb.h0(gl.M(56.0f), y(i6), y(i6));
            g4f.a(m14Var);
            m14Var.setPadding(0, 0, gl.M(2.0f), 0);
            m14Var.setBackground(h0);
            m14Var.setContentDescription(ue6.M0(2131754916, null));
            m14Var.setFocusable(true);
            frameLayout3.addView(m14Var, vxe.d(48, 48.0f, 51, 2.0f, 0.0f, 2.0f, 0.0f));
            view2.setVisibility(8);
        }
        addView(l14Var, 0, vxe.e(-1, -1, 51));
        wb wbVar = new wb(context2, (byte) 18);
        this.O0 = wbVar;
        int M3 = gl.M(6.0f);
        int i8 = etb.hg;
        ShapeDrawable b0 = etb.b0(M3, y(i8));
        ytb M4 = cub.M(i8);
        wbVar.setBackground(b0);
        cub.j(wbVar, b0, M4, null, atbVar2);
        cub.X(wbVar, etb.gg, atbVar2);
        wbVar.setPadding(gl.M(12.0f), gl.M(7.0f), gl.M(12.0f), gl.M(7.0f));
        char c = 16;
        wbVar.setGravity(16);
        wbVar.setTextSize(1, 14.0f);
        wbVar.setVisibility(4);
        addView(wbVar, vxe.d(-2, -2.0f, 81, 5.0f, 0.0f, 5.0f, 53.0f));
        this.D1 = gl.M(gl.P1() ? 40.0f : 32.0f);
        Field field = ky3.f;
        ky3 ky3Var = new ky3(new jy3(context2, atbVar2));
        Field field2 = ky3.f;
        if (field2 == null) {
            try {
                field2 = PopupWindow.class.getDeclaredField("mOnScrollChangedListener");
                try {
                    field2.setAccessible(true);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                field2 = null;
            }
            ky3.f = field2;
        }
        if (field2 != null) {
            try {
                ky3Var.a = (ViewTreeObserver.OnScrollChangedListener) field2.get(ky3Var);
                ky3.f.set(ky3Var, ky3.g);
            } catch (Exception unused3) {
                ky3Var.a = null;
            }
        }
        this.C1 = ky3Var;
        ky3Var.c.setOnSelectionUpdateListener(new o92(this, (byte) 24));
        this.B1 = fg7.d1().getInt("selected_page", 0);
        HashMap hashMap = yw3.h;
        if (!yw3.k) {
            yw3.k = true;
            SharedPreferences d1 = fg7.d1();
            try {
                hashMap.clear();
                if (d1.contains("emojis")) {
                    String string = d1.getString("emojis", "");
                    if (string != null && string.length() > 0) {
                        String[] split = string.split(",");
                        int length = split.length;
                        int i9 = 0;
                        while (i9 < length) {
                            String[] split2 = split[i9].split("=");
                            long longValue = Utilities.A(split2[0]).longValue();
                            char c2 = c;
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = split;
                            int i10 = length;
                            int i11 = 0;
                            while (i11 < 4) {
                                int i12 = i11;
                                sb.insert(0, (char) longValue);
                                longValue >>= c2;
                                if (longValue == 0) {
                                    break;
                                } else {
                                    i11 = i12 + 1;
                                }
                            }
                            if (sb.length() > 0) {
                                hashMap.put(sb.toString(), Utilities.z(split2[1]));
                            }
                            i9++;
                            c = c2;
                            split = strArr;
                            length = i10;
                        }
                    }
                    d1.edit().remove("emojis").commit();
                    yw3.r();
                } else {
                    String string2 = d1.getString("emojis2", "");
                    if (string2 != null && string2.length() > 0) {
                        for (String str : string2.split(",")) {
                            String[] split3 = str.split("=");
                            hashMap.put(split3[0], Utilities.z(split3[1]));
                        }
                    }
                }
                if (hashMap.isEmpty() && !d1.getBoolean("filled_default", false)) {
                    int i13 = 0;
                    while (true) {
                        String[] strArr2 = yw3.o;
                        if (i13 >= strArr2.length) {
                            break;
                        }
                        hashMap.put(strArr2[i13], Integer.valueOf(strArr2.length - i13));
                        i13++;
                    }
                    d1.edit().putBoolean("filled_default", true).commit();
                    yw3.r();
                }
                yw3.s();
            } catch (Exception e) {
                zd4.g(e, true);
            }
            try {
                String string3 = d1.getString("color", "");
                if (string3 != null && string3.length() > 0) {
                    for (String str2 : string3.split(",")) {
                        String[] split4 = str2.split("=");
                        yw3.j.put(split4[0], split4[1]);
                    }
                }
            } catch (Exception e2) {
                z12 = true;
                zd4.g(e2, true);
                g24Var2 = g24Var4;
                z11 = false;
            }
        }
        g24Var2 = g24Var4;
        z11 = false;
        z12 = true;
        g24Var2.F(z11);
        I(z12, z2, z3, z11);
        if (Build.VERSION.SDK_INT >= 31) {
            as3 as3Var = new as3(z11);
            this.k2 = as3Var;
            j15Var.a(as3Var);
            g25 g25Var = new g25(null);
            g25Var.f = d25Var;
            g25Var.d = as3Var;
            g25Var.e = -2;
            wl0Var = new wl0(g25Var, g25Var, g25Var);
            wl0Var.k = true;
            int M5 = gl.M(mb6.e(262144) ? 8.0f : 48.0f);
            wl0Var.d = M5;
            wl0Var.e = M5;
            wl0Var.j = j15Var;
        } else {
            d25 d25Var3 = d25Var;
            wl0Var = new wl0(d25Var3, d25Var3, d25Var3);
            wl0Var.j = j15Var;
            this.k2 = null;
        }
        this.l2 = new xr0(this, (byte) 4);
        setBlurredBackgroundDrawableFactory(wl0Var);
        j15Var.i(this);
        j15Var.a = new p04(this, (byte) 0);
    }

    public static String c(String str, String str2) {
        String str3;
        boolean z = true;
        if (ms2.c(str) != null) {
            if (ms2.c(str) == null) {
                return str;
            }
            if (str2 == null) {
                return "🤝";
            }
            if (!str2.contains("\u200d")) {
                return "🤝".concat(str2);
            }
            String[] split = str2.split("\u200d");
            StringBuilder sb = new StringBuilder("🫱");
            sb.append(split.length >= 1 ? split[0] : "");
            sb.append("\u200d🫲");
            sb.append(split.length >= 2 ? split[1] : "");
            return sb.toString();
        }
        if (yw3.b(str)) {
            str = et2.m(2, 0, str);
        } else {
            z = false;
        }
        int length = str.length();
        if (length > 2 && str.charAt(str.length() - 2) == 8205) {
            str3 = str.substring(str.length() - 2);
            str = et2.m(2, 0, str);
        } else if (length <= 3 || str.charAt(str.length() - 3) != 8205) {
            str3 = null;
        } else {
            str3 = str.substring(str.length() - 3);
            str = et2.m(3, 0, str);
        }
        String i = m00.i(str, str2);
        if (str3 != null) {
            i = i.concat(str3);
        }
        return z ? i.concat("\u200d➡") : i;
    }

    public static void f(int i, View view) {
        if (view == null) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    public final void A() {
        sda sdaVar = this.M2;
        if (sdaVar != null) {
            sdaVar.a();
            this.M2 = null;
        }
        sda sdaVar2 = this.N2;
        if (sdaVar2 != null) {
            sdaVar2.a();
            this.N2 = null;
            this.O2 = false;
        }
    }

    public final void B(boolean z, boolean z2) {
        j34 j34Var;
        int i = this.B1;
        if (i != 0 && this.x1) {
            this.B1 = 0;
            i = 0;
        }
        if (i == 0 && this.w1) {
            this.B1 = 1;
            i = 1;
        }
        l14 l14Var = this.h;
        if (i == 0 || z || this.e.size() == 1) {
            L(true, false);
            Q(false, false);
            if (l14Var.getCurrentItem() != 0) {
                l14Var.x(0, !z);
            }
            if (z2) {
                gl.e3(new o04(this, (byte) 3), 350L);
            }
        } else {
            int i2 = this.B1;
            if (i2 == 1) {
                L(false, false);
                Q(this.v0 || this.w0, false);
                if (l14Var.getCurrentItem() != 2) {
                    l14Var.x(2, false);
                }
                j14 j14Var = this.C0;
                if (j14Var != null) {
                    this.T0 = true;
                    int i3 = this.H1;
                    if (i3 >= 0) {
                        j14Var.m(i3);
                    } else {
                        int i4 = this.G1;
                        if (i4 >= 0) {
                            j14Var.m(i4);
                        } else {
                            j14Var.m(this.F1);
                        }
                    }
                    this.T0 = false;
                    this.F0.g1(0, 0);
                }
            } else if (i2 == 2) {
                L(false, false);
                Q(false, false);
                if (l14Var.getCurrentItem() != 1) {
                    l14Var.x(1, false);
                }
                e24 e24Var = this.q0;
                if (e24Var != null) {
                    e24Var.m(0);
                }
                b14 b14Var = this.p0;
                if (b14Var != null && (j34Var = b14Var.r) != null) {
                    j34Var.O1(null);
                }
            }
        }
        M(true);
    }

    public final void C() {
        o34 o34Var = this.z0;
        if (o34Var != null) {
            o34Var.f();
        }
        r34 r34Var = this.A0;
        if (r34Var != null) {
            r34Var.f();
        }
        if (vx2.e().E) {
            vx2.e().b();
        }
        vx2.e().k();
    }

    public final void E(int i) {
        x24 x24Var = this.u1;
        if ((x24Var == null || !x24Var.z()) && i != 0) {
            HorizontalScrollView x = x(i);
            this.R0[i] = 0;
            x.setTranslationY(0.0f);
        }
    }

    public final void F(int i, int i2) {
        x14 x14Var = this.R;
        View m = x14Var.m(i);
        int K0 = x14Var.K0();
        if ((m == null && Math.abs(i - K0) > x14Var.J * 9.0f) || !wja.c()) {
            r3 = x14Var.K0() < i ? (byte) 0 : (byte) 1;
            kz6 kz6Var = this.c0;
            kz6Var.b = r3;
            kz6Var.o(i, i2, false, false);
            return;
        }
        this.K0 = true;
        kx3 kx3Var = new kx3(r3, this.Q.getContext(), this);
        kx3Var.a = i;
        kx3Var.p = i2;
        x14Var.v0(kx3Var);
    }

    public final void G(int i, int i2) {
        f14 f14Var = this.F0;
        View m = f14Var.m(i);
        int K0 = f14Var.K0();
        if (m != null || Math.abs(i - K0) <= 40) {
            this.K0 = true;
            this.E0.C0(i);
        } else {
            int i3 = f14Var.K0() < i ? 0 : 1;
            kz6 kz6Var = this.b0;
            kz6Var.b = i3;
            kz6Var.o(i, i2, false, false);
        }
    }

    public final void H(f34 f34Var, String str) {
        String str2;
        x24 x24Var;
        if (f34Var != null) {
            if (f34Var.getSpan() == null) {
                this.D2 = SystemClock.elapsedRealtime();
                M(true);
                String str3 = str != null ? str : (String) f34Var.getTag();
                new SpannableStringBuilder().append((CharSequence) str3);
                if (str != null) {
                    x24 x24Var2 = this.u1;
                    if (x24Var2 != null) {
                        x24Var2.m(yw3.c(str));
                        return;
                    }
                    return;
                }
                if (!f34Var.c && (str2 = (String) yw3.j.get(str3)) != null) {
                    str3 = c(str3, str2);
                }
                d(str3);
                x24 x24Var3 = this.u1;
                if (x24Var3 != null) {
                    x24Var3.m(yw3.c(str3));
                    return;
                }
                return;
            }
            if (this.u1 != null) {
                long j = f34Var.getSpan().documentId;
                TLRPC.Document document = f34Var.getSpan().document;
                k24 k24Var = f34Var.e;
                boolean z = k24Var != null && k24Var.i;
                if (document == null) {
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.r1;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        k24 k24Var2 = (k24) arrayList.get(i);
                        int i2 = 0;
                        while (true) {
                            ArrayList arrayList2 = k24Var2.c;
                            if (arrayList2 != null && i2 < arrayList2.size()) {
                                if (((TLRPC.Document) k24Var2.c.get(i2)).id == j) {
                                    document = (TLRPC.Document) k24Var2.c.get(i2);
                                    break;
                                }
                                i2++;
                            }
                        }
                        i++;
                    }
                }
                int i3 = this.d1;
                if (document == null) {
                    document = vl.e(i3, j);
                }
                String U = document != null ? z77.U(document) : null;
                if (z77.m3(document) || dgc.h(i3).p() || (((x24Var = this.u1) != null && x24Var.h()) || this.V0 || z)) {
                    this.D2 = SystemClock.elapsedRealtime();
                    M(true);
                    d("animated_" + j);
                    this.u1.w(j, document, U, f34Var.c);
                    return;
                }
                M(false);
                e eVar = this.Z1;
                p31 b0 = eVar != null ? p31.b0(eVar) : new p31(this.r, this.a2);
                if (this.i2 || eVar == null) {
                    b0.r(document, gl.T2(ue6.M0(2131743509, null)), ue6.M0(2131746752, null), new o04(this, (byte) 4)).j();
                } else {
                    b0.K(R.raw.saved_messages, gl.T2(ue6.M0(2131743508, null)), ue6.M0(2131747534, null), new o04(this, (byte) 5)).j();
                }
                this.i2 = !this.i2;
            }
        }
    }

    public final void I(boolean z, boolean z2, boolean z3, boolean z4) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.d;
            if (i >= arrayList2.size()) {
                break;
            }
            if (((s34) arrayList2.get(i)).a == 0 && z) {
                arrayList.add((s34) arrayList2.get(i));
            }
            if (((s34) arrayList2.get(i)).a == 1 && z3) {
                arrayList.add((s34) arrayList2.get(i));
            }
            if (((s34) arrayList2.get(i)).a == 2 && z2) {
                arrayList.add((s34) arrayList2.get(i));
            }
            i++;
        }
        gz7 gz7Var = this.x;
        if (gz7Var != null) {
            gl.U3(gz7Var, arrayList.size() > 1, 1.0f, true, z4);
        }
        l14 l14Var = this.h;
        if (l14Var != null) {
            l14Var.setAdapter(null);
            l14Var.setAdapter(this.M0);
            if (gz7Var != null) {
                gz7Var.setViewPager(l14Var);
            }
        }
    }

    public final void J(final yq4 yq4Var, final TLObject tLObject, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final boolean z, boolean z2) {
        String G;
        r34 r34Var;
        w24 w24Var;
        if (stickerSet != null) {
            if (!z || (w24Var = this.T) == null || w24Var.d == stickerSet.id) {
                if (z || (r34Var = this.A0) == null || r34Var.d == stickerSet.id) {
                    final boolean D0 = nv6.d0(this.d1).D0(stickerSet.id, true);
                    boolean z3 = stickerSet.masks;
                    if (D0) {
                        if (z3) {
                            G = ue6.G(stickerSet.count, "RemoveManyMasksCount", new Object[0]);
                        } else {
                            boolean z4 = stickerSet.emojis;
                            int i = stickerSet.count;
                            G = z4 ? ue6.G(i, "RemoveManyEmojiCount", new Object[0]) : ue6.G(i, "RemoveManyStickersCount", new Object[0]);
                        }
                    } else if (z3) {
                        G = ue6.G(stickerSet.count, "AddManyMasksCount", new Object[0]);
                    } else {
                        boolean z5 = stickerSet.emojis;
                        int i2 = stickerSet.count;
                        G = z5 ? ue6.G(i2, "AddManyEmojiCount", new Object[0]) : ue6.G(i2, "AddManyStickersCount", new Object[0]);
                    }
                    yq4Var.i(G, z2, true);
                    yq4Var.m0.a(!D0, z2);
                    yq4Var.setOnClickListener(new View.OnClickListener() { // from class: v04
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            w34 w34Var = w34.this;
                            nv6 d0 = nv6.d0(w34Var.d1);
                            Context context = w34Var.getContext();
                            int i3 = D0 ? 0 : 2;
                            e eVar = w34Var.Z1;
                            FrameLayout frameLayout = w34Var.s;
                            yq4 yq4Var2 = yq4Var;
                            TLObject tLObject2 = tLObject;
                            TLRPC.StickerSet stickerSet2 = stickerSet;
                            TLRPC.Document document2 = document;
                            boolean z6 = z;
                            d0.j2(context, tLObject2, document2, i3, eVar, frameLayout, false, true, new uba(w34Var, yq4Var2, tLObject2, stickerSet2, document2, z6), false);
                            w34Var.J(yq4Var2, tLObject2, stickerSet2, document2, z6, true);
                        }
                    });
                }
            }
        }
    }

    public final void K(long j, boolean z, boolean z2) {
        gz7 gz7Var = this.x;
        if (gz7Var != null) {
            this.w1 = z;
            this.x1 = z2;
            if (z2 || z) {
                this.v1 = j;
            } else {
                this.v1 = 0L;
            }
            int i = z2 ? 2 : 0;
            LinearLayout linearLayout = gz7Var.d;
            View childAt = i >= linearLayout.getChildCount() ? null : linearLayout.getChildAt(i);
            if (childAt != null) {
                childAt.setAlpha(this.v1 != 0 ? 0.15f : 1.0f);
                long j2 = this.v1;
                l14 l14Var = this.h;
                if (z2) {
                    if (j2 == 0 || l14Var.getCurrentItem() == 0) {
                        return;
                    }
                    L(true, true);
                    Q(false, true);
                    l14Var.x(0, false);
                    return;
                }
                if (j2 == 0 || l14Var.getCurrentItem() == 1) {
                    return;
                }
                L(false, true);
                Q(false, true);
                l14Var.x(1, false);
            }
        }
    }

    public final void L(boolean z, boolean z2) {
        m14 m14Var = this.y;
        Object tag = m14Var.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        if (this.o2) {
            return;
        }
        AnimatorSet animatorSet = this.G;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.G = null;
        }
        m14Var.setTag(z ? null : 1);
        if (!z2) {
            m14Var.setAlpha(z ? 1.0f : 0.0f);
            m14Var.setScaleX(z ? 1.0f : 0.0f);
            m14Var.setScaleY(z ? 1.0f : 0.0f);
            m14Var.setVisibility(z ? (byte) 0 : (byte) 4);
            return;
        }
        if (z) {
            m14Var.setVisibility(0);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.G = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(m14Var, (Property<m14, Float>) View.ALPHA, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(m14Var, (Property<m14, Float>) View.SCALE_X, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(m14Var, (Property<m14, Float>) View.SCALE_Y, z ? 1.0f : 0.0f));
        this.G.setDuration(200L);
        this.G.setInterpolator(q53.g);
        this.G.addListener(new t14(this, z, r2));
        this.G.start();
    }

    public final void M(boolean z) {
        Integer num;
        this.I = 0.0f;
        x24 x24Var = this.u1;
        if (x24Var != null && x24Var.z()) {
            z = false;
        }
        FrameLayout frameLayout = this.n;
        Object tag = frameLayout.getTag();
        if (z) {
            if (tag == null) {
                return;
            } else {
                num = null;
            }
        } else if (tag != null) {
            return;
        } else {
            num = 1;
        }
        frameLayout.setTag(num);
        this.E2.a(z, true);
    }

    public final void N(boolean z, boolean z2) {
        View view = this.P;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        AnimatorSet animatorSet = this.a0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.a0 = null;
        }
        view.setTag(z ? null : 1);
        if (!z2) {
            view.setAlpha(z ? 1.0f : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a0 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.a0.setDuration(200L);
        this.a0.setInterpolator(q53.g);
        this.a0.addListener(new rh2(this, (byte) 19));
        this.a0.start();
    }

    public final void O(boolean z) {
        for (int i = 0; i < 3; i++) {
            r85 u = u(i);
            int K0 = u.K0();
            if (z) {
                if (K0 == 1 || K0 == 2) {
                    u.m0(0);
                    E(i);
                }
            } else if (K0 == 0) {
                u.g1(0, 0);
            }
        }
    }

    public final void P(boolean z, boolean z2, boolean z3) {
        float f;
        float translationY;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Chat M0 = fg7.s1(this.d1).M0(Long.valueOf(this.v1));
        if (M0 != null) {
            byte b = 0;
            wb wbVar = this.O0;
            if (z) {
                if (ae2.N(M0) || (tL_chatBannedRights = M0.default_banned_rights) == null || !(tL_chatBannedRights.send_stickers || (z2 && tL_chatBannedRights.send_plain))) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = M0.banned_rights;
                    if (tL_chatBannedRights2 == null) {
                        return;
                    }
                    if (!gl.C1(tL_chatBannedRights2)) {
                        if (z2) {
                            wbVar.setText(ue6.a0("AttachPlainRestricted", null, 2131753929, ue6.v(M0.banned_rights.until_date)));
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = M0.banned_rights;
                        if (z3) {
                            wbVar.setText(ue6.a0("AttachGifRestricted", null, 2131753955, ue6.v(tL_chatBannedRights3.until_date)));
                        } else {
                            wbVar.setText(ue6.a0("AttachStickersRestricted", null, 2131753920, ue6.v(tL_chatBannedRights3.until_date)));
                        }
                    } else if (z2) {
                        wbVar.setText(ue6.M0(2131753928, null));
                    } else if (z3) {
                        wbVar.setText(ue6.M0(2131753954, null));
                    } else {
                        wbVar.setText(ue6.M0(2131753919, null));
                    }
                } else {
                    e eVar = this.Z1;
                    if ((eVar instanceof ov1) && ((ov1) eVar).V4()) {
                        return;
                    }
                    if (z2) {
                        wbVar.setText(ue6.M0(2131749309, null));
                    } else if (z3) {
                        wbVar.setText(ue6.M0(2131749308, null));
                    } else {
                        wbVar.setText(ue6.M0(2131749302, null));
                    }
                }
                wbVar.setVisibility(0);
            }
            AnimatorSet animatorSet = this.P2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.P2 = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.P2 = animatorSet2;
            float f2 = 0.0f;
            float f3 = 1.0f;
            if (z) {
                f = wbVar.getAlpha();
            } else {
                f = 1.0f;
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wbVar, (Property<wb, Float>) View.ALPHA, f, f3);
            if (z) {
                translationY = gl.M(12.0f);
            } else {
                translationY = wbVar.getTranslationY();
                f2 = gl.M(12.0f);
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(wbVar, (Property<wb, Float>) View.TRANSLATION_Y, translationY, f2));
            u04 u04Var = this.Q2;
            if (u04Var != null) {
                gl.r(u04Var);
            }
            if (z) {
                u04 u04Var2 = new u04(this, z2, z3, b);
                this.Q2 = u04Var2;
                gl.e3(u04Var2, 3500L);
            }
            this.P2.setDuration(320L);
            this.P2.setInterpolator(q53.h);
            this.P2.start();
        }
    }

    public final void Q(boolean z, boolean z2) {
        ImageView imageView = this.E;
        if (imageView == null || this.p2) {
            return;
        }
        Object tag = imageView.getTag();
        if (z) {
            if (tag == null) {
                return;
            }
        } else if (tag != null) {
            return;
        }
        AnimatorSet animatorSet = this.H;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.H = null;
        }
        byte b = 1;
        imageView.setTag(z ? null : 1);
        if (!z2) {
            imageView.setAlpha(z ? 1.0f : 0.0f);
            imageView.setScaleX(z ? 1.0f : 0.0f);
            imageView.setScaleY(z ? 1.0f : 0.0f);
            imageView.setVisibility(z ? 0 : 4);
            return;
        }
        if (z) {
            imageView.setVisibility(0);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.H = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, z ? 1.0f : 0.0f));
        this.H.setDuration(200L);
        this.H.setInterpolator(q53.g);
        this.H.addListener(new t14(this, z, b));
        this.H.start();
    }

    public final void R(boolean z) {
        z04 z04Var = this.i0;
        if (z04Var != null) {
            int childCount = z04Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = z04Var.getChildAt(i);
                if (childAt instanceof zx2) {
                    ImageReceiver photoImage = ((zx2) childAt).getPhotoImage();
                    if (z) {
                        photoImage.u0 = true;
                        photoImage.w0(false);
                    } else {
                        photoImage.u0 = false;
                        photoImage.x0();
                    }
                }
            }
        }
    }

    public final void S() {
        e eVar;
        if (((View) getParent()) != null) {
            float y = (getY() + (getLayoutParams().height > 0 ? getLayoutParams().height : getMeasuredHeight())) - (((gl.E || ((eVar = this.Z1) != null && eVar.isInBubbleMode())) && !this.W0) ? gl.M(1.0f) : r0.getHeight());
            float f = this.r2;
            FrameLayout frameLayout = this.n;
            if (f >= 0.0f) {
                y += getMeasuredHeight() - this.r2;
            } else if (frameLayout.getTop() - y < 0.0f || !this.x2) {
                y = 0.0f;
            }
            float V1 = (-y) + gl.V1(this.E2.e, gl.M(50.0f), -this.q2);
            frameLayout.setTranslationY(V1);
            if (this.e0) {
                this.r.setTranslationY(V1);
            }
        }
    }

    public final void T() {
        k34 k34Var;
        boolean z;
        c04 c04Var;
        boolean z2 = this.v0;
        View view = this.w;
        if (!z2) {
            setBackground(null);
            view.setBackground(null);
        } else if (gl.E || this.O1) {
            Drawable background = getBackground();
            int y = y(etb.zf);
            if (background != null && (background != this.G2 || y != this.H2)) {
                this.G2 = background;
                this.H2 = y;
                background.setColorFilter(new PorterDuffColorFilter(y, PorterDuff.Mode.MULTIPLY));
            }
        } else {
            int i = etb.zf;
            setBackgroundColor(y(i));
            if (this.e0) {
                view.setBackgroundColor(y(i));
            }
        }
        b24 b24Var = this.J;
        if (b24Var != null) {
            if (this.v0) {
                b24Var.setBackgroundColor(y(etb.zf));
                this.P.setBackgroundColor(y(etb.Cf));
            } else {
                b24Var.setBackground(null);
            }
        }
        ky3 ky3Var = this.C1;
        if (ky3Var != null) {
            ky3Var.c.a();
        }
        int i2 = 0;
        while (true) {
            k34Var = this.W;
            z = this.j2;
            if (i2 >= 3) {
                break;
            }
            if (i2 == 0) {
                k34Var = this.H0;
            } else if (i2 != 1) {
                k34Var = this.p0;
            }
            if (k34Var != null) {
                i34 i34Var = k34Var.d;
                FrameLayout frameLayout = k34Var.n;
                boolean z3 = this.v0;
                View view2 = k34Var.f;
                if (z3) {
                    view2.setBackgroundColor(y(etb.zf));
                } else {
                    view2.setBackground(null);
                }
                k34Var.e.setBackgroundColor(y(etb.Cf));
                k34Var.c.a(z ? t(0.4f) : y(etb.Bf));
                etb.A1(z ? t(0.06f) : y(etb.Af), frameLayout.getBackground());
                frameLayout.invalidate();
                i34Var.setHintTextColor(z ? t(0.45f) : y(etb.Bf));
                i34Var.setTextColor(z ? t(0.8f) : y(etb.G6));
            }
            i2++;
        }
        Paint paint = this.t1;
        if (paint != null) {
            paint.setColor(y(etb.Sf));
        }
        j24 j24Var = this.Q;
        if (j24Var != null) {
            j24Var.setGlowColor(y(etb.zf));
        }
        e14 e14Var = this.E0;
        if (e14Var != null) {
            e14Var.setGlowColor(y(etb.zf));
        }
        j14 j14Var = this.C0;
        if (j14Var != null) {
            j14Var.setIndicatorColor(y(etb.If));
            j14Var.setUnderlineColor(y(etb.Cf));
            if (this.v0) {
                j14Var.setBackgroundColor(y(etb.zf));
            } else {
                j14Var.setBackground(null);
            }
        }
        e24 e24Var = this.q0;
        if (e24Var != null) {
            e24Var.setIndicatorColor(y(etb.If));
            e24Var.setUnderlineColor(y(etb.Cf));
            if (this.v0) {
                e24Var.setBackgroundColor(y(etb.zf));
            } else {
                e24Var.setBackground(null);
            }
        }
        int t = z ? t(0.6f) : y(etb.Jf);
        boolean z4 = t != this.I2;
        this.I2 = t;
        m14 m14Var = this.y;
        if (m14Var != null) {
            if (z4) {
                m14Var.setColorFilter(new PorterDuffColorFilter(t, PorterDuff.Mode.MULTIPLY));
            }
            if (k34Var == null) {
                Drawable background2 = m14Var.getBackground();
                int i3 = etb.zf;
                etb.F1(background2, y(i3), false);
                etb.F1(m14Var.getBackground(), y(i3), true);
            }
        }
        ImageView imageView = this.E;
        if (imageView != null && z4) {
            imageView.setColorFilter(new PorterDuffColorFilter(t, PorterDuff.Mode.MULTIPLY));
        }
        ImageView imageView2 = this.F;
        if (imageView2 != null && z4) {
            imageView2.setColorFilter(new PorterDuffColorFilter(t, PorterDuff.Mode.MULTIPLY));
        }
        wb wbVar = this.O0;
        if (wbVar != null) {
            if (wbVar.getBackground() instanceof ShapeDrawable) {
                ((ShapeDrawable) wbVar.getBackground()).getPaint().setColor(y(etb.hg));
                wbVar.invalidate();
            }
            wbVar.setTextColor(y(etb.gg));
        }
        b34 b34Var = this.k0;
        if (b34Var != null) {
            d34 d34Var = b34Var.e;
            int i4 = etb.Df;
            int y2 = y(i4);
            if (y2 != this.J2) {
                this.J2 = y2;
                d34Var.a.setColorFilter(new PorterDuffColorFilter(y2, PorterDuff.Mode.MULTIPLY));
            }
            d34Var.b.setTextColor(y(i4));
            d34Var.c.setProgressColor(y(etb.h6));
        }
        int y3 = y(etb.Fi);
        if (this.f2 == null || y3 != this.K2) {
            this.K2 = y3;
            this.f2 = new PorterDuffColorFilter(y3, PorterDuff.Mode.SRC_IN);
        }
        int i5 = 0;
        while (true) {
            Drawable[] drawableArr = this.Y0;
            if (i5 >= drawableArr.length) {
                break;
            }
            etb.C1(drawableArr[i5], z ? t(0.4f) : y(etb.Ff), false);
            etb.C1(drawableArr[i5], z ? t(0.8f) : y(etb.Gf), true);
            i5++;
        }
        if (b24Var != null && (c04Var = b24Var.y) != null) {
            c04Var.d();
        }
        int i6 = 0;
        while (true) {
            Drawable[] drawableArr2 = this.Z0;
            if (i6 >= drawableArr2.length) {
                break;
            }
            etb.C1(drawableArr2[i6], z ? t(0.4f) : y(etb.Ef), false);
            etb.C1(drawableArr2[i6], z ? t(0.8f) : y(etb.Gf), true);
            i6++;
        }
        int i7 = 0;
        while (true) {
            Drawable[] drawableArr3 = this.a1;
            if (i7 >= drawableArr3.length) {
                break;
            }
            etb.C1(drawableArr3[i7], z ? t(0.4f) : y(etb.Ef), false);
            etb.C1(drawableArr3[i7], z ? t(0.8f) : y(etb.Gf), true);
            i7++;
        }
        tsb tsbVar = this.b2;
        if (tsbVar != null) {
            etb.C1(tsbVar, z ? t(0.4f) : y(etb.Ff), false);
            etb.C1(tsbVar, z ? t(0.8f) : y(etb.Gf), true);
        }
        tsb tsbVar2 = this.c2;
        if (tsbVar2 != null) {
            etb.C1(tsbVar2, z ? t(0.4f) : y(etb.If), false);
            etb.C1(tsbVar2, z ? t(0.8f) : y(etb.If), true);
        }
    }

    public final void U() {
        j24 j24Var = this.Q;
        if (j24Var != null) {
            for (int i = 0; i < j24Var.getChildCount(); i++) {
                View childAt = j24Var.getChildAt(i);
                if (childAt instanceof o24) {
                    ((o24) childAt).a(true);
                }
            }
        }
    }

    public final void V(int i) {
        if (this.g0) {
            return;
        }
        int i2 = -1;
        if (i != -1) {
            int size = getRecentEmoji().size() + (this.e0 ? 1 : 0);
            g24 g24Var = this.S;
            int i3 = g24Var.c;
            ArrayList arrayList = g24Var.y;
            int i4 = 0;
            int i5 = size + (i3 >= 0 ? 3 : 0);
            if (i >= i5) {
                int i6 = 0;
                while (true) {
                    String[][] strArr = sy3.f;
                    if (i6 >= 8) {
                        break;
                    }
                    i5 += strArr[i6].length + 1;
                    if (i < i5) {
                        i2 = i6 + 1;
                        break;
                    }
                    i6++;
                }
                if (i2 < 0) {
                    ArrayList<k24> emojipacks = getEmojipacks();
                    int size2 = arrayList.size() - 1;
                    while (true) {
                        if (size2 < 0) {
                            break;
                        }
                        if (((Integer) arrayList.get(size2)).intValue() <= i) {
                            k24 k24Var = (k24) this.r1.get(size2);
                            while (i4 < emojipacks.size()) {
                                long j = emojipacks.get(i4).b.id;
                                long j2 = k24Var.b.id;
                                if (j == j2 && (!k24Var.g || (!k24Var.f && !this.q1.contains(Long.valueOf(j2))))) {
                                    char[] cArr = sy3.a;
                                    i4 = 9 + i4;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            size2--;
                        }
                    }
                }
                i4 = i2;
            }
            if (i4 >= 0) {
                this.J.j(i4, true);
            }
        }
    }

    public final void W() {
        int i;
        j34 j34Var;
        int i2;
        boolean z;
        e24 e24Var = this.q0;
        int currentPosition = e24Var.getCurrentPosition();
        int i3 = this.s0;
        boolean z2 = currentPosition == i3;
        boolean z3 = i3 >= 0;
        boolean isEmpty = this.j1.isEmpty();
        e24Var.d(false);
        this.s0 = -2;
        this.t0 = -2;
        this.u0 = -2;
        Drawable[] drawableArr = this.a1;
        if (isEmpty) {
            i = 0;
        } else {
            this.s0 = 0;
            e24Var.b(0, drawableArr[0]).setContentDescription(ue6.M0(2131746081, null));
            i = 1;
        }
        this.t0 = i;
        e24Var.b(1, drawableArr[1]).setContentDescription(ue6.M0(2131750791, null));
        this.u0 = i + 1;
        Typeface typeface = gl.a;
        int i4 = this.d1;
        ArrayList arrayList = fg7.s1(i4).y3;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str = (String) arrayList.get(i5);
            uw3 g = yw3.g(str);
            if (g != null) {
                TLRPC.Document V = nv6.d0(i4).V(str);
                String j = nm9.j(i5 + 3, "tab");
                int i6 = e24Var.y;
                e24Var.y = i6 + 1;
                w8b w8bVar = (w8b) e24Var.n.get(j);
                if (w8bVar != null) {
                    e24Var.g(j, w8bVar, i6);
                    i2 = currentPosition;
                    z = z3;
                } else {
                    i2 = currentPosition;
                    z = z3;
                    w8bVar = new w8b(e24Var.getContext(), 2);
                    w8bVar.setFocusable(true);
                    w8bVar.setOnClickListener(new is8(e24Var, (byte) 13));
                    w8bVar.setExpanded(e24Var.g0);
                    w8bVar.a(e24Var.j0);
                    e24Var.e.addView(w8bVar, i6);
                }
                w8bVar.d = false;
                w8bVar.setTag(R.id.index_tag, Integer.valueOf(i6));
                w8bVar.setTag(R.id.parent_tag, g);
                w8bVar.setTag(R.id.object_tag, V);
                w8bVar.setSelected(i6 == e24Var.E);
                e24Var.h.put(j, w8bVar);
                w8bVar.setContentDescription(str);
            } else {
                i2 = currentPosition;
                z = z3;
            }
            i5++;
            currentPosition = i2;
            z3 = z;
        }
        int i7 = currentPosition;
        boolean z4 = z3;
        e24Var.h();
        e24Var.q();
        if (z2 && isEmpty) {
            e24Var.m(this.t0);
            b14 b14Var = this.p0;
            if (b14Var == null || (j34Var = b14Var.r) == null) {
                return;
            }
            j34Var.O1(null);
            return;
        }
        WeakHashMap weakHashMap = pmc.a;
        if (e24Var.isLaidOut()) {
            if (isEmpty) {
                if (z4) {
                    e24Var.k(i7 - 1, 0);
                }
            } else {
                if (z4) {
                    return;
                }
                e24Var.k(i7 + 1, 0);
            }
        }
    }

    public final void X() {
        b34 b34Var;
        int size = this.j1.size();
        long p = nv6.p(ConnectionsManager.DEFAULT_DATACENTER_ID, this.j1);
        ArrayList arrayList = new ArrayList(nv6.d0(this.d1).j0);
        this.j1 = arrayList;
        long p2 = nv6.p(ConnectionsManager.DEFAULT_DATACENTER_ID, arrayList);
        if ((this.q0 != null && size == 0 && !this.j1.isEmpty()) || (size != 0 && this.j1.isEmpty())) {
            W();
        }
        if ((size == this.j1.size() && p == p2) || (b34Var = this.o0) == null) {
            return;
        }
        b34Var.f();
    }

    public final void Y(boolean z) {
        TLRPC.Document document;
        boolean z2;
        byte b;
        atb atbVar;
        ArrayList<TLRPC.Document> arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        TLRPC.StickerSet stickerSet;
        final j14 j14Var = this.C0;
        if (j14Var != null) {
            stb stbVar = j14Var.e;
            if (j14Var.s != null) {
                return;
            }
            this.G1 = -2;
            this.H1 = -2;
            this.I1 = -2;
            this.J1 = -2;
            final byte b2 = 0;
            this.f0 = false;
            this.F1 = 0;
            int currentPosition = j14Var.getCurrentPosition();
            final byte b3 = 1;
            j14Var.d((getParent() == null || getVisibility() != 0 || (this.z1.size() == 0 && this.A1.size() == 0)) ? false : true);
            int i = this.d1;
            nv6 d0 = nv6.d0(i);
            SharedPreferences sharedPreferences = fg7.s1(i).Z3;
            ArrayList arrayList3 = this.n1;
            arrayList3.clear();
            ArrayList arrayList4 = d0.t0[0];
            int size = arrayList4.size();
            for (int i2 = 0; i2 < size; i2++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList4.get(i2);
                if (!d0.D0(stickerSetCovered.set.id, true)) {
                    arrayList3.add(stickerSetCovered);
                }
            }
            u34 u34Var = this.G0;
            if (u34Var != null) {
                u34Var.f();
            }
            boolean isEmpty = arrayList4.isEmpty();
            long j = 0;
            Drawable[] drawableArr = this.Z0;
            atb atbVar2 = null;
            if (!isEmpty && (arrayList3.isEmpty() || sharedPreferences.getLong("featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList4.get(0)).set.id)) {
                int i3 = d0.v0[0].isEmpty() ? 2 : 3;
                w8b c = j14Var.c(i3, drawableArr[i3]);
                c.h.setText(ue6.M0(2131750788, null));
                c.setContentDescription(ue6.M0(2131750790, null));
                int i4 = this.F1;
                this.I1 = i4;
                this.F1 = i4 + 1;
            }
            if (!this.l1.isEmpty()) {
                int i5 = this.F1;
                this.H1 = i5;
                this.F1 = i5 + 1;
                w8b c2 = j14Var.c(1, drawableArr[1]);
                c2.h.setText(ue6.M0(2131750795, null));
                c2.setContentDescription(ue6.M0(2131750798, null));
            }
            if (!this.k1.isEmpty()) {
                int i6 = this.F1;
                this.G1 = i6;
                this.F1 = i6 + 1;
                w8b c3 = j14Var.c(0, drawableArr[0]);
                c3.h.setText(ue6.M0(2131746080, null));
                c3.setContentDescription(ue6.M0(2131746081, null));
            }
            ArrayList arrayList5 = this.e1;
            arrayList5.clear();
            this.i1 = null;
            this.g1 = -1;
            this.f1 = -10;
            ArrayList arrayList6 = this.F2;
            if (arrayList6 == null || z) {
                arrayList6 = new ArrayList(d0.t0(0));
                this.F2 = arrayList6;
            }
            int i7 = 0;
            while (true) {
                TLRPC.StickerSetCovered[] stickerSetCoveredArr = this.y1;
                if (i7 >= stickerSetCoveredArr.length) {
                    break;
                }
                TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCoveredArr[i7];
                long j2 = j;
                if (stickerSetCovered2 != null) {
                    TLRPC.TL_messages_stickerSet p0 = d0.p0(stickerSetCovered2.set.id);
                    if (p0 == null || (stickerSet = p0.set) == null || stickerSet.archived) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet.set = stickerSetCovered2.set;
                        TLRPC.Document document2 = stickerSetCovered2.cover;
                        if (document2 != null) {
                            tL_messages_stickerSet.documents.add(document2);
                        } else if (!stickerSetCovered2.covers.isEmpty()) {
                            tL_messages_stickerSet.documents.addAll(stickerSetCovered2.covers);
                        }
                        if (!tL_messages_stickerSet.documents.isEmpty()) {
                            arrayList5.add(tL_messages_stickerSet);
                        }
                    } else {
                        stickerSetCoveredArr[i7] = null;
                    }
                }
                i7++;
                j = j2;
            }
            long j3 = j;
            ArrayList w0 = fg7.s1(i).w0(arrayList6);
            for (int i8 = 0; i8 < w0.size(); i8++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) w0.get(i8);
                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                if ((stickerSet2 == null || !stickerSet2.archived) && (arrayList2 = tL_messages_stickerSet2.documents) != null && !arrayList2.isEmpty()) {
                    arrayList5.add(tL_messages_stickerSet2);
                }
            }
            if (this.K1 != null) {
                long j4 = fg7.s1(i).Z3.getLong("group_hide_stickers_" + this.K1.id, -1L);
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(this.K1.id));
                if (M0 == null || this.K1.stickerset == null || !ae2.N(M0)) {
                    this.h1 = j4 != -1;
                } else {
                    TLRPC.StickerSet stickerSet3 = this.K1.stickerset;
                    if (stickerSet3 != null) {
                        this.h1 = j4 == stickerSet3.id;
                    }
                }
                TLRPC.ChatFull chatFull = this.K1;
                TLRPC.StickerSet stickerSet4 = chatFull.stickerset;
                if (stickerSet4 != null) {
                    TLRPC.TL_messages_stickerSet a0 = d0.a0(stickerSet4);
                    if (a0 != null && (arrayList = a0.documents) != null && !arrayList.isEmpty() && a0.set != null) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                        tL_messages_stickerSet3.documents = a0.documents;
                        tL_messages_stickerSet3.packs = a0.packs;
                        tL_messages_stickerSet3.set = a0.set;
                        if (this.h1) {
                            this.f1 = arrayList5.size();
                            arrayList5.add(tL_messages_stickerSet3);
                        } else {
                            this.f1 = 0;
                            arrayList5.add(0, tL_messages_stickerSet3);
                        }
                        if (!this.K1.can_set_stickers) {
                            tL_messages_stickerSet3 = null;
                        }
                        this.i1 = tL_messages_stickerSet3;
                    }
                } else if (chatFull.can_set_stickers) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = new TLRPC.TL_messages_stickerSet();
                    if (this.h1) {
                        this.f1 = arrayList5.size();
                        arrayList5.add(tL_messages_stickerSet4);
                    } else {
                        this.f1 = 0;
                        arrayList5.add(0, tL_messages_stickerSet4);
                    }
                }
            }
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                if (i9 == this.f1) {
                    TLRPC.Chat M02 = fg7.s1(i).M0(Long.valueOf(this.K1.id));
                    if (M02 == null) {
                        arrayList5.remove(b2);
                        i9--;
                    } else {
                        this.f0 = true;
                        String str = "chat" + M02.id;
                        int i10 = j14Var.y;
                        j14Var.y = i10 + 1;
                        w8b w8bVar = (w8b) j14Var.n.get(str);
                        if (w8bVar != null) {
                            j14Var.g(str, w8bVar, i10);
                        } else {
                            w8bVar = new w8b(j14Var.getContext(), b2);
                            w8bVar.setFocusable(true);
                            w8bVar.setOnClickListener(new View.OnClickListener() { // from class: lz9
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b4 = b2;
                                    j14 j14Var2 = j14Var;
                                    switch (b4) {
                                        case 0:
                                            j14Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                            break;
                                        default:
                                            j14Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                            break;
                                    }
                                }
                            });
                            stbVar.addView(w8bVar, i10);
                            w8bVar.x = true;
                            bc0 bc0Var = new bc0(atbVar2);
                            bc0Var.s(gl.M(14.0f));
                            bc0Var.p(M02);
                            int i11 = j14Var.a;
                            ne0 ne0Var = w8bVar.e;
                            ne0Var.setLayerNum(i11);
                            ne0Var.g(M02, bc0Var);
                            ne0Var.setAspectFit(true);
                            w8bVar.setExpanded(j14Var.g0);
                            w8bVar.a(j14Var.j0);
                            w8bVar.h.setText(M02.title);
                        }
                        w8bVar.d = true;
                        w8bVar.setTag(R.id.index_tag, Integer.valueOf(i10));
                        w8bVar.setSelected(i10 == j14Var.E);
                        j14Var.h.put(str, w8bVar);
                    }
                    b = 0;
                    atbVar = null;
                } else {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = (TLRPC.TL_messages_stickerSet) arrayList5.get(i9);
                    TLRPC.StickerSet stickerSet5 = tL_messages_stickerSet5.set;
                    if (stickerSet5 != null && stickerSet5.thumb_document_id != j3) {
                        for (int i12 = 0; i12 < tL_messages_stickerSet5.documents.size(); i12++) {
                            document = tL_messages_stickerSet5.documents.get(i12);
                            if (document != null && tL_messages_stickerSet5.set.thumb_document_id == document.id) {
                                break;
                            }
                        }
                    }
                    document = null;
                    if (document == null) {
                        z2 = false;
                        document = tL_messages_stickerSet5.documents.get(0);
                    } else {
                        z2 = false;
                    }
                    Object x = ud4.x(tL_messages_stickerSet5.set.thumbs, 90, z2, null, z2);
                    if (x == null || tL_messages_stickerSet5.set.gifs) {
                        x = document;
                    }
                    String str2 = "set" + tL_messages_stickerSet5.set.id;
                    int i13 = j14Var.y;
                    j14Var.y = i13 + 1;
                    w8b w8bVar2 = (w8b) j14Var.n.get(str2);
                    if (w8bVar2 != null) {
                        j14Var.g(str2, w8bVar2, i13);
                    } else {
                        w8bVar2 = new w8b(j14Var.getContext(), 0);
                        w8bVar2.setFocusable(true);
                        w8bVar2.setOnClickListener(new View.OnClickListener() { // from class: lz9
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b4 = b3;
                                j14 j14Var2 = j14Var;
                                switch (b4) {
                                    case 0:
                                        j14Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                        break;
                                    default:
                                        j14Var2.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                                        break;
                                }
                            }
                        });
                        w8bVar2.setExpanded(j14Var.g0);
                        w8bVar2.a(j14Var.j0);
                        stbVar.addView(w8bVar2, i13);
                    }
                    w8bVar2.e.setLayerNum(j14Var.a);
                    b = 0;
                    w8bVar2.d = false;
                    w8bVar2.setTag(x);
                    w8bVar2.setTag(R.id.index_tag, Integer.valueOf(i13));
                    w8bVar2.setTag(R.id.parent_tag, tL_messages_stickerSet5);
                    w8bVar2.setTag(R.id.object_tag, document);
                    w8bVar2.setSelected(i13 == j14Var.E);
                    j14Var.h.put(str2, w8bVar2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_messages_stickerSet5.set.title);
                    sb.append(", ");
                    atbVar = null;
                    sb.append(ue6.M0(2131754752, null));
                    w8bVar2.setContentDescription(sb.toString());
                }
                i9++;
                b2 = b;
                atbVar2 = atbVar;
            }
            j14Var.h();
            j14Var.q();
            if (currentPosition != 0) {
                j14Var.k(currentPosition, currentPosition);
            }
            l();
        }
    }

    public final void Z() {
        k14 k14Var = this.D0;
        j14 j14Var = this.C0;
        if (j14Var != null && k14Var == null && this.u1 != null) {
            j14Var.setTranslationY(this.u1.o() * (-gl.M(50.0f)));
        }
        if (k14Var == null) {
            return;
        }
        boolean z = getVisibility() == 0 && this.L0 && this.u1.o() != 1.0f;
        k14Var.setVisibility(z ? 0 : 8);
        if (z) {
            Rect rect = this.y2;
            rect.setEmpty();
            this.h.getChildVisibleRect(this.y0, rect, null);
            float o = this.u1.o() * gl.M(50.0f);
            int i = rect.left;
            if (i != 0 || o != 0.0f) {
                this.Y1 = false;
            }
            k14Var.setTranslationX(i);
            float translationY = (((getTranslationY() + getTop()) - k14Var.getTop()) - j14Var.getExpandedOffset()) - o;
            if (k14Var.getTranslationY() != translationY) {
                k14Var.setTranslationY(translationY);
                k14Var.invalidate();
            }
        }
        if (this.Y1 && z && this.Q0) {
            j14Var.i(true, this.X1);
        } else {
            this.Y1 = false;
            j14Var.i(false, this.X1);
        }
    }

    @Override // es5
    public final void a(int i) {
        setBottomInset(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0() {
        int i;
        boolean z;
        LongSparseArray longSparseArray = this.A1;
        LongSparseArray longSparseArray2 = this.z1;
        int i2 = this.d1;
        e14 e14Var = this.E0;
        if (e14Var != null) {
            try {
                int childCount = e14Var.getChildCount();
                ?? r7 = 0;
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = e14Var.getChildAt(i3);
                    if (!(childAt instanceof na4) || ((eb9) e14Var.U(childAt)) == null) {
                        i = i3;
                    } else {
                        na4 na4Var = (na4) childAt;
                        ArrayList arrayList = nv6.d0(i2).v0[r7];
                        TLRPC.StickerSetCovered stickerSet = na4Var.getStickerSet();
                        boolean z2 = (arrayList == null || !arrayList.contains(Long.valueOf(stickerSet.set.id))) ? r7 : true;
                        int i4 = r7;
                        while (true) {
                            TLRPC.StickerSetCovered[] stickerSetCoveredArr = this.y1;
                            if (i4 >= stickerSetCoveredArr.length) {
                                i = i3;
                                z = false;
                                break;
                            }
                            TLRPC.StickerSetCovered stickerSetCovered = stickerSetCoveredArr[i4];
                            if (stickerSetCovered != null) {
                                i = i3;
                                if (stickerSetCovered.set.id == stickerSet.set.id) {
                                    z = true;
                                    break;
                                }
                            } else {
                                i = i3;
                            }
                            i4++;
                            i3 = i;
                        }
                        na4Var.c(stickerSet, z2, true, 0, 0, z);
                        if (z2) {
                            nv6.d0(i2).g1(stickerSet.set.id);
                        }
                        boolean z3 = longSparseArray2.indexOfKey(stickerSet.set.id) >= 0;
                        boolean z4 = longSparseArray.indexOfKey(stickerSet.set.id) >= 0;
                        if (z3) {
                            if (na4Var.r) {
                                longSparseArray2.remove(stickerSet.set.id);
                                z3 = false;
                                na4Var.b(z && z3, true);
                            }
                            if (z4) {
                                longSparseArray.remove(stickerSet.set.id);
                            }
                            na4Var.b(z && z3, true);
                        } else {
                            if (z4) {
                                if (z4 && !na4Var.r) {
                                    longSparseArray.remove(stickerSet.set.id);
                                }
                            }
                            na4Var.b(z && z3, true);
                        }
                    }
                    i3 = i + 1;
                    r7 = 0;
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override // es5
    public final void b(float f) {
        this.r2 = f;
        S();
    }

    public final void d(String str) {
        if (str == null) {
            return;
        }
        if (!str.startsWith("animated_") && !yw3.h(str)) {
            return;
        }
        yw3.a(str);
        int i = 0;
        if (getVisibility() != 0 || this.h.getCurrentItem() != 0) {
            yw3.s();
            this.S.F(false);
        }
        yw3.r();
        if (this.d2) {
            return;
        }
        ArrayList arrayList = this.B2;
        if (arrayList == null) {
            this.B2 = new ArrayList();
        } else {
            arrayList.clear();
        }
        while (true) {
            ArrayList arrayList2 = yw3.i;
            if (i >= arrayList2.size()) {
                this.C2 = this.B2.size();
                return;
            } else {
                if (!((String) arrayList2.get(i)).startsWith("animated_")) {
                    this.B2.add((String) arrayList2.get(i));
                }
                i++;
            }
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vhc vhcVar;
        TLRPC.StickerSet stickerSet;
        int i3 = or7.x0;
        g24 g24Var = this.S;
        o04 o04Var = this.R2;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.z0 != null) {
                    Y(((Boolean) objArr[1]).booleanValue());
                    a0();
                    C();
                    l();
                    return;
                }
                return;
            }
            if (((Integer) objArr[0]).intValue() == 5) {
                if (!((Boolean) objArr[1]).booleanValue()) {
                    g24Var.F(false);
                    return;
                } else {
                    gl.r(o04Var);
                    gl.e3(o04Var, 100L);
                    return;
                }
            }
            return;
        }
        if (i == or7.r3) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            TLRPC.ChatFull chatFull = this.K1;
            if (chatFull != null && chatFull.id == longValue && booleanValue) {
                g24Var.F(true);
                return;
            }
            return;
        }
        if (i == or7.X0) {
            boolean booleanValue2 = ((Boolean) objArr[0]).booleanValue();
            int intValue = ((Integer) objArr[1]).intValue();
            if (booleanValue2 || intValue == 0 || intValue == 2) {
                g(booleanValue2);
                return;
            }
            return;
        }
        if (i == or7.z0) {
            a0();
            gz7 gz7Var = this.x;
            if (gz7Var != null) {
                int childCount = gz7Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    gz7Var.getChildAt(i4).invalidate();
                }
            }
            Y(false);
            return;
        }
        if (i == or7.A0) {
            if (g24Var != null) {
                g24Var.F(false);
                return;
            }
            return;
        }
        int i5 = or7.B0;
        w24 w24Var = this.T;
        if (i == i5) {
            Long l = (Long) objArr[0];
            long longValue2 = l.longValue();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = objArr.length > 1 ? (TLRPC.TL_messages_stickerSet) objArr[1] : null;
            if (tL_messages_stickerSet != null) {
                r34 r34Var = this.A0;
                if (r34Var != null && r34Var.d == longValue2 && r34Var.f.size() < tL_messages_stickerSet.documents.size()) {
                    r34Var.f = tL_messages_stickerSet.documents;
                    r34Var.f();
                }
                if (w24Var != null && w24Var.d == longValue2 && w24Var.f.size() < tL_messages_stickerSet.documents.size()) {
                    w24Var.f = tL_messages_stickerSet.documents;
                    w24Var.f();
                }
            }
            TLRPC.ChatFull chatFull2 = this.K1;
            if (chatFull2 != null && (stickerSet = chatFull2.stickerset) != null && stickerSet.id == longValue2) {
                Y(false);
            }
            HashMap hashMap = this.s1;
            if (hashMap.containsKey(l) && objArr.length >= 2 && ((vhc) hashMap.get(l)) != null && tL_messages_stickerSet != null && (vhcVar = (vhc) hashMap.remove(l)) != null) {
                vhcVar.a(tL_messages_stickerSet);
            }
            gl.r(o04Var);
            gl.e3(o04Var, 100L);
            return;
        }
        int i6 = or7.l4;
        j24 j24Var = this.Q;
        if (i != i6) {
            if (i != or7.K2) {
                if (i == or7.i5) {
                    if (g24Var != null) {
                        g24Var.F(false);
                    }
                    U();
                    Y(false);
                    return;
                }
                return;
            }
            if (j24Var == null || !this.e0) {
                return;
            }
            if ((this.W.c.k == 2 || j24Var.getAdapter() == w24Var) && !TextUtils.isEmpty(w24Var.w)) {
                w24Var.E(w24Var.w, true);
                return;
            }
            return;
        }
        e14 e14Var = this.E0;
        if (e14Var != null) {
            int childCount2 = e14Var.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt = e14Var.getChildAt(i7);
                if ((childAt instanceof v8b) || (childAt instanceof y7b)) {
                    childAt.invalidate();
                }
            }
        }
        if (j24Var != null) {
            j24Var.invalidate();
            int childCount3 = j24Var.getChildCount();
            for (int i8 = 0; i8 < childCount3; i8++) {
                View childAt2 = j24Var.getChildAt(i8);
                if (childAt2 instanceof f34) {
                    childAt2.invalidate();
                }
            }
        }
        ky3 ky3Var = this.C1;
        if (ky3Var != null) {
            ky3Var.c.invalidate();
        }
        e24 e24Var = this.q0;
        if (e24Var != null) {
            stb stbVar = e24Var.e;
            int childCount4 = stbVar.getChildCount();
            for (int i9 = 0; i9 < childCount4; i9++) {
                stbVar.getChildAt(i9).invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        S();
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.h) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (this.n.getVisibility() != 8 && !this.v0 && this.x0) {
            canvas.drawColor(yn2.o(-1, 25));
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        float R0 = gl.R0(this.q2);
        if (R0 > 0.0f) {
            int p1 = etb.p1(R0, y(etb.zf));
            int i = this.A2;
            GradientDrawable gradientDrawable = this.z2;
            if (i != p1) {
                gradientDrawable.setColors(new int[]{p1, etb.p1(0.66f, p1), yn2.o(p1, 0)});
                this.A2 = p1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.q2, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
        return drawChild;
    }

    public final void e(int i, int i2, boolean z) {
        if (i == 2 || w(i).L(0) == null) {
            return;
        }
        u14 u14Var = new u14(getContext(), i2);
        u14Var.a = !z ? 1 : 0;
        u(i).v0(u14Var);
    }

    public final void g(boolean z) {
        if (z) {
            X();
            return;
        }
        int size = this.k1.size();
        int size2 = this.l1.size();
        int i = this.d1;
        this.k1 = nv6.d0(i).j0(0, true);
        this.l1 = nv6.d0(i).j0(2, false);
        if (dgc.h(i).p()) {
            this.m1 = nv6.d0(i).j0(7, false);
        } else {
            this.m1 = new ArrayList();
        }
        for (int i2 = 0; i2 < this.l1.size(); i2++) {
            TLRPC.Document document = (TLRPC.Document) this.l1.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < this.k1.size()) {
                    TLRPC.Document document2 = (TLRPC.Document) this.k1.get(i3);
                    if (document2.dc_id == document.dc_id && document2.id == document.id) {
                        this.k1.remove(i3);
                        break;
                    }
                    i3++;
                }
            }
        }
        if (fg7.s1(i).M3()) {
            int i4 = 0;
            while (i4 < this.l1.size()) {
                if (z77.W3((TLRPC.Document) this.l1.get(i4))) {
                    this.l1.remove(i4);
                    i4--;
                }
                i4++;
            }
            int i5 = 0;
            while (i5 < this.k1.size()) {
                if (z77.W3((TLRPC.Document) this.k1.get(i5))) {
                    this.k1.remove(i5);
                    i5--;
                }
                i5++;
            }
        }
        if (size != this.k1.size() || size2 != this.l1.size()) {
            Y(false);
        }
        o34 o34Var = this.z0;
        if (o34Var != null) {
            o34Var.f();
        }
        l();
    }

    public int getCurrentPage() {
        return this.B1;
    }

    public ArrayList<k24> getEmojipacks() {
        ArrayList<k24> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.r1;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            k24 k24Var = (k24) arrayList2.get(i);
            boolean z = k24Var.g;
            ArrayList arrayList3 = this.q1;
            if ((!z && (k24Var.f || arrayList3.contains(Long.valueOf(k24Var.b.id)))) || (k24Var.g && !k24Var.f && !arrayList3.contains(Long.valueOf(k24Var.b.id)))) {
                arrayList.add(k24Var);
            }
            i++;
        }
    }

    public ArrayList<String> getRecentEmoji() {
        if (this.d2) {
            return yw3.i;
        }
        if (this.B2 == null) {
            this.B2 = new ArrayList();
        }
        if (yw3.i.size() != this.C2) {
            this.B2.clear();
            int i = 0;
            while (true) {
                ArrayList arrayList = yw3.i;
                if (i >= arrayList.size()) {
                    break;
                }
                if (!((String) arrayList.get(i)).startsWith("animated_")) {
                    this.B2.add((String) arrayList.get(i));
                }
                i++;
            }
            this.C2 = this.B2.size();
        }
        return this.B2;
    }

    public float getStickersExpandOffset() {
        j14 j14Var = this.C0;
        if (j14Var == null) {
            return 0.0f;
        }
        return j14Var.getExpandedOffset();
    }

    public final void h(boolean z) {
        x24 x24Var = this.u1;
        qm0 qm0Var = this.b;
        j24 j24Var = this.Q;
        w04 w04Var = this.W;
        if (x24Var != null && x24Var.z()) {
            zc9 L = j24Var.L(0);
            if (L == null) {
                w04Var.e(true, !z);
            } else {
                w04Var.e(L.a.getTop() < j24Var.getPaddingTop(), !z);
            }
            N(false, !z);
            w04Var.setTranslationY(qm0Var.e * gl.M(15.0f));
            return;
        }
        if (w04Var == null || j24Var == null) {
            return;
        }
        w04Var.setTranslationY((qm0Var.e * gl.M(15.0f)) + (j24Var.L(0) != null ? r0.a.getTop() : -this.c1));
        w04Var.e(false, !z);
        i(Math.round(this.J.getTranslationY()));
    }

    public final void i(int i) {
        ObjectAnimator objectAnimator = this.S0[1];
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            boolean z = false;
            zc9 L = this.Q.L(0);
            int M = gl.M(38.0f) + i;
            if (M > 0 && (L == null || L.a.getBottom() < M)) {
                z = true;
            }
            N(z, !this.L1);
        }
    }

    public final void j(int i, View view) {
        j24 j24Var;
        zc9 L;
        b24 b24Var = this.J;
        int[] iArr = this.R0;
        if (view == null) {
            iArr[1] = 0;
            b24Var.setTranslationY(0.0f);
            return;
        }
        if (view.getVisibility() != 0 || this.g0) {
            return;
        }
        x24 x24Var = this.u1;
        if (x24Var == null || !x24Var.z()) {
            if (i > 0 && (j24Var = this.Q) != null && j24Var.getVisibility() == 0 && (L = j24Var.L(0)) != null) {
                if (L.a.getTop() + (this.e0 ? this.c1 : 0) >= j24Var.getPaddingTop()) {
                    return;
                }
            }
            int i2 = iArr[1] - i;
            iArr[1] = i2;
            if (i2 > 0) {
                iArr[1] = 0;
            } else if (i2 < (-gl.M(108.0f))) {
                iArr[1] = -gl.M(108.0f);
            }
            b24Var.setTranslationY(Math.max(-gl.M(36.0f), iArr[1]));
        }
    }

    public final void k(boolean z) {
        c34 c34Var;
        int M0;
        z04 z04Var = this.i0;
        if (z04Var != null && (z04Var.getAdapter() instanceof b34)) {
            b34 b34Var = (b34) z04Var.getAdapter();
            if (!b34Var.s && b34Var.h == 0 && !b34Var.y.isEmpty() && (M0 = (c34Var = this.j0).M0()) != -1 && M0 > c34Var.A() - 5) {
                String str = b34Var.x;
                String str2 = b34Var.r;
                boolean z2 = b34Var.w;
                b34Var.F(str, str2, true, z2, z2);
            }
        }
        x24 x24Var = this.u1;
        b14 b14Var = this.p0;
        if (x24Var == null || !x24Var.z()) {
            if (b14Var == null || z04Var == null) {
                return;
            }
            b14Var.e(true, !z);
            return;
        }
        zc9 L = z04Var.L(0);
        if (L == null) {
            b14Var.e(true, !z);
        } else {
            b14Var.e(L.a.getTop() < z04Var.getPaddingTop(), !z);
        }
    }

    public final void l() {
        int K0;
        j14 j14Var = this.C0;
        if (j14Var == null || (K0 = this.F0.K0()) == -1) {
            return;
        }
        int i = this.H1;
        if (i <= 0 && (i = this.G1) <= 0) {
            i = this.F1;
        }
        j14Var.k(this.z0.F(K0), i);
    }

    public final void m(int i) {
        int K0;
        int K02;
        if (i == 0) {
            if (this.K0 || (K02 = this.F0.K0()) == -1 || this.E0 == null) {
                return;
            }
            int i2 = this.H1;
            if (i2 <= 0 && (i2 = this.G1) <= 0) {
                i2 = this.F1;
            }
            this.C0.k(this.z0.F(K02), i2);
            return;
        }
        if (i == 2) {
            cc9 adapter = this.i0.getAdapter();
            b34 b34Var = this.o0;
            if (adapter != b34Var || b34Var.J < 0 || this.t0 < 0 || this.s0 < 0 || (K0 = this.j0.K0()) == -1) {
                return;
            }
            this.q0.k(K0 >= b34Var.J ? this.t0 : this.s0, 0);
        }
    }

    public final void n(boolean z) {
        x24 x24Var = this.u1;
        qm0 qm0Var = this.a;
        e14 e14Var = this.E0;
        i14 i14Var = this.H0;
        if (x24Var != null && x24Var.z()) {
            zc9 L = e14Var.L(0);
            if (L == null) {
                i14Var.e(true, !z);
            } else {
                i14Var.e(L.a.getTop() < e14Var.getPaddingTop(), !z);
            }
            i14Var.setTranslationY(qm0Var.e * gl.M(15.0f));
            return;
        }
        if (i14Var == null || e14Var == null) {
            return;
        }
        i14Var.setTranslationY((qm0Var.e * gl.M(15.0f)) + (e14Var.L(0) != null ? r0.a.getTop() : -this.c1));
        i14Var.e(false, !z);
    }

    public final void o(int i, int i2) {
        zc9 L;
        if (i == 1) {
            j(i2, this.Q);
            return;
        }
        x24 x24Var = this.u1;
        if ((x24Var == null || !x24Var.z()) && !this.K0) {
            ub9 w = w(i);
            if (i2 <= 0 || w == null || w.getVisibility() != 0 || (L = w.L(0)) == null || L.a.getTop() + this.c1 < w.getPaddingTop()) {
                int[] iArr = this.R0;
                int i3 = iArr[i] - i2;
                iArr[i] = i3;
                if (i3 > 0) {
                    iArr[i] = 0;
                } else if (i3 < (-gl.M(288.0f))) {
                    iArr[i] = -gl.M(288.0f);
                }
                if (i == 0) {
                    Z();
                } else {
                    x(i).setTranslationY(Math.max(-gl.M(48.0f), iArr[i]));
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sda sdaVar = this.M2;
        if (sdaVar != null) {
            sdaVar.a();
            this.M2 = null;
        }
        sda sdaVar2 = (sda) new av0(or7.f(this.d1), this).b;
        sdaVar2.d(or7.l4);
        sdaVar2.b(or7.K2);
        sdaVar2.b(or7.r3);
        this.M2 = sdaVar2;
        if (this.z0 != null) {
            sdaVar2.b(or7.x0);
            sdaVar2.b(or7.X0);
            sdaVar2.b(or7.z0);
            sdaVar2.b(or7.B0);
            sdaVar2.b(or7.i5);
            gl.d3(new o04(this, (byte) 0));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ky3 ky3Var = this.C1;
        if (ky3Var != null && ky3Var.isShowing()) {
            ky3Var.dismiss();
        }
        vx2 e = vx2.e();
        if (e.l == this.h2) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.P1 != i5) {
            this.P1 = i5;
            C();
        }
        super.onLayout(z, i, i2, i3, i4);
        S();
        Z();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.L1 = true;
        boolean z = gl.E;
        View view = this.w;
        boolean z2 = this.e0;
        if (z || this.O1) {
            if (this.M1 != 1) {
                if (!this.L2) {
                    setOutlineProvider(this.N1);
                    setClipToOutline(true);
                    setElevation(gl.M(2.0f));
                }
                setBackgroundResource(R.drawable.smiles_popup);
                Drawable background = getBackground();
                int i3 = etb.zf;
                background.setColorFilter(new PorterDuffColorFilter(y(i3), PorterDuff.Mode.MULTIPLY));
                if (z2 && this.v0) {
                    view.setBackgroundColor(y(i3));
                }
                this.M1 = 1;
            }
        } else if (this.M1 != 0) {
            if (!this.L2) {
                setOutlineProvider(null);
                setClipToOutline(false);
                setElevation(0.0f);
            }
            if (this.v0) {
                int i4 = etb.zf;
                setBackgroundColor(y(i4));
                if (z2) {
                    view.setBackgroundColor(y(i4));
                }
            }
            this.M1 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
        this.L1 = false;
        setTranslationY(getTranslationY());
    }

    public final void p() {
        HashMap hashMap = yw3.a;
        fg7.d1().edit().putBoolean("filled_default", true).commit();
        yw3.h.clear();
        yw3.i.clear();
        yw3.r();
        this.S.F(false);
    }

    public final void q(long j, boolean z) {
        k34 k34Var;
        a86 a86Var;
        View view;
        View view2;
        int i;
        int i2;
        TLRPC.TL_messages_stickerSet p0;
        o34 o34Var;
        int E;
        AnimatorSet animatorSet = this.N0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.N0 = null;
        }
        int currentItem = this.h.getCurrentItem();
        int i3 = 2;
        if (currentItem == 2 && j != -1 && (p0 = nv6.d0(this.d1).p0(j)) != null && (E = (o34Var = this.z0).E(p0)) >= 0 && E < o34Var.b()) {
            G(E, gl.M(48.0f));
        }
        int i4 = 0;
        b34 b34Var = this.k0;
        if (b34Var != null) {
            b34Var.L = false;
        }
        int i5 = 0;
        while (i5 < 3) {
            View view3 = this.E0;
            View view4 = this.i0;
            b14 b14Var = this.p0;
            View view5 = this.Q;
            if (i5 == 0) {
                k34Var = this.W;
                a86Var = this.R;
                view = this.J;
                view2 = view5;
            } else if (i5 == 1) {
                a86Var = this.j0;
                view = this.q0;
                view2 = view4;
                k34Var = b14Var;
            } else {
                k34Var = this.H0;
                a86Var = this.F0;
                view = this.C0;
                view2 = view3;
            }
            if (k34Var == null) {
                i2 = i4;
                i = i3;
            } else {
                int i6 = i4;
                j34 j34Var = k34Var.r;
                int i7 = i3;
                k34Var.d.setText("");
                if (j34Var != null) {
                    j34Var.O1(null);
                    j34Var.M1();
                }
                int i8 = this.c1;
                if (i5 == currentItem && z) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.N0 = animatorSet2;
                    Property property = View.TRANSLATION_Y;
                    if (view == null || i5 == 1) {
                        float[] fArr = new float[1];
                        fArr[i6] = gl.M(36.0f) - i8;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                        Animator[] animatorArr = new Animator[1];
                        animatorArr[i6] = ofFloat;
                        animatorSet2.playTogether(animatorArr);
                    } else {
                        float[] fArr2 = new float[1];
                        fArr2[i6] = 0.0f;
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr2);
                        float[] fArr3 = new float[1];
                        fArr3[i6] = gl.M(36.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr3);
                        float[] fArr4 = new float[1];
                        fArr4[i6] = gl.M(36.0f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(k34Var, (Property<k34, Float>) property, fArr4);
                        Animator[] animatorArr2 = new Animator[3];
                        animatorArr2[i6] = ofFloat2;
                        animatorArr2[1] = ofFloat3;
                        animatorArr2[i7] = ofFloat4;
                        animatorSet2.playTogether(animatorArr2);
                    }
                    this.N0.setDuration(200L);
                    this.N0.setInterpolator(q53.h);
                    this.N0.addListener(new i8(this, a86Var, view2, (byte) 6));
                    this.N0.start();
                    i2 = i6;
                    i = i7;
                } else {
                    if (k34Var != b14Var) {
                        k34Var.setTranslationY(gl.M(36.0f) - i8);
                    }
                    i = i7;
                    if (view != null && i5 != i) {
                        view.setTranslationY(0.0f);
                    }
                    if (view2 == view3) {
                        i2 = i6;
                        view2.setPadding(i2, gl.M(36.0f), i2, gl.M(44.0f) + this.q2);
                    } else {
                        i2 = i6;
                        if (view2 == view4) {
                            view2.setPadding(i2, gl.M(40.0f), i2, gl.M(44.0f) + this.q2);
                        } else {
                            if (view2 == view5) {
                                view2.setPadding(gl.M(5.0f), gl.M(36.0f), gl.M(5.0f), gl.M(44.0f) + this.q2);
                            }
                            i2 = 0;
                        }
                    }
                    a86Var.g1(i2, i2);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        int i9 = i4;
        if (z) {
            return;
        }
        this.u1.j(i9);
    }

    public final void r(boolean z) {
        q(-1L, z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.L1) {
            return;
        }
        super.requestLayout();
    }

    public final void s(boolean z) {
        o34 o34Var;
        boolean z2 = this.T2;
        this.T2 = z;
        if (!z2 || z) {
            return;
        }
        int i = this.B1;
        if (i == 0) {
            g24 g24Var = this.S;
            if (g24Var != null) {
                g24Var.F(false);
                return;
            }
            return;
        }
        if (i == 1) {
            b34 b34Var = this.o0;
            if (b34Var != null) {
                b34Var.f();
                return;
            }
            return;
        }
        if (i != 2 || (o34Var = this.z0) == null) {
            return;
        }
        o34Var.f();
    }

    public void setBlurredBackgroundDrawableFactory(wl0 wl0Var) {
        atb atbVar = this.a2;
        m14 m14Var = this.y;
        if (m14Var != null) {
            ul0 c = wl0Var.c(m14Var, null, false);
            c.q(izd.e(atbVar));
            c.s(gl.M(18.0f));
            c.r(gl.M(6.0f));
            m14Var.setBackground(c);
        }
        ImageView imageView = this.F;
        if (imageView != null) {
            ul0 c2 = wl0Var.c(imageView, null, false);
            c2.q(izd.e(atbVar));
            c2.s(gl.M(18.0f));
            c2.r(gl.M(6.0f));
            imageView.setBackground(c2);
        }
        gz7 gz7Var = this.x;
        if (gz7Var != null) {
            ul0 c3 = wl0Var.c(gz7Var, null, false);
            c3.q(izd.e(atbVar));
            c3.s(gl.M(18.0f));
            c3.r(gl.M(6.0f));
            gz7Var.setBackground(c3);
        }
        ImageView imageView2 = this.E;
        if (imageView2 != null) {
            ul0 c4 = wl0Var.c(imageView2, null, false);
            c4.q(izd.e(atbVar));
            c4.s(gl.M(18.0f));
            c4.r(gl.M(6.0f));
            imageView2.setBackground(c4);
        }
    }

    public void setBottomInset(int i) {
        if (this.q2 != i) {
            this.q2 = i;
            f(i, this.L);
            f(i, this.N);
            f(gl.M(44.0f) + i, this.Q);
            f(gl.M(44.0f) + i, this.E0);
            f(gl.M(44.0f) + i, this.i0);
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-i);
            }
            S();
            invalidate();
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.K1 = chatFull;
        Y(false);
    }

    public void setDelegate(x24 x24Var) {
        this.u1 = x24Var;
    }

    public void setDragListener(d24 d24Var) {
        this.P0 = d24Var;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        i14 i14Var = this.H0;
        if (i14Var != null) {
            i14Var.d.setEnabled(z);
        }
        b14 b14Var = this.p0;
        if (b14Var != null) {
            b14Var.d.setEnabled(z);
        }
        w04 w04Var = this.W;
        if (w04Var != null) {
            w04Var.d.setEnabled(z);
        }
    }

    public void setForseMultiwindowLayout(boolean z) {
        this.O1 = z;
    }

    public void setShouldDrawBackground(boolean z) {
        if (this.v0 != z) {
            this.v0 = z;
            updateColors();
        }
    }

    public void setShowing(boolean z) {
        this.Q0 = z;
        Z();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        Z();
        S();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        boolean z = getVisibility() != i;
        super.setVisibility(i);
        if (z) {
            if (i != 8) {
                yw3.s();
                this.S.F(false);
                sda sdaVar = this.N2;
                int i2 = this.d1;
                if (sdaVar == null) {
                    sdaVar = (sda) new av0(or7.f(i2), this).b;
                    sdaVar.b(or7.x0);
                    this.N2 = sdaVar;
                }
                if (this.z0 != null) {
                    if (!this.O2) {
                        this.O2 = true;
                        sdaVar.b(or7.X0);
                    }
                    Y(false);
                    C();
                }
                g(true);
                g(false);
                nv6.d0(i2).Y0(true, true, false, 0);
                nv6.d0(i2).Y0(false, true, false, 0);
                nv6.d0(i2).Y0(false, true, false, 2);
            }
            p14 p14Var = this.U0;
            if (p14Var != null) {
                p14Var.a();
            }
        }
    }

    public final int t(float f) {
        return yn2.o(etb.v0(etb.Nl, this.a2), (int) (f * 255.0f));
    }

    public final r85 u(int i) {
        if (i == 0) {
            return this.F0;
        }
        if (i == 1) {
            return this.R;
        }
        if (i == 2) {
            return this.j0;
        }
        te6.i(nm9.j(i, "Unexpected argument: "));
        return null;
    }

    @Override // xsb
    public final void updateColors() {
        try {
            T();
            d25 d25Var = this.m2;
            if (d25Var != null) {
                d25Var.a(y(etb.d6));
            }
            gz7 gz7Var = this.x;
            if (gz7Var != null) {
                gz7Var.setIndicatorColor(yn2.o(y(etb.Gf), 20));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            n(false);
            float f3 = 1.0f - this.a.e;
            i14 i14Var = this.H0;
            i14Var.setAlpha(f3);
            i14Var.setVisibility(f3 > 0.0f ? 0 : 4);
            float f4 = 1.0f - f3;
            ar4 ar4Var = this.I0;
            ar4Var.setAlpha(f4);
            ar4Var.setTranslationY((-gl.M(15.0f)) * f3);
            ar4Var.setVisibility(f4 > 0.0f ? 0 : 4);
            rt rtVar = this.N;
            rtVar.setAlpha(f4);
            rtVar.setTranslationY(gl.M(30.0f) * f3);
            rtVar.setVisibility(f4 > 0.0f ? 0 : 4);
            S();
            this.y0.invalidate();
            return;
        }
        if (i == 1) {
            h(false);
            float f5 = 1.0f - this.b.e;
            w04 w04Var = this.W;
            w04Var.setAlpha(f5);
            w04Var.setVisibility(f5 > 0.0f ? 0 : 4);
            float f6 = 1.0f - f5;
            ar4 ar4Var2 = this.V;
            ar4Var2.setAlpha(f6);
            ar4Var2.setTranslationY((-gl.M(15.0f)) * f5);
            ar4Var2.setVisibility(f6 > 0.0f ? 0 : 4);
            rt rtVar2 = this.L;
            rtVar2.setAlpha(f6);
            rtVar2.setTranslationY(gl.M(30.0f) * f5);
            rtVar2.setVisibility(f6 > 0.0f ? 0 : 4);
            S();
            this.K.invalidate();
        }
    }

    public final ub9 w(int i) {
        if (i == 0) {
            return this.E0;
        }
        if (i == 1) {
            return this.Q;
        }
        if (i == 2) {
            return this.i0;
        }
        te6.i(nm9.j(i, "Unexpected argument: "));
        return null;
    }

    public final HorizontalScrollView x(int i) {
        if (i == 0) {
            return this.C0;
        }
        if (i == 1) {
            return this.J;
        }
        if (i == 2) {
            return this.q0;
        }
        te6.i(nm9.j(i, "Unexpected argument: "));
        return null;
    }

    public final int y(int i) {
        atb atbVar = this.a2;
        return atbVar != null ? atbVar.i(i) : etb.w0(null, i, false);
    }

    public final void z() {
        i14 i14Var = this.H0;
        if (i14Var != null) {
            i14Var.a();
        }
        b14 b14Var = this.p0;
        if (b14Var != null) {
            b14Var.a();
        }
        w04 w04Var = this.W;
        if (w04Var != null) {
            w04Var.a();
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
