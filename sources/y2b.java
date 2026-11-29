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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y2b extends my0 implements kp7 {
    public final mb6 A1;
    public final hb6 B1;
    public final View C1;
    public final vh2 D1;
    public final la4 E1;
    public final s67 F1;
    public final ArrayList G1;
    public final if0 H1;
    public int I1;
    public k78 J1;
    public int K1;
    public xa6 L1;
    public final do2[] M1;
    public boolean N1;
    public boolean O1;
    public zv1 P1;
    public View Q1;
    public ValueAnimator R1;
    public final wqb l1;
    public final int m1;
    public final boolean n1;
    public final boolean o1;
    public final LinearLayout p1;
    public final FrameLayout q1;
    public final LinearLayout r1;
    public final n2b s1;
    public final FrameLayout t1;
    public final FrameLayout u1;
    public final df0 v1;
    public final c61 w1;
    public final x2b x1;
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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, wqb] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y2b(Context context, final int i, final long j, zv1 zv1Var, s67 s67Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final wqb wqbVar) {
        super(1, wqbVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        x2b x2bVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        n86 n86Var;
        int i2;
        this.M1 = new do2[1];
        this.O1 = false;
        this.l1 = wqbVar;
        this.m1 = i;
        this.F1 = s67Var;
        this.G1 = arrayList;
        this.n1 = z2;
        this.o1 = z;
        if0 if0Var = new if0(i, wqbVar, context);
        this.H1 = if0Var;
        if0Var.setScaleX(0.6f);
        if0Var.setScaleY(0.6f);
        if0Var.setAlpha(0.0f);
        this.c.addView(if0Var, dve.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        s1f.a(if0Var);
        if0Var.setOnClickListener(new kz(context, wqbVar, (byte) 3));
        long e = aec.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = fh3.n(messageReactor3.peer_id);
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
            this.y1 = x;
        } else {
            x = e0b.v(i, false).x(s67Var);
            this.y1 = x;
        }
        this.z1 = x == 2666000 ? e : x;
        K(brb.v0(brb.h5, wqbVar));
        this.I1 = this.H0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.p1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.q1 = frameLayout;
        linearLayout2.addView(frameLayout, dve.o(-1, -2));
        this.s1 = new n2b(this, context, wqbVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = ye7.t1(i).m4.G2.f();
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
        n2b n2bVar = this.s1;
        n2bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                n2bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.r1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.q1.addView(linearLayout3, dve.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.t1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.u1 = frameLayout3;
            int L = hm.L(14.0f);
            int i9 = brb.i5;
            ShapeDrawable b0 = brb.b0(L, brb.v0(i9, wqbVar));
            wrb M = asb.M(i9);
            frameLayout3.setBackground(b0);
            asb.j(frameLayout3, b0, M, null, wqbVar);
            df0 df0Var = new df0(context);
            this.v1 = df0Var;
            df0Var.setRoundRadius(hm.L(14.0f));
            df0Var.getImageReceiver().B0 = true;
            I0();
            frameLayout3.addView(df0Var, dve.e(28, 28, op7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = brb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            asb.s(imageView, i10, wqbVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, dve.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, dve.e(52, 28, 17));
            frameLayout2.setPadding(hm.L(8.0f), hm.L(4.0f), hm.L(8.0f), 0);
            linearLayout3.addView(frameLayout2, dve.q(-2, -1, 0.0f, op7.z1, 6, 4, 6, 0));
            s1f.a(frameLayout2);
            ku0.g(i).o();
            r39 r39Var = new r39(context, (byte) 3);
            int i11 = brb.G6;
            asb.X(r39Var, i11, wqbVar);
            r39Var.setTextSize(1, 20.0f);
            r39Var.setGravity(17);
            r39Var.setText(nd6.M0(2131744663, null));
            r39Var.setTypeface(hm.o());
            r39Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(r39Var, dve.q(-1, -2, 1.0f, op7.D1, 2, 0, 2, 0));
            final byte b = 0;
            H0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            asb.s(imageView2, brb.W5, wqbVar, mode);
            s1f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: k2b
                public final /* synthetic */ y2b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    y2b y2bVar = this.b;
                    switch (b2) {
                        case 0:
                            y2bVar.dismiss();
                            break;
                        default:
                            vh2 vh2Var = y2bVar.D1;
                            vh2Var.a(!vh2Var.a.q, true);
                            y2bVar.y1 = vh2Var.a.q ? y2bVar.z1 : 2666000L;
                            y2bVar.I0();
                            x2b x2bVar2 = y2bVar.x1;
                            if (x2bVar2 != null) {
                                x2bVar2.setMyPrivacy(y2bVar.y1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, dve.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.q1.addView(linearLayout, dve.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
            textView = new TextView(context);
            asb.X(textView, i11, wqbVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = nd6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = nd6.a0(null, null, 2131744668, N0 == null ? "" : N0.title);
            }
            textView.setText(uw3.m(hm.S2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, dve.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.x1 = null;
                this.C1 = null;
                x2bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new boa(context, wqbVar), dve.t(-1, 30, 55, 0, 20, 0, 0));
                }
                x2bVar = new x2b(this, context, z2);
                this.x1 = x2bVar;
                x2bVar.setOnSenderClickListener(new rfc() { // from class: l2b
                    @Override // rfc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        y2b y2bVar = y2b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == aec.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new o2b(y2bVar, bundle, z5));
                            y2bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new p2b(y2bVar, bundle2, z5));
                        }
                        y2bVar.dismiss();
                    }
                });
                this.p1.addView(x2bVar, dve.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, op7.u1));
                View view = new View(context);
                this.C1 = view;
                asb.h(brb.d7, wqbVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.p1.addView(view, dve.n(1.0f / hm.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = brb.j5;
                TextView b2 = k3f.b(context, 20.0f, i12, true, wqbVar);
                b2.setGravity(17);
                b2.setText(nd6.M0(z ? 2131748513 : 2131748515, str));
                this.p1.addView(b2, dve.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = k3f.b(context, 14.0f, i12, false, wqbVar);
                b3.setGravity(17);
                mk9.r(null, null, z ? 2131748514 : z4 ? 2131748516 : 2131748517, new Object[]{fh3.k(aec.t0, j)}, b3);
                this.p1.addView(b3, dve.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                mb6 mb6Var = new mb6();
                this.A1 = mb6Var;
                mb6Var.c = this.y1;
                mb6Var.g = 50L;
                mb6Var.e = true;
                hb6 hb6Var = new hb6(i, context, true);
                this.B1 = hb6Var;
                hb6Var.set(mb6Var);
                this.p1.addView(hb6Var, dve.t(-2, -2, 17, 32, 0, 32, 20));
            }
            vh2 vh2Var = new vh2(21, wqbVar, context);
            this.D1 = vh2Var;
            vh2Var.b(brb.h7, brb.j7, brb.k7);
            vh2Var.setDrawUnchecked(true);
            vh2Var.a(this.y1 == 2666000, false);
            if (x2bVar != null) {
                x2bVar.setMyPrivacy(this.y1);
            }
            vh2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            asb.X(textView2, i11, wqbVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(nd6.M0(2131744671, null));
            j3 = mk9.j(context, 0);
            j3.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(12.0f), hm.L(8.0f));
            j3.addView(vh2Var, dve.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, dve.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: k2b
                public final /* synthetic */ y2b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    y2b y2bVar = this.b;
                    switch (b22) {
                        case 0:
                            y2bVar.dismiss();
                            break;
                        default:
                            vh2 vh2Var2 = y2bVar.D1;
                            vh2Var2.a(!vh2Var2.a.q, true);
                            y2bVar.y1 = vh2Var2.a.q ? y2bVar.z1 : 2666000L;
                            y2bVar.I0();
                            x2b x2bVar2 = y2bVar.x1;
                            if (x2bVar2 != null) {
                                x2bVar2.setMyPrivacy(y2bVar.y1);
                                break;
                            }
                            break;
                    }
                }
            });
            s1f.b(j3, 0.05f, 1.2f);
            int i13 = brb.i6;
            hg0 Y = brb.Y(brb.v0(i13, wqbVar), 6, 6);
            wrb M2 = asb.M(i13);
            j3.setBackground(Y);
            asb.j(j3, Y, null, M2, wqbVar);
            if (!z2 && (z || messageReactor != null)) {
                this.p1.addView(j3, dve.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            c61 c61Var = new c61(wqbVar, context, true);
            this.w1 = c61Var;
            c61Var.f();
            if (!z) {
                if (z2) {
                    c61Var.setAlpha(0.5f);
                    c61Var.setEnabled(false);
                }
                J0(0L);
                c61Var.i(h2b.Z0(false, nd6.a0(null, null, 2131744672, nd6.E(50L, ',')), this.M1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    c61Var.setOnClickListener(new w0b(this, s67Var, zv1Var, i, z2, context, wqbVar, j, N0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: m2b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j5;
                        int i14 = i;
                        ku0 g = ku0.g(i14);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, aec.h(i14).f());
                        y2b y2bVar = y2b.this;
                        bw5 G = bw5.G(y2bVar.b, wqbVar, y2bVar.u1);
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
                                    if (de2.V(chat)) {
                                        j5 = -chat.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = y2bVar.y1;
                                G.f(tLObject, j5 == j6 || (j6 == 0 && j5 == aec.h(i14).e()), new jq2((Object) y2bVar, j5, z2, (byte) 2));
                            }
                            i15 = i16;
                        }
                        G.t = false;
                        G.e0 = true;
                        G.s = (short) 0;
                        G.W(5);
                        G.a0();
                    }
                });
                n86Var = new n86(context2, wqbVar);
                n86Var.setTextSize(1, 13.0f);
                asb.X(n86Var, brb.z6, wqbVar);
                if (z2 || z) {
                    i2 = 0;
                    n86Var.setText(hm.N2(nd6.M0(2131744670, r14), -1, 0, new xg1(context2, (byte) 21), r14));
                } else {
                    n86Var.setText(nd6.M0(2131748518, r14));
                    i2 = 0;
                }
                n86Var.setGravity(17);
                asb.G(n86Var, brb.k5, wqbVar);
                if (!z || z2) {
                    this.p1.addView(n86Var, dve.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.O = this.p1;
                la4 la4Var = new la4(context2, 1, 2, (byte) 5);
                this.E1 = la4Var;
                au4 au4Var = la4Var.b;
                au4Var.z = brb.Wk;
                au4Var.A = brb.Xk;
                au4Var.b();
                la4Var.b.k = 1.0f;
                la4Var.setVisibility(4);
                la4Var.setPaused(true);
                this.c.addView(la4Var, dve.c(150.0f, op7.f2));
                this.s1.setValue(50);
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
                        this.s1.setStarsTop(j5 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.p1.addView(c61Var, dve.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            J0(0L);
            c61Var.i(h2b.Z0(false, nd6.a0(null, null, 2131744672, nd6.E(50L, ',')), this.M1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: m2b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j52;
                    int i142 = i;
                    ku0 g = ku0.g(i142);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, aec.h(i142).f());
                    y2b y2bVar = y2b.this;
                    bw5 G = bw5.G(y2bVar.b, wqbVar, y2bVar.u1);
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
                                if (de2.V(chat)) {
                                    j52 = -chat.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = y2bVar.y1;
                            G.f(tLObject, j52 == j62 || (j62 == 0 && j52 == aec.h(i142).e()), new jq2((Object) y2bVar, j52, z2, (byte) 2));
                        }
                        i15 = i16;
                    }
                    G.t = false;
                    G.e0 = true;
                    G.s = (short) 0;
                    G.W(5);
                    G.a0();
                }
            });
            n86Var = new n86(context2, wqbVar);
            n86Var.setTextSize(1, 13.0f);
            asb.X(n86Var, brb.z6, wqbVar);
            if (z2) {
            }
            i2 = 0;
            n86Var.setText(hm.N2(nd6.M0(2131744670, r14), -1, 0, new xg1(context2, (byte) 21), r14));
            n86Var.setGravity(17);
            asb.G(n86Var, brb.k5, wqbVar);
            if (!z) {
            }
            this.p1.addView(n86Var, dve.t(-1, -2, 17, 14, 8, 14, 12));
            this.O = this.p1;
            la4 la4Var2 = new la4(context2, 1, 2, (byte) 5);
            this.E1 = la4Var2;
            au4 au4Var2 = la4Var2.b;
            au4Var2.z = brb.Wk;
            au4Var2.A = brb.Xk;
            au4Var2.b();
            la4Var2.b.k = 1.0f;
            la4Var2.setVisibility(4);
            la4Var2.setPaused(true);
            this.c.addView(la4Var2, dve.c(150.0f, op7.f2));
            this.s1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.q1.addView(this.s1, dve.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.r1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.t1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.u1 = frameLayout32;
        int L2 = hm.L(14.0f);
        int i92 = brb.i5;
        ShapeDrawable b02 = brb.b0(L2, brb.v0(i92, wqbVar));
        wrb M3 = asb.M(i92);
        frameLayout32.setBackground(b02);
        asb.j(frameLayout32, b02, M3, null, wqbVar);
        df0 df0Var2 = new df0(context);
        this.v1 = df0Var2;
        df0Var2.setRoundRadius(hm.L(14.0f));
        df0Var2.getImageReceiver().B0 = true;
        I0();
        frameLayout32.addView(df0Var2, dve.e(28, 28, op7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = brb.r5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        asb.s(imageView3, i102, wqbVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, dve.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, dve.e(52, 28, 17));
        frameLayout22.setPadding(hm.L(8.0f), hm.L(4.0f), hm.L(8.0f), 0);
        linearLayout32.addView(frameLayout22, dve.q(-2, -1, 0.0f, op7.z1, 6, 4, 6, 0));
        s1f.a(frameLayout22);
        ku0.g(i).o();
        r39 r39Var2 = new r39(context, (byte) 3);
        int i112 = brb.G6;
        asb.X(r39Var2, i112, wqbVar);
        r39Var2.setTextSize(1, 20.0f);
        r39Var2.setGravity(17);
        r39Var2.setText(nd6.M0(2131744663, null));
        r39Var2.setTypeface(hm.o());
        r39Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(r39Var2, dve.q(-1, -2, 1.0f, op7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        H0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        asb.s(imageView22, brb.W5, wqbVar, mode2);
        s1f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: k2b
            public final /* synthetic */ y2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                y2b y2bVar = this.b;
                switch (b22) {
                    case 0:
                        y2bVar.dismiss();
                        break;
                    default:
                        vh2 vh2Var2 = y2bVar.D1;
                        vh2Var2.a(!vh2Var2.a.q, true);
                        y2bVar.y1 = vh2Var2.a.q ? y2bVar.z1 : 2666000L;
                        y2bVar.I0();
                        x2b x2bVar2 = y2bVar.x1;
                        if (x2bVar2 != null) {
                            x2bVar2.setMyPrivacy(y2bVar.y1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, dve.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.q1.addView(linearLayout, dve.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat N02 = ye7.t1(i).N0(Long.valueOf(-j));
        textView = new TextView(context);
        asb.X(textView, i112, wqbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(uw3.m(hm.S2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, dve.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        vh2 vh2Var2 = new vh2(21, wqbVar, context);
        this.D1 = vh2Var2;
        vh2Var2.b(brb.h7, brb.j7, brb.k7);
        vh2Var2.setDrawUnchecked(true);
        vh2Var2.a(this.y1 == 2666000, false);
        if (x2bVar != null) {
        }
        vh2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        asb.X(textView22, i112, wqbVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(nd6.M0(2131744671, null));
        j3 = mk9.j(context, 0);
        j3.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(12.0f), hm.L(8.0f));
        j3.addView(vh2Var2, dve.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, dve.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: k2b
            public final /* synthetic */ y2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                y2b y2bVar = this.b;
                switch (b22) {
                    case 0:
                        y2bVar.dismiss();
                        break;
                    default:
                        vh2 vh2Var22 = y2bVar.D1;
                        vh2Var22.a(!vh2Var22.a.q, true);
                        y2bVar.y1 = vh2Var22.a.q ? y2bVar.z1 : 2666000L;
                        y2bVar.I0();
                        x2b x2bVar2 = y2bVar.x1;
                        if (x2bVar2 != null) {
                            x2bVar2.setMyPrivacy(y2bVar.y1);
                            break;
                        }
                        break;
                }
            }
        });
        s1f.b(j3, 0.05f, 1.2f);
        int i132 = brb.i6;
        hg0 Y2 = brb.Y(brb.v0(i132, wqbVar), 6, 6);
        wrb M22 = asb.M(i132);
        j3.setBackground(Y2);
        asb.j(j3, Y2, null, M22, wqbVar);
        if (!z2) {
            this.p1.addView(j3, dve.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        c61 c61Var2 = new c61(wqbVar, context, true);
        this.w1 = c61Var2;
        c61Var2.f();
        if (!z) {
        }
        this.p1.addView(c61Var2, dve.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        J0(0L);
        c61Var2.i(h2b.Z0(false, nd6.a0(null, null, 2131744672, nd6.E(50L, ',')), this.M1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: m2b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j52;
                int i142 = i;
                ku0 g = ku0.g(i142);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, aec.h(i142).f());
                y2b y2bVar = y2b.this;
                bw5 G = bw5.G(y2bVar.b, wqbVar, y2bVar.u1);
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
                            if (de2.V(chat)) {
                                j52 = -chat.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = y2bVar.y1;
                        G.f(tLObject, j52 == j62 || (j62 == 0 && j52 == aec.h(i142).e()), new jq2((Object) y2bVar, j52, z2, (byte) 2));
                    }
                    i15 = i16;
                }
                G.t = false;
                G.e0 = true;
                G.s = (short) 0;
                G.W(5);
                G.a0();
            }
        });
        n86Var = new n86(context2, wqbVar);
        n86Var.setTextSize(1, 13.0f);
        asb.X(n86Var, brb.z6, wqbVar);
        if (z2) {
        }
        i2 = 0;
        n86Var.setText(hm.N2(nd6.M0(2131744670, r14), -1, 0, new xg1(context2, (byte) 21), r14));
        n86Var.setGravity(17);
        asb.G(n86Var, brb.k5, wqbVar);
        if (!z) {
        }
        this.p1.addView(n86Var, dve.t(-1, -2, 17, 14, 8, 14, 12));
        this.O = this.p1;
        la4 la4Var22 = new la4(context2, 1, 2, (byte) 5);
        this.E1 = la4Var22;
        au4 au4Var22 = la4Var22.b;
        au4Var22.z = brb.Wk;
        au4Var22.A = brb.Xk;
        au4Var22.b();
        la4Var22.b.k = 1.0f;
        la4Var22.setVisibility(4);
        la4Var22.setPaused(true);
        this.c.addView(la4Var22, dve.c(150.0f, op7.f2));
        this.s1.setValue(50);
        if (arrayList != null) {
        }
    }

    @Override // my0
    public final void C(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        if0 if0Var = this.H1;
        arrayList.add(ObjectAnimator.ofFloat(if0Var, (Property<if0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(if0Var, (Property<if0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(if0Var, (Property<if0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    @Override // my0
    public final boolean D() {
        if (this.s1.l0) {
            return false;
        }
        return this.c0;
    }

    public final void F0(final a0b a0bVar) {
        j79 j79Var;
        View view;
        m79 m79Var;
        k78 k78Var;
        View view2;
        m79 m79Var2;
        j79 j79Var2;
        s67 s67Var;
        n2b n2bVar = this.s1;
        la4 la4Var = this.E1;
        s67 s67Var2 = this.F1;
        if (s67Var2 != null && (view2 = this.P1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.Q1;
            if (view3 instanceof bd2) {
                m79Var2 = ((bd2) view3).O;
                m79Var2.getClass();
                j79Var2 = m79Var2.l("stars");
            } else if (view3 instanceof dm1) {
                m79Var2 = ((dm1) view3).F0;
                m79Var2.getClass();
                j79Var2 = m79Var2.l("stars");
            } else {
                m79Var2 = null;
                j79Var2 = null;
            }
            if (j79Var2 == null && m79Var2 != null) {
                n67 v7 = this.P1.v7(s67Var2);
                if (v7 != null && !v7.e.isEmpty()) {
                    ArrayList arrayList = v7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            s67Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        s67Var = (s67) obj;
                        k67 d = v7.d(s67Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (s67Var != null) {
                        view3 = this.P1.L6(s67Var.e1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof bd2) {
                    m79Var2 = ((bd2) view3).O;
                    m79Var2.getClass();
                    j79Var2 = m79Var2.l("stars");
                }
            }
            if (j79Var2 == null) {
                return;
            }
            m79Var = m79Var2;
            j79Var = j79Var2;
            view = view3;
        } else {
            if (this.J1 == null) {
                return;
            }
            j79Var = null;
            view = null;
            m79Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        n2bVar.getLocationInWindow(iArr);
        rectF.set(n2bVar.H.getBounds());
        rectF.inset(-hm.L(3.5f), -hm.L(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        i2b i2bVar = new i2b(this, (byte) 2);
        la4Var.b0 = i2bVar;
        if (la4Var.a0) {
            la4Var.b0 = null;
            i2bVar.run();
        }
        if (j79Var != null) {
            j79Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        j79 j79Var3 = j79Var;
        hb6[] hb6VarArr = new hb6[1];
        if (this.n1 && (k78Var = this.J1) != null) {
            hb6VarArr[0] = k78Var.c(this.K1);
        }
        final RectF rectF2 = new RectF();
        final vc7 vc7Var = new vc7((Object) this, (Object) hb6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) m79Var, (Object) j79Var3, (byte) 21);
        View view4 = view;
        vc7Var.run();
        la4Var.setPaused(false);
        la4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        la4Var.setTranslationX(rectF3.centerX() - (hm.L(150.0f) / 2.0f));
        la4Var.setTranslationY(rectF3.centerY() - (hm.L(150.0f) / 2.0f));
        la4Var.setScaleX(rectF3.width() / hm.L(150.0f));
        la4Var.setScaleY(rectF3.height() / hm.L(150.0f));
        ValueAnimator valueAnimator = this.R1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.R1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j2b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                vc7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                hm.X1(rectF4, rectF5, floatValue, rectF6);
                y2b y2bVar = y2b.this;
                la4 la4Var2 = y2bVar.E1;
                la4Var2.setTranslationX(rectF6.centerX() - (hm.L(150.0f) / 2.0f));
                la4Var2.setTranslationY(rectF6.centerY() - (hm.L(150.0f) / 2.0f));
                float R1 = hm.R1(Math.max(rectF6.width() / hm.L(150.0f), rectF6.height() / hm.L(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                la4Var2.setScaleX(R1);
                la4Var2.setScaleY(R1);
                au4 au4Var = la4Var2.b;
                au4Var.d = 360.0f * floatValue;
                au4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    y2bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                a0b a0bVar2 = a0bVar;
                if (a0bVar2 != null) {
                    a0bVar2.run();
                }
            }
        });
        this.R1.addListener(new q2b(this, j79Var3, view4, hb6VarArr, zArr, rectF2, a0bVar));
        this.R1.setDuration(800L);
        this.R1.setInterpolator(new rg3((byte) 4));
        this.R1.start();
    }

    public final boolean G0() {
        if (!this.n1) {
            ku0 g = ku0.g(this.m1);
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
                if ((obj instanceof TLRPC.Chat) && de2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // my0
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
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.p = 0.42f;
        long j = this.y1;
        df0 df0Var = this.v1;
        if (j == 2666000) {
            rc0Var.f(21);
            int i = brb.c8;
            wqb wqbVar = this.l1;
            rc0Var.h(brb.v0(i, wqbVar), brb.v0(i, wqbVar));
            df0Var.g(null, rc0Var);
            return;
        }
        int i2 = this.m1;
        if (j >= 0) {
            TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(this.y1));
            rc0Var.q(Y1);
            df0Var.g(Y1, rc0Var);
        } else {
            TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-this.y1));
            rc0Var.p(N0);
            df0Var.g(N0, rc0Var);
        }
    }

    public final void J0(long j) {
        x2b x2bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.n1 || this.o1 || j <= 0) && (x2bVar = this.x1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = aec.h(this.m1).e();
            int i = 1;
            ArrayList arrayList2 = this.G1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = fh3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        t2b t2bVar = new t2b();
                        t2bVar.a = z;
                        t2bVar.b = false;
                        t2bVar.c = n;
                        t2bVar.d = j6;
                        arrayList.add(t2bVar);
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
                t2b t2bVar2 = new t2b();
                t2bVar2.a = z2;
                t2bVar2.b = true;
                t2bVar2.c = e;
                t2bVar2.d = j7;
                arrayList.add(t2bVar2);
            }
            Collections.sort(arrayList, new bqa((byte) 4));
            x2bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // my0
    public final boolean U(float f, float f2) {
        if0 if0Var = this.H1;
        if (f < if0Var.getX() || f > if0Var.getX() + if0Var.getWidth() || f2 < if0Var.getY() || f2 > if0Var.getY() + if0Var.getHeight()) {
            return super.U(f, f2);
        }
        return false;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.O3) {
            H0(true);
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        Long z1;
        if (!this.N1 && !this.O1) {
            this.O1 = true;
            s67 s67Var = this.F1;
            if (s67Var != null && ((z1 = s67Var.z1()) == null || z1.longValue() != this.y1)) {
                s67Var.I5(this.y1);
                xza b = xza.b(s67Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.m1;
                ye7 t1 = ye7.t1(i);
                long j = b.a;
                int i2 = b.b;
                tL_messages_togglePaidReactionPrivacy.peer = t1.k1(j);
                tL_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.y1;
                if (j2 == 0) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_togglePaidReactionPrivacy.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = ye7.t1(i).k1(this.y1);
                }
                op7.f(i).k(op7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.y1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new qs9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.m1).b(this, op7.O3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.m1).n(this, op7.O3);
    }

    @Override // my0
    public final void q0() {
        int v0;
        super.q0();
        try {
            if (this.G0 >= 0 || this.H0 != this.I1 || (v0 = brb.v0(brb.h5, this.l1)) == this.H0) {
                return;
            }
            this.H0 = v0;
            this.I1 = v0;
            y0(v0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
