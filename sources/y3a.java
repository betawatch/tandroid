// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class y3a extends FrameLayout implements ap7, hqb {
    public static String[] c2;
    public final SparseIntArray A0;
    public boolean A1;
    public final ArrayList B0;
    public String B1;
    public final ArrayList C0;
    public ArrayList C1;
    public boolean D0;
    public ArrayList D1;
    public int E;
    public final ArrayList E0;
    public ArrayList E1;
    public int F;
    public final ArrayList F0;
    public ArrayList F1;
    public int G;
    public final ArrayList G0;
    public ValueAnimator G1;
    public c3a H;
    public final ArrayList H0;
    public boolean H1;
    public w3a I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public b2a K1;
    public final HashSet L;
    public final ArrayList L0;
    public qz6 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public h3a P;
    public boolean P0;
    public int P1;
    public boolean Q;
    public Integer Q0;
    public int Q1;
    public boolean R;
    public boolean R0;
    public long R1;
    public boolean S;
    public List S0;
    public m2b S1;
    public final ArrayList T;
    public h3a T0;
    public final b2a T1;
    public boolean U;
    public boolean U0;
    public final b2a U1;
    public y2a V;
    public float V0;
    public n3a V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public vl X0;
    public ValueAnimator X1;
    public n2a Y0;
    public final on Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final kqb a1;
    public Integer a2;
    public int b;
    public final s2a b0;
    public float b1;
    public int c;
    public final b81 c0;
    public float c1;
    public int d;
    public final gz3[] d0;
    public final e d1;
    public int e;
    public gz3 e0;
    public final byte e1;
    public int f;
    public final q2a f0;
    public final w2a f1;
    public final p2a g0;
    public int g1;
    public int h;
    public final ot8 h0;
    public boolean h1;
    public final v2a i0;
    public boolean i1;
    public final l2a j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final st l0;
    public PorterDuffColorFilter l1;
    public final de0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final z62 o0;
    public int o1;
    public final View p0;
    public tl p1;
    public final x2a q0;
    public Rect q1;
    public int r;
    public final i3a r0;
    public View r1;
    public int s;
    public final m2a s0;
    public float s1;
    public final lx6 t0;
    public h3a t1;
    public final View u0;
    public Rect u1;
    public int v0;
    public final OvershootInterpolator v1;
    public int w;
    public final ArrayList w0;
    public ValueAnimator w1;
    public int x;
    public final SparseIntArray x0;
    public boolean x1;
    public int y;
    public final SparseIntArray y0;
    public boolean y1;
    public final SparseIntArray z0;
    public boolean z1;
    public static final List b2 = Arrays.asList("😖", "😫", "🫠", "😨", "❓");
    public static final boolean[] d2 = new boolean[4];
    public static final HashMap e2 = new HashMap();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x042a A[EDGE_INSN: B:169:0x042a->B:170:0x042a BREAK  A[LOOP:0: B:118:0x038d->B:153:0x041a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y3a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, kqb kqbVar, int i2, int i3) {
        super(context);
        int i4;
        float f;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        float f2;
        l2a l2aVar;
        float f3;
        int i10;
        boolean z3;
        Integer num2;
        boolean z4;
        Integer num3;
        boolean z5;
        int i11 = i;
        int i12 = i3;
        this.K = new HashSet();
        this.L = new HashSet();
        Paint paint = new Paint(1);
        this.M = paint;
        Paint paint2 = new Paint(1);
        this.N = paint2;
        this.T = new ArrayList();
        this.W = pdc.t0;
        this.d0 = new gz3[2];
        this.w0 = new ArrayList();
        this.x0 = new SparseIntArray();
        this.y0 = new SparseIntArray();
        this.z0 = new SparseIntArray();
        this.A0 = new SparseIntArray();
        this.B0 = new ArrayList();
        this.C0 = new ArrayList();
        this.D0 = false;
        this.E0 = new ArrayList();
        this.F0 = new ArrayList();
        this.G0 = new ArrayList();
        this.H0 = new ArrayList();
        this.I0 = new ArrayList();
        this.J0 = new ArrayList();
        this.K0 = new ArrayList();
        this.L0 = new ArrayList();
        this.M0 = new ArrayList();
        this.N0 = new ArrayList();
        this.O0 = false;
        this.P0 = false;
        this.R0 = true;
        this.W0 = new ImageReceiver(null);
        this.i1 = true;
        this.n1 = 1.0f;
        this.s1 = 1.0f;
        this.v1 = new OvershootInterpolator(2.0f);
        this.x1 = false;
        this.y1 = false;
        this.z1 = false;
        this.A1 = false;
        this.H1 = false;
        this.I1 = false;
        this.M1 = false;
        this.N1 = false;
        this.P1 = -1;
        this.Q1 = -1;
        this.R1 = -1L;
        this.T1 = new b2a(this, (byte) 3);
        this.U1 = new b2a(this, (byte) 4);
        this.Y1 = new on(null);
        this.Z1 = new Paint();
        this.a1 = kqbVar;
        this.a0 = i11;
        this.O0 = z;
        this.d1 = eVar;
        SharedPreferences e1 = ce7.e1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.P0 = e1.getInt(sb.toString(), 0) < 3;
        this.g1 = i12;
        this.m1 = i12 == pqb.v0(pqb.v6, kqbVar);
        paint.setColor(pqb.v0(pqb.i6, kqbVar));
        paint2.setColor(en2.o(i12, 30));
        this.l1 = new PorterDuffColorFilter(i12, PorterDuff.Mode.SRC_IN);
        this.Z0 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(bwe.b(num.intValue(), gl.M(26.0f), gl.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > gl.M(170.0f);
        setFocusableInTouchMode(true);
        byte b = 15;
        if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10 || i11 == 2 || i11 == 5 || i11 == 7) {
            this.e1 = i2;
            setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            setOnTouchListener(new a7(this, b));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.n0 = view;
            Drawable mutate = getResources().getDrawable(R.drawable.shadowed_bubble1).mutate();
            nrb.x(this, mutate, pqb.G8, kqbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, que.d(10, 10.0f, (m() ? 80 : 48) | 3, (valueOf.intValue() / gl.p) + (z6 ? -12 : 4), m() ? (byte) 0 : this.e1, 0.0f, m() ? this.e1 : (byte) 0));
        }
        b81 b81Var = new b81((Object) this, context, (Object) kqbVar, (byte) 17);
        this.c0 = b81Var;
        boolean z7 = i11 == 3 || i11 == 4;
        Integer num4 = valueOf;
        s2a s2aVar = new s2a(this, context, z7, z7, kqbVar, num4);
        Integer num5 = num4;
        kqb kqbVar2 = kqbVar;
        this.b0 = s2aVar;
        if (!z7) {
            s2aVar.setOutlineProvider(new t2a(this, num5));
            s2aVar.setClipToOutline(true);
            if (z7) {
                s2aVar.setElevation(2.0f);
            }
        }
        if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10 || i11 == 2 || i11 == 5 || i11 == 15) {
            s2aVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        }
        s2aVar.addView(b81Var, que.c(-1.0f, -1));
        if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 2) {
            i4 = 7;
        } else {
            i4 = 7;
            if (i11 != 7) {
                f = 0.0f;
                addView(s2aVar, que.d(-1, -1.0f, ep7.D1, 0.0f, f, 0.0f, !m() ? this.e1 + 6 : 0.0f));
                if (num5 == null) {
                    i6 = 14;
                    z62 z62Var = new z62(context, (byte) 24);
                    this.o0 = z62Var;
                    Drawable drawable = getResources().getDrawable(R.drawable.shadowed_bubble2_half);
                    nrb.x(this, drawable, pqb.G8, kqbVar2, PorterDuff.Mode.MULTIPLY);
                    z62Var.setBackground(drawable);
                    i5 = 3;
                    addView(z62Var, que.d(17, 9.0f, (m() ? 80 : 48) | 3, (num5.intValue() / gl.p) + (z6 ? -25 : 10), m() ? 0.0f : this.e1 + 5, 0.0f, m() ? this.e1 + 14 : 0.0f));
                } else {
                    i5 = 3;
                    i6 = 14;
                }
                boolean z8 = (eVar != null || i11 == i5 || i11 == 6 || i11 == 5 || i11 == i4 || i11 == 4 || i11 == 9 || i11 == 10 || !z2) ? false : true;
                i7 = 0;
                while (true) {
                    if (i7 < 2) {
                        break;
                    }
                    Integer num6 = num5;
                    if (i11 != 4) {
                        num2 = num6;
                        z4 = true;
                    } else {
                        num2 = num6;
                        z4 = false;
                    }
                    if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10) {
                        num3 = num2;
                        z5 = true;
                    } else {
                        num3 = num2;
                        z5 = false;
                    }
                    Integer num7 = num3;
                    int i13 = i7;
                    kqb kqbVar3 = kqbVar2;
                    int i14 = i11;
                    int i15 = i6;
                    u2a u2aVar = new u2a(this, context, kqbVar3, z4, z5, i14, z8 ? new ep9(this, eVar, (byte) 23) : null, i12, i);
                    dz3 dz3Var = u2aVar.y;
                    if (dz3Var != null) {
                        dz3Var.setOnLongClickListener(new ys(this, (byte) 15));
                    }
                    u2aVar.U = false;
                    if (i14 == 4) {
                        u2aVar.setAnimatedEmojiCacheType(13);
                    } else {
                        u2aVar.setAnimatedEmojiCacheType((i14 == 0 || i14 == 12 || i14 == 2) ? 6 : 5);
                    }
                    u2aVar.O = num7 == null;
                    u2aVar.setPaddingLeft(i14 == 6 ? 10.0f : 5.0f);
                    if (i14 != i15 && i14 != 8 && i14 != 13) {
                        this.b0.addView(u2aVar, que.c(36.0f, -1));
                    }
                    this.d0[i13] = u2aVar;
                    i12 = i3;
                    i11 = i14;
                    i6 = i15;
                    kqbVar2 = kqbVar3;
                    i7 = i13 + 1;
                    num5 = num7;
                }
                Integer num8 = num5;
                kqb kqbVar4 = kqbVar2;
                i8 = i11;
                i9 = i6;
                gz3[] gz3VarArr = this.d0;
                this.e0 = gz3VarArr[0];
                gz3VarArr[1].setVisibility(8);
                q2a q2aVar = new q2a(context, num8, (byte) 1);
                this.f0 = q2aVar;
                nrb.h(pqb.d7, kqbVar4, q2aVar);
                if (i8 != i9 || i8 == 8 || i8 == 13) {
                    f2 = 1.0f;
                } else {
                    f2 = 1.0f;
                    this.b0.addView(q2aVar, que.d(-1, 1.0f / gl.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
                }
                gl.U3(q2aVar, true, f2, true, false);
                v2a v2aVar = new v2a(this, context, i8);
                this.i0 = v2aVar;
                w2a w2aVar = new w2a();
                this.f1 = w2aVar;
                w2aVar.c = (short) 220;
                w2aVar.e = (short) 260;
                w2aVar.f = (short) 160;
                w2aVar.g = (short) 160;
                w2aVar.m = false;
                t43 t43Var = t43.h;
                w2aVar.i = t43Var;
                w2aVar.C = false;
                v2aVar.setItemAnimator(w2aVar);
                v2aVar.setPadding(gl.M(5.0f), gl.M(2.0f), gl.M(5.0f), gl.M(38.0f));
                x2a x2aVar = new x2a(this);
                this.q0 = x2aVar;
                v2aVar.setAdapter(x2aVar);
                m2a m2aVar = new m2a(this, (byte) 1);
                this.s0 = m2aVar;
                v2aVar.setLayoutManager(m2aVar);
                m2aVar.O = new k2a(this, (byte) 0);
                ot8 ot8Var = new ot8(context, (byte) 6);
                this.h0 = ot8Var;
                st stVar = new st(this, context);
                this.l0 = stVar;
                stVar.addView(v2aVar, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                ot8Var.addView(stVar, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                l2aVar = new l2a(this, context);
                this.j0 = l2aVar;
                if (l2aVar.getItemAnimator() == null) {
                    f3 = 38.0f;
                    l2aVar.getItemAnimator().n(180L);
                    l2aVar.getItemAnimator().i = t43Var;
                } else {
                    f3 = 38.0f;
                }
                TextView textView = new TextView(context);
                if (i8 != 4) {
                    textView.setText(sc6.M0(2131747935, null));
                } else if (i8 == 0 || i8 == 13 || i8 == 12 || i8 == 11 || i8 == 9 || i8 == 10) {
                    textView.setText(sc6.M0(2131747936, null));
                } else if (i8 == 1 || i8 == 2) {
                    textView.setText(sc6.M0(2131747897, null));
                } else if (i8 == i9) {
                    textView.setText(sc6.M0(2131747937, null));
                } else {
                    textView.setText(sc6.M0(2131747926, null));
                }
                textView.setTextSize(1, 14.0f);
                nrb.X(textView, pqb.Df, kqbVar4);
                de0 de0Var = new de0(context);
                this.m0 = de0Var;
                FrameLayout frameLayout = new FrameLayout(context);
                this.k0 = frameLayout;
                float f4 = f2;
                frameLayout.addView(de0Var, que.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, que.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
                frameLayout.setVisibility(8);
                frameLayout.setAlpha(0.0f);
                ot8Var.addView(frameLayout, que.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
                l2aVar.setPadding(gl.M(5.0f), gl.M(54.0f), gl.M(5.0f), gl.M(f3));
                i3a i3aVar = new i3a(this);
                this.r0 = i3aVar;
                l2aVar.setAdapter(i3aVar);
                m2a m2aVar2 = new m2a(this, (byte) 0);
                l2aVar.setLayoutManager(m2aVar2);
                m2aVar2.O = new k2a(this, (byte) 1);
                l2aVar.setVisibility(8);
                ot8Var.addView(l2aVar, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                this.b0.addView(ot8Var, que.d(-1, -1.0f, 48, 0.0f, (i8 != 8 || i8 == 13 || i8 == i9) ? 0.0f : (f4 / gl.p) + 36.0f, 0.0f, 0.0f));
                lx6 lx6Var = new lx6(v2aVar, m2aVar);
                this.t0 = lx6Var;
                lx6Var.r = new iw3(this, (byte) 2);
                lx6Var.n = new c2a(this);
                o2a o2aVar = new o2a(this, i8, context, kqbVar4, num);
                v2aVar.X0 = o2aVar;
                pv4 pv4Var = (pv4) v2aVar.L1.b;
                pv4Var.t = true;
                pv4Var.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
                l2aVar.X0 = o2aVar;
                pv4 pv4Var2 = (pv4) l2aVar.L1.b;
                pv4Var2.t = true;
                pv4Var2.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
                fy9 fy9Var = new fy9(this, i8, (byte) 1);
                v2aVar.setOnItemClickListener(fy9Var);
                l2aVar.setOnItemClickListener(fy9Var);
                p2a p2aVar = new p2a(this, context, z2);
                this.g0 = p2aVar;
                p2aVar.setTranslationY(-gl.M(52.0f));
                p2aVar.setVisibility(4);
                ot8Var.addView(p2aVar, que.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
                q2a q2aVar2 = new q2a(context, num8, (byte) 0);
                Drawable drawable2 = getResources().getDrawable(R.drawable.gradient_top);
                int i16 = pqb.G8;
                jrb K = nrb.K(0.8f, i16);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                nrb.k(q2aVar2, drawable2, K.a, -1, 2, K.d, kqbVar, mode);
                q2aVar2.setBackground(drawable2);
                q2aVar2.setAlpha(0.0f);
                this.b0.addView(q2aVar2, que.d(-1, 20.0f, 55, 0.0f, (f4 / gl.p) + 36.0f, 0.0f, 0.0f));
                View view2 = new View(context);
                this.p0 = view2;
                Drawable drawable3 = getResources().getDrawable(R.drawable.gradient_bottom);
                nrb.x(this, drawable3, i16, kqbVar, mode);
                if (i == i9) {
                    view2.setBackground(drawable3);
                }
                view2.setAlpha(0.0f);
                this.b0.addView(view2, que.e(-1, 20, 87));
                View view3 = new View(context);
                this.u0 = view3;
                view3.setAlpha(0.0f);
                view3.setBackgroundColor(-16777216);
                this.b0.addView(view3, que.c(-1.0f, -1));
                int i17 = this.W;
                ot6.d0(i17);
                ot6.d0(i17).D(5);
                if (i != i9) {
                    ce7.s1(this.W).E0();
                } else if (i == 1 || i == 11 || i == 2 || i == 6 || i == 13) {
                    ot6.d0(i17).C();
                } else if (i == 9 || i == 10) {
                    if (ce7.s1(i17).Y3.getBoolean("resetemojipacks", true)) {
                        ot6.d0(i17).c1(5, false, false);
                        ce7.s1(i17).Y3.edit().putBoolean("resetemojipacks", false).commit();
                    }
                    ot6.d0(i17).N(2, false);
                    ot6.d0(i17).a1();
                    ot6.d0(i17).n0(new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), false);
                } else if (i == 0 || i == 12) {
                    ot6.d0(i17).N(0, true);
                    ot6.d0(i17).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
                } else if (i == 3) {
                    ot6.d0(i17).x();
                } else if (i == 4) {
                    ot6.d0(i17).Y0(false, true, false, 0);
                    ot6.d0(i17).D(0);
                }
                this.W0.m0(7);
                i10 = this.a0;
                if (i10 != 3 || i10 == 4 || i10 == 6) {
                    z3 = true;
                } else {
                    bx2 bx2Var = ho5.z().p;
                    if (((CountDownLatch) bx2Var.c) == null) {
                        z3 = true;
                        bx2Var.c = new CountDownLatch(1);
                    } else {
                        z3 = true;
                    }
                    qj5.g = z3;
                }
                B(z3, false, z3);
            }
        }
        f = this.e1 + 6;
        addView(s2aVar, que.d(-1, -1.0f, ep7.D1, 0.0f, f, 0.0f, !m() ? this.e1 + 6 : 0.0f));
        if (num5 == null) {
        }
        if (eVar != null) {
        }
        i7 = 0;
        while (true) {
            if (i7 < 2) {
            }
            this.d0[i13] = u2aVar;
            i12 = i3;
            i11 = i14;
            i6 = i15;
            kqbVar2 = kqbVar3;
            i7 = i13 + 1;
            num5 = num7;
        }
        Integer num82 = num5;
        kqb kqbVar42 = kqbVar2;
        i8 = i11;
        i9 = i6;
        gz3[] gz3VarArr2 = this.d0;
        this.e0 = gz3VarArr2[0];
        gz3VarArr2[1].setVisibility(8);
        q2a q2aVar3 = new q2a(context, num82, (byte) 1);
        this.f0 = q2aVar3;
        nrb.h(pqb.d7, kqbVar42, q2aVar3);
        if (i8 != i9) {
        }
        f2 = 1.0f;
        gl.U3(q2aVar3, true, f2, true, false);
        v2a v2aVar2 = new v2a(this, context, i8);
        this.i0 = v2aVar2;
        w2a w2aVar2 = new w2a();
        this.f1 = w2aVar2;
        w2aVar2.c = (short) 220;
        w2aVar2.e = (short) 260;
        w2aVar2.f = (short) 160;
        w2aVar2.g = (short) 160;
        w2aVar2.m = false;
        t43 t43Var2 = t43.h;
        w2aVar2.i = t43Var2;
        w2aVar2.C = false;
        v2aVar2.setItemAnimator(w2aVar2);
        v2aVar2.setPadding(gl.M(5.0f), gl.M(2.0f), gl.M(5.0f), gl.M(38.0f));
        x2a x2aVar2 = new x2a(this);
        this.q0 = x2aVar2;
        v2aVar2.setAdapter(x2aVar2);
        m2a m2aVar3 = new m2a(this, (byte) 1);
        this.s0 = m2aVar3;
        v2aVar2.setLayoutManager(m2aVar3);
        m2aVar3.O = new k2a(this, (byte) 0);
        ot8 ot8Var2 = new ot8(context, (byte) 6);
        this.h0 = ot8Var2;
        st stVar2 = new st(this, context);
        this.l0 = stVar2;
        stVar2.addView(v2aVar2, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ot8Var2.addView(stVar2, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        l2aVar = new l2a(this, context);
        this.j0 = l2aVar;
        if (l2aVar.getItemAnimator() == null) {
        }
        TextView textView2 = new TextView(context);
        if (i8 != 4) {
        }
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, pqb.Df, kqbVar42);
        de0 de0Var2 = new de0(context);
        this.m0 = de0Var2;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k0 = frameLayout2;
        float f42 = f2;
        frameLayout2.addView(de0Var2, que.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout2.addView(textView2, que.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        frameLayout2.setAlpha(0.0f);
        ot8Var2.addView(frameLayout2, que.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        l2aVar.setPadding(gl.M(5.0f), gl.M(54.0f), gl.M(5.0f), gl.M(f3));
        i3a i3aVar2 = new i3a(this);
        this.r0 = i3aVar2;
        l2aVar.setAdapter(i3aVar2);
        m2a m2aVar22 = new m2a(this, (byte) 0);
        l2aVar.setLayoutManager(m2aVar22);
        m2aVar22.O = new k2a(this, (byte) 1);
        l2aVar.setVisibility(8);
        ot8Var2.addView(l2aVar, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.addView(ot8Var2, que.d(-1, -1.0f, 48, 0.0f, (i8 != 8 || i8 == 13 || i8 == i9) ? 0.0f : (f42 / gl.p) + 36.0f, 0.0f, 0.0f));
        lx6 lx6Var2 = new lx6(v2aVar2, m2aVar3);
        this.t0 = lx6Var2;
        lx6Var2.r = new iw3(this, (byte) 2);
        lx6Var2.n = new c2a(this);
        o2a o2aVar2 = new o2a(this, i8, context, kqbVar42, num);
        v2aVar2.X0 = o2aVar2;
        pv4 pv4Var3 = (pv4) v2aVar2.L1.b;
        pv4Var3.t = true;
        pv4Var3.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        l2aVar.X0 = o2aVar2;
        pv4 pv4Var22 = (pv4) l2aVar.L1.b;
        pv4Var22.t = true;
        pv4Var22.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        fy9 fy9Var2 = new fy9(this, i8, (byte) 1);
        v2aVar2.setOnItemClickListener(fy9Var2);
        l2aVar.setOnItemClickListener(fy9Var2);
        p2a p2aVar2 = new p2a(this, context, z2);
        this.g0 = p2aVar2;
        p2aVar2.setTranslationY(-gl.M(52.0f));
        p2aVar2.setVisibility(4);
        ot8Var2.addView(p2aVar2, que.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        q2a q2aVar22 = new q2a(context, num82, (byte) 0);
        Drawable drawable22 = getResources().getDrawable(R.drawable.gradient_top);
        int i162 = pqb.G8;
        jrb K2 = nrb.K(0.8f, i162);
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        nrb.k(q2aVar22, drawable22, K2.a, -1, 2, K2.d, kqbVar, mode2);
        q2aVar22.setBackground(drawable22);
        q2aVar22.setAlpha(0.0f);
        this.b0.addView(q2aVar22, que.d(-1, 20.0f, 55, 0.0f, (f42 / gl.p) + 36.0f, 0.0f, 0.0f));
        View view22 = new View(context);
        this.p0 = view22;
        Drawable drawable32 = getResources().getDrawable(R.drawable.gradient_bottom);
        nrb.x(this, drawable32, i162, kqbVar, mode2);
        if (i == i9) {
        }
        view22.setAlpha(0.0f);
        this.b0.addView(view22, que.e(-1, 20, 87));
        View view32 = new View(context);
        this.u0 = view32;
        view32.setAlpha(0.0f);
        view32.setBackgroundColor(-16777216);
        this.b0.addView(view32, que.c(-1.0f, -1));
        int i172 = this.W;
        ot6.d0(i172);
        ot6.d0(i172).D(5);
        if (i != i9) {
        }
        this.W0.m0(7);
        i10 = this.a0;
        if (i10 != 3) {
        }
        z3 = true;
        B(z3, false, z3);
    }

    public static void D(int i, de0 de0Var) {
        List list;
        io5 b;
        String str;
        if (de0Var != null) {
            ArrayList arrayList = new ArrayList(ot6.d0(i).t0[1]);
            Collections.shuffle(arrayList);
            int round = (int) Math.round(Math.random() * 10.0d);
            TLRPC.Document document = null;
            int i2 = 0;
            while (true) {
                int size = arrayList.size();
                list = b2;
                if (i2 >= size) {
                    break;
                }
                if ((arrayList.get(i2) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(y57.V(document2, null, null))) {
                            int i4 = round - 1;
                            if (round <= 0) {
                                round = i4;
                                document = document2;
                                break;
                            } else {
                                round = i4;
                                document = document2;
                            }
                        }
                        i3++;
                    }
                }
                if (document != null && round <= 0) {
                    break;
                } else {
                    i2++;
                }
            }
            if (document == null || round > 0) {
                ArrayList arrayList3 = new ArrayList(ot6.d0(i).t0(5));
                Collections.shuffle(arrayList3);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    if (arrayList3.get(i5) != null && ((TLRPC.TL_messages_stickerSet) arrayList3.get(i5)).documents != null) {
                        ArrayList arrayList4 = new ArrayList(((TLRPC.TL_messages_stickerSet) arrayList3.get(i5)).documents);
                        Collections.shuffle(arrayList4);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList4.size()) {
                                break;
                            }
                            TLRPC.Document document3 = (TLRPC.Document) arrayList4.get(i6);
                            if (document3 != null && list.contains(y57.V(document3, null, null))) {
                                int i7 = round - 1;
                                if (round <= 0) {
                                    round = i7;
                                    document = document3;
                                    break;
                                } else {
                                    round = i7;
                                    document = document3;
                                }
                            }
                            i6++;
                        }
                    }
                    if (document != null && round <= 0) {
                        break;
                    }
                }
            }
            if (document != null) {
                wib d = vp3.d(document.thumbs, pqb.m6, 0.2f, false);
                TLRPC.PhotoSize x = tc4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = io5.b(document);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && y57.K2(document, false)) {
                        d.e = 512;
                        d.f = 512;
                    }
                    b = io5.b(document);
                    str = "36_36";
                }
                de0Var.setLayerNum(7);
                de0Var.setRoundRadius(gl.M(4.0f));
                de0Var.k(b, str, io5.c(x, document), "36_36", d, document);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCacheType() {
        int i = 13;
        int i2 = this.a0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return vl.f();
            }
            if (i2 != 3 && i2 != 4) {
                i = 2;
                if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10 && i2 != 2) {
                    return 3;
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable getPremiumStar() {
        Drawable e;
        if (this.k1 == null) {
            int i = this.a0;
            if (i == 5 || i == 9 || i == 10 || i == 7) {
                e = b00.e(a.b, R.drawable.msg_filled_blocked);
                this.k1 = e;
            } else {
                e = b00.e(a.b, R.drawable.msg_settings_premium);
                this.k1 = e;
            }
            e.setColorFilter(this.l1);
        }
        return this.k1;
    }

    public static ArrayList i(ArrayList arrayList, HashSet hashSet) {
        if (hashSet == null) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
            if (document == null || hashSet.contains(Long.valueOf(document.id))) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        return arrayList;
    }

    public static TLRPC.Document j(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, String str) {
        long j;
        if (tL_messages_stickerSet == null) {
            return null;
        }
        String c = yv3.c(str);
        int i = 0;
        while (true) {
            if (i >= tL_messages_stickerSet.packs.size()) {
                j = 0;
                break;
            }
            if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(yv3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
                j = tL_messages_stickerSet.packs.get(i).documents.get(0).longValue();
                break;
            }
            i++;
        }
        if (j == 0) {
            return null;
        }
        for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static void s(int i) {
        boolean[] zArr = d2;
        if (zArr[i]) {
            return;
        }
        ot6.d0(i);
        zArr[i] = true;
        ot6.d0(i).D(5);
        ot6.d0(i).N(0, true);
        ot6.d0(i).C();
        ot6.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        ot6.d0(i).R();
        ot6.d0(i).x();
        i5b.F3.c(i, 1, new og3(i, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigReactionAnimatedEmoji(vl vlVar) {
        vl vlVar2;
        if (!this.J || (vlVar2 = this.X0) == vlVar) {
            return;
        }
        if (vlVar2 != null) {
            vlVar2.o(this);
        }
        this.X0 = vlVar;
        if (vlVar != null) {
            vlVar.setColorFilter(this.l1);
            this.X0.b(this);
        }
    }

    public final void A(Long l) {
        this.L.remove(l);
        v2a v2aVar = this.i0;
        if (v2aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < v2aVar.getChildCount(); i2++) {
                if (v2aVar.getChildAt(i2) instanceof h3a) {
                    h3a h3aVar = (h3a) v2aVar.getChildAt(i2);
                    gm gmVar = h3aVar.e;
                    if (gmVar == null || gmVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = h3aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            h3aVar.f();
                        }
                    } else {
                        h3aVar.f();
                    }
                    z = true;
                }
            }
            v2aVar.invalidate();
            if (z) {
                return;
            }
            while (true) {
                ArrayList arrayList = this.w0;
                if (i >= arrayList.size()) {
                    return;
                }
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (longValue == (l.longValue() * 13) + 62425 || longValue == (l.longValue() * 13) + 3212) {
                    break;
                } else {
                    i++;
                }
            }
            x2a x2aVar = this.q0;
            if (x2aVar != null) {
                x2aVar.g(i);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x00ba, code lost:
    
        if (r12 == 4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x086f, code lost:
    
        if (r8.set.channel_emoji_status != false) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x085c, code lost:
    
        if (r9 == false) goto L393;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0459 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x04e8 A[LOOP:5: B:123:0x04e2->B:125:0x04e8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x09da  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0b4c  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0b5a  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0b73  */
    /* JADX WARN: Removed duplicated region for block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0b6b  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0b52  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x02e7 A[LOOP:30: B:536:0x02df->B:538:0x02e7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:543:0x030c A[LOOP:31: B:541:0x0306->B:543:0x030c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03ff A[LOOP:2: B:79:0x03f9->B:81:0x03ff, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0444  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(boolean z, boolean z2, boolean z3) {
        ArrayList arrayList;
        SparseIntArray sparseIntArray;
        SparseIntArray sparseIntArray2;
        boolean z4;
        ArrayList arrayList2;
        int i;
        TLRPC.TL_emojiList tL_emojiList;
        ArrayList<Long> arrayList3;
        int i2;
        int i3;
        int i4;
        TLRPC.TL_emojiList tL_emojiList2;
        HashSet hashSet;
        ArrayList arrayList4;
        ArrayList R;
        int i5;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList5;
        int size;
        int i9;
        long j;
        int i10;
        ArrayList arrayList6;
        int i11;
        v2a v2aVar;
        int i12;
        int i13;
        ArrayList arrayList7;
        HashSet hashSet2;
        SparseIntArray sparseIntArray3;
        ot6 ot6Var;
        int i14;
        ArrayList arrayList8;
        SparseIntArray sparseIntArray4;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList9;
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID;
        boolean z5;
        ArrayList arrayList10;
        SparseIntArray sparseIntArray5;
        SparseIntArray sparseIntArray6;
        int i15;
        SparseIntArray sparseIntArray7;
        SparseIntArray sparseIntArray8;
        TLRPC.StickerSet stickerSet2;
        boolean z6;
        ArrayList arrayList11;
        int i16;
        int i17;
        int i18;
        boolean z7;
        int i19;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList<Long> arrayList12;
        boolean z8 = !this.Q ? false : z2;
        int i20 = this.W;
        ot6 d0 = ot6.d0(i20);
        if (z || (arrayList = this.M0) == null) {
            arrayList = new ArrayList(d0.t0(this.R ? 0 : 5));
            this.M0 = arrayList;
        }
        ArrayList arrayList13 = new ArrayList(d0.t0[1]);
        ArrayList arrayList14 = this.w0;
        ArrayList arrayList15 = new ArrayList(arrayList14);
        this.v0 = 0;
        this.f = -1;
        this.b = -1;
        this.r = -1;
        this.s = -1;
        this.c = -1;
        this.h = -1;
        this.n = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.G = -1;
        ArrayList arrayList16 = this.E0;
        arrayList16.clear();
        this.L0.clear();
        ArrayList arrayList17 = this.I0;
        arrayList17.clear();
        ArrayList arrayList18 = this.J0;
        arrayList18.clear();
        ArrayList arrayList19 = this.N0;
        arrayList19.clear();
        SparseIntArray sparseIntArray9 = this.x0;
        sparseIntArray9.clear();
        SparseIntArray sparseIntArray10 = this.y0;
        sparseIntArray10.clear();
        SparseIntArray sparseIntArray11 = this.z0;
        sparseIntArray11.clear();
        arrayList14.clear();
        boolean z9 = z8;
        SparseIntArray sparseIntArray12 = this.A0;
        sparseIntArray12.clear();
        ot6 ot6Var2 = d0;
        this.T.clear();
        ArrayList arrayList20 = this.G0;
        arrayList20.clear();
        ArrayList arrayList21 = this.H0;
        arrayList21.clear();
        SparseIntArray sparseIntArray13 = sparseIntArray12;
        ArrayList arrayList22 = this.F0;
        arrayList22.clear();
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList23 = arrayList13;
        int i21 = this.a0;
        if (isEmpty) {
            sparseIntArray = sparseIntArray10;
        } else {
            sparseIntArray = sparseIntArray10;
        }
        if (i21 != 5 && i21 != 7 && i21 != 8) {
            int i22 = this.v0;
            sparseIntArray2 = sparseIntArray9;
            this.v0 = i22 + 1;
            this.a = i22;
            arrayList14.add(9L);
            z4 = this.O0;
            if (i21 != 5 || i21 == 7) {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                if (i != 0) {
                    this.v0++;
                    arrayList14.add(2L);
                }
                tL_emojiList = ot6.d0(i20).O1;
                if (tL_emojiList != null && (arrayList3 = tL_emojiList.document_id) != null && !arrayList3.isEmpty()) {
                    i2 = 0;
                    while (i2 < tL_emojiList.document_id.size()) {
                        arrayList16.add(new gm(tL_emojiList.document_id.get(i2).longValue(), (Paint.FontMetricsInt) null));
                        i2++;
                        tL_emojiList = tL_emojiList;
                    }
                    for (i3 = 0; i3 < arrayList16.size(); i3++) {
                        arrayList14.add(Long.valueOf((((gm) arrayList16.get(i3)).getDocumentId() * 13) + 43223));
                        this.v0++;
                    }
                }
            } else if (i21 != 4) {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                if (i21 == 6) {
                    if (i != 0) {
                        this.v0++;
                        arrayList14.add(2L);
                    }
                    ArrayList arrayList24 = ot6.d0(i20).n;
                    for (int i23 = 0; i23 < arrayList24.size(); i23++) {
                        arrayList20.add(((TLRPC.TL_availableReaction) arrayList24.get(i23)).activate_animation);
                    }
                    int i24 = 0;
                    while (i24 < arrayList20.size()) {
                        arrayList14.add(Long.valueOf((((TLRPC.Document) arrayList20.get(i24)).id * 13) + 62425));
                        this.v0++;
                        i24++;
                        arrayList20 = arrayList20;
                    }
                } else if (i21 == 3) {
                    int i25 = this.v0;
                    this.v0 = i25 + 1;
                    this.y = i25;
                    arrayList14.add(12L);
                    int i26 = this.v0;
                    this.v0 = i26 + 1;
                    this.x = i26;
                    arrayList14.add(7L);
                    String str = pdc.h(i20).f0;
                    if (str != null) {
                        TLRPC.TL_messages_stickerSet q0 = ot6.d0(i20).q0(str);
                        tL_messages_stickerSet = q0 == null ? ot6.d0(i20).o0(str) : q0;
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    if (tL_messages_stickerSet != null) {
                        if (i != 0) {
                            this.v0++;
                            arrayList14.add(2L);
                        }
                        ArrayList<TLRPC.Document> arrayList25 = tL_messages_stickerSet.documents;
                        if (arrayList25 != null && !arrayList25.isEmpty()) {
                            int i27 = 0;
                            while (i27 < tL_messages_stickerSet.documents.size()) {
                                arrayList16.add(new gm(tL_messages_stickerSet.documents.get(i27), (Paint.FontMetricsInt) null));
                                i27++;
                                tL_messages_stickerSet = tL_messages_stickerSet;
                            }
                        }
                        for (int i28 = 0; i28 < arrayList16.size(); i28++) {
                            arrayList14.add(Long.valueOf((((gm) arrayList16.get(i28)).getDocumentId() * 13) + 43223));
                            this.v0++;
                        }
                    }
                }
            } else if (this.R) {
                arrayList20.addAll(ot6.d0(i20).g0[0]);
                i = z4 ? 1 : 0;
                int i29 = 0;
                while (i29 < arrayList20.size()) {
                    arrayList14.add(Long.valueOf((((TLRPC.Document) arrayList20.get(i29)).id * 13) + 62425));
                    this.v0++;
                    i29++;
                    arrayList = arrayList;
                }
                arrayList2 = arrayList;
            } else {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                TLRPC.TL_emojiList tL_emojiList3 = this.S ? ot6.d0(i20).M1 : ot6.d0(i20).N1;
                if (tL_emojiList3 != null && (arrayList12 = tL_emojiList3.document_id) != null && !arrayList12.isEmpty()) {
                    l14 l14Var = new l14();
                    l14Var.f = true;
                    l14Var.g = false;
                    l14Var.h = true;
                    l14Var.e = true;
                    l14Var.b = new TLRPC.TL_stickerSet();
                    l14Var.a = tL_emojiList3.document_id.get(0);
                    arrayList19.size();
                    arrayList19.add(l14Var);
                    int i30 = 0;
                    while (i30 < tL_emojiList3.document_id.size()) {
                        arrayList16.add(new gm(tL_emojiList3.document_id.get(i30).longValue(), (Paint.FontMetricsInt) null));
                        i30++;
                        tL_emojiList3 = tL_emojiList3;
                    }
                    for (int i31 = 0; i31 < arrayList16.size(); i31++) {
                        arrayList14.add(Long.valueOf((((gm) arrayList16.get(i31)).getDocumentId() * 13) + 43223));
                        this.v0++;
                    }
                }
            }
            if (this.P0 || i21 == 13 || i21 == 2 || i21 == 11 || i21 == 3 || i21 == 6 || i21 == 8 || i21 == 4 || i21 == 5 || i21 == 7) {
                i4 = 2;
            } else {
                int i32 = this.v0;
                i4 = 2;
                this.v0 = i32 + 1;
                this.w = i32;
                arrayList14.add(6L);
            }
            if ((i21 != 9 || i21 == 10) && (tL_emojiList2 = ot6.d0(i20).P1) != null) {
                HashSet hashSet3 = new HashSet();
                hashSet3.addAll(tL_emojiList2.document_id);
                hashSet = hashSet3;
            } else {
                hashSet = null;
            }
            if (this.S0 == null) {
                this.d = this.v0;
                ArrayList arrayList26 = new ArrayList(this.S0);
                if (i21 == 13 && arrayList26.size() > 8) {
                    arrayList26.subList(8, arrayList26.size()).clear();
                } else if (i21 == 14) {
                    arrayList11 = new ArrayList();
                    int i33 = 0;
                    while (i33 < arrayList26.size()) {
                        if (((e79) arrayList26.get(i33)).e) {
                            arrayList11.add((e79) arrayList26.remove(i33));
                            i33--;
                        }
                        i33++;
                    }
                    if (i21 != 8 || i21 == 11 || i21 == 13) {
                        arrayList17.addAll(arrayList26);
                    } else {
                        for (int i34 = 0; i34 < 16; i34++) {
                            if (!arrayList26.isEmpty()) {
                                arrayList17.add((e79) arrayList26.remove(0));
                            }
                        }
                    }
                    i16 = 0;
                    while (i16 < arrayList17.size()) {
                        arrayList14.add(Long.valueOf((((e79) arrayList17.get(i16)).hashCode() * 13) - 5632));
                        i16++;
                        arrayList21 = arrayList21;
                    }
                    arrayList4 = arrayList21;
                    int size2 = arrayList17.size() + this.v0;
                    this.v0 = size2;
                    this.e = size2;
                    if (!arrayList26.isEmpty() && i21 != 8 && i21 != 11 && i21 != 13) {
                        i18 = 0;
                        while (true) {
                            if (i18 < arrayList26.size()) {
                                z7 = true;
                                break;
                            } else {
                                if (((e79) arrayList26.get(i18)).g != 0) {
                                    z7 = false;
                                    break;
                                }
                                i18++;
                            }
                        }
                        if (i21 != 14) {
                            if (!z7) {
                                int i35 = this.v0;
                                this.v0 = i35 + 1;
                                this.f = i35;
                                arrayList14.add(4L);
                            } else if (pdc.h(i20).p()) {
                                int i36 = this.v0;
                                this.v0 = i36 + 1;
                                this.h = i36;
                                arrayList14.add(5L);
                            }
                        }
                        this.b = this.v0;
                        arrayList18.addAll(arrayList26);
                        for (i19 = 0; i19 < arrayList18.size(); i19++) {
                            arrayList14.add(Long.valueOf((((e79) arrayList18.get(i19)).h * 13) + (z7 ? 4235 : -3142)));
                        }
                        int size3 = arrayList18.size() + this.v0;
                        this.v0 = size3;
                        this.c = size3;
                    }
                    if (arrayList11 != null && !arrayList11.isEmpty()) {
                        int i37 = this.v0;
                        this.v0 = i37 + 1;
                        this.E = i37;
                        arrayList14.add(8L);
                        this.F = this.v0;
                        this.K0 = arrayList11;
                        for (i17 = 0; i17 < arrayList11.size(); i17++) {
                            arrayList14.add(Long.valueOf(((e79) arrayList11.get(i17)).c * 19));
                        }
                        int size4 = arrayList11.size() + this.v0;
                        this.v0 = size4;
                        this.G = size4;
                    }
                }
                arrayList11 = null;
                if (i21 != 8) {
                }
                arrayList17.addAll(arrayList26);
                i16 = 0;
                while (i16 < arrayList17.size()) {
                }
                arrayList4 = arrayList21;
                int size22 = arrayList17.size() + this.v0;
                this.v0 = size22;
                this.e = size22;
                if (!arrayList26.isEmpty()) {
                    i18 = 0;
                    while (true) {
                        if (i18 < arrayList26.size()) {
                        }
                        i18++;
                    }
                    if (i21 != 14) {
                    }
                    this.b = this.v0;
                    arrayList18.addAll(arrayList26);
                    while (i19 < arrayList18.size()) {
                    }
                    int size32 = arrayList18.size() + this.v0;
                    this.v0 = size32;
                    this.c = size32;
                }
                if (arrayList11 != null) {
                    int i372 = this.v0;
                    this.v0 = i372 + 1;
                    this.E = i372;
                    arrayList14.add(8L);
                    this.F = this.v0;
                    this.K0 = arrayList11;
                    while (i17 < arrayList11.size()) {
                    }
                    int size42 = arrayList11.size() + this.v0;
                    this.v0 = size42;
                    this.G = size42;
                }
            } else {
                arrayList4 = arrayList21;
                if (i21 == 0 || i21 == 12 || i21 == 9 || i21 == 10) {
                    ot6 d02 = ot6.d0(i20);
                    Long[] lArr = d02.G0;
                    ArrayList[] arrayListArr = d02.F0;
                    if (!d02.H0[0]) {
                        d02.N(0, true);
                    } else if (arrayListArr[0] == null || (lArr[0] != null && (System.currentTimeMillis() / 1000) - lArr[0].longValue() > 1800)) {
                        d02.N(0, false);
                    }
                    ArrayList arrayList27 = arrayListArr[0];
                    TLRPC.TL_messages_stickerSet n0 = ot6.d0(i20).n0((i21 == 0 || i21 == 12) ? new TLRPC.TL_inputStickerSetEmojiDefaultStatuses() : new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), true);
                    if (n0 != null) {
                        if (i != 0) {
                            this.v0++;
                            arrayList14.add(2L);
                        }
                        if (i21 == 0 || i21 == 12) {
                            R = ot6.d0(i20).R();
                        } else {
                            ot6 d03 = ot6.d0(i20);
                            Long[] lArr2 = d03.G0;
                            ArrayList[] arrayListArr2 = d03.F0;
                            if (d03.H0[i4]) {
                                i8 = i4;
                                if (arrayListArr2[i8] == null || (lArr2[i8] != null && (System.currentTimeMillis() / 1000) - lArr2[i8].longValue() > 1800)) {
                                    d03.N(i8, false);
                                }
                            } else {
                                i8 = i4;
                                d03.N(i8, true);
                            }
                            R = arrayListArr2[i8];
                        }
                        ArrayList<TLRPC.Document> arrayList28 = n0.documents;
                        if (arrayList28 != null && !arrayList28.isEmpty()) {
                            for (int i38 = 0; i38 < Math.min(7, n0.documents.size()); i38++) {
                                arrayList16.add(new gm(n0.documents.get(i38), (Paint.FontMetricsInt) null));
                                if (arrayList16.size() + i >= 104) {
                                    break;
                                }
                            }
                        }
                        if ((i21 == 0 || i21 == 12) && arrayList27 != null && !arrayList27.isEmpty()) {
                            int size5 = arrayList27.size();
                            int i39 = 0;
                            while (i39 < size5) {
                                Object obj = arrayList27.get(i39);
                                i39++;
                                Long h = cec.h((TLRPC.EmojiStatus) obj);
                                if (h != null) {
                                    while (true) {
                                        if (i5 >= arrayList16.size()) {
                                            ArrayList arrayList29 = arrayList27;
                                            int i40 = size5;
                                            arrayList16.add(new gm(h.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                            arrayList27 = arrayList29;
                                            size5 = i40;
                                        } else {
                                            i5 = ((gm) arrayList16.get(i5)).getDocumentId() != h.longValue() ? i5 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (R != null && !R.isEmpty()) {
                            int size6 = R.size();
                            int i41 = 0;
                            while (i41 < size6) {
                                Object obj2 = R.get(i41);
                                i41++;
                                Long h2 = cec.h((TLRPC.EmojiStatus) obj2);
                                if (h2 != null) {
                                    while (true) {
                                        if (i7 >= arrayList16.size()) {
                                            arrayList16.add(new gm(h2.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                        } else {
                                            i7 = ((gm) arrayList16.get(i7)).getDocumentId() != h2.longValue() ? i7 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (arrayList16.size() <= 40 - i || this.D0) {
                            for (int i42 = 0; i42 < arrayList16.size(); i42++) {
                                arrayList14.add(Long.valueOf((((gm) arrayList16.get(i42)).getDocumentId() * 13) + 43223));
                                this.v0++;
                            }
                        } else {
                            for (int i43 = 0; i43 < 39 - i; i43++) {
                                arrayList14.add(Long.valueOf((((gm) arrayList16.get(i43)).getDocumentId() * 13) + 43223));
                                this.v0++;
                            }
                            arrayList14.add(Long.valueOf(((((arrayList16.size() - 40) + i) + 1) * 13) - 5531));
                            c3a c3aVar = this.H;
                            if (c3aVar != null) {
                                TextView textView = c3aVar.a;
                                StringBuilder sb = new StringBuilder("+");
                                i6 = 1;
                                sb.append((arrayList16.size() - 40) + i + 1);
                                textView.setText(sb.toString());
                            } else {
                                i6 = 1;
                            }
                            sparseIntArray11.put(this.v0, -1);
                            this.v0 += i6;
                        }
                    }
                }
            }
            arrayList22.clear();
            long j2 = 13334;
            if (i21 != 0 || i21 == 12 || i21 == 9 || i21 == 10) {
                nza D = wza.v(i20, false).D(getDialogId(), true);
                D.a();
                arrayList5 = new ArrayList();
                ArrayList arrayList30 = D.l;
                size = arrayList30.size();
                i9 = 0;
                while (i9 < size) {
                    Object obj3 = arrayList30.get(i9);
                    i9++;
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj3).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        arrayList5.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                j = 322;
                if (arrayList5.isEmpty()) {
                    int i44 = this.v0;
                    this.v0 = i44 + 1;
                    this.n = i44;
                    arrayList14.add(22L);
                    this.r = this.v0;
                    int size7 = arrayList5.size();
                    int i45 = 0;
                    while (i45 < size7) {
                        Object obj4 = arrayList5.get(i45);
                        i45++;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                        arrayList14.add(Long.valueOf((tL_starGiftUnique.id * 322) + 13334));
                        this.v0++;
                        arrayList22.add(tL_starGiftUnique);
                    }
                    this.s = this.v0;
                    this.e0.l(true);
                } else {
                    this.e0.l(false);
                }
                i10 = 13;
            } else {
                i10 = 13;
                j = 322;
            }
            if (i21 == i10) {
                String[][] strArr = sx3.f;
                for (int i46 = 0; i46 < 8; i46++) {
                    String[] strArr2 = strArr[i46];
                    int length = strArr2.length;
                    int i47 = 0;
                    while (i47 < length) {
                        arrayList4.add(strArr2[i47]);
                        long j3 = j2;
                        arrayList14.add(Long.valueOf((r10.hashCode() * j) + j3));
                        this.v0++;
                        i47++;
                        j2 = j3;
                    }
                }
            }
            ArrayList arrayList31 = this.C0;
            if (i21 != 8 && i21 != 13 && i21 != 14) {
                i15 = 0;
                while (i15 < arrayList2.size()) {
                    ArrayList arrayList32 = arrayList2;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList32.get(i15);
                    if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null) {
                        if (i21 == 5 || i21 == 7) {
                            if (stickerSet2 != null) {
                                if (stickerSet2.text_color) {
                                    z6 = true;
                                } else {
                                    ArrayList<TLRPC.Document> arrayList33 = tL_messages_stickerSet2.documents;
                                    if (arrayList33 != null && !arrayList33.isEmpty()) {
                                        z6 = y57.B4(tL_messages_stickerSet2.documents.get(0));
                                    }
                                }
                            }
                            z6 = false;
                        }
                        long j4 = (i21 == 10 || i21 == 9) ? 9211L : 9211L;
                        TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet2.set;
                        if ((stickerSet3.emojis || this.R) && !arrayList31.contains(Long.valueOf(stickerSet3.id))) {
                            sparseIntArray8 = sparseIntArray2;
                            sparseIntArray8.put(this.v0, arrayList19.size());
                            sparseIntArray7 = sparseIntArray;
                            sparseIntArray7.put(arrayList19.size(), this.v0);
                            this.v0++;
                            arrayList14.add(Long.valueOf((tL_messages_stickerSet2.set.id * 13) + j4));
                            l14 l14Var2 = new l14();
                            l14Var2.f = true;
                            l14Var2.g = false;
                            l14Var2.h = true;
                            if (i21 == 4) {
                                l14Var2.e = false;
                            } else {
                                l14Var2.e = !y57.U3(tL_messages_stickerSet2);
                            }
                            l14Var2.b = tL_messages_stickerSet2.set;
                            l14Var2.c = i(tL_messages_stickerSet2.documents, hashSet);
                            arrayList19.size();
                            arrayList19.add(l14Var2);
                            this.v0 = l14Var2.c.size() + this.v0;
                            for (int i48 = 0; i48 < l14Var2.c.size(); i48++) {
                                arrayList14.add(Long.valueOf((((TLRPC.Document) l14Var2.c.get(i48)).id * 13) + 3212));
                            }
                            i15++;
                            arrayList2 = arrayList32;
                            sparseIntArray2 = sparseIntArray8;
                            sparseIntArray = sparseIntArray7;
                        }
                    }
                    sparseIntArray7 = sparseIntArray;
                    sparseIntArray8 = sparseIntArray2;
                    i15++;
                    arrayList2 = arrayList32;
                    sparseIntArray2 = sparseIntArray8;
                    sparseIntArray = sparseIntArray7;
                }
            }
            SparseIntArray sparseIntArray14 = sparseIntArray;
            SparseIntArray sparseIntArray15 = sparseIntArray2;
            if (!this.R || i21 == 8 || i21 == 13) {
                arrayList6 = arrayList19;
                i11 = 14;
            } else {
                i11 = 14;
                if (i21 != 14) {
                    int i49 = 0;
                    while (i49 < arrayList23.size()) {
                        ArrayList arrayList34 = arrayList23;
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList34.get(i49);
                        TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                        int i50 = 0;
                        while (true) {
                            if (i50 < arrayList19.size()) {
                                int i51 = i50;
                                i13 = i49;
                                arrayList7 = arrayList34;
                                if (((l14) arrayList19.get(i50)).b.id == stickerSet4.id) {
                                    arrayList10 = arrayList19;
                                    hashSet2 = hashSet;
                                    sparseIntArray6 = sparseIntArray11;
                                    sparseIntArray4 = sparseIntArray14;
                                    ot6Var = ot6Var2;
                                    sparseIntArray5 = sparseIntArray13;
                                    break;
                                }
                                i50 = i51 + 1;
                                i49 = i13;
                                arrayList34 = arrayList7;
                            } else {
                                i13 = i49;
                                arrayList7 = arrayList34;
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    hashSet2 = hashSet;
                                    ot6Var = ot6Var2;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    sparseIntArray3 = sparseIntArray11;
                                    i14 = 10;
                                    TLRPC.TL_messages_stickerSet m0 = ot6Var.m0(ot6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    if (m0 != null) {
                                        arrayList9 = m0.documents;
                                        z5 = y57.U3(m0);
                                        tL_inputStickerSetID = null;
                                        if (arrayList9 != null || (((i21 == 5 || i21 == 7) && (arrayList9.isEmpty() || !y57.B4(arrayList9.get(0)))) || ((i21 == i14 || i21 == 9) && !stickerSet.channel_emoji_status))) {
                                            arrayList10 = arrayList8;
                                            sparseIntArray5 = sparseIntArray13;
                                            sparseIntArray6 = sparseIntArray3;
                                        } else {
                                            sparseIntArray15.put(this.v0, arrayList8.size());
                                            sparseIntArray4.put(arrayList8.size(), this.v0);
                                            this.v0++;
                                            arrayList14.add(Long.valueOf((stickerSet.id * 13) + 9211));
                                            l14 l14Var3 = new l14();
                                            l14Var3.d = tL_inputStickerSetID;
                                            l14Var3.f = arrayList31.contains(Long.valueOf(stickerSet.id));
                                            l14Var3.g = true;
                                            if (i21 == 4) {
                                                l14Var3.e = false;
                                            } else {
                                                l14Var3.e = !z5;
                                            }
                                            l14Var3.b = stickerSet;
                                            l14Var3.c = i(arrayList9, hashSet2);
                                            arrayList8.size();
                                            l14Var3.h = this.B0.contains(Long.valueOf(l14Var3.b.id));
                                            if (l14Var3.c.size() <= 24 || l14Var3.h) {
                                                sparseIntArray6 = sparseIntArray3;
                                                this.v0 = l14Var3.c.size() + this.v0;
                                                for (int i52 = 0; i52 < l14Var3.c.size(); i52++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) l14Var3.c.get(i52)).id * 13) + 3212));
                                                }
                                            } else {
                                                this.v0 += 24;
                                                for (int i53 = 0; i53 < 23; i53++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) l14Var3.c.get(i53)).id * 13) + 3212));
                                                }
                                                arrayList14.add(Long.valueOf(((l14Var3.c.size() - 23) * 169) + ((stickerSet.id * 13) - 5531)));
                                                sparseIntArray6 = sparseIntArray3;
                                                sparseIntArray6.put(this.v0 - 1, arrayList8.size());
                                            }
                                            if (l14Var3.f || i21 == 4 || i21 == 5 || i21 == 7 || i21 == 6) {
                                                sparseIntArray5 = sparseIntArray13;
                                            } else {
                                                sparseIntArray5 = sparseIntArray13;
                                                sparseIntArray5.put(this.v0, arrayList8.size());
                                                this.v0++;
                                                arrayList14.add(Long.valueOf((stickerSet.id * 13) + 3321));
                                            }
                                            arrayList10 = arrayList8;
                                            arrayList10.add(l14Var3);
                                        }
                                    } else {
                                        tL_inputStickerSetID = ot6.b0(stickerSetCovered.set);
                                        arrayList9 = new ArrayList<>();
                                        z5 = true;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                        sparseIntArray5 = sparseIntArray13;
                                        sparseIntArray6 = sparseIntArray3;
                                    }
                                } else {
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    ot6Var = ot6Var2;
                                    i14 = 10;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        ArrayList<TLRPC.Document> arrayList35 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                        z5 = y57.T3(stickerSetCovered);
                                        arrayList9 = arrayList35;
                                        tL_inputStickerSetID = null;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                        sparseIntArray5 = sparseIntArray13;
                                        sparseIntArray6 = sparseIntArray3;
                                    } else {
                                        arrayList9 = null;
                                        tL_inputStickerSetID = null;
                                        z5 = false;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                        sparseIntArray5 = sparseIntArray13;
                                        sparseIntArray6 = sparseIntArray3;
                                    }
                                }
                            }
                        }
                        sparseIntArray14 = sparseIntArray4;
                        ot6Var2 = ot6Var;
                        sparseIntArray13 = sparseIntArray5;
                        sparseIntArray11 = sparseIntArray6;
                        arrayList23 = arrayList7;
                        hashSet = hashSet2;
                        arrayList19 = arrayList10;
                        i49 = i13 + 1;
                        i11 = 14;
                    }
                }
                arrayList6 = arrayList19;
            }
            if (i21 != i11 && i21 != 8 && i21 != 13) {
                this.e0.p(arrayList6);
            }
            v2aVar = this.i0;
            if (z9) {
                v2aVar.setItemAnimator(null);
            } else {
                v2aVar.setItemAnimator(this.f1);
            }
            x2a x2aVar = this.q0;
            if (z3) {
                i12 = 0;
                x2aVar.f();
            } else {
                i12 = 0;
                zz7.a(new jk3(this, arrayList15, (byte) 4), false).c(x2aVar);
            }
            if (v2aVar.K1) {
                v2aVar.y0(i12);
                return;
            }
            return;
        }
        sparseIntArray2 = sparseIntArray9;
        this.a = -1;
        z4 = this.O0;
        if (i21 != 5) {
        }
        arrayList2 = arrayList;
        i = z4 ? 1 : 0;
        if (i != 0) {
        }
        tL_emojiList = ot6.d0(i20).O1;
        if (tL_emojiList != null) {
            i2 = 0;
            while (i2 < tL_emojiList.document_id.size()) {
            }
            while (i3 < arrayList16.size()) {
            }
        }
        if (this.P0) {
        }
        i4 = 2;
        if (i21 != 9) {
        }
        HashSet hashSet32 = new HashSet();
        hashSet32.addAll(tL_emojiList2.document_id);
        hashSet = hashSet32;
        if (this.S0 == null) {
        }
        arrayList22.clear();
        long j22 = 13334;
        if (i21 != 0) {
        }
        nza D2 = wza.v(i20, false).D(getDialogId(), true);
        D2.a();
        arrayList5 = new ArrayList();
        ArrayList arrayList302 = D2.l;
        size = arrayList302.size();
        i9 = 0;
        while (i9 < size) {
        }
        j = 322;
        if (arrayList5.isEmpty()) {
        }
        i10 = 13;
        if (i21 == i10) {
        }
        ArrayList arrayList312 = this.C0;
        if (i21 != 8) {
            i15 = 0;
            while (i15 < arrayList2.size()) {
            }
        }
        SparseIntArray sparseIntArray142 = sparseIntArray;
        SparseIntArray sparseIntArray152 = sparseIntArray2;
        if (this.R) {
        }
        arrayList6 = arrayList19;
        i11 = 14;
        if (i21 != i11) {
            this.e0.p(arrayList6);
        }
        v2aVar = this.i0;
        if (z9) {
        }
        x2a x2aVar2 = this.q0;
        if (z3) {
        }
        if (v2aVar.K1) {
        }
    }

    public final void C() {
        p2a p2aVar = this.g0;
        if (p2aVar == null) {
            return;
        }
        if (this.A1) {
            p2aVar.clearAnimation();
            p2aVar.setVisibility(0);
            p2aVar.animate().translationY(0.0f).start();
            return;
        }
        v2a v2aVar = this.i0;
        if (v2aVar.getChildCount() <= 0) {
            p2aVar.setTranslationY(-gl.M(52.0f));
            return;
        }
        View childAt = v2aVar.getChildAt(0);
        if (RecyclerView.S(childAt) != this.a || !"searchbox".equals(childAt.getTag())) {
            p2aVar.setTranslationY(-gl.M(52.0f));
        } else {
            p2aVar.setVisibility(0);
            p2aVar.setTranslationY(childAt.getY());
        }
    }

    public final void E(float f) {
        View view = this.n0;
        if (view != null) {
            float interpolation = t43.g.getInterpolation(bwe.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            view.setScaleY(interpolation * (m() ? -1 : 1));
        }
        z62 z62Var = this.o0;
        if (z62Var != null) {
            float a = bwe.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            z62Var.setAlpha(a);
            z62Var.setScaleX(a);
            z62Var.setScaleY(a * (m() ? -1 : 1));
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = bwe.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = bwe.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = bwe.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = bwe.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        t43 t43Var = t43.h;
        float interpolation2 = t43Var.getInterpolation(a2);
        float interpolation3 = t43Var.getInterpolation(a3);
        this.c0.setAlpha(a5);
        this.g0.setAlpha(a5);
        int i = 0;
        for (int i2 = 0; i2 < this.e0.b.getChildCount(); i2++) {
            this.e0.b.getChildAt(i2).setAlpha(a5);
        }
        if (this.p1 != null) {
            invalidate();
        }
        float f4 = 1.0f - a5;
        s2a s2aVar = this.b0;
        s2aVar.setTranslationY(gl.M(-5.0f) * f4);
        if (z62Var != null) {
            z62Var.setTranslationY(gl.M(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        s2aVar.invalidateOutline();
        if (z62Var != null) {
            z62Var.setAlpha(a5);
        }
        q2a q2aVar = this.f0;
        q2aVar.setAlpha(a5);
        q2aVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = q2aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(s2aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(s2aVar.getHeight(), 2.0d) + Math.pow(s2aVar.getWidth() - pivotX, 2.0d)));
        for (int i3 = 0; i3 < this.e0.b.getChildCount(); i3++) {
            View childAt = this.e0.b.getChildAt(i3);
            if (f == 0.0f) {
                childAt.setLayerType(2, null);
            } else if (f == 1.0f) {
                childAt.setLayerType(0, null);
            }
            float width = ((childAt.getWidth() / 2.0f) + childAt.getLeft()) - pivotX;
            float height = (childAt.getHeight() / 2.0f) + childAt.getTop();
            if (m()) {
                height = getMeasuredHeight() - height;
            }
            float s = gl.s(a4, (float) Math.sqrt(b00.x(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            v2a v2aVar = this.i0;
            if (i >= v2aVar.getChildCount()) {
                this.l0.invalidate();
                v2aVar.invalidate();
                return;
            }
            View childAt2 = v2aVar.getChildAt(i);
            if (childAt2 instanceof h3a) {
                h3a h3aVar = (h3a) childAt2;
                float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                if (m()) {
                    height2 = getMeasuredHeight() - height2;
                }
                float s2 = gl.s(a4, (float) Math.sqrt(b00.x(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                if (Float.isNaN(s2)) {
                    s2 = 0.0f;
                }
                h3aVar.setAnimatedScale(s2);
            }
            i++;
        }
    }

    public boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return true;
    }

    public final long d() {
        return Math.max(450L, Math.min(55, this.Q1 - this.P1) * 30);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.x0;
        b2a b2aVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                gl.r(b2aVar);
                gl.d3(b2aVar);
                return;
            }
            return;
        }
        if (i == ep7.A0) {
            gl.r(b2aVar);
            gl.d3(b2aVar);
            return;
        }
        if (i == ep7.C1) {
            gl.r(b2aVar);
            gl.d3(b2aVar);
            return;
        }
        if (i == ep7.B0) {
            gl.r(b2aVar);
            gl.d3(b2aVar);
            return;
        }
        if (i != ep7.l4) {
            if (i == ep7.I3 && ((Long) objArr[0]).longValue() == pdc.h(this.W).e()) {
                gl.r(b2aVar);
                gl.d3(b2aVar);
                return;
            }
            return;
        }
        bm0 bm0Var = new bm0((byte) 12);
        v2a v2aVar = this.i0;
        gl.e0(v2aVar, bm0Var);
        if (v2aVar != null) {
            v2aVar.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        tl tlVar = this.p1;
        if (tlVar != null && (num = this.Z0) != null) {
            Rect bounds = tlVar.getBounds();
            View view = this.r1;
            float scaleY = view == null ? 1.0f : view.getScaleY();
            int alpha = this.p1.getAlpha();
            View view2 = this.r1;
            if (view2 == null) {
                bounds.height();
            } else {
                view2.getHeight();
            }
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.p1.w = (int) (Math.pow(this.b0.getAlpha(), 0.25d) * alpha * this.n1);
            if (this.q1 == null) {
                this.q1 = new Rect();
            }
            float f = (scaleY <= 1.0f || scaleY >= 1.5f) ? 0 : 2;
            float intValue = num.intValue() + f;
            float A = me4.A(scaleY, 1.0f, bounds.centerY(), -(scaleY > 1.5f ? (bounds.height() * 0.81f) + 1.0f : 0.0f));
            boolean m = m();
            byte b = this.e1;
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + A + (!m ? gl.M(b) : getMeasuredHeight() - (gl.M(b) / 2.0f));
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.q1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            tl tlVar2 = this.p1;
            Rect rect = this.q1;
            int i = rect.left;
            Rect rect2 = this.q1;
            tlVar2.setBounds(i, rect.top, (int) ((rect.width() / scaleY) + i), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.q1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.p1.draw(canvas);
            tl tlVar3 = this.p1;
            tlVar3.w = alpha;
            tlVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        h3a h3aVar = this.t1;
        if (h3aVar == null || this.u1 == null || h3aVar.F == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, -getTranslationY());
        this.t1.F.setAlpha((int) (this.s1 * 255.0f));
        this.t1.F.setBounds(this.u1);
        this.t1.F.setColorFilter(new PorterDuffColorFilter(en2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
        this.t1.F.draw(canvas);
        canvas.restore();
    }

    public final long e() {
        return Math.max(300L, Math.min(45, this.Q1 - this.P1) * 25) + d() + 16;
    }

    public final void f() {
        boolean canScrollVertically = (this.H1 ? this.j0 : this.i0).canScrollVertically(1);
        if (canScrollVertically != this.x1) {
            this.x1 = canScrollVertically;
            km8.s(this.p0.animate(), canScrollVertically ? 1.0f : 0.0f, 200L);
        }
    }

    public final boolean g() {
        if (this.U) {
            return true;
        }
        ValueAnimator valueAnimator = this.W1;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public m2b getCollectionParticles() {
        m2b m2bVar = this.S1;
        if (m2bVar != null) {
            return m2bVar;
        }
        m2b m2bVar2 = new m2b(1, 8);
        this.S1 = m2bVar2;
        return m2bVar2;
    }

    public long getDialogId() {
        return pdc.h(this.W).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, View view) {
        boolean z;
        int i2;
        int i3;
        Integer num;
        int i4;
        int i5;
        boolean z2;
        int i6 = this.z0.get(i);
        byte b = 1;
        Integer num2 = null;
        if (i6 >= 0) {
            ArrayList arrayList = this.N0;
            if (i6 < arrayList.size()) {
                l14 l14Var = (l14) arrayList.get(i6);
                if (l14Var.h) {
                    return;
                }
                boolean z3 = i6 + 1 == arrayList.size();
                i4 = this.y0.get(i6);
                this.B0.add(Long.valueOf(l14Var.b.id));
                boolean z4 = l14Var.h;
                ArrayList arrayList2 = l14Var.c;
                i2 = 24;
                i3 = z4 ? arrayList2.size() : Math.min(24, arrayList2.size());
                num = l14Var.c.size() > 24 ? Integer.valueOf(i4 + 1 + i3) : null;
                l14Var.h = true;
                i5 = l14Var.c.size();
                z2 = z3;
                if (i5 > i3) {
                    num = Integer.valueOf(i4 + 1 + i3);
                    num2 = Integer.valueOf(i5 - i3);
                }
                B(false, true, true);
                if (num != null || num2 == null) {
                }
                this.O1 = view;
                this.P1 = num.intValue();
                this.Q1 = num2.intValue() + num.intValue();
                this.R1 = SystemClock.elapsedRealtime();
                if (z2) {
                    post(new g14(this, num2.intValue() > i2 / 2 ? 1.5f : 3.5f, num.intValue(), b));
                    return;
                }
                return;
            }
        }
        if (i6 != -1 || (z = this.D0)) {
            return;
        }
        int i7 = (this.a != -1 ? 1 : 0) + (this.w != -1 ? 1 : 0);
        boolean z5 = this.O0;
        int i8 = i7 + (z5 ? 1 : 0);
        ArrayList arrayList3 = this.E0;
        int size = z ? arrayList3.size() : Math.min(38 - (z5 ? 1 : 0), arrayList3.size());
        int size2 = arrayList3.size();
        this.D0 = true;
        i2 = 40;
        i3 = size;
        num = null;
        i4 = i8;
        i5 = size2;
        z2 = false;
        if (i5 > i3) {
        }
        B(false, true, true);
        if (num != null) {
        }
    }

    public final void k() {
        int i = this.a0;
        if (i != 2) {
            String k = b00.k(new StringBuilder("emoji"), (i == 0 || i == 12 || i == 9 || i == 10) ? "status" : "reaction", "usehint");
            int i2 = ce7.e1().getInt(k, 0);
            if (i2 <= 3) {
                ce7.e1().edit().putInt(k, i2 + 1).apply();
            }
        }
    }

    public final boolean m() {
        int i = this.a0;
        return i == 5 || i == 10 || i == 12 || i == 15;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0022, code lost:
    
        if (r13.L.contains(java.lang.Long.valueOf(r15.documentId)) == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(View view, gm gmVar) {
        k();
        if (gmVar != null) {
            int i = this.a0;
            if (i == 0 || i == 12 || i == 9 || i == 10) {
            }
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = gmVar.getDocumentId();
            TLRPC.Document document = gmVar.document;
            int i2 = this.W;
            if (document == null) {
                document = vl.e(i2, gmVar.documentId);
            }
            if (!(view instanceof h3a)) {
                o(view, Long.valueOf(gmVar.documentId), document, null, null);
                return;
            }
            final h3a h3aVar = (h3a) view;
            if (h3aVar.w == null && (i == 0 || i == 12 || i == 9 || i == 10)) {
                ot6.d0(i2).F1(tL_emojiStatus);
            }
            if (i != 0 && i != 12 && i != 9 && i != 10 && i != 2) {
                o(view, Long.valueOf(gmVar.documentId), document, h3aVar.w, null);
                return;
            }
            TLRPC.Document document2 = document;
            if (!F(h3aVar.w)) {
                o(view, Long.valueOf(gmVar.documentId), document2, h3aVar.w, null);
                return;
            }
            final xq7 xq7Var = new xq7((Object) this, (Object) view, (Object) gmVar, (Object) document2, (Object) h3aVar, (byte) 18);
            if (this.w1 != null || this.p1 == null) {
                xq7Var.run();
                return;
            }
            h3aVar.b = true;
            final Rect rect = new Rect();
            s2a s2aVar = this.b0;
            int left = s2aVar.getLeft();
            v2a v2aVar = this.i0;
            rect.set(h3aVar.getLeft() + v2aVar.getLeft() + left, h3aVar.getTop() + v2aVar.getTop() + s2aVar.getTop(), h3aVar.getRight() + v2aVar.getLeft() + s2aVar.getLeft(), h3aVar.getBottom() + v2aVar.getTop() + s2aVar.getTop());
            Drawable drawable = h3aVar.F;
            final vl m = drawable instanceof vl ? vl.m(i2, ((vl) drawable).h(), null, 7) : null;
            this.t1 = h3aVar;
            Rect rect2 = new Rect();
            this.u1 = rect2;
            rect2.set(rect);
            final boolean[] zArr = new boolean[1];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w1 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d2a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    tl tlVar;
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float v = dp1.v(floatValue, floatValue, floatValue, 1.0f);
                    y3a y3aVar = y3a.this;
                    y3aVar.n1 = v;
                    y3aVar.s1 = 1.0f - ((float) Math.pow(floatValue, 10.0d));
                    gl.X1(rect, y3aVar.q1, floatValue, y3aVar.u1);
                    float scaleX = h3aVar.getScaleX() * Math.max(1.0f, y3aVar.v1.getInterpolation(bwe.a((3.0f * floatValue) - 2.0f, 0.0f, 1.0f)));
                    y3aVar.u1.set((int) ck9.x(y3aVar.u1.width(), 2.0f, scaleX, r0.centerX()), (int) ck9.x(y3aVar.u1.height(), 2.0f, scaleX, y3aVar.u1.centerY()), (int) b00.B(y3aVar.u1.width(), 2.0f, scaleX, y3aVar.u1.centerX()), (int) b00.B(y3aVar.u1.height(), 2.0f, scaleX, y3aVar.u1.centerY()));
                    y3aVar.invalidate();
                    if (floatValue > 0.85f) {
                        boolean[] zArr2 = zArr;
                        if (zArr2[0]) {
                            return;
                        }
                        zArr2[0] = true;
                        xq7Var.run();
                        if (m == null || (tlVar = y3aVar.p1) == null) {
                            return;
                        }
                        tlVar.f();
                    }
                }
            });
            this.w1.addListener(new i8(this, zArr, xq7Var, (byte) 11));
            this.w1.setInterpolator(t43.h);
            this.w1.setDuration(260L);
            this.w1.start();
            return;
        }
        o(view, null, null, null, null);
    }

    public abstract void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        int i = this.W;
        ep7.f(i).b(this, ep7.A0);
        ep7.f(i).b(this, ep7.x0);
        ep7.f(i).b(this, ep7.C1);
        ep7.f(i).b(this, ep7.B0);
        ep7.e().b(this, ep7.l4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            ep7.f(i).b(this, ep7.I3);
        }
        tl tlVar = this.p1;
        if (tlVar != null) {
            tlVar.n = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.J = false;
        int i = this.W;
        ep7.f(i).n(this, ep7.A0);
        ep7.f(i).n(this, ep7.x0);
        ep7.f(i).n(this, ep7.C1);
        ep7.f(i).n(this, ep7.B0);
        ep7.e().n(this, ep7.l4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            ep7.f(i).n(this, ep7.I3);
        }
        tl tlVar = this.p1;
        if (tlVar != null) {
            tlVar.n = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.a0 == 6) {
            this.s0.x1((getMeasuredWidth() / gl.M(42.0f)) * 5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.R0;
        int i3 = this.a0;
        if (z && i3 != 3 && i3 != 4) {
            float M = gl.M(324.0f);
            Point point = gl.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(M, point.x * 0.95f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.min(gl.M(330.0f), point.y * 0.75f), TLObject.FLAG_31));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (gl.q.y * 0.35f), TLObject.FLAG_31));
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(n3a n3aVar) {
        Integer num = this.a2;
        if (num != null) {
        }
        this.V1 = n3aVar;
        boolean z = this.R0;
        v2a v2aVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < v2aVar.getChildCount(); i++) {
                View childAt = v2aVar.getChildAt(i);
                childAt.setScaleX(1.0f);
                childAt.setScaleY(1.0f);
            }
            return;
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.W1 = null;
        }
        ValueAnimator valueAnimator2 = this.X1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.X1 = null;
        }
        int i2 = this.a0;
        if (i2 == 3 || i2 == 4 || i2 == 6) {
            f();
            E(1.0f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.W1 = ofFloat;
        ofFloat.addUpdateListener(new a2a(this, null == true ? 1 : 0));
        this.W1.addListener(new zq9((Object) this, (byte) 7));
        b2a b2aVar = new b2a(this, null == true ? 1 : 0);
        qj5.f = true;
        qj5.e = true;
        qj5.g = false;
        if (qj5.d) {
            qj5.d = false;
        }
        qj5.c = b2aVar;
        ep7.e().k(ep7.j1, 512);
        this.Y1.d();
        this.W1.setDuration(800L);
        v2aVar.setLayerType(2, null);
        this.g0.setLayerType(2, null);
        this.f0.setLayerType(2, null);
        this.c0.setLayerType(2, null);
        z62 z62Var = this.o0;
        if (z62Var != null) {
            z62Var.setLayerType(2, null);
        }
        View view = this.n0;
        if (view != null) {
            view.setLayerType(2, null);
        }
        this.e0.m(true);
        E(0.0f);
    }

    public void setAnimationsEnabled(boolean z) {
        this.Q = z;
    }

    public void setBackgroundDelegate(y2a y2aVar) {
        this.V = y2aVar;
    }

    public void setDrawBackground(boolean z) {
        this.R0 = z;
        this.b0.setClipToOutline(z);
        b81 b81Var = this.c0;
        if (z) {
            b81Var.setVisibility(0);
        } else {
            b81Var.setVisibility(8);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.U == z) {
            return;
        }
        this.U = z;
        if (z) {
            return;
        }
        gl.e0(this.i0, new bm0((byte) 26));
        int i = 0;
        while (true) {
            int childCount = this.e0.b.getChildCount();
            gz3 gz3Var = this.e0;
            if (i >= childCount) {
                gz3Var.b.invalidate();
                return;
            }
            View childAt = gz3Var.b.getChildAt(i);
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
            i++;
        }
    }

    public void setExpireDateHint(int i) {
        if (i <= 0) {
            return;
        }
        this.P0 = true;
        this.Q0 = Integer.valueOf(i);
        B(true, false, true);
    }

    public void setForUser(boolean z) {
        this.S = z;
        B(false, false, true);
    }

    public void setForumIconDrawable(Drawable drawable) {
        this.O = drawable;
        h3a h3aVar = this.P;
        if (h3aVar != null) {
            h3aVar.h.g0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(w3a w3aVar) {
        this.I = w3aVar;
    }

    public void setRecentReactions(List<e79> list) {
        this.S0 = list;
        B(false, true, true);
    }

    public void setSaveState(int i) {
        this.a2 = Integer.valueOf(i);
    }

    public void setSelected(Long l) {
        HashSet hashSet = this.L;
        hashSet.clear();
        hashSet.add(l);
        v2a v2aVar = this.i0;
        if (v2aVar != null) {
            for (int i = 0; i < v2aVar.getChildCount(); i++) {
                if (v2aVar.getChildAt(i) instanceof h3a) {
                    h3a h3aVar = (h3a) v2aVar.getChildAt(i);
                    gm gmVar = h3aVar.e;
                    if (gmVar != null) {
                        h3aVar.d(hashSet.contains(Long.valueOf(gmVar.getDocumentId())), true);
                    } else {
                        h3aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            v2aVar.invalidate();
        }
    }

    public void setSelectedReaction(e79 e79Var) {
        this.K.clear();
        this.K.add(e79Var);
        v2a v2aVar = this.i0;
        if (v2aVar != null) {
            for (int i = 0; i < v2aVar.getChildCount(); i++) {
                if (v2aVar.getChildAt(i) instanceof h3a) {
                    h3a h3aVar = (h3a) v2aVar.getChildAt(i);
                    h3aVar.d(this.K.contains(h3aVar.y), true);
                }
            }
            v2aVar.invalidate();
        }
        l2a l2aVar = this.j0;
        if (l2aVar != null) {
            for (int i2 = 0; i2 < l2aVar.getChildCount(); i2++) {
                if (l2aVar.getChildAt(i2) instanceof h3a) {
                    h3a h3aVar2 = (h3a) l2aVar.getChildAt(i2);
                    h3aVar2.d(this.K.contains(h3aVar2.y), true);
                }
            }
            l2aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(e79.b(str));
        }
        v2a v2aVar = this.i0;
        if (v2aVar != null) {
            for (int i2 = 0; i2 < v2aVar.getChildCount(); i2++) {
                if (v2aVar.getChildAt(i2) instanceof h3a) {
                    h3a h3aVar = (h3a) v2aVar.getChildAt(i2);
                    h3aVar.d(this.K.contains(h3aVar.y), true);
                }
            }
            v2aVar.invalidate();
        }
    }

    public boolean t() {
        return false;
    }

    public final void u(int i, int i2) {
        m2a m2aVar = this.s0;
        View m = m2aVar.m(i);
        int K0 = m2aVar.K0();
        if ((m != null || Math.abs(i - K0) <= 72.0f) && kha.c()) {
            jw3 jw3Var = new jw3((byte) 4, this.i0.getContext(), this);
            jw3Var.a = i;
            jw3Var.p = i2;
            m2aVar.v0(jw3Var);
            return;
        }
        int i3 = m2aVar.K0() < i ? 0 : 1;
        lx6 lx6Var = this.t0;
        lx6Var.b = i3;
        lx6Var.k(i, i2, false, false);
    }

    @Override // hqb
    public final void updateColors() {
        int v0;
        try {
            if (!this.m1 || (v0 = pqb.v0(pqb.v6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = v0;
            this.N.setColor(en2.o(v0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            vl vlVar = this.X0;
            if (vlVar != null) {
                vlVar.setColorFilter(porterDuffColorFilter);
            }
            v2a v2aVar = this.i0;
            if (v2aVar != null) {
                v2aVar.invalidate();
            }
            l2a l2aVar = this.j0;
            if (l2aVar != null) {
                l2aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void v(String str, boolean z, boolean z2) {
        b2a b2aVar = this.K1;
        if (b2aVar != null) {
            gl.r(b2aVar);
            this.K1 = null;
        }
        qz6 qz6Var = this.L1;
        if (qz6Var != null) {
            gl.r(qz6Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        i3a i3aVar = this.r0;
        p2a p2aVar = this.g0;
        byte b = 1;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            z(false, z);
            if (p2aVar != null) {
                p2aVar.d(true);
                p2aVar.c(false);
            }
            i3aVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (p2aVar != null) {
                p2aVar.f.b(2);
            }
            if (!z3) {
                ArrayList arrayList = this.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = this.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = this.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                i3aVar.E(false);
            } else if (!str.equals(this.B1)) {
                b2a b2aVar2 = new b2a(this, b);
                this.K1 = b2aVar2;
                gl.e3(b2aVar2, 120L);
            }
            this.B1 = str;
            String[] G0 = gl.G0();
            if (!Arrays.equals(G0, c2)) {
                ot6.d0(this.W).O(G0, false);
            }
            c2 = G0;
            qz6 qz6Var2 = new qz6(this, str, z, z4, G0, (byte) 4);
            this.L1 = qz6Var2;
            gl.e3(qz6Var2, z2 ? 425L : 0L);
            if (p2aVar != null) {
                p2aVar.f.b(2);
                p2aVar.c(z);
            }
        }
        C();
    }

    public final void w(float f) {
        ValueAnimator valueAnimator = this.j1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.j1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0.getAlpha(), f * 0.25f);
        this.j1 = ofFloat;
        ofFloat.addUpdateListener(new a2a(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(t43.f);
        this.j1.start();
    }

    public final void x(Long l, boolean z) {
        boolean z2;
        HashSet hashSet = this.L;
        if (hashSet.contains(l)) {
            hashSet.remove(l);
            z2 = false;
        } else {
            hashSet.add(l);
            z2 = true;
        }
        v2a v2aVar = this.i0;
        if (v2aVar != null) {
            for (int i = 0; i < v2aVar.getChildCount(); i++) {
                if (v2aVar.getChildAt(i) instanceof h3a) {
                    h3a h3aVar = (h3a) v2aVar.getChildAt(i);
                    gm gmVar = h3aVar.e;
                    if (gmVar == null || gmVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = h3aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            h3aVar.e(z2, z);
                        }
                    } else {
                        h3aVar.e(z2, z);
                    }
                }
            }
            v2aVar.invalidate();
        }
    }

    public final void y(tl tlVar, View view) {
        Integer num;
        this.o1 = (tlVar == null || (num = tlVar.G) == null) ? 0 : num.intValue();
        this.p1 = tlVar;
        this.r1 = view;
        if (this.J && tlVar != null) {
            tlVar.n = this;
        }
        invalidate();
    }

    public final void z(boolean z, boolean z2) {
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        v2a v2aVar = this.i0;
        byte b = 0;
        v2aVar.setVisibility(0);
        l2a l2aVar = this.j0;
        l2aVar.setVisibility(0);
        ValueAnimator valueAnimator = this.G1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.J1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.J1 = null;
        }
        byte b3 = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G1 = ofFloat;
        ofFloat.addUpdateListener(new e2a(this, z, b));
        this.G1.addListener(new r2a(this, z, b));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(t43.h);
        this.G1.start();
        km8.t(((View) v2aVar.getParent()).animate().translationY((this.H1 && z2) ? -gl.M(36.0f) : 0.0f).setUpdateListener(new a2a(this, b3)), t43.f, 160L);
        if (this.H1 && z2) {
            l2aVar.setPadding(gl.M(5.0f), gl.M(54.0f), gl.M(5.0f), gl.M(38.0f));
        } else {
            l2aVar.setPadding(gl.M(5.0f), gl.M(54.0f), gl.M(5.0f), gl.M(38.0f));
        }
        f();
    }

    public void l() {
    }

    public void p() {
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnRecentClearedListener(x3a x3aVar) {
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
    }

    public void q(h3a h3aVar, e79 e79Var) {
    }

    public void setSelectedReactions(HashSet<e79> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((e79) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((e79) arrayList.get(i)).g));
            }
        }
    }

    public y3a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, kqb kqbVar, int i2) {
        this(eVar, context, z, num, i, z2, kqbVar, i2, pqb.v0(pqb.v6, kqbVar));
    }

    public y3a(e eVar, Context context, boolean z, Integer num, int i, kqb kqbVar) {
        this(eVar, context, z, num, i, true, kqbVar, 16);
    }
}
