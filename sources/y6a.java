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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class y6a extends FrameLayout implements as7, ptb {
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
    public c6a H;
    public final ArrayList H0;
    public boolean H1;
    public w6a I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public b5a K1;
    public final HashSet L;
    public final ArrayList L0;
    public k27 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public h6a P;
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
    public q5b S1;
    public final ArrayList T;
    public h6a T0;
    public final b5a T1;
    public boolean U;
    public boolean U0;
    public final b5a U1;
    public y5a V;
    public float V0;
    public n6a V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public em X0;
    public ValueAnimator X1;
    public n5a Y0;
    public final co Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final stb a1;
    public Integer a2;
    public int b;
    public final s5a b0;
    public float b1;
    public int c;
    public final z81 c0;
    public float c1;
    public int d;
    public final b14[] d0;
    public final e d1;
    public int e;
    public b14 e0;
    public final byte e1;
    public int f;
    public final q5a f0;
    public final w5a f1;
    public final p5a g0;
    public int g1;
    public int h;
    public final sw8 h0;
    public boolean h1;
    public final v5a i0;
    public boolean i1;
    public final l5a j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final fu l0;
    public PorterDuffColorFilter l1;
    public final bf0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final i82 o0;
    public int o1;
    public final View p0;
    public cm p1;
    public final x5a q0;
    public Rect q1;
    public int r;
    public final i6a r0;
    public View r1;
    public int s;
    public final m5a s0;
    public float s1;
    public final e07 t0;
    public h6a t1;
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
    public y6a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, stb stbVar, int i2, int i3) {
        super(context);
        int i4;
        float f;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        float f2;
        l5a l5aVar;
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
        this.W = ygc.t0;
        this.d0 = new b14[2];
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
        this.T1 = new b5a(this, (byte) 3);
        this.U1 = new b5a(this, (byte) 4);
        this.Y1 = new co((int[]) null);
        this.Z1 = new Paint();
        this.a1 = stbVar;
        this.a0 = i11;
        this.O0 = z;
        this.d1 = eVar;
        SharedPreferences e1 = ah7.e1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.P0 = e1.getInt(sb.toString(), 0) < 3;
        this.g1 = i12;
        this.m1 = i12 == wtb.v0(wtb.v6, stbVar);
        paint.setColor(wtb.v0(wtb.i6, stbVar));
        paint2.setColor(mo2.o(i12, 30));
        this.l1 = new PorterDuffColorFilter(i12, PorterDuff.Mode.SRC_IN);
        this.Z0 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(yze.b(num.intValue(), pl.M(26.0f), pl.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > pl.M(170.0f);
        setFocusableInTouchMode(true);
        byte b = 15;
        if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10 || i11 == 2 || i11 == 5 || i11 == 7) {
            this.e1 = i2;
            setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
            setOnTouchListener(new a7(this, b));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.n0 = view;
            Drawable mutate = getResources().getDrawable(R.drawable.shadowed_bubble1).mutate();
            uub.x(this, mutate, wtb.G8, stbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, sye.d(10, 10.0f, (m() ? 80 : 48) | 3, (valueOf.intValue() / pl.p) + (z6 ? -12 : 4), m() ? (byte) 0 : this.e1, 0.0f, m() ? this.e1 : (byte) 0));
        }
        z81 z81Var = new z81((Object) this, context, (Object) stbVar, (byte) 17);
        this.c0 = z81Var;
        boolean z7 = i11 == 3 || i11 == 4;
        Integer num4 = valueOf;
        s5a s5aVar = new s5a(this, context, z7, z7, stbVar, num4);
        Integer num5 = num4;
        stb stbVar2 = stbVar;
        this.b0 = s5aVar;
        if (!z7) {
            s5aVar.setOutlineProvider(new t5a(this, num5));
            s5aVar.setClipToOutline(true);
            if (z7) {
                s5aVar.setElevation(2.0f);
            }
        }
        if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10 || i11 == 2 || i11 == 5 || i11 == 15) {
            s5aVar.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        }
        s5aVar.addView(z81Var, sye.c(-1.0f, -1));
        if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 2) {
            i4 = 7;
        } else {
            i4 = 7;
            if (i11 != 7) {
                f = 0.0f;
                addView(s5aVar, sye.d(-1, -1.0f, es7.D1, 0.0f, f, 0.0f, !m() ? this.e1 + 6 : 0.0f));
                if (num5 == null) {
                    i6 = 14;
                    i82 i82Var = new i82(context, (byte) 24);
                    this.o0 = i82Var;
                    Drawable drawable = getResources().getDrawable(R.drawable.shadowed_bubble2_half);
                    uub.x(this, drawable, wtb.G8, stbVar2, PorterDuff.Mode.MULTIPLY);
                    i82Var.setBackground(drawable);
                    i5 = 3;
                    addView(i82Var, sye.d(17, 9.0f, (m() ? 80 : 48) | 3, (num5.intValue() / pl.p) + (z6 ? -25 : 10), m() ? 0.0f : this.e1 + 5, 0.0f, m() ? this.e1 + 14 : 0.0f));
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
                    stb stbVar3 = stbVar2;
                    int i14 = i11;
                    int i15 = i6;
                    u5a u5aVar = new u5a(this, context, stbVar3, z4, z5, i14, z8 ? new zo9(this, eVar, (byte) 25) : null, i12, i);
                    y04 y04Var = u5aVar.y;
                    if (y04Var != null) {
                        y04Var.setOnLongClickListener(new mt(this, (byte) 15));
                    }
                    u5aVar.U = false;
                    if (i14 == 4) {
                        u5aVar.setAnimatedEmojiCacheType(13);
                    } else {
                        u5aVar.setAnimatedEmojiCacheType((i14 == 0 || i14 == 12 || i14 == 2) ? 6 : 5);
                    }
                    u5aVar.O = num7 == null;
                    u5aVar.setPaddingLeft(i14 == 6 ? 10.0f : 5.0f);
                    if (i14 != i15 && i14 != 8 && i14 != 13) {
                        this.b0.addView(u5aVar, sye.c(36.0f, -1));
                    }
                    this.d0[i13] = u5aVar;
                    i12 = i3;
                    i11 = i14;
                    i6 = i15;
                    stbVar2 = stbVar3;
                    i7 = i13 + 1;
                    num5 = num7;
                }
                Integer num8 = num5;
                stb stbVar4 = stbVar2;
                i8 = i11;
                i9 = i6;
                b14[] b14VarArr = this.d0;
                this.e0 = b14VarArr[0];
                b14VarArr[1].setVisibility(8);
                q5a q5aVar = new q5a(context, num8, (byte) 1);
                this.f0 = q5aVar;
                uub.h(wtb.d7, stbVar4, q5aVar);
                if (i8 != i9 || i8 == 8 || i8 == 13) {
                    f2 = 1.0f;
                } else {
                    f2 = 1.0f;
                    this.b0.addView(q5aVar, sye.d(-1, 1.0f / pl.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
                }
                pl.V3(q5aVar, true, f2, true, false);
                v5a v5aVar = new v5a(this, context, i8);
                this.i0 = v5aVar;
                w5a w5aVar = new w5a();
                this.f1 = w5aVar;
                w5aVar.c = (short) 220;
                w5aVar.e = (short) 260;
                w5aVar.f = (short) 160;
                w5aVar.g = (short) 160;
                w5aVar.m = false;
                k63 k63Var = k63.h;
                w5aVar.i = k63Var;
                w5aVar.C = false;
                v5aVar.setItemAnimator(w5aVar);
                v5aVar.setPadding(pl.M(5.0f), pl.M(2.0f), pl.M(5.0f), pl.M(38.0f));
                x5a x5aVar = new x5a(this);
                this.q0 = x5aVar;
                v5aVar.setAdapter(x5aVar);
                m5a m5aVar = new m5a(this, (byte) 1);
                this.s0 = m5aVar;
                v5aVar.setLayoutManager(m5aVar);
                m5aVar.O = new k5a(this, (byte) 0);
                sw8 sw8Var = new sw8(context, (byte) 6);
                this.h0 = sw8Var;
                fu fuVar = new fu(this, context);
                this.l0 = fuVar;
                fuVar.addView(v5aVar, sye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                sw8Var.addView(fuVar, sye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                l5aVar = new l5a(this, context);
                this.j0 = l5aVar;
                if (l5aVar.getItemAnimator() == null) {
                    f3 = 38.0f;
                    l5aVar.getItemAnimator().n(180L);
                    l5aVar.getItemAnimator().i = k63Var;
                } else {
                    f3 = 38.0f;
                }
                TextView textView = new TextView(context);
                if (i8 != 4) {
                    textView.setText(qf6.M0(2131747930, null));
                } else if (i8 == 0 || i8 == 13 || i8 == 12 || i8 == 11 || i8 == 9 || i8 == 10) {
                    textView.setText(qf6.M0(2131747931, null));
                } else if (i8 == 1 || i8 == 2) {
                    textView.setText(qf6.M0(2131747892, null));
                } else if (i8 == i9) {
                    textView.setText(qf6.M0(2131747932, null));
                } else {
                    textView.setText(qf6.M0(2131747921, null));
                }
                textView.setTextSize(1, 14.0f);
                uub.X(textView, wtb.Df, stbVar4);
                bf0 bf0Var = new bf0(context);
                this.m0 = bf0Var;
                FrameLayout frameLayout = new FrameLayout(context);
                this.k0 = frameLayout;
                float f4 = f2;
                frameLayout.addView(bf0Var, sye.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, sye.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
                frameLayout.setVisibility(8);
                frameLayout.setAlpha(0.0f);
                sw8Var.addView(frameLayout, sye.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
                l5aVar.setPadding(pl.M(5.0f), pl.M(54.0f), pl.M(5.0f), pl.M(f3));
                i6a i6aVar = new i6a(this);
                this.r0 = i6aVar;
                l5aVar.setAdapter(i6aVar);
                m5a m5aVar2 = new m5a(this, (byte) 0);
                l5aVar.setLayoutManager(m5aVar2);
                m5aVar2.O = new k5a(this, (byte) 1);
                l5aVar.setVisibility(8);
                sw8Var.addView(l5aVar, sye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                this.b0.addView(sw8Var, sye.d(-1, -1.0f, 48, 0.0f, (i8 != 8 || i8 == 13 || i8 == i9) ? 0.0f : (f4 / pl.p) + 36.0f, 0.0f, 0.0f));
                e07 e07Var = new e07(v5aVar, m5aVar);
                this.t0 = e07Var;
                e07Var.r = new ey3(this, (byte) 3);
                e07Var.n = new c5a(this);
                o5a o5aVar = new o5a(this, i8, context, stbVar4, num);
                v5aVar.X0 = o5aVar;
                cy4 cy4Var = (cy4) v5aVar.L1.b;
                cy4Var.t = true;
                cy4Var.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
                l5aVar.X0 = o5aVar;
                cy4 cy4Var2 = (cy4) l5aVar.L1.b;
                cy4Var2.t = true;
                cy4Var2.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
                g1a g1aVar = new g1a(this, i8, (byte) 1);
                v5aVar.setOnItemClickListener(g1aVar);
                l5aVar.setOnItemClickListener(g1aVar);
                p5a p5aVar = new p5a(this, context, z2);
                this.g0 = p5aVar;
                p5aVar.setTranslationY(-pl.M(52.0f));
                p5aVar.setVisibility(4);
                sw8Var.addView(p5aVar, sye.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
                q5a q5aVar2 = new q5a(context, num8, (byte) 0);
                Drawable drawable2 = getResources().getDrawable(R.drawable.gradient_top);
                int i16 = wtb.G8;
                qub K = uub.K(0.8f, i16);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                uub.k(q5aVar2, drawable2, K.a, -1, 2, K.d, stbVar, mode);
                q5aVar2.setBackground(drawable2);
                q5aVar2.setAlpha(0.0f);
                this.b0.addView(q5aVar2, sye.d(-1, 20.0f, 55, 0.0f, (f4 / pl.p) + 36.0f, 0.0f, 0.0f));
                View view2 = new View(context);
                this.p0 = view2;
                Drawable drawable3 = getResources().getDrawable(R.drawable.gradient_bottom);
                uub.x(this, drawable3, i16, stbVar, mode);
                if (i == i9) {
                    view2.setBackground(drawable3);
                }
                view2.setAlpha(0.0f);
                this.b0.addView(view2, sye.e(-1, 20, 87));
                View view3 = new View(context);
                this.u0 = view3;
                view3.setAlpha(0.0f);
                view3.setBackgroundColor(-16777216);
                this.b0.addView(view3, sye.c(-1.0f, -1));
                int i17 = this.W;
                iw6.d0(i17);
                iw6.d0(i17).D(5);
                if (i != i9) {
                    ah7.s1(this.W).E0();
                } else if (i == 1 || i == 11 || i == 2 || i == 6 || i == 13) {
                    iw6.d0(i17).C();
                } else if (i == 9 || i == 10) {
                    if (ah7.s1(i17).a4.getBoolean("resetemojipacks", true)) {
                        iw6.d0(i17).c1(5, false, false);
                        ah7.s1(i17).a4.edit().putBoolean("resetemojipacks", false).commit();
                    }
                    iw6.d0(i17).N(2, false);
                    iw6.d0(i17).a1();
                    iw6.d0(i17).n0(new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), false);
                } else if (i == 0 || i == 12) {
                    iw6.d0(i17).N(0, true);
                    iw6.d0(i17).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
                } else if (i == 3) {
                    iw6.d0(i17).x();
                } else if (i == 4) {
                    iw6.d0(i17).Y0(false, true, false, 0);
                    iw6.d0(i17).D(0);
                }
                this.W0.m0(7);
                i10 = this.a0;
                if (i10 != 3 || i10 == 4 || i10 == 6) {
                    z3 = true;
                } else {
                    qy2 qy2Var = dr5.z().p;
                    if (((CountDownLatch) qy2Var.c) == null) {
                        z3 = true;
                        qy2Var.c = new CountDownLatch(1);
                    } else {
                        z3 = true;
                    }
                    nm5.g = z3;
                }
                B(z3, false, z3);
            }
        }
        f = this.e1 + 6;
        addView(s5aVar, sye.d(-1, -1.0f, es7.D1, 0.0f, f, 0.0f, !m() ? this.e1 + 6 : 0.0f));
        if (num5 == null) {
        }
        if (eVar != null) {
        }
        i7 = 0;
        while (true) {
            if (i7 < 2) {
            }
            this.d0[i13] = u5aVar;
            i12 = i3;
            i11 = i14;
            i6 = i15;
            stbVar2 = stbVar3;
            i7 = i13 + 1;
            num5 = num7;
        }
        Integer num82 = num5;
        stb stbVar42 = stbVar2;
        i8 = i11;
        i9 = i6;
        b14[] b14VarArr2 = this.d0;
        this.e0 = b14VarArr2[0];
        b14VarArr2[1].setVisibility(8);
        q5a q5aVar3 = new q5a(context, num82, (byte) 1);
        this.f0 = q5aVar3;
        uub.h(wtb.d7, stbVar42, q5aVar3);
        if (i8 != i9) {
        }
        f2 = 1.0f;
        pl.V3(q5aVar3, true, f2, true, false);
        v5a v5aVar2 = new v5a(this, context, i8);
        this.i0 = v5aVar2;
        w5a w5aVar2 = new w5a();
        this.f1 = w5aVar2;
        w5aVar2.c = (short) 220;
        w5aVar2.e = (short) 260;
        w5aVar2.f = (short) 160;
        w5aVar2.g = (short) 160;
        w5aVar2.m = false;
        k63 k63Var2 = k63.h;
        w5aVar2.i = k63Var2;
        w5aVar2.C = false;
        v5aVar2.setItemAnimator(w5aVar2);
        v5aVar2.setPadding(pl.M(5.0f), pl.M(2.0f), pl.M(5.0f), pl.M(38.0f));
        x5a x5aVar2 = new x5a(this);
        this.q0 = x5aVar2;
        v5aVar2.setAdapter(x5aVar2);
        m5a m5aVar3 = new m5a(this, (byte) 1);
        this.s0 = m5aVar3;
        v5aVar2.setLayoutManager(m5aVar3);
        m5aVar3.O = new k5a(this, (byte) 0);
        sw8 sw8Var2 = new sw8(context, (byte) 6);
        this.h0 = sw8Var2;
        fu fuVar2 = new fu(this, context);
        this.l0 = fuVar2;
        fuVar2.addView(v5aVar2, sye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        sw8Var2.addView(fuVar2, sye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        l5aVar = new l5a(this, context);
        this.j0 = l5aVar;
        if (l5aVar.getItemAnimator() == null) {
        }
        TextView textView2 = new TextView(context);
        if (i8 != 4) {
        }
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.Df, stbVar42);
        bf0 bf0Var2 = new bf0(context);
        this.m0 = bf0Var2;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k0 = frameLayout2;
        float f42 = f2;
        frameLayout2.addView(bf0Var2, sye.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout2.addView(textView2, sye.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        frameLayout2.setAlpha(0.0f);
        sw8Var2.addView(frameLayout2, sye.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        l5aVar.setPadding(pl.M(5.0f), pl.M(54.0f), pl.M(5.0f), pl.M(f3));
        i6a i6aVar2 = new i6a(this);
        this.r0 = i6aVar2;
        l5aVar.setAdapter(i6aVar2);
        m5a m5aVar22 = new m5a(this, (byte) 0);
        l5aVar.setLayoutManager(m5aVar22);
        m5aVar22.O = new k5a(this, (byte) 1);
        l5aVar.setVisibility(8);
        sw8Var2.addView(l5aVar, sye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.addView(sw8Var2, sye.d(-1, -1.0f, 48, 0.0f, (i8 != 8 || i8 == 13 || i8 == i9) ? 0.0f : (f42 / pl.p) + 36.0f, 0.0f, 0.0f));
        e07 e07Var2 = new e07(v5aVar2, m5aVar3);
        this.t0 = e07Var2;
        e07Var2.r = new ey3(this, (byte) 3);
        e07Var2.n = new c5a(this);
        o5a o5aVar2 = new o5a(this, i8, context, stbVar42, num);
        v5aVar2.X0 = o5aVar2;
        cy4 cy4Var3 = (cy4) v5aVar2.L1.b;
        cy4Var3.t = true;
        cy4Var3.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        l5aVar.X0 = o5aVar2;
        cy4 cy4Var22 = (cy4) l5aVar.L1.b;
        cy4Var22.t = true;
        cy4Var22.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        g1a g1aVar2 = new g1a(this, i8, (byte) 1);
        v5aVar2.setOnItemClickListener(g1aVar2);
        l5aVar.setOnItemClickListener(g1aVar2);
        p5a p5aVar2 = new p5a(this, context, z2);
        this.g0 = p5aVar2;
        p5aVar2.setTranslationY(-pl.M(52.0f));
        p5aVar2.setVisibility(4);
        sw8Var2.addView(p5aVar2, sye.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        q5a q5aVar22 = new q5a(context, num82, (byte) 0);
        Drawable drawable22 = getResources().getDrawable(R.drawable.gradient_top);
        int i162 = wtb.G8;
        qub K2 = uub.K(0.8f, i162);
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        uub.k(q5aVar22, drawable22, K2.a, -1, 2, K2.d, stbVar, mode2);
        q5aVar22.setBackground(drawable22);
        q5aVar22.setAlpha(0.0f);
        this.b0.addView(q5aVar22, sye.d(-1, 20.0f, 55, 0.0f, (f42 / pl.p) + 36.0f, 0.0f, 0.0f));
        View view22 = new View(context);
        this.p0 = view22;
        Drawable drawable32 = getResources().getDrawable(R.drawable.gradient_bottom);
        uub.x(this, drawable32, i162, stbVar, mode2);
        if (i == i9) {
        }
        view22.setAlpha(0.0f);
        this.b0.addView(view22, sye.e(-1, 20, 87));
        View view32 = new View(context);
        this.u0 = view32;
        view32.setAlpha(0.0f);
        view32.setBackgroundColor(-16777216);
        this.b0.addView(view32, sye.c(-1.0f, -1));
        int i172 = this.W;
        iw6.d0(i172);
        iw6.d0(i172).D(5);
        if (i != i9) {
        }
        this.W0.m0(7);
        i10 = this.a0;
        if (i10 != 3) {
        }
        z3 = true;
        B(z3, false, z3);
    }

    public static void D(int i, bf0 bf0Var) {
        List list;
        er5 b;
        String str;
        if (bf0Var != null) {
            ArrayList arrayList = new ArrayList(iw6.d0(i).t0[1]);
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
                        if (document2 != null && list.contains(u87.V(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(iw6.d0(i).t0(5));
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
                            if (document3 != null && list.contains(u87.V(document3, null, null))) {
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
                cmb d = nr3.d(document.thumbs, wtb.m6, 0.2f, false);
                TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = er5.b(document);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && u87.L2(document, false)) {
                        d.e = 512;
                        d.f = 512;
                    }
                    b = er5.b(document);
                    str = "36_36";
                }
                bf0Var.setLayerNum(7);
                bf0Var.setRoundRadius(pl.M(4.0f));
                bf0Var.k(b, str, er5.c(x, document), "36_36", d, document);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCacheType() {
        int i = 13;
        int i2 = this.a0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return em.f();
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
                e = a10.e(a.b, R.drawable.msg_filled_blocked);
                this.k1 = e;
            } else {
                e = a10.e(a.b, R.drawable.msg_settings_premium);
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
        String c = tx3.c(str);
        int i = 0;
        while (true) {
            if (i >= tL_messages_stickerSet.packs.size()) {
                j = 0;
                break;
            }
            if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(tx3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
        iw6.d0(i);
        zArr[i] = true;
        iw6.d0(i).D(5);
        iw6.d0(i).N(0, true);
        iw6.d0(i).C();
        iw6.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        iw6.d0(i).R();
        iw6.d0(i).x();
        n8b.F3.c(i, 1, new ei3(i, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigReactionAnimatedEmoji(em emVar) {
        em emVar2;
        if (!this.J || (emVar2 = this.X0) == emVar) {
            return;
        }
        if (emVar2 != null) {
            emVar2.o(this);
        }
        this.X0 = emVar;
        if (emVar != null) {
            emVar.setColorFilter(this.l1);
            this.X0.b(this);
        }
    }

    public final void A(Long l) {
        this.L.remove(l);
        v5a v5aVar = this.i0;
        if (v5aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < v5aVar.getChildCount(); i2++) {
                if (v5aVar.getChildAt(i2) instanceof h6a) {
                    h6a h6aVar = (h6a) v5aVar.getChildAt(i2);
                    pm pmVar = h6aVar.e;
                    if (pmVar == null || pmVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = h6aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            h6aVar.f();
                        }
                    } else {
                        h6aVar.f();
                    }
                    z = true;
                }
            }
            v5aVar.invalidate();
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
            x5a x5aVar = this.q0;
            if (x5aVar != null) {
                x5aVar.g(i);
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
    /* JADX WARN: Removed duplicated region for block: B:231:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0b50  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0b5e  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0b77  */
    /* JADX WARN: Removed duplicated region for block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0b6f  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0b56  */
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
        v5a v5aVar;
        int i12;
        int i13;
        ArrayList arrayList7;
        HashSet hashSet2;
        SparseIntArray sparseIntArray3;
        iw6 iw6Var;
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
        iw6 d0 = iw6.d0(i20);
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
        iw6 iw6Var2 = d0;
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
                tL_emojiList = iw6.d0(i20).O1;
                if (tL_emojiList != null && (arrayList3 = tL_emojiList.document_id) != null && !arrayList3.isEmpty()) {
                    i2 = 0;
                    while (i2 < tL_emojiList.document_id.size()) {
                        arrayList16.add(new pm(tL_emojiList.document_id.get(i2).longValue(), (Paint.FontMetricsInt) null));
                        i2++;
                        tL_emojiList = tL_emojiList;
                    }
                    for (i3 = 0; i3 < arrayList16.size(); i3++) {
                        arrayList14.add(Long.valueOf((((pm) arrayList16.get(i3)).getDocumentId() * 13) + 43223));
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
                    ArrayList arrayList24 = iw6.d0(i20).n;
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
                    String str = ygc.h(i20).f0;
                    if (str != null) {
                        TLRPC.TL_messages_stickerSet q0 = iw6.d0(i20).q0(str);
                        tL_messages_stickerSet = q0 == null ? iw6.d0(i20).o0(str) : q0;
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
                                arrayList16.add(new pm(tL_messages_stickerSet.documents.get(i27), (Paint.FontMetricsInt) null));
                                i27++;
                                tL_messages_stickerSet = tL_messages_stickerSet;
                            }
                        }
                        for (int i28 = 0; i28 < arrayList16.size(); i28++) {
                            arrayList14.add(Long.valueOf((((pm) arrayList16.get(i28)).getDocumentId() * 13) + 43223));
                            this.v0++;
                        }
                    }
                }
            } else if (this.R) {
                arrayList20.addAll(iw6.d0(i20).g0[0]);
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
                TLRPC.TL_emojiList tL_emojiList3 = this.S ? iw6.d0(i20).M1 : iw6.d0(i20).N1;
                if (tL_emojiList3 != null && (arrayList12 = tL_emojiList3.document_id) != null && !arrayList12.isEmpty()) {
                    g34 g34Var = new g34();
                    g34Var.f = true;
                    g34Var.g = false;
                    g34Var.h = true;
                    g34Var.e = true;
                    g34Var.b = new TLRPC.TL_stickerSet();
                    g34Var.a = tL_emojiList3.document_id.get(0);
                    arrayList19.size();
                    arrayList19.add(g34Var);
                    int i30 = 0;
                    while (i30 < tL_emojiList3.document_id.size()) {
                        arrayList16.add(new pm(tL_emojiList3.document_id.get(i30).longValue(), (Paint.FontMetricsInt) null));
                        i30++;
                        tL_emojiList3 = tL_emojiList3;
                    }
                    for (int i31 = 0; i31 < arrayList16.size(); i31++) {
                        arrayList14.add(Long.valueOf((((pm) arrayList16.get(i31)).getDocumentId() * 13) + 43223));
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
            if ((i21 != 9 || i21 == 10) && (tL_emojiList2 = iw6.d0(i20).P1) != null) {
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
                        if (((ga9) arrayList26.get(i33)).e) {
                            arrayList11.add((ga9) arrayList26.remove(i33));
                            i33--;
                        }
                        i33++;
                    }
                    if (i21 != 8 || i21 == 11 || i21 == 13) {
                        arrayList17.addAll(arrayList26);
                    } else {
                        for (int i34 = 0; i34 < 16; i34++) {
                            if (!arrayList26.isEmpty()) {
                                arrayList17.add((ga9) arrayList26.remove(0));
                            }
                        }
                    }
                    i16 = 0;
                    while (i16 < arrayList17.size()) {
                        arrayList14.add(Long.valueOf((((ga9) arrayList17.get(i16)).hashCode() * 13) - 5632));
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
                                if (((ga9) arrayList26.get(i18)).g != 0) {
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
                            } else if (ygc.h(i20).p()) {
                                int i36 = this.v0;
                                this.v0 = i36 + 1;
                                this.h = i36;
                                arrayList14.add(5L);
                            }
                        }
                        this.b = this.v0;
                        arrayList18.addAll(arrayList26);
                        for (i19 = 0; i19 < arrayList18.size(); i19++) {
                            arrayList14.add(Long.valueOf((((ga9) arrayList18.get(i19)).h * 13) + (z7 ? 4235 : -3142)));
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
                            arrayList14.add(Long.valueOf(((ga9) arrayList11.get(i17)).c * 19));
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
                    iw6 d02 = iw6.d0(i20);
                    Long[] lArr = d02.G0;
                    ArrayList[] arrayListArr = d02.F0;
                    if (!d02.H0[0]) {
                        d02.N(0, true);
                    } else if (arrayListArr[0] == null || (lArr[0] != null && (System.currentTimeMillis() / 1000) - lArr[0].longValue() > 1800)) {
                        d02.N(0, false);
                    }
                    ArrayList arrayList27 = arrayListArr[0];
                    TLRPC.TL_messages_stickerSet n0 = iw6.d0(i20).n0((i21 == 0 || i21 == 12) ? new TLRPC.TL_inputStickerSetEmojiDefaultStatuses() : new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), true);
                    if (n0 != null) {
                        if (i != 0) {
                            this.v0++;
                            arrayList14.add(2L);
                        }
                        if (i21 == 0 || i21 == 12) {
                            R = iw6.d0(i20).R();
                        } else {
                            iw6 d03 = iw6.d0(i20);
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
                                arrayList16.add(new pm(n0.documents.get(i38), (Paint.FontMetricsInt) null));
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
                                Long h = mhc.h((TLRPC.EmojiStatus) obj);
                                if (h != null) {
                                    while (true) {
                                        if (i5 >= arrayList16.size()) {
                                            ArrayList arrayList29 = arrayList27;
                                            int i40 = size5;
                                            arrayList16.add(new pm(h.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                            arrayList27 = arrayList29;
                                            size5 = i40;
                                        } else {
                                            i5 = ((pm) arrayList16.get(i5)).getDocumentId() != h.longValue() ? i5 + 1 : 0;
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
                                Long h2 = mhc.h((TLRPC.EmojiStatus) obj2);
                                if (h2 != null) {
                                    while (true) {
                                        if (i7 >= arrayList16.size()) {
                                            arrayList16.add(new pm(h2.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                        } else {
                                            i7 = ((pm) arrayList16.get(i7)).getDocumentId() != h2.longValue() ? i7 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (arrayList16.size() <= 40 - i || this.D0) {
                            for (int i42 = 0; i42 < arrayList16.size(); i42++) {
                                arrayList14.add(Long.valueOf((((pm) arrayList16.get(i42)).getDocumentId() * 13) + 43223));
                                this.v0++;
                            }
                        } else {
                            for (int i43 = 0; i43 < 39 - i; i43++) {
                                arrayList14.add(Long.valueOf((((pm) arrayList16.get(i43)).getDocumentId() * 13) + 43223));
                                this.v0++;
                            }
                            arrayList14.add(Long.valueOf(((((arrayList16.size() - 40) + i) + 1) * 13) - 5531));
                            c6a c6aVar = this.H;
                            if (c6aVar != null) {
                                TextView textView = c6aVar.a;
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
                t2b D = c3b.v(i20, false).D(getDialogId(), true);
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
                String[][] strArr = nz3.f;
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
                                        z6 = u87.C4(tL_messages_stickerSet2.documents.get(0));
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
                            g34 g34Var2 = new g34();
                            g34Var2.f = true;
                            g34Var2.g = false;
                            g34Var2.h = true;
                            if (i21 == 4) {
                                g34Var2.e = false;
                            } else {
                                g34Var2.e = !u87.V3(tL_messages_stickerSet2);
                            }
                            g34Var2.b = tL_messages_stickerSet2.set;
                            g34Var2.c = i(tL_messages_stickerSet2.documents, hashSet);
                            arrayList19.size();
                            arrayList19.add(g34Var2);
                            this.v0 = g34Var2.c.size() + this.v0;
                            for (int i48 = 0; i48 < g34Var2.c.size(); i48++) {
                                arrayList14.add(Long.valueOf((((TLRPC.Document) g34Var2.c.get(i48)).id * 13) + 3212));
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
                                if (((g34) arrayList19.get(i50)).b.id == stickerSet4.id) {
                                    arrayList10 = arrayList19;
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    sparseIntArray4 = sparseIntArray14;
                                    iw6Var = iw6Var2;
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
                                    iw6Var = iw6Var2;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    sparseIntArray3 = sparseIntArray11;
                                    i14 = 10;
                                    TLRPC.TL_messages_stickerSet m0 = iw6Var.m0(iw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    if (m0 != null) {
                                        arrayList9 = m0.documents;
                                        z5 = u87.V3(m0);
                                        tL_inputStickerSetID = null;
                                        if (arrayList9 != null || (((i21 == 5 || i21 == 7) && (arrayList9.isEmpty() || !u87.C4(arrayList9.get(0)))) || ((i21 == i14 || i21 == 9) && !stickerSet.channel_emoji_status))) {
                                            arrayList10 = arrayList8;
                                        } else {
                                            sparseIntArray15.put(this.v0, arrayList8.size());
                                            sparseIntArray4.put(arrayList8.size(), this.v0);
                                            this.v0++;
                                            arrayList14.add(Long.valueOf((stickerSet.id * 13) + 9211));
                                            g34 g34Var3 = new g34();
                                            g34Var3.d = tL_inputStickerSetID;
                                            g34Var3.f = arrayList31.contains(Long.valueOf(stickerSet.id));
                                            g34Var3.g = true;
                                            if (i21 == 4) {
                                                g34Var3.e = false;
                                            } else {
                                                g34Var3.e = !z5;
                                            }
                                            g34Var3.b = stickerSet;
                                            g34Var3.c = i(arrayList9, hashSet2);
                                            arrayList8.size();
                                            g34Var3.h = this.B0.contains(Long.valueOf(g34Var3.b.id));
                                            if (g34Var3.c.size() <= 24 || g34Var3.h) {
                                                sparseIntArray5 = sparseIntArray3;
                                                this.v0 = g34Var3.c.size() + this.v0;
                                                for (int i52 = 0; i52 < g34Var3.c.size(); i52++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) g34Var3.c.get(i52)).id * 13) + 3212));
                                                }
                                            } else {
                                                this.v0 += 24;
                                                for (int i53 = 0; i53 < 23; i53++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) g34Var3.c.get(i53)).id * 13) + 3212));
                                                }
                                                arrayList14.add(Long.valueOf(((g34Var3.c.size() - 23) * 169) + ((stickerSet.id * 13) - 5531)));
                                                sparseIntArray5 = sparseIntArray3;
                                                sparseIntArray5.put(this.v0 - 1, arrayList8.size());
                                            }
                                            if (g34Var3.f || i21 == 4 || i21 == 5 || i21 == 7 || i21 == 6) {
                                                sparseIntArray3 = sparseIntArray5;
                                                sparseIntArray6 = sparseIntArray13;
                                            } else {
                                                sparseIntArray6 = sparseIntArray13;
                                                sparseIntArray6.put(this.v0, arrayList8.size());
                                                this.v0++;
                                                sparseIntArray3 = sparseIntArray5;
                                                arrayList14.add(Long.valueOf((stickerSet.id * 13) + 3321));
                                            }
                                            arrayList10 = arrayList8;
                                            arrayList10.add(g34Var3);
                                        }
                                    } else {
                                        tL_inputStickerSetID = iw6.b0(stickerSetCovered.set);
                                        arrayList9 = new ArrayList<>();
                                        z5 = true;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    }
                                } else {
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    iw6Var = iw6Var2;
                                    i14 = 10;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        ArrayList<TLRPC.Document> arrayList35 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                        z5 = u87.U3(stickerSetCovered);
                                        arrayList9 = arrayList35;
                                        tL_inputStickerSetID = null;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    } else {
                                        arrayList9 = null;
                                        tL_inputStickerSetID = null;
                                        z5 = false;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    }
                                }
                            }
                        }
                        sparseIntArray6 = sparseIntArray13;
                        sparseIntArray14 = sparseIntArray4;
                        iw6Var2 = iw6Var;
                        sparseIntArray13 = sparseIntArray6;
                        sparseIntArray11 = sparseIntArray3;
                        arrayList23 = arrayList7;
                        i11 = 14;
                        hashSet = hashSet2;
                        arrayList19 = arrayList10;
                        i49 = i13 + 1;
                    }
                }
                arrayList6 = arrayList19;
            }
            if (i21 != i11 && i21 != 8 && i21 != 13) {
                this.e0.p(arrayList6);
            }
            v5aVar = this.i0;
            if (z9) {
                v5aVar.setItemAnimator(null);
            } else {
                v5aVar.setItemAnimator(this.f1);
            }
            x5a x5aVar = this.q0;
            if (z3) {
                i12 = 0;
                x5aVar.f();
            } else {
                i12 = 0;
                b38.a(new v62(this, arrayList15, (byte) 5), false).c(x5aVar);
            }
            if (v5aVar.K1) {
                v5aVar.z0(i12);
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
        tL_emojiList = iw6.d0(i20).O1;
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
        t2b D2 = c3b.v(i20, false).D(getDialogId(), true);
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
        v5aVar = this.i0;
        if (z9) {
        }
        x5a x5aVar2 = this.q0;
        if (z3) {
        }
        if (v5aVar.K1) {
        }
    }

    public final void C() {
        p5a p5aVar = this.g0;
        if (p5aVar == null) {
            return;
        }
        if (this.A1) {
            p5aVar.clearAnimation();
            p5aVar.setVisibility(0);
            p5aVar.animate().translationY(0.0f).start();
            return;
        }
        v5a v5aVar = this.i0;
        if (v5aVar.getChildCount() <= 0) {
            p5aVar.setTranslationY(-pl.M(52.0f));
            return;
        }
        View childAt = v5aVar.getChildAt(0);
        if (RecyclerView.S(childAt) != this.a || !"searchbox".equals(childAt.getTag())) {
            p5aVar.setTranslationY(-pl.M(52.0f));
        } else {
            p5aVar.setVisibility(0);
            p5aVar.setTranslationY(childAt.getY());
        }
    }

    public final void E(float f) {
        View view = this.n0;
        if (view != null) {
            float interpolation = k63.g.getInterpolation(yze.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            view.setScaleY(interpolation * (m() ? -1 : 1));
        }
        i82 i82Var = this.o0;
        if (i82Var != null) {
            float a = yze.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            i82Var.setAlpha(a);
            i82Var.setScaleX(a);
            i82Var.setScaleY(a * (m() ? -1 : 1));
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = yze.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = yze.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = yze.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = yze.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        k63 k63Var = k63.h;
        float interpolation2 = k63Var.getInterpolation(a2);
        float interpolation3 = k63Var.getInterpolation(a3);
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
        s5a s5aVar = this.b0;
        s5aVar.setTranslationY(pl.M(-5.0f) * f4);
        if (i82Var != null) {
            i82Var.setTranslationY(pl.M(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        s5aVar.invalidateOutline();
        if (i82Var != null) {
            i82Var.setAlpha(a5);
        }
        q5a q5aVar = this.f0;
        q5aVar.setAlpha(a5);
        q5aVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = q5aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(s5aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(s5aVar.getHeight(), 2.0d) + Math.pow(s5aVar.getWidth() - pivotX, 2.0d)));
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
            float s = pl.s(a4, (float) Math.sqrt(a10.x(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            v5a v5aVar = this.i0;
            if (i >= v5aVar.getChildCount()) {
                this.l0.invalidate();
                v5aVar.invalidate();
                return;
            }
            View childAt2 = v5aVar.getChildAt(i);
            if (childAt2 instanceof h6a) {
                h6a h6aVar = (h6a) childAt2;
                float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                if (m()) {
                    height2 = getMeasuredHeight() - height2;
                }
                float s2 = pl.s(a4, (float) Math.sqrt(a10.x(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                if (Float.isNaN(s2)) {
                    s2 = 0.0f;
                }
                h6aVar.setAnimatedScale(s2);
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

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.x0;
        b5a b5aVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                pl.r(b5aVar);
                pl.e3(b5aVar);
                return;
            }
            return;
        }
        if (i == es7.A0) {
            pl.r(b5aVar);
            pl.e3(b5aVar);
            return;
        }
        if (i == es7.C1) {
            pl.r(b5aVar);
            pl.e3(b5aVar);
            return;
        }
        if (i == es7.B0) {
            pl.r(b5aVar);
            pl.e3(b5aVar);
            return;
        }
        if (i != es7.l4) {
            if (i == es7.H3 && ((Long) objArr[0]).longValue() == ygc.h(this.W).e()) {
                pl.r(b5aVar);
                pl.e3(b5aVar);
                return;
            }
            return;
        }
        zm0 zm0Var = new zm0((byte) 12);
        v5a v5aVar = this.i0;
        pl.e0(v5aVar, zm0Var);
        if (v5aVar != null) {
            v5aVar.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        cm cmVar = this.p1;
        if (cmVar != null && (num = this.Z0) != null) {
            Rect bounds = cmVar.getBounds();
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
            View view3 = this.r1;
            float intValue = num.intValue() + f;
            float centerY = (scaleY - 1.0f) * (bounds.centerY() - (view3 == null ? 0.0f : view3.getPivotY()));
            boolean m = m();
            byte b = this.e1;
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + (!m ? pl.M(b) : getMeasuredHeight() - (pl.M(b) / 2.0f));
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.q1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            cm cmVar2 = this.p1;
            Rect rect = this.q1;
            int i = rect.left;
            Rect rect2 = this.q1;
            cmVar2.setBounds(i, rect.top, (int) ((rect.width() / scaleY) + i), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.q1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.p1.draw(canvas);
            cm cmVar3 = this.p1;
            cmVar3.w = alpha;
            cmVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        h6a h6aVar = this.t1;
        if (h6aVar == null || this.u1 == null || h6aVar.F == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, -getTranslationY());
        this.t1.F.setAlpha((int) (this.s1 * 255.0f));
        this.t1.F.setBounds(this.u1);
        this.t1.F.setColorFilter(new PorterDuffColorFilter(mo2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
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
            op8.s(this.p0.animate(), canScrollVertically ? 1.0f : 0.0f, 200L);
        }
    }

    public final boolean g() {
        if (this.U) {
            return true;
        }
        ValueAnimator valueAnimator = this.W1;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public q5b getCollectionParticles() {
        q5b q5bVar = this.S1;
        if (q5bVar != null) {
            return q5bVar;
        }
        q5b q5bVar2 = new q5b(1, 8);
        this.S1 = q5bVar2;
        return q5bVar2;
    }

    public long getDialogId() {
        return ygc.h(this.W).e();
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
                g34 g34Var = (g34) arrayList.get(i6);
                if (g34Var.h) {
                    return;
                }
                boolean z3 = i6 + 1 == arrayList.size();
                i4 = this.y0.get(i6);
                this.B0.add(Long.valueOf(g34Var.b.id));
                boolean z4 = g34Var.h;
                ArrayList arrayList2 = g34Var.c;
                i2 = 24;
                i3 = z4 ? arrayList2.size() : Math.min(24, arrayList2.size());
                num = g34Var.c.size() > 24 ? Integer.valueOf(i4 + 1 + i3) : null;
                g34Var.h = true;
                i5 = g34Var.c.size();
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
                    post(new b34(this, num2.intValue() > i2 / 2 ? 1.5f : 3.5f, num.intValue(), b));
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
            String k = a10.k(new StringBuilder("emoji"), (i == 0 || i == 12 || i == 9 || i == 10) ? "status" : "reaction", "usehint");
            int i2 = ah7.e1().getInt(k, 0);
            if (i2 <= 3) {
                ah7.e1().edit().putInt(k, i2 + 1).apply();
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
    public final void n(View view, pm pmVar) {
        k();
        if (pmVar != null) {
            int i = this.a0;
            if (i == 0 || i == 12 || i == 9 || i == 10) {
            }
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = pmVar.getDocumentId();
            TLRPC.Document document = pmVar.document;
            int i2 = this.W;
            if (document == null) {
                document = em.e(i2, pmVar.documentId);
            }
            if (!(view instanceof h6a)) {
                o(view, Long.valueOf(pmVar.documentId), document, null, null);
                return;
            }
            final h6a h6aVar = (h6a) view;
            if (h6aVar.w == null && (i == 0 || i == 12 || i == 9 || i == 10)) {
                iw6.d0(i2).F1(tL_emojiStatus);
            }
            if (i != 0 && i != 12 && i != 9 && i != 10 && i != 2) {
                o(view, Long.valueOf(pmVar.documentId), document, h6aVar.w, null);
                return;
            }
            TLRPC.Document document2 = document;
            if (!F(h6aVar.w)) {
                o(view, Long.valueOf(pmVar.documentId), document2, h6aVar.w, null);
                return;
            }
            final zt7 zt7Var = new zt7(this, view, pmVar, document2, h6aVar, (byte) 18);
            if (this.w1 != null || this.p1 == null) {
                zt7Var.run();
                return;
            }
            h6aVar.b = true;
            final Rect rect = new Rect();
            s5a s5aVar = this.b0;
            int left = s5aVar.getLeft();
            v5a v5aVar = this.i0;
            rect.set(h6aVar.getLeft() + v5aVar.getLeft() + left, h6aVar.getTop() + v5aVar.getTop() + s5aVar.getTop(), h6aVar.getRight() + v5aVar.getLeft() + s5aVar.getLeft(), h6aVar.getBottom() + v5aVar.getTop() + s5aVar.getTop());
            Drawable drawable = h6aVar.F;
            final em m = drawable instanceof em ? em.m(i2, ((em) drawable).h(), null, 7) : null;
            this.t1 = h6aVar;
            Rect rect2 = new Rect();
            this.u1 = rect2;
            rect2.set(rect);
            final boolean[] zArr = new boolean[1];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w1 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d5a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    cm cmVar;
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float v = dq1.v(floatValue, floatValue, floatValue, 1.0f);
                    y6a y6aVar = y6a.this;
                    y6aVar.n1 = v;
                    y6aVar.s1 = 1.0f - ((float) Math.pow(floatValue, 10.0d));
                    pl.Y1(rect, y6aVar.q1, floatValue, y6aVar.u1);
                    float scaleX = h6aVar.getScaleX() * Math.max(1.0f, y6aVar.v1.getInterpolation(yze.a((3.0f * floatValue) - 2.0f, 0.0f, 1.0f)));
                    y6aVar.u1.set((int) ep9.w(y6aVar.u1.width(), 2.0f, scaleX, r0.centerX()), (int) ep9.w(y6aVar.u1.height(), 2.0f, scaleX, y6aVar.u1.centerY()), (int) a10.B(y6aVar.u1.width(), 2.0f, scaleX, y6aVar.u1.centerX()), (int) a10.B(y6aVar.u1.height(), 2.0f, scaleX, y6aVar.u1.centerY()));
                    y6aVar.invalidate();
                    if (floatValue > 0.85f) {
                        boolean[] zArr2 = zArr;
                        if (zArr2[0]) {
                            return;
                        }
                        zArr2[0] = true;
                        zt7Var.run();
                        if (m == null || (cmVar = y6aVar.p1) == null) {
                            return;
                        }
                        cmVar.f();
                    }
                }
            });
            this.w1.addListener(new i8(this, zArr, zt7Var, (byte) 11));
            this.w1.setInterpolator(k63.h);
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
        es7.f(i).b(this, es7.A0);
        es7.f(i).b(this, es7.x0);
        es7.f(i).b(this, es7.C1);
        es7.f(i).b(this, es7.B0);
        es7.e().b(this, es7.l4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            es7.f(i).b(this, es7.H3);
        }
        cm cmVar = this.p1;
        if (cmVar != null) {
            cmVar.n = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.J = false;
        int i = this.W;
        es7.f(i).n(this, es7.A0);
        es7.f(i).n(this, es7.x0);
        es7.f(i).n(this, es7.C1);
        es7.f(i).n(this, es7.B0);
        es7.e().n(this, es7.l4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            es7.f(i).n(this, es7.H3);
        }
        cm cmVar = this.p1;
        if (cmVar != null) {
            cmVar.n = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.a0 == 6) {
            this.s0.x1((getMeasuredWidth() / pl.M(42.0f)) * 5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.R0;
        int i3 = this.a0;
        if (z && i3 != 3 && i3 != 4) {
            float M = pl.M(324.0f);
            Point point = pl.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(M, point.x * 0.95f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.min(pl.M(330.0f), point.y * 0.75f), TLObject.FLAG_31));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (pl.q.y * 0.35f), TLObject.FLAG_31));
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(n6a n6aVar) {
        Integer num = this.a2;
        if (num != null) {
        }
        this.V1 = n6aVar;
        boolean z = this.R0;
        v5a v5aVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < v5aVar.getChildCount(); i++) {
                View childAt = v5aVar.getChildAt(i);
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
        ofFloat.addUpdateListener(new a5a(this, null == true ? 1 : 0));
        this.W1.addListener(new rb9((Object) this, (byte) 9));
        b5a b5aVar = new b5a(this, null == true ? 1 : 0);
        nm5.f = true;
        nm5.e = true;
        nm5.g = false;
        if (nm5.d) {
            nm5.d = false;
        }
        nm5.c = b5aVar;
        es7.e().k(es7.j1, 512);
        this.Y1.d();
        this.W1.setDuration(800L);
        v5aVar.setLayerType(2, null);
        this.g0.setLayerType(2, null);
        this.f0.setLayerType(2, null);
        this.c0.setLayerType(2, null);
        i82 i82Var = this.o0;
        if (i82Var != null) {
            i82Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(y5a y5aVar) {
        this.V = y5aVar;
    }

    public void setDrawBackground(boolean z) {
        this.R0 = z;
        this.b0.setClipToOutline(z);
        z81 z81Var = this.c0;
        if (z) {
            z81Var.setVisibility(0);
        } else {
            z81Var.setVisibility(8);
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
        pl.e0(this.i0, new zm0((byte) 26));
        int i = 0;
        while (true) {
            int childCount = this.e0.b.getChildCount();
            b14 b14Var = this.e0;
            if (i >= childCount) {
                b14Var.b.invalidate();
                return;
            }
            View childAt = b14Var.b.getChildAt(i);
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
        h6a h6aVar = this.P;
        if (h6aVar != null) {
            h6aVar.h.g0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(w6a w6aVar) {
        this.I = w6aVar;
    }

    public void setRecentReactions(List<ga9> list) {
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
        v5a v5aVar = this.i0;
        if (v5aVar != null) {
            for (int i = 0; i < v5aVar.getChildCount(); i++) {
                if (v5aVar.getChildAt(i) instanceof h6a) {
                    h6a h6aVar = (h6a) v5aVar.getChildAt(i);
                    pm pmVar = h6aVar.e;
                    if (pmVar != null) {
                        h6aVar.d(hashSet.contains(Long.valueOf(pmVar.getDocumentId())), true);
                    } else {
                        h6aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            v5aVar.invalidate();
        }
    }

    public void setSelectedReaction(ga9 ga9Var) {
        this.K.clear();
        this.K.add(ga9Var);
        v5a v5aVar = this.i0;
        if (v5aVar != null) {
            for (int i = 0; i < v5aVar.getChildCount(); i++) {
                if (v5aVar.getChildAt(i) instanceof h6a) {
                    h6a h6aVar = (h6a) v5aVar.getChildAt(i);
                    h6aVar.d(this.K.contains(h6aVar.y), true);
                }
            }
            v5aVar.invalidate();
        }
        l5a l5aVar = this.j0;
        if (l5aVar != null) {
            for (int i2 = 0; i2 < l5aVar.getChildCount(); i2++) {
                if (l5aVar.getChildAt(i2) instanceof h6a) {
                    h6a h6aVar2 = (h6a) l5aVar.getChildAt(i2);
                    h6aVar2.d(this.K.contains(h6aVar2.y), true);
                }
            }
            l5aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(ga9.b(str));
        }
        v5a v5aVar = this.i0;
        if (v5aVar != null) {
            for (int i2 = 0; i2 < v5aVar.getChildCount(); i2++) {
                if (v5aVar.getChildAt(i2) instanceof h6a) {
                    h6a h6aVar = (h6a) v5aVar.getChildAt(i2);
                    h6aVar.d(this.K.contains(h6aVar.y), true);
                }
            }
            v5aVar.invalidate();
        }
    }

    public boolean t() {
        return false;
    }

    public final void u(int i, int i2) {
        m5a m5aVar = this.s0;
        View m = m5aVar.m(i);
        int K0 = m5aVar.K0();
        if ((m != null || Math.abs(i - K0) <= 72.0f) && mka.c()) {
            fy3 fy3Var = new fy3((byte) 4, this.i0.getContext(), this);
            fy3Var.a = i;
            fy3Var.p = i2;
            m5aVar.v0(fy3Var);
            return;
        }
        int i3 = m5aVar.K0() < i ? 0 : 1;
        e07 e07Var = this.t0;
        e07Var.b = i3;
        e07Var.n(i, i2, false, false);
    }

    @Override // ptb
    public final void updateColors() {
        int v0;
        try {
            if (!this.m1 || (v0 = wtb.v0(wtb.v6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = v0;
            this.N.setColor(mo2.o(v0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            em emVar = this.X0;
            if (emVar != null) {
                emVar.setColorFilter(porterDuffColorFilter);
            }
            v5a v5aVar = this.i0;
            if (v5aVar != null) {
                v5aVar.invalidate();
            }
            l5a l5aVar = this.j0;
            if (l5aVar != null) {
                l5aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void v(String str, boolean z, boolean z2) {
        b5a b5aVar = this.K1;
        if (b5aVar != null) {
            pl.r(b5aVar);
            this.K1 = null;
        }
        k27 k27Var = this.L1;
        if (k27Var != null) {
            pl.r(k27Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        i6a i6aVar = this.r0;
        p5a p5aVar = this.g0;
        byte b = 1;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            z(false, z);
            if (p5aVar != null) {
                p5aVar.d(true);
                p5aVar.c(false);
            }
            i6aVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (p5aVar != null) {
                p5aVar.f.b(2);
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
                i6aVar.E(false);
            } else if (!str.equals(this.B1)) {
                b5a b5aVar2 = new b5a(this, b);
                this.K1 = b5aVar2;
                pl.f3(b5aVar2, 120L);
            }
            this.B1 = str;
            String[] G0 = pl.G0();
            if (!Arrays.equals(G0, c2)) {
                iw6.d0(this.W).O(G0, false);
            }
            c2 = G0;
            k27 k27Var2 = new k27(this, str, z, z4, G0, (byte) 4);
            this.L1 = k27Var2;
            pl.f3(k27Var2, z2 ? 425L : 0L);
            if (p5aVar != null) {
                p5aVar.f.b(2);
                p5aVar.c(z);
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
        ofFloat.addUpdateListener(new a5a(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(k63.f);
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
        v5a v5aVar = this.i0;
        if (v5aVar != null) {
            for (int i = 0; i < v5aVar.getChildCount(); i++) {
                if (v5aVar.getChildAt(i) instanceof h6a) {
                    h6a h6aVar = (h6a) v5aVar.getChildAt(i);
                    pm pmVar = h6aVar.e;
                    if (pmVar == null || pmVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = h6aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            h6aVar.e(z2, z);
                        }
                    } else {
                        h6aVar.e(z2, z);
                    }
                }
            }
            v5aVar.invalidate();
        }
    }

    public final void y(cm cmVar, View view) {
        Integer num;
        this.o1 = (cmVar == null || (num = cmVar.G) == null) ? 0 : num.intValue();
        this.p1 = cmVar;
        this.r1 = view;
        if (this.J && cmVar != null) {
            cmVar.n = this;
        }
        invalidate();
    }

    public final void z(boolean z, boolean z2) {
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        v5a v5aVar = this.i0;
        byte b = 0;
        v5aVar.setVisibility(0);
        l5a l5aVar = this.j0;
        l5aVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new e5a(this, z, b));
        this.G1.addListener(new r5a(this, z, b));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(k63.h);
        this.G1.start();
        op8.t(((View) v5aVar.getParent()).animate().translationY((this.H1 && z2) ? -pl.M(36.0f) : 0.0f).setUpdateListener(new a5a(this, b3)), k63.f, 160L);
        if (this.H1 && z2) {
            l5aVar.setPadding(pl.M(5.0f), pl.M(54.0f), pl.M(5.0f), pl.M(38.0f));
        } else {
            l5aVar.setPadding(pl.M(5.0f), pl.M(54.0f), pl.M(5.0f), pl.M(38.0f));
        }
        f();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void l() {
    }

    public void p() {
    }

    public void setOnRecentClearedListener(x6a x6aVar) {
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
    }

    public void q(h6a h6aVar, ga9 ga9Var) {
    }

    public void setSelectedReactions(HashSet<ga9> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((ga9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((ga9) arrayList.get(i)).g));
            }
        }
    }

    public y6a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, stb stbVar, int i2) {
        this(eVar, context, z, num, i, z2, stbVar, i2, wtb.v0(wtb.v6, stbVar));
    }

    public y6a(e eVar, Context context, boolean z, Integer num, int i, stb stbVar) {
        this(eVar, context, z, num, i, true, stbVar, 16);
    }
}
