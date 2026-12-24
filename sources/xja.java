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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class xja extends FrameLayout implements f38, e8c {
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
    public cja K;
    public final ArrayList K0;
    public boolean K1;
    public vja L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public aia N1;
    public final HashSet O;
    public final ArrayList O0;
    public wb7 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public hja S;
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
    public ojb V1;
    public final ArrayList W;
    public hja W0;
    public final aia W1;
    public boolean X0;
    public final aia X1;
    public float Y0;
    public nja Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public rn a1;
    public ValueAnimator a2;
    public int b;
    public yia b0;
    public nia b1;
    public final rp b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final h8c d1;
    public Integer d2;
    public int e;
    public final sia e0;
    public float e1;
    public int f;
    public final eb1 f0;
    public float f1;
    public final a64[] g0;
    public final e g1;
    public int h;
    public a64 h0;
    public final byte h1;
    public final qia i0;
    public final wia i1;
    public final pia j0;
    public int j1;
    public final p89 k0;
    public boolean k1;
    public final via l0;
    public boolean l1;
    public final kia m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final wga o0;
    public PorterDuffColorFilter o1;
    public final yg0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final na2 r0;
    public int r1;
    public int s;
    public final View s0;
    public pn s1;
    public final xia t0;
    public Rect t1;
    public final ija u0;
    public View u1;
    public final lia v0;
    public float v1;
    public int w;
    public final r97 w0;
    public hja w1;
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
    public xja(e eVar, Context context, boolean z, Integer num, int i, boolean z2, h8c h8cVar, int i2, int i3) {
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
        this.c0 = hwc.w0;
        this.g0 = new a64[2];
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
        this.W1 = new aia(this, (byte) 3);
        this.X1 = new aia(this, (byte) 4);
        this.b2 = new rp((int[]) null);
        this.c2 = new Paint();
        this.d1 = h8cVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences f1 = pq7.f1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = f1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == l8c.u0(l8c.p6, h8cVar);
        paint.setColor(l8c.u0(l8c.c6, h8cVar));
        paint2.setColor(or2.p(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(qhf.b(num.intValue(), cn.M(26.0f), cn.M(292.0f)));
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
            n9c.x(this, mutate, l8c.A8, h8cVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, mgf.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / cn.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        eb1 eb1Var = new eb1((Object) this, context, (Object) h8cVar, (byte) 16);
        this.f0 = eb1Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        sia siaVar = new sia(this, context, z7, z7, h8cVar, num5);
        Integer num6 = num5;
        h8c h8cVar2 = h8cVar;
        this.e0 = siaVar;
        if (!z7) {
            siaVar.setOutlineProvider(new tia(this, num6));
            siaVar.setClipToOutline(true);
            if (z7) {
                siaVar.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            siaVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        }
        siaVar.addView(eb1Var, mgf.c(-1.0f, -1));
        addView(siaVar, mgf.d(-1, -1.0f, j38.D1, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            na2 na2Var = new na2(context, (byte) 24);
            this.r0 = na2Var;
            Drawable drawable = getResources().getDrawable(R.drawable.shadowed_bubble2_half);
            n9c.x(this, drawable, l8c.A8, h8cVar2, PorterDuff.Mode.MULTIPLY);
            na2Var.setBackground(drawable);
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
            addView(na2Var, mgf.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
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
            h8c h8cVar3 = h8cVar2;
            int i11 = i6;
            uia uiaVar = new uia(this, context, h8cVar3, z4, z5, i11, z8 ? new aha((Object) this, (Object) eVar, (byte) 1) : null, i7, i);
            x54 x54Var = uiaVar.y;
            if (x54Var != null) {
                x54Var.setOnLongClickListener(new av(this, (byte) 16));
            }
            uiaVar.a0 = false;
            if (i11 == 4) {
                uiaVar.setAnimatedEmojiCacheType(13);
            } else {
                uiaVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            uiaVar.R = num8 == null;
            uiaVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(uiaVar, mgf.c(36.0f, -1));
            }
            this.g0[i10] = uiaVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            h8cVar2 = h8cVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        h8c h8cVar4 = h8cVar2;
        int i12 = i6;
        int i13 = i5;
        a64[] a64VarArr = this.g0;
        this.h0 = a64VarArr[0];
        a64VarArr[1].setVisibility(8);
        qia qiaVar = new qia(context, num9, (byte) 1);
        this.i0 = qiaVar;
        n9c.h(l8c.X6, h8cVar4, qiaVar);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(qiaVar, mgf.d(-1, 1.0f / cn.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        cn.X3(qiaVar, true, f, true, false);
        via viaVar = new via(this, context, i12);
        this.l0 = viaVar;
        wia wiaVar = new wia();
        this.i1 = wiaVar;
        wiaVar.c = (short) 220;
        wiaVar.e = (short) 260;
        wiaVar.f = (short) 160;
        wiaVar.g = (short) 160;
        wiaVar.m = false;
        m93 m93Var = m93.h;
        wiaVar.i = m93Var;
        wiaVar.C = false;
        viaVar.setItemAnimator(wiaVar);
        float f5 = f;
        viaVar.setPadding(cn.M(5.0f), cn.M(2.0f), cn.M(5.0f), cn.M(38.0f));
        xia xiaVar = new xia(this);
        this.t0 = xiaVar;
        viaVar.setAdapter(xiaVar);
        lia liaVar = new lia(this, (byte) 1);
        this.v0 = liaVar;
        viaVar.setLayoutManager(liaVar);
        liaVar.O = new jia(this, (byte) 0);
        p89 p89Var = new p89(context, (byte) 5);
        this.k0 = p89Var;
        wga wgaVar = new wga(this, context);
        this.o0 = wgaVar;
        wgaVar.addView(viaVar, mgf.d(-1, -1.0f, j38.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        p89Var.addView(wgaVar, mgf.d(-1, -1.0f, j38.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        kia kiaVar = new kia(this, context);
        this.m0 = kiaVar;
        if (kiaVar.getItemAnimator() != null) {
            num2 = num9;
            kiaVar.getItemAnimator().n(180L);
            kiaVar.getItemAnimator().i = m93Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(xo6.M0(2131747778, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(xo6.M0(2131747779, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(xo6.M0(2131747740, null));
        } else if (i12 == i13) {
            textView.setText(xo6.M0(2131747780, null));
        } else {
            textView.setText(xo6.M0(2131747769, null));
        }
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, l8c.xf, h8cVar4);
        yg0 yg0Var = new yg0(context);
        this.p0 = yg0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(yg0Var, mgf.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        p89Var.addView(frameLayout, mgf.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        kiaVar.setPadding(cn.M(5.0f), cn.M(54.0f), cn.M(5.0f), cn.M(38.0f));
        ija ijaVar = new ija(this);
        this.u0 = ijaVar;
        kiaVar.setAdapter(ijaVar);
        lia liaVar2 = new lia(this, (byte) 0);
        kiaVar.setLayoutManager(liaVar2);
        liaVar2.O = new jia(this, (byte) 1);
        kiaVar.setVisibility(8);
        p89Var.addView(kiaVar, mgf.d(-1, -1.0f, j38.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(p89Var, mgf.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / cn.p) + 36.0f, 0.0f, 0.0f));
        r97 r97Var = new r97(viaVar, liaVar);
        this.w0 = r97Var;
        r97Var.i = new e34(this, (byte) 3);
        r97Var.h = new bia(this);
        oia oiaVar = new oia(this, i12, context, h8cVar4, num);
        viaVar.a1 = oiaVar;
        q45 q45Var = (q45) viaVar.O1.b;
        q45Var.t = true;
        q45Var.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        kiaVar.a1 = oiaVar;
        q45 q45Var2 = (q45) kiaVar.O1.b;
        q45Var2.t = true;
        q45Var2.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        aea aeaVar = new aea(this, i12, (byte) 1);
        viaVar.setOnItemClickListener(aeaVar);
        kiaVar.setOnItemClickListener(aeaVar);
        pia piaVar = new pia(this, context, z2);
        this.j0 = piaVar;
        piaVar.setTranslationY(-cn.M(52.0f));
        piaVar.setVisibility(4);
        p89Var.addView(piaVar, mgf.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        qia qiaVar2 = new qia(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(R.drawable.gradient_top);
        int i14 = l8c.A8;
        j9c K = n9c.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.k(qiaVar2, drawable2, K.a, -1, 2, K.d, h8cVar, mode);
        qiaVar2.setBackground(drawable2);
        qiaVar2.setAlpha(0.0f);
        this.e0.addView(qiaVar2, mgf.d(-1, 20.0f, 55, 0.0f, (f5 / cn.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(R.drawable.gradient_bottom);
        n9c.x(this, drawable3, i14, h8cVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, mgf.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, mgf.c(-1.0f, -1));
        int i15 = this.c0;
        x57.e0(i15);
        x57.e0(i15).E(5);
        if (i12 == i13) {
            pq7.v1(this.c0).F0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            x57.e0(i15).D();
        } else if (i12 == 9 || i12 == 10) {
            if (pq7.v1(i15).d4.getBoolean("resetemojipacks", true)) {
                x57.e0(i15).d1(5, false, false);
                pq7.v1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            x57.e0(i15).O(2, false);
            x57.e0(i15).b1();
            x57.e0(i15).o0(new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), false);
        } else if (i12 == 0 || i12 == 12) {
            x57.e0(i15).O(0, true);
            x57.e0(i15).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        } else if (i12 == 3) {
            x57.e0(i15).y();
        } else if (i12 == 4) {
            x57.e0(i15).Z0(false, true, false, 0);
            x57.e0(i15).E(0);
        }
        this.Z0.l0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            q13 q13Var = wz5.z().p;
            if (((CountDownLatch) q13Var.c) == null) {
                z3 = true;
                q13Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            cv5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, yg0 yg0Var) {
        List list;
        xz5 b;
        String str;
        if (yg0Var != null) {
            ArrayList arrayList = new ArrayList(x57.e0(i).w0[1]);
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
                        if (document2 != null && list.contains(fi7.W(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(x57.e0(i).u0(5));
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
                            if (document3 != null && list.contains(fi7.W(document3, null, null))) {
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
                q0c d = hw3.d(document.thumbs, l8c.g6, 0.2f, false);
                TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = xz5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && fi7.U2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = xz5.b(document);
                    str = "36_36";
                }
                yg0Var.setLayerNum(7);
                yg0Var.setRoundRadius(cn.M(4.0f));
                yg0Var.k(b, str, xz5.c(y, document), "36_36", d, document);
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
        String c = u24.c(str);
        int i = 0;
        while (true) {
            if (i >= tL_messages_stickerSet.packs.size()) {
                j = 0;
                break;
            }
            if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(u24.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
        x57.e0(i);
        zArr[i] = true;
        x57.e0(i).E(5);
        x57.e0(i).O(0, true);
        x57.e0(i).D();
        x57.e0(i).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        x57.e0(i).S();
        x57.e0(i).y();
        imb.I3.c(i, 1, new tm3(i, (byte) 1));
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
        via viaVar;
        int i12;
        int i13;
        ArrayList arrayList7;
        HashSet hashSet2;
        SparseIntArray sparseIntArray3;
        x57 x57Var;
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
        x57 e0 = x57.e0(i20);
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
        x57 x57Var2 = e0;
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
                tL_emojiList = x57.e0(i20).R1;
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
                    ArrayList arrayList24 = x57.e0(i20).n;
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
                    String str = hwc.h(i20).i0;
                    if (str != null) {
                        TLRPC.TL_messages_stickerSet r0 = x57.e0(i20).r0(str);
                        tL_messages_stickerSet = r0 == null ? x57.e0(i20).p0(str) : r0;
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
                arrayList20.addAll(x57.e0(i20).j0[0]);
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
                TLRPC.TL_emojiList tL_emojiList3 = this.V ? x57.e0(i20).P1 : x57.e0(i20).Q1;
                if (tL_emojiList3 != null && (arrayList12 = tL_emojiList3.document_id) != null && !arrayList12.isEmpty()) {
                    d84 d84Var = new d84();
                    d84Var.f = true;
                    d84Var.g = false;
                    d84Var.h = true;
                    d84Var.e = true;
                    d84Var.b = new TLRPC.TL_stickerSet();
                    d84Var.a = tL_emojiList3.document_id.get(0);
                    arrayList19.size();
                    arrayList19.add(d84Var);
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
            if ((i21 != 9 || i21 == 10) && (tL_emojiList2 = x57.e0(i20).S1) != null) {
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
                        if (((pm9) arrayList26.get(i33)).e) {
                            arrayList11.add((pm9) arrayList26.remove(i33));
                            i33--;
                        }
                        i33++;
                    }
                    if (i21 != 8 || i21 == 11 || i21 == 13) {
                        arrayList17.addAll(arrayList26);
                    } else {
                        for (int i34 = 0; i34 < 16; i34++) {
                            if (!arrayList26.isEmpty()) {
                                arrayList17.add((pm9) arrayList26.remove(0));
                            }
                        }
                    }
                    i16 = 0;
                    while (i16 < arrayList17.size()) {
                        arrayList14.add(Long.valueOf((((pm9) arrayList17.get(i16)).hashCode() * 13) - 5632));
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
                                if (((pm9) arrayList26.get(i18)).g != 0) {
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
                            } else if (hwc.h(i20).p()) {
                                int i36 = this.y0;
                                this.y0 = i36 + 1;
                                this.h = i36;
                                arrayList14.add(5L);
                            }
                        }
                        this.b = this.y0;
                        arrayList18.addAll(arrayList26);
                        for (i19 = 0; i19 < arrayList18.size(); i19++) {
                            arrayList14.add(Long.valueOf((((pm9) arrayList18.get(i19)).h * 13) + (z7 ? 4235 : -3142)));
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
                            arrayList14.add(Long.valueOf(((pm9) arrayList11.get(i17)).c * 19));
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
                    x57 e02 = x57.e0(i20);
                    Long[] lArr = e02.J0;
                    ArrayList[] arrayListArr = e02.I0;
                    if (!e02.K0[0]) {
                        e02.O(0, true);
                    } else if (arrayListArr[0] == null || (lArr[0] != null && (System.currentTimeMillis() / 1000) - lArr[0].longValue() > 1800)) {
                        e02.O(0, false);
                    }
                    ArrayList arrayList27 = arrayListArr[0];
                    TLRPC.TL_messages_stickerSet o0 = x57.e0(i20).o0((i21 == 0 || i21 == 12) ? new TLRPC.TL_inputStickerSetEmojiDefaultStatuses() : new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), true);
                    if (o0 != null) {
                        if (i != 0) {
                            this.y0++;
                            arrayList14.add(2L);
                        }
                        if (i21 == 0 || i21 == 12) {
                            S = x57.e0(i20).S();
                        } else {
                            x57 e03 = x57.e0(i20);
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
                                Long h = uwc.h((TLRPC.EmojiStatus) obj);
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
                                Long h3 = uwc.h((TLRPC.EmojiStatus) obj2);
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
                            cja cjaVar = this.K;
                            if (cjaVar != null) {
                                TextView textView = cjaVar.a;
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
                pgb D = ygb.v(i20, false).D(getDialogId(), true);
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
                String[][] strArr = n44.e;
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
                                        z6 = fi7.N4(tL_messages_stickerSet2.documents.get(0));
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
                            d84 d84Var2 = new d84();
                            d84Var2.f = true;
                            d84Var2.g = false;
                            d84Var2.h = true;
                            if (i21 == 4) {
                                d84Var2.e = false;
                            } else {
                                d84Var2.e = !fi7.g4(tL_messages_stickerSet2);
                            }
                            d84Var2.b = tL_messages_stickerSet2.set;
                            d84Var2.c = h(tL_messages_stickerSet2.documents, hashSet);
                            arrayList19.size();
                            arrayList19.add(d84Var2);
                            this.y0 = d84Var2.c.size() + this.y0;
                            for (int i48 = 0; i48 < d84Var2.c.size(); i48++) {
                                arrayList14.add(Long.valueOf((((TLRPC.Document) d84Var2.c.get(i48)).id * 13) + 3212));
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
                                if (((d84) arrayList19.get(i50)).b.id == stickerSet4.id) {
                                    arrayList10 = arrayList19;
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    sparseIntArray4 = sparseIntArray14;
                                    x57Var = x57Var2;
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
                                    x57Var = x57Var2;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    sparseIntArray3 = sparseIntArray11;
                                    i14 = 10;
                                    TLRPC.TL_messages_stickerSet n0 = x57Var.n0(x57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    if (n0 != null) {
                                        arrayList9 = n0.documents;
                                        z5 = fi7.g4(n0);
                                        tL_inputStickerSetID = null;
                                        if (arrayList9 != null || (((i21 == 5 || i21 == 7) && (arrayList9.isEmpty() || !fi7.N4(arrayList9.get(0)))) || ((i21 == i14 || i21 == 9) && !stickerSet.channel_emoji_status))) {
                                            arrayList10 = arrayList8;
                                        } else {
                                            sparseIntArray15.put(this.y0, arrayList8.size());
                                            sparseIntArray4.put(arrayList8.size(), this.y0);
                                            this.y0++;
                                            arrayList14.add(Long.valueOf((stickerSet.id * 13) + 9211));
                                            d84 d84Var3 = new d84();
                                            d84Var3.d = tL_inputStickerSetID;
                                            d84Var3.f = arrayList31.contains(Long.valueOf(stickerSet.id));
                                            d84Var3.g = true;
                                            if (i21 == 4) {
                                                d84Var3.e = false;
                                            } else {
                                                d84Var3.e = !z5;
                                            }
                                            d84Var3.b = stickerSet;
                                            d84Var3.c = h(arrayList9, hashSet2);
                                            arrayList8.size();
                                            d84Var3.h = this.E0.contains(Long.valueOf(d84Var3.b.id));
                                            if (d84Var3.c.size() <= 24 || d84Var3.h) {
                                                sparseIntArray5 = sparseIntArray3;
                                                this.y0 = d84Var3.c.size() + this.y0;
                                                for (int i52 = 0; i52 < d84Var3.c.size(); i52++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) d84Var3.c.get(i52)).id * 13) + 3212));
                                                }
                                            } else {
                                                this.y0 += 24;
                                                for (int i53 = 0; i53 < 23; i53++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) d84Var3.c.get(i53)).id * 13) + 3212));
                                                }
                                                arrayList14.add(Long.valueOf(((d84Var3.c.size() - 23) * 169) + ((stickerSet.id * 13) - 5531)));
                                                sparseIntArray5 = sparseIntArray3;
                                                sparseIntArray5.put(this.y0 - 1, arrayList8.size());
                                            }
                                            if (d84Var3.f || i21 == 4 || i21 == 5 || i21 == 7 || i21 == 6) {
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
                                            arrayList10.add(d84Var3);
                                        }
                                    } else {
                                        tL_inputStickerSetID = x57.c0(stickerSetCovered.set);
                                        arrayList9 = new ArrayList<>();
                                        z5 = true;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    }
                                } else {
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    x57Var = x57Var2;
                                    i14 = 10;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        ArrayList<TLRPC.Document> arrayList35 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                        z5 = fi7.f4(stickerSetCovered);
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
                        x57Var2 = x57Var;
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
            viaVar = this.l0;
            if (z9) {
                viaVar.setItemAnimator(null);
            } else {
                viaVar.setItemAnimator(this.i1);
            }
            xia xiaVar = this.t0;
            if (z3) {
                i12 = 0;
                xiaVar.f();
            } else {
                i12 = 0;
                v28.a(new z82(this, arrayList15, (byte) 6), false).c(xiaVar);
            }
            if (viaVar.N1) {
                viaVar.B0(i12);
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
        tL_emojiList = x57.e0(i20).R1;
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
        pgb D2 = ygb.v(i20, false).D(getDialogId(), true);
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
        viaVar = this.l0;
        if (z9) {
        }
        xia xiaVar2 = this.t0;
        if (z3) {
        }
        if (viaVar.N1) {
        }
    }

    public final void B() {
        pia piaVar = this.j0;
        if (piaVar == null) {
            return;
        }
        if (this.D1) {
            piaVar.clearAnimation();
            piaVar.setVisibility(0);
            piaVar.animate().translationY(0.0f).start();
            return;
        }
        via viaVar = this.l0;
        if (viaVar.getChildCount() <= 0) {
            piaVar.setTranslationY(-cn.M(52.0f));
            return;
        }
        View childAt = viaVar.getChildAt(0);
        if (RecyclerView.U(childAt) != this.a || !"searchbox".equals(childAt.getTag())) {
            piaVar.setTranslationY(-cn.M(52.0f));
        } else {
            piaVar.setVisibility(0);
            piaVar.setTranslationY(childAt.getY());
        }
    }

    public final void D(float f) {
        View view = this.q0;
        if (view != null) {
            float interpolation = m93.g.getInterpolation(qhf.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            view.setScaleY(interpolation * (l() ? -1 : 1));
        }
        na2 na2Var = this.r0;
        if (na2Var != null) {
            float a = qhf.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            na2Var.setAlpha(a);
            na2Var.setScaleX(a);
            na2Var.setScaleY(a * (l() ? -1 : 1));
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = qhf.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = qhf.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = qhf.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = qhf.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        m93 m93Var = m93.h;
        float interpolation2 = m93Var.getInterpolation(a2);
        float interpolation3 = m93Var.getInterpolation(a3);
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
        sia siaVar = this.e0;
        siaVar.setTranslationY(cn.M(-5.0f) * f5);
        if (na2Var != null) {
            na2Var.setTranslationY(cn.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        siaVar.invalidateOutline();
        if (na2Var != null) {
            na2Var.setAlpha(a5);
        }
        qia qiaVar = this.i0;
        qiaVar.setAlpha(a5);
        qiaVar.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = qiaVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(siaVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(siaVar.getHeight(), 2.0d) + Math.pow(siaVar.getWidth() - pivotX, 2.0d)));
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
            via viaVar = this.l0;
            if (i >= viaVar.getChildCount()) {
                this.o0.invalidate();
                viaVar.invalidate();
                return;
            }
            View childAt2 = viaVar.getChildAt(i);
            if (childAt2 instanceof hja) {
                hja hjaVar = (hja) childAt2;
                float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                if (l()) {
                    height2 = getMeasuredHeight() - height2;
                }
                float s2 = cn.s(a4, (float) Math.sqrt(y50.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                if (Float.isNaN(s2)) {
                    s2 = 0.0f;
                }
                hjaVar.setAnimatedScale(s2);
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

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.z0;
        aia aiaVar = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                cn.r(aiaVar);
                cn.g3(aiaVar);
                return;
            }
            return;
        }
        if (i == j38.C0) {
            cn.r(aiaVar);
            cn.g3(aiaVar);
            return;
        }
        if (i == j38.E1) {
            cn.r(aiaVar);
            cn.g3(aiaVar);
            return;
        }
        if (i == j38.D0) {
            cn.r(aiaVar);
            cn.g3(aiaVar);
            return;
        }
        if (i != j38.r4) {
            if (i == j38.M3 && ((Long) objArr[0]).longValue() == hwc.h(this.c0).e()) {
                cn.r(aiaVar);
                cn.g3(aiaVar);
                return;
            }
            return;
        }
        ap0 ap0Var = new ap0((byte) 12);
        via viaVar = this.l0;
        cn.e0(viaVar, ap0Var);
        if (viaVar != null) {
            viaVar.invalidate();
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
        hja hjaVar = this.w1;
        if (hjaVar == null || this.x1 == null || hjaVar.H == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, -getTranslationY());
        this.w1.H.setAlpha((int) (this.v1 * 255.0f));
        this.w1.H.setBounds(this.x1);
        this.w1.H.setColorFilter(new PorterDuffColorFilter(or2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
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
            j19.t(this.s0.animate(), canScrollVertically ? 1.0f : 0.0f, 200L);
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
                d84 d84Var = (d84) arrayList.get(i6);
                if (d84Var.h) {
                    return;
                }
                boolean z3 = i6 + 1 == arrayList.size();
                i4 = this.B0.get(i6);
                this.E0.add(Long.valueOf(d84Var.b.id));
                boolean z4 = d84Var.h;
                ArrayList arrayList2 = d84Var.c;
                i2 = 24;
                i3 = z4 ? arrayList2.size() : Math.min(24, arrayList2.size());
                num = d84Var.c.size() > 24 ? Integer.valueOf(i4 + 1 + i3) : null;
                d84Var.h = true;
                i5 = d84Var.c.size();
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
                    post(new z74(this, num2.intValue() > i2 / 2 ? 1.5f : 3.5f, num.intValue(), b));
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

    public ojb getCollectionParticles() {
        ojb ojbVar = this.V1;
        if (ojbVar != null) {
            return ojbVar;
        }
        ojb ojbVar2 = new ojb(1, 8);
        this.V1 = ojbVar2;
        return ojbVar2;
    }

    public long getDialogId() {
        return hwc.h(this.c0).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void j() {
        int i = this.d0;
        if (i != 2) {
            String k = y50.k(new StringBuilder("emoji"), (i == 0 || i == 12 || i == 9 || i == 10) ? "status" : "reaction", "usehint");
            int i2 = pq7.f1().getInt(k, 0);
            if (i2 <= 3) {
                pq7.f1().edit().putInt(k, i2 + 1).apply();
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
            if (!(view instanceof hja)) {
                n(view, Long.valueOf(coVar.documentId), document, null, null);
                return;
            }
            final hja hjaVar = (hja) view;
            if (hjaVar.s == null && (i == 0 || i == 12 || i == 9 || i == 10)) {
                x57.e0(i2).G1(tL_emojiStatus);
            }
            if (i != 0 && i != 12 && i != 9 && i != 10 && i != 2) {
                n(view, Long.valueOf(coVar.documentId), document, hjaVar.s, null);
                return;
            }
            TLRPC.Document document2 = document;
            if (!E(hjaVar.s)) {
                n(view, Long.valueOf(coVar.documentId), document2, hjaVar.s, null);
                return;
            }
            final tz7 tz7Var = new tz7((Object) this, (Object) view, (Object) coVar, (Object) document2, (Object) hjaVar, (byte) 20);
            if (this.z1 != null || this.s1 == null) {
                tz7Var.run();
                return;
            }
            hjaVar.b = true;
            final Rect rect = new Rect();
            sia siaVar = this.e0;
            int left = siaVar.getLeft();
            via viaVar = this.l0;
            rect.set(hjaVar.getLeft() + viaVar.getLeft() + left, hjaVar.getTop() + viaVar.getTop() + siaVar.getTop(), hjaVar.getRight() + viaVar.getLeft() + siaVar.getLeft(), hjaVar.getBottom() + viaVar.getTop() + siaVar.getTop());
            Drawable drawable = hjaVar.H;
            final rn m = drawable instanceof rn ? rn.m(i2, ((rn) drawable).h(), null, 7) : null;
            this.w1 = hjaVar;
            Rect rect2 = new Rect();
            this.x1 = rect2;
            rect2.set(rect);
            final boolean[] zArr = new boolean[1];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.z1 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cia
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    pn pnVar;
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float f = ds1.f(floatValue, floatValue, floatValue, 1.0f);
                    xja xjaVar = xja.this;
                    xjaVar.q1 = f;
                    xjaVar.v1 = 1.0f - ((float) Math.pow(floatValue, 10.0d));
                    cn.a2(rect, xjaVar.t1, floatValue, xjaVar.x1);
                    float scaleX = hjaVar.getScaleX() * Math.max(1.0f, xjaVar.y1.getInterpolation(qhf.a((3.0f * floatValue) - 2.0f, 0.0f, 1.0f)));
                    xjaVar.x1.set((int) xyb.x(xjaVar.x1.width(), 2.0f, scaleX, r0.centerX()), (int) xyb.x(xjaVar.x1.height(), 2.0f, scaleX, xjaVar.x1.centerY()), (int) y50.B(xjaVar.x1.width(), 2.0f, scaleX, xjaVar.x1.centerX()), (int) y50.B(xjaVar.x1.height(), 2.0f, scaleX, xjaVar.x1.centerY()));
                    xjaVar.invalidate();
                    if (floatValue > 0.85f) {
                        boolean[] zArr2 = zArr;
                        if (zArr2[0]) {
                            return;
                        }
                        zArr2[0] = true;
                        tz7Var.run();
                        if (m == null || (pnVar = xjaVar.s1) == null) {
                            return;
                        }
                        pnVar.f();
                    }
                }
            });
            this.z1.addListener(new k8(this, zArr, tz7Var, (byte) 11));
            this.z1.setInterpolator(m93.h);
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
        j38.f(i).b(this, j38.C0);
        j38.f(i).b(this, j38.z0);
        j38.f(i).b(this, j38.E1);
        j38.f(i).b(this, j38.D0);
        j38.e().b(this, j38.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            j38.f(i).b(this, j38.M3);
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
        j38.f(i).n(this, j38.C0);
        j38.f(i).n(this, j38.z0);
        j38.f(i).n(this, j38.E1);
        j38.f(i).n(this, j38.D0);
        j38.e().n(this, j38.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            j38.f(i).n(this, j38.M3);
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
    public final void q(nja njaVar) {
        Integer num = this.d2;
        if (num != null) {
        }
        this.Y1 = njaVar;
        boolean z = this.U0;
        via viaVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < viaVar.getChildCount(); i++) {
                View childAt = viaVar.getChildAt(i);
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
        ofFloat.addUpdateListener(new zha(this, null == true ? 1 : 0));
        this.Z1.addListener(new j59((Object) this, (byte) 18));
        aia aiaVar = new aia(this, null == true ? 1 : 0);
        cv5.f = true;
        cv5.e = true;
        cv5.g = false;
        if (cv5.d) {
            cv5.d = false;
        }
        cv5.c = aiaVar;
        j38.e().k(j38.l1, 512);
        this.b2.d();
        this.Z1.setDuration(800L);
        viaVar.setLayerType(2, null);
        this.j0.setLayerType(2, null);
        this.i0.setLayerType(2, null);
        this.f0.setLayerType(2, null);
        na2 na2Var = this.r0;
        if (na2Var != null) {
            na2Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(yia yiaVar) {
        this.b0 = yiaVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        eb1 eb1Var = this.f0;
        if (z) {
            eb1Var.setVisibility(0);
        } else {
            eb1Var.setVisibility(8);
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
        cn.e0(this.l0, new ap0((byte) 25));
        int i = 0;
        while (true) {
            int childCount = this.h0.b.getChildCount();
            a64 a64Var = this.h0;
            if (i >= childCount) {
                a64Var.b.invalidate();
                return;
            }
            View childAt = a64Var.b.getChildAt(i);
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
        hja hjaVar = this.S;
        if (hjaVar != null) {
            hjaVar.f.f0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(vja vjaVar) {
        this.L = vjaVar;
    }

    public void setRecentReactions(List<pm9> list) {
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
        via viaVar = this.l0;
        if (viaVar != null) {
            for (int i = 0; i < viaVar.getChildCount(); i++) {
                if (viaVar.getChildAt(i) instanceof hja) {
                    hja hjaVar = (hja) viaVar.getChildAt(i);
                    co coVar = hjaVar.e;
                    if (coVar != null) {
                        hjaVar.d(hashSet.contains(Long.valueOf(coVar.getDocumentId())), true);
                    } else {
                        hjaVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            viaVar.invalidate();
        }
    }

    public void setSelectedReaction(pm9 pm9Var) {
        this.N.clear();
        this.N.add(pm9Var);
        via viaVar = this.l0;
        if (viaVar != null) {
            for (int i = 0; i < viaVar.getChildCount(); i++) {
                if (viaVar.getChildAt(i) instanceof hja) {
                    hja hjaVar = (hja) viaVar.getChildAt(i);
                    hjaVar.d(this.N.contains(hjaVar.x), true);
                }
            }
            viaVar.invalidate();
        }
        kia kiaVar = this.m0;
        if (kiaVar != null) {
            for (int i2 = 0; i2 < kiaVar.getChildCount(); i2++) {
                if (kiaVar.getChildAt(i2) instanceof hja) {
                    hja hjaVar2 = (hja) kiaVar.getChildAt(i2);
                    hjaVar2.d(this.N.contains(hjaVar2.x), true);
                }
            }
            kiaVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(pm9.b(str));
        }
        via viaVar = this.l0;
        if (viaVar != null) {
            for (int i2 = 0; i2 < viaVar.getChildCount(); i2++) {
                if (viaVar.getChildAt(i2) instanceof hja) {
                    hja hjaVar = (hja) viaVar.getChildAt(i2);
                    hjaVar.d(this.N.contains(hjaVar.x), true);
                }
            }
            viaVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        lia liaVar = this.v0;
        View m = liaVar.m(i);
        int K0 = liaVar.K0();
        if ((m != null || Math.abs(i - K0) <= 72.0f) && yxa.c()) {
            f34 f34Var = new f34((byte) 4, this.l0.getContext(), this);
            f34Var.a = i;
            f34Var.p = i2;
            liaVar.v0(f34Var);
            return;
        }
        int i3 = liaVar.K0() < i ? 0 : 1;
        r97 r97Var = this.w0;
        r97Var.b = i3;
        r97Var.d(i, i2, false, false);
    }

    public final void u(String str, boolean z, boolean z2) {
        aia aiaVar = this.N1;
        if (aiaVar != null) {
            cn.r(aiaVar);
            this.N1 = null;
        }
        wb7 wb7Var = this.O1;
        if (wb7Var != null) {
            cn.r(wb7Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        ija ijaVar = this.u0;
        pia piaVar = this.j0;
        byte b = 1;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (piaVar != null) {
                piaVar.d(true);
                piaVar.c(false);
            }
            ijaVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (piaVar != null) {
                piaVar.f.b(2);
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
                ijaVar.E(false);
            } else if (!str.equals(this.E1)) {
                aia aiaVar2 = new aia(this, b);
                this.N1 = aiaVar2;
                cn.h3(aiaVar2, 120L);
            }
            this.E1 = str;
            String[] H0 = cn.H0();
            if (!Arrays.equals(H0, f2)) {
                x57.e0(this.c0).P(H0, false);
            }
            f2 = H0;
            wb7 wb7Var2 = new wb7(this, str, z, z4, H0, (byte) 4);
            this.O1 = wb7Var2;
            cn.h3(wb7Var2, z2 ? 425L : 0L);
            if (piaVar != null) {
                piaVar.f.b(2);
                piaVar.c(z);
            }
        }
        B();
    }

    @Override // e8c
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = l8c.u0(l8c.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(or2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            rn rnVar = this.a1;
            if (rnVar != null) {
                rnVar.setColorFilter(porterDuffColorFilter);
            }
            via viaVar = this.l0;
            if (viaVar != null) {
                viaVar.invalidate();
            }
            kia kiaVar = this.m0;
            if (kiaVar != null) {
                kiaVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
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
        ofFloat.addUpdateListener(new zha(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(m93.f);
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
        via viaVar = this.l0;
        if (viaVar != null) {
            for (int i = 0; i < viaVar.getChildCount(); i++) {
                if (viaVar.getChildAt(i) instanceof hja) {
                    hja hjaVar = (hja) viaVar.getChildAt(i);
                    co coVar = hjaVar.e;
                    if (coVar == null || coVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = hjaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            hjaVar.e(z2, z);
                        }
                    } else {
                        hjaVar.e(z2, z);
                    }
                }
            }
            viaVar.invalidate();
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
        via viaVar = this.l0;
        byte b = 0;
        viaVar.setVisibility(0);
        kia kiaVar = this.m0;
        kiaVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new dia(this, z, b));
        this.J1.addListener(new ria(this, z, b));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(m93.h);
        this.J1.start();
        j19.u(((View) viaVar.getParent()).animate().translationY((this.K1 && z2) ? -cn.M(36.0f) : 0.0f).setUpdateListener(new zha(this, b2)), m93.f, 160L);
        if (this.K1 && z2) {
            kiaVar.setPadding(cn.M(5.0f), cn.M(54.0f), cn.M(5.0f), cn.M(38.0f));
        } else {
            kiaVar.setPadding(cn.M(5.0f), cn.M(54.0f), cn.M(5.0f), cn.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        via viaVar = this.l0;
        if (viaVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < viaVar.getChildCount(); i2++) {
                if (viaVar.getChildAt(i2) instanceof hja) {
                    hja hjaVar = (hja) viaVar.getChildAt(i2);
                    co coVar = hjaVar.e;
                    if (coVar == null || coVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = hjaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            hjaVar.f();
                        }
                    } else {
                        hjaVar.f();
                    }
                    z = true;
                }
            }
            viaVar.invalidate();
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
            xia xiaVar = this.t0;
            if (xiaVar != null) {
                xiaVar.g(i);
            }
        }
    }

    public void k() {
    }

    public void o() {
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnRecentClearedListener(wja wjaVar) {
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
    }

    public void p(hja hjaVar, pm9 pm9Var) {
    }

    public void setSelectedReactions(HashSet<pm9> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((pm9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((pm9) arrayList.get(i)).g));
            }
        }
    }

    public xja(e eVar, Context context, boolean z, Integer num, int i, boolean z2, h8c h8cVar, int i2) {
        this(eVar, context, z, num, i, z2, h8cVar, i2, l8c.u0(l8c.p6, h8cVar));
    }

    public xja(e eVar, Context context, boolean z, Integer num, int i, h8c h8cVar) {
        this(eVar, context, z, num, i, true, h8cVar, 16);
    }
}
