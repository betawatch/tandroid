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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class whb extends jz0 implements r18 {
    public final hl6 A1;
    public final View B1;
    public final ck2 C1;
    public final tf4 D1;
    public final ug7 E1;
    public final ArrayList F1;
    public final cg0 G1;
    public int H1;
    public mk8 I1;
    public int J1;
    public wk6 K1;
    public final mq2[] L1;
    public boolean M1;
    public boolean N1;
    public zw1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final f6c k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final lhb r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final xf0 u1;
    public final f71 v1;
    public final vhb w1;
    public long x1;
    public long y1;
    public final ml6 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [f6c, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public whb(Context context, final int i, final long j, zw1 zw1Var, ug7 ug7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final f6c f6cVar) {
        super(1, f6cVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        vhb vhbVar;
        LinearLayout k;
        ?? r14;
        long j3;
        Context context2;
        mi6 mi6Var;
        int i2;
        this.L1 = new mq2[1];
        this.N1 = false;
        this.k1 = f6cVar;
        this.l1 = i;
        this.E1 = ug7Var;
        this.F1 = arrayList;
        this.m1 = z2;
        this.n1 = z;
        cg0 cg0Var = new cg0(i, f6cVar, context);
        this.G1 = cg0Var;
        cg0Var.setScaleX(0.6f);
        cg0Var.setScaleY(0.6f);
        cg0Var.setAlpha(0.0f);
        this.c.addView(cg0Var, zdf.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        nkf.a(cg0Var);
        cg0Var.setOnClickListener(new b00(context, f6cVar, (byte) 3));
        long e = ztc.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = gl3.n(messageReactor3.peer_id);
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
            this.x1 = x;
        } else {
            x = afb.v(i, false).x(ug7Var);
            this.x1 = x;
        }
        this.y1 = x == 2666000 ? e : x;
        E(j6c.u0(j6c.b5, f6cVar));
        this.H1 = this.I0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.o1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        linearLayout2.addView(frameLayout, zdf.o(-1, -2));
        this.r1 = new lhb(this, context, f6cVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = ep7.s1(i).q4.I2.f();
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
        lhb lhbVar = this.r1;
        lhbVar.i0 = iArr4;
        if (!z) {
            if (z2) {
                lhbVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.q1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.p1.addView(linearLayout3, zdf.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.s1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.t1 = frameLayout3;
            int M = cm.M(14.0f);
            int i9 = j6c.c5;
            ShapeDrawable Y = j6c.Y(M, j6c.u0(i9, f6cVar));
            i7c M2 = m7c.M(i9);
            frameLayout3.setBackground(Y);
            m7c.j(frameLayout3, Y, M2, null, f6cVar);
            xf0 xf0Var = new xf0(context);
            this.u1 = xf0Var;
            xf0Var.setRoundRadius(cm.M(14.0f));
            xf0Var.getImageReceiver().E0 = true;
            C0();
            frameLayout3.addView(xf0Var, zdf.e(28, 28, v18.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = j6c.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            m7c.s(imageView, i10, f6cVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, zdf.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, zdf.e(52, 28, 17));
            frameLayout2.setPadding(cm.M(8.0f), cm.M(4.0f), cm.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, zdf.q(-2, -1, 0.0f, v18.z1, 6, 4, 6, 0));
            nkf.a(frameLayout2);
            hv0.g(i).o();
            ch9 ch9Var = new ch9(context, (byte) 3);
            int i11 = j6c.A6;
            m7c.X(ch9Var, i11, f6cVar);
            ch9Var.setTextSize(1, 20.0f);
            ch9Var.setGravity(17);
            ch9Var.setText(on6.M0(2131744562, null));
            ch9Var.setTypeface(cm.o());
            ch9Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(ch9Var, zdf.q(-1, -2, 1.0f, v18.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            m7c.s(imageView2, j6c.Q5, f6cVar, mode);
            nkf.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: ihb
                public final /* synthetic */ whb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    whb whbVar = this.b;
                    switch (b2) {
                        case 0:
                            whbVar.dismiss();
                            break;
                        default:
                            ck2 ck2Var = whbVar.C1;
                            ck2Var.a(!ck2Var.a.q, true);
                            whbVar.x1 = ck2Var.a.q ? whbVar.y1 : 2666000L;
                            whbVar.C0();
                            vhb vhbVar2 = whbVar.w1;
                            if (vhbVar2 != null) {
                                vhbVar2.setMyPrivacy(whbVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, zdf.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.p1.addView(linearLayout, zdf.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            m7c.X(textView, i11, f6cVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = on6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = on6.a0(null, null, 2131744567, M0 == null ? "" : M0.title);
            }
            textView.setText(m14.m(cm.V2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, zdf.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.w1 = null;
                this.B1 = null;
                vhbVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new v2b(context, f6cVar), zdf.t(-1, 30, 55, 0, 20, 0, 0));
                }
                vhbVar = new vhb(this, context, z2);
                this.w1 = vhbVar;
                vhbVar.setOnSenderClickListener(new yvc() { // from class: jhb
                    @Override // yvc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        whb whbVar = whb.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == ztc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new mhb(whbVar, bundle, z5));
                            whbVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new nhb(whbVar, bundle2, z5));
                        }
                        whbVar.dismiss();
                    }
                });
                this.o1.addView(vhbVar, zdf.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, v18.u1));
                View view = new View(context);
                this.B1 = view;
                m7c.h(j6c.X6, f6cVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.o1.addView(view, zdf.n(1.0f / cm.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = j6c.d5;
                TextView b2 = ymf.b(context, 20.0f, i12, true, f6cVar);
                b2.setGravity(17);
                b2.setText(on6.M0(z ? 2131748473 : 2131748475, str));
                this.o1.addView(b2, zdf.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = ymf.b(context, 14.0f, i12, false, f6cVar);
                b3.setGravity(17);
                le9.r(null, null, z ? 2131748474 : z4 ? 2131748476 : 2131748477, new Object[]{gl3.k(ztc.w0, j)}, b3);
                this.o1.addView(b3, zdf.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                ml6 ml6Var = new ml6();
                this.z1 = ml6Var;
                ml6Var.c = this.x1;
                ml6Var.g = 50L;
                ml6Var.e = true;
                hl6 hl6Var = new hl6(i, context, true);
                this.A1 = hl6Var;
                hl6Var.set(ml6Var);
                this.o1.addView(hl6Var, zdf.t(-2, -2, 17, 32, 0, 32, 20));
            }
            ck2 ck2Var = new ck2(21, f6cVar, context);
            this.C1 = ck2Var;
            ck2Var.b(j6c.b7, j6c.d7, j6c.e7);
            ck2Var.setDrawUnchecked(true);
            ck2Var.a(this.x1 == 2666000, false);
            if (vhbVar != null) {
                vhbVar.setMyPrivacy(this.x1);
            }
            ck2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            m7c.X(textView2, i11, f6cVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(on6.M0(2131744570, null));
            k = le9.k(context, 0);
            k.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(12.0f), cm.M(8.0f));
            k.addView(ck2Var, zdf.t(21, 21, 16, 0, 0, 9, 0));
            k.addView(textView2, zdf.r(-2, -2, 16));
            final byte b4 = 1;
            k.setOnClickListener(new View.OnClickListener(this) { // from class: ihb
                public final /* synthetic */ whb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    whb whbVar = this.b;
                    switch (b22) {
                        case 0:
                            whbVar.dismiss();
                            break;
                        default:
                            ck2 ck2Var2 = whbVar.C1;
                            ck2Var2.a(!ck2Var2.a.q, true);
                            whbVar.x1 = ck2Var2.a.q ? whbVar.y1 : 2666000L;
                            whbVar.C0();
                            vhb vhbVar2 = whbVar.w1;
                            if (vhbVar2 != null) {
                                vhbVar2.setMyPrivacy(whbVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            nkf.b(k, 0.05f, 1.2f);
            int i13 = j6c.c6;
            w2a V = j6c.V(j6c.u0(i13, f6cVar), 6, 6);
            i7c M3 = m7c.M(i13);
            k.setBackground(V);
            m7c.j(k, V, null, M3, f6cVar);
            if (!z2 && (z || messageReactor != null)) {
                this.o1.addView(k, zdf.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            f71 f71Var = new f71(f6cVar, context, true);
            this.v1 = f71Var;
            f71Var.f();
            if (!z) {
                if (z2) {
                    f71Var.setAlpha(0.5f);
                    f71Var.setEnabled(false);
                }
                D0(0L);
                f71Var.i(fhb.h1(false, on6.a0(null, null, 2131744571, on6.E(50L, ',')), this.L1), true, true);
                if (z) {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                    f71Var.setOnClickListener(new sfb(this, ug7Var, zw1Var, i, z2, context, f6cVar, j, M0));
                } else {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: khb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j4;
                        int i14 = i;
                        hv0 g = hv0.g(i14);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, ztc.h(i14).f());
                        whb whbVar = whb.this;
                        y56 I = y56.I(whbVar.b, f6cVar, whbVar.t1);
                        int size2 = arrayList3.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            int i16 = i15 + 1;
                            TLObject tLObject = (TLObject) arrayList3.get(i15);
                            if (tLObject instanceof TLRPC.User) {
                                j4 = ((TLRPC.User) tLObject).id;
                            } else {
                                if (tLObject instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                    if (dg2.V(chat)) {
                                        j4 = -chat.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j4 != j) {
                                long j5 = whbVar.x1;
                                I.f(tLObject, j4 == j5 || (j5 == 0 && j4 == ztc.h(i14).e()), new ts2((Object) whbVar, j4, z2, (byte) 4));
                            }
                            i15 = i16;
                        }
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.Y(5);
                        I.c0();
                    }
                });
                mi6Var = new mi6(context2, f6cVar);
                mi6Var.setTextSize(1, 13.0f);
                m7c.X(mi6Var, j6c.t6, f6cVar);
                if (z2 || z) {
                    i2 = 0;
                    mi6Var.setText(cm.Q2(on6.M0(2131744569, r14), -1, 0, new di1(context2, (byte) 21), r14));
                } else {
                    mi6Var.setText(on6.M0(2131748478, r14));
                    i2 = 0;
                }
                mi6Var.setGravity(17);
                m7c.G(mi6Var, j6c.e5, f6cVar);
                if (!z || z2) {
                    this.o1.addView(mi6Var, zdf.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.Q = this.o1;
                tf4 tf4Var = new tf4(context2, 1, 2, (byte) 5);
                this.D1 = tf4Var;
                b15 b15Var = tf4Var.b;
                b15Var.z = j6c.Ok;
                b15Var.A = j6c.Pk;
                b15Var.b();
                tf4Var.b.k = 1.0f;
                tf4Var.setVisibility(4);
                tf4Var.setPaused(true);
                this.c.addView(tf4Var, zdf.c(150.0f, v18.f2));
                this.r1.setValue(50);
                if (arrayList != null) {
                    long j4 = j3;
                    for (int i14 = i2; i14 < arrayList.size(); i14++) {
                        long j5 = ((TLRPC.MessageReactor) arrayList.get(i14)).count;
                        if (j5 > j4) {
                            j4 = j5;
                        }
                    }
                    j4 = messageReactor != null ? j4 - messageReactor.count : j4;
                    if (j4 > j3) {
                        this.r1.setStarsTop(j4 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.o1.addView(f71Var, zdf.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            f71Var.i(fhb.h1(false, on6.a0(null, null, 2131744571, on6.E(50L, ',')), this.L1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: khb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j42;
                    int i142 = i;
                    hv0 g = hv0.g(i142);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, ztc.h(i142).f());
                    whb whbVar = whb.this;
                    y56 I = y56.I(whbVar.b, f6cVar, whbVar.t1);
                    int size2 = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        int i16 = i15 + 1;
                        TLObject tLObject = (TLObject) arrayList3.get(i15);
                        if (tLObject instanceof TLRPC.User) {
                            j42 = ((TLRPC.User) tLObject).id;
                        } else {
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (dg2.V(chat)) {
                                    j42 = -chat.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j42 != j) {
                            long j52 = whbVar.x1;
                            I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == ztc.h(i142).e()), new ts2((Object) whbVar, j42, z2, (byte) 4));
                        }
                        i15 = i16;
                    }
                    I.t = false;
                    I.q0 = true;
                    I.s = (short) 0;
                    I.Y(5);
                    I.c0();
                }
            });
            mi6Var = new mi6(context2, f6cVar);
            mi6Var.setTextSize(1, 13.0f);
            m7c.X(mi6Var, j6c.t6, f6cVar);
            if (z2) {
            }
            i2 = 0;
            mi6Var.setText(cm.Q2(on6.M0(2131744569, r14), -1, 0, new di1(context2, (byte) 21), r14));
            mi6Var.setGravity(17);
            m7c.G(mi6Var, j6c.e5, f6cVar);
            if (!z) {
            }
            this.o1.addView(mi6Var, zdf.t(-1, -2, 17, 14, 8, 14, 12));
            this.Q = this.o1;
            tf4 tf4Var2 = new tf4(context2, 1, 2, (byte) 5);
            this.D1 = tf4Var2;
            b15 b15Var2 = tf4Var2.b;
            b15Var2.z = j6c.Ok;
            b15Var2.A = j6c.Pk;
            b15Var2.b();
            tf4Var2.b.k = 1.0f;
            tf4Var2.setVisibility(4);
            tf4Var2.setPaused(true);
            this.c.addView(tf4Var2, zdf.c(150.0f, v18.f2));
            this.r1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.p1.addView(this.r1, zdf.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.q1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.s1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.t1 = frameLayout32;
        int M4 = cm.M(14.0f);
        int i92 = j6c.c5;
        ShapeDrawable Y2 = j6c.Y(M4, j6c.u0(i92, f6cVar));
        i7c M22 = m7c.M(i92);
        frameLayout32.setBackground(Y2);
        m7c.j(frameLayout32, Y2, M22, null, f6cVar);
        xf0 xf0Var2 = new xf0(context);
        this.u1 = xf0Var2;
        xf0Var2.setRoundRadius(cm.M(14.0f));
        xf0Var2.getImageReceiver().E0 = true;
        C0();
        frameLayout32.addView(xf0Var2, zdf.e(28, 28, v18.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = j6c.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        m7c.s(imageView3, i102, f6cVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, zdf.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, zdf.e(52, 28, 17));
        frameLayout22.setPadding(cm.M(8.0f), cm.M(4.0f), cm.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, zdf.q(-2, -1, 0.0f, v18.z1, 6, 4, 6, 0));
        nkf.a(frameLayout22);
        hv0.g(i).o();
        ch9 ch9Var2 = new ch9(context, (byte) 3);
        int i112 = j6c.A6;
        m7c.X(ch9Var2, i112, f6cVar);
        ch9Var2.setTextSize(1, 20.0f);
        ch9Var2.setGravity(17);
        ch9Var2.setText(on6.M0(2131744562, null));
        ch9Var2.setTypeface(cm.o());
        ch9Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(ch9Var2, zdf.q(-1, -2, 1.0f, v18.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        m7c.s(imageView22, j6c.Q5, f6cVar, mode2);
        nkf.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: ihb
            public final /* synthetic */ whb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                whb whbVar = this.b;
                switch (b22) {
                    case 0:
                        whbVar.dismiss();
                        break;
                    default:
                        ck2 ck2Var2 = whbVar.C1;
                        ck2Var2.a(!ck2Var2.a.q, true);
                        whbVar.x1 = ck2Var2.a.q ? whbVar.y1 : 2666000L;
                        whbVar.C0();
                        vhb vhbVar2 = whbVar.w1;
                        if (vhbVar2 != null) {
                            vhbVar2.setMyPrivacy(whbVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, zdf.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.p1.addView(linearLayout, zdf.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = ep7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        m7c.X(textView, i112, f6cVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(m14.m(cm.V2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, zdf.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        ck2 ck2Var2 = new ck2(21, f6cVar, context);
        this.C1 = ck2Var2;
        ck2Var2.b(j6c.b7, j6c.d7, j6c.e7);
        ck2Var2.setDrawUnchecked(true);
        ck2Var2.a(this.x1 == 2666000, false);
        if (vhbVar != null) {
        }
        ck2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        m7c.X(textView22, i112, f6cVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(on6.M0(2131744570, null));
        k = le9.k(context, 0);
        k.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(12.0f), cm.M(8.0f));
        k.addView(ck2Var2, zdf.t(21, 21, 16, 0, 0, 9, 0));
        k.addView(textView22, zdf.r(-2, -2, 16));
        final byte b42 = 1;
        k.setOnClickListener(new View.OnClickListener(this) { // from class: ihb
            public final /* synthetic */ whb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                whb whbVar = this.b;
                switch (b22) {
                    case 0:
                        whbVar.dismiss();
                        break;
                    default:
                        ck2 ck2Var22 = whbVar.C1;
                        ck2Var22.a(!ck2Var22.a.q, true);
                        whbVar.x1 = ck2Var22.a.q ? whbVar.y1 : 2666000L;
                        whbVar.C0();
                        vhb vhbVar2 = whbVar.w1;
                        if (vhbVar2 != null) {
                            vhbVar2.setMyPrivacy(whbVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        nkf.b(k, 0.05f, 1.2f);
        int i132 = j6c.c6;
        w2a V2 = j6c.V(j6c.u0(i132, f6cVar), 6, 6);
        i7c M32 = m7c.M(i132);
        k.setBackground(V2);
        m7c.j(k, V2, null, M32, f6cVar);
        if (!z2) {
            this.o1.addView(k, zdf.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        f71 f71Var2 = new f71(f6cVar, context, true);
        this.v1 = f71Var2;
        f71Var2.f();
        if (!z) {
        }
        this.o1.addView(f71Var2, zdf.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        f71Var2.i(fhb.h1(false, on6.a0(null, null, 2131744571, on6.E(50L, ',')), this.L1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: khb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j42;
                int i142 = i;
                hv0 g = hv0.g(i142);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, ztc.h(i142).f());
                whb whbVar = whb.this;
                y56 I = y56.I(whbVar.b, f6cVar, whbVar.t1);
                int size2 = arrayList3.size();
                int i15 = 0;
                while (i15 < size2) {
                    int i16 = i15 + 1;
                    TLObject tLObject = (TLObject) arrayList3.get(i15);
                    if (tLObject instanceof TLRPC.User) {
                        j42 = ((TLRPC.User) tLObject).id;
                    } else {
                        if (tLObject instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            if (dg2.V(chat)) {
                                j42 = -chat.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j42 != j) {
                        long j52 = whbVar.x1;
                        I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == ztc.h(i142).e()), new ts2((Object) whbVar, j42, z2, (byte) 4));
                    }
                    i15 = i16;
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.Y(5);
                I.c0();
            }
        });
        mi6Var = new mi6(context2, f6cVar);
        mi6Var.setTextSize(1, 13.0f);
        m7c.X(mi6Var, j6c.t6, f6cVar);
        if (z2) {
        }
        i2 = 0;
        mi6Var.setText(cm.Q2(on6.M0(2131744569, r14), -1, 0, new di1(context2, (byte) 21), r14));
        mi6Var.setGravity(17);
        m7c.G(mi6Var, j6c.e5, f6cVar);
        if (!z) {
        }
        this.o1.addView(mi6Var, zdf.t(-1, -2, 17, 14, 8, 14, 12));
        this.Q = this.o1;
        tf4 tf4Var22 = new tf4(context2, 1, 2, (byte) 5);
        this.D1 = tf4Var22;
        b15 b15Var22 = tf4Var22.b;
        b15Var22.z = j6c.Ok;
        b15Var22.A = j6c.Pk;
        b15Var22.b();
        tf4Var22.b.k = 1.0f;
        tf4Var22.setVisibility(4);
        tf4Var22.setPaused(true);
        this.c.addView(tf4Var22, zdf.c(150.0f, v18.f2));
        this.r1.setValue(50);
        if (arrayList != null) {
        }
    }

    public final boolean A0() {
        if (!this.m1) {
            hv0 g = hv0.g(this.l1);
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
                if ((obj instanceof TLRPC.Chat) && dg2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void B0(boolean z) {
        FrameLayout frameLayout = this.s1;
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
                TransitionManager.beginDelayedTransition(this.q1, changeBounds);
            }
        }
    }

    @Override // jz0
    public final void C() {
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.C();
        }
    }

    public final void C0() {
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.p = 0.42f;
        long j = this.x1;
        xf0 xf0Var = this.u1;
        if (j == 2666000) {
            ld0Var.f(21);
            int i = j6c.W7;
            f6c f6cVar = this.k1;
            ld0Var.h(j6c.u0(i, f6cVar), j6c.u0(i, f6cVar));
            xf0Var.g(null, ld0Var);
            return;
        }
        int i2 = this.l1;
        if (j >= 0) {
            TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(this.x1));
            ld0Var.q(X1);
            xf0Var.g(X1, ld0Var);
        } else {
            TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-this.x1));
            ld0Var.p(M0);
            xf0Var.g(M0, ld0Var);
        }
    }

    public final void D0(long j) {
        vhb vhbVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (vhbVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = ztc.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = gl3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        rhb rhbVar = new rhb();
                        rhbVar.a = z;
                        rhbVar.b = false;
                        rhbVar.c = n;
                        rhbVar.d = j6;
                        arrayList.add(rhbVar);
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
                boolean z2 = this.x1 == 2666000;
                rhb rhbVar2 = new rhb();
                rhbVar2.a = z2;
                rhbVar2.b = true;
                rhbVar2.c = e;
                rhbVar2.d = j7;
                arrayList.add(rhbVar2);
            }
            Collections.sort(arrayList, new lfa((byte) 11));
            vhbVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // jz0
    public final boolean P(float f, float f2) {
        cg0 cg0Var = this.G1;
        if (f < cg0Var.getX() || f > cg0Var.getX() + cg0Var.getWidth() || f2 < cg0Var.getY() || f2 > cg0Var.getY() + cg0Var.getHeight()) {
            return super.P(f, f2);
        }
        return false;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.Q3) {
            B0(true);
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        Long A1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            ug7 ug7Var = this.E1;
            if (ug7Var != null && ((A1 = ug7Var.A1()) == null || A1.longValue() != this.x1)) {
                ug7Var.Q5(this.x1);
                teb b = teb.b(ug7Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.l1;
                ep7 s1 = ep7.s1(i);
                long j = b.a;
                int i2 = b.b;
                tL_messages_togglePaidReactionPrivacy.peer = s1.j1(j);
                tL_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_togglePaidReactionPrivacy.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = ep7.s1(i).j1(this.x1);
                }
                v18.f(i).k(v18.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new u2a(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override // jz0
    public final void k0() {
        int u0;
        super.k0();
        try {
            if (this.H0 >= 0 || this.I0 != this.H1 || (u0 = j6c.u0(j6c.b5, this.k1)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.H1 = u0;
            s0(u0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.l1).b(this, v18.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.l1).n(this, v18.Q3);
    }

    @Override // jz0
    public final void y(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        cg0 cg0Var = this.G1;
        arrayList.add(ObjectAnimator.ofFloat(cg0Var, (Property<cg0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(cg0Var, (Property<cg0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(cg0Var, (Property<cg0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    public final void y0(final web webVar) {
        tk9 tk9Var;
        View view;
        wk9 wk9Var;
        mk8 mk8Var;
        View view2;
        wk9 wk9Var2;
        tk9 tk9Var2;
        ug7 ug7Var;
        lhb lhbVar = this.r1;
        tf4 tf4Var = this.D1;
        ug7 ug7Var2 = this.E1;
        if (ug7Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof bf2) {
                wk9Var2 = ((bf2) view3).R;
                wk9Var2.getClass();
                tk9Var2 = wk9Var2.l("stars");
            } else if (view3 instanceof hn1) {
                wk9Var2 = ((hn1) view3).d0;
                wk9Var2.getClass();
                tk9Var2 = wk9Var2.l("stars");
            } else {
                wk9Var2 = null;
                tk9Var2 = null;
            }
            if (tk9Var2 == null && wk9Var2 != null) {
                pg7 y7 = this.O1.y7(ug7Var2);
                if (y7 != null && !y7.e.isEmpty()) {
                    ArrayList arrayList = y7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            ug7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        ug7Var = (ug7) obj;
                        mg7 d = y7.d(ug7Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (ug7Var != null) {
                        view3 = this.O1.R6(ug7Var.f1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof bf2) {
                    wk9Var2 = ((bf2) view3).R;
                    wk9Var2.getClass();
                    tk9Var2 = wk9Var2.l("stars");
                }
            }
            if (tk9Var2 == null) {
                return;
            }
            wk9Var = wk9Var2;
            tk9Var = tk9Var2;
            view = view3;
        } else {
            if (this.I1 == null) {
                return;
            }
            tk9Var = null;
            view = null;
            wk9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        lhbVar.getLocationInWindow(iArr);
        rectF.set(lhbVar.K.getBounds());
        rectF.inset(-cm.M(3.5f), -cm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        ghb ghbVar = new ghb(this, (byte) 2);
        tf4Var.e0 = ghbVar;
        if (tf4Var.d0) {
            tf4Var.e0 = null;
            ghbVar.run();
        }
        if (tk9Var != null) {
            tk9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        tk9 tk9Var3 = tk9Var;
        hl6[] hl6VarArr = new hl6[1];
        if (this.m1 && (mk8Var = this.I1) != null) {
            hl6VarArr[0] = mk8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final wm7 wm7Var = new wm7((Object) this, (Object) hl6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) wk9Var, (Object) tk9Var3, (byte) 21);
        View view4 = view;
        wm7Var.run();
        tf4Var.setPaused(false);
        tf4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        tf4Var.setTranslationX(rectF3.centerX() - (cm.M(150.0f) / 2.0f));
        tf4Var.setTranslationY(rectF3.centerY() - (cm.M(150.0f) / 2.0f));
        tf4Var.setScaleX(rectF3.width() / cm.M(150.0f));
        tf4Var.setScaleY(rectF3.height() / cm.M(150.0f));
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hhb
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                wm7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                cm.Y1(floatValue, rectF4, rectF5, rectF6);
                whb whbVar = whb.this;
                tf4 tf4Var2 = whbVar.D1;
                tf4Var2.setTranslationX(rectF6.centerX() - (cm.M(150.0f) / 2.0f));
                tf4Var2.setTranslationY(rectF6.centerY() - (cm.M(150.0f) / 2.0f));
                float U1 = cm.U1(Math.max(rectF6.width() / cm.M(150.0f), rectF6.height() / cm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                tf4Var2.setScaleX(U1);
                tf4Var2.setScaleY(U1);
                b15 b15Var = tf4Var2.b;
                b15Var.d = 360.0f * floatValue;
                b15Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    whbVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                web webVar2 = webVar;
                if (webVar2 != null) {
                    webVar2.run();
                }
            }
        });
        this.Q1.addListener(new ohb(this, tk9Var3, view4, hl6VarArr, zArr, rectF2, webVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new sk3((byte) 4));
        this.Q1.start();
    }

    @Override // jz0
    public final boolean z() {
        if (this.r1.o0) {
            return false;
        }
        return this.e0;
    }
}
