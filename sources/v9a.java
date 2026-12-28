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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class v9a extends FrameLayout implements uv7, tie {
    public static String[] f2;
    public final SparseIntArray A0;
    public boolean A1;
    public final SparseIntArray B0;
    public boolean B1;
    public final SparseIntArray C0;
    public boolean C1;
    public final SparseIntArray D0;
    public boolean D1;
    public final ArrayList E0;
    public String E1;
    public final ArrayList F0;
    public ArrayList F1;
    public boolean G0;
    public ArrayList G1;
    public int H;
    public final ArrayList H0;
    public ArrayList H1;
    public int I;
    public final ArrayList I0;
    public ArrayList I1;
    public int J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public a9a K;
    public final ArrayList K0;
    public boolean K1;
    public t9a L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public y7a N1;
    public final HashSet O;
    public final ArrayList O0;
    public r47 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public f9a S;
    public boolean S0;
    public int S1;
    public boolean T;
    public Integer T0;
    public int T1;
    public boolean U;
    public boolean U0;
    public long U1;
    public boolean V;
    public List V0;
    public d8b V1;
    public final ArrayList W;
    public f9a W0;
    public final y7a W1;
    public boolean X0;
    public final y7a X1;
    public float Y0;
    public l9a Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public cn a1;
    public ValueAnimator a2;
    public int b;
    public w8a b0;
    public l8a b1;
    public final cp b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final wie d1;
    public Integer d2;
    public int e;
    public final q8a e0;
    public float e1;
    public int f;
    public final t91 f0;
    public float f1;
    public final q24[] g0;
    public final e g1;
    public int h;
    public q24 h0;
    public final byte h1;
    public final o8a i0;
    public final u8a i1;
    public final n8a j0;
    public int j1;
    public final am8 k0;
    public boolean k1;
    public final t8a l0;
    public boolean l1;
    public final j8a m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final i8a o0;
    public PorterDuffColorFilter o1;
    public final cg0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final g82 r0;
    public int r1;
    public int s;
    public final View s0;
    public an s1;
    public final v8a t0;
    public Rect t1;
    public final g9a u0;
    public View u1;
    public final k8a v0;
    public float v1;
    public int w;
    public final m27 w0;
    public f9a w1;
    public int x;
    public final View x0;
    public Rect x1;
    public int y;
    public int y0;
    public final OvershootInterpolator y1;
    public final ArrayList z0;
    public ValueAnimator z1;
    public static final List e2 = Arrays.asList("😖", "😫", "🫠", "😨", "❓");
    public static final boolean[] g2 = new boolean[4];
    public static final HashMap h2 = new HashMap();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v9a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, wie wieVar, int i2, int i3) {
        super(context);
        int i4;
        int i5;
        float f;
        Integer num2;
        boolean z3;
        Integer num3;
        boolean z4;
        Integer num4;
        boolean z5;
        float f3;
        int i6 = i;
        int i7 = i3;
        this.N = new HashSet();
        this.O = new HashSet();
        Paint paint = new Paint(1);
        this.P = paint;
        Paint paint2 = new Paint(1);
        this.Q = paint2;
        this.W = new ArrayList();
        this.c0 = b6f.w0;
        this.g0 = new q24[2];
        this.z0 = new ArrayList();
        this.A0 = new SparseIntArray();
        this.B0 = new SparseIntArray();
        this.C0 = new SparseIntArray();
        this.D0 = new SparseIntArray();
        this.E0 = new ArrayList();
        this.F0 = new ArrayList();
        this.G0 = false;
        this.H0 = new ArrayList();
        this.I0 = new ArrayList();
        this.J0 = new ArrayList();
        this.K0 = new ArrayList();
        this.L0 = new ArrayList();
        this.M0 = new ArrayList();
        this.N0 = new ArrayList();
        this.O0 = new ArrayList();
        this.P0 = new ArrayList();
        this.Q0 = new ArrayList();
        this.R0 = false;
        this.S0 = false;
        this.U0 = true;
        this.Z0 = new ImageReceiver(null);
        this.l1 = true;
        this.q1 = 1.0f;
        this.v1 = 1.0f;
        this.y1 = new OvershootInterpolator(2.0f);
        this.A1 = false;
        this.B1 = false;
        this.C1 = false;
        this.D1 = false;
        this.K1 = false;
        this.L1 = false;
        this.P1 = false;
        this.Q1 = false;
        this.S1 = -1;
        this.T1 = -1;
        this.U1 = -1L;
        this.W1 = new y7a(this, (byte) 3);
        this.X1 = new y7a(this, (byte) 4);
        this.b2 = new cp((int[]) null);
        this.c2 = new Paint();
        this.d1 = wieVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences g1 = gj7.g1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = g1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == aje.u0(aje.p6, wieVar);
        paint.setColor(aje.u0(aje.c6, wieVar));
        paint2.setColor(ro2.p(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(trh.b(num.intValue(), nm.M(26.0f), nm.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > nm.M(170.0f);
        setFocusableInTouchMode(true);
        byte b = 14;
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 7) {
            this.h1 = i2;
            setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            setOnTouchListener(new b7(this, b));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.q0 = view;
            Drawable mutate = getResources().getDrawable(R.drawable.shadowed_bubble1).mutate();
            cke.x(this, mutate, aje.A8, wieVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, nqh.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / nm.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        t91 t91Var = new t91((Object) this, context, (Object) wieVar, (byte) 17);
        this.f0 = t91Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        q8a q8aVar = new q8a(this, context, z7, z7, wieVar, num5);
        Integer num6 = num5;
        wie wieVar2 = wieVar;
        this.e0 = q8aVar;
        if (!z7) {
            q8aVar.setOutlineProvider(new r8a(this, num6));
            q8aVar.setClipToOutline(true);
            if (z7) {
                q8aVar.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            q8aVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        }
        q8aVar.addView(t91Var, nqh.c(-1.0f, -1));
        addView(q8aVar, nqh.d(-1, -1.0f, yv7.D1, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            g82 g82Var = new g82(context, (byte) 25);
            this.r0 = g82Var;
            Drawable drawable = getResources().getDrawable(R.drawable.shadowed_bubble2_half);
            cke.x(this, drawable, aje.A8, wieVar2, PorterDuff.Mode.MULTIPLY);
            g82Var.setBackground(drawable);
            i4 = 3;
            int i8 = (l() ? 80 : 48) | 3;
            float intValue = (num6.intValue() / nm.p) + (z6 ? -25 : 10);
            float f4 = l() ? 0.0f : this.h1 + 5;
            if (l()) {
                i5 = 14;
                f3 = this.h1 + 14;
            } else {
                i5 = 14;
                f3 = 0.0f;
            }
            addView(g82Var, nqh.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
        } else {
            i4 = 3;
            i5 = 14;
        }
        boolean z8 = (eVar == null || i6 == i4 || i6 == 6 || i6 == 5 || i6 == 7 || i6 == 4 || i6 == 9 || i6 == 10 || !z2) ? false : true;
        int i9 = 0;
        while (true) {
            if (i9 >= 2) {
                break;
            }
            Integer num7 = num6;
            if (i6 != 4) {
                num3 = num7;
                z4 = true;
            } else {
                num3 = num7;
                z4 = false;
            }
            if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) {
                num4 = num3;
                z5 = true;
            } else {
                num4 = num3;
                z5 = false;
            }
            Integer num8 = num4;
            int i10 = i9;
            wie wieVar3 = wieVar2;
            int i11 = i6;
            s8a s8aVar = new s8a(this, context, wieVar3, z4, z5, i11, z8 ? new or9(this, eVar, (byte) 26) : null, i7, i);
            n24 n24Var = s8aVar.y;
            if (n24Var != null) {
                n24Var.setOnLongClickListener(new ku(this, (byte) 16));
            }
            s8aVar.a0 = false;
            if (i11 == 4) {
                s8aVar.setAnimatedEmojiCacheType(13);
            } else {
                s8aVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            s8aVar.R = num8 == null;
            s8aVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(s8aVar, nqh.c(36.0f, -1));
            }
            this.g0[i10] = s8aVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            wieVar2 = wieVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        wie wieVar4 = wieVar2;
        int i12 = i6;
        int i13 = i5;
        q24[] q24VarArr = this.g0;
        this.h0 = q24VarArr[0];
        q24VarArr[1].setVisibility(8);
        o8a o8aVar = new o8a(context, num9, (byte) 1);
        this.i0 = o8aVar;
        cke.h(aje.X6, wieVar4, o8aVar);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(o8aVar, nqh.d(-1, 1.0f / nm.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        nm.Y3(o8aVar, true, f, true, false);
        t8a t8aVar = new t8a(this, context, i12);
        this.l0 = t8aVar;
        u8a u8aVar = new u8a();
        this.i1 = u8aVar;
        u8aVar.c = (short) 220;
        u8aVar.e = (short) 260;
        u8aVar.f = (short) 160;
        u8aVar.g = (short) 160;
        u8aVar.m = false;
        h63 h63Var = h63.h;
        u8aVar.i = h63Var;
        u8aVar.C = false;
        t8aVar.setItemAnimator(u8aVar);
        float f5 = f;
        t8aVar.setPadding(nm.M(5.0f), nm.M(2.0f), nm.M(5.0f), nm.M(38.0f));
        v8a v8aVar = new v8a(this);
        this.t0 = v8aVar;
        t8aVar.setAdapter(v8aVar);
        k8a k8aVar = new k8a(this, (byte) 1);
        this.v0 = k8aVar;
        t8aVar.setLayoutManager(k8aVar);
        k8aVar.O = new h8a(this, (byte) 0);
        am8 am8Var = new am8(context, (byte) 10);
        this.k0 = am8Var;
        i8a i8aVar = new i8a(this, context);
        this.o0 = i8aVar;
        i8aVar.addView(t8aVar, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        am8Var.addView(i8aVar, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        j8a j8aVar = new j8a(this, context);
        this.m0 = j8aVar;
        if (j8aVar.getItemAnimator() != null) {
            num2 = num9;
            j8aVar.getItemAnimator().n(180L);
            j8aVar.getItemAnimator().i = h63Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(ki6.M0(2131747781, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(ki6.M0(2131747782, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(ki6.M0(2131747743, null));
        } else if (i12 == i13) {
            textView.setText(ki6.M0(2131747783, null));
        } else {
            textView.setText(ki6.M0(2131747772, null));
        }
        textView.setTextSize(1, 14.0f);
        cke.X(textView, aje.xf, wieVar4);
        cg0 cg0Var = new cg0(context);
        this.p0 = cg0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(cg0Var, nqh.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, nqh.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        am8Var.addView(frameLayout, nqh.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        j8aVar.setPadding(nm.M(5.0f), nm.M(54.0f), nm.M(5.0f), nm.M(38.0f));
        g9a g9aVar = new g9a(this);
        this.u0 = g9aVar;
        j8aVar.setAdapter(g9aVar);
        k8a k8aVar2 = new k8a(this, (byte) 0);
        j8aVar.setLayoutManager(k8aVar2);
        k8aVar2.O = new h8a(this, (byte) 1);
        j8aVar.setVisibility(8);
        am8Var.addView(j8aVar, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(am8Var, nqh.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / nm.p) + 36.0f, 0.0f, 0.0f));
        m27 m27Var = new m27(t8aVar, k8aVar);
        this.w0 = m27Var;
        m27Var.i = new xz3(this, (byte) 4);
        m27Var.h = new z7a(this);
        m8a m8aVar = new m8a(this, i12, context, wieVar4, num);
        t8aVar.a1 = m8aVar;
        k05 k05Var = (k05) t8aVar.O1.b;
        k05Var.t = true;
        k05Var.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        j8aVar.a1 = m8aVar;
        k05 k05Var2 = (k05) j8aVar.O1.b;
        k05Var2.t = true;
        k05Var2.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        z3a z3aVar = new z3a(this, i12, (byte) 1);
        t8aVar.setOnItemClickListener(z3aVar);
        j8aVar.setOnItemClickListener(z3aVar);
        n8a n8aVar = new n8a(this, context, z2);
        this.j0 = n8aVar;
        n8aVar.setTranslationY(-nm.M(52.0f));
        n8aVar.setVisibility(4);
        am8Var.addView(n8aVar, nqh.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        o8a o8aVar2 = new o8a(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(R.drawable.gradient_top);
        int i14 = aje.A8;
        yje K = cke.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.k(o8aVar2, drawable2, K.a, -1, 2, K.d, wieVar, mode);
        o8aVar2.setBackground(drawable2);
        o8aVar2.setAlpha(0.0f);
        this.e0.addView(o8aVar2, nqh.d(-1, 20.0f, 55, 0.0f, (f5 / nm.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(R.drawable.gradient_bottom);
        cke.x(this, drawable3, i14, wieVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, nqh.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, nqh.c(-1.0f, -1));
        int i15 = this.c0;
        sy6.e0(i15);
        sy6.e0(i15).E(5);
        if (i12 == i13) {
            gj7.w1(this.c0).G0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            sy6.e0(i15).D();
        } else if (i12 == 9 || i12 == 10) {
            if (gj7.w1(i15).d4.getBoolean("resetemojipacks", true)) {
                sy6.e0(i15).d1(5, false, false);
                gj7.w1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            sy6.e0(i15).O(2, false);
            sy6.e0(i15).b1();
            sy6.e0(i15).o0(new a8c(), false);
        } else if (i12 == 0 || i12 == 12) {
            sy6.e0(i15).O(0, true);
            sy6.e0(i15).o0(new b8c(), false);
        } else if (i12 == 3) {
            sy6.e0(i15).y();
        } else if (i12 == 4) {
            sy6.e0(i15).Z0(false, true, false, 0);
            sy6.e0(i15).E(0);
        }
        this.Z0.k0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            ny2 ny2Var = xt5.z().p;
            if (((CountDownLatch) ny2Var.c) == null) {
                z3 = true;
                ny2Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            ep5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, cg0 cg0Var) {
        List list;
        yt5 b;
        String str;
        if (cg0Var != null) {
            ArrayList arrayList = new ArrayList(sy6.e0(i).w0[1]);
            Collections.shuffle(arrayList);
            int round = (int) Math.round(Math.random() * 10.0d);
            TLRPC.Document document = null;
            int i2 = 0;
            while (true) {
                int size = arrayList.size();
                list = e2;
                if (i2 >= size) {
                    break;
                }
                if ((arrayList.get(i2) instanceof trc) && ((trc) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((trc) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(xa7.W(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(sy6.e0(i).u0(5));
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
                            if (document3 != null && list.contains(xa7.W(document3, null, null))) {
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
                lob d = at3.d(document.thumbs, aje.g6, 0.2f, false);
                TLRPC.PhotoSize y = og4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = yt5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && xa7.V2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = yt5.b(document);
                    str = "36_36";
                }
                cg0Var.setLayerNum(7);
                cg0Var.setRoundRadius(nm.M(4.0f));
                cg0Var.k(b, str, yt5.c(y, document), "36_36", d, document);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCacheType() {
        int i = 13;
        int i2 = this.d0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return cn.f();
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
        if (this.n1 == null) {
            int i = this.d0;
            if (i == 5 || i == 9 || i == 10 || i == 7) {
                e = h50.e(a.b, R.drawable.msg_filled_blocked);
                this.n1 = e;
            } else {
                e = h50.e(a.b, R.drawable.msg_settings_premium);
                this.n1 = e;
            }
            e.setColorFilter(this.o1);
        }
        return this.n1;
    }

    public static ArrayList h(ArrayList arrayList, HashSet hashSet) {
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

    public static TLRPC.Document i(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, String str) {
        long j;
        if (tL_messages_stickerSet == null) {
            return null;
        }
        String c = nz3.c(str);
        int i = 0;
        while (true) {
            if (i >= tL_messages_stickerSet.packs.size()) {
                j = 0;
                break;
            }
            if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(nz3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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

    public static void r(int i) {
        boolean[] zArr = g2;
        if (zArr[i]) {
            return;
        }
        sy6.e0(i);
        zArr[i] = true;
        sy6.e0(i).E(5);
        sy6.e0(i).O(0, true);
        sy6.e0(i).D();
        sy6.e0(i).o0(new b8c(), false);
        sy6.e0(i).S();
        sy6.e0(i).y();
        tab.I3.c(i, 1, new oj3(i, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigReactionAnimatedEmoji(cn cnVar) {
        cn cnVar2;
        if (!this.M || (cnVar2 = this.a1) == cnVar) {
            return;
        }
        if (cnVar2 != null) {
            cnVar2.o(this);
        }
        this.a1 = cnVar;
        if (cnVar != null) {
            cnVar.setColorFilter(this.o1);
            this.a1.b(this);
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
    public final void A(boolean z, boolean z2, boolean z3) {
        ArrayList arrayList;
        SparseIntArray sparseIntArray;
        SparseIntArray sparseIntArray2;
        boolean z4;
        ArrayList arrayList2;
        int i;
        jzb jzbVar;
        ArrayList<Long> arrayList3;
        int i2;
        int i3;
        int i4;
        jzb jzbVar2;
        HashSet hashSet;
        ArrayList arrayList4;
        ArrayList S;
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
        t8a t8aVar;
        int i12;
        int i13;
        ArrayList arrayList7;
        HashSet hashSet2;
        SparseIntArray sparseIntArray3;
        sy6 sy6Var;
        int i14;
        ArrayList arrayList8;
        SparseIntArray sparseIntArray4;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList9;
        f8c f8cVar;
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
        boolean z8 = !this.T ? false : z2;
        int i20 = this.c0;
        sy6 e0 = sy6.e0(i20);
        if (z || (arrayList = this.P0) == null) {
            arrayList = new ArrayList(e0.u0(this.U ? 0 : 5));
            this.P0 = arrayList;
        }
        ArrayList arrayList13 = new ArrayList(e0.w0[1]);
        ArrayList arrayList14 = this.z0;
        ArrayList arrayList15 = new ArrayList(arrayList14);
        this.y0 = 0;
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
        this.H = -1;
        this.I = -1;
        this.J = -1;
        ArrayList arrayList16 = this.H0;
        arrayList16.clear();
        this.O0.clear();
        ArrayList arrayList17 = this.L0;
        arrayList17.clear();
        ArrayList arrayList18 = this.M0;
        arrayList18.clear();
        ArrayList arrayList19 = this.Q0;
        arrayList19.clear();
        SparseIntArray sparseIntArray9 = this.A0;
        sparseIntArray9.clear();
        SparseIntArray sparseIntArray10 = this.B0;
        sparseIntArray10.clear();
        SparseIntArray sparseIntArray11 = this.C0;
        sparseIntArray11.clear();
        arrayList14.clear();
        boolean z9 = z8;
        SparseIntArray sparseIntArray12 = this.D0;
        sparseIntArray12.clear();
        sy6 sy6Var2 = e0;
        this.W.clear();
        ArrayList arrayList20 = this.J0;
        arrayList20.clear();
        ArrayList arrayList21 = this.K0;
        arrayList21.clear();
        SparseIntArray sparseIntArray13 = sparseIntArray12;
        ArrayList arrayList22 = this.I0;
        arrayList22.clear();
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList23 = arrayList13;
        int i21 = this.d0;
        if (isEmpty) {
            sparseIntArray = sparseIntArray10;
        } else {
            sparseIntArray = sparseIntArray10;
        }
        if (i21 != 5 && i21 != 7 && i21 != 8) {
            int i22 = this.y0;
            sparseIntArray2 = sparseIntArray9;
            this.y0 = i22 + 1;
            this.a = i22;
            arrayList14.add(9L);
            z4 = this.R0;
            if (i21 != 5 || i21 == 7) {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                if (i != 0) {
                    this.y0++;
                    arrayList14.add(2L);
                }
                jzbVar = sy6.e0(i20).R1;
                if (jzbVar != null && (arrayList3 = jzbVar.document_id) != null && !arrayList3.isEmpty()) {
                    i2 = 0;
                    while (i2 < jzbVar.document_id.size()) {
                        arrayList16.add(new nn(jzbVar.document_id.get(i2).longValue(), (Paint.FontMetricsInt) null));
                        i2++;
                        jzbVar = jzbVar;
                    }
                    for (i3 = 0; i3 < arrayList16.size(); i3++) {
                        arrayList14.add(Long.valueOf((((nn) arrayList16.get(i3)).getDocumentId() * 13) + 43223));
                        this.y0++;
                    }
                }
            } else if (i21 != 4) {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                if (i21 == 6) {
                    if (i != 0) {
                        this.y0++;
                        arrayList14.add(2L);
                    }
                    ArrayList arrayList24 = sy6.e0(i20).n;
                    for (int i23 = 0; i23 < arrayList24.size(); i23++) {
                        arrayList20.add(((dqb) arrayList24.get(i23)).activate_animation);
                    }
                    int i24 = 0;
                    while (i24 < arrayList20.size()) {
                        arrayList14.add(Long.valueOf((((TLRPC.Document) arrayList20.get(i24)).id * 13) + 62425));
                        this.y0++;
                        i24++;
                        arrayList20 = arrayList20;
                    }
                } else if (i21 == 3) {
                    int i25 = this.y0;
                    this.y0 = i25 + 1;
                    this.y = i25;
                    arrayList14.add(12L);
                    int i26 = this.y0;
                    this.y0 = i26 + 1;
                    this.x = i26;
                    arrayList14.add(7L);
                    String str = b6f.h(i20).i0;
                    if (str != null) {
                        TLRPC.TL_messages_stickerSet r0 = sy6.e0(i20).r0(str);
                        tL_messages_stickerSet = r0 == null ? sy6.e0(i20).p0(str) : r0;
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    if (tL_messages_stickerSet != null) {
                        if (i != 0) {
                            this.y0++;
                            arrayList14.add(2L);
                        }
                        ArrayList<TLRPC.Document> arrayList25 = tL_messages_stickerSet.documents;
                        if (arrayList25 != null && !arrayList25.isEmpty()) {
                            int i27 = 0;
                            while (i27 < tL_messages_stickerSet.documents.size()) {
                                arrayList16.add(new nn(tL_messages_stickerSet.documents.get(i27), (Paint.FontMetricsInt) null));
                                i27++;
                                tL_messages_stickerSet = tL_messages_stickerSet;
                            }
                        }
                        for (int i28 = 0; i28 < arrayList16.size(); i28++) {
                            arrayList14.add(Long.valueOf((((nn) arrayList16.get(i28)).getDocumentId() * 13) + 43223));
                            this.y0++;
                        }
                    }
                }
            } else if (this.U) {
                arrayList20.addAll(sy6.e0(i20).j0[0]);
                i = z4 ? 1 : 0;
                int i29 = 0;
                while (i29 < arrayList20.size()) {
                    arrayList14.add(Long.valueOf((((TLRPC.Document) arrayList20.get(i29)).id * 13) + 62425));
                    this.y0++;
                    i29++;
                    arrayList = arrayList;
                }
                arrayList2 = arrayList;
            } else {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                jzb jzbVar3 = this.V ? sy6.e0(i20).P1 : sy6.e0(i20).Q1;
                if (jzbVar3 != null && (arrayList12 = jzbVar3.document_id) != null && !arrayList12.isEmpty()) {
                    i44 i44Var = new i44();
                    i44Var.f = true;
                    i44Var.g = false;
                    i44Var.h = true;
                    i44Var.e = true;
                    i44Var.b = new TLRPC.TL_stickerSet();
                    i44Var.a = jzbVar3.document_id.get(0);
                    arrayList19.size();
                    arrayList19.add(i44Var);
                    int i30 = 0;
                    while (i30 < jzbVar3.document_id.size()) {
                        arrayList16.add(new nn(jzbVar3.document_id.get(i30).longValue(), (Paint.FontMetricsInt) null));
                        i30++;
                        jzbVar3 = jzbVar3;
                    }
                    for (int i31 = 0; i31 < arrayList16.size(); i31++) {
                        arrayList14.add(Long.valueOf((((nn) arrayList16.get(i31)).getDocumentId() * 13) + 43223));
                        this.y0++;
                    }
                }
            }
            if (this.S0 || i21 == 13 || i21 == 2 || i21 == 11 || i21 == 3 || i21 == 6 || i21 == 8 || i21 == 4 || i21 == 5 || i21 == 7) {
                i4 = 2;
            } else {
                int i32 = this.y0;
                i4 = 2;
                this.y0 = i32 + 1;
                this.w = i32;
                arrayList14.add(6L);
            }
            if ((i21 != 9 || i21 == 10) && (jzbVar2 = sy6.e0(i20).S1) != null) {
                HashSet hashSet3 = new HashSet();
                hashSet3.addAll(jzbVar2.document_id);
                hashSet = hashSet3;
            } else {
                hashSet = null;
            }
            if (this.V0 == null) {
                this.d = this.y0;
                ArrayList arrayList26 = new ArrayList(this.V0);
                if (i21 == 13 && arrayList26.size() > 8) {
                    arrayList26.subList(8, arrayList26.size()).clear();
                } else if (i21 == 14) {
                    arrayList11 = new ArrayList();
                    int i33 = 0;
                    while (i33 < arrayList26.size()) {
                        if (((id9) arrayList26.get(i33)).e) {
                            arrayList11.add((id9) arrayList26.remove(i33));
                            i33--;
                        }
                        i33++;
                    }
                    if (i21 != 8 || i21 == 11 || i21 == 13) {
                        arrayList17.addAll(arrayList26);
                    } else {
                        for (int i34 = 0; i34 < 16; i34++) {
                            if (!arrayList26.isEmpty()) {
                                arrayList17.add((id9) arrayList26.remove(0));
                            }
                        }
                    }
                    i16 = 0;
                    while (i16 < arrayList17.size()) {
                        arrayList14.add(Long.valueOf((((id9) arrayList17.get(i16)).hashCode() * 13) - 5632));
                        i16++;
                        arrayList21 = arrayList21;
                    }
                    arrayList4 = arrayList21;
                    int size2 = arrayList17.size() + this.y0;
                    this.y0 = size2;
                    this.e = size2;
                    if (!arrayList26.isEmpty() && i21 != 8 && i21 != 11 && i21 != 13) {
                        i18 = 0;
                        while (true) {
                            if (i18 < arrayList26.size()) {
                                z7 = true;
                                break;
                            } else {
                                if (((id9) arrayList26.get(i18)).g != 0) {
                                    z7 = false;
                                    break;
                                }
                                i18++;
                            }
                        }
                        if (i21 != 14) {
                            if (!z7) {
                                int i35 = this.y0;
                                this.y0 = i35 + 1;
                                this.f = i35;
                                arrayList14.add(4L);
                            } else if (b6f.h(i20).p()) {
                                int i36 = this.y0;
                                this.y0 = i36 + 1;
                                this.h = i36;
                                arrayList14.add(5L);
                            }
                        }
                        this.b = this.y0;
                        arrayList18.addAll(arrayList26);
                        for (i19 = 0; i19 < arrayList18.size(); i19++) {
                            arrayList14.add(Long.valueOf((((id9) arrayList18.get(i19)).h * 13) + (z7 ? 4235 : -3142)));
                        }
                        int size3 = arrayList18.size() + this.y0;
                        this.y0 = size3;
                        this.c = size3;
                    }
                    if (arrayList11 != null && !arrayList11.isEmpty()) {
                        int i37 = this.y0;
                        this.y0 = i37 + 1;
                        this.H = i37;
                        arrayList14.add(8L);
                        this.I = this.y0;
                        this.N0 = arrayList11;
                        for (i17 = 0; i17 < arrayList11.size(); i17++) {
                            arrayList14.add(Long.valueOf(((id9) arrayList11.get(i17)).c * 19));
                        }
                        int size4 = arrayList11.size() + this.y0;
                        this.y0 = size4;
                        this.J = size4;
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
                int size22 = arrayList17.size() + this.y0;
                this.y0 = size22;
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
                    this.b = this.y0;
                    arrayList18.addAll(arrayList26);
                    while (i19 < arrayList18.size()) {
                    }
                    int size32 = arrayList18.size() + this.y0;
                    this.y0 = size32;
                    this.c = size32;
                }
                if (arrayList11 != null) {
                    int i372 = this.y0;
                    this.y0 = i372 + 1;
                    this.H = i372;
                    arrayList14.add(8L);
                    this.I = this.y0;
                    this.N0 = arrayList11;
                    while (i17 < arrayList11.size()) {
                    }
                    int size42 = arrayList11.size() + this.y0;
                    this.y0 = size42;
                    this.J = size42;
                }
            } else {
                arrayList4 = arrayList21;
                if (i21 == 0 || i21 == 12 || i21 == 9 || i21 == 10) {
                    sy6 e02 = sy6.e0(i20);
                    Long[] lArr = e02.J0;
                    ArrayList[] arrayListArr = e02.I0;
                    if (!e02.K0[0]) {
                        e02.O(0, true);
                    } else if (arrayListArr[0] == null || (lArr[0] != null && (System.currentTimeMillis() / 1000) - lArr[0].longValue() > 1800)) {
                        e02.O(0, false);
                    }
                    ArrayList arrayList27 = arrayListArr[0];
                    TLRPC.TL_messages_stickerSet o0 = sy6.e0(i20).o0((i21 == 0 || i21 == 12) ? new b8c() : new a8c(), true);
                    if (o0 != null) {
                        if (i != 0) {
                            this.y0++;
                            arrayList14.add(2L);
                        }
                        if (i21 == 0 || i21 == 12) {
                            S = sy6.e0(i20).S();
                        } else {
                            sy6 e03 = sy6.e0(i20);
                            Long[] lArr2 = e03.J0;
                            ArrayList[] arrayListArr2 = e03.I0;
                            if (e03.K0[i4]) {
                                i8 = i4;
                                if (arrayListArr2[i8] == null || (lArr2[i8] != null && (System.currentTimeMillis() / 1000) - lArr2[i8].longValue() > 1800)) {
                                    e03.O(i8, false);
                                }
                            } else {
                                i8 = i4;
                                e03.O(i8, true);
                            }
                            S = arrayListArr2[i8];
                        }
                        ArrayList<TLRPC.Document> arrayList28 = o0.documents;
                        if (arrayList28 != null && !arrayList28.isEmpty()) {
                            for (int i38 = 0; i38 < Math.min(7, o0.documents.size()); i38++) {
                                arrayList16.add(new nn(o0.documents.get(i38), (Paint.FontMetricsInt) null));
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
                                Long i40 = n6f.i((TLRPC.EmojiStatus) obj);
                                if (i40 != null) {
                                    while (true) {
                                        if (i5 >= arrayList16.size()) {
                                            ArrayList arrayList29 = arrayList27;
                                            int i41 = size5;
                                            arrayList16.add(new nn(i40.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                            arrayList27 = arrayList29;
                                            size5 = i41;
                                        } else {
                                            i5 = ((nn) arrayList16.get(i5)).getDocumentId() != i40.longValue() ? i5 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (S != null && !S.isEmpty()) {
                            int size6 = S.size();
                            int i42 = 0;
                            while (i42 < size6) {
                                Object obj2 = S.get(i42);
                                i42++;
                                Long i43 = n6f.i((TLRPC.EmojiStatus) obj2);
                                if (i43 != null) {
                                    while (true) {
                                        if (i7 >= arrayList16.size()) {
                                            arrayList16.add(new nn(i43.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                        } else {
                                            i7 = ((nn) arrayList16.get(i7)).getDocumentId() != i43.longValue() ? i7 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (arrayList16.size() <= 40 - i || this.G0) {
                            for (int i44 = 0; i44 < arrayList16.size(); i44++) {
                                arrayList14.add(Long.valueOf((((nn) arrayList16.get(i44)).getDocumentId() * 13) + 43223));
                                this.y0++;
                            }
                        } else {
                            for (int i45 = 0; i45 < 39 - i; i45++) {
                                arrayList14.add(Long.valueOf((((nn) arrayList16.get(i45)).getDocumentId() * 13) + 43223));
                                this.y0++;
                            }
                            arrayList14.add(Long.valueOf(((((arrayList16.size() - 40) + i) + 1) * 13) - 5531));
                            a9a a9aVar = this.K;
                            if (a9aVar != null) {
                                TextView textView = a9aVar.a;
                                StringBuilder sb = new StringBuilder("+");
                                i6 = 1;
                                sb.append((arrayList16.size() - 40) + i + 1);
                                textView.setText(sb.toString());
                            } else {
                                i6 = 1;
                            }
                            sparseIntArray11.put(this.y0, -1);
                            this.y0 += i6;
                        }
                    }
                }
            }
            arrayList22.clear();
            long j2 = 13334;
            if (i21 != 0 || i21 == 12 || i21 == 9 || i21 == 10) {
                f5b D = o5b.v(i20, false).D(getDialogId(), true);
                D.a();
                arrayList5 = new ArrayList();
                ArrayList arrayList30 = D.l;
                size = arrayList30.size();
                i9 = 0;
                while (i9 < size) {
                    Object obj3 = arrayList30.get(i9);
                    i9++;
                    TL_stars.StarGift starGift = ((dmc) obj3).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        arrayList5.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                j = 322;
                if (arrayList5.isEmpty()) {
                    int i46 = this.y0;
                    this.y0 = i46 + 1;
                    this.n = i46;
                    arrayList14.add(22L);
                    this.r = this.y0;
                    int size7 = arrayList5.size();
                    int i47 = 0;
                    while (i47 < size7) {
                        Object obj4 = arrayList5.get(i47);
                        i47++;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                        arrayList14.add(Long.valueOf((tL_starGiftUnique.id * 322) + 13334));
                        this.y0++;
                        arrayList22.add(tL_starGiftUnique);
                    }
                    this.s = this.y0;
                    this.h0.l(true);
                } else {
                    this.h0.l(false);
                }
                i10 = 13;
            } else {
                i10 = 13;
                j = 322;
            }
            if (i21 == i10) {
                String[][] strArr = f14.e;
                for (int i48 = 0; i48 < 8; i48++) {
                    String[] strArr2 = strArr[i48];
                    int length = strArr2.length;
                    int i49 = 0;
                    while (i49 < length) {
                        arrayList4.add(strArr2[i49]);
                        long j3 = j2;
                        arrayList14.add(Long.valueOf((r10.hashCode() * j) + j3));
                        this.y0++;
                        i49++;
                        j2 = j3;
                    }
                }
            }
            ArrayList arrayList31 = this.F0;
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
                                        z6 = xa7.O4(tL_messages_stickerSet2.documents.get(0));
                                    }
                                }
                            }
                            z6 = false;
                        }
                        long j4 = (i21 == 10 || i21 == 9) ? 9211L : 9211L;
                        TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet2.set;
                        if ((stickerSet3.emojis || this.U) && !arrayList31.contains(Long.valueOf(stickerSet3.id))) {
                            sparseIntArray8 = sparseIntArray2;
                            sparseIntArray8.put(this.y0, arrayList19.size());
                            sparseIntArray7 = sparseIntArray;
                            sparseIntArray7.put(arrayList19.size(), this.y0);
                            this.y0++;
                            arrayList14.add(Long.valueOf((tL_messages_stickerSet2.set.id * 13) + j4));
                            i44 i44Var2 = new i44();
                            i44Var2.f = true;
                            i44Var2.g = false;
                            i44Var2.h = true;
                            if (i21 == 4) {
                                i44Var2.e = false;
                            } else {
                                i44Var2.e = !xa7.h4(tL_messages_stickerSet2);
                            }
                            i44Var2.b = tL_messages_stickerSet2.set;
                            i44Var2.c = h(tL_messages_stickerSet2.documents, hashSet);
                            arrayList19.size();
                            arrayList19.add(i44Var2);
                            this.y0 = i44Var2.c.size() + this.y0;
                            for (int i50 = 0; i50 < i44Var2.c.size(); i50++) {
                                arrayList14.add(Long.valueOf((((TLRPC.Document) i44Var2.c.get(i50)).id * 13) + 3212));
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
            if (!this.U || i21 == 8 || i21 == 13) {
                arrayList6 = arrayList19;
                i11 = 14;
            } else {
                i11 = 14;
                if (i21 != 14) {
                    int i51 = 0;
                    while (i51 < arrayList23.size()) {
                        ArrayList arrayList34 = arrayList23;
                        rrc rrcVar = (rrc) arrayList34.get(i51);
                        TLRPC.StickerSet stickerSet4 = rrcVar.set;
                        int i52 = 0;
                        while (true) {
                            if (i52 < arrayList19.size()) {
                                int i53 = i52;
                                i13 = i51;
                                arrayList7 = arrayList34;
                                if (((i44) arrayList19.get(i52)).b.id == stickerSet4.id) {
                                    arrayList10 = arrayList19;
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    sparseIntArray4 = sparseIntArray14;
                                    sy6Var = sy6Var2;
                                    break;
                                }
                                i52 = i53 + 1;
                                i51 = i13;
                                arrayList34 = arrayList7;
                            } else {
                                i13 = i51;
                                arrayList7 = arrayList34;
                                if (rrcVar instanceof vrc) {
                                    hashSet2 = hashSet;
                                    sy6Var = sy6Var2;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    sparseIntArray3 = sparseIntArray11;
                                    i14 = 10;
                                    TLRPC.TL_messages_stickerSet n0 = sy6Var.n0(sy6.c0(rrcVar.set), Integer.valueOf(rrcVar.set.hash), true, false, null);
                                    if (n0 != null) {
                                        arrayList9 = n0.documents;
                                        z5 = xa7.h4(n0);
                                        f8cVar = null;
                                        if (arrayList9 != null || (((i21 == 5 || i21 == 7) && (arrayList9.isEmpty() || !xa7.O4(arrayList9.get(0)))) || ((i21 == i14 || i21 == 9) && !stickerSet.channel_emoji_status))) {
                                            arrayList10 = arrayList8;
                                        } else {
                                            sparseIntArray15.put(this.y0, arrayList8.size());
                                            sparseIntArray4.put(arrayList8.size(), this.y0);
                                            this.y0++;
                                            arrayList14.add(Long.valueOf((stickerSet.id * 13) + 9211));
                                            i44 i44Var3 = new i44();
                                            i44Var3.d = f8cVar;
                                            i44Var3.f = arrayList31.contains(Long.valueOf(stickerSet.id));
                                            i44Var3.g = true;
                                            if (i21 == 4) {
                                                i44Var3.e = false;
                                            } else {
                                                i44Var3.e = !z5;
                                            }
                                            i44Var3.b = stickerSet;
                                            i44Var3.c = h(arrayList9, hashSet2);
                                            arrayList8.size();
                                            i44Var3.h = this.E0.contains(Long.valueOf(i44Var3.b.id));
                                            if (i44Var3.c.size() <= 24 || i44Var3.h) {
                                                sparseIntArray5 = sparseIntArray3;
                                                this.y0 = i44Var3.c.size() + this.y0;
                                                for (int i54 = 0; i54 < i44Var3.c.size(); i54++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) i44Var3.c.get(i54)).id * 13) + 3212));
                                                }
                                            } else {
                                                this.y0 += 24;
                                                for (int i55 = 0; i55 < 23; i55++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) i44Var3.c.get(i55)).id * 13) + 3212));
                                                }
                                                arrayList14.add(Long.valueOf(((i44Var3.c.size() - 23) * 169) + ((stickerSet.id * 13) - 5531)));
                                                sparseIntArray5 = sparseIntArray3;
                                                sparseIntArray5.put(this.y0 - 1, arrayList8.size());
                                            }
                                            if (i44Var3.f || i21 == 4 || i21 == 5 || i21 == 7 || i21 == 6) {
                                                sparseIntArray3 = sparseIntArray5;
                                                sparseIntArray6 = sparseIntArray13;
                                            } else {
                                                sparseIntArray6 = sparseIntArray13;
                                                sparseIntArray6.put(this.y0, arrayList8.size());
                                                this.y0++;
                                                sparseIntArray3 = sparseIntArray5;
                                                arrayList14.add(Long.valueOf((stickerSet.id * 13) + 3321));
                                            }
                                            arrayList10 = arrayList8;
                                            arrayList10.add(i44Var3);
                                        }
                                    } else {
                                        f8cVar = sy6.c0(rrcVar.set);
                                        arrayList9 = new ArrayList<>();
                                        z5 = true;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    }
                                } else {
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    sy6Var = sy6Var2;
                                    i14 = 10;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    if (rrcVar instanceof trc) {
                                        ArrayList<TLRPC.Document> arrayList35 = ((trc) rrcVar).documents;
                                        z5 = xa7.g4(rrcVar);
                                        arrayList9 = arrayList35;
                                        f8cVar = null;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    } else {
                                        arrayList9 = null;
                                        f8cVar = null;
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
                        sy6Var2 = sy6Var;
                        sparseIntArray13 = sparseIntArray6;
                        sparseIntArray11 = sparseIntArray3;
                        arrayList23 = arrayList7;
                        i11 = 14;
                        hashSet = hashSet2;
                        arrayList19 = arrayList10;
                        i51 = i13 + 1;
                    }
                }
                arrayList6 = arrayList19;
            }
            if (i21 != i11 && i21 != 8 && i21 != 13) {
                this.h0.p(arrayList6);
            }
            t8aVar = this.l0;
            if (z9) {
                t8aVar.setItemAnimator(null);
            } else {
                t8aVar.setItemAnimator(this.i1);
            }
            v8a v8aVar = this.t0;
            if (z3) {
                i12 = 0;
                v8aVar.f();
            } else {
                i12 = 0;
                s2f.b(new s62(this, arrayList15, (byte) 5), false).c(v8aVar);
            }
            if (t8aVar.N1) {
                t8aVar.B0(i12);
                return;
            }
            return;
        }
        sparseIntArray2 = sparseIntArray9;
        this.a = -1;
        z4 = this.R0;
        if (i21 != 5) {
        }
        arrayList2 = arrayList;
        i = z4 ? 1 : 0;
        if (i != 0) {
        }
        jzbVar = sy6.e0(i20).R1;
        if (jzbVar != null) {
            i2 = 0;
            while (i2 < jzbVar.document_id.size()) {
            }
            while (i3 < arrayList16.size()) {
            }
        }
        if (this.S0) {
        }
        i4 = 2;
        if (i21 != 9) {
        }
        HashSet hashSet32 = new HashSet();
        hashSet32.addAll(jzbVar2.document_id);
        hashSet = hashSet32;
        if (this.V0 == null) {
        }
        arrayList22.clear();
        long j22 = 13334;
        if (i21 != 0) {
        }
        f5b D2 = o5b.v(i20, false).D(getDialogId(), true);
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
        ArrayList arrayList312 = this.F0;
        if (i21 != 8) {
            i15 = 0;
            while (i15 < arrayList2.size()) {
            }
        }
        SparseIntArray sparseIntArray142 = sparseIntArray;
        SparseIntArray sparseIntArray152 = sparseIntArray2;
        if (this.U) {
        }
        arrayList6 = arrayList19;
        i11 = 14;
        if (i21 != i11) {
            this.h0.p(arrayList6);
        }
        t8aVar = this.l0;
        if (z9) {
        }
        v8a v8aVar2 = this.t0;
        if (z3) {
        }
        if (t8aVar.N1) {
        }
    }

    public final void B() {
        n8a n8aVar = this.j0;
        if (n8aVar == null) {
            return;
        }
        if (this.D1) {
            n8aVar.clearAnimation();
            n8aVar.setVisibility(0);
            n8aVar.animate().translationY(0.0f).start();
            return;
        }
        t8a t8aVar = this.l0;
        if (t8aVar.getChildCount() <= 0) {
            n8aVar.setTranslationY(-nm.M(52.0f));
            return;
        }
        View childAt = t8aVar.getChildAt(0);
        if (RecyclerView.U(childAt) != this.a || !"searchbox".equals(childAt.getTag())) {
            n8aVar.setTranslationY(-nm.M(52.0f));
        } else {
            n8aVar.setVisibility(0);
            n8aVar.setTranslationY(childAt.getY());
        }
    }

    public final void D(float f) {
        View view = this.q0;
        if (view != null) {
            float interpolation = h63.g.getInterpolation(trh.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            view.setScaleY(interpolation * (l() ? -1 : 1));
        }
        g82 g82Var = this.r0;
        if (g82Var != null) {
            float a = trh.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            g82Var.setAlpha(a);
            g82Var.setScaleX(a);
            g82Var.setScaleY(a * (l() ? -1 : 1));
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = trh.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = trh.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = trh.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = trh.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        h63 h63Var = h63.h;
        float interpolation2 = h63Var.getInterpolation(a2);
        float interpolation3 = h63Var.getInterpolation(a3);
        this.f0.setAlpha(a5);
        this.j0.setAlpha(a5);
        int i = 0;
        for (int i2 = 0; i2 < this.h0.b.getChildCount(); i2++) {
            this.h0.b.getChildAt(i2).setAlpha(a5);
        }
        if (this.s1 != null) {
            invalidate();
        }
        float f5 = 1.0f - a5;
        q8a q8aVar = this.e0;
        q8aVar.setTranslationY(nm.M(-5.0f) * f5);
        if (g82Var != null) {
            g82Var.setTranslationY(nm.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        q8aVar.invalidateOutline();
        if (g82Var != null) {
            g82Var.setAlpha(a5);
        }
        o8a o8aVar = this.i0;
        o8aVar.setAlpha(a5);
        o8aVar.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = o8aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(q8aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(q8aVar.getHeight(), 2.0d) + Math.pow(q8aVar.getWidth() - pivotX, 2.0d)));
        for (int i3 = 0; i3 < this.h0.b.getChildCount(); i3++) {
            View childAt = this.h0.b.getChildAt(i3);
            if (f == 0.0f) {
                childAt.setLayerType(2, null);
            } else if (f == 1.0f) {
                childAt.setLayerType(0, null);
            }
            float width = ((childAt.getWidth() / 2.0f) + childAt.getLeft()) - pivotX;
            float height = (childAt.getHeight() / 2.0f) + childAt.getTop();
            if (l()) {
                height = getMeasuredHeight() - height;
            }
            float s = nm.s(a4, (float) Math.sqrt(h50.y(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            t8a t8aVar = this.l0;
            if (i >= t8aVar.getChildCount()) {
                this.o0.invalidate();
                t8aVar.invalidate();
                return;
            }
            View childAt2 = t8aVar.getChildAt(i);
            if (childAt2 instanceof f9a) {
                f9a f9aVar = (f9a) childAt2;
                float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                if (l()) {
                    height2 = getMeasuredHeight() - height2;
                }
                float s2 = nm.s(a4, (float) Math.sqrt(h50.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                if (Float.isNaN(s2)) {
                    s2 = 0.0f;
                }
                f9aVar.setAnimatedScale(s2);
            }
            i++;
        }
    }

    public boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return true;
    }

    public final long d() {
        return Math.max(450L, Math.min(55, this.T1 - this.S1) * 30);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.z0;
        y7a y7aVar = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                nm.r(y7aVar);
                nm.h3(y7aVar);
                return;
            }
            return;
        }
        if (i == yv7.C0) {
            nm.r(y7aVar);
            nm.h3(y7aVar);
            return;
        }
        if (i == yv7.E1) {
            nm.r(y7aVar);
            nm.h3(y7aVar);
            return;
        }
        if (i == yv7.D0) {
            nm.r(y7aVar);
            nm.h3(y7aVar);
            return;
        }
        if (i != yv7.r4) {
            if (i == yv7.M3 && ((Long) objArr[0]).longValue() == b6f.h(this.c0).e()) {
                nm.r(y7aVar);
                nm.h3(y7aVar);
                return;
            }
            return;
        }
        ao0 ao0Var = new ao0((byte) 12);
        t8a t8aVar = this.l0;
        nm.e0(t8aVar, ao0Var);
        if (t8aVar != null) {
            t8aVar.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        an anVar = this.s1;
        if (anVar != null && (num = this.c1) != null) {
            Rect bounds = anVar.getBounds();
            View view = this.u1;
            float scaleY = view == null ? 1.0f : view.getScaleY();
            int alpha = this.s1.getAlpha();
            View view2 = this.u1;
            if (view2 == null) {
                bounds.height();
            } else {
                view2.getHeight();
            }
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.s1.w = (int) (Math.pow(this.e0.getAlpha(), 0.25d) * alpha * this.q1);
            if (this.t1 == null) {
                this.t1 = new Rect();
            }
            float f = (scaleY <= 1.0f || scaleY >= 1.5f) ? 0 : 2;
            View view3 = this.u1;
            float intValue = num.intValue() + f;
            float centerY = (scaleY - 1.0f) * (bounds.centerY() - (view3 == null ? 0.0f : view3.getPivotY()));
            boolean l = l();
            byte b = this.h1;
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + (!l ? nm.M(b) : getMeasuredHeight() - (nm.M(b) / 2.0f));
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.t1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            an anVar2 = this.s1;
            Rect rect = this.t1;
            int i = rect.left;
            Rect rect2 = this.t1;
            anVar2.setBounds(i, rect.top, (int) ((rect.width() / scaleY) + i), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.t1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.s1.draw(canvas);
            an anVar3 = this.s1;
            anVar3.w = alpha;
            anVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        f9a f9aVar = this.w1;
        if (f9aVar == null || this.x1 == null || f9aVar.H == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, -getTranslationY());
        this.w1.H.setAlpha((int) (this.v1 * 255.0f));
        this.w1.H.setBounds(this.x1);
        this.w1.H.setColorFilter(new PorterDuffColorFilter(ro2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
        this.w1.H.draw(canvas);
        canvas.restore();
    }

    public final long e() {
        return Math.max(300L, Math.min(45, this.T1 - this.S1) * 25) + d() + 16;
    }

    public final void f() {
        boolean canScrollVertically = (this.K1 ? this.m0 : this.l0).canScrollVertically(1);
        if (canScrollVertically != this.A1) {
            this.A1 = canScrollVertically;
            vs8.t(this.s0.animate(), canScrollVertically ? 1.0f : 0.0f, 200L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i, View view) {
        boolean z;
        int i2;
        int i3;
        Integer num;
        int i4;
        int i5;
        boolean z2;
        int i6 = this.C0.get(i);
        byte b = 1;
        Integer num2 = null;
        if (i6 >= 0) {
            ArrayList arrayList = this.Q0;
            if (i6 < arrayList.size()) {
                i44 i44Var = (i44) arrayList.get(i6);
                if (i44Var.h) {
                    return;
                }
                boolean z3 = i6 + 1 == arrayList.size();
                i4 = this.B0.get(i6);
                this.E0.add(Long.valueOf(i44Var.b.id));
                boolean z4 = i44Var.h;
                ArrayList arrayList2 = i44Var.c;
                i2 = 24;
                i3 = z4 ? arrayList2.size() : Math.min(24, arrayList2.size());
                num = i44Var.c.size() > 24 ? Integer.valueOf(i4 + 1 + i3) : null;
                i44Var.h = true;
                i5 = i44Var.c.size();
                z2 = z3;
                if (i5 > i3) {
                    num = Integer.valueOf(i4 + 1 + i3);
                    num2 = Integer.valueOf(i5 - i3);
                }
                A(false, true, true);
                if (num != null || num2 == null) {
                }
                this.R1 = view;
                this.S1 = num.intValue();
                this.T1 = num2.intValue() + num.intValue();
                this.U1 = SystemClock.elapsedRealtime();
                if (z2) {
                    post(new e44(this, num2.intValue() > i2 / 2 ? 1.5f : 3.5f, num.intValue(), b));
                    return;
                }
                return;
            }
        }
        if (i6 != -1 || (z = this.G0)) {
            return;
        }
        int i7 = (this.a != -1 ? 1 : 0) + (this.w != -1 ? 1 : 0);
        boolean z5 = this.R0;
        int i8 = i7 + (z5 ? 1 : 0);
        ArrayList arrayList3 = this.H0;
        int size = z ? arrayList3.size() : Math.min(38 - (z5 ? 1 : 0), arrayList3.size());
        int size2 = arrayList3.size();
        this.G0 = true;
        i2 = 40;
        i3 = size;
        num = null;
        i4 = i8;
        i5 = size2;
        z2 = false;
        if (i5 > i3) {
        }
        A(false, true, true);
        if (num != null) {
        }
    }

    public d8b getCollectionParticles() {
        d8b d8bVar = this.V1;
        if (d8bVar != null) {
            return d8bVar;
        }
        d8b d8bVar2 = new d8b(1, 8);
        this.V1 = d8bVar2;
        return d8bVar2;
    }

    public long getDialogId() {
        return b6f.h(this.c0).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void j() {
        int i = this.d0;
        if (i != 2) {
            String k = h50.k(new StringBuilder("emoji"), (i == 0 || i == 12 || i == 9 || i == 10) ? "status" : "reaction", "usehint");
            int i2 = gj7.g1().getInt(k, 0);
            if (i2 <= 3) {
                gj7.g1().edit().putInt(k, i2 + 1).apply();
            }
        }
    }

    public final boolean l() {
        int i = this.d0;
        return i == 5 || i == 10 || i == 12 || i == 15;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0024, code lost:
    
        if (r14.O.contains(java.lang.Long.valueOf(r16.documentId)) == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, nn nnVar) {
        j();
        if (nnVar != null) {
            byte b = 12;
            int i = this.d0;
            if (i == 0 || i == 12 || i == 9 || i == 10) {
            }
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = nnVar.getDocumentId();
            TLRPC.Document document = nnVar.document;
            int i2 = this.c0;
            if (document == null) {
                document = cn.e(i2, nnVar.documentId);
            }
            if (!(view instanceof f9a)) {
                n(view, Long.valueOf(nnVar.documentId), document, null, null);
                return;
            }
            final f9a f9aVar = (f9a) view;
            if (f9aVar.s == null && (i == 0 || i == 12 || i == 9 || i == 10)) {
                sy6.e0(i2).G1(tL_emojiStatus);
            }
            if (i != 0 && i != 12 && i != 9 && i != 10 && i != 2) {
                n(view, Long.valueOf(nnVar.documentId), document, f9aVar.s, null);
                return;
            }
            TLRPC.Document document2 = document;
            if (!E(f9aVar.s)) {
                n(view, Long.valueOf(nnVar.documentId), document2, f9aVar.s, null);
                return;
            }
            final ml7 ml7Var = new ml7(this, view, nnVar, document2, f9aVar, (byte) 20);
            if (this.z1 != null || this.s1 == null) {
                ml7Var.run();
                return;
            }
            f9aVar.b = true;
            final Rect rect = new Rect();
            q8a q8aVar = this.e0;
            int left = q8aVar.getLeft();
            t8a t8aVar = this.l0;
            rect.set(f9aVar.getLeft() + t8aVar.getLeft() + left, f9aVar.getTop() + t8aVar.getTop() + q8aVar.getTop(), f9aVar.getRight() + t8aVar.getLeft() + q8aVar.getLeft(), f9aVar.getBottom() + t8aVar.getTop() + q8aVar.getTop());
            Drawable drawable = f9aVar.H;
            final cn m = drawable instanceof cn ? cn.m(i2, ((cn) drawable).h(), null, 7) : null;
            this.w1 = f9aVar;
            Rect rect2 = new Rect();
            this.x1 = rect2;
            rect2.set(rect);
            final boolean[] zArr = new boolean[1];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.z1 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a8a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    an anVar;
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float f = mq1.f(floatValue, floatValue, floatValue, 1.0f);
                    v9a v9aVar = v9a.this;
                    v9aVar.q1 = f;
                    v9aVar.v1 = 1.0f - ((float) Math.pow(floatValue, 10.0d));
                    nm.a2(rect, v9aVar.t1, floatValue, v9aVar.x1);
                    float scaleX = f9aVar.getScaleX() * Math.max(1.0f, v9aVar.y1.getInterpolation(trh.a((3.0f * floatValue) - 2.0f, 0.0f, 1.0f)));
                    v9aVar.x1.set((int) emb.x(v9aVar.x1.width(), 2.0f, scaleX, r0.centerX()), (int) emb.x(v9aVar.x1.height(), 2.0f, scaleX, v9aVar.x1.centerY()), (int) h50.B(v9aVar.x1.width(), 2.0f, scaleX, v9aVar.x1.centerX()), (int) h50.B(v9aVar.x1.height(), 2.0f, scaleX, v9aVar.x1.centerY()));
                    v9aVar.invalidate();
                    if (floatValue > 0.85f) {
                        boolean[] zArr2 = zArr;
                        if (zArr2[0]) {
                            return;
                        }
                        zArr2[0] = true;
                        ml7Var.run();
                        if (m == null || (anVar = v9aVar.s1) == null) {
                            return;
                        }
                        anVar.f();
                    }
                }
            });
            this.z1.addListener(new i8(this, zArr, ml7Var, b));
            this.z1.setInterpolator(h63.h);
            this.z1.setDuration(260L);
            this.z1.start();
            return;
        }
        n(view, null, null, null, null);
    }

    public abstract void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        int i = this.c0;
        yv7.f(i).b(this, yv7.C0);
        yv7.f(i).b(this, yv7.z0);
        yv7.f(i).b(this, yv7.E1);
        yv7.f(i).b(this, yv7.D0);
        yv7.e().b(this, yv7.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            yv7.f(i).b(this, yv7.M3);
        }
        an anVar = this.s1;
        if (anVar != null) {
            anVar.n = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.M = false;
        int i = this.c0;
        yv7.f(i).n(this, yv7.C0);
        yv7.f(i).n(this, yv7.z0);
        yv7.f(i).n(this, yv7.E1);
        yv7.f(i).n(this, yv7.D0);
        yv7.e().n(this, yv7.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            yv7.f(i).n(this, yv7.M3);
        }
        an anVar = this.s1;
        if (anVar != null) {
            anVar.n = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.d0 == 6) {
            this.v0.x1((getMeasuredWidth() / nm.M(42.0f)) * 5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.U0;
        int i3 = this.d0;
        if (z && i3 != 3 && i3 != 4) {
            float M = nm.M(324.0f);
            Point point = nm.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(M, point.x * 0.95f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.min(nm.M(330.0f), point.y * 0.75f), TLObject.FLAG_31));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (nm.q.y * 0.35f), TLObject.FLAG_31));
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q(l9a l9aVar) {
        Integer num = this.d2;
        if (num != null) {
        }
        this.Y1 = l9aVar;
        boolean z = this.U0;
        t8a t8aVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < t8aVar.getChildCount(); i++) {
                View childAt = t8aVar.getChildAt(i);
                childAt.setScaleX(1.0f);
                childAt.setScaleY(1.0f);
            }
            return;
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Z1 = null;
        }
        ValueAnimator valueAnimator2 = this.a2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.a2 = null;
        }
        int i2 = this.d0;
        if (i2 == 3 || i2 == 4 || i2 == 6) {
            f();
            D(1.0f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Z1 = ofFloat;
        ofFloat.addUpdateListener(new x7a(this, null == true ? 1 : 0));
        this.Z1.addListener(new kw8((Object) this, (byte) 20));
        y7a y7aVar = new y7a(this, null == true ? 1 : 0);
        ep5.f = true;
        ep5.e = true;
        ep5.g = false;
        if (ep5.d) {
            ep5.d = false;
        }
        ep5.c = y7aVar;
        yv7.e().k(yv7.l1, 512);
        this.b2.d();
        this.Z1.setDuration(800L);
        t8aVar.setLayerType(2, null);
        this.j0.setLayerType(2, null);
        this.i0.setLayerType(2, null);
        this.f0.setLayerType(2, null);
        g82 g82Var = this.r0;
        if (g82Var != null) {
            g82Var.setLayerType(2, null);
        }
        View view = this.q0;
        if (view != null) {
            view.setLayerType(2, null);
        }
        this.h0.m(true);
        D(0.0f);
    }

    public boolean s() {
        return false;
    }

    public void setAnimationsEnabled(boolean z) {
        this.T = z;
    }

    public void setBackgroundDelegate(w8a w8aVar) {
        this.b0 = w8aVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        t91 t91Var = this.f0;
        if (z) {
            t91Var.setVisibility(0);
        } else {
            t91Var.setVisibility(8);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.a0 == z) {
            return;
        }
        this.a0 = z;
        if (z) {
            return;
        }
        nm.e0(this.l0, new ao0((byte) 25));
        int i = 0;
        while (true) {
            int childCount = this.h0.b.getChildCount();
            q24 q24Var = this.h0;
            if (i >= childCount) {
                q24Var.b.invalidate();
                return;
            }
            View childAt = q24Var.b.getChildAt(i);
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
            i++;
        }
    }

    public void setExpireDateHint(int i) {
        if (i <= 0) {
            return;
        }
        this.S0 = true;
        this.T0 = Integer.valueOf(i);
        A(true, false, true);
    }

    public void setForUser(boolean z) {
        this.V = z;
        A(false, false, true);
    }

    public void setForumIconDrawable(Drawable drawable) {
        this.R = drawable;
        f9a f9aVar = this.S;
        if (f9aVar != null) {
            f9aVar.f.e0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(t9a t9aVar) {
        this.L = t9aVar;
    }

    public void setRecentReactions(List<id9> list) {
        this.V0 = list;
        A(false, true, true);
    }

    public void setSaveState(int i) {
        this.d2 = Integer.valueOf(i);
    }

    public void setSelected(Long l) {
        HashSet hashSet = this.O;
        hashSet.clear();
        hashSet.add(l);
        t8a t8aVar = this.l0;
        if (t8aVar != null) {
            for (int i = 0; i < t8aVar.getChildCount(); i++) {
                if (t8aVar.getChildAt(i) instanceof f9a) {
                    f9a f9aVar = (f9a) t8aVar.getChildAt(i);
                    nn nnVar = f9aVar.e;
                    if (nnVar != null) {
                        f9aVar.d(hashSet.contains(Long.valueOf(nnVar.getDocumentId())), true);
                    } else {
                        f9aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            t8aVar.invalidate();
        }
    }

    public void setSelectedReaction(id9 id9Var) {
        this.N.clear();
        this.N.add(id9Var);
        t8a t8aVar = this.l0;
        if (t8aVar != null) {
            for (int i = 0; i < t8aVar.getChildCount(); i++) {
                if (t8aVar.getChildAt(i) instanceof f9a) {
                    f9a f9aVar = (f9a) t8aVar.getChildAt(i);
                    f9aVar.d(this.N.contains(f9aVar.x), true);
                }
            }
            t8aVar.invalidate();
        }
        j8a j8aVar = this.m0;
        if (j8aVar != null) {
            for (int i2 = 0; i2 < j8aVar.getChildCount(); i2++) {
                if (j8aVar.getChildAt(i2) instanceof f9a) {
                    f9a f9aVar2 = (f9a) j8aVar.getChildAt(i2);
                    f9aVar2.d(this.N.contains(f9aVar2.x), true);
                }
            }
            j8aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(id9.c(str));
        }
        t8a t8aVar = this.l0;
        if (t8aVar != null) {
            for (int i2 = 0; i2 < t8aVar.getChildCount(); i2++) {
                if (t8aVar.getChildAt(i2) instanceof f9a) {
                    f9a f9aVar = (f9a) t8aVar.getChildAt(i2);
                    f9aVar.d(this.N.contains(f9aVar.x), true);
                }
            }
            t8aVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        k8a k8aVar = this.v0;
        View m = k8aVar.m(i);
        int K0 = k8aVar.K0();
        if ((m != null || Math.abs(i - K0) <= 72.0f) && fna.c()) {
            yz3 yz3Var = new yz3((byte) 4, this.l0.getContext(), this);
            yz3Var.a = i;
            yz3Var.p = i2;
            k8aVar.v0(yz3Var);
            return;
        }
        int i3 = k8aVar.K0() < i ? 0 : 1;
        m27 m27Var = this.w0;
        m27Var.b = i3;
        m27Var.d(i, i2, false, false);
    }

    public final void u(String str, boolean z, boolean z2) {
        y7a y7aVar = this.N1;
        if (y7aVar != null) {
            nm.r(y7aVar);
            this.N1 = null;
        }
        r47 r47Var = this.O1;
        if (r47Var != null) {
            nm.r(r47Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        g9a g9aVar = this.u0;
        n8a n8aVar = this.j0;
        byte b = 1;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (n8aVar != null) {
                n8aVar.d(true);
                n8aVar.c(false);
            }
            g9aVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (n8aVar != null) {
                n8aVar.f.b(2);
            }
            if (!z3) {
                ArrayList arrayList = this.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = this.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = this.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                g9aVar.E(false);
            } else if (!str.equals(this.E1)) {
                y7a y7aVar2 = new y7a(this, b);
                this.N1 = y7aVar2;
                nm.i3(y7aVar2, 120L);
            }
            this.E1 = str;
            String[] H0 = nm.H0();
            if (!Arrays.equals(H0, f2)) {
                sy6.e0(this.c0).P(H0, false);
            }
            f2 = H0;
            r47 r47Var2 = new r47(this, str, z, z4, H0, (byte) 4);
            this.O1 = r47Var2;
            nm.i3(r47Var2, z2 ? 425L : 0L);
            if (n8aVar != null) {
                n8aVar.f.b(2);
                n8aVar.c(z);
            }
        }
        B();
    }

    @Override // tie
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = aje.u0(aje.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(ro2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            cn cnVar = this.a1;
            if (cnVar != null) {
                cnVar.setColorFilter(porterDuffColorFilter);
            }
            t8a t8aVar = this.l0;
            if (t8aVar != null) {
                t8aVar.invalidate();
            }
            j8a j8aVar = this.m0;
            if (j8aVar != null) {
                j8aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void v(float f) {
        ValueAnimator valueAnimator = this.m1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.m1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x0.getAlpha(), f * 0.25f);
        this.m1 = ofFloat;
        ofFloat.addUpdateListener(new x7a(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(h63.f);
        this.m1.start();
    }

    public final void w(Long l, boolean z) {
        boolean z2;
        HashSet hashSet = this.O;
        if (hashSet.contains(l)) {
            hashSet.remove(l);
            z2 = false;
        } else {
            hashSet.add(l);
            z2 = true;
        }
        t8a t8aVar = this.l0;
        if (t8aVar != null) {
            for (int i = 0; i < t8aVar.getChildCount(); i++) {
                if (t8aVar.getChildAt(i) instanceof f9a) {
                    f9a f9aVar = (f9a) t8aVar.getChildAt(i);
                    nn nnVar = f9aVar.e;
                    if (nnVar == null || nnVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = f9aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            f9aVar.e(z2, z);
                        }
                    } else {
                        f9aVar.e(z2, z);
                    }
                }
            }
            t8aVar.invalidate();
        }
    }

    public final void x(an anVar, View view) {
        Integer num;
        this.r1 = (anVar == null || (num = anVar.J) == null) ? 0 : num.intValue();
        this.s1 = anVar;
        this.u1 = view;
        if (this.M && anVar != null) {
            anVar.n = this;
        }
        invalidate();
    }

    public final void y(boolean z, boolean z2) {
        if (this.K1 == z) {
            return;
        }
        this.K1 = z;
        t8a t8aVar = this.l0;
        byte b = 0;
        t8aVar.setVisibility(0);
        j8a j8aVar = this.m0;
        j8aVar.setVisibility(0);
        ValueAnimator valueAnimator = this.J1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.M1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.M1 = null;
        }
        byte b2 = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.J1 = ofFloat;
        ofFloat.addUpdateListener(new b8a(this, z, b));
        this.J1.addListener(new p8a(this, z, b));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(h63.h);
        this.J1.start();
        vs8.u(((View) t8aVar.getParent()).animate().translationY((this.K1 && z2) ? -nm.M(36.0f) : 0.0f).setUpdateListener(new x7a(this, b2)), h63.f, 160L);
        if (this.K1 && z2) {
            j8aVar.setPadding(nm.M(5.0f), nm.M(54.0f), nm.M(5.0f), nm.M(38.0f));
        } else {
            j8aVar.setPadding(nm.M(5.0f), nm.M(54.0f), nm.M(5.0f), nm.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        t8a t8aVar = this.l0;
        if (t8aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < t8aVar.getChildCount(); i2++) {
                if (t8aVar.getChildAt(i2) instanceof f9a) {
                    f9a f9aVar = (f9a) t8aVar.getChildAt(i2);
                    nn nnVar = f9aVar.e;
                    if (nnVar == null || nnVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = f9aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            f9aVar.f();
                        }
                    } else {
                        f9aVar.f();
                    }
                    z = true;
                }
            }
            t8aVar.invalidate();
            if (z) {
                return;
            }
            while (true) {
                ArrayList arrayList = this.z0;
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
            v8a v8aVar = this.t0;
            if (v8aVar != null) {
                v8aVar.g(i);
            }
        }
    }

    public void k() {
    }

    public void o() {
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnRecentClearedListener(u9a u9aVar) {
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
    }

    public void p(f9a f9aVar, id9 id9Var) {
    }

    public void setSelectedReactions(HashSet<id9> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((id9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((id9) arrayList.get(i)).g));
            }
        }
    }

    public v9a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, wie wieVar, int i2) {
        this(eVar, context, z, num, i, z2, wieVar, i2, aje.u0(aje.p6, wieVar));
    }

    public v9a(e eVar, Context context, boolean z, Integer num, int i, wie wieVar) {
        this(eVar, context, z, num, i, true, wieVar, 16);
    }
}
