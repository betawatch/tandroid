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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class w5b extends ky0 implements as7 {
    public final jb4 A1;
    public final t87 B1;
    public final ArrayList C1;
    public final ff0 D1;
    public int E1;
    public ba8 F1;
    public int G1;
    public yc6 H1;
    public final mo2[] I1;
    public boolean J1;
    public boolean K1;
    public bw1 L1;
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
    public final af0 r1;
    public final a61 s1;
    public final v5b t1;
    public long u1;
    public long v1;
    public final nd6 w1;
    public final id6 x1;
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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, stb] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w5b(Context context, final int i, final long j, bw1 bw1Var, t87 t87Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final stb stbVar) {
        super(1, stbVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        v5b v5bVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        na6 na6Var;
        int i2;
        this.I1 = new mo2[1];
        this.K1 = false;
        this.h1 = stbVar;
        this.i1 = i;
        this.B1 = t87Var;
        this.C1 = arrayList;
        this.j1 = z2;
        this.k1 = z;
        ff0 ff0Var = new ff0(i, stbVar, context);
        this.D1 = ff0Var;
        ff0Var.setScaleX(0.6f);
        ff0Var.setScaleY(0.6f);
        ff0Var.setAlpha(0.0f);
        this.c.addView(ff0Var, tye.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        e5f.a(ff0Var);
        ff0Var.setOnClickListener(new jz(context, stbVar, (byte) 3));
        long e = ygc.h(i).e();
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
            x = c3b.v(i, false).x(t87Var);
            this.u1 = x;
        }
        this.v1 = x == 2666000 ? e : x;
        H(xtb.v0(xtb.h5, stbVar));
        this.E1 = this.F0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.l1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        linearLayout2.addView(frameLayout, tye.o(-1, -2));
        this.o1 = new l5b(this, context, stbVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = zg7.s1(i).l4.H2.f();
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
                this.m1.addView(linearLayout3, tye.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.q1 = frameLayout3;
            int M = ol.M(14.0f);
            int i9 = xtb.i5;
            ShapeDrawable b0 = xtb.b0(M, xtb.v0(i9, stbVar));
            rub M2 = vub.M(i9);
            frameLayout3.setBackground(b0);
            vub.j(frameLayout3, b0, M2, null, stbVar);
            af0 af0Var = new af0(context);
            this.r1 = af0Var;
            af0Var.setRoundRadius(ol.M(14.0f));
            af0Var.getImageReceiver().B0 = true;
            C0();
            frameLayout3.addView(af0Var, tye.e(28, 28, es7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = xtb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            vub.s(imageView, i10, stbVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, tye.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, tye.e(52, 28, 17));
            frameLayout2.setPadding(ol.M(8.0f), ol.M(4.0f), ol.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, tye.q(-2, -1, 0.0f, es7.z1, 6, 4, 6, 0));
            e5f.a(frameLayout2);
            iu0.g(i).o();
            m69 m69Var = new m69(context, (byte) 3);
            int i11 = xtb.G6;
            vub.X(m69Var, i11, stbVar);
            m69Var.setTextSize(1, 20.0f);
            m69Var.setGravity(17);
            m69Var.setText(pf6.M0(2131744681, null));
            m69Var.setTypeface(ol.o());
            m69Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(m69Var, tye.q(-1, -2, 1.0f, es7.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            vub.s(imageView2, xtb.W5, stbVar, mode);
            e5f.a(imageView2);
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
                            di2 di2Var = w5bVar.z1;
                            di2Var.a(!di2Var.a.q, true);
                            w5bVar.u1 = di2Var.a.q ? w5bVar.v1 : 2666000L;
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
            linearLayout3.addView(imageView2, tye.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.m1.addView(linearLayout, tye.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            vub.X(textView, i11, stbVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = pf6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = pf6.a0(null, null, 2131744686, M0 == null ? "" : M0.title);
            }
            textView.setText(sx3.m(ol.T2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, tye.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.t1 = null;
                this.y1 = null;
                v5bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new xqa(context, stbVar), tye.t(-1, 30, 55, 0, 20, 0, 0));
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
                this.l1.addView(v5bVar, tye.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, es7.u1));
                View view = new View(context);
                this.y1 = view;
                vub.h(xtb.d7, stbVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.l1.addView(view, tye.n(1.0f / ol.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = xtb.j5;
                TextView b2 = u6f.b(context, 20.0f, i12, true, stbVar);
                b2.setGravity(17);
                b2.setText(pf6.M0(z ? 2131748534 : 2131748536, str));
                this.l1.addView(b2, tye.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = u6f.b(context, 14.0f, i12, false, stbVar);
                b3.setGravity(17);
                dn9.r(null, null, z ? 2131748535 : z4 ? 2131748537 : 2131748538, new Object[]{uh3.k(ygc.t0, j)}, b3);
                this.l1.addView(b3, tye.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                nd6 nd6Var = new nd6();
                this.w1 = nd6Var;
                nd6Var.c = this.u1;
                nd6Var.g = 50L;
                nd6Var.e = true;
                id6 id6Var = new id6(i, context, true);
                this.x1 = id6Var;
                id6Var.set(nd6Var);
                this.l1.addView(id6Var, tye.t(-2, -2, 17, 32, 0, 32, 20));
            }
            di2 di2Var = new di2(21, stbVar, context);
            this.z1 = di2Var;
            di2Var.b(xtb.h7, xtb.j7, xtb.k7);
            di2Var.setDrawUnchecked(true);
            di2Var.a(this.u1 == 2666000, false);
            if (v5bVar != null) {
                v5bVar.setMyPrivacy(this.u1);
            }
            di2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            vub.X(textView2, i11, stbVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(pf6.M0(2131744689, null));
            j3 = dn9.j(context, 0);
            j3.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(8.0f));
            j3.addView(di2Var, tye.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, tye.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: i5b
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
                            di2 di2Var2 = w5bVar.z1;
                            di2Var2.a(!di2Var2.a.q, true);
                            w5bVar.u1 = di2Var2.a.q ? w5bVar.v1 : 2666000L;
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
            e5f.b(j3, 0.05f, 1.2f);
            int i13 = xtb.i6;
            eg0 Y = xtb.Y(xtb.v0(i13, stbVar), 6, 6);
            rub M3 = vub.M(i13);
            j3.setBackground(Y);
            vub.j(j3, Y, null, M3, stbVar);
            if (!z2 && (z || messageReactor != null)) {
                this.l1.addView(j3, tye.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            a61 a61Var = new a61(stbVar, context, true);
            this.s1 = a61Var;
            a61Var.f();
            if (!z) {
                if (z2) {
                    a61Var.setAlpha(0.5f);
                    a61Var.setEnabled(false);
                }
                D0(0L);
                a61Var.i(f5b.Z0(false, pf6.a0(null, null, 2131744690, pf6.E(50L, ',')), this.I1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    a61Var.setOnClickListener(new u3b(this, t87Var, bw1Var, i, z2, context, stbVar, j, M0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: k5b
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
                        arrayList3.add(0, ygc.h(i14).f());
                        w5b w5bVar = w5b.this;
                        cy5 I = cy5.I(w5bVar.b, stbVar, w5bVar.q1);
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
                                long j6 = w5bVar.u1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == ygc.h(i14).e()), new tq2((Object) w5bVar, j5, z2, (byte) 2));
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
                na6Var = new na6(context2, stbVar);
                na6Var.setTextSize(1, 13.0f);
                vub.X(na6Var, xtb.z6, stbVar);
                if (z2 || z) {
                    i2 = 0;
                    na6Var.setText(ol.O2(pf6.M0(2131744688, r14), -1, 0, new yg1(context2, (byte) 21), r14));
                } else {
                    na6Var.setText(pf6.M0(2131748539, r14));
                    i2 = 0;
                }
                na6Var.setGravity(17);
                vub.G(na6Var, xtb.k5, stbVar);
                if (!z || z2) {
                    this.l1.addView(na6Var, tye.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.N = this.l1;
                jb4 jb4Var = new jb4(context2, 1, 2, (byte) 5);
                this.A1 = jb4Var;
                qv4 qv4Var = jb4Var.b;
                qv4Var.z = xtb.Wk;
                qv4Var.A = xtb.Xk;
                qv4Var.b();
                jb4Var.b.k = 1.0f;
                jb4Var.setVisibility(4);
                jb4Var.setPaused(true);
                this.c.addView(jb4Var, tye.c(150.0f, es7.f2));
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
            this.l1.addView(a61Var, tye.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            a61Var.i(f5b.Z0(false, pf6.a0(null, null, 2131744690, pf6.E(50L, ',')), this.I1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: k5b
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
                    arrayList3.add(0, ygc.h(i142).f());
                    w5b w5bVar = w5b.this;
                    cy5 I = cy5.I(w5bVar.b, stbVar, w5bVar.q1);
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
                            long j62 = w5bVar.u1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == ygc.h(i142).e()), new tq2((Object) w5bVar, j52, z2, (byte) 2));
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
            na6Var = new na6(context2, stbVar);
            na6Var.setTextSize(1, 13.0f);
            vub.X(na6Var, xtb.z6, stbVar);
            if (z2) {
            }
            i2 = 0;
            na6Var.setText(ol.O2(pf6.M0(2131744688, r14), -1, 0, new yg1(context2, (byte) 21), r14));
            na6Var.setGravity(17);
            vub.G(na6Var, xtb.k5, stbVar);
            if (!z) {
            }
            this.l1.addView(na6Var, tye.t(-1, -2, 17, 14, 8, 14, 12));
            this.N = this.l1;
            jb4 jb4Var2 = new jb4(context2, 1, 2, (byte) 5);
            this.A1 = jb4Var2;
            qv4 qv4Var2 = jb4Var2.b;
            qv4Var2.z = xtb.Wk;
            qv4Var2.A = xtb.Xk;
            qv4Var2.b();
            jb4Var2.b.k = 1.0f;
            jb4Var2.setVisibility(4);
            jb4Var2.setPaused(true);
            this.c.addView(jb4Var2, tye.c(150.0f, es7.f2));
            this.o1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.m1.addView(this.o1, tye.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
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
        int i92 = xtb.i5;
        ShapeDrawable b02 = xtb.b0(M4, xtb.v0(i92, stbVar));
        rub M22 = vub.M(i92);
        frameLayout32.setBackground(b02);
        vub.j(frameLayout32, b02, M22, null, stbVar);
        af0 af0Var2 = new af0(context);
        this.r1 = af0Var2;
        af0Var2.setRoundRadius(ol.M(14.0f));
        af0Var2.getImageReceiver().B0 = true;
        C0();
        frameLayout32.addView(af0Var2, tye.e(28, 28, es7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = xtb.r5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        vub.s(imageView3, i102, stbVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, tye.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, tye.e(52, 28, 17));
        frameLayout22.setPadding(ol.M(8.0f), ol.M(4.0f), ol.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, tye.q(-2, -1, 0.0f, es7.z1, 6, 4, 6, 0));
        e5f.a(frameLayout22);
        iu0.g(i).o();
        m69 m69Var2 = new m69(context, (byte) 3);
        int i112 = xtb.G6;
        vub.X(m69Var2, i112, stbVar);
        m69Var2.setTextSize(1, 20.0f);
        m69Var2.setGravity(17);
        m69Var2.setText(pf6.M0(2131744681, null));
        m69Var2.setTypeface(ol.o());
        m69Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(m69Var2, tye.q(-1, -2, 1.0f, es7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        vub.s(imageView22, xtb.W5, stbVar, mode2);
        e5f.a(imageView22);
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
                        di2 di2Var2 = w5bVar.z1;
                        di2Var2.a(!di2Var2.a.q, true);
                        w5bVar.u1 = di2Var2.a.q ? w5bVar.v1 : 2666000L;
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
        linearLayout32.addView(imageView22, tye.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.m1.addView(linearLayout, tye.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = zg7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        vub.X(textView, i112, stbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(sx3.m(ol.T2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, tye.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        di2 di2Var2 = new di2(21, stbVar, context);
        this.z1 = di2Var2;
        di2Var2.b(xtb.h7, xtb.j7, xtb.k7);
        di2Var2.setDrawUnchecked(true);
        di2Var2.a(this.u1 == 2666000, false);
        if (v5bVar != null) {
        }
        di2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        vub.X(textView22, i112, stbVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(pf6.M0(2131744689, null));
        j3 = dn9.j(context, 0);
        j3.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(8.0f));
        j3.addView(di2Var2, tye.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, tye.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: i5b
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
                        di2 di2Var22 = w5bVar.z1;
                        di2Var22.a(!di2Var22.a.q, true);
                        w5bVar.u1 = di2Var22.a.q ? w5bVar.v1 : 2666000L;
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
        e5f.b(j3, 0.05f, 1.2f);
        int i132 = xtb.i6;
        eg0 Y2 = xtb.Y(xtb.v0(i132, stbVar), 6, 6);
        rub M32 = vub.M(i132);
        j3.setBackground(Y2);
        vub.j(j3, Y2, null, M32, stbVar);
        if (!z2) {
            this.l1.addView(j3, tye.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        a61 a61Var2 = new a61(stbVar, context, true);
        this.s1 = a61Var2;
        a61Var2.f();
        if (!z) {
        }
        this.l1.addView(a61Var2, tye.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        a61Var2.i(f5b.Z0(false, pf6.a0(null, null, 2131744690, pf6.E(50L, ',')), this.I1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: k5b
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
                arrayList3.add(0, ygc.h(i142).f());
                w5b w5bVar = w5b.this;
                cy5 I = cy5.I(w5bVar.b, stbVar, w5bVar.q1);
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
                        long j62 = w5bVar.u1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == ygc.h(i142).e()), new tq2((Object) w5bVar, j52, z2, (byte) 2));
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
        na6Var = new na6(context2, stbVar);
        na6Var.setTextSize(1, 13.0f);
        vub.X(na6Var, xtb.z6, stbVar);
        if (z2) {
        }
        i2 = 0;
        na6Var.setText(ol.O2(pf6.M0(2131744688, r14), -1, 0, new yg1(context2, (byte) 21), r14));
        na6Var.setGravity(17);
        vub.G(na6Var, xtb.k5, stbVar);
        if (!z) {
        }
        this.l1.addView(na6Var, tye.t(-1, -2, 17, 14, 8, 14, 12));
        this.N = this.l1;
        jb4 jb4Var22 = new jb4(context2, 1, 2, (byte) 5);
        this.A1 = jb4Var22;
        qv4 qv4Var22 = jb4Var22.b;
        qv4Var22.z = xtb.Wk;
        qv4Var22.A = xtb.Xk;
        qv4Var22.b();
        jb4Var22.b.k = 1.0f;
        jb4Var22.setVisibility(4);
        jb4Var22.setPaused(true);
        this.c.addView(jb4Var22, tye.c(150.0f, es7.f2));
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
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.p = 0.42f;
        long j = this.u1;
        af0 af0Var = this.r1;
        if (j == 2666000) {
            oc0Var.f(21);
            int i = xtb.c8;
            stb stbVar = this.h1;
            oc0Var.h(xtb.v0(i, stbVar), xtb.v0(i, stbVar));
            af0Var.g(null, oc0Var);
            return;
        }
        int i2 = this.i1;
        if (j >= 0) {
            TLRPC.User X1 = zg7.s1(i2).X1(Long.valueOf(this.u1));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
        } else {
            TLRPC.Chat M0 = zg7.s1(i2).M0(Long.valueOf(-this.u1));
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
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

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.O3) {
            B0(true);
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        Long z1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            t87 t87Var = this.B1;
            if (t87Var != null && ((z1 = t87Var.z1()) == null || z1.longValue() != this.u1)) {
                t87Var.J5(this.u1);
                v2b b = v2b.b(t87Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                zg7 s1 = zg7.s1(i);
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
                    paidreactionprivacypeer.peer = zg7.s1(i).j1(this.u1);
                }
                es7.f(i).k(es7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new iv9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override // ky0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.E1 || (v0 = xtb.v0(xtb.h5, this.h1)) == this.F0) {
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

    public final void z0(final y2b y2bVar) {
        da9 da9Var;
        View view;
        ga9 ga9Var;
        ba8 ba8Var;
        View view2;
        ga9 ga9Var2;
        da9 da9Var2;
        t87 t87Var;
        l5b l5bVar = this.o1;
        jb4 jb4Var = this.A1;
        t87 t87Var2 = this.B1;
        if (t87Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof ld2) {
                ga9Var2 = ((ld2) view3).O;
                ga9Var2.getClass();
                da9Var2 = ga9Var2.l("stars");
            } else if (view3 instanceof em1) {
                ga9Var2 = ((em1) view3).F0;
                ga9Var2.getClass();
                da9Var2 = ga9Var2.l("stars");
            } else {
                ga9Var2 = null;
                da9Var2 = null;
            }
            if (da9Var2 == null && ga9Var2 != null) {
                o87 u7 = this.L1.u7(t87Var2);
                if (u7 != null && !u7.e.isEmpty()) {
                    ArrayList arrayList = u7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            t87Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        t87Var = (t87) obj;
                        l87 d = u7.d(t87Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (t87Var != null) {
                        view3 = this.L1.L6(t87Var.e1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof ld2) {
                    ga9Var2 = ((ld2) view3).O;
                    ga9Var2.getClass();
                    da9Var2 = ga9Var2.l("stars");
                }
            }
            if (da9Var2 == null) {
                return;
            }
            ga9Var = ga9Var2;
            da9Var = da9Var2;
            view = view3;
        } else {
            if (this.F1 == null) {
                return;
            }
            da9Var = null;
            view = null;
            ga9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        l5bVar.getLocationInWindow(iArr);
        rectF.set(l5bVar.H.getBounds());
        rectF.inset(-ol.M(3.5f), -ol.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        g5b g5bVar = new g5b(this, (byte) 2);
        jb4Var.b0 = g5bVar;
        if (jb4Var.a0) {
            jb4Var.b0 = null;
            g5bVar.run();
        }
        if (da9Var != null) {
            da9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        da9 da9Var3 = da9Var;
        id6[] id6VarArr = new id6[1];
        if (this.j1 && (ba8Var = this.F1) != null) {
            id6VarArr[0] = ba8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final ve7 ve7Var = new ve7((Object) this, (Object) id6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) ga9Var, (Object) da9Var3, (byte) 21);
        View view4 = view;
        ve7Var.run();
        jb4Var.setPaused(false);
        jb4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        jb4Var.setTranslationX(rectF3.centerX() - (ol.M(150.0f) / 2.0f));
        jb4Var.setTranslationY(rectF3.centerY() - (ol.M(150.0f) / 2.0f));
        jb4Var.setScaleX(rectF3.width() / ol.M(150.0f));
        jb4Var.setScaleY(rectF3.height() / ol.M(150.0f));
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
                ve7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                ol.W1(floatValue, rectF4, rectF5, rectF6);
                w5b w5bVar = w5b.this;
                jb4 jb4Var2 = w5bVar.A1;
                jb4Var2.setTranslationX(rectF6.centerX() - (ol.M(150.0f) / 2.0f));
                jb4Var2.setTranslationY(rectF6.centerY() - (ol.M(150.0f) / 2.0f));
                float S1 = ol.S1(Math.max(rectF6.width() / ol.M(150.0f), rectF6.height() / ol.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                jb4Var2.setScaleX(S1);
                jb4Var2.setScaleY(S1);
                qv4 qv4Var = jb4Var2.b;
                qv4Var.d = 360.0f * floatValue;
                qv4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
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
        this.N1.addListener(new o5b(this, da9Var3, view4, id6VarArr, zArr, rectF2, y2bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new gh3((byte) 4));
        this.N1.start();
    }
}
