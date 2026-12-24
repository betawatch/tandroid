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
import org.telegram.tlgen.TLMethod_messages_togglePaidReactionPrivacy;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class wbb extends ry0 implements tw7 {
    public final dc4 A1;
    public final fc7 B1;
    public final ArrayList C1;
    public final rf0 D1;
    public int E1;
    public kf8 F1;
    public int G1;
    public eg6 H1;
    public final gp2[] I1;
    public boolean J1;
    public boolean K1;
    public zv1 L1;
    public View M1;
    public ValueAnimator N1;
    public final k0c h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final lbb o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final mf0 r1;
    public final l61 s1;
    public final vbb t1;
    public long u1;
    public long v1;
    public final ug6 w1;
    public final pg6 x1;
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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, k0c] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wbb(Context context, final int i, final long j, zv1 zv1Var, fc7 fc7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final k0c k0cVar) {
        super(1, k0cVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        vbb vbbVar;
        LinearLayout i2;
        ?? r14;
        long j3;
        Context context2;
        ud6 ud6Var;
        int i3;
        this.I1 = new gp2[1];
        this.K1 = false;
        this.h1 = k0cVar;
        this.i1 = i;
        this.B1 = fc7Var;
        this.C1 = arrayList;
        this.j1 = z2;
        this.k1 = z;
        rf0 rf0Var = new rf0(i, k0cVar, context);
        this.D1 = rf0Var;
        rf0Var.setScaleX(0.6f);
        rf0Var.setScaleY(0.6f);
        rf0Var.setAlpha(0.0f);
        this.c.addView(rf0Var, o6f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        cdf.a(rf0Var);
        rf0Var.setOnClickListener(new wz(context, k0cVar, (byte) 3));
        long e = znc.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = qi3.n(messageReactor3.peer_id);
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
            x = a9b.v(i, false).x(fc7Var);
            this.u1 = x;
        }
        this.v1 = x == 2666000 ? e : x;
        G(p0c.u0(p0c.b5, k0cVar));
        this.E1 = this.F0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.l1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        linearLayout2.addView(frameLayout, o6f.o(-1, -2));
        this.o1 = new lbb(this, context, k0cVar, z2, i);
        int i6 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = pk7.u1(i).n4.N2.f();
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
        lbb lbbVar = this.o1;
        lbbVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                lbbVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.n1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.m1.addView(linearLayout3, o6f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.q1 = frameLayout3;
            int M = bm.M(14.0f);
            int i10 = p0c.c5;
            ShapeDrawable Z = p0c.Z(M, p0c.u0(i10, k0cVar));
            n1c M2 = r1c.M(i10);
            frameLayout3.setBackground(Z);
            r1c.j(frameLayout3, Z, M2, null, k0cVar);
            mf0 mf0Var = new mf0(context);
            this.r1 = mf0Var;
            mf0Var.setRoundRadius(bm.M(14.0f));
            mf0Var.getImageReceiver().B0 = true;
            D0();
            frameLayout3.addView(mf0Var, o6f.e(28, 28, xw7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i11 = p0c.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            r1c.s(imageView, i11, k0cVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, o6f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, o6f.e(52, 28, 17));
            frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, o6f.q(-2, -1, 0.0f, xw7.z1, 6, 4, 6, 0));
            cdf.a(frameLayout2);
            pu0.g(i).o();
            cc9 cc9Var = new cc9(context, (byte) 3);
            int i12 = p0c.A6;
            r1c.X(cc9Var, i12, k0cVar);
            cc9Var.setTextSize(1, 20.0f);
            cc9Var.setGravity(17);
            cc9Var.setText(wi6.M0(2131744519, null));
            cc9Var.setTypeface(bm.o());
            cc9Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(cc9Var, o6f.q(-1, -2, 1.0f, xw7.D1, 2, 0, 2, 0));
            final byte b = 0;
            C0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            r1c.s(imageView2, p0c.Q5, k0cVar, mode);
            cdf.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: ibb
                public final /* synthetic */ wbb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    wbb wbbVar = this.b;
                    switch (b2) {
                        case 0:
                            wbbVar.dismiss();
                            break;
                        default:
                            yi2 yi2Var = wbbVar.z1;
                            yi2Var.a(!yi2Var.a.q, true);
                            wbbVar.u1 = yi2Var.a.q ? wbbVar.v1 : 2666000L;
                            wbbVar.D0();
                            vbb vbbVar2 = wbbVar.t1;
                            if (vbbVar2 != null) {
                                vbbVar2.setMyPrivacy(wbbVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, o6f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.m1.addView(linearLayout, o6f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            r1c.X(textView, i12, k0cVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = wi6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = wi6.a0(null, null, 2131744524, M0 == null ? "" : M0.title);
            }
            textView.setText(sy3.m(bm.W2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, o6f.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.t1 = null;
                this.y1 = null;
                vbbVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new zwa(context, k0cVar), o6f.t(-1, 30, 55, 0, 20, 0, 0));
                }
                vbbVar = new vbb(this, context, z2);
                this.t1 = vbbVar;
                vbbVar.setOnSenderClickListener(new cqc() { // from class: jbb
                    @Override // cqc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e T = LaunchActivity.T();
                        if (T == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        wbb wbbVar = wbb.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == znc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            T.presentFragment(new mbb(wbbVar, bundle, z5));
                            wbbVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            T.presentFragment(new nbb(wbbVar, bundle2, z5));
                        }
                        wbbVar.dismiss();
                    }
                });
                this.l1.addView(vbbVar, o6f.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, xw7.u1));
                View view = new View(context);
                this.y1 = view;
                r1c.h(p0c.X6, k0cVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.l1.addView(view, o6f.n(1.0f / bm.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i13 = p0c.d5;
                TextView b2 = tef.b(context, 20.0f, i13, true, k0cVar);
                b2.setGravity(17);
                b2.setText(wi6.M0(z ? 2131748460 : 2131748462, str));
                this.l1.addView(b2, o6f.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = tef.b(context, 14.0f, i13, false, k0cVar);
                b3.setGravity(17);
                nu9.r(null, null, z ? 2131748461 : z4 ? 2131748463 : 2131748464, new Object[]{qi3.k(znc.t0, j)}, b3);
                this.l1.addView(b3, o6f.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                ug6 ug6Var = new ug6();
                this.w1 = ug6Var;
                ug6Var.c = this.u1;
                ug6Var.g = 50L;
                ug6Var.e = true;
                pg6 pg6Var = new pg6(i, context, true);
                this.x1 = pg6Var;
                pg6Var.set(ug6Var);
                this.l1.addView(pg6Var, o6f.t(-2, -2, 17, 32, 0, 32, 20));
            }
            yi2 yi2Var = new yi2(21, k0cVar, context);
            this.z1 = yi2Var;
            yi2Var.b(p0c.b7, p0c.d7, p0c.e7);
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(this.u1 == 2666000, false);
            if (vbbVar != null) {
                vbbVar.setMyPrivacy(this.u1);
            }
            yi2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            r1c.X(textView2, i12, k0cVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(wi6.M0(2131744527, null));
            i2 = nu9.i(context, 0);
            i2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
            i2.addView(yi2Var, o6f.t(21, 21, 16, 0, 0, 9, 0));
            i2.addView(textView2, o6f.r(-2, -2, 16));
            final byte b4 = 1;
            i2.setOnClickListener(new View.OnClickListener(this) { // from class: ibb
                public final /* synthetic */ wbb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    wbb wbbVar = this.b;
                    switch (b22) {
                        case 0:
                            wbbVar.dismiss();
                            break;
                        default:
                            yi2 yi2Var2 = wbbVar.z1;
                            yi2Var2.a(!yi2Var2.a.q, true);
                            wbbVar.u1 = yi2Var2.a.q ? wbbVar.v1 : 2666000L;
                            wbbVar.D0();
                            vbb vbbVar2 = wbbVar.t1;
                            if (vbbVar2 != null) {
                                vbbVar2.setMyPrivacy(wbbVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            cdf.b(i2, 0.05f, 1.2f);
            int i14 = p0c.c6;
            tx9 W = p0c.W(p0c.u0(i14, k0cVar), 6, 6);
            n1c M3 = r1c.M(i14);
            i2.setBackground(W);
            r1c.j(i2, W, null, M3, k0cVar);
            if (!z2 && (z || messageReactor != null)) {
                this.l1.addView(i2, o6f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            l61 l61Var = new l61(k0cVar, context, true);
            this.s1 = l61Var;
            l61Var.f();
            if (!z) {
                if (z2) {
                    l61Var.setAlpha(0.5f);
                    l61Var.setEnabled(false);
                }
                E0(0L);
                l61Var.i(fbb.a1(false, wi6.a0(null, null, 2131744528, wi6.E(50L, ',')), this.I1), true, true);
                if (z) {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                    l61Var.setOnClickListener(new s9b(this, fc7Var, zv1Var, i, z2, context, k0cVar, j, M0));
                } else {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: kbb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j4;
                        int i15 = i;
                        pu0 g = pu0.g(i15);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, znc.h(i15).f());
                        wbb wbbVar = wbb.this;
                        g16 I = g16.I(wbbVar.b, k0cVar, wbbVar.q1);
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
                                long j5 = wbbVar.u1;
                                I.f(tLObject, j4 == j5 || (j5 == 0 && j4 == znc.h(i15).e()), new mr2((Object) wbbVar, j4, z2, (byte) 2));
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
                ud6Var = new ud6(context2, k0cVar);
                ud6Var.setTextSize(1, 13.0f);
                r1c.X(ud6Var, p0c.t6, k0cVar);
                if (z2 || z) {
                    i3 = 0;
                    ud6Var.setText(bm.R2(wi6.M0(2131744526, r14), -1, 0, new gh1(context2, (byte) 21), r14));
                } else {
                    ud6Var.setText(wi6.M0(2131748465, r14));
                    i3 = 0;
                }
                ud6Var.setGravity(17);
                r1c.G(ud6Var, p0c.e5, k0cVar);
                if (!z || z2) {
                    this.l1.addView(ud6Var, o6f.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.N = this.l1;
                dc4 dc4Var = new dc4(context2, 1, 2, (byte) 5);
                this.A1 = dc4Var;
                ex4 ex4Var = dc4Var.b;
                ex4Var.z = p0c.Ok;
                ex4Var.A = p0c.Pk;
                ex4Var.b();
                dc4Var.b.k = 1.0f;
                dc4Var.setVisibility(4);
                dc4Var.setPaused(true);
                this.c.addView(dc4Var, o6f.c(150.0f, xw7.f2));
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
            this.l1.addView(l61Var, o6f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            E0(0L);
            l61Var.i(fbb.a1(false, wi6.a0(null, null, 2131744528, wi6.E(50L, ',')), this.I1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: kbb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j42;
                    int i152 = i;
                    pu0 g = pu0.g(i152);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, znc.h(i152).f());
                    wbb wbbVar = wbb.this;
                    g16 I = g16.I(wbbVar.b, k0cVar, wbbVar.q1);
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
                            long j52 = wbbVar.u1;
                            I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == znc.h(i152).e()), new mr2((Object) wbbVar, j42, z2, (byte) 2));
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
            ud6Var = new ud6(context2, k0cVar);
            ud6Var.setTextSize(1, 13.0f);
            r1c.X(ud6Var, p0c.t6, k0cVar);
            if (z2) {
            }
            i3 = 0;
            ud6Var.setText(bm.R2(wi6.M0(2131744526, r14), -1, 0, new gh1(context2, (byte) 21), r14));
            ud6Var.setGravity(17);
            r1c.G(ud6Var, p0c.e5, k0cVar);
            if (!z) {
            }
            this.l1.addView(ud6Var, o6f.t(-1, -2, 17, 14, 8, 14, 12));
            this.N = this.l1;
            dc4 dc4Var2 = new dc4(context2, 1, 2, (byte) 5);
            this.A1 = dc4Var2;
            ex4 ex4Var2 = dc4Var2.b;
            ex4Var2.z = p0c.Ok;
            ex4Var2.A = p0c.Pk;
            ex4Var2.b();
            dc4Var2.b.k = 1.0f;
            dc4Var2.setVisibility(4);
            dc4Var2.setPaused(true);
            this.c.addView(dc4Var2, o6f.c(150.0f, xw7.f2));
            this.o1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.m1.addView(this.o1, o6f.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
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
        int i102 = p0c.c5;
        ShapeDrawable Z2 = p0c.Z(M4, p0c.u0(i102, k0cVar));
        n1c M22 = r1c.M(i102);
        frameLayout32.setBackground(Z2);
        r1c.j(frameLayout32, Z2, M22, null, k0cVar);
        mf0 mf0Var2 = new mf0(context);
        this.r1 = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(14.0f));
        mf0Var2.getImageReceiver().B0 = true;
        D0();
        frameLayout32.addView(mf0Var2, o6f.e(28, 28, xw7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i112 = p0c.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        r1c.s(imageView3, i112, k0cVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, o6f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, o6f.e(52, 28, 17));
        frameLayout22.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, o6f.q(-2, -1, 0.0f, xw7.z1, 6, 4, 6, 0));
        cdf.a(frameLayout22);
        pu0.g(i).o();
        cc9 cc9Var2 = new cc9(context, (byte) 3);
        int i122 = p0c.A6;
        r1c.X(cc9Var2, i122, k0cVar);
        cc9Var2.setTextSize(1, 20.0f);
        cc9Var2.setGravity(17);
        cc9Var2.setText(wi6.M0(2131744519, null));
        cc9Var2.setTypeface(bm.o());
        cc9Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(cc9Var2, o6f.q(-1, -2, 1.0f, xw7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        C0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        r1c.s(imageView22, p0c.Q5, k0cVar, mode2);
        cdf.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: ibb
            public final /* synthetic */ wbb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                wbb wbbVar = this.b;
                switch (b22) {
                    case 0:
                        wbbVar.dismiss();
                        break;
                    default:
                        yi2 yi2Var2 = wbbVar.z1;
                        yi2Var2.a(!yi2Var2.a.q, true);
                        wbbVar.u1 = yi2Var2.a.q ? wbbVar.v1 : 2666000L;
                        wbbVar.D0();
                        vbb vbbVar2 = wbbVar.t1;
                        if (vbbVar2 != null) {
                            vbbVar2.setMyPrivacy(wbbVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, o6f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.m1.addView(linearLayout, o6f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = pk7.u1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        r1c.X(textView, i122, k0cVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(sy3.m(bm.W2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, o6f.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        yi2 yi2Var2 = new yi2(21, k0cVar, context);
        this.z1 = yi2Var2;
        yi2Var2.b(p0c.b7, p0c.d7, p0c.e7);
        yi2Var2.setDrawUnchecked(true);
        yi2Var2.a(this.u1 == 2666000, false);
        if (vbbVar != null) {
        }
        yi2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        r1c.X(textView22, i122, k0cVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(wi6.M0(2131744527, null));
        i2 = nu9.i(context, 0);
        i2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        i2.addView(yi2Var2, o6f.t(21, 21, 16, 0, 0, 9, 0));
        i2.addView(textView22, o6f.r(-2, -2, 16));
        final byte b42 = 1;
        i2.setOnClickListener(new View.OnClickListener(this) { // from class: ibb
            public final /* synthetic */ wbb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                wbb wbbVar = this.b;
                switch (b22) {
                    case 0:
                        wbbVar.dismiss();
                        break;
                    default:
                        yi2 yi2Var22 = wbbVar.z1;
                        yi2Var22.a(!yi2Var22.a.q, true);
                        wbbVar.u1 = yi2Var22.a.q ? wbbVar.v1 : 2666000L;
                        wbbVar.D0();
                        vbb vbbVar2 = wbbVar.t1;
                        if (vbbVar2 != null) {
                            vbbVar2.setMyPrivacy(wbbVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        cdf.b(i2, 0.05f, 1.2f);
        int i142 = p0c.c6;
        tx9 W2 = p0c.W(p0c.u0(i142, k0cVar), 6, 6);
        n1c M32 = r1c.M(i142);
        i2.setBackground(W2);
        r1c.j(i2, W2, null, M32, k0cVar);
        if (!z2) {
            this.l1.addView(i2, o6f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        l61 l61Var2 = new l61(k0cVar, context, true);
        this.s1 = l61Var2;
        l61Var2.f();
        if (!z) {
        }
        this.l1.addView(l61Var2, o6f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        E0(0L);
        l61Var2.i(fbb.a1(false, wi6.a0(null, null, 2131744528, wi6.E(50L, ',')), this.I1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: kbb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j42;
                int i152 = i;
                pu0 g = pu0.g(i152);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, znc.h(i152).f());
                wbb wbbVar = wbb.this;
                g16 I = g16.I(wbbVar.b, k0cVar, wbbVar.q1);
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
                        long j52 = wbbVar.u1;
                        I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == znc.h(i152).e()), new mr2((Object) wbbVar, j42, z2, (byte) 2));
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
        ud6Var = new ud6(context2, k0cVar);
        ud6Var.setTextSize(1, 13.0f);
        r1c.X(ud6Var, p0c.t6, k0cVar);
        if (z2) {
        }
        i3 = 0;
        ud6Var.setText(bm.R2(wi6.M0(2131744526, r14), -1, 0, new gh1(context2, (byte) 21), r14));
        ud6Var.setGravity(17);
        r1c.G(ud6Var, p0c.e5, k0cVar);
        if (!z) {
        }
        this.l1.addView(ud6Var, o6f.t(-1, -2, 17, 14, 8, 14, 12));
        this.N = this.l1;
        dc4 dc4Var22 = new dc4(context2, 1, 2, (byte) 5);
        this.A1 = dc4Var22;
        ex4 ex4Var22 = dc4Var22.b;
        ex4Var22.z = p0c.Ok;
        ex4Var22.A = p0c.Pk;
        ex4Var22.b();
        dc4Var22.b.k = 1.0f;
        dc4Var22.setVisibility(4);
        dc4Var22.setPaused(true);
        this.c.addView(dc4Var22, o6f.c(150.0f, xw7.f2));
        this.o1.setValue(50);
        if (arrayList != null) {
        }
    }

    @Override // ry0
    public final boolean A() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final void A0(final w8b w8bVar) {
        tf9 tf9Var;
        View view;
        wf9 wf9Var;
        kf8 kf8Var;
        View view2;
        wf9 wf9Var2;
        tf9 tf9Var2;
        fc7 fc7Var;
        lbb lbbVar = this.o1;
        dc4 dc4Var = this.A1;
        fc7 fc7Var2 = this.B1;
        if (fc7Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof yd2) {
                wf9Var2 = ((yd2) view3).O;
                wf9Var2.getClass();
                tf9Var2 = wf9Var2.l("stars");
            } else if (view3 instanceof im1) {
                wf9Var2 = ((im1) view3).a0;
                wf9Var2.getClass();
                tf9Var2 = wf9Var2.l("stars");
            } else {
                wf9Var2 = null;
                tf9Var2 = null;
            }
            if (tf9Var2 == null && wf9Var2 != null) {
                ac7 s7 = this.L1.s7(fc7Var2);
                if (s7 != null && !s7.e.isEmpty()) {
                    ArrayList arrayList = s7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            fc7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        fc7Var = (fc7) obj;
                        xb7 e = s7.e(fc7Var);
                        if (e != null) {
                            int i2 = e.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (fc7Var != null) {
                        view3 = this.L1.K6(fc7Var.i1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof yd2) {
                    wf9Var2 = ((yd2) view3).O;
                    wf9Var2.getClass();
                    tf9Var2 = wf9Var2.l("stars");
                }
            }
            if (tf9Var2 == null) {
                return;
            }
            wf9Var = wf9Var2;
            tf9Var = tf9Var2;
            view = view3;
        } else {
            if (this.F1 == null) {
                return;
            }
            tf9Var = null;
            view = null;
            wf9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        lbbVar.getLocationInWindow(iArr);
        rectF.set(lbbVar.H.getBounds());
        rectF.inset(-bm.M(3.5f), -bm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        gbb gbbVar = new gbb(this, (byte) 2);
        dc4Var.b0 = gbbVar;
        if (dc4Var.a0) {
            dc4Var.b0 = null;
            gbbVar.run();
        }
        if (tf9Var != null) {
            tf9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        tf9 tf9Var3 = tf9Var;
        pg6[] pg6VarArr = new pg6[1];
        if (this.j1 && (kf8Var = this.F1) != null) {
            pg6VarArr[0] = kf8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final li7 li7Var = new li7((Object) this, (Object) pg6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) wf9Var, (Object) tf9Var3, (byte) 20);
        View view4 = view;
        li7Var.run();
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hbb
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                li7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                bm.Z1(floatValue, rectF4, rectF5, rectF6);
                wbb wbbVar = wbb.this;
                dc4 dc4Var2 = wbbVar.A1;
                dc4Var2.setTranslationX(rectF6.centerX() - (bm.M(150.0f) / 2.0f));
                dc4Var2.setTranslationY(rectF6.centerY() - (bm.M(150.0f) / 2.0f));
                float V1 = bm.V1(Math.max(rectF6.width() / bm.M(150.0f), rectF6.height() / bm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                dc4Var2.setScaleX(V1);
                dc4Var2.setScaleY(V1);
                ex4 ex4Var = dc4Var2.b;
                ex4Var.d = 360.0f * floatValue;
                ex4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    wbbVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                w8b w8bVar2 = w8bVar;
                if (w8bVar2 != null) {
                    w8bVar2.run();
                }
            }
        });
        this.N1.addListener(new obb(this, tf9Var3, view4, pg6VarArr, zArr, rectF2, w8bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new ci3((byte) 4));
        this.N1.start();
    }

    public final boolean B0() {
        if (!this.j1) {
            pu0 g = pu0.g(this.i1);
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

    public final void C0(boolean z) {
        FrameLayout frameLayout = this.p1;
        if ((frameLayout.getVisibility() == 0) != B0()) {
            frameLayout.setVisibility(B0() ? 0 : 8);
            if (z) {
                if (B0()) {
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

    public final void D0() {
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.p = 0.42f;
        long j = this.u1;
        mf0 mf0Var = this.r1;
        if (j == 2666000) {
            ad0Var.f(21);
            int i = p0c.W7;
            k0c k0cVar = this.h1;
            ad0Var.h(p0c.u0(i, k0cVar), p0c.u0(i, k0cVar));
            mf0Var.g(null, ad0Var);
            return;
        }
        int i2 = this.i1;
        if (j >= 0) {
            TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(this.u1));
            ad0Var.q(Z1);
            mf0Var.g(Z1, ad0Var);
        } else {
            TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-this.u1));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
        }
    }

    @Override // ry0
    public final void E() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.E();
        }
    }

    public final void E0(long j) {
        vbb vbbVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (vbbVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = znc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = qi3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        rbb rbbVar = new rbb();
                        rbbVar.a = z;
                        rbbVar.b = false;
                        rbbVar.c = n;
                        rbbVar.d = j6;
                        arrayList.add(rbbVar);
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
                rbb rbbVar2 = new rbb();
                rbbVar2.a = z2;
                rbbVar2.b = true;
                rbbVar2.c = e;
                rbbVar2.d = j7;
                arrayList.add(rbbVar2);
            }
            Collections.sort(arrayList, new jla((byte) 9));
            vbbVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // ry0
    public final boolean R(float f, float f2) {
        rf0 rf0Var = this.D1;
        if (f < rf0Var.getX() || f > rf0Var.getX() + rf0Var.getWidth() || f2 < rf0Var.getY() || f2 > rf0Var.getY() + rf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.T3) {
            C0(true);
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        Long D1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            fc7 fc7Var = this.B1;
            if (fc7Var != null && ((D1 = fc7Var.D1()) == null || D1.longValue() != this.u1)) {
                fc7Var.V5(this.u1);
                t8b b = t8b.b(fc7Var);
                TLMethod_messages_togglePaidReactionPrivacy tLMethod_messages_togglePaidReactionPrivacy = new TLMethod_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                pk7 u1 = pk7.u1(i);
                long j = b.a;
                int i2 = b.b;
                tLMethod_messages_togglePaidReactionPrivacy.peer = u1.l1(j);
                tLMethod_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.u1;
                if (j2 == 0) {
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = pk7.u1(i).l1(this.u1);
                }
                xw7.f(i).k(xw7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_togglePaidReactionPrivacy, new mca(this, (byte) 4));
            }
        }
        super.dismiss();
    }

    @Override // ry0
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.E1 || (u0 = p0c.u0(p0c.b5, this.h1)) == this.F0) {
                return;
            }
            this.F0 = u0;
            this.E1 = u0;
            u0(u0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.i1).b(this, xw7.T3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.i1).n(this, xw7.T3);
    }

    @Override // ry0
    public final void z(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        rf0 rf0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, (Property<rf0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, (Property<rf0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, (Property<rf0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }
}
