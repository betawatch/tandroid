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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class vib extends h01 implements r28 {
    public final nm6 A1;
    public final View B1;
    public final dl2 C1;
    public final vg4 D1;
    public final qh7 E1;
    public final ArrayList F1;
    public final dh0 G1;
    public int H1;
    public yk8 I1;
    public int J1;
    public dm6 K1;
    public final nr2[] L1;
    public boolean M1;
    public boolean N1;
    public wx1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final z6c k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final kib r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final yg0 u1;
    public final d81 v1;
    public final uib w1;
    public long x1;
    public long y1;
    public final sm6 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, z6c] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vib(Context context, final int i, final long j, wx1 wx1Var, qh7 qh7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final z6c z6cVar) {
        super(1, z6cVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        uib uibVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        tj6 tj6Var;
        int i2;
        this.L1 = new nr2[1];
        this.N1 = false;
        this.k1 = z6cVar;
        this.l1 = i;
        this.E1 = qh7Var;
        this.F1 = arrayList;
        this.m1 = z2;
        this.n1 = z;
        dh0 dh0Var = new dh0(i, z6cVar, context);
        this.G1 = dh0Var;
        dh0Var.setScaleX(0.6f);
        dh0Var.setScaleY(0.6f);
        dh0Var.setAlpha(0.0f);
        this.c.addView(dh0Var, eff.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        slf.a(dh0Var);
        dh0Var.setOnClickListener(new b10(context, z6cVar, (byte) 3));
        long e = yuc.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = im3.n(messageReactor3.peer_id);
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
            x = zfb.v(i, false).x(qh7Var);
            this.x1 = x;
        }
        this.y1 = x == 2666000 ? e : x;
        F(d7c.u0(d7c.b5, z6cVar));
        this.H1 = this.I0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.o1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        linearLayout2.addView(frameLayout, eff.o(-1, -2));
        this.r1 = new kib(this, context, z6cVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = cq7.w1(i).r4.N2.f();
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
        kib kibVar = this.r1;
        kibVar.i0 = iArr4;
        if (!z) {
            if (z2) {
                kibVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.q1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.p1.addView(linearLayout3, eff.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.s1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.t1 = frameLayout3;
            int M = cn.M(14.0f);
            int i9 = d7c.c5;
            ShapeDrawable Z = d7c.Z(M, d7c.u0(i9, z6cVar));
            b8c M2 = f8c.M(i9);
            frameLayout3.setBackground(Z);
            f8c.j(frameLayout3, Z, M2, null, z6cVar);
            yg0 yg0Var = new yg0(context);
            this.u1 = yg0Var;
            yg0Var.setRoundRadius(cn.M(14.0f));
            yg0Var.getImageReceiver().E0 = true;
            D0();
            frameLayout3.addView(yg0Var, eff.e(28, 28, v28.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = d7c.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            f8c.s(imageView, i10, z6cVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, eff.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, eff.e(52, 28, 17));
            frameLayout2.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, eff.q(-2, -1, 0.0f, v28.z1, 6, 4, 6, 0));
            slf.a(frameLayout2);
            fw0.g(i).o();
            wh9 wh9Var = new wh9(context, (byte) 3);
            int i11 = d7c.A6;
            f8c.X(wh9Var, i11, z6cVar);
            wh9Var.setTextSize(1, 20.0f);
            wh9Var.setGravity(17);
            wh9Var.setText(uo6.M0(2131744491, null));
            wh9Var.setTypeface(cn.o());
            wh9Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(wh9Var, eff.q(-1, -2, 1.0f, v28.D1, 2, 0, 2, 0));
            final byte b = 0;
            C0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            f8c.s(imageView2, d7c.Q5, z6cVar, mode);
            slf.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: hib
                public final /* synthetic */ vib b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    vib vibVar = this.b;
                    switch (b2) {
                        case 0:
                            vibVar.dismiss();
                            break;
                        default:
                            dl2 dl2Var = vibVar.C1;
                            dl2Var.a(!dl2Var.a.q, true);
                            vibVar.x1 = dl2Var.a.q ? vibVar.y1 : 2666000L;
                            vibVar.D0();
                            uib uibVar2 = vibVar.w1;
                            if (uibVar2 != null) {
                                uibVar2.setMyPrivacy(vibVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, eff.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.p1.addView(linearLayout, eff.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
            textView = new TextView(context);
            f8c.X(textView, i11, z6cVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = uo6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = uo6.a0(null, null, 2131744496, O0 == null ? "" : O0.title);
            }
            textView.setText(s24.m(cn.W2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, eff.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.w1 = null;
                this.B1 = null;
                uibVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new r3b(context, z6cVar), eff.t(-1, 30, 55, 0, 20, 0, 0));
                }
                uibVar = new uib(this, context, z2);
                this.w1 = uibVar;
                uibVar.setOnSenderClickListener(new cxc() { // from class: iib
                    @Override // cxc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e T = LaunchActivity.T();
                        if (T == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        vib vibVar = vib.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == yuc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            T.presentFragment(new lib(vibVar, bundle, z5));
                            vibVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            T.presentFragment(new mib(vibVar, bundle2, z5));
                        }
                        vibVar.dismiss();
                    }
                });
                this.o1.addView(uibVar, eff.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, v28.u1));
                View view = new View(context);
                this.B1 = view;
                f8c.h(d7c.X6, z6cVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.o1.addView(view, eff.n(1.0f / cn.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = d7c.d5;
                TextView b2 = eof.b(context, 20.0f, i12, true, z6cVar);
                b2.setGravity(17);
                b2.setText(uo6.M0(z ? 2131748430 : 2131748432, str));
                this.o1.addView(b2, eff.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = eof.b(context, 14.0f, i12, false, z6cVar);
                b3.setGravity(17);
                hd9.q(null, null, z ? 2131748431 : z4 ? 2131748433 : 2131748434, new Object[]{im3.k(yuc.w0, j)}, b3);
                this.o1.addView(b3, eff.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                sm6 sm6Var = new sm6();
                this.z1 = sm6Var;
                sm6Var.c = this.x1;
                sm6Var.g = 50L;
                sm6Var.e = true;
                nm6 nm6Var = new nm6(i, context, true);
                this.A1 = nm6Var;
                nm6Var.set(sm6Var);
                this.o1.addView(nm6Var, eff.t(-2, -2, 17, 32, 0, 32, 20));
            }
            dl2 dl2Var = new dl2(21, z6cVar, context);
            this.C1 = dl2Var;
            dl2Var.b(d7c.b7, d7c.d7, d7c.e7);
            dl2Var.setDrawUnchecked(true);
            dl2Var.a(this.x1 == 2666000, false);
            if (uibVar != null) {
                uibVar.setMyPrivacy(this.x1);
            }
            dl2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            f8c.X(textView2, i11, z6cVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(uo6.M0(2131744499, null));
            j3 = hd9.j(context, 0);
            j3.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
            j3.addView(dl2Var, eff.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, eff.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: hib
                public final /* synthetic */ vib b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    vib vibVar = this.b;
                    switch (b22) {
                        case 0:
                            vibVar.dismiss();
                            break;
                        default:
                            dl2 dl2Var2 = vibVar.C1;
                            dl2Var2.a(!dl2Var2.a.q, true);
                            vibVar.x1 = dl2Var2.a.q ? vibVar.y1 : 2666000L;
                            vibVar.D0();
                            uib uibVar2 = vibVar.w1;
                            if (uibVar2 != null) {
                                uibVar2.setMyPrivacy(vibVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            slf.b(j3, 0.05f, 1.2f);
            int i13 = d7c.c6;
            k3a W = d7c.W(d7c.u0(i13, z6cVar), 6, 6);
            b8c M3 = f8c.M(i13);
            j3.setBackground(W);
            f8c.j(j3, W, null, M3, z6cVar);
            if (!z2 && (z || messageReactor != null)) {
                this.o1.addView(j3, eff.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            d81 d81Var = new d81(z6cVar, context, true);
            this.v1 = d81Var;
            d81Var.f();
            if (!z) {
                if (z2) {
                    d81Var.setAlpha(0.5f);
                    d81Var.setEnabled(false);
                }
                E0(0L);
                d81Var.i(eib.h1(false, uo6.a0(null, null, 2131744500, uo6.E(50L, ',')), this.L1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    d81Var.setOnClickListener(new rgb(this, qh7Var, wx1Var, i, z2, context, z6cVar, j, O0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: jib
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j5;
                        int i14 = i;
                        fw0 g = fw0.g(i14);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, yuc.h(i14).f());
                        vib vibVar = vib.this;
                        d76 I = d76.I(vibVar.b, z6cVar, vibVar.t1);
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
                                    if (fh2.V(chat)) {
                                        j5 = -chat.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = vibVar.x1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == yuc.h(i14).e()), new ut2((Object) vibVar, j5, z2, (byte) 4));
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
                tj6Var = new tj6(context2, z6cVar);
                tj6Var.setTextSize(1, 13.0f);
                f8c.X(tj6Var, d7c.t6, z6cVar);
                if (z2 || z) {
                    i2 = 0;
                    tj6Var.setText(cn.R2(uo6.M0(2131744498, r14), -1, 0, new zi1(context2, (byte) 21), r14));
                } else {
                    tj6Var.setText(uo6.M0(2131748435, r14));
                    i2 = 0;
                }
                tj6Var.setGravity(17);
                f8c.G(tj6Var, d7c.e5, z6cVar);
                if (!z || z2) {
                    this.o1.addView(tj6Var, eff.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.Q = this.o1;
                vg4 vg4Var = new vg4(context2, 1, 2, (byte) 5);
                this.D1 = vg4Var;
                e25 e25Var = vg4Var.b;
                e25Var.z = d7c.Ok;
                e25Var.A = d7c.Pk;
                e25Var.b();
                vg4Var.b.k = 1.0f;
                vg4Var.setVisibility(4);
                vg4Var.setPaused(true);
                this.c.addView(vg4Var, eff.c(150.0f, v28.f2));
                this.r1.setValue(50);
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
                        this.r1.setStarsTop(j5 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.o1.addView(d81Var, eff.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            E0(0L);
            d81Var.i(eib.h1(false, uo6.a0(null, null, 2131744500, uo6.E(50L, ',')), this.L1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: jib
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j52;
                    int i142 = i;
                    fw0 g = fw0.g(i142);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, yuc.h(i142).f());
                    vib vibVar = vib.this;
                    d76 I = d76.I(vibVar.b, z6cVar, vibVar.t1);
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
                                if (fh2.V(chat)) {
                                    j52 = -chat.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = vibVar.x1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == yuc.h(i142).e()), new ut2((Object) vibVar, j52, z2, (byte) 4));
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
            tj6Var = new tj6(context2, z6cVar);
            tj6Var.setTextSize(1, 13.0f);
            f8c.X(tj6Var, d7c.t6, z6cVar);
            if (z2) {
            }
            i2 = 0;
            tj6Var.setText(cn.R2(uo6.M0(2131744498, r14), -1, 0, new zi1(context2, (byte) 21), r14));
            tj6Var.setGravity(17);
            f8c.G(tj6Var, d7c.e5, z6cVar);
            if (!z) {
            }
            this.o1.addView(tj6Var, eff.t(-1, -2, 17, 14, 8, 14, 12));
            this.Q = this.o1;
            vg4 vg4Var2 = new vg4(context2, 1, 2, (byte) 5);
            this.D1 = vg4Var2;
            e25 e25Var2 = vg4Var2.b;
            e25Var2.z = d7c.Ok;
            e25Var2.A = d7c.Pk;
            e25Var2.b();
            vg4Var2.b.k = 1.0f;
            vg4Var2.setVisibility(4);
            vg4Var2.setPaused(true);
            this.c.addView(vg4Var2, eff.c(150.0f, v28.f2));
            this.r1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.p1.addView(this.r1, eff.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.q1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.s1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.t1 = frameLayout32;
        int M4 = cn.M(14.0f);
        int i92 = d7c.c5;
        ShapeDrawable Z2 = d7c.Z(M4, d7c.u0(i92, z6cVar));
        b8c M22 = f8c.M(i92);
        frameLayout32.setBackground(Z2);
        f8c.j(frameLayout32, Z2, M22, null, z6cVar);
        yg0 yg0Var2 = new yg0(context);
        this.u1 = yg0Var2;
        yg0Var2.setRoundRadius(cn.M(14.0f));
        yg0Var2.getImageReceiver().E0 = true;
        D0();
        frameLayout32.addView(yg0Var2, eff.e(28, 28, v28.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = d7c.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView3, i102, z6cVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, eff.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, eff.e(52, 28, 17));
        frameLayout22.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, eff.q(-2, -1, 0.0f, v28.z1, 6, 4, 6, 0));
        slf.a(frameLayout22);
        fw0.g(i).o();
        wh9 wh9Var2 = new wh9(context, (byte) 3);
        int i112 = d7c.A6;
        f8c.X(wh9Var2, i112, z6cVar);
        wh9Var2.setTextSize(1, 20.0f);
        wh9Var2.setGravity(17);
        wh9Var2.setText(uo6.M0(2131744491, null));
        wh9Var2.setTypeface(cn.o());
        wh9Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(wh9Var2, eff.q(-1, -2, 1.0f, v28.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        C0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        f8c.s(imageView22, d7c.Q5, z6cVar, mode2);
        slf.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: hib
            public final /* synthetic */ vib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                vib vibVar = this.b;
                switch (b22) {
                    case 0:
                        vibVar.dismiss();
                        break;
                    default:
                        dl2 dl2Var2 = vibVar.C1;
                        dl2Var2.a(!dl2Var2.a.q, true);
                        vibVar.x1 = dl2Var2.a.q ? vibVar.y1 : 2666000L;
                        vibVar.D0();
                        uib uibVar2 = vibVar.w1;
                        if (uibVar2 != null) {
                            uibVar2.setMyPrivacy(vibVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, eff.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.p1.addView(linearLayout, eff.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat O02 = cq7.w1(i).O0(Long.valueOf(-j));
        textView = new TextView(context);
        f8c.X(textView, i112, z6cVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(s24.m(cn.W2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, eff.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        dl2 dl2Var2 = new dl2(21, z6cVar, context);
        this.C1 = dl2Var2;
        dl2Var2.b(d7c.b7, d7c.d7, d7c.e7);
        dl2Var2.setDrawUnchecked(true);
        dl2Var2.a(this.x1 == 2666000, false);
        if (uibVar != null) {
        }
        dl2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        f8c.X(textView22, i112, z6cVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(uo6.M0(2131744499, null));
        j3 = hd9.j(context, 0);
        j3.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        j3.addView(dl2Var2, eff.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, eff.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: hib
            public final /* synthetic */ vib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                vib vibVar = this.b;
                switch (b22) {
                    case 0:
                        vibVar.dismiss();
                        break;
                    default:
                        dl2 dl2Var22 = vibVar.C1;
                        dl2Var22.a(!dl2Var22.a.q, true);
                        vibVar.x1 = dl2Var22.a.q ? vibVar.y1 : 2666000L;
                        vibVar.D0();
                        uib uibVar2 = vibVar.w1;
                        if (uibVar2 != null) {
                            uibVar2.setMyPrivacy(vibVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        slf.b(j3, 0.05f, 1.2f);
        int i132 = d7c.c6;
        k3a W2 = d7c.W(d7c.u0(i132, z6cVar), 6, 6);
        b8c M32 = f8c.M(i132);
        j3.setBackground(W2);
        f8c.j(j3, W2, null, M32, z6cVar);
        if (!z2) {
            this.o1.addView(j3, eff.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        d81 d81Var2 = new d81(z6cVar, context, true);
        this.v1 = d81Var2;
        d81Var2.f();
        if (!z) {
        }
        this.o1.addView(d81Var2, eff.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        E0(0L);
        d81Var2.i(eib.h1(false, uo6.a0(null, null, 2131744500, uo6.E(50L, ',')), this.L1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: jib
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j52;
                int i142 = i;
                fw0 g = fw0.g(i142);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, yuc.h(i142).f());
                vib vibVar = vib.this;
                d76 I = d76.I(vibVar.b, z6cVar, vibVar.t1);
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
                            if (fh2.V(chat)) {
                                j52 = -chat.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = vibVar.x1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == yuc.h(i142).e()), new ut2((Object) vibVar, j52, z2, (byte) 4));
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
        tj6Var = new tj6(context2, z6cVar);
        tj6Var.setTextSize(1, 13.0f);
        f8c.X(tj6Var, d7c.t6, z6cVar);
        if (z2) {
        }
        i2 = 0;
        tj6Var.setText(cn.R2(uo6.M0(2131744498, r14), -1, 0, new zi1(context2, (byte) 21), r14));
        tj6Var.setGravity(17);
        f8c.G(tj6Var, d7c.e5, z6cVar);
        if (!z) {
        }
        this.o1.addView(tj6Var, eff.t(-1, -2, 17, 14, 8, 14, 12));
        this.Q = this.o1;
        vg4 vg4Var22 = new vg4(context2, 1, 2, (byte) 5);
        this.D1 = vg4Var22;
        e25 e25Var22 = vg4Var22.b;
        e25Var22.z = d7c.Ok;
        e25Var22.A = d7c.Pk;
        e25Var22.b();
        vg4Var22.b.k = 1.0f;
        vg4Var22.setVisibility(4);
        vg4Var22.setPaused(true);
        this.c.addView(vg4Var22, eff.c(150.0f, v28.f2));
        this.r1.setValue(50);
        if (arrayList != null) {
        }
    }

    @Override // h01
    public final boolean A() {
        if (this.r1.o0) {
            return false;
        }
        return this.e0;
    }

    public final void A0(final vfb vfbVar) {
        nl9 nl9Var;
        View view;
        ql9 ql9Var;
        yk8 yk8Var;
        View view2;
        ql9 ql9Var2;
        nl9 nl9Var2;
        qh7 qh7Var;
        kib kibVar = this.r1;
        vg4 vg4Var = this.D1;
        qh7 qh7Var2 = this.E1;
        if (qh7Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof dg2) {
                ql9Var2 = ((dg2) view3).R;
                ql9Var2.getClass();
                nl9Var2 = ql9Var2.l("stars");
            } else if (view3 instanceof do1) {
                ql9Var2 = ((do1) view3).d0;
                ql9Var2.getClass();
                nl9Var2 = ql9Var2.l("stars");
            } else {
                ql9Var2 = null;
                nl9Var2 = null;
            }
            if (nl9Var2 == null && ql9Var2 != null) {
                lh7 A7 = this.O1.A7(qh7Var2);
                if (A7 != null && !A7.e.isEmpty()) {
                    ArrayList arrayList = A7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            qh7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        qh7Var = (qh7) obj;
                        ih7 e = A7.e(qh7Var);
                        if (e != null) {
                            int i2 = e.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (qh7Var != null) {
                        view3 = this.O1.S6(qh7Var.i1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof dg2) {
                    ql9Var2 = ((dg2) view3).R;
                    ql9Var2.getClass();
                    nl9Var2 = ql9Var2.l("stars");
                }
            }
            if (nl9Var2 == null) {
                return;
            }
            ql9Var = ql9Var2;
            nl9Var = nl9Var2;
            view = view3;
        } else {
            if (this.I1 == null) {
                return;
            }
            nl9Var = null;
            view = null;
            ql9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        kibVar.getLocationInWindow(iArr);
        rectF.set(kibVar.K.getBounds());
        rectF.inset(-cn.M(3.5f), -cn.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        fib fibVar = new fib(this, (byte) 2);
        vg4Var.e0 = fibVar;
        if (vg4Var.d0) {
            vg4Var.e0 = null;
            fibVar.run();
        }
        if (nl9Var != null) {
            nl9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        nl9 nl9Var3 = nl9Var;
        nm6[] nm6VarArr = new nm6[1];
        if (this.m1 && (yk8Var = this.I1) != null) {
            nm6VarArr[0] = yk8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final xn7 xn7Var = new xn7((Object) this, (Object) nm6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) ql9Var, (Object) nl9Var3, (byte) 20);
        View view4 = view;
        xn7Var.run();
        vg4Var.setPaused(false);
        vg4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        vg4Var.setTranslationX(rectF3.centerX() - (cn.M(150.0f) / 2.0f));
        vg4Var.setTranslationY(rectF3.centerY() - (cn.M(150.0f) / 2.0f));
        vg4Var.setScaleX(rectF3.width() / cn.M(150.0f));
        vg4Var.setScaleY(rectF3.height() / cn.M(150.0f));
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gib
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                xn7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                cn.Z1(floatValue, rectF4, rectF5, rectF6);
                vib vibVar = vib.this;
                vg4 vg4Var2 = vibVar.D1;
                vg4Var2.setTranslationX(rectF6.centerX() - (cn.M(150.0f) / 2.0f));
                vg4Var2.setTranslationY(rectF6.centerY() - (cn.M(150.0f) / 2.0f));
                float V1 = cn.V1(Math.max(rectF6.width() / cn.M(150.0f), rectF6.height() / cn.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                vg4Var2.setScaleX(V1);
                vg4Var2.setScaleY(V1);
                e25 e25Var = vg4Var2.b;
                e25Var.d = 360.0f * floatValue;
                e25Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    vibVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                vfb vfbVar2 = vfbVar;
                if (vfbVar2 != null) {
                    vfbVar2.run();
                }
            }
        });
        this.Q1.addListener(new nib(this, nl9Var3, view4, nm6VarArr, zArr, rectF2, vfbVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new ul3((byte) 4));
        this.Q1.start();
    }

    public final boolean B0() {
        if (!this.m1) {
            fw0 g = fw0.g(this.l1);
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
                if ((obj instanceof TLRPC.Chat) && fh2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void C0(boolean z) {
        FrameLayout frameLayout = this.s1;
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
                TransitionManager.beginDelayedTransition(this.q1, changeBounds);
            }
        }
    }

    @Override // h01
    public final void D() {
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.D();
        }
    }

    public final void D0() {
        le0 le0Var = new le0((z6c) null);
        le0Var.p = 0.42f;
        long j = this.x1;
        yg0 yg0Var = this.u1;
        if (j == 2666000) {
            le0Var.f(21);
            int i = d7c.W7;
            z6c z6cVar = this.k1;
            le0Var.h(d7c.u0(i, z6cVar), d7c.u0(i, z6cVar));
            yg0Var.g(null, le0Var);
            return;
        }
        int i2 = this.l1;
        if (j >= 0) {
            TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(this.x1));
            le0Var.q(b2);
            yg0Var.g(b2, le0Var);
        } else {
            TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-this.x1));
            le0Var.p(O0);
            yg0Var.g(O0, le0Var);
        }
    }

    public final void E0(long j) {
        uib uibVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (uibVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = yuc.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = im3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        qib qibVar = new qib();
                        qibVar.a = z;
                        qibVar.b = false;
                        qibVar.c = n;
                        qibVar.d = j6;
                        arrayList.add(qibVar);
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
                qib qibVar2 = new qib();
                qibVar2.a = z2;
                qibVar2.b = true;
                qibVar2.c = e;
                qibVar2.d = j7;
                arrayList.add(qibVar2);
            }
            Collections.sort(arrayList, new zea((byte) 13));
            uibVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // h01
    public final boolean Q(float f, float f2) {
        dh0 dh0Var = this.G1;
        if (f < dh0Var.getX() || f > dh0Var.getX() + dh0Var.getWidth() || f2 < dh0Var.getY() || f2 > dh0Var.getY() + dh0Var.getHeight()) {
            return super.Q(f, f2);
        }
        return false;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.T3) {
            C0(true);
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        Long D1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            qh7 qh7Var = this.E1;
            if (qh7Var != null && ((D1 = qh7Var.D1()) == null || D1.longValue() != this.x1)) {
                qh7Var.X5(this.x1);
                sfb b = sfb.b(qh7Var);
                TLMethod_messages_togglePaidReactionPrivacy tLMethod_messages_togglePaidReactionPrivacy = new TLMethod_messages_togglePaidReactionPrivacy();
                int i = this.l1;
                cq7 w1 = cq7.w1(i);
                long j = b.a;
                int i2 = b.b;
                tLMethod_messages_togglePaidReactionPrivacy.peer = w1.n1(j);
                tLMethod_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = cq7.w1(i).n1(this.x1);
                }
                v28.f(i).k(v28.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_togglePaidReactionPrivacy, new aja(this, (byte) 4));
            }
        }
        super.dismiss();
    }

    @Override // h01
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.H0 >= 0 || this.I0 != this.H1 || (u0 = d7c.u0(d7c.b5, this.k1)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.H1 = u0;
            t0(u0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.l1).b(this, v28.T3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.l1).n(this, v28.T3);
    }

    @Override // h01
    public final void z(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        dh0 dh0Var = this.G1;
        arrayList.add(ObjectAnimator.ofFloat(dh0Var, (Property<dh0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(dh0Var, (Property<dh0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(dh0Var, (Property<dh0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }
}
