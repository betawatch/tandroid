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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class xia extends FrameLayout implements r28, w6c {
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
    public bia K;
    public final ArrayList K0;
    public boolean K1;
    public via L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public aha N1;
    public final HashSet O;
    public final ArrayList O0;
    public hb7 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public gia S;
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
    public pib V1;
    public final ArrayList W;
    public gia W0;
    public final aha W1;
    public boolean X0;
    public final aha X1;
    public float Y0;
    public nia Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public rn a1;
    public ValueAnimator a2;
    public int b;
    public xha b0;
    public mha b1;
    public final rp b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final z6c d1;
    public Integer d2;
    public int e;
    public final rha e0;
    public float e1;
    public int f;
    public final cb1 f0;
    public float f1;
    public final y54[] g0;
    public final e g1;
    public int h;
    public y54 h0;
    public final byte h1;
    public final pha i0;
    public final vha i1;
    public final oha j0;
    public int j1;
    public final s79 k0;
    public boolean k1;
    public final uha l0;
    public boolean l1;
    public final kha m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final xfa o0;
    public PorterDuffColorFilter o1;
    public final yg0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final la2 r0;
    public int r1;
    public int s;
    public final View s0;
    public pn s1;
    public final wha t0;
    public Rect t1;
    public final hia u0;
    public View u1;
    public final lha v0;
    public float v1;
    public int w;
    public final c97 w0;
    public gia w1;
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
    public xia(e eVar, Context context, boolean z, Integer num, int i, boolean z2, z6c z6cVar, int i2, int i3) {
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
        this.c0 = yuc.w0;
        this.g0 = new y54[2];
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
        this.W1 = new aha(this, (byte) 3);
        this.X1 = new aha(this, (byte) 4);
        this.b2 = new rp((int[]) null);
        this.c2 = new Paint();
        this.d1 = z6cVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences g1 = cq7.g1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = g1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == d7c.u0(d7c.p6, z6cVar);
        paint.setColor(d7c.u0(d7c.c6, z6cVar));
        paint2.setColor(mr2.p(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(igf.b(num.intValue(), cn.M(26.0f), cn.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > cn.M(170.0f);
        setFocusableInTouchMode(true);
        byte b = 14;
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 7) {
            this.h1 = i2;
            setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            setOnTouchListener(new c7(this, b));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.q0 = view;
            Drawable mutate = getResources().getDrawable(R.drawable.shadowed_bubble1).mutate();
            f8c.x(this, mutate, d7c.A8, z6cVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, eff.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / cn.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        cb1 cb1Var = new cb1((Object) this, context, (Object) z6cVar, (byte) 16);
        this.f0 = cb1Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        rha rhaVar = new rha(this, context, z7, z7, z6cVar, num5);
        Integer num6 = num5;
        z6c z6cVar2 = z6cVar;
        this.e0 = rhaVar;
        if (!z7) {
            rhaVar.setOutlineProvider(new sha(this, num6));
            rhaVar.setClipToOutline(true);
            if (z7) {
                rhaVar.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            rhaVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        }
        rhaVar.addView(cb1Var, eff.c(-1.0f, -1));
        addView(rhaVar, eff.d(-1, -1.0f, v28.D1, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            la2 la2Var = new la2(context, (byte) 24);
            this.r0 = la2Var;
            Drawable drawable = getResources().getDrawable(R.drawable.shadowed_bubble2_half);
            f8c.x(this, drawable, d7c.A8, z6cVar2, PorterDuff.Mode.MULTIPLY);
            la2Var.setBackground(drawable);
            i4 = 3;
            int i8 = (l() ? 80 : 48) | 3;
            float intValue = (num6.intValue() / cn.p) + (z6 ? -25 : 10);
            float f4 = l() ? 0.0f : this.h1 + 5;
            if (l()) {
                i5 = 14;
                f3 = this.h1 + 14;
            } else {
                i5 = 14;
                f3 = 0.0f;
            }
            addView(la2Var, eff.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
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
            z6c z6cVar3 = z6cVar2;
            int i11 = i6;
            tha thaVar = new tha(this, context, z6cVar3, z4, z5, i11, z8 ? new qy9(this, eVar, (byte) 27) : null, i7, i);
            v54 v54Var = thaVar.y;
            if (v54Var != null) {
                v54Var.setOnLongClickListener(new av(this, (byte) 16));
            }
            thaVar.a0 = false;
            if (i11 == 4) {
                thaVar.setAnimatedEmojiCacheType(13);
            } else {
                thaVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            thaVar.R = num8 == null;
            thaVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(thaVar, eff.c(36.0f, -1));
            }
            this.g0[i10] = thaVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            z6cVar2 = z6cVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        z6c z6cVar4 = z6cVar2;
        int i12 = i6;
        int i13 = i5;
        y54[] y54VarArr = this.g0;
        this.h0 = y54VarArr[0];
        y54VarArr[1].setVisibility(8);
        pha phaVar = new pha(context, num9, (byte) 1);
        this.i0 = phaVar;
        f8c.h(d7c.X6, z6cVar4, phaVar);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(phaVar, eff.d(-1, 1.0f / cn.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        cn.X3(phaVar, true, f, true, false);
        uha uhaVar = new uha(this, context, i12);
        this.l0 = uhaVar;
        vha vhaVar = new vha();
        this.i1 = vhaVar;
        vhaVar.c = (short) 220;
        vhaVar.e = (short) 260;
        vhaVar.f = (short) 160;
        vhaVar.g = (short) 160;
        vhaVar.m = false;
        k93 k93Var = k93.h;
        vhaVar.i = k93Var;
        vhaVar.C = false;
        uhaVar.setItemAnimator(vhaVar);
        float f5 = f;
        uhaVar.setPadding(cn.M(5.0f), cn.M(2.0f), cn.M(5.0f), cn.M(38.0f));
        wha whaVar = new wha(this);
        this.t0 = whaVar;
        uhaVar.setAdapter(whaVar);
        lha lhaVar = new lha(this, (byte) 1);
        this.v0 = lhaVar;
        uhaVar.setLayoutManager(lhaVar);
        lhaVar.O = new jha(this, (byte) 0);
        s79 s79Var = new s79(context, (byte) 5);
        this.k0 = s79Var;
        xfa xfaVar = new xfa(this, context);
        this.o0 = xfaVar;
        xfaVar.addView(uhaVar, eff.d(-1, -1.0f, v28.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        s79Var.addView(xfaVar, eff.d(-1, -1.0f, v28.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        kha khaVar = new kha(this, context);
        this.m0 = khaVar;
        if (khaVar.getItemAnimator() != null) {
            num2 = num9;
            khaVar.getItemAnimator().n(180L);
            khaVar.getItemAnimator().i = k93Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(uo6.M0(2131747781, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(uo6.M0(2131747782, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(uo6.M0(2131747743, null));
        } else if (i12 == i13) {
            textView.setText(uo6.M0(2131747783, null));
        } else {
            textView.setText(uo6.M0(2131747772, null));
        }
        textView.setTextSize(1, 14.0f);
        f8c.X(textView, d7c.xf, z6cVar4);
        yg0 yg0Var = new yg0(context);
        this.p0 = yg0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(yg0Var, eff.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, eff.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        s79Var.addView(frameLayout, eff.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        khaVar.setPadding(cn.M(5.0f), cn.M(54.0f), cn.M(5.0f), cn.M(38.0f));
        hia hiaVar = new hia(this);
        this.u0 = hiaVar;
        khaVar.setAdapter(hiaVar);
        lha lhaVar2 = new lha(this, (byte) 0);
        khaVar.setLayoutManager(lhaVar2);
        lhaVar2.O = new jha(this, (byte) 1);
        khaVar.setVisibility(8);
        s79Var.addView(khaVar, eff.d(-1, -1.0f, v28.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(s79Var, eff.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / cn.p) + 36.0f, 0.0f, 0.0f));
        c97 c97Var = new c97(uhaVar, lhaVar);
        this.w0 = c97Var;
        c97Var.i = new c34(this, (byte) 3);
        c97Var.h = new bha(this);
        nha nhaVar = new nha(this, i12, context, z6cVar4, num);
        uhaVar.a1 = nhaVar;
        o45 o45Var = (o45) uhaVar.O1.b;
        o45Var.t = true;
        o45Var.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        khaVar.a1 = nhaVar;
        o45 o45Var2 = (o45) khaVar.O1.b;
        o45Var2.t = true;
        o45Var2.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        ada adaVar = new ada(this, i12, (byte) 1);
        uhaVar.setOnItemClickListener(adaVar);
        khaVar.setOnItemClickListener(adaVar);
        oha ohaVar = new oha(this, context, z2);
        this.j0 = ohaVar;
        ohaVar.setTranslationY(-cn.M(52.0f));
        ohaVar.setVisibility(4);
        s79Var.addView(ohaVar, eff.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        pha phaVar2 = new pha(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(R.drawable.gradient_top);
        int i14 = d7c.A8;
        b8c K = f8c.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.k(phaVar2, drawable2, K.a, -1, 2, K.d, z6cVar, mode);
        phaVar2.setBackground(drawable2);
        phaVar2.setAlpha(0.0f);
        this.e0.addView(phaVar2, eff.d(-1, 20.0f, 55, 0.0f, (f5 / cn.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(R.drawable.gradient_bottom);
        f8c.x(this, drawable3, i14, z6cVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, eff.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, eff.c(-1.0f, -1));
        int i15 = this.c0;
        i57.e0(i15);
        i57.e0(i15).E(5);
        if (i12 == i13) {
            cq7.w1(this.c0).G0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            i57.e0(i15).D();
        } else if (i12 == 9 || i12 == 10) {
            if (cq7.w1(i15).d4.getBoolean("resetemojipacks", true)) {
                i57.e0(i15).d1(5, false, false);
                cq7.w1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            i57.e0(i15).O(2, false);
            i57.e0(i15).b1();
            i57.e0(i15).o0(new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), false);
        } else if (i12 == 0 || i12 == 12) {
            i57.e0(i15).O(0, true);
            i57.e0(i15).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        } else if (i12 == 3) {
            i57.e0(i15).y();
        } else if (i12 == 4) {
            i57.e0(i15).Z0(false, true, false, 0);
            i57.e0(i15).E(0);
        }
        this.Z0.l0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            o13 o13Var = sz5.z().p;
            if (((CountDownLatch) o13Var.c) == null) {
                z3 = true;
                o13Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            yu5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, yg0 yg0Var) {
        List list;
        tz5 b;
        String str;
        if (yg0Var != null) {
            ArrayList arrayList = new ArrayList(i57.e0(i).w0[1]);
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
                if ((arrayList.get(i2) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(qh7.W(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(i57.e0(i).u0(5));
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
                            if (document3 != null && list.contains(qh7.W(document3, null, null))) {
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
                jzb d = fw3.d(document.thumbs, d7c.g6, 0.2f, false);
                TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = tz5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && qh7.U2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = tz5.b(document);
                    str = "36_36";
                }
                yg0Var.setLayerNum(7);
                yg0Var.setRoundRadius(cn.M(4.0f));
                yg0Var.k(b, str, tz5.c(y, document), "36_36", d, document);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCacheType() {
        int i = 13;
        int i2 = this.d0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return rn.f();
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
                e = y50.e(a.b, R.drawable.msg_filled_blocked);
                this.n1 = e;
            } else {
                e = y50.e(a.b, R.drawable.msg_settings_premium);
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
        String c = s24.c(str);
        int i = 0;
        while (true) {
            if (i >= tL_messages_stickerSet.packs.size()) {
                j = 0;
                break;
            }
            if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(s24.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
        i57.e0(i);
        zArr[i] = true;
        i57.e0(i).E(5);
        i57.e0(i).O(0, true);
        i57.e0(i).D();
        i57.e0(i).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        i57.e0(i).S();
        i57.e0(i).y();
        jlb.I3.c(i, 1, new rm3(i, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigReactionAnimatedEmoji(rn rnVar) {
        rn rnVar2;
        if (!this.M || (rnVar2 = this.a1) == rnVar) {
            return;
        }
        if (rnVar2 != null) {
            rnVar2.o(this);
        }
        this.a1 = rnVar;
        if (rnVar != null) {
            rnVar.setColorFilter(this.o1);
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
        TLRPC.TL_emojiList tL_emojiList;
        ArrayList<Long> arrayList3;
        int i2;
        int i3;
        int i4;
        TLRPC.TL_emojiList tL_emojiList2;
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
        uha uhaVar;
        int i12;
        int i13;
        ArrayList arrayList7;
        HashSet hashSet2;
        SparseIntArray sparseIntArray3;
        i57 i57Var;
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
        boolean z8 = !this.T ? false : z2;
        int i20 = this.c0;
        i57 e0 = i57.e0(i20);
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
        i57 i57Var2 = e0;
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
                tL_emojiList = i57.e0(i20).R1;
                if (tL_emojiList != null && (arrayList3 = tL_emojiList.document_id) != null && !arrayList3.isEmpty()) {
                    i2 = 0;
                    while (i2 < tL_emojiList.document_id.size()) {
                        arrayList16.add(new co(tL_emojiList.document_id.get(i2).longValue(), (Paint.FontMetricsInt) null));
                        i2++;
                        tL_emojiList = tL_emojiList;
                    }
                    for (i3 = 0; i3 < arrayList16.size(); i3++) {
                        arrayList14.add(Long.valueOf((((co) arrayList16.get(i3)).getDocumentId() * 13) + 43223));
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
                    ArrayList arrayList24 = i57.e0(i20).n;
                    for (int i23 = 0; i23 < arrayList24.size(); i23++) {
                        arrayList20.add(((TLRPC.TL_availableReaction) arrayList24.get(i23)).activate_animation);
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
                    String str = yuc.h(i20).i0;
                    if (str != null) {
                        TLRPC.TL_messages_stickerSet r0 = i57.e0(i20).r0(str);
                        tL_messages_stickerSet = r0 == null ? i57.e0(i20).p0(str) : r0;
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
                                arrayList16.add(new co(tL_messages_stickerSet.documents.get(i27), (Paint.FontMetricsInt) null));
                                i27++;
                                tL_messages_stickerSet = tL_messages_stickerSet;
                            }
                        }
                        for (int i28 = 0; i28 < arrayList16.size(); i28++) {
                            arrayList14.add(Long.valueOf((((co) arrayList16.get(i28)).getDocumentId() * 13) + 43223));
                            this.y0++;
                        }
                    }
                }
            } else if (this.U) {
                arrayList20.addAll(i57.e0(i20).j0[0]);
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
                TLRPC.TL_emojiList tL_emojiList3 = this.V ? i57.e0(i20).P1 : i57.e0(i20).Q1;
                if (tL_emojiList3 != null && (arrayList12 = tL_emojiList3.document_id) != null && !arrayList12.isEmpty()) {
                    b84 b84Var = new b84();
                    b84Var.f = true;
                    b84Var.g = false;
                    b84Var.h = true;
                    b84Var.e = true;
                    b84Var.b = new TLRPC.TL_stickerSet();
                    b84Var.a = tL_emojiList3.document_id.get(0);
                    arrayList19.size();
                    arrayList19.add(b84Var);
                    int i30 = 0;
                    while (i30 < tL_emojiList3.document_id.size()) {
                        arrayList16.add(new co(tL_emojiList3.document_id.get(i30).longValue(), (Paint.FontMetricsInt) null));
                        i30++;
                        tL_emojiList3 = tL_emojiList3;
                    }
                    for (int i31 = 0; i31 < arrayList16.size(); i31++) {
                        arrayList14.add(Long.valueOf((((co) arrayList16.get(i31)).getDocumentId() * 13) + 43223));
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
            if ((i21 != 9 || i21 == 10) && (tL_emojiList2 = i57.e0(i20).S1) != null) {
                HashSet hashSet3 = new HashSet();
                hashSet3.addAll(tL_emojiList2.document_id);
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
                        if (((pl9) arrayList26.get(i33)).e) {
                            arrayList11.add((pl9) arrayList26.remove(i33));
                            i33--;
                        }
                        i33++;
                    }
                    if (i21 != 8 || i21 == 11 || i21 == 13) {
                        arrayList17.addAll(arrayList26);
                    } else {
                        for (int i34 = 0; i34 < 16; i34++) {
                            if (!arrayList26.isEmpty()) {
                                arrayList17.add((pl9) arrayList26.remove(0));
                            }
                        }
                    }
                    i16 = 0;
                    while (i16 < arrayList17.size()) {
                        arrayList14.add(Long.valueOf((((pl9) arrayList17.get(i16)).hashCode() * 13) - 5632));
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
                                if (((pl9) arrayList26.get(i18)).g != 0) {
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
                            } else if (yuc.h(i20).p()) {
                                int i36 = this.y0;
                                this.y0 = i36 + 1;
                                this.h = i36;
                                arrayList14.add(5L);
                            }
                        }
                        this.b = this.y0;
                        arrayList18.addAll(arrayList26);
                        for (i19 = 0; i19 < arrayList18.size(); i19++) {
                            arrayList14.add(Long.valueOf((((pl9) arrayList18.get(i19)).h * 13) + (z7 ? 4235 : -3142)));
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
                            arrayList14.add(Long.valueOf(((pl9) arrayList11.get(i17)).c * 19));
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
                    i57 e02 = i57.e0(i20);
                    Long[] lArr = e02.J0;
                    ArrayList[] arrayListArr = e02.I0;
                    if (!e02.K0[0]) {
                        e02.O(0, true);
                    } else if (arrayListArr[0] == null || (lArr[0] != null && (System.currentTimeMillis() / 1000) - lArr[0].longValue() > 1800)) {
                        e02.O(0, false);
                    }
                    ArrayList arrayList27 = arrayListArr[0];
                    TLRPC.TL_messages_stickerSet o0 = i57.e0(i20).o0((i21 == 0 || i21 == 12) ? new TLRPC.TL_inputStickerSetEmojiDefaultStatuses() : new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), true);
                    if (o0 != null) {
                        if (i != 0) {
                            this.y0++;
                            arrayList14.add(2L);
                        }
                        if (i21 == 0 || i21 == 12) {
                            S = i57.e0(i20).S();
                        } else {
                            i57 e03 = i57.e0(i20);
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
                                arrayList16.add(new co(o0.documents.get(i38), (Paint.FontMetricsInt) null));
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
                                Long h = lvc.h((TLRPC.EmojiStatus) obj);
                                if (h != null) {
                                    while (true) {
                                        if (i5 >= arrayList16.size()) {
                                            ArrayList arrayList29 = arrayList27;
                                            int i40 = size5;
                                            arrayList16.add(new co(h.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                            arrayList27 = arrayList29;
                                            size5 = i40;
                                        } else {
                                            i5 = ((co) arrayList16.get(i5)).getDocumentId() != h.longValue() ? i5 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (S != null && !S.isEmpty()) {
                            int size6 = S.size();
                            int i41 = 0;
                            while (i41 < size6) {
                                Object obj2 = S.get(i41);
                                i41++;
                                Long h3 = lvc.h((TLRPC.EmojiStatus) obj2);
                                if (h3 != null) {
                                    while (true) {
                                        if (i7 >= arrayList16.size()) {
                                            arrayList16.add(new co(h3.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                        } else {
                                            i7 = ((co) arrayList16.get(i7)).getDocumentId() != h3.longValue() ? i7 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (arrayList16.size() <= 40 - i || this.G0) {
                            for (int i42 = 0; i42 < arrayList16.size(); i42++) {
                                arrayList14.add(Long.valueOf((((co) arrayList16.get(i42)).getDocumentId() * 13) + 43223));
                                this.y0++;
                            }
                        } else {
                            for (int i43 = 0; i43 < 39 - i; i43++) {
                                arrayList14.add(Long.valueOf((((co) arrayList16.get(i43)).getDocumentId() * 13) + 43223));
                                this.y0++;
                            }
                            arrayList14.add(Long.valueOf(((((arrayList16.size() - 40) + i) + 1) * 13) - 5531));
                            bia biaVar = this.K;
                            if (biaVar != null) {
                                TextView textView = biaVar.a;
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
                qfb D = zfb.v(i20, false).D(getDialogId(), true);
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
                    int i44 = this.y0;
                    this.y0 = i44 + 1;
                    this.n = i44;
                    arrayList14.add(22L);
                    this.r = this.y0;
                    int size7 = arrayList5.size();
                    int i45 = 0;
                    while (i45 < size7) {
                        Object obj4 = arrayList5.get(i45);
                        i45++;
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
                String[][] strArr = l44.e;
                for (int i46 = 0; i46 < 8; i46++) {
                    String[] strArr2 = strArr[i46];
                    int length = strArr2.length;
                    int i47 = 0;
                    while (i47 < length) {
                        arrayList4.add(strArr2[i47]);
                        long j3 = j2;
                        arrayList14.add(Long.valueOf((r10.hashCode() * j) + j3));
                        this.y0++;
                        i47++;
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
                                        z6 = qh7.N4(tL_messages_stickerSet2.documents.get(0));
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
                            b84 b84Var2 = new b84();
                            b84Var2.f = true;
                            b84Var2.g = false;
                            b84Var2.h = true;
                            if (i21 == 4) {
                                b84Var2.e = false;
                            } else {
                                b84Var2.e = !qh7.g4(tL_messages_stickerSet2);
                            }
                            b84Var2.b = tL_messages_stickerSet2.set;
                            b84Var2.c = h(tL_messages_stickerSet2.documents, hashSet);
                            arrayList19.size();
                            arrayList19.add(b84Var2);
                            this.y0 = b84Var2.c.size() + this.y0;
                            for (int i48 = 0; i48 < b84Var2.c.size(); i48++) {
                                arrayList14.add(Long.valueOf((((TLRPC.Document) b84Var2.c.get(i48)).id * 13) + 3212));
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
                                if (((b84) arrayList19.get(i50)).b.id == stickerSet4.id) {
                                    arrayList10 = arrayList19;
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    sparseIntArray4 = sparseIntArray14;
                                    i57Var = i57Var2;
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
                                    i57Var = i57Var2;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    sparseIntArray3 = sparseIntArray11;
                                    i14 = 10;
                                    TLRPC.TL_messages_stickerSet n0 = i57Var.n0(i57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    if (n0 != null) {
                                        arrayList9 = n0.documents;
                                        z5 = qh7.g4(n0);
                                        tL_inputStickerSetID = null;
                                        if (arrayList9 != null || (((i21 == 5 || i21 == 7) && (arrayList9.isEmpty() || !qh7.N4(arrayList9.get(0)))) || ((i21 == i14 || i21 == 9) && !stickerSet.channel_emoji_status))) {
                                            arrayList10 = arrayList8;
                                        } else {
                                            sparseIntArray15.put(this.y0, arrayList8.size());
                                            sparseIntArray4.put(arrayList8.size(), this.y0);
                                            this.y0++;
                                            arrayList14.add(Long.valueOf((stickerSet.id * 13) + 9211));
                                            b84 b84Var3 = new b84();
                                            b84Var3.d = tL_inputStickerSetID;
                                            b84Var3.f = arrayList31.contains(Long.valueOf(stickerSet.id));
                                            b84Var3.g = true;
                                            if (i21 == 4) {
                                                b84Var3.e = false;
                                            } else {
                                                b84Var3.e = !z5;
                                            }
                                            b84Var3.b = stickerSet;
                                            b84Var3.c = h(arrayList9, hashSet2);
                                            arrayList8.size();
                                            b84Var3.h = this.E0.contains(Long.valueOf(b84Var3.b.id));
                                            if (b84Var3.c.size() <= 24 || b84Var3.h) {
                                                sparseIntArray5 = sparseIntArray3;
                                                this.y0 = b84Var3.c.size() + this.y0;
                                                for (int i52 = 0; i52 < b84Var3.c.size(); i52++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) b84Var3.c.get(i52)).id * 13) + 3212));
                                                }
                                            } else {
                                                this.y0 += 24;
                                                for (int i53 = 0; i53 < 23; i53++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) b84Var3.c.get(i53)).id * 13) + 3212));
                                                }
                                                arrayList14.add(Long.valueOf(((b84Var3.c.size() - 23) * 169) + ((stickerSet.id * 13) - 5531)));
                                                sparseIntArray5 = sparseIntArray3;
                                                sparseIntArray5.put(this.y0 - 1, arrayList8.size());
                                            }
                                            if (b84Var3.f || i21 == 4 || i21 == 5 || i21 == 7 || i21 == 6) {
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
                                            arrayList10.add(b84Var3);
                                        }
                                    } else {
                                        tL_inputStickerSetID = i57.c0(stickerSetCovered.set);
                                        arrayList9 = new ArrayList<>();
                                        z5 = true;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    }
                                } else {
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    i57Var = i57Var2;
                                    i14 = 10;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        ArrayList<TLRPC.Document> arrayList35 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                        z5 = qh7.f4(stickerSetCovered);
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
                        i57Var2 = i57Var;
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
                this.h0.p(arrayList6);
            }
            uhaVar = this.l0;
            if (z9) {
                uhaVar.setItemAnimator(null);
            } else {
                uhaVar.setItemAnimator(this.i1);
            }
            wha whaVar = this.t0;
            if (z3) {
                i12 = 0;
                whaVar.f();
            } else {
                i12 = 0;
                wd8.a(new x82(this, arrayList15, (byte) 6), false).c(whaVar);
            }
            if (uhaVar.N1) {
                uhaVar.B0(i12);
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
        tL_emojiList = i57.e0(i20).R1;
        if (tL_emojiList != null) {
            i2 = 0;
            while (i2 < tL_emojiList.document_id.size()) {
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
        hashSet32.addAll(tL_emojiList2.document_id);
        hashSet = hashSet32;
        if (this.V0 == null) {
        }
        arrayList22.clear();
        long j22 = 13334;
        if (i21 != 0) {
        }
        qfb D2 = zfb.v(i20, false).D(getDialogId(), true);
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
        uhaVar = this.l0;
        if (z9) {
        }
        wha whaVar2 = this.t0;
        if (z3) {
        }
        if (uhaVar.N1) {
        }
    }

    public final void B() {
        oha ohaVar = this.j0;
        if (ohaVar == null) {
            return;
        }
        if (this.D1) {
            ohaVar.clearAnimation();
            ohaVar.setVisibility(0);
            ohaVar.animate().translationY(0.0f).start();
            return;
        }
        uha uhaVar = this.l0;
        if (uhaVar.getChildCount() <= 0) {
            ohaVar.setTranslationY(-cn.M(52.0f));
            return;
        }
        View childAt = uhaVar.getChildAt(0);
        if (RecyclerView.U(childAt) != this.a || !"searchbox".equals(childAt.getTag())) {
            ohaVar.setTranslationY(-cn.M(52.0f));
        } else {
            ohaVar.setVisibility(0);
            ohaVar.setTranslationY(childAt.getY());
        }
    }

    public final void D(float f) {
        View view = this.q0;
        if (view != null) {
            float interpolation = k93.g.getInterpolation(igf.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            view.setScaleY(interpolation * (l() ? -1 : 1));
        }
        la2 la2Var = this.r0;
        if (la2Var != null) {
            float a = igf.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            la2Var.setAlpha(a);
            la2Var.setScaleX(a);
            la2Var.setScaleY(a * (l() ? -1 : 1));
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = igf.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = igf.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = igf.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = igf.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        k93 k93Var = k93.h;
        float interpolation2 = k93Var.getInterpolation(a2);
        float interpolation3 = k93Var.getInterpolation(a3);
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
        rha rhaVar = this.e0;
        rhaVar.setTranslationY(cn.M(-5.0f) * f5);
        if (la2Var != null) {
            la2Var.setTranslationY(cn.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        rhaVar.invalidateOutline();
        if (la2Var != null) {
            la2Var.setAlpha(a5);
        }
        pha phaVar = this.i0;
        phaVar.setAlpha(a5);
        phaVar.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = phaVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(rhaVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(rhaVar.getHeight(), 2.0d) + Math.pow(rhaVar.getWidth() - pivotX, 2.0d)));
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
            float s = cn.s(a4, (float) Math.sqrt(y50.y(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            uha uhaVar = this.l0;
            if (i >= uhaVar.getChildCount()) {
                this.o0.invalidate();
                uhaVar.invalidate();
                return;
            }
            View childAt2 = uhaVar.getChildAt(i);
            if (childAt2 instanceof gia) {
                gia giaVar = (gia) childAt2;
                float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                if (l()) {
                    height2 = getMeasuredHeight() - height2;
                }
                float s2 = cn.s(a4, (float) Math.sqrt(y50.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                if (Float.isNaN(s2)) {
                    s2 = 0.0f;
                }
                giaVar.setAnimatedScale(s2);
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

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.z0;
        aha ahaVar = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                cn.r(ahaVar);
                cn.g3(ahaVar);
                return;
            }
            return;
        }
        if (i == v28.C0) {
            cn.r(ahaVar);
            cn.g3(ahaVar);
            return;
        }
        if (i == v28.E1) {
            cn.r(ahaVar);
            cn.g3(ahaVar);
            return;
        }
        if (i == v28.D0) {
            cn.r(ahaVar);
            cn.g3(ahaVar);
            return;
        }
        if (i != v28.r4) {
            if (i == v28.M3 && ((Long) objArr[0]).longValue() == yuc.h(this.c0).e()) {
                cn.r(ahaVar);
                cn.g3(ahaVar);
                return;
            }
            return;
        }
        zo0 zo0Var = new zo0((byte) 12);
        uha uhaVar = this.l0;
        cn.e0(uhaVar, zo0Var);
        if (uhaVar != null) {
            uhaVar.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        pn pnVar = this.s1;
        if (pnVar != null && (num = this.c1) != null) {
            Rect bounds = pnVar.getBounds();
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
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + (!l ? cn.M(b) : getMeasuredHeight() - (cn.M(b) / 2.0f));
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.t1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            pn pnVar2 = this.s1;
            Rect rect = this.t1;
            int i = rect.left;
            Rect rect2 = this.t1;
            pnVar2.setBounds(i, rect.top, (int) ((rect.width() / scaleY) + i), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.t1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.s1.draw(canvas);
            pn pnVar3 = this.s1;
            pnVar3.w = alpha;
            pnVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        gia giaVar = this.w1;
        if (giaVar == null || this.x1 == null || giaVar.H == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, -getTranslationY());
        this.w1.H.setAlpha((int) (this.v1 * 255.0f));
        this.w1.H.setBounds(this.x1);
        this.w1.H.setColorFilter(new PorterDuffColorFilter(mr2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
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
            k09.t(this.s0.animate(), canScrollVertically ? 1.0f : 0.0f, 200L);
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
                b84 b84Var = (b84) arrayList.get(i6);
                if (b84Var.h) {
                    return;
                }
                boolean z3 = i6 + 1 == arrayList.size();
                i4 = this.B0.get(i6);
                this.E0.add(Long.valueOf(b84Var.b.id));
                boolean z4 = b84Var.h;
                ArrayList arrayList2 = b84Var.c;
                i2 = 24;
                i3 = z4 ? arrayList2.size() : Math.min(24, arrayList2.size());
                num = b84Var.c.size() > 24 ? Integer.valueOf(i4 + 1 + i3) : null;
                b84Var.h = true;
                i5 = b84Var.c.size();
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
                    post(new x74(this, num2.intValue() > i2 / 2 ? 1.5f : 3.5f, num.intValue(), b));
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

    public pib getCollectionParticles() {
        pib pibVar = this.V1;
        if (pibVar != null) {
            return pibVar;
        }
        pib pibVar2 = new pib(1, 8);
        this.V1 = pibVar2;
        return pibVar2;
    }

    public long getDialogId() {
        return yuc.h(this.c0).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void j() {
        int i = this.d0;
        if (i != 2) {
            String k = y50.k(new StringBuilder("emoji"), (i == 0 || i == 12 || i == 9 || i == 10) ? "status" : "reaction", "usehint");
            int i2 = cq7.g1().getInt(k, 0);
            if (i2 <= 3) {
                cq7.g1().edit().putInt(k, i2 + 1).apply();
            }
        }
    }

    public final boolean l() {
        int i = this.d0;
        return i == 5 || i == 10 || i == 12 || i == 15;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0022, code lost:
    
        if (r13.O.contains(java.lang.Long.valueOf(r15.documentId)) == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, co coVar) {
        j();
        if (coVar != null) {
            int i = this.d0;
            if (i == 0 || i == 12 || i == 9 || i == 10) {
            }
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = coVar.getDocumentId();
            TLRPC.Document document = coVar.document;
            int i2 = this.c0;
            if (document == null) {
                document = rn.e(i2, coVar.documentId);
            }
            if (!(view instanceof gia)) {
                n(view, Long.valueOf(coVar.documentId), document, null, null);
                return;
            }
            final gia giaVar = (gia) view;
            if (giaVar.s == null && (i == 0 || i == 12 || i == 9 || i == 10)) {
                i57.e0(i2).G1(tL_emojiStatus);
            }
            if (i != 0 && i != 12 && i != 9 && i != 10 && i != 2) {
                n(view, Long.valueOf(coVar.documentId), document, giaVar.s, null);
                return;
            }
            TLRPC.Document document2 = document;
            if (!E(giaVar.s)) {
                n(view, Long.valueOf(coVar.documentId), document2, giaVar.s, null);
                return;
            }
            final fz7 fz7Var = new fz7((Object) this, (Object) view, (Object) coVar, (Object) document2, (Object) giaVar, (byte) 20);
            if (this.z1 != null || this.s1 == null) {
                fz7Var.run();
                return;
            }
            giaVar.b = true;
            final Rect rect = new Rect();
            rha rhaVar = this.e0;
            int left = rhaVar.getLeft();
            uha uhaVar = this.l0;
            rect.set(giaVar.getLeft() + uhaVar.getLeft() + left, giaVar.getTop() + uhaVar.getTop() + rhaVar.getTop(), giaVar.getRight() + uhaVar.getLeft() + rhaVar.getLeft(), giaVar.getBottom() + uhaVar.getTop() + rhaVar.getTop());
            Drawable drawable = giaVar.H;
            final rn m = drawable instanceof rn ? rn.m(i2, ((rn) drawable).h(), null, 7) : null;
            this.w1 = giaVar;
            Rect rect2 = new Rect();
            this.x1 = rect2;
            rect2.set(rect);
            final boolean[] zArr = new boolean[1];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.z1 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cha
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    pn pnVar;
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float f = bs1.f(floatValue, floatValue, floatValue, 1.0f);
                    xia xiaVar = xia.this;
                    xiaVar.q1 = f;
                    xiaVar.v1 = 1.0f - ((float) Math.pow(floatValue, 10.0d));
                    cn.a2(rect, xiaVar.t1, floatValue, xiaVar.x1);
                    float scaleX = giaVar.getScaleX() * Math.max(1.0f, xiaVar.y1.getInterpolation(igf.a((3.0f * floatValue) - 2.0f, 0.0f, 1.0f)));
                    xiaVar.x1.set((int) bxb.x(xiaVar.x1.width(), 2.0f, scaleX, r0.centerX()), (int) bxb.x(xiaVar.x1.height(), 2.0f, scaleX, xiaVar.x1.centerY()), (int) y50.B(xiaVar.x1.width(), 2.0f, scaleX, xiaVar.x1.centerX()), (int) y50.B(xiaVar.x1.height(), 2.0f, scaleX, xiaVar.x1.centerY()));
                    xiaVar.invalidate();
                    if (floatValue > 0.85f) {
                        boolean[] zArr2 = zArr;
                        if (zArr2[0]) {
                            return;
                        }
                        zArr2[0] = true;
                        fz7Var.run();
                        if (m == null || (pnVar = xiaVar.s1) == null) {
                            return;
                        }
                        pnVar.f();
                    }
                }
            });
            this.z1.addListener(new k8(this, zArr, fz7Var, (byte) 11));
            this.z1.setInterpolator(k93.h);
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
        v28.f(i).b(this, v28.C0);
        v28.f(i).b(this, v28.z0);
        v28.f(i).b(this, v28.E1);
        v28.f(i).b(this, v28.D0);
        v28.e().b(this, v28.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            v28.f(i).b(this, v28.M3);
        }
        pn pnVar = this.s1;
        if (pnVar != null) {
            pnVar.n = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.M = false;
        int i = this.c0;
        v28.f(i).n(this, v28.C0);
        v28.f(i).n(this, v28.z0);
        v28.f(i).n(this, v28.E1);
        v28.f(i).n(this, v28.D0);
        v28.e().n(this, v28.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            v28.f(i).n(this, v28.M3);
        }
        pn pnVar = this.s1;
        if (pnVar != null) {
            pnVar.n = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.d0 == 6) {
            this.v0.x1((getMeasuredWidth() / cn.M(42.0f)) * 5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.U0;
        int i3 = this.d0;
        if (z && i3 != 3 && i3 != 4) {
            float M = cn.M(324.0f);
            Point point = cn.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(M, point.x * 0.95f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.min(cn.M(330.0f), point.y * 0.75f), TLObject.FLAG_31));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (cn.q.y * 0.35f), TLObject.FLAG_31));
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q(nia niaVar) {
        Integer num = this.d2;
        if (num != null) {
        }
        this.Y1 = niaVar;
        boolean z = this.U0;
        uha uhaVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < uhaVar.getChildCount(); i++) {
                View childAt = uhaVar.getChildAt(i);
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
        ofFloat.addUpdateListener(new zga(this, null == true ? 1 : 0));
        this.Z1.addListener(new k49((Object) this, (byte) 18));
        aha ahaVar = new aha(this, null == true ? 1 : 0);
        yu5.f = true;
        yu5.e = true;
        yu5.g = false;
        if (yu5.d) {
            yu5.d = false;
        }
        yu5.c = ahaVar;
        v28.e().k(v28.l1, 512);
        this.b2.d();
        this.Z1.setDuration(800L);
        uhaVar.setLayerType(2, null);
        this.j0.setLayerType(2, null);
        this.i0.setLayerType(2, null);
        this.f0.setLayerType(2, null);
        la2 la2Var = this.r0;
        if (la2Var != null) {
            la2Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(xha xhaVar) {
        this.b0 = xhaVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        cb1 cb1Var = this.f0;
        if (z) {
            cb1Var.setVisibility(0);
        } else {
            cb1Var.setVisibility(8);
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
        cn.e0(this.l0, new zo0((byte) 25));
        int i = 0;
        while (true) {
            int childCount = this.h0.b.getChildCount();
            y54 y54Var = this.h0;
            if (i >= childCount) {
                y54Var.b.invalidate();
                return;
            }
            View childAt = y54Var.b.getChildAt(i);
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
        gia giaVar = this.S;
        if (giaVar != null) {
            giaVar.f.f0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(via viaVar) {
        this.L = viaVar;
    }

    public void setRecentReactions(List<pl9> list) {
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
        uha uhaVar = this.l0;
        if (uhaVar != null) {
            for (int i = 0; i < uhaVar.getChildCount(); i++) {
                if (uhaVar.getChildAt(i) instanceof gia) {
                    gia giaVar = (gia) uhaVar.getChildAt(i);
                    co coVar = giaVar.e;
                    if (coVar != null) {
                        giaVar.d(hashSet.contains(Long.valueOf(coVar.getDocumentId())), true);
                    } else {
                        giaVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            uhaVar.invalidate();
        }
    }

    public void setSelectedReaction(pl9 pl9Var) {
        this.N.clear();
        this.N.add(pl9Var);
        uha uhaVar = this.l0;
        if (uhaVar != null) {
            for (int i = 0; i < uhaVar.getChildCount(); i++) {
                if (uhaVar.getChildAt(i) instanceof gia) {
                    gia giaVar = (gia) uhaVar.getChildAt(i);
                    giaVar.d(this.N.contains(giaVar.x), true);
                }
            }
            uhaVar.invalidate();
        }
        kha khaVar = this.m0;
        if (khaVar != null) {
            for (int i2 = 0; i2 < khaVar.getChildCount(); i2++) {
                if (khaVar.getChildAt(i2) instanceof gia) {
                    gia giaVar2 = (gia) khaVar.getChildAt(i2);
                    giaVar2.d(this.N.contains(giaVar2.x), true);
                }
            }
            khaVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(pl9.b(str));
        }
        uha uhaVar = this.l0;
        if (uhaVar != null) {
            for (int i2 = 0; i2 < uhaVar.getChildCount(); i2++) {
                if (uhaVar.getChildAt(i2) instanceof gia) {
                    gia giaVar = (gia) uhaVar.getChildAt(i2);
                    giaVar.d(this.N.contains(giaVar.x), true);
                }
            }
            uhaVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        lha lhaVar = this.v0;
        View m = lhaVar.m(i);
        int K0 = lhaVar.K0();
        if ((m != null || Math.abs(i - K0) <= 72.0f) && xwa.c()) {
            d34 d34Var = new d34((byte) 4, this.l0.getContext(), this);
            d34Var.a = i;
            d34Var.p = i2;
            lhaVar.v0(d34Var);
            return;
        }
        int i3 = lhaVar.K0() < i ? 0 : 1;
        c97 c97Var = this.w0;
        c97Var.b = i3;
        c97Var.d(i, i2, false, false);
    }

    public final void u(String str, boolean z, boolean z2) {
        aha ahaVar = this.N1;
        if (ahaVar != null) {
            cn.r(ahaVar);
            this.N1 = null;
        }
        hb7 hb7Var = this.O1;
        if (hb7Var != null) {
            cn.r(hb7Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        hia hiaVar = this.u0;
        oha ohaVar = this.j0;
        byte b = 1;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (ohaVar != null) {
                ohaVar.d(true);
                ohaVar.c(false);
            }
            hiaVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (ohaVar != null) {
                ohaVar.f.b(2);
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
                hiaVar.E(false);
            } else if (!str.equals(this.E1)) {
                aha ahaVar2 = new aha(this, b);
                this.N1 = ahaVar2;
                cn.h3(ahaVar2, 120L);
            }
            this.E1 = str;
            String[] H0 = cn.H0();
            if (!Arrays.equals(H0, f2)) {
                i57.e0(this.c0).P(H0, false);
            }
            f2 = H0;
            hb7 hb7Var2 = new hb7(this, str, z, z4, H0, (byte) 4);
            this.O1 = hb7Var2;
            cn.h3(hb7Var2, z2 ? 425L : 0L);
            if (ohaVar != null) {
                ohaVar.f.b(2);
                ohaVar.c(z);
            }
        }
        B();
    }

    @Override // w6c
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = d7c.u0(d7c.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(mr2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            rn rnVar = this.a1;
            if (rnVar != null) {
                rnVar.setColorFilter(porterDuffColorFilter);
            }
            uha uhaVar = this.l0;
            if (uhaVar != null) {
                uhaVar.invalidate();
            }
            kha khaVar = this.m0;
            if (khaVar != null) {
                khaVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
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
        ofFloat.addUpdateListener(new zga(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(k93.f);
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
        uha uhaVar = this.l0;
        if (uhaVar != null) {
            for (int i = 0; i < uhaVar.getChildCount(); i++) {
                if (uhaVar.getChildAt(i) instanceof gia) {
                    gia giaVar = (gia) uhaVar.getChildAt(i);
                    co coVar = giaVar.e;
                    if (coVar == null || coVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = giaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            giaVar.e(z2, z);
                        }
                    } else {
                        giaVar.e(z2, z);
                    }
                }
            }
            uhaVar.invalidate();
        }
    }

    public final void x(pn pnVar, View view) {
        Integer num;
        this.r1 = (pnVar == null || (num = pnVar.J) == null) ? 0 : num.intValue();
        this.s1 = pnVar;
        this.u1 = view;
        if (this.M && pnVar != null) {
            pnVar.n = this;
        }
        invalidate();
    }

    public final void y(boolean z, boolean z2) {
        if (this.K1 == z) {
            return;
        }
        this.K1 = z;
        uha uhaVar = this.l0;
        byte b = 0;
        uhaVar.setVisibility(0);
        kha khaVar = this.m0;
        khaVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new dha(this, z, b));
        this.J1.addListener(new qha(this, z, b));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(k93.h);
        this.J1.start();
        k09.u(((View) uhaVar.getParent()).animate().translationY((this.K1 && z2) ? -cn.M(36.0f) : 0.0f).setUpdateListener(new zga(this, b2)), k93.f, 160L);
        if (this.K1 && z2) {
            khaVar.setPadding(cn.M(5.0f), cn.M(54.0f), cn.M(5.0f), cn.M(38.0f));
        } else {
            khaVar.setPadding(cn.M(5.0f), cn.M(54.0f), cn.M(5.0f), cn.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        uha uhaVar = this.l0;
        if (uhaVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < uhaVar.getChildCount(); i2++) {
                if (uhaVar.getChildAt(i2) instanceof gia) {
                    gia giaVar = (gia) uhaVar.getChildAt(i2);
                    co coVar = giaVar.e;
                    if (coVar == null || coVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = giaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            giaVar.f();
                        }
                    } else {
                        giaVar.f();
                    }
                    z = true;
                }
            }
            uhaVar.invalidate();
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
            wha whaVar = this.t0;
            if (whaVar != null) {
                whaVar.g(i);
            }
        }
    }

    public void k() {
    }

    public void o() {
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnRecentClearedListener(wia wiaVar) {
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
    }

    public void p(gia giaVar, pl9 pl9Var) {
    }

    public void setSelectedReactions(HashSet<pl9> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((pl9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((pl9) arrayList.get(i)).g));
            }
        }
    }

    public xia(e eVar, Context context, boolean z, Integer num, int i, boolean z2, z6c z6cVar, int i2) {
        this(eVar, context, z, num, i, z2, z6cVar, i2, d7c.u0(d7c.p6, z6cVar));
    }

    public xia(e eVar, Context context, boolean z, Integer num, int i, z6c z6cVar) {
        this(eVar, context, z, num, i, true, z6cVar, 16);
    }
}
