// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wz5 extends sy0 {
    public static final /* synthetic */ int s1 = 0;
    public int k1;
    public final String l1;
    public final e m1;
    public final bsb n1;
    public final iqb o1;
    public final TextView p1;
    public final RadialProgressView q1;
    public j41 r1;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wz5(Context context, TLObject tLObject, String str, e eVar, wue wueVar) {
        super(1, wueVar, context, false);
        String str2;
        final long j;
        long j2;
        bsb bsbVar;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        String str3;
        String str4;
        by9 by9Var;
        final boolean z4;
        boolean isEmpty;
        bsb bsbVar2;
        boolean z5;
        String format;
        this.x0 = false;
        this.w0 = false;
        F(ave.X5);
        this.k1 = this.I0;
        this.m1 = eVar;
        if (tLObject instanceof bsb) {
            bsb bsbVar3 = (bsb) tLObject;
            this.n1 = bsbVar3;
            iqb iqbVar = bsbVar3.chat;
            j2 = iqbVar != null ? -iqbVar.id : 0L;
        } else {
            if (!(tLObject instanceof iqb)) {
                str2 = str;
                j = 0;
                this.l1 = str2;
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setClickable(true);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(linearLayout);
                NestedScrollView nestedScrollView = new NestedScrollView(context);
                nestedScrollView.addView(frameLayout);
                this.Q = nestedScrollView;
                ImageView imageView = new ImageView(context);
                imageView.setBackground(ave.d0(ave.u0(ave.c6, this.K0), 1, -1));
                bwe.s(imageView, ave.sj, wueVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new c15(this, (byte) 20));
                int M = pm.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, g2i.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                wf0 wf0Var = new wf0(context);
                wf0Var.setRoundRadius(pm.M(45.0f));
                linearLayout.addView(wf0Var, g2i.t(90, 90, 49, 0, 27, 0, 0));
                bsbVar = this.n1;
                if (bsbVar == null) {
                    if (bsbVar.chat != null) {
                        nd0 nd0Var = new nd0(this.n1.chat);
                        bsb bsbVar4 = this.n1;
                        iqb iqbVar2 = bsbVar4.chat;
                        String str5 = iqbVar2.title;
                        i2 = iqbVar2.participants_count;
                        wf0Var.a.S(iqbVar2, nd0Var, bsbVar4);
                        wf0Var.f();
                        str4 = str5;
                        i = 20;
                    } else {
                        nd0 nd0Var2 = new nd0((wue) null);
                        i = 20;
                        nd0Var2.j(0L, this.n1.title, null, null);
                        bsb bsbVar5 = this.n1;
                        String str6 = bsbVar5.title;
                        i2 = bsbVar5.participants_count;
                        wf0Var.n(tq5.j(le4.y(bsbVar5.photo.sizes, 50, false, null, false), this.n1.photo), "50_50", nd0Var2, this.n1);
                        str4 = str6;
                    }
                    bsb bsbVar6 = this.n1;
                    str3 = bsbVar6.about;
                    z2 = bsbVar6.verified;
                    z3 = bsbVar6.fake;
                    z = bsbVar6.scam;
                } else {
                    i = 20;
                    if (this.o1 != null) {
                        nd0 nd0Var3 = new nd0(this.o1);
                        str4 = this.o1.title;
                        lqb P0 = gg7.w1(this.a).P0(this.o1.id);
                        String str7 = P0 != null ? P0.about : null;
                        i2 = Math.max(this.o1.participants_count, P0 != null ? P0.participants_count : 0);
                        iqb iqbVar3 = this.o1;
                        wf0Var.a.S(iqbVar3, nd0Var3, iqbVar3);
                        wf0Var.f();
                        iqb iqbVar4 = this.o1;
                        z2 = iqbVar4.verified;
                        boolean z6 = iqbVar4.fake;
                        z = iqbVar4.scam;
                        String str8 = str7;
                        z3 = z6;
                        str3 = str8;
                    } else {
                        z = false;
                        z2 = false;
                        z3 = false;
                        i2 = 0;
                        str3 = null;
                        str4 = null;
                    }
                }
                kpa kpaVar = new kpa(context);
                kpaVar.setTypeface(pm.o());
                kpaVar.setTextSize(i);
                int i3 = ave.d5;
                bwe.W(kpaVar, i3, wueVar);
                kpaVar.l(str4, false);
                kpaVar.setGravity(17);
                linearLayout.addView(kpaVar, g2i.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : i));
                if (!z) {
                    by9Var = ave.d1;
                } else {
                    if (!z3) {
                        if (z2) {
                            kpaVar.i(new in2(ave.c1, ave.g1));
                        }
                        bsb bsbVar7 = this.n1;
                        z4 = (bsbVar7 == null && ((bsbVar7.channel && !bsbVar7.megagroup) || gd2.V(bsbVar7.chat))) || (gd2.T(this.o1) && !this.o1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView k = dd8.k(context, 1, 13.0f);
                        int i4 = ave.l5;
                        bwe.X(k, i4, wueVar);
                        k.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        k.setEllipsize(truncateAt);
                        k.setText(z4 ? rf6.M0(2131752258, null).toLowerCase() : rf6.M0(2131748247, null).toLowerCase());
                        linearLayout.addView(k, g2i.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                        if (!isEmpty) {
                            TextView textView = new TextView(context);
                            textView.setGravity(17);
                            textView.setText(str3);
                            bwe.X(textView, i3, wueVar);
                            textView.setTextSize(1, 15.0f);
                            linearLayout.addView(textView, g2i.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        bsbVar2 = this.n1;
                        if (bsbVar2 != null || bsbVar2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, g2i.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), wueVar);
                            this.q1 = radialProgressView;
                            int i5 = ave.xi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(pm.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, g2i.e(48, 48, 17));
                            TextView textView2 = new TextView(getContext());
                            this.p1 = textView2;
                            int M2 = pm.M(24.0f);
                            int u0 = ave.u0(i5, this.K0);
                            int i6 = ave.zi;
                            int u02 = ave.u0(i6, this.K0);
                            rq9 h0 = ave.h0(M2, M2, M2, M2, u0, u02, u02);
                            xve M3 = bwe.M(i5);
                            xve M4 = bwe.M(i6);
                            textView2.setBackground(h0);
                            bwe.j(textView2, h0, M3, M4, wueVar);
                            textView2.setEllipsize(truncateAt);
                            textView2.setGravity(17);
                            textView2.setSingleLine(true);
                            textView2.setText(rf6.M0(z4 ? 2131745703 : 2131745699, null));
                            bwe.X(textView2, ave.Bi, wueVar);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setTypeface(pm.o());
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: tz5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final wz5 wz5Var = wz5.this;
                                    iqb iqbVar5 = wz5Var.o1;
                                    final byte b = 0;
                                    pm.i3(new Runnable() { // from class: uz5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            wz5 wz5Var2 = wz5Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!wz5Var2.L) {
                                                        wz5Var2.p1.setVisibility(4);
                                                        wz5Var2.q1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    wz5Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    bsb bsbVar8 = wz5Var.n1;
                                    boolean z7 = z4;
                                    if (bsbVar8 != null || iqbVar5 == null) {
                                        tce tceVar = new tce();
                                        tceVar.hash = wz5Var.l1;
                                        ConnectionsManager.getInstance(wz5Var.a).sendRequest(tceVar, new lb7(wz5Var, j, z7, tceVar), 2);
                                    } else {
                                        final byte b2 = 1;
                                        gg7.w1(wz5Var.a).k(iqbVar5.id, zhf.h(wz5Var.a).f(), null, null, true, new Runnable() { // from class: uz5
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                wz5 wz5Var2 = wz5Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!wz5Var2.L) {
                                                            wz5Var2.p1.setVisibility(4);
                                                            wz5Var2.q1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        wz5Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new y51(wz5Var, z7, (byte) 8));
                                    }
                                }
                            });
                            frameLayout2.addView(textView2, g2i.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView3 = new TextView(getContext());
                            textView3.setGravity(17);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setText(rf6.M0(z4 ? 2131745701 : 2131745697, null));
                            bwe.X(textView3, i4, wueVar);
                            linearLayout.addView(textView3, g2i.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (bsbVar2.participants.isEmpty()) {
                            z5 = false;
                        } else {
                            int min = Math.min(this.n1.participants.size(), 3);
                            de0 de0Var = new de0(context, false);
                            de0Var.setAvatarsTextSize(pm.M(20.0f));
                            de0Var.setSize(pm.M(38.0f));
                            de0Var.setCount(min);
                            de0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                de0Var.b(i7, zhf.w0, this.n1.participants.get(i7));
                            }
                            de0Var.a(false);
                            linearLayout.addView(de0Var, g2i.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView4 = new TextView(context);
                            textView4.setTextSize(1, 13.0f);
                            bwe.X(textView4, ave.l5, wueVar);
                            textView4.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = y0(textView4, this.n1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = rf6.a0("RequestToJoinMembersTwo", null, 2131745691, y0(textView4, this.n1, 0), y0(textView4, this.n1, 1));
                                } else if (i2 == 3) {
                                    format = rf6.a0("RequestToJoinMembersThree", null, 2131745692, y0(textView4, this.n1, 0), y0(textView4, this.n1, 1), y0(textView4, this.n1, 2));
                                    z5 = false;
                                } else {
                                    int max = Math.max(i2 - min, 2);
                                    z5 = false;
                                    format = String.format(rf6.J0(max, "RequestToJoinMembersAll"), y0(textView4, this.n1, 0), y0(textView4, this.n1, 1), Integer.valueOf(max));
                                }
                            }
                            textView4.setText(format);
                            linearLayout.addView(textView4, g2i.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        bsb bsbVar8 = this.n1;
                        if ((bsbVar8.channel && !bsbVar8.megagroup) || (gd2.T(bsbVar8.chat) && !this.n1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView5 = new TextView(getContext());
                        int M5 = pm.M(24.0f);
                        int i8 = ave.xi;
                        int u03 = ave.u0(i8, this.K0);
                        int i9 = ave.zi;
                        int u04 = ave.u0(i9, this.K0);
                        rq9 h02 = ave.h0(M5, M5, M5, M5, u03, u04, u04);
                        xve M6 = bwe.M(i8);
                        xve M7 = bwe.M(i9);
                        textView5.setBackground(h02);
                        bwe.j(textView5, h02, M6, M7, wueVar);
                        u8i.b(textView5, 0.02f, 1.2f);
                        textView5.setEllipsize(TextUtils.TruncateAt.END);
                        textView5.setGravity(17);
                        textView5.setSingleLine(true);
                        textView5.setText(rf6.M0(z5 ? 2131746193 : 2131746192, null));
                        of4.x(textView5, ave.Bi, wueVar, 1, 14.0f);
                        linearLayout.addView(textView5, g2i.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView5.setOnClickListener(new h00(this, j, b));
                        return;
                    }
                    by9Var = ave.e1;
                }
                kpaVar.i(by9Var);
                bsb bsbVar72 = this.n1;
                if (bsbVar72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView k2 = dd8.k(context, 1, 13.0f);
                int i42 = ave.l5;
                bwe.X(k2, i42, wueVar);
                k2.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                k2.setEllipsize(truncateAt2);
                k2.setText(z4 ? rf6.M0(2131752258, null).toLowerCase() : rf6.M0(2131748247, null).toLowerCase());
                linearLayout.addView(k2, g2i.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                if (!isEmpty) {
                }
                bsbVar2 = this.n1;
                if (bsbVar2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, g2i.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), wueVar);
                this.q1 = radialProgressView2;
                int i52 = ave.xi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(pm.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, g2i.e(48, 48, 17));
                TextView textView22 = new TextView(getContext());
                this.p1 = textView22;
                int M22 = pm.M(24.0f);
                int u05 = ave.u0(i52, this.K0);
                int i62 = ave.zi;
                int u022 = ave.u0(i62, this.K0);
                rq9 h03 = ave.h0(M22, M22, M22, M22, u05, u022, u022);
                xve M32 = bwe.M(i52);
                xve M42 = bwe.M(i62);
                textView22.setBackground(h03);
                bwe.j(textView22, h03, M32, M42, wueVar);
                textView22.setEllipsize(truncateAt2);
                textView22.setGravity(17);
                textView22.setSingleLine(true);
                textView22.setText(rf6.M0(z4 ? 2131745703 : 2131745699, null));
                bwe.X(textView22, ave.Bi, wueVar);
                textView22.setTextSize(1, 14.0f);
                textView22.setTypeface(pm.o());
                textView22.setOnClickListener(new View.OnClickListener() { // from class: tz5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final wz5 wz5Var = wz5.this;
                        iqb iqbVar5 = wz5Var.o1;
                        final byte b2 = 0;
                        pm.i3(new Runnable() { // from class: uz5
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                wz5 wz5Var2 = wz5Var;
                                switch (b22) {
                                    case 0:
                                        if (!wz5Var2.L) {
                                            wz5Var2.p1.setVisibility(4);
                                            wz5Var2.q1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        wz5Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        bsb bsbVar82 = wz5Var.n1;
                        boolean z7 = z4;
                        if (bsbVar82 != null || iqbVar5 == null) {
                            tce tceVar = new tce();
                            tceVar.hash = wz5Var.l1;
                            ConnectionsManager.getInstance(wz5Var.a).sendRequest(tceVar, new lb7(wz5Var, j, z7, tceVar), 2);
                        } else {
                            final byte b22 = 1;
                            gg7.w1(wz5Var.a).k(iqbVar5.id, zhf.h(wz5Var.a).f(), null, null, true, new Runnable() { // from class: uz5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    wz5 wz5Var2 = wz5Var;
                                    switch (b222) {
                                        case 0:
                                            if (!wz5Var2.L) {
                                                wz5Var2.p1.setVisibility(4);
                                                wz5Var2.q1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            wz5Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new y51(wz5Var, z7, (byte) 8));
                        }
                    }
                });
                frameLayout22.addView(textView22, g2i.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView32 = new TextView(getContext());
                textView32.setGravity(17);
                textView32.setTextSize(1, 14.0f);
                textView32.setText(rf6.M0(z4 ? 2131745701 : 2131745697, null));
                bwe.X(textView32, i42, wueVar);
                linearLayout.addView(textView32, g2i.t(-1, -2, 48, 24, 17, 24, 15));
            }
            iqb iqbVar5 = (iqb) tLObject;
            this.o1 = iqbVar5;
            j2 = iqbVar5.id;
        }
        str2 = str;
        j = j2;
        this.l1 = str2;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setClickable(true);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.addView(linearLayout2);
        NestedScrollView nestedScrollView2 = new NestedScrollView(context);
        nestedScrollView2.addView(frameLayout3);
        this.Q = nestedScrollView2;
        ImageView imageView2 = new ImageView(context);
        imageView2.setBackground(ave.d0(ave.u0(ave.c6, this.K0), 1, -1));
        bwe.s(imageView2, ave.sj, wueVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new c15(this, (byte) 20));
        int M8 = pm.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, g2i.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        wf0 wf0Var2 = new wf0(context);
        wf0Var2.setRoundRadius(pm.M(45.0f));
        linearLayout2.addView(wf0Var2, g2i.t(90, 90, 49, 0, 27, 0, 0));
        bsbVar = this.n1;
        if (bsbVar == null) {
        }
        kpa kpaVar2 = new kpa(context);
        kpaVar2.setTypeface(pm.o());
        kpaVar2.setTextSize(i);
        int i32 = ave.d5;
        bwe.W(kpaVar2, i32, wueVar);
        kpaVar2.l(str4, false);
        kpaVar2.setGravity(17);
        linearLayout2.addView(kpaVar2, g2i.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : i));
        if (!z) {
        }
        kpaVar2.i(by9Var);
        bsb bsbVar722 = this.n1;
        if (bsbVar722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView k22 = dd8.k(context, 1, 13.0f);
        int i422 = ave.l5;
        bwe.X(k22, i422, wueVar);
        k22.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        k22.setEllipsize(truncateAt22);
        k22.setText(z4 ? rf6.M0(2131752258, null).toLowerCase() : rf6.M0(2131748247, null).toLowerCase());
        linearLayout2.addView(k22, g2i.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
        if (!isEmpty) {
        }
        bsbVar2 = this.n1;
        if (bsbVar2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, g2i.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), wueVar);
        this.q1 = radialProgressView22;
        int i522 = ave.xi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(pm.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, g2i.e(48, 48, 17));
        TextView textView222 = new TextView(getContext());
        this.p1 = textView222;
        int M222 = pm.M(24.0f);
        int u052 = ave.u0(i522, this.K0);
        int i622 = ave.zi;
        int u0222 = ave.u0(i622, this.K0);
        rq9 h032 = ave.h0(M222, M222, M222, M222, u052, u0222, u0222);
        xve M322 = bwe.M(i522);
        xve M422 = bwe.M(i622);
        textView222.setBackground(h032);
        bwe.j(textView222, h032, M322, M422, wueVar);
        textView222.setEllipsize(truncateAt22);
        textView222.setGravity(17);
        textView222.setSingleLine(true);
        textView222.setText(rf6.M0(z4 ? 2131745703 : 2131745699, null));
        bwe.X(textView222, ave.Bi, wueVar);
        textView222.setTextSize(1, 14.0f);
        textView222.setTypeface(pm.o());
        textView222.setOnClickListener(new View.OnClickListener() { // from class: tz5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final wz5 wz5Var = wz5.this;
                iqb iqbVar52 = wz5Var.o1;
                final byte b2 = 0;
                pm.i3(new Runnable() { // from class: uz5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        wz5 wz5Var2 = wz5Var;
                        switch (b222) {
                            case 0:
                                if (!wz5Var2.L) {
                                    wz5Var2.p1.setVisibility(4);
                                    wz5Var2.q1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                wz5Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                bsb bsbVar82 = wz5Var.n1;
                boolean z7 = z4;
                if (bsbVar82 != null || iqbVar52 == null) {
                    tce tceVar = new tce();
                    tceVar.hash = wz5Var.l1;
                    ConnectionsManager.getInstance(wz5Var.a).sendRequest(tceVar, new lb7(wz5Var, j, z7, tceVar), 2);
                } else {
                    final byte b22 = 1;
                    gg7.w1(wz5Var.a).k(iqbVar52.id, zhf.h(wz5Var.a).f(), null, null, true, new Runnable() { // from class: uz5
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            wz5 wz5Var2 = wz5Var;
                            switch (b222) {
                                case 0:
                                    if (!wz5Var2.L) {
                                        wz5Var2.p1.setVisibility(4);
                                        wz5Var2.q1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    wz5Var2.dismiss();
                                    break;
                            }
                        }
                    }, new y51(wz5Var, z7, (byte) 8));
                }
            }
        });
        frameLayout222.addView(textView222, g2i.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView322 = new TextView(getContext());
        textView322.setGravity(17);
        textView322.setTextSize(1, 14.0f);
        textView322.setText(rf6.M0(z4 ? 2131745701 : 2131745697, null));
        bwe.X(textView322, i422, wueVar);
        linearLayout2.addView(textView322, g2i.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static CharSequence y0(TextView textView, bsb bsbVar, int i) {
        String str = bsbVar.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), pm.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void z0(Context context, e eVar, j41 j41Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (j41Var == null) {
            j41Var = j41.b0(eVar);
        }
        z31 z31Var = new z31(context, eVar.getResourceProvider());
        z31Var.a.f(R.raw.timer_3, 28, 28, null);
        z31Var.b.setText(rf6.M0(2131745690, null));
        z31Var.c.setText(z ? rf6.M0(2131745700, null) : rf6.M0(2131745696, null));
        j41Var.b(z31Var, 2750).j();
    }

    @Override // sy0
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.I0 != this.k1 || (u0 = ave.u0(ave.X5, this.K0)) == this.I0) {
                return;
            }
            E(u0);
            this.k1 = this.I0;
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
