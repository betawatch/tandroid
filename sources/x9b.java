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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x9b extends vy0 implements kv7 {
    public final dc4 A1;
    public final xa7 B1;
    public final ArrayList C1;
    public final rf0 D1;
    public int E1;
    public pd8 F1;
    public int G1;
    public nf6 H1;
    public final ip2[] I1;
    public boolean J1;
    public boolean K1;
    public gw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final rxb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final m9b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final mf0 r1;
    public final o61 s1;
    public final w9b t1;
    public long u1;
    public long v1;
    public final dg6 w1;
    public final yf6 x1;
    public final View y1;
    public final yi2 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, rxb] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x9b(Context context, final int i, final long j, gw1 gw1Var, xa7 xa7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final rxb rxbVar) {
        super(1, rxbVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        w9b w9bVar;
        LinearLayout i2;
        ?? r14;
        long j3;
        Context context2;
        dd6 dd6Var;
        int i3;
        this.I1 = new ip2[1];
        this.K1 = false;
        this.h1 = rxbVar;
        this.i1 = i;
        this.B1 = xa7Var;
        this.C1 = arrayList;
        this.j1 = z2;
        this.k1 = z;
        rf0 rf0Var = new rf0(i, rxbVar, context);
        this.D1 = rf0Var;
        rf0Var.setScaleX(0.6f);
        rf0Var.setScaleY(0.6f);
        rf0Var.setAlpha(0.0f);
        this.c.addView(rf0Var, x2f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        h9f.a(rf0Var);
        rf0Var.setOnClickListener(new vz(context, rxbVar, (byte) 3));
        long e = wkc.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = ri3.n(messageReactor3.peer_id);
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
            this.u1 = x;
        } else {
            x = a7b.v(i, false).x(xa7Var);
            this.u1 = x;
        }
        this.v1 = x == 2666000 ? e : x;
        H(vxb.u0(vxb.b5, rxbVar));
        this.E1 = this.F0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.l1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        linearLayout2.addView(frameLayout, x2f.o(-1, -2));
        this.o1 = new m9b(this, context, rxbVar, z2, i);
        int i6 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = ij7.s1(i).n4.H2.f();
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
        m9b m9bVar = this.o1;
        m9bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                m9bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.n1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.m1.addView(linearLayout3, x2f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.q1 = frameLayout3;
            int M = bm.M(14.0f);
            int i10 = vxb.c5;
            ShapeDrawable Y = vxb.Y(M, vxb.u0(i10, rxbVar));
            tyb M2 = xyb.M(i10);
            frameLayout3.setBackground(Y);
            xyb.j(frameLayout3, Y, M2, null, rxbVar);
            mf0 mf0Var = new mf0(context);
            this.r1 = mf0Var;
            mf0Var.setRoundRadius(bm.M(14.0f));
            mf0Var.getImageReceiver().B0 = true;
            C0();
            frameLayout3.addView(mf0Var, x2f.e(28, 28, ov7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i11 = vxb.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            xyb.s(imageView, i11, rxbVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, x2f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, x2f.e(52, 28, 17));
            frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, x2f.q(-2, -1, 0.0f, ov7.z1, 6, 4, 6, 0));
            h9f.a(frameLayout2);
            tu0.g(i).o();
            ba9 ba9Var = new ba9(context, (byte) 3);
            int i12 = vxb.A6;
            xyb.X(ba9Var, i12, rxbVar);
            ba9Var.setTextSize(1, 20.0f);
            ba9Var.setGravity(17);
            ba9Var.setText(fi6.M0(2131744598, null));
            ba9Var.setTypeface(bm.o());
            ba9Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(ba9Var, x2f.q(-1, -2, 1.0f, ov7.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            xyb.s(imageView2, vxb.Q5, rxbVar, mode);
            h9f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: j9b
                public final /* synthetic */ x9b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    x9b x9bVar = this.b;
                    switch (b2) {
                        case 0:
                            x9bVar.dismiss();
                            break;
                        default:
                            yi2 yi2Var = x9bVar.z1;
                            yi2Var.a(!yi2Var.a.q, true);
                            x9bVar.u1 = yi2Var.a.q ? x9bVar.v1 : 2666000L;
                            x9bVar.C0();
                            w9b w9bVar2 = x9bVar.t1;
                            if (w9bVar2 != null) {
                                w9bVar2.setMyPrivacy(x9bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, x2f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.m1.addView(linearLayout, x2f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            xyb.X(textView, i12, rxbVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = fi6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = fi6.a0(null, null, 2131744603, M0 == null ? "" : M0.title);
            }
            textView.setText(oy3.m(bm.V2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, x2f.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.t1 = null;
                this.y1 = null;
                w9bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new uua(context, rxbVar), x2f.t(-1, 30, 55, 0, 20, 0, 0));
                }
                w9bVar = new w9b(this, context, z2);
                this.t1 = w9bVar;
                w9bVar.setOnSenderClickListener(new qmc() { // from class: k9b
                    @Override // qmc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        x9b x9bVar = x9b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == wkc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new n9b(x9bVar, bundle, z5));
                            x9bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new o9b(x9bVar, bundle2, z5));
                        }
                        x9bVar.dismiss();
                    }
                });
                this.l1.addView(w9bVar, x2f.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, ov7.u1));
                View view = new View(context);
                this.y1 = view;
                xyb.h(vxb.X6, rxbVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.l1.addView(view, x2f.n(1.0f / bm.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i13 = vxb.d5;
                TextView b2 = abf.b(context, 20.0f, i13, true, rxbVar);
                b2.setGravity(17);
                b2.setText(fi6.M0(z ? 2131748509 : 2131748511, str));
                this.l1.addView(b2, x2f.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = abf.b(context, 14.0f, i13, false, rxbVar);
                b3.setGravity(17);
                ms9.q(null, null, z ? 2131748510 : z4 ? 2131748512 : 2131748513, new Object[]{ri3.k(wkc.t0, j)}, b3);
                this.l1.addView(b3, x2f.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                dg6 dg6Var = new dg6();
                this.w1 = dg6Var;
                dg6Var.c = this.u1;
                dg6Var.g = 50L;
                dg6Var.e = true;
                yf6 yf6Var = new yf6(i, context, true);
                this.x1 = yf6Var;
                yf6Var.set(dg6Var);
                this.l1.addView(yf6Var, x2f.t(-2, -2, 17, 32, 0, 32, 20));
            }
            yi2 yi2Var = new yi2(21, rxbVar, context);
            this.z1 = yi2Var;
            yi2Var.b(vxb.b7, vxb.d7, vxb.e7);
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(this.u1 == 2666000, false);
            if (w9bVar != null) {
                w9bVar.setMyPrivacy(this.u1);
            }
            yi2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            xyb.X(textView2, i12, rxbVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(fi6.M0(2131744606, null));
            i2 = ms9.i(context, 0);
            i2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
            i2.addView(yi2Var, x2f.t(21, 21, 16, 0, 0, 9, 0));
            i2.addView(textView2, x2f.r(-2, -2, 16));
            final byte b4 = 1;
            i2.setOnClickListener(new View.OnClickListener(this) { // from class: j9b
                public final /* synthetic */ x9b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    x9b x9bVar = this.b;
                    switch (b22) {
                        case 0:
                            x9bVar.dismiss();
                            break;
                        default:
                            yi2 yi2Var2 = x9bVar.z1;
                            yi2Var2.a(!yi2Var2.a.q, true);
                            x9bVar.u1 = yi2Var2.a.q ? x9bVar.v1 : 2666000L;
                            x9bVar.C0();
                            w9b w9bVar2 = x9bVar.t1;
                            if (w9bVar2 != null) {
                                w9bVar2.setMyPrivacy(x9bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            h9f.b(i2, 0.05f, 1.2f);
            int i14 = vxb.c6;
            tv9 V = vxb.V(vxb.u0(i14, rxbVar), 6, 6);
            tyb M3 = xyb.M(i14);
            i2.setBackground(V);
            xyb.j(i2, V, null, M3, rxbVar);
            if (!z2 && (z || messageReactor != null)) {
                this.l1.addView(i2, x2f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            o61 o61Var = new o61(rxbVar, context, true);
            this.s1 = o61Var;
            o61Var.f();
            if (!z) {
                if (z2) {
                    o61Var.setAlpha(0.5f);
                    o61Var.setEnabled(false);
                }
                D0(0L);
                o61Var.i(g9b.a1(false, fi6.a0(null, null, 2131744607, fi6.E(50L, ',')), this.I1), true, true);
                if (z) {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                    o61Var.setOnClickListener(new s7b(this, xa7Var, gw1Var, i, z2, context, rxbVar, j, M0));
                } else {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: l9b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j4;
                        int i15 = i;
                        tu0 g = tu0.g(i15);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, wkc.h(i15).f());
                        x9b x9bVar = x9b.this;
                        q06 I = q06.I(x9bVar.b, rxbVar, x9bVar.q1);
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
                                    if (bf2.V(chat)) {
                                        j4 = -chat.id;
                                    }
                                }
                                i16 = i17;
                            }
                            if (j4 != j) {
                                long j5 = x9bVar.u1;
                                I.f(tLObject, j4 == j5 || (j5 == 0 && j4 == wkc.h(i15).e()), new or2((Object) x9bVar, j4, z2, (byte) 2));
                            }
                            i16 = i17;
                        }
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.Y(5);
                        I.c0();
                    }
                });
                dd6Var = new dd6(context2, rxbVar);
                dd6Var.setTextSize(1, 13.0f);
                xyb.X(dd6Var, vxb.t6, rxbVar);
                if (z2 || z) {
                    i3 = 0;
                    dd6Var.setText(bm.Q2(fi6.M0(2131744605, r14), -1, 0, new jh1(context2, (byte) 21), r14));
                } else {
                    dd6Var.setText(fi6.M0(2131748514, r14));
                    i3 = 0;
                }
                dd6Var.setGravity(17);
                xyb.G(dd6Var, vxb.e5, rxbVar);
                if (!z || z2) {
                    this.l1.addView(dd6Var, x2f.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.N = this.l1;
                dc4 dc4Var = new dc4(context2, 1, 2, (byte) 5);
                this.A1 = dc4Var;
                uw4 uw4Var = dc4Var.b;
                uw4Var.z = vxb.Ok;
                uw4Var.A = vxb.Pk;
                uw4Var.b();
                dc4Var.b.k = 1.0f;
                dc4Var.setVisibility(4);
                dc4Var.setPaused(true);
                this.c.addView(dc4Var, x2f.c(150.0f, ov7.f2));
                this.o1.setValue(50);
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
                        this.o1.setStarsTop(j4 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.l1.addView(o61Var, x2f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            o61Var.i(g9b.a1(false, fi6.a0(null, null, 2131744607, fi6.E(50L, ',')), this.I1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: l9b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j42;
                    int i152 = i;
                    tu0 g = tu0.g(i152);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, wkc.h(i152).f());
                    x9b x9bVar = x9b.this;
                    q06 I = q06.I(x9bVar.b, rxbVar, x9bVar.q1);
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
                                if (bf2.V(chat)) {
                                    j42 = -chat.id;
                                }
                            }
                            i16 = i17;
                        }
                        if (j42 != j) {
                            long j52 = x9bVar.u1;
                            I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == wkc.h(i152).e()), new or2((Object) x9bVar, j42, z2, (byte) 2));
                        }
                        i16 = i17;
                    }
                    I.t = false;
                    I.q0 = true;
                    I.s = (short) 0;
                    I.Y(5);
                    I.c0();
                }
            });
            dd6Var = new dd6(context2, rxbVar);
            dd6Var.setTextSize(1, 13.0f);
            xyb.X(dd6Var, vxb.t6, rxbVar);
            if (z2) {
            }
            i3 = 0;
            dd6Var.setText(bm.Q2(fi6.M0(2131744605, r14), -1, 0, new jh1(context2, (byte) 21), r14));
            dd6Var.setGravity(17);
            xyb.G(dd6Var, vxb.e5, rxbVar);
            if (!z) {
            }
            this.l1.addView(dd6Var, x2f.t(-1, -2, 17, 14, 8, 14, 12));
            this.N = this.l1;
            dc4 dc4Var2 = new dc4(context2, 1, 2, (byte) 5);
            this.A1 = dc4Var2;
            uw4 uw4Var2 = dc4Var2.b;
            uw4Var2.z = vxb.Ok;
            uw4Var2.A = vxb.Pk;
            uw4Var2.b();
            dc4Var2.b.k = 1.0f;
            dc4Var2.setVisibility(4);
            dc4Var2.setPaused(true);
            this.c.addView(dc4Var2, x2f.c(150.0f, ov7.f2));
            this.o1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.m1.addView(this.o1, x2f.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.n1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.p1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.q1 = frameLayout32;
        int M4 = bm.M(14.0f);
        int i102 = vxb.c5;
        ShapeDrawable Y2 = vxb.Y(M4, vxb.u0(i102, rxbVar));
        tyb M22 = xyb.M(i102);
        frameLayout32.setBackground(Y2);
        xyb.j(frameLayout32, Y2, M22, null, rxbVar);
        mf0 mf0Var2 = new mf0(context);
        this.r1 = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(14.0f));
        mf0Var2.getImageReceiver().B0 = true;
        C0();
        frameLayout32.addView(mf0Var2, x2f.e(28, 28, ov7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i112 = vxb.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        xyb.s(imageView3, i112, rxbVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, x2f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, x2f.e(52, 28, 17));
        frameLayout22.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, x2f.q(-2, -1, 0.0f, ov7.z1, 6, 4, 6, 0));
        h9f.a(frameLayout22);
        tu0.g(i).o();
        ba9 ba9Var2 = new ba9(context, (byte) 3);
        int i122 = vxb.A6;
        xyb.X(ba9Var2, i122, rxbVar);
        ba9Var2.setTextSize(1, 20.0f);
        ba9Var2.setGravity(17);
        ba9Var2.setText(fi6.M0(2131744598, null));
        ba9Var2.setTypeface(bm.o());
        ba9Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(ba9Var2, x2f.q(-1, -2, 1.0f, ov7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        xyb.s(imageView22, vxb.Q5, rxbVar, mode2);
        h9f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: j9b
            public final /* synthetic */ x9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                x9b x9bVar = this.b;
                switch (b22) {
                    case 0:
                        x9bVar.dismiss();
                        break;
                    default:
                        yi2 yi2Var2 = x9bVar.z1;
                        yi2Var2.a(!yi2Var2.a.q, true);
                        x9bVar.u1 = yi2Var2.a.q ? x9bVar.v1 : 2666000L;
                        x9bVar.C0();
                        w9b w9bVar2 = x9bVar.t1;
                        if (w9bVar2 != null) {
                            w9bVar2.setMyPrivacy(x9bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, x2f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.m1.addView(linearLayout, x2f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = ij7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        xyb.X(textView, i122, rxbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(oy3.m(bm.V2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, x2f.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        yi2 yi2Var2 = new yi2(21, rxbVar, context);
        this.z1 = yi2Var2;
        yi2Var2.b(vxb.b7, vxb.d7, vxb.e7);
        yi2Var2.setDrawUnchecked(true);
        yi2Var2.a(this.u1 == 2666000, false);
        if (w9bVar != null) {
        }
        yi2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        xyb.X(textView22, i122, rxbVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(fi6.M0(2131744606, null));
        i2 = ms9.i(context, 0);
        i2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        i2.addView(yi2Var2, x2f.t(21, 21, 16, 0, 0, 9, 0));
        i2.addView(textView22, x2f.r(-2, -2, 16));
        final byte b42 = 1;
        i2.setOnClickListener(new View.OnClickListener(this) { // from class: j9b
            public final /* synthetic */ x9b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                x9b x9bVar = this.b;
                switch (b22) {
                    case 0:
                        x9bVar.dismiss();
                        break;
                    default:
                        yi2 yi2Var22 = x9bVar.z1;
                        yi2Var22.a(!yi2Var22.a.q, true);
                        x9bVar.u1 = yi2Var22.a.q ? x9bVar.v1 : 2666000L;
                        x9bVar.C0();
                        w9b w9bVar2 = x9bVar.t1;
                        if (w9bVar2 != null) {
                            w9bVar2.setMyPrivacy(x9bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        h9f.b(i2, 0.05f, 1.2f);
        int i142 = vxb.c6;
        tv9 V2 = vxb.V(vxb.u0(i142, rxbVar), 6, 6);
        tyb M32 = xyb.M(i142);
        i2.setBackground(V2);
        xyb.j(i2, V2, null, M32, rxbVar);
        if (!z2) {
            this.l1.addView(i2, x2f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        o61 o61Var2 = new o61(rxbVar, context, true);
        this.s1 = o61Var2;
        o61Var2.f();
        if (!z) {
        }
        this.l1.addView(o61Var2, x2f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        o61Var2.i(g9b.a1(false, fi6.a0(null, null, 2131744607, fi6.E(50L, ',')), this.I1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: l9b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j42;
                int i152 = i;
                tu0 g = tu0.g(i152);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, wkc.h(i152).f());
                x9b x9bVar = x9b.this;
                q06 I = q06.I(x9bVar.b, rxbVar, x9bVar.q1);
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
                            if (bf2.V(chat)) {
                                j42 = -chat.id;
                            }
                        }
                        i16 = i17;
                    }
                    if (j42 != j) {
                        long j52 = x9bVar.u1;
                        I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == wkc.h(i152).e()), new or2((Object) x9bVar, j42, z2, (byte) 2));
                    }
                    i16 = i17;
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.Y(5);
                I.c0();
            }
        });
        dd6Var = new dd6(context2, rxbVar);
        dd6Var.setTextSize(1, 13.0f);
        xyb.X(dd6Var, vxb.t6, rxbVar);
        if (z2) {
        }
        i3 = 0;
        dd6Var.setText(bm.Q2(fi6.M0(2131744605, r14), -1, 0, new jh1(context2, (byte) 21), r14));
        dd6Var.setGravity(17);
        xyb.G(dd6Var, vxb.e5, rxbVar);
        if (!z) {
        }
        this.l1.addView(dd6Var, x2f.t(-1, -2, 17, 14, 8, 14, 12));
        this.N = this.l1;
        dc4 dc4Var22 = new dc4(context2, 1, 2, (byte) 5);
        this.A1 = dc4Var22;
        uw4 uw4Var22 = dc4Var22.b;
        uw4Var22.z = vxb.Ok;
        uw4Var22.A = vxb.Pk;
        uw4Var22.b();
        dc4Var22.b.k = 1.0f;
        dc4Var22.setVisibility(4);
        dc4Var22.setPaused(true);
        this.c.addView(dc4Var22, x2f.c(150.0f, ov7.f2));
        this.o1.setValue(50);
        if (arrayList != null) {
        }
    }

    @Override // vy0
    public final boolean A() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final boolean A0() {
        if (!this.j1) {
            tu0 g = tu0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && bf2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void B0(boolean z) {
        FrameLayout frameLayout = this.p1;
        if ((frameLayout.getVisibility() == 0) != A0()) {
            frameLayout.setVisibility(A0() ? 0 : 8);
            if (z) {
                if (A0()) {
                    frameLayout.setScaleX(0.4f);
                    frameLayout.setScaleY(0.4f);
                    frameLayout.setAlpha(0.0f);
                    frameLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(200L);
                TransitionManager.beginDelayedTransition(this.n1, changeBounds);
            }
        }
    }

    public final void C0() {
        ad0 ad0Var = new ad0((rxb) null);
        ad0Var.p = 0.42f;
        long j = this.u1;
        mf0 mf0Var = this.r1;
        if (j == 2666000) {
            ad0Var.f(21);
            int i = vxb.W7;
            rxb rxbVar = this.h1;
            ad0Var.h(vxb.u0(i, rxbVar), vxb.u0(i, rxbVar));
            mf0Var.g(null, ad0Var);
            return;
        }
        int i2 = this.i1;
        if (j >= 0) {
            TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(this.u1));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
        } else {
            TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-this.u1));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
        }
    }

    public final void D0(long j) {
        w9b w9bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (w9bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = wkc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = ri3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        s9b s9bVar = new s9b();
                        s9bVar.a = z;
                        s9bVar.b = false;
                        s9bVar.c = n;
                        s9bVar.d = j6;
                        arrayList.add(s9bVar);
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
                boolean z2 = this.u1 == 2666000;
                s9b s9bVar2 = new s9b();
                s9bVar2.a = z2;
                s9bVar2.b = true;
                s9bVar2.c = e;
                s9bVar2.d = j7;
                arrayList.add(s9bVar2);
            }
            Collections.sort(arrayList, new kna((byte) 7));
            w9bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // vy0
    public final void E() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.E();
        }
    }

    @Override // vy0
    public final boolean R(float f, float f2) {
        rf0 rf0Var = this.D1;
        if (f < rf0Var.getX() || f > rf0Var.getX() + rf0Var.getWidth() || f2 < rf0Var.getY() || f2 > rf0Var.getY() + rf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.Q3) {
            B0(true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            xa7 xa7Var = this.B1;
            if (xa7Var != null && ((A1 = xa7Var.A1()) == null || A1.longValue() != this.u1)) {
                xa7Var.N5(this.u1);
                t6b b = t6b.b(xa7Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                ij7 s1 = ij7.s1(i);
                long j = b.a;
                int i2 = b.b;
                tL_messages_togglePaidReactionPrivacy.peer = s1.j1(j);
                tL_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.u1;
                if (j2 == 0) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_togglePaidReactionPrivacy.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = ij7.s1(i).j1(this.u1);
                }
                ov7.f(i).k(ov7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new rv9(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.E1 || (u0 = vxb.u0(vxb.b5, this.h1)) == this.F0) {
                return;
            }
            this.F0 = u0;
            this.E1 = u0;
            t0(u0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(this.i1).b(this, ov7.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.i1).n(this, ov7.Q3);
    }

    @Override // vy0
    public final void z(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        rf0 rf0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, (Property<rf0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, (Property<rf0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, (Property<rf0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    public final void z0(final w6b w6bVar) {
        sd9 sd9Var;
        View view;
        vd9 vd9Var;
        pd8 pd8Var;
        View view2;
        vd9 vd9Var2;
        sd9 sd9Var2;
        xa7 xa7Var;
        m9b m9bVar = this.o1;
        dc4 dc4Var = this.A1;
        xa7 xa7Var2 = this.B1;
        if (xa7Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof yd2) {
                vd9Var2 = ((yd2) view3).O;
                vd9Var2.getClass();
                sd9Var2 = vd9Var2.l("stars");
            } else if (view3 instanceof lm1) {
                vd9Var2 = ((lm1) view3).a0;
                vd9Var2.getClass();
                sd9Var2 = vd9Var2.l("stars");
            } else {
                vd9Var2 = null;
                sd9Var2 = null;
            }
            if (sd9Var2 == null && vd9Var2 != null) {
                sa7 r7 = this.L1.r7(xa7Var2);
                if (r7 != null && !r7.e.isEmpty()) {
                    ArrayList arrayList = r7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            xa7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        xa7Var = (xa7) obj;
                        pa7 d = r7.d(xa7Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (xa7Var != null) {
                        view3 = this.L1.K6(xa7Var.f1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof yd2) {
                    vd9Var2 = ((yd2) view3).O;
                    vd9Var2.getClass();
                    sd9Var2 = vd9Var2.l("stars");
                }
            }
            if (sd9Var2 == null) {
                return;
            }
            vd9Var = vd9Var2;
            sd9Var = sd9Var2;
            view = view3;
        } else {
            if (this.F1 == null) {
                return;
            }
            sd9Var = null;
            view = null;
            vd9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        m9bVar.getLocationInWindow(iArr);
        rectF.set(m9bVar.H.getBounds());
        rectF.inset(-bm.M(3.5f), -bm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        h9b h9bVar = new h9b(this, (byte) 2);
        dc4Var.b0 = h9bVar;
        if (dc4Var.a0) {
            dc4Var.b0 = null;
            h9bVar.run();
        }
        if (sd9Var != null) {
            sd9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        sd9 sd9Var3 = sd9Var;
        yf6[] yf6VarArr = new yf6[1];
        if (this.j1 && (pd8Var = this.F1) != null) {
            yf6VarArr[0] = pd8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final bh7 bh7Var = new bh7((Object) this, (Object) yf6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) vd9Var, (Object) sd9Var3, (byte) 21);
        View view4 = view;
        bh7Var.run();
        dc4Var.setPaused(false);
        dc4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        dc4Var.setTranslationX(rectF3.centerX() - (bm.M(150.0f) / 2.0f));
        dc4Var.setTranslationY(rectF3.centerY() - (bm.M(150.0f) / 2.0f));
        dc4Var.setScaleX(rectF3.width() / bm.M(150.0f));
        dc4Var.setScaleY(rectF3.height() / bm.M(150.0f));
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i9b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                bh7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                bm.Y1(floatValue, rectF4, rectF5, rectF6);
                x9b x9bVar = x9b.this;
                dc4 dc4Var2 = x9bVar.A1;
                dc4Var2.setTranslationX(rectF6.centerX() - (bm.M(150.0f) / 2.0f));
                dc4Var2.setTranslationY(rectF6.centerY() - (bm.M(150.0f) / 2.0f));
                float U1 = bm.U1(Math.max(rectF6.width() / bm.M(150.0f), rectF6.height() / bm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                dc4Var2.setScaleX(U1);
                dc4Var2.setScaleY(U1);
                uw4 uw4Var = dc4Var2.b;
                uw4Var.d = 360.0f * floatValue;
                uw4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    x9bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                w6b w6bVar2 = w6bVar;
                if (w6bVar2 != null) {
                    w6bVar2.run();
                }
            }
        });
        this.N1.addListener(new p9b(this, sd9Var3, view4, yf6VarArr, zArr, rectF2, w6bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new di3((byte) 4));
        this.N1.start();
    }
}
