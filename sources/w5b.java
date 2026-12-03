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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class w5b extends ly0 implements as7 {
    public final jb4 A1;
    public final u87 B1;
    public final ArrayList C1;
    public final gf0 D1;
    public int E1;
    public ba8 F1;
    public int G1;
    public zc6 H1;
    public final no2[] I1;
    public boolean J1;
    public boolean K1;
    public cw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final stb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final l5b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final bf0 r1;
    public final b61 s1;
    public final v5b t1;
    public long u1;
    public long v1;
    public final od6 w1;
    public final jd6 x1;
    public final View y1;
    public final ei2 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, stb] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w5b(Context context, final int i, final long j, cw1 cw1Var, u87 u87Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final stb stbVar) {
        super(1, stbVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        v5b v5bVar;
        LinearLayout i2;
        ?? r14;
        long j3;
        Context context2;
        oa6 oa6Var;
        int i3;
        this.I1 = new no2[1];
        this.K1 = false;
        this.h1 = stbVar;
        this.i1 = i;
        this.B1 = u87Var;
        this.C1 = arrayList;
        this.j1 = z2;
        this.k1 = z;
        gf0 gf0Var = new gf0(i, stbVar, context);
        this.D1 = gf0Var;
        gf0Var.setScaleX(0.6f);
        gf0Var.setScaleY(0.6f);
        gf0Var.setAlpha(0.0f);
        this.c.addView(gf0Var, sye.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        d5f.a(gf0Var);
        gf0Var.setOnClickListener(new kz(context, stbVar, (byte) 3));
        long e = ygc.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = vh3.n(messageReactor3.peer_id);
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
            x = c3b.v(i, false).x(u87Var);
            this.u1 = x;
        }
        this.v1 = x == 2666000 ? e : x;
        H(wtb.v0(wtb.h5, stbVar));
        this.E1 = this.F0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.l1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        linearLayout2.addView(frameLayout, sye.o(-1, -2));
        this.o1 = new l5b(this, context, stbVar, z2, i);
        int i6 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = ah7.s1(i).n4.I2.f();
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
        l5b l5bVar = this.o1;
        l5bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                l5bVar.setAlpha(0.5f);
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
            int M = pl.M(14.0f);
            int i10 = wtb.i5;
            ShapeDrawable b0 = wtb.b0(M, wtb.v0(i10, stbVar));
            qub M2 = uub.M(i10);
            frameLayout3.setBackground(b0);
            uub.j(frameLayout3, b0, M2, null, stbVar);
            bf0 bf0Var = new bf0(context);
            this.r1 = bf0Var;
            bf0Var.setRoundRadius(pl.M(14.0f));
            bf0Var.getImageReceiver().B0 = true;
            C0();
            frameLayout3.addView(bf0Var, sye.e(28, 28, es7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i11 = wtb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            uub.s(imageView, i11, stbVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, sye.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, sye.e(52, 28, 17));
            frameLayout2.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, sye.q(-2, -1, 0.0f, es7.z1, 6, 4, 6, 0));
            d5f.a(frameLayout2);
            ju0.g(i).o();
            m69 m69Var = new m69(context, (byte) 3);
            int i12 = wtb.G6;
            uub.X(m69Var, i12, stbVar);
            m69Var.setTextSize(1, 20.0f);
            m69Var.setGravity(17);
            m69Var.setText(qf6.M0(2131744678, null));
            m69Var.setTypeface(pl.o());
            m69Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(m69Var, sye.q(-1, -2, 1.0f, es7.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            uub.s(imageView2, wtb.W5, stbVar, mode);
            d5f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: i5b
                public final /* synthetic */ w5b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    w5b w5bVar = this.b;
                    switch (b2) {
                        case 0:
                            w5bVar.dismiss();
                            break;
                        default:
                            ei2 ei2Var = w5bVar.z1;
                            ei2Var.a(!ei2Var.a.q, true);
                            w5bVar.u1 = ei2Var.a.q ? w5bVar.v1 : 2666000L;
                            w5bVar.C0();
                            v5b v5bVar2 = w5bVar.t1;
                            if (v5bVar2 != null) {
                                v5bVar2.setMyPrivacy(w5bVar.u1);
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
            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            uub.X(textView, i12, stbVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = qf6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = qf6.a0(null, null, 2131744683, M0 == null ? "" : M0.title);
            }
            textView.setText(tx3.m(pl.U2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, sye.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.t1 = null;
                this.y1 = null;
                v5bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new xqa(context, stbVar), sye.t(-1, 30, 55, 0, 20, 0, 0));
                }
                v5bVar = new v5b(this, context, z2);
                this.t1 = v5bVar;
                v5bVar.setOnSenderClickListener(new qic() { // from class: j5b
                    @Override // qic
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        w5b w5bVar = w5b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == ygc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new m5b(w5bVar, bundle, z5));
                            w5bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new n5b(w5bVar, bundle2, z5));
                        }
                        w5bVar.dismiss();
                    }
                });
                this.l1.addView(v5bVar, sye.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, es7.u1));
                View view = new View(context);
                this.y1 = view;
                uub.h(wtb.d7, stbVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.l1.addView(view, sye.n(1.0f / pl.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i13 = wtb.j5;
                TextView b2 = t6f.b(context, 20.0f, i13, true, stbVar);
                b2.setGravity(17);
                b2.setText(qf6.M0(z ? 2131748534 : 2131748536, str));
                this.l1.addView(b2, sye.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = t6f.b(context, 14.0f, i13, false, stbVar);
                b3.setGravity(17);
                ep9.q(null, null, z ? 2131748535 : z4 ? 2131748537 : 2131748538, new Object[]{vh3.k(ygc.t0, j)}, b3);
                this.l1.addView(b3, sye.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                od6 od6Var = new od6();
                this.w1 = od6Var;
                od6Var.c = this.u1;
                od6Var.g = 50L;
                od6Var.e = true;
                jd6 jd6Var = new jd6(i, context, true);
                this.x1 = jd6Var;
                jd6Var.set(od6Var);
                this.l1.addView(jd6Var, sye.t(-2, -2, 17, 32, 0, 32, 20));
            }
            ei2 ei2Var = new ei2(21, stbVar, context);
            this.z1 = ei2Var;
            ei2Var.b(wtb.h7, wtb.j7, wtb.k7);
            ei2Var.setDrawUnchecked(true);
            ei2Var.a(this.u1 == 2666000, false);
            if (v5bVar != null) {
                v5bVar.setMyPrivacy(this.u1);
            }
            ei2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            uub.X(textView2, i12, stbVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(qf6.M0(2131744686, null));
            i2 = ep9.i(context, 0);
            i2.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
            i2.addView(ei2Var, sye.t(21, 21, 16, 0, 0, 9, 0));
            i2.addView(textView2, sye.r(-2, -2, 16));
            final byte b4 = 1;
            i2.setOnClickListener(new View.OnClickListener(this) { // from class: i5b
                public final /* synthetic */ w5b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    w5b w5bVar = this.b;
                    switch (b22) {
                        case 0:
                            w5bVar.dismiss();
                            break;
                        default:
                            ei2 ei2Var2 = w5bVar.z1;
                            ei2Var2.a(!ei2Var2.a.q, true);
                            w5bVar.u1 = ei2Var2.a.q ? w5bVar.v1 : 2666000L;
                            w5bVar.C0();
                            v5b v5bVar2 = w5bVar.t1;
                            if (v5bVar2 != null) {
                                v5bVar2.setMyPrivacy(w5bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            d5f.b(i2, 0.05f, 1.2f);
            int i14 = wtb.i6;
            fg0 Y = wtb.Y(wtb.v0(i14, stbVar), 6, 6);
            qub M3 = uub.M(i14);
            i2.setBackground(Y);
            uub.j(i2, Y, null, M3, stbVar);
            if (!z2 && (z || messageReactor != null)) {
                this.l1.addView(i2, sye.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            b61 b61Var = new b61(stbVar, context, true);
            this.s1 = b61Var;
            b61Var.f();
            if (!z) {
                if (z2) {
                    b61Var.setAlpha(0.5f);
                    b61Var.setEnabled(false);
                }
                D0(0L);
                b61Var.i(f5b.Z0(false, qf6.a0(null, null, 2131744687, qf6.E(50L, ',')), this.I1), true, true);
                if (z) {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                    b61Var.setOnClickListener(new u3b(this, u87Var, cw1Var, i, z2, context, stbVar, j, M0));
                } else {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: k5b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j4;
                        int i15 = i;
                        ju0 g = ju0.g(i15);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, ygc.h(i15).f());
                        w5b w5bVar = w5b.this;
                        dy5 I = dy5.I(w5bVar.b, stbVar, w5bVar.q1);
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
                                    if (oe2.V(chat)) {
                                        j4 = -chat.id;
                                    }
                                }
                                i16 = i17;
                            }
                            if (j4 != j) {
                                long j5 = w5bVar.u1;
                                I.f(tLObject, j4 == j5 || (j5 == 0 && j4 == ygc.h(i15).e()), new uq2((Object) w5bVar, j4, z2, (byte) 2));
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
                oa6Var = new oa6(context2, stbVar);
                oa6Var.setTextSize(1, 13.0f);
                uub.X(oa6Var, wtb.z6, stbVar);
                if (z2 || z) {
                    i3 = 0;
                    oa6Var.setText(pl.P2(qf6.M0(2131744685, r14), -1, 0, new zg1(context2, (byte) 21), r14));
                } else {
                    oa6Var.setText(qf6.M0(2131748539, r14));
                    i3 = 0;
                }
                oa6Var.setGravity(17);
                uub.G(oa6Var, wtb.k5, stbVar);
                if (!z || z2) {
                    this.l1.addView(oa6Var, sye.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.N = this.l1;
                jb4 jb4Var = new jb4(context2, 1, 2, (byte) 5);
                this.A1 = jb4Var;
                rv4 rv4Var = jb4Var.b;
                rv4Var.z = wtb.Wk;
                rv4Var.A = wtb.Xk;
                rv4Var.b();
                jb4Var.b.k = 1.0f;
                jb4Var.setVisibility(4);
                jb4Var.setPaused(true);
                this.c.addView(jb4Var, sye.c(150.0f, es7.f2));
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
            this.l1.addView(b61Var, sye.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            b61Var.i(f5b.Z0(false, qf6.a0(null, null, 2131744687, qf6.E(50L, ',')), this.I1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: k5b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j42;
                    int i152 = i;
                    ju0 g = ju0.g(i152);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, ygc.h(i152).f());
                    w5b w5bVar = w5b.this;
                    dy5 I = dy5.I(w5bVar.b, stbVar, w5bVar.q1);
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
                                if (oe2.V(chat)) {
                                    j42 = -chat.id;
                                }
                            }
                            i16 = i17;
                        }
                        if (j42 != j) {
                            long j52 = w5bVar.u1;
                            I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == ygc.h(i152).e()), new uq2((Object) w5bVar, j42, z2, (byte) 2));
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
            oa6Var = new oa6(context2, stbVar);
            oa6Var.setTextSize(1, 13.0f);
            uub.X(oa6Var, wtb.z6, stbVar);
            if (z2) {
            }
            i3 = 0;
            oa6Var.setText(pl.P2(qf6.M0(2131744685, r14), -1, 0, new zg1(context2, (byte) 21), r14));
            oa6Var.setGravity(17);
            uub.G(oa6Var, wtb.k5, stbVar);
            if (!z) {
            }
            this.l1.addView(oa6Var, sye.t(-1, -2, 17, 14, 8, 14, 12));
            this.N = this.l1;
            jb4 jb4Var2 = new jb4(context2, 1, 2, (byte) 5);
            this.A1 = jb4Var2;
            rv4 rv4Var2 = jb4Var2.b;
            rv4Var2.z = wtb.Wk;
            rv4Var2.A = wtb.Xk;
            rv4Var2.b();
            jb4Var2.b.k = 1.0f;
            jb4Var2.setVisibility(4);
            jb4Var2.setPaused(true);
            this.c.addView(jb4Var2, sye.c(150.0f, es7.f2));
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
        int M4 = pl.M(14.0f);
        int i102 = wtb.i5;
        ShapeDrawable b02 = wtb.b0(M4, wtb.v0(i102, stbVar));
        qub M22 = uub.M(i102);
        frameLayout32.setBackground(b02);
        uub.j(frameLayout32, b02, M22, null, stbVar);
        bf0 bf0Var2 = new bf0(context);
        this.r1 = bf0Var2;
        bf0Var2.setRoundRadius(pl.M(14.0f));
        bf0Var2.getImageReceiver().B0 = true;
        C0();
        frameLayout32.addView(bf0Var2, sye.e(28, 28, es7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i112 = wtb.r5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        uub.s(imageView3, i112, stbVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, sye.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, sye.e(52, 28, 17));
        frameLayout22.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, sye.q(-2, -1, 0.0f, es7.z1, 6, 4, 6, 0));
        d5f.a(frameLayout22);
        ju0.g(i).o();
        m69 m69Var2 = new m69(context, (byte) 3);
        int i122 = wtb.G6;
        uub.X(m69Var2, i122, stbVar);
        m69Var2.setTextSize(1, 20.0f);
        m69Var2.setGravity(17);
        m69Var2.setText(qf6.M0(2131744678, null));
        m69Var2.setTypeface(pl.o());
        m69Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(m69Var2, sye.q(-1, -2, 1.0f, es7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        uub.s(imageView22, wtb.W5, stbVar, mode2);
        d5f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: i5b
            public final /* synthetic */ w5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                w5b w5bVar = this.b;
                switch (b22) {
                    case 0:
                        w5bVar.dismiss();
                        break;
                    default:
                        ei2 ei2Var2 = w5bVar.z1;
                        ei2Var2.a(!ei2Var2.a.q, true);
                        w5bVar.u1 = ei2Var2.a.q ? w5bVar.v1 : 2666000L;
                        w5bVar.C0();
                        v5b v5bVar2 = w5bVar.t1;
                        if (v5bVar2 != null) {
                            v5bVar2.setMyPrivacy(w5bVar.u1);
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
        TLRPC.Chat M02 = ah7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        uub.X(textView, i122, stbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(tx3.m(pl.U2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, sye.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        ei2 ei2Var2 = new ei2(21, stbVar, context);
        this.z1 = ei2Var2;
        ei2Var2.b(wtb.h7, wtb.j7, wtb.k7);
        ei2Var2.setDrawUnchecked(true);
        ei2Var2.a(this.u1 == 2666000, false);
        if (v5bVar != null) {
        }
        ei2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        uub.X(textView22, i122, stbVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(qf6.M0(2131744686, null));
        i2 = ep9.i(context, 0);
        i2.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
        i2.addView(ei2Var2, sye.t(21, 21, 16, 0, 0, 9, 0));
        i2.addView(textView22, sye.r(-2, -2, 16));
        final byte b42 = 1;
        i2.setOnClickListener(new View.OnClickListener(this) { // from class: i5b
            public final /* synthetic */ w5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                w5b w5bVar = this.b;
                switch (b22) {
                    case 0:
                        w5bVar.dismiss();
                        break;
                    default:
                        ei2 ei2Var22 = w5bVar.z1;
                        ei2Var22.a(!ei2Var22.a.q, true);
                        w5bVar.u1 = ei2Var22.a.q ? w5bVar.v1 : 2666000L;
                        w5bVar.C0();
                        v5b v5bVar2 = w5bVar.t1;
                        if (v5bVar2 != null) {
                            v5bVar2.setMyPrivacy(w5bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        d5f.b(i2, 0.05f, 1.2f);
        int i142 = wtb.i6;
        fg0 Y2 = wtb.Y(wtb.v0(i142, stbVar), 6, 6);
        qub M32 = uub.M(i142);
        i2.setBackground(Y2);
        uub.j(i2, Y2, null, M32, stbVar);
        if (!z2) {
            this.l1.addView(i2, sye.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        b61 b61Var2 = new b61(stbVar, context, true);
        this.s1 = b61Var2;
        b61Var2.f();
        if (!z) {
        }
        this.l1.addView(b61Var2, sye.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        b61Var2.i(f5b.Z0(false, qf6.a0(null, null, 2131744687, qf6.E(50L, ',')), this.I1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: k5b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j42;
                int i152 = i;
                ju0 g = ju0.g(i152);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, ygc.h(i152).f());
                w5b w5bVar = w5b.this;
                dy5 I = dy5.I(w5bVar.b, stbVar, w5bVar.q1);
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
                            if (oe2.V(chat)) {
                                j42 = -chat.id;
                            }
                        }
                        i16 = i17;
                    }
                    if (j42 != j) {
                        long j52 = w5bVar.u1;
                        I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == ygc.h(i152).e()), new uq2((Object) w5bVar, j42, z2, (byte) 2));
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
        oa6Var = new oa6(context2, stbVar);
        oa6Var.setTextSize(1, 13.0f);
        uub.X(oa6Var, wtb.z6, stbVar);
        if (z2) {
        }
        i3 = 0;
        oa6Var.setText(pl.P2(qf6.M0(2131744685, r14), -1, 0, new zg1(context2, (byte) 21), r14));
        oa6Var.setGravity(17);
        uub.G(oa6Var, wtb.k5, stbVar);
        if (!z) {
        }
        this.l1.addView(oa6Var, sye.t(-1, -2, 17, 14, 8, 14, 12));
        this.N = this.l1;
        jb4 jb4Var22 = new jb4(context2, 1, 2, (byte) 5);
        this.A1 = jb4Var22;
        rv4 rv4Var22 = jb4Var22.b;
        rv4Var22.z = wtb.Wk;
        rv4Var22.A = wtb.Xk;
        rv4Var22.b();
        jb4Var22.b.k = 1.0f;
        jb4Var22.setVisibility(4);
        jb4Var22.setPaused(true);
        this.c.addView(jb4Var22, sye.c(150.0f, es7.f2));
        this.o1.setValue(50);
        if (arrayList != null) {
        }
    }

    public final boolean A0() {
        if (!this.j1) {
            ju0 g = ju0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && oe2.V((TLRPC.Chat) obj)) {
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
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.p = 0.42f;
        long j = this.u1;
        bf0 bf0Var = this.r1;
        if (j == 2666000) {
            pc0Var.f(21);
            int i = wtb.c8;
            stb stbVar = this.h1;
            pc0Var.h(wtb.v0(i, stbVar), wtb.v0(i, stbVar));
            bf0Var.g(null, pc0Var);
            return;
        }
        int i2 = this.i1;
        if (j >= 0) {
            TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(this.u1));
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
        } else {
            TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-this.u1));
            pc0Var.p(M0);
            bf0Var.g(M0, pc0Var);
        }
    }

    public final void D0(long j) {
        v5b v5bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (v5bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = ygc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = vh3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        r5b r5bVar = new r5b();
                        r5bVar.a = z;
                        r5bVar.b = false;
                        r5bVar.c = n;
                        r5bVar.d = j6;
                        arrayList.add(r5bVar);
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
                r5b r5bVar2 = new r5b();
                r5bVar2.a = z2;
                r5bVar2.b = true;
                r5bVar2.c = e;
                r5bVar2.d = j7;
                arrayList.add(r5bVar2);
            }
            Collections.sort(arrayList, new ysa((byte) 4));
            v5bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // ly0
    public final void E() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.E();
        }
    }

    @Override // ly0
    public final boolean R(float f, float f2) {
        gf0 gf0Var = this.D1;
        if (f < gf0Var.getX() || f > gf0Var.getX() + gf0Var.getWidth() || f2 < gf0Var.getY() || f2 > gf0Var.getY() + gf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.O3) {
            B0(true);
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            u87 u87Var = this.B1;
            if (u87Var != null && ((A1 = u87Var.A1()) == null || A1.longValue() != this.u1)) {
                u87Var.K5(this.u1);
                v2b b = v2b.b(u87Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                ah7 s1 = ah7.s1(i);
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
                    paidreactionprivacypeer.peer = ah7.s1(i).j1(this.u1);
                }
                es7.f(i).k(es7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new iv9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override // ly0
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
            ve4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.i1).b(this, es7.O3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.i1).n(this, es7.O3);
    }

    @Override // ly0
    public final void y(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        gf0 gf0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(gf0Var, (Property<gf0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(gf0Var, (Property<gf0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(gf0Var, (Property<gf0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    @Override // ly0
    public final boolean z() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final void z0(final y2b y2bVar) {
        ea9 ea9Var;
        View view;
        ha9 ha9Var;
        ba8 ba8Var;
        View view2;
        ha9 ha9Var2;
        ea9 ea9Var2;
        u87 u87Var;
        l5b l5bVar = this.o1;
        jb4 jb4Var = this.A1;
        u87 u87Var2 = this.B1;
        if (u87Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof md2) {
                ha9Var2 = ((md2) view3).O;
                ha9Var2.getClass();
                ea9Var2 = ha9Var2.l("stars");
            } else if (view3 instanceof fm1) {
                ha9Var2 = ((fm1) view3).F0;
                ha9Var2.getClass();
                ea9Var2 = ha9Var2.l("stars");
            } else {
                ha9Var2 = null;
                ea9Var2 = null;
            }
            if (ea9Var2 == null && ha9Var2 != null) {
                p87 u7 = this.L1.u7(u87Var2);
                if (u7 != null && !u7.e.isEmpty()) {
                    ArrayList arrayList = u7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            u87Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        u87Var = (u87) obj;
                        m87 d = u7.d(u87Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (u87Var != null) {
                        view3 = this.L1.L6(u87Var.f1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof md2) {
                    ha9Var2 = ((md2) view3).O;
                    ha9Var2.getClass();
                    ea9Var2 = ha9Var2.l("stars");
                }
            }
            if (ea9Var2 == null) {
                return;
            }
            ha9Var = ha9Var2;
            ea9Var = ea9Var2;
            view = view3;
        } else {
            if (this.F1 == null) {
                return;
            }
            ea9Var = null;
            view = null;
            ha9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        l5bVar.getLocationInWindow(iArr);
        rectF.set(l5bVar.H.getBounds());
        rectF.inset(-pl.M(3.5f), -pl.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        g5b g5bVar = new g5b(this, (byte) 2);
        jb4Var.b0 = g5bVar;
        if (jb4Var.a0) {
            jb4Var.b0 = null;
            g5bVar.run();
        }
        if (ea9Var != null) {
            ea9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        ea9 ea9Var3 = ea9Var;
        jd6[] jd6VarArr = new jd6[1];
        if (this.j1 && (ba8Var = this.F1) != null) {
            jd6VarArr[0] = ba8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final we7 we7Var = new we7((Object) this, (Object) jd6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) ha9Var, (Object) ea9Var3, (byte) 21);
        View view4 = view;
        we7Var.run();
        jb4Var.setPaused(false);
        jb4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        jb4Var.setTranslationX(rectF3.centerX() - (pl.M(150.0f) / 2.0f));
        jb4Var.setTranslationY(rectF3.centerY() - (pl.M(150.0f) / 2.0f));
        jb4Var.setScaleX(rectF3.width() / pl.M(150.0f));
        jb4Var.setScaleY(rectF3.height() / pl.M(150.0f));
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: h5b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                we7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                pl.X1(floatValue, rectF4, rectF5, rectF6);
                w5b w5bVar = w5b.this;
                jb4 jb4Var2 = w5bVar.A1;
                jb4Var2.setTranslationX(rectF6.centerX() - (pl.M(150.0f) / 2.0f));
                jb4Var2.setTranslationY(rectF6.centerY() - (pl.M(150.0f) / 2.0f));
                float T1 = pl.T1(Math.max(rectF6.width() / pl.M(150.0f), rectF6.height() / pl.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                jb4Var2.setScaleX(T1);
                jb4Var2.setScaleY(T1);
                rv4 rv4Var = jb4Var2.b;
                rv4Var.d = 360.0f * floatValue;
                rv4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    w5bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                y2b y2bVar2 = y2bVar;
                if (y2bVar2 != null) {
                    y2bVar2.run();
                }
            }
        });
        this.N1.addListener(new o5b(this, ea9Var3, view4, jd6VarArr, zArr, rectF2, y2bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new hh3((byte) 4));
        this.N1.start();
    }
}
