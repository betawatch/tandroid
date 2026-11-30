// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y3b extends nx0 implements hq7 {
    public final vb6 A1;
    public final qb6 B1;
    public final View C1;
    public final yg2 D1;
    public final t94 E1;
    public final a77 F1;
    public final ArrayList G1;
    public final ie0 H1;
    public int I1;
    public h88 J1;
    public int K1;
    public fb6 L1;
    public final gn2[] M1;
    public boolean N1;
    public boolean O1;
    public cv1 P1;
    public View Q1;
    public ValueAnimator R1;
    public final trb l1;
    public final int m1;
    public final boolean n1;
    public final boolean o1;
    public final LinearLayout p1;
    public final FrameLayout q1;
    public final LinearLayout r1;
    public final n3b s1;
    public final FrameLayout t1;
    public final FrameLayout u1;
    public final de0 v1;
    public final d51 w1;
    public final x3b x1;
    public long y1;
    public long z1;

    /* JADX WARN: Removed duplicated region for block: B:102:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0635 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0667 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x04a7  */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, trb] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y3b(Context context, final int i, final long j, cv1 cv1Var, a77 a77Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final trb trbVar) {
        super(1, trbVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        x3b x3bVar;
        LinearLayout i2;
        ?? r14;
        long j3;
        Context context2;
        v86 v86Var;
        int i3;
        this.M1 = new gn2[1];
        this.O1 = false;
        this.l1 = trbVar;
        this.m1 = i;
        this.F1 = a77Var;
        this.G1 = arrayList;
        this.n1 = z2;
        this.o1 = z;
        ie0 ie0Var = new ie0(i, trbVar, context);
        this.H1 = ie0Var;
        ie0Var.setScaleX(0.6f);
        ie0Var.setScaleY(0.6f);
        ie0Var.setAlpha(0.0f);
        this.c.addView(ie0Var, rwe.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        c3f.a(ie0Var);
        ie0Var.setOnClickListener(new ky(context, trbVar, (byte) 3));
        long e = wec.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = ig3.n(messageReactor3.peer_id);
                if (messageReactor3.anonymous && messageReactor3.my) {
                    n = e;
                }
                if (messageReactor3.my || n == e) {
                    messageReactor2 = messageReactor3;
                }
            }
            messageReactor = messageReactor2;
        } else {
            messageReactor = null;
        }
        boolean z3 = (arrayList == null || arrayList.isEmpty()) ? false : true;
        if (z2) {
            if (arrayList != null) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList.size()) {
                        break;
                    }
                    if (((TLRPC.MessageReactor) arrayList.get(i5)).my) {
                        break;
                    }
                    i5++;
                }
            }
            x = j2;
            this.y1 = x;
        } else {
            x = e1b.v(i, false).x(a77Var);
            this.y1 = x;
        }
        this.z1 = x == 2666000 ? e : x;
        K(xrb.v0(xrb.h5, trbVar));
        this.I1 = this.H0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.p1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.q1 = frameLayout;
        linearLayout2.addView(frameLayout, rwe.o(-1, -2));
        this.s1 = new n3b(this, context, trbVar, z2, i);
        int i6 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = ef7.s1(i).l4.H2.f();
        ArrayList arrayList2 = new ArrayList();
        boolean z4 = z3;
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                break;
            }
            int i8 = iArr2[i7];
            int[] iArr3 = iArr2;
            if (i8 > f) {
                arrayList2.add(Integer.valueOf((int) f));
                break;
            }
            arrayList2.add(Integer.valueOf(i8));
            if (iArr3[i7] == f) {
                break;
            }
            i7++;
            iArr2 = iArr3;
            i6 = 9;
        }
        int[] iArr4 = new int[arrayList2.size()];
        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
            iArr4[i9] = ((Integer) arrayList2.get(i9)).intValue();
        }
        n3b n3bVar = this.s1;
        n3bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                n3bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.r1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.q1.addView(linearLayout3, rwe.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.t1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.u1 = frameLayout3;
            int M = hl.M(14.0f);
            int i10 = xrb.i5;
            ShapeDrawable b0 = xrb.b0(M, xrb.v0(i10, trbVar));
            rsb M2 = vsb.M(i10);
            frameLayout3.setBackground(b0);
            vsb.j(frameLayout3, b0, M2, null, trbVar);
            de0 de0Var = new de0(context);
            this.v1 = de0Var;
            de0Var.setRoundRadius(hl.M(14.0f));
            de0Var.getImageReceiver().B0 = true;
            I0();
            frameLayout3.addView(de0Var, rwe.e(28, 28, lq7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i11 = xrb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            vsb.s(imageView, i11, trbVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, rwe.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, rwe.e(52, 28, 17));
            frameLayout2.setPadding(hl.M(8.0f), hl.M(4.0f), hl.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, rwe.q(-2, -1, 0.0f, lq7.z1, 6, 4, 6, 0));
            c3f.a(frameLayout2);
            kt0.g(i).o();
            q49 q49Var = new q49(context, (byte) 3);
            int i12 = xrb.G6;
            vsb.X(q49Var, i12, trbVar);
            q49Var.setTextSize(1, 20.0f);
            q49Var.setGravity(17);
            q49Var.setText(xd6.M0(2131744687, null));
            q49Var.setTypeface(hl.o());
            q49Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(q49Var, rwe.q(-1, -2, 1.0f, lq7.D1, 2, 0, 2, 0));
            final byte b = 0;
            H0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            vsb.s(imageView2, xrb.W5, trbVar, mode);
            c3f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: k3b
                public final /* synthetic */ y3b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    y3b y3bVar = this.b;
                    switch (b2) {
                        case 0:
                            y3bVar.dismiss();
                            break;
                        default:
                            yg2 yg2Var = y3bVar.D1;
                            yg2Var.a(!yg2Var.a.q, true);
                            y3bVar.y1 = yg2Var.a.q ? y3bVar.z1 : 2666000L;
                            y3bVar.I0();
                            x3b x3bVar2 = y3bVar.x1;
                            if (x3bVar2 != null) {
                                x3bVar2.setMyPrivacy(y3bVar.y1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, rwe.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.q1.addView(linearLayout, rwe.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            vsb.X(textView, i12, trbVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = xd6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = xd6.a0(null, null, 2131744692, M0 == null ? "" : M0.title);
            }
            textView.setText(bw3.m(hl.T2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, rwe.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.x1 = null;
                this.C1 = null;
                x3bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new zoa(context, trbVar), rwe.t(-1, 30, 55, 0, 20, 0, 0));
                }
                x3bVar = new x3b(this, context, z2);
                this.x1 = x3bVar;
                x3bVar.setOnSenderClickListener(new ngc() { // from class: l3b
                    @Override // ngc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        y3b y3bVar = y3b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == wec.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new o3b(y3bVar, bundle, z5));
                            y3bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new p3b(y3bVar, bundle2, z5));
                        }
                        y3bVar.dismiss();
                    }
                });
                this.p1.addView(x3bVar, rwe.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, lq7.u1));
                View view = new View(context);
                this.C1 = view;
                vsb.h(xrb.d7, trbVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.p1.addView(view, rwe.n(1.0f / hl.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i13 = xrb.j5;
                TextView b2 = r4f.b(context, 20.0f, i13, true, trbVar);
                b2.setGravity(17);
                b2.setText(xd6.M0(z ? 2131748537 : 2131748539, str));
                this.p1.addView(b2, rwe.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = r4f.b(context, 14.0f, i13, false, trbVar);
                b3.setGravity(17);
                jl9.q(null, null, z ? 2131748538 : z4 ? 2131748540 : 2131748541, new Object[]{ig3.k(wec.t0, j)}, b3);
                this.p1.addView(b3, rwe.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                vb6 vb6Var = new vb6();
                this.A1 = vb6Var;
                vb6Var.c = this.y1;
                vb6Var.g = 50L;
                vb6Var.e = true;
                qb6 qb6Var = new qb6(i, context, true);
                this.B1 = qb6Var;
                qb6Var.set(vb6Var);
                this.p1.addView(qb6Var, rwe.t(-2, -2, 17, 32, 0, 32, 20));
            }
            yg2 yg2Var = new yg2(21, trbVar, context);
            this.D1 = yg2Var;
            yg2Var.b(xrb.h7, xrb.j7, xrb.k7);
            yg2Var.setDrawUnchecked(true);
            yg2Var.a(this.y1 == 2666000, false);
            if (x3bVar != null) {
                x3bVar.setMyPrivacy(this.y1);
            }
            yg2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            vsb.X(textView2, i12, trbVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(xd6.M0(2131744695, null));
            i2 = jl9.i(context, 0);
            i2.setPadding(hl.M(12.0f), hl.M(8.0f), hl.M(12.0f), hl.M(8.0f));
            i2.addView(yg2Var, rwe.t(21, 21, 16, 0, 0, 9, 0));
            i2.addView(textView2, rwe.r(-2, -2, 16));
            final byte b4 = 1;
            i2.setOnClickListener(new View.OnClickListener(this) { // from class: k3b
                public final /* synthetic */ y3b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    y3b y3bVar = this.b;
                    switch (b22) {
                        case 0:
                            y3bVar.dismiss();
                            break;
                        default:
                            yg2 yg2Var2 = y3bVar.D1;
                            yg2Var2.a(!yg2Var2.a.q, true);
                            y3bVar.y1 = yg2Var2.a.q ? y3bVar.z1 : 2666000L;
                            y3bVar.I0();
                            x3b x3bVar2 = y3bVar.x1;
                            if (x3bVar2 != null) {
                                x3bVar2.setMyPrivacy(y3bVar.y1);
                                break;
                            }
                            break;
                    }
                }
            });
            c3f.b(i2, 0.05f, 1.2f);
            int i14 = xrb.i6;
            hf0 Y = xrb.Y(xrb.v0(i14, trbVar), 6, 6);
            rsb M3 = vsb.M(i14);
            i2.setBackground(Y);
            vsb.j(i2, Y, null, M3, trbVar);
            if (!z2 && (z || messageReactor != null)) {
                this.p1.addView(i2, rwe.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            d51 d51Var = new d51(trbVar, context, true);
            this.w1 = d51Var;
            d51Var.f();
            if (!z) {
                if (z2) {
                    d51Var.setAlpha(0.5f);
                    d51Var.setEnabled(false);
                }
                J0(0L);
                d51Var.i(h3b.Y0(false, xd6.a0(null, null, 2131744696, xd6.E(50L, ',')), this.M1), true, true);
                if (z) {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                    d51Var.setOnClickListener(new w1b(this, a77Var, cv1Var, i, z2, context, trbVar, j, M0));
                } else {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: m3b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j4;
                        int i15 = i;
                        kt0 g = kt0.g(i15);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, wec.h(i15).f());
                        y3b y3bVar = y3b.this;
                        jw5 I = jw5.I(y3bVar.b, trbVar, y3bVar.u1);
                        int size2 = arrayList3.size();
                        int i16 = 0;
                        while (i16 < size2) {
                            int i17 = i16 + 1;
                            TLObject tLObject = (TLObject) arrayList3.get(i16);
                            if (tLObject instanceof TLRPC.User) {
                                j4 = ((TLRPC.User) tLObject).id;
                            } else {
                                if (tLObject instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                    if (gd2.V(chat)) {
                                        j4 = -chat.id;
                                    }
                                }
                                i16 = i17;
                            }
                            if (j4 != j) {
                                long j5 = y3bVar.y1;
                                I.f(tLObject, j4 == j5 || (j5 == 0 && j4 == wec.h(i15).e()), new np2((Object) y3bVar, j4, z2, (byte) 2));
                            }
                            i16 = i17;
                        }
                        I.t = false;
                        I.j0 = true;
                        I.s = (short) 0;
                        I.Y(5);
                        I.c0();
                    }
                });
                v86Var = new v86(context2, trbVar);
                v86Var.setTextSize(1, 13.0f);
                vsb.X(v86Var, xrb.z6, trbVar);
                if (z2 || z) {
                    i3 = 0;
                    v86Var.setText(hl.O2(xd6.M0(2131744694, r14), -1, 0, new zf1(context2, (byte) 21), r14));
                } else {
                    v86Var.setText(xd6.M0(2131748542, r14));
                    i3 = 0;
                }
                v86Var.setGravity(17);
                vsb.G(v86Var, xrb.k5, trbVar);
                if (!z || z2) {
                    this.p1.addView(v86Var, rwe.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.O = this.p1;
                t94 t94Var = new t94(context2, 1, 2, (byte) 5);
                this.E1 = t94Var;
                au4 au4Var = t94Var.b;
                au4Var.z = xrb.Wk;
                au4Var.A = xrb.Xk;
                au4Var.b();
                t94Var.b.k = 1.0f;
                t94Var.setVisibility(4);
                t94Var.setPaused(true);
                this.c.addView(t94Var, rwe.c(150.0f, lq7.f2));
                this.s1.setValue(50);
                if (arrayList != null) {
                    long j4 = j3;
                    for (int i15 = i3; i15 < arrayList.size(); i15++) {
                        long j5 = ((TLRPC.MessageReactor) arrayList.get(i15)).count;
                        if (j5 > j4) {
                            j4 = j5;
                        }
                    }
                    j4 = messageReactor != null ? j4 - messageReactor.count : j4;
                    if (j4 > j3) {
                        this.s1.setStarsTop(j4 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.p1.addView(d51Var, rwe.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            J0(0L);
            d51Var.i(h3b.Y0(false, xd6.a0(null, null, 2131744696, xd6.E(50L, ',')), this.M1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: m3b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j42;
                    int i152 = i;
                    kt0 g = kt0.g(i152);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, wec.h(i152).f());
                    y3b y3bVar = y3b.this;
                    jw5 I = jw5.I(y3bVar.b, trbVar, y3bVar.u1);
                    int size2 = arrayList3.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        int i17 = i16 + 1;
                        TLObject tLObject = (TLObject) arrayList3.get(i16);
                        if (tLObject instanceof TLRPC.User) {
                            j42 = ((TLRPC.User) tLObject).id;
                        } else {
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (gd2.V(chat)) {
                                    j42 = -chat.id;
                                }
                            }
                            i16 = i17;
                        }
                        if (j42 != j) {
                            long j52 = y3bVar.y1;
                            I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == wec.h(i152).e()), new np2((Object) y3bVar, j42, z2, (byte) 2));
                        }
                        i16 = i17;
                    }
                    I.t = false;
                    I.j0 = true;
                    I.s = (short) 0;
                    I.Y(5);
                    I.c0();
                }
            });
            v86Var = new v86(context2, trbVar);
            v86Var.setTextSize(1, 13.0f);
            vsb.X(v86Var, xrb.z6, trbVar);
            if (z2) {
            }
            i3 = 0;
            v86Var.setText(hl.O2(xd6.M0(2131744694, r14), -1, 0, new zf1(context2, (byte) 21), r14));
            v86Var.setGravity(17);
            vsb.G(v86Var, xrb.k5, trbVar);
            if (!z) {
            }
            this.p1.addView(v86Var, rwe.t(-1, -2, 17, 14, 8, 14, 12));
            this.O = this.p1;
            t94 t94Var2 = new t94(context2, 1, 2, (byte) 5);
            this.E1 = t94Var2;
            au4 au4Var2 = t94Var2.b;
            au4Var2.z = xrb.Wk;
            au4Var2.A = xrb.Xk;
            au4Var2.b();
            t94Var2.b.k = 1.0f;
            t94Var2.setVisibility(4);
            t94Var2.setPaused(true);
            this.c.addView(t94Var2, rwe.c(150.0f, lq7.f2));
            this.s1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.q1.addView(this.s1, rwe.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.r1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.t1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.u1 = frameLayout32;
        int M4 = hl.M(14.0f);
        int i102 = xrb.i5;
        ShapeDrawable b02 = xrb.b0(M4, xrb.v0(i102, trbVar));
        rsb M22 = vsb.M(i102);
        frameLayout32.setBackground(b02);
        vsb.j(frameLayout32, b02, M22, null, trbVar);
        de0 de0Var2 = new de0(context);
        this.v1 = de0Var2;
        de0Var2.setRoundRadius(hl.M(14.0f));
        de0Var2.getImageReceiver().B0 = true;
        I0();
        frameLayout32.addView(de0Var2, rwe.e(28, 28, lq7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i112 = xrb.r5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        vsb.s(imageView3, i112, trbVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, rwe.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, rwe.e(52, 28, 17));
        frameLayout22.setPadding(hl.M(8.0f), hl.M(4.0f), hl.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, rwe.q(-2, -1, 0.0f, lq7.z1, 6, 4, 6, 0));
        c3f.a(frameLayout22);
        kt0.g(i).o();
        q49 q49Var2 = new q49(context, (byte) 3);
        int i122 = xrb.G6;
        vsb.X(q49Var2, i122, trbVar);
        q49Var2.setTextSize(1, 20.0f);
        q49Var2.setGravity(17);
        q49Var2.setText(xd6.M0(2131744687, null));
        q49Var2.setTypeface(hl.o());
        q49Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(q49Var2, rwe.q(-1, -2, 1.0f, lq7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        H0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        vsb.s(imageView22, xrb.W5, trbVar, mode2);
        c3f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: k3b
            public final /* synthetic */ y3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                y3b y3bVar = this.b;
                switch (b22) {
                    case 0:
                        y3bVar.dismiss();
                        break;
                    default:
                        yg2 yg2Var2 = y3bVar.D1;
                        yg2Var2.a(!yg2Var2.a.q, true);
                        y3bVar.y1 = yg2Var2.a.q ? y3bVar.z1 : 2666000L;
                        y3bVar.I0();
                        x3b x3bVar2 = y3bVar.x1;
                        if (x3bVar2 != null) {
                            x3bVar2.setMyPrivacy(y3bVar.y1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, rwe.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.q1.addView(linearLayout, rwe.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = ef7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        vsb.X(textView, i122, trbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(bw3.m(hl.T2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, rwe.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        yg2 yg2Var2 = new yg2(21, trbVar, context);
        this.D1 = yg2Var2;
        yg2Var2.b(xrb.h7, xrb.j7, xrb.k7);
        yg2Var2.setDrawUnchecked(true);
        yg2Var2.a(this.y1 == 2666000, false);
        if (x3bVar != null) {
        }
        yg2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        vsb.X(textView22, i122, trbVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(xd6.M0(2131744695, null));
        i2 = jl9.i(context, 0);
        i2.setPadding(hl.M(12.0f), hl.M(8.0f), hl.M(12.0f), hl.M(8.0f));
        i2.addView(yg2Var2, rwe.t(21, 21, 16, 0, 0, 9, 0));
        i2.addView(textView22, rwe.r(-2, -2, 16));
        final byte b42 = 1;
        i2.setOnClickListener(new View.OnClickListener(this) { // from class: k3b
            public final /* synthetic */ y3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                y3b y3bVar = this.b;
                switch (b22) {
                    case 0:
                        y3bVar.dismiss();
                        break;
                    default:
                        yg2 yg2Var22 = y3bVar.D1;
                        yg2Var22.a(!yg2Var22.a.q, true);
                        y3bVar.y1 = yg2Var22.a.q ? y3bVar.z1 : 2666000L;
                        y3bVar.I0();
                        x3b x3bVar2 = y3bVar.x1;
                        if (x3bVar2 != null) {
                            x3bVar2.setMyPrivacy(y3bVar.y1);
                            break;
                        }
                        break;
                }
            }
        });
        c3f.b(i2, 0.05f, 1.2f);
        int i142 = xrb.i6;
        hf0 Y2 = xrb.Y(xrb.v0(i142, trbVar), 6, 6);
        rsb M32 = vsb.M(i142);
        i2.setBackground(Y2);
        vsb.j(i2, Y2, null, M32, trbVar);
        if (!z2) {
            this.p1.addView(i2, rwe.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        d51 d51Var2 = new d51(trbVar, context, true);
        this.w1 = d51Var2;
        d51Var2.f();
        if (!z) {
        }
        this.p1.addView(d51Var2, rwe.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        J0(0L);
        d51Var2.i(h3b.Y0(false, xd6.a0(null, null, 2131744696, xd6.E(50L, ',')), this.M1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: m3b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j42;
                int i152 = i;
                kt0 g = kt0.g(i152);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, wec.h(i152).f());
                y3b y3bVar = y3b.this;
                jw5 I = jw5.I(y3bVar.b, trbVar, y3bVar.u1);
                int size2 = arrayList3.size();
                int i16 = 0;
                while (i16 < size2) {
                    int i17 = i16 + 1;
                    TLObject tLObject = (TLObject) arrayList3.get(i16);
                    if (tLObject instanceof TLRPC.User) {
                        j42 = ((TLRPC.User) tLObject).id;
                    } else {
                        if (tLObject instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            if (gd2.V(chat)) {
                                j42 = -chat.id;
                            }
                        }
                        i16 = i17;
                    }
                    if (j42 != j) {
                        long j52 = y3bVar.y1;
                        I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == wec.h(i152).e()), new np2((Object) y3bVar, j42, z2, (byte) 2));
                    }
                    i16 = i17;
                }
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.Y(5);
                I.c0();
            }
        });
        v86Var = new v86(context2, trbVar);
        v86Var.setTextSize(1, 13.0f);
        vsb.X(v86Var, xrb.z6, trbVar);
        if (z2) {
        }
        i3 = 0;
        v86Var.setText(hl.O2(xd6.M0(2131744694, r14), -1, 0, new zf1(context2, (byte) 21), r14));
        v86Var.setGravity(17);
        vsb.G(v86Var, xrb.k5, trbVar);
        if (!z) {
        }
        this.p1.addView(v86Var, rwe.t(-1, -2, 17, 14, 8, 14, 12));
        this.O = this.p1;
        t94 t94Var22 = new t94(context2, 1, 2, (byte) 5);
        this.E1 = t94Var22;
        au4 au4Var22 = t94Var22.b;
        au4Var22.z = xrb.Wk;
        au4Var22.A = xrb.Xk;
        au4Var22.b();
        t94Var22.b.k = 1.0f;
        t94Var22.setVisibility(4);
        t94Var22.setPaused(true);
        this.c.addView(t94Var22, rwe.c(150.0f, lq7.f2));
        this.s1.setValue(50);
        if (arrayList != null) {
        }
    }

    @Override // nx0
    public final void C(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        ie0 ie0Var = this.H1;
        arrayList.add(ObjectAnimator.ofFloat(ie0Var, (Property<ie0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(ie0Var, (Property<ie0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(ie0Var, (Property<ie0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    @Override // nx0
    public final boolean D() {
        if (this.s1.l0) {
            return false;
        }
        return this.c0;
    }

    public final void F0(final a1b a1bVar) {
        i89 i89Var;
        View view;
        l89 l89Var;
        h88 h88Var;
        View view2;
        l89 l89Var2;
        i89 i89Var2;
        a77 a77Var;
        n3b n3bVar = this.s1;
        t94 t94Var = this.E1;
        a77 a77Var2 = this.F1;
        if (a77Var2 != null && (view2 = this.P1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.Q1;
            if (view3 instanceof fc2) {
                l89Var2 = ((fc2) view3).O;
                l89Var2.getClass();
                i89Var2 = l89Var2.l("stars");
            } else if (view3 instanceof fl1) {
                l89Var2 = ((fl1) view3).F0;
                l89Var2.getClass();
                i89Var2 = l89Var2.l("stars");
            } else {
                l89Var2 = null;
                i89Var2 = null;
            }
            if (i89Var2 == null && l89Var2 != null) {
                v67 t7 = this.P1.t7(a77Var2);
                if (t7 != null && !t7.e.isEmpty()) {
                    ArrayList arrayList = t7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            a77Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        a77Var = (a77) obj;
                        s67 d = t7.d(a77Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (a77Var != null) {
                        view3 = this.P1.K6(a77Var.e1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof fc2) {
                    l89Var2 = ((fc2) view3).O;
                    l89Var2.getClass();
                    i89Var2 = l89Var2.l("stars");
                }
            }
            if (i89Var2 == null) {
                return;
            }
            l89Var = l89Var2;
            i89Var = i89Var2;
            view = view3;
        } else {
            if (this.J1 == null) {
                return;
            }
            i89Var = null;
            view = null;
            l89Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        n3bVar.getLocationInWindow(iArr);
        rectF.set(n3bVar.H.getBounds());
        rectF.inset(-hl.M(3.5f), -hl.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        i3b i3bVar = new i3b(this, (byte) 2);
        t94Var.b0 = i3bVar;
        if (t94Var.a0) {
            t94Var.b0 = null;
            i3bVar.run();
        }
        if (i89Var != null) {
            i89Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        i89 i89Var3 = i89Var;
        qb6[] qb6VarArr = new qb6[1];
        if (this.n1 && (h88Var = this.J1) != null) {
            qb6VarArr[0] = h88Var.c(this.K1);
        }
        final RectF rectF2 = new RectF();
        final bd7 bd7Var = new bd7((Object) this, (Object) qb6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) l89Var, (Object) i89Var3, (byte) 21);
        View view4 = view;
        bd7Var.run();
        t94Var.setPaused(false);
        t94Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        t94Var.setTranslationX(rectF3.centerX() - (hl.M(150.0f) / 2.0f));
        t94Var.setTranslationY(rectF3.centerY() - (hl.M(150.0f) / 2.0f));
        t94Var.setScaleX(rectF3.width() / hl.M(150.0f));
        t94Var.setScaleY(rectF3.height() / hl.M(150.0f));
        ValueAnimator valueAnimator = this.R1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.R1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j3b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                bd7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                hl.W1(floatValue, rectF4, rectF5, rectF6);
                y3b y3bVar = y3b.this;
                t94 t94Var2 = y3bVar.E1;
                t94Var2.setTranslationX(rectF6.centerX() - (hl.M(150.0f) / 2.0f));
                t94Var2.setTranslationY(rectF6.centerY() - (hl.M(150.0f) / 2.0f));
                float S1 = hl.S1(Math.max(rectF6.width() / hl.M(150.0f), rectF6.height() / hl.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                t94Var2.setScaleX(S1);
                t94Var2.setScaleY(S1);
                au4 au4Var = t94Var2.b;
                au4Var.d = 360.0f * floatValue;
                au4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    y3bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                a1b a1bVar2 = a1bVar;
                if (a1bVar2 != null) {
                    a1bVar2.run();
                }
            }
        });
        this.R1.addListener(new q3b(this, i89Var3, view4, qb6VarArr, zArr, rectF2, a1bVar));
        this.R1.setDuration(800L);
        this.R1.setInterpolator(new uf3((byte) 4));
        this.R1.start();
    }

    public final boolean G0() {
        if (!this.n1) {
            kt0 g = kt0.g(this.m1);
            g.o();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = g.l;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if ((obj instanceof TLRPC.Chat) && gd2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // nx0
    public final void H() {
        ValueAnimator valueAnimator = this.R1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.H();
        }
    }

    public final void H0(boolean z) {
        FrameLayout frameLayout = this.t1;
        if ((frameLayout.getVisibility() == 0) != G0()) {
            frameLayout.setVisibility(G0() ? 0 : 8);
            if (z) {
                if (G0()) {
                    frameLayout.setScaleX(0.4f);
                    frameLayout.setScaleY(0.4f);
                    frameLayout.setAlpha(0.0f);
                    frameLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(200L);
                TransitionManager.beginDelayedTransition(this.r1, changeBounds);
            }
        }
    }

    public final void I0() {
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.p = 0.42f;
        long j = this.y1;
        de0 de0Var = this.v1;
        if (j == 2666000) {
            rb0Var.f(21);
            int i = xrb.c8;
            trb trbVar = this.l1;
            rb0Var.h(xrb.v0(i, trbVar), xrb.v0(i, trbVar));
            de0Var.g(null, rb0Var);
            return;
        }
        int i2 = this.m1;
        if (j >= 0) {
            TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(this.y1));
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
        } else {
            TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-this.y1));
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
        }
    }

    public final void J0(long j) {
        x3b x3bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.n1 || this.o1 || j <= 0) && (x3bVar = this.x1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = wec.h(this.m1).e();
            int i = 1;
            ArrayList arrayList2 = this.G1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = ig3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        t3b t3bVar = new t3b();
                        t3bVar.a = z;
                        t3bVar.b = false;
                        t3bVar.c = n;
                        t3bVar.d = j6;
                        arrayList.add(t3bVar);
                    }
                    i2++;
                    j4 = j5;
                    i = 1;
                }
                j2 = j4;
            } else {
                j2 = 0;
                j3 = 0;
            }
            long j7 = j3 + j;
            if (j7 > j2) {
                boolean z2 = this.y1 == 2666000;
                t3b t3bVar2 = new t3b();
                t3bVar2.a = z2;
                t3bVar2.b = true;
                t3bVar2.c = e;
                t3bVar2.d = j7;
                arrayList.add(t3bVar2);
            }
            Collections.sort(arrayList, new ara((byte) 4));
            x3bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // nx0
    public final boolean U(float f, float f2) {
        ie0 ie0Var = this.H1;
        if (f < ie0Var.getX() || f > ie0Var.getX() + ie0Var.getWidth() || f2 < ie0Var.getY() || f2 > ie0Var.getY() + ie0Var.getHeight()) {
            return super.U(f, f2);
        }
        return false;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.O3) {
            H0(true);
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        Long z1;
        if (!this.N1 && !this.O1) {
            this.O1 = true;
            a77 a77Var = this.F1;
            if (a77Var != null && ((z1 = a77Var.z1()) == null || z1.longValue() != this.y1)) {
                a77Var.I5(this.y1);
                x0b b = x0b.b(a77Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.m1;
                ef7 s1 = ef7.s1(i);
                long j = b.a;
                int i2 = b.b;
                tL_messages_togglePaidReactionPrivacy.peer = s1.j1(j);
                tL_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.y1;
                if (j2 == 0) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_togglePaidReactionPrivacy.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = ef7.s1(i).j1(this.y1);
                }
                lq7.f(i).k(lq7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.y1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new pt9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.m1).b(this, lq7.O3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.m1).n(this, lq7.O3);
    }

    @Override // nx0
    public final void q0() {
        int v0;
        super.q0();
        try {
            if (this.G0 >= 0 || this.H0 != this.I1 || (v0 = xrb.v0(xrb.h5, this.l1)) == this.H0) {
                return;
            }
            this.H0 = v0;
            this.I1 = v0;
            y0(v0);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
