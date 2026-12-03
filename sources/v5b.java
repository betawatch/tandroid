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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v5b extends ky0 implements zr7 {
    public final ib4 A1;
    public final s87 B1;
    public final ArrayList C1;
    public final ff0 D1;
    public int E1;
    public aa8 F1;
    public int G1;
    public xc6 H1;
    public final mo2[] I1;
    public boolean J1;
    public boolean K1;
    public bw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final rtb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final k5b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final af0 r1;
    public final a61 s1;
    public final u5b t1;
    public long u1;
    public long v1;
    public final md6 w1;
    public final hd6 x1;
    public final View y1;
    public final di2 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, rtb] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v5b(Context context, final int i, final long j, bw1 bw1Var, s87 s87Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final rtb rtbVar) {
        super(1, rtbVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        u5b u5bVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        ma6 ma6Var;
        int i2;
        this.I1 = new mo2[1];
        this.K1 = false;
        this.h1 = rtbVar;
        this.i1 = i;
        this.B1 = s87Var;
        this.C1 = arrayList;
        this.j1 = z2;
        this.k1 = z;
        ff0 ff0Var = new ff0(i, rtbVar, context);
        this.D1 = ff0Var;
        ff0Var.setScaleX(0.6f);
        ff0Var.setScaleY(0.6f);
        ff0Var.setAlpha(0.0f);
        this.c.addView(ff0Var, sye.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        d5f.a(ff0Var);
        ff0Var.setOnClickListener(new jz(context, rtbVar, (byte) 3));
        long e = xgc.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = uh3.n(messageReactor3.peer_id);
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
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    if (((TLRPC.MessageReactor) arrayList.get(i4)).my) {
                        break;
                    }
                    i4++;
                }
            }
            x = j2;
            this.u1 = x;
        } else {
            x = b3b.v(i, false).x(s87Var);
            this.u1 = x;
        }
        this.v1 = x == 2666000 ? e : x;
        H(wtb.v0(wtb.h5, rtbVar));
        this.E1 = this.F0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.l1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        linearLayout2.addView(frameLayout, sye.o(-1, -2));
        this.o1 = new k5b(this, context, rtbVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = yg7.s1(i).l4.I2.f();
        ArrayList arrayList2 = new ArrayList();
        boolean z4 = z3;
        int i6 = 0;
        while (true) {
            if (i6 >= i5) {
                break;
            }
            int i7 = iArr2[i6];
            int[] iArr3 = iArr2;
            if (i7 > f) {
                arrayList2.add(Integer.valueOf((int) f));
                break;
            }
            arrayList2.add(Integer.valueOf(i7));
            if (iArr3[i6] == f) {
                break;
            }
            i6++;
            iArr2 = iArr3;
            i5 = 9;
        }
        int[] iArr4 = new int[arrayList2.size()];
        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
            iArr4[i8] = ((Integer) arrayList2.get(i8)).intValue();
        }
        k5b k5bVar = this.o1;
        k5bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                k5bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.n1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.m1.addView(linearLayout3, sye.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.q1 = frameLayout3;
            int M = ol.M(14.0f);
            int i9 = wtb.i5;
            ShapeDrawable b0 = wtb.b0(M, wtb.v0(i9, rtbVar));
            qub M2 = uub.M(i9);
            frameLayout3.setBackground(b0);
            uub.j(frameLayout3, b0, M2, null, rtbVar);
            af0 af0Var = new af0(context);
            this.r1 = af0Var;
            af0Var.setRoundRadius(ol.M(14.0f));
            af0Var.getImageReceiver().B0 = true;
            C0();
            frameLayout3.addView(af0Var, sye.e(28, 28, ds7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = wtb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            uub.s(imageView, i10, rtbVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, sye.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, sye.e(52, 28, 17));
            frameLayout2.setPadding(ol.M(8.0f), ol.M(4.0f), ol.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, sye.q(-2, -1, 0.0f, ds7.z1, 6, 4, 6, 0));
            d5f.a(frameLayout2);
            iu0.g(i).o();
            l69 l69Var = new l69(context, (byte) 3);
            int i11 = wtb.G6;
            uub.X(l69Var, i11, rtbVar);
            l69Var.setTextSize(1, 20.0f);
            l69Var.setGravity(17);
            l69Var.setText(of6.M0(2131744681, null));
            l69Var.setTypeface(ol.o());
            l69Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(l69Var, sye.q(-1, -2, 1.0f, ds7.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            uub.s(imageView2, wtb.W5, rtbVar, mode);
            d5f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: h5b
                public final /* synthetic */ v5b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    v5b v5bVar = this.b;
                    switch (b2) {
                        case 0:
                            v5bVar.dismiss();
                            break;
                        default:
                            di2 di2Var = v5bVar.z1;
                            di2Var.a(!di2Var.a.q, true);
                            v5bVar.u1 = di2Var.a.q ? v5bVar.v1 : 2666000L;
                            v5bVar.C0();
                            u5b u5bVar2 = v5bVar.t1;
                            if (u5bVar2 != null) {
                                u5bVar2.setMyPrivacy(v5bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, sye.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.m1.addView(linearLayout, sye.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            uub.X(textView, i11, rtbVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = of6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = of6.a0(null, null, 2131744686, M0 == null ? "" : M0.title);
            }
            textView.setText(sx3.m(ol.T2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, sye.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.t1 = null;
                this.y1 = null;
                u5bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new wqa(context, rtbVar), sye.t(-1, 30, 55, 0, 20, 0, 0));
                }
                u5bVar = new u5b(this, context, z2);
                this.t1 = u5bVar;
                u5bVar.setOnSenderClickListener(new pic() { // from class: i5b
                    @Override // pic
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        v5b v5bVar = v5b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == xgc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new l5b(v5bVar, bundle, z5));
                            v5bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new m5b(v5bVar, bundle2, z5));
                        }
                        v5bVar.dismiss();
                    }
                });
                this.l1.addView(u5bVar, sye.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, ds7.u1));
                View view = new View(context);
                this.y1 = view;
                uub.h(wtb.d7, rtbVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.l1.addView(view, sye.n(1.0f / ol.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = wtb.j5;
                TextView b2 = t6f.b(context, 20.0f, i12, true, rtbVar);
                b2.setGravity(17);
                b2.setText(of6.M0(z ? 2131748534 : 2131748536, str));
                this.l1.addView(b2, sye.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = t6f.b(context, 14.0f, i12, false, rtbVar);
                b3.setGravity(17);
                cn9.r(null, null, z ? 2131748535 : z4 ? 2131748537 : 2131748538, new Object[]{uh3.k(xgc.t0, j)}, b3);
                this.l1.addView(b3, sye.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                md6 md6Var = new md6();
                this.w1 = md6Var;
                md6Var.c = this.u1;
                md6Var.g = 50L;
                md6Var.e = true;
                hd6 hd6Var = new hd6(i, context, true);
                this.x1 = hd6Var;
                hd6Var.set(md6Var);
                this.l1.addView(hd6Var, sye.t(-2, -2, 17, 32, 0, 32, 20));
            }
            di2 di2Var = new di2(21, rtbVar, context);
            this.z1 = di2Var;
            di2Var.b(wtb.h7, wtb.j7, wtb.k7);
            di2Var.setDrawUnchecked(true);
            di2Var.a(this.u1 == 2666000, false);
            if (u5bVar != null) {
                u5bVar.setMyPrivacy(this.u1);
            }
            di2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            uub.X(textView2, i11, rtbVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(of6.M0(2131744689, null));
            j3 = cn9.j(context, 0);
            j3.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(8.0f));
            j3.addView(di2Var, sye.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, sye.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: h5b
                public final /* synthetic */ v5b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    v5b v5bVar = this.b;
                    switch (b22) {
                        case 0:
                            v5bVar.dismiss();
                            break;
                        default:
                            di2 di2Var2 = v5bVar.z1;
                            di2Var2.a(!di2Var2.a.q, true);
                            v5bVar.u1 = di2Var2.a.q ? v5bVar.v1 : 2666000L;
                            v5bVar.C0();
                            u5b u5bVar2 = v5bVar.t1;
                            if (u5bVar2 != null) {
                                u5bVar2.setMyPrivacy(v5bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            d5f.b(j3, 0.05f, 1.2f);
            int i13 = wtb.i6;
            eg0 Y = wtb.Y(wtb.v0(i13, rtbVar), 6, 6);
            qub M3 = uub.M(i13);
            j3.setBackground(Y);
            uub.j(j3, Y, null, M3, rtbVar);
            if (!z2 && (z || messageReactor != null)) {
                this.l1.addView(j3, sye.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            a61 a61Var = new a61(rtbVar, context, true);
            this.s1 = a61Var;
            a61Var.f();
            if (!z) {
                if (z2) {
                    a61Var.setAlpha(0.5f);
                    a61Var.setEnabled(false);
                }
                D0(0L);
                a61Var.i(e5b.Z0(false, of6.a0(null, null, 2131744690, of6.E(50L, ',')), this.I1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    a61Var.setOnClickListener(new t3b(this, s87Var, bw1Var, i, z2, context, rtbVar, j, M0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: j5b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j5;
                        int i14 = i;
                        iu0 g = iu0.g(i14);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, xgc.h(i14).f());
                        v5b v5bVar = v5b.this;
                        by5 I = by5.I(v5bVar.b, rtbVar, v5bVar.q1);
                        int size2 = arrayList3.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            int i16 = i15 + 1;
                            TLObject tLObject = (TLObject) arrayList3.get(i15);
                            if (tLObject instanceof TLRPC.User) {
                                j5 = ((TLRPC.User) tLObject).id;
                            } else {
                                if (tLObject instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                    if (ne2.V(chat)) {
                                        j5 = -chat.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = v5bVar.u1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == xgc.h(i14).e()), new tq2((Object) v5bVar, j5, z2, (byte) 2));
                            }
                            i15 = i16;
                        }
                        I.t = false;
                        I.j0 = true;
                        I.s = (short) 0;
                        I.Y(5);
                        I.c0();
                    }
                });
                ma6Var = new ma6(context2, rtbVar);
                ma6Var.setTextSize(1, 13.0f);
                uub.X(ma6Var, wtb.z6, rtbVar);
                if (z2 || z) {
                    i2 = 0;
                    ma6Var.setText(ol.O2(of6.M0(2131744688, r14), -1, 0, new yg1(context2, (byte) 21), r14));
                } else {
                    ma6Var.setText(of6.M0(2131748539, r14));
                    i2 = 0;
                }
                ma6Var.setGravity(17);
                uub.G(ma6Var, wtb.k5, rtbVar);
                if (!z || z2) {
                    this.l1.addView(ma6Var, sye.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.N = this.l1;
                ib4 ib4Var = new ib4(context2, 1, 2, (byte) 5);
                this.A1 = ib4Var;
                pv4 pv4Var = ib4Var.b;
                pv4Var.z = wtb.Wk;
                pv4Var.A = wtb.Xk;
                pv4Var.b();
                ib4Var.b.k = 1.0f;
                ib4Var.setVisibility(4);
                ib4Var.setPaused(true);
                this.c.addView(ib4Var, sye.c(150.0f, ds7.f2));
                this.o1.setValue(50);
                if (arrayList != null) {
                    long j5 = j4;
                    for (int i14 = i2; i14 < arrayList.size(); i14++) {
                        long j6 = ((TLRPC.MessageReactor) arrayList.get(i14)).count;
                        if (j6 > j5) {
                            j5 = j6;
                        }
                    }
                    j5 = messageReactor != null ? j5 - messageReactor.count : j5;
                    if (j5 > j4) {
                        this.o1.setStarsTop(j5 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.l1.addView(a61Var, sye.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            a61Var.i(e5b.Z0(false, of6.a0(null, null, 2131744690, of6.E(50L, ',')), this.I1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: j5b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j52;
                    int i142 = i;
                    iu0 g = iu0.g(i142);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, xgc.h(i142).f());
                    v5b v5bVar = v5b.this;
                    by5 I = by5.I(v5bVar.b, rtbVar, v5bVar.q1);
                    int size2 = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        int i16 = i15 + 1;
                        TLObject tLObject = (TLObject) arrayList3.get(i15);
                        if (tLObject instanceof TLRPC.User) {
                            j52 = ((TLRPC.User) tLObject).id;
                        } else {
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (ne2.V(chat)) {
                                    j52 = -chat.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = v5bVar.u1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == xgc.h(i142).e()), new tq2((Object) v5bVar, j52, z2, (byte) 2));
                        }
                        i15 = i16;
                    }
                    I.t = false;
                    I.j0 = true;
                    I.s = (short) 0;
                    I.Y(5);
                    I.c0();
                }
            });
            ma6Var = new ma6(context2, rtbVar);
            ma6Var.setTextSize(1, 13.0f);
            uub.X(ma6Var, wtb.z6, rtbVar);
            if (z2) {
            }
            i2 = 0;
            ma6Var.setText(ol.O2(of6.M0(2131744688, r14), -1, 0, new yg1(context2, (byte) 21), r14));
            ma6Var.setGravity(17);
            uub.G(ma6Var, wtb.k5, rtbVar);
            if (!z) {
            }
            this.l1.addView(ma6Var, sye.t(-1, -2, 17, 14, 8, 14, 12));
            this.N = this.l1;
            ib4 ib4Var2 = new ib4(context2, 1, 2, (byte) 5);
            this.A1 = ib4Var2;
            pv4 pv4Var2 = ib4Var2.b;
            pv4Var2.z = wtb.Wk;
            pv4Var2.A = wtb.Xk;
            pv4Var2.b();
            ib4Var2.b.k = 1.0f;
            ib4Var2.setVisibility(4);
            ib4Var2.setPaused(true);
            this.c.addView(ib4Var2, sye.c(150.0f, ds7.f2));
            this.o1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.m1.addView(this.o1, sye.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.n1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.p1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.q1 = frameLayout32;
        int M4 = ol.M(14.0f);
        int i92 = wtb.i5;
        ShapeDrawable b02 = wtb.b0(M4, wtb.v0(i92, rtbVar));
        qub M22 = uub.M(i92);
        frameLayout32.setBackground(b02);
        uub.j(frameLayout32, b02, M22, null, rtbVar);
        af0 af0Var2 = new af0(context);
        this.r1 = af0Var2;
        af0Var2.setRoundRadius(ol.M(14.0f));
        af0Var2.getImageReceiver().B0 = true;
        C0();
        frameLayout32.addView(af0Var2, sye.e(28, 28, ds7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = wtb.r5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        uub.s(imageView3, i102, rtbVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, sye.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, sye.e(52, 28, 17));
        frameLayout22.setPadding(ol.M(8.0f), ol.M(4.0f), ol.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, sye.q(-2, -1, 0.0f, ds7.z1, 6, 4, 6, 0));
        d5f.a(frameLayout22);
        iu0.g(i).o();
        l69 l69Var2 = new l69(context, (byte) 3);
        int i112 = wtb.G6;
        uub.X(l69Var2, i112, rtbVar);
        l69Var2.setTextSize(1, 20.0f);
        l69Var2.setGravity(17);
        l69Var2.setText(of6.M0(2131744681, null));
        l69Var2.setTypeface(ol.o());
        l69Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(l69Var2, sye.q(-1, -2, 1.0f, ds7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        uub.s(imageView22, wtb.W5, rtbVar, mode2);
        d5f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: h5b
            public final /* synthetic */ v5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                v5b v5bVar = this.b;
                switch (b22) {
                    case 0:
                        v5bVar.dismiss();
                        break;
                    default:
                        di2 di2Var2 = v5bVar.z1;
                        di2Var2.a(!di2Var2.a.q, true);
                        v5bVar.u1 = di2Var2.a.q ? v5bVar.v1 : 2666000L;
                        v5bVar.C0();
                        u5b u5bVar2 = v5bVar.t1;
                        if (u5bVar2 != null) {
                            u5bVar2.setMyPrivacy(v5bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, sye.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.m1.addView(linearLayout, sye.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = yg7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        uub.X(textView, i112, rtbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(sx3.m(ol.T2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, sye.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        di2 di2Var2 = new di2(21, rtbVar, context);
        this.z1 = di2Var2;
        di2Var2.b(wtb.h7, wtb.j7, wtb.k7);
        di2Var2.setDrawUnchecked(true);
        di2Var2.a(this.u1 == 2666000, false);
        if (u5bVar != null) {
        }
        di2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        uub.X(textView22, i112, rtbVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(of6.M0(2131744689, null));
        j3 = cn9.j(context, 0);
        j3.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(8.0f));
        j3.addView(di2Var2, sye.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, sye.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: h5b
            public final /* synthetic */ v5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                v5b v5bVar = this.b;
                switch (b22) {
                    case 0:
                        v5bVar.dismiss();
                        break;
                    default:
                        di2 di2Var22 = v5bVar.z1;
                        di2Var22.a(!di2Var22.a.q, true);
                        v5bVar.u1 = di2Var22.a.q ? v5bVar.v1 : 2666000L;
                        v5bVar.C0();
                        u5b u5bVar2 = v5bVar.t1;
                        if (u5bVar2 != null) {
                            u5bVar2.setMyPrivacy(v5bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        d5f.b(j3, 0.05f, 1.2f);
        int i132 = wtb.i6;
        eg0 Y2 = wtb.Y(wtb.v0(i132, rtbVar), 6, 6);
        qub M32 = uub.M(i132);
        j3.setBackground(Y2);
        uub.j(j3, Y2, null, M32, rtbVar);
        if (!z2) {
            this.l1.addView(j3, sye.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        a61 a61Var2 = new a61(rtbVar, context, true);
        this.s1 = a61Var2;
        a61Var2.f();
        if (!z) {
        }
        this.l1.addView(a61Var2, sye.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        a61Var2.i(e5b.Z0(false, of6.a0(null, null, 2131744690, of6.E(50L, ',')), this.I1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: j5b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j52;
                int i142 = i;
                iu0 g = iu0.g(i142);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, xgc.h(i142).f());
                v5b v5bVar = v5b.this;
                by5 I = by5.I(v5bVar.b, rtbVar, v5bVar.q1);
                int size2 = arrayList3.size();
                int i15 = 0;
                while (i15 < size2) {
                    int i16 = i15 + 1;
                    TLObject tLObject = (TLObject) arrayList3.get(i15);
                    if (tLObject instanceof TLRPC.User) {
                        j52 = ((TLRPC.User) tLObject).id;
                    } else {
                        if (tLObject instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            if (ne2.V(chat)) {
                                j52 = -chat.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = v5bVar.u1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == xgc.h(i142).e()), new tq2((Object) v5bVar, j52, z2, (byte) 2));
                    }
                    i15 = i16;
                }
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.Y(5);
                I.c0();
            }
        });
        ma6Var = new ma6(context2, rtbVar);
        ma6Var.setTextSize(1, 13.0f);
        uub.X(ma6Var, wtb.z6, rtbVar);
        if (z2) {
        }
        i2 = 0;
        ma6Var.setText(ol.O2(of6.M0(2131744688, r14), -1, 0, new yg1(context2, (byte) 21), r14));
        ma6Var.setGravity(17);
        uub.G(ma6Var, wtb.k5, rtbVar);
        if (!z) {
        }
        this.l1.addView(ma6Var, sye.t(-1, -2, 17, 14, 8, 14, 12));
        this.N = this.l1;
        ib4 ib4Var22 = new ib4(context2, 1, 2, (byte) 5);
        this.A1 = ib4Var22;
        pv4 pv4Var22 = ib4Var22.b;
        pv4Var22.z = wtb.Wk;
        pv4Var22.A = wtb.Xk;
        pv4Var22.b();
        ib4Var22.b.k = 1.0f;
        ib4Var22.setVisibility(4);
        ib4Var22.setPaused(true);
        this.c.addView(ib4Var22, sye.c(150.0f, ds7.f2));
        this.o1.setValue(50);
        if (arrayList != null) {
        }
    }

    public final boolean A0() {
        if (!this.j1) {
            iu0 g = iu0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && ne2.V((TLRPC.Chat) obj)) {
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
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.p = 0.42f;
        long j = this.u1;
        af0 af0Var = this.r1;
        if (j == 2666000) {
            oc0Var.f(21);
            int i = wtb.c8;
            rtb rtbVar = this.h1;
            oc0Var.h(wtb.v0(i, rtbVar), wtb.v0(i, rtbVar));
            af0Var.g(null, oc0Var);
            return;
        }
        int i2 = this.i1;
        if (j >= 0) {
            TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(this.u1));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
        } else {
            TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-this.u1));
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
        }
    }

    public final void D0(long j) {
        u5b u5bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (u5bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = xgc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = uh3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        q5b q5bVar = new q5b();
                        q5bVar.a = z;
                        q5bVar.b = false;
                        q5bVar.c = n;
                        q5bVar.d = j6;
                        arrayList.add(q5bVar);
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
                q5b q5bVar2 = new q5b();
                q5bVar2.a = z2;
                q5bVar2.b = true;
                q5bVar2.c = e;
                q5bVar2.d = j7;
                arrayList.add(q5bVar2);
            }
            Collections.sort(arrayList, new xsa((byte) 4));
            u5bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // ky0
    public final void E() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.E();
        }
    }

    @Override // ky0
    public final boolean R(float f, float f2) {
        ff0 ff0Var = this.D1;
        if (f < ff0Var.getX() || f > ff0Var.getX() + ff0Var.getWidth() || f2 < ff0Var.getY() || f2 > ff0Var.getY() + ff0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.O3) {
            B0(true);
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        Long z1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            s87 s87Var = this.B1;
            if (s87Var != null && ((z1 = s87Var.z1()) == null || z1.longValue() != this.u1)) {
                s87Var.J5(this.u1);
                u2b b = u2b.b(s87Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                yg7 s1 = yg7.s1(i);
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
                    paidreactionprivacypeer.peer = yg7.s1(i).j1(this.u1);
                }
                ds7.f(i).k(ds7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new hv9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override // ky0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.E1 || (v0 = wtb.v0(wtb.h5, this.h1)) == this.F0) {
                return;
            }
            this.F0 = v0;
            this.E1 = v0;
            t0(v0);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.i1).b(this, ds7.O3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.i1).n(this, ds7.O3);
    }

    @Override // ky0
    public final void y(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        ff0 ff0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(ff0Var, (Property<ff0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(ff0Var, (Property<ff0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(ff0Var, (Property<ff0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    @Override // ky0
    public final boolean z() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final void z0(final x2b x2bVar) {
        ca9 ca9Var;
        View view;
        fa9 fa9Var;
        aa8 aa8Var;
        View view2;
        fa9 fa9Var2;
        ca9 ca9Var2;
        s87 s87Var;
        k5b k5bVar = this.o1;
        ib4 ib4Var = this.A1;
        s87 s87Var2 = this.B1;
        if (s87Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof ld2) {
                fa9Var2 = ((ld2) view3).O;
                fa9Var2.getClass();
                ca9Var2 = fa9Var2.l("stars");
            } else if (view3 instanceof em1) {
                fa9Var2 = ((em1) view3).F0;
                fa9Var2.getClass();
                ca9Var2 = fa9Var2.l("stars");
            } else {
                fa9Var2 = null;
                ca9Var2 = null;
            }
            if (ca9Var2 == null && fa9Var2 != null) {
                n87 u7 = this.L1.u7(s87Var2);
                if (u7 != null && !u7.e.isEmpty()) {
                    ArrayList arrayList = u7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            s87Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        s87Var = (s87) obj;
                        k87 d = u7.d(s87Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (s87Var != null) {
                        view3 = this.L1.L6(s87Var.e1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof ld2) {
                    fa9Var2 = ((ld2) view3).O;
                    fa9Var2.getClass();
                    ca9Var2 = fa9Var2.l("stars");
                }
            }
            if (ca9Var2 == null) {
                return;
            }
            fa9Var = fa9Var2;
            ca9Var = ca9Var2;
            view = view3;
        } else {
            if (this.F1 == null) {
                return;
            }
            ca9Var = null;
            view = null;
            fa9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        k5bVar.getLocationInWindow(iArr);
        rectF.set(k5bVar.H.getBounds());
        rectF.inset(-ol.M(3.5f), -ol.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        f5b f5bVar = new f5b(this, (byte) 2);
        ib4Var.b0 = f5bVar;
        if (ib4Var.a0) {
            ib4Var.b0 = null;
            f5bVar.run();
        }
        if (ca9Var != null) {
            ca9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        ca9 ca9Var3 = ca9Var;
        hd6[] hd6VarArr = new hd6[1];
        if (this.j1 && (aa8Var = this.F1) != null) {
            hd6VarArr[0] = aa8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final ue7 ue7Var = new ue7((Object) this, (Object) hd6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) fa9Var, (Object) ca9Var3, (byte) 21);
        View view4 = view;
        ue7Var.run();
        ib4Var.setPaused(false);
        ib4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        ib4Var.setTranslationX(rectF3.centerX() - (ol.M(150.0f) / 2.0f));
        ib4Var.setTranslationY(rectF3.centerY() - (ol.M(150.0f) / 2.0f));
        ib4Var.setScaleX(rectF3.width() / ol.M(150.0f));
        ib4Var.setScaleY(rectF3.height() / ol.M(150.0f));
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: g5b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                ue7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                ol.W1(floatValue, rectF4, rectF5, rectF6);
                v5b v5bVar = v5b.this;
                ib4 ib4Var2 = v5bVar.A1;
                ib4Var2.setTranslationX(rectF6.centerX() - (ol.M(150.0f) / 2.0f));
                ib4Var2.setTranslationY(rectF6.centerY() - (ol.M(150.0f) / 2.0f));
                float S1 = ol.S1(Math.max(rectF6.width() / ol.M(150.0f), rectF6.height() / ol.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                ib4Var2.setScaleX(S1);
                ib4Var2.setScaleY(S1);
                pv4 pv4Var = ib4Var2.b;
                pv4Var.d = 360.0f * floatValue;
                pv4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    v5bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                x2b x2bVar2 = x2bVar;
                if (x2bVar2 != null) {
                    x2bVar2.run();
                }
            }
        });
        this.N1.addListener(new n5b(this, ca9Var3, view4, hd6VarArr, zArr, rectF2, x2bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new gh3((byte) 4));
        this.N1.start();
    }
}
