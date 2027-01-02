// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z00 extends nz0 implements ww4 {
    public static final a61[] j2 = new a61[1];
    public static final qqe[] k2 = new qqe[1];
    public final cwc R1;
    public final long S1;
    public final LinearLayout T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final a61 W1;
    public final a61 X1;
    public final a61 Y1;
    public final a61 Z1;
    public final qqe a2;
    public final p b2;
    public final TableRow c2;
    public final e61 d2;
    public final x76 e2;
    public final x76 f2;
    public tw4 g2;
    public final CharSequence h2;
    public jgf i2;

    public z00(Context context, ave aveVar, long j, cwc cwcVar, oz4 oz4Var) {
        super(context, null, false, false, 1, aveVar);
        boolean z;
        cxc cxcVar;
        ArrayList<zwc> arrayList;
        int i;
        int i2;
        String a0;
        String G;
        cxc cxcVar2;
        this.R1 = cwcVar;
        long j3 = cwcVar.id;
        this.S1 = j3;
        this.D1 = pm.M(6.0f);
        this.t1 = 0.2f;
        D();
        String str = cwcVar.title;
        String str2 = str == null ? "Gift" : str;
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        a aVar = new a(context, aveVar);
        aVar.M(-1, false);
        aVar.setOccupyStatusBar(false);
        U0(aVar, context, aveVar, cwcVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.addView(aVar, f2i.o(-1, -2));
        linearLayout.addView(frameLayout);
        v00 v00Var = new v00(context, this.a, aveVar, (byte) 0);
        v00Var.h0 = true;
        v00Var.h(cwcVar, false, false, false, false, false);
        v00Var.setImageSize(pm.M(100.0f));
        v00Var.setImageLayer(7);
        v00Var.N.setVisibility(8);
        frameLayout.addView(v00Var, f2i.d(jq7.N1, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = eve.A6;
        fwe.X(textView, i3, aveVar);
        linearLayout.addView(textView, f2i.t(-1, -2, 17, 20, 0, 20, 6));
        x76 x76Var = new x76(context, null);
        this.e2 = x76Var;
        x76Var.setGravity(17);
        x76Var.setText(TextUtils.concat(pm.X2(md6.G(cwcVar.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", pm.J2(pm.S2(md6.M0(2131750237, null), -1, 0, new t00(context, aveVar, cwcVar, (byte) 0), null), true, pm.M(2.6666667f), pm.M(1.0f))));
        x76Var.setTextSize(1, 14.0f);
        fwe.X(x76Var, i3, aveVar);
        int i4 = eve.D6;
        fwe.G(x76Var, i4, aveVar);
        linearLayout.addView(x76Var, f2i.t(-1, -2, 17, 20, 0, 20, 4));
        rqe rqeVar = new rqe(context, aveVar);
        String M0 = md6.M0(2131750203, null);
        a61[] a61VarArr = j2;
        rqeVar.g(M0, "", null, a61VarArr);
        this.W1 = a61VarArr[0];
        rqeVar.g(md6.M0(2131750204, null), "", null, a61VarArr);
        this.X1 = a61VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(rqeVar, f2i.e(-1, -2, jq7.D1));
        this.b2 = new p(this, new yh5[1], frameLayout2, (byte) 3);
        TableRow g = rqeVar.g(md6.M0(2131749248, null), "", null, a61VarArr);
        this.c2 = g;
        final byte b = 1;
        g.setOnClickListener(new View.OnClickListener(this) { // from class: u00
            public final /* synthetic */ z00 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                z00 z00Var = this.b;
                switch (b2) {
                    case 0:
                        new gn8(40, (ave) null, z00Var.getContext()).show();
                        break;
                    default:
                        z00Var.W0();
                        break;
                }
            }
        });
        this.Y1 = a61VarArr[0];
        qqe[] qqeVarArr = k2;
        rqeVar.g("", "", qqeVarArr, a61VarArr);
        this.Z1 = a61VarArr[0];
        this.a2 = qqeVarArr[0];
        linearLayout.addView(frameLayout2, f2i.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        x76 x76Var2 = new x76(context, aveVar);
        this.f2 = x76Var2;
        x76Var2.setGravity(17);
        x76Var2.setTextSize(1, 16.0f);
        fwe.X(x76Var2, i4, aveVar);
        fwe.G(x76Var2, i4, aveVar);
        x76Var2.setOnClickListener(new b0(this, new boolean[1], aveVar, (byte) 9));
        bai.b(x76Var2, 0.02f, 1.5f);
        if (cwcVar.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new pn(cwcVar.sticker, x76Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.h2 = spannableStringBuilder;
        } else {
            z = false;
            this.h2 = "";
        }
        e61 e61Var = new e61(aveVar, context, true);
        this.d2 = e61Var;
        e61Var.f();
        final int i5 = z;
        e61Var.setOnClickListener(new p00(this, j, context, aveVar, oz4Var, (byte) 0));
        FrameLayout.LayoutParams d = f2i.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(e61Var, d);
        a89 a89Var = this.m1;
        int i8 = this.v0;
        a89Var.setPadding(i8, i5, i8, pm.M(64.0f));
        this.i2.O(i5);
        tw4 l = xw4.c(this.a).l(j3, this);
        this.g2 = l;
        if (l != null && (cxcVar2 = l.f) != null) {
            if (cxcVar2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                rqeVar.g(md6.M0(2131750211, null), md6.E(this.g2.f.total_rounds, ','), null, null);
            } else {
                String M02 = md6.M0(2131750212, null);
                String E = md6.E(this.g2.f.current_round, ',');
                String E2 = md6.E(this.g2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                rqeVar.g(M02, md6.a0(null, null, 2131747360, objArr), null, null);
            }
        }
        tw4 tw4Var = this.g2;
        if (tw4Var != null && (cxcVar = tw4Var.f) != null && (arrayList = cxcVar.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                zwc zwcVar = this.g2.f.rounds.get(i9);
                int i10 = size - 1;
                tw4 tw4Var2 = this.g2;
                if (i9 < i10) {
                    i = 1;
                    i2 = tw4Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = tw4Var2.f.total_rounds;
                }
                int i11 = zwcVar.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = md6.a0(null, null, 2131750210, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = md6.a0(null, null, 2131750208, objArr3);
                }
                int i12 = zwcVar.num;
                int i13 = zwcVar.duration;
                if (i12 == i2) {
                    String c0 = md6.c0(i13);
                    String c02 = md6.c0(zwcVar.current_window);
                    Integer valueOf3 = Integer.valueOf(zwcVar.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = md6.a0(null, null, 2131750209, objArr4);
                } else {
                    G = md6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                rqeVar.g(a0, G, null, null);
            }
        }
        tw4 tw4Var3 = this.g2;
        if (tw4Var3 != null && tw4Var3.h != null) {
            byte b2 = 1;
            x00 x00Var = new x00(this, context, aveVar, new q00(this, i5), new t20(b2), new t20(b2), new t20(b2), new t20(b2), new t20(b2), new t20(b2));
            x00Var.d(new fsa(1, 1));
            x00Var.setPreviewingAttributes(this.g2.h);
            x00Var.removeView(x00Var.U);
            this.U1.addView(x00Var, i5, f2i.e(-1, jq7.K4, 48));
            TextView textView2 = new TextView(context);
            this.V1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(pm.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            tw4 tw4Var4 = this.g2;
            if (tw4Var4.g != null) {
                textView2.setText(md6.M0(2131750243, null));
            } else if (tw4Var4.g(ConnectionsManager.getInstance(yhf.w0).getCurrentTime())) {
                textView2.setText(md6.M0(2131750006, null));
            } else {
                textView2.setText(md6.M0(2131750007, null));
            }
            textView2.setBackground(eve.X(i5, 285212671, 13, 13));
            textView2.setPadding(pm.M(12.0f), i5, pm.M(12.0f), i5);
            TextView m = qm8.m(this.U1, textView2, f2i.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            m.setTypeface(pm.o());
            m.setTextSize(1, 21.0f);
            m.setText(str2);
            m.setGravity(17);
            m.setTextColor(-1);
            TextView m2 = qm8.m(this.U1, m, f2i.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            m2.setTextSize(1, 13.0f);
            m2.setText(pm.J2(md6.M0(2131750230, null), i5, pm.M(2.6666667f), pm.M(1.0f)));
            m2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            m2.setGravity(17);
            m2.setTextColor(-1342177281);
            m2.setOnClickListener(new View.OnClickListener(this) { // from class: u00
                public final /* synthetic */ z00 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = i5;
                    z00 z00Var = this.b;
                    switch (b22) {
                        case 0:
                            new gn8(40, (ave) null, z00Var.getContext()).show();
                            break;
                        default:
                            z00Var.W0();
                            break;
                    }
                }
            });
            bai.b(m2, 0.02f, 1.5f);
            this.U1.addView(m2, f2i.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            v00Var.setVisibility(8);
            textView.setVisibility(8);
            this.e2.setVisibility(8);
            x76 x76Var3 = new x76(context, aveVar);
            x76Var3.setGravity(17);
            x76Var3.setTextSize(1, 16.0f);
            int i14 = eve.D6;
            fwe.X(x76Var3, i14, aveVar);
            fwe.G(x76Var3, i14, aveVar);
            x76Var3.setOnClickListener(new b0(this, context, aveVar, (byte) 8));
            bai.b(x76Var3, 0.02f, 1.5f);
            this.T1.addView(x76Var3, f2i.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            yf0 yf0Var = new yf0(dj0.i(swc.class, this.g2.h));
            long j4 = cwcVar.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                swc swcVar = (swc) yf0Var.e();
                if (swcVar != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new pn(swcVar.document, x76Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = md6.E(j4, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            x76Var3.setText(pm.J2(md6.V(null, null, 2131750198, objArr5), true, pm.M(2.6666667f), pm.M(1.0f)));
        }
        this.T1.addView(this.f2, f2i.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        Y0(i5);
    }

    public static void U0(a aVar, Context context, ave aveVar, cwc cwcVar) {
        aVar.setActionBarMenuOnItemClick(new y00(cwcVar, aveVar, context));
        t7 a = aVar.y().a(0, R.drawable.ic_ab_other);
        a.setContentDescription(md6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, R.drawable.msg_info, md6.M0(2131747932, null));
        a.e(3, R.drawable.menu_feature_links, md6.M0(2131751685, null));
        a.e(2, R.drawable.msg_share, md6.M0(2131744981, null));
    }

    public static void V0(Context context, ave aveVar, int i, long j, long j3, oz4 oz4Var) {
        xw4 c = xw4.c(i);
        ji jiVar = new ji(context, aveVar, i, j, oz4Var);
        tw4 b = c.b(j3);
        if (b != null) {
            jiVar.a(b, null);
            return;
        }
        rw4 rw4Var = new rw4(c, jiVar, j3, (byte) 0);
        y4c y4cVar = new y4c();
        y4cVar.gift_id = j3;
        fie fieVar = new fie();
        fieVar.auction = y4cVar;
        fieVar.version = 0;
        c.getConnectionsManager().sendRequestTyped(fieVar, new mc((byte) 0), new de2(c, rw4Var, (byte) 15));
    }

    public static void X0(cwc cwcVar, ave aveVar, Context context) {
        if (context == null || cwcVar == null) {
            return;
        }
        ny0 g = s98.g(1, null, context, false);
        ay0 ay0Var = g.z0;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setPadding(pm.M(17.0f), pm.M(17.0f), pm.M(17.0f), pm.M(17.0f));
        imageView.setImageResource(R.drawable.filled_gift_sell_24);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        int i = eve.xi;
        paint.setColor(eve.u0(i, aveVar));
        bwe M = fwe.M(i);
        imageView.setBackground(shapeDrawable);
        fwe.j(imageView, shapeDrawable, M, null, aveVar);
        linearLayout.addView(imageView, f2i.t(80, 80, 17, 0, 21, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setText(md6.M0(2131749684, null));
        textView.setTextSize(1, 20.0f);
        int i2 = eve.A6;
        fwe.X(textView, i2, aveVar);
        linearLayout.addView(textView, f2i.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        vd4.v(14.0f, 2131749683, 1, textView2, null);
        fwe.X(textView2, i2, aveVar);
        linearLayout.addView(textView2, f2i.t(-1, -2, 17, 20, 0, 20, 16));
        hn8 hn8Var = new hn8(context, aveVar);
        int i3 = cwcVar.gifts_per_round;
        hn8Var.a.l(md6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
        int i4 = cwcVar.gifts_per_round;
        hn8Var.b.setText(md6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
        hn8Var.d.setVisibility(8);
        ImageView imageView2 = hn8Var.c;
        imageView2.setImageResource(R.drawable.menu_top_bidders_24);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        fwe.s(imageView2, i2, aveVar, mode);
        linearLayout.addView(hn8Var, f2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        hn8 hn8Var2 = new hn8(context, aveVar);
        hn8Var2.a.l(md6.M0(2131749690, null), false);
        hn8Var2.b.setText(md6.G(cwcVar.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
        hn8Var2.d.setVisibility(8);
        ImageView imageView3 = hn8Var2.c;
        imageView3.setImageResource(R.drawable.menu_carryover_24);
        fwe.s(imageView3, i2, aveVar, mode);
        linearLayout.addView(hn8Var2, f2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        hn8 hn8Var3 = new hn8(context, aveVar);
        hn8Var3.a.l(md6.M0(2131749686, null), false);
        hn8Var3.b.setText(md6.M0(2131749685, null));
        hn8Var3.d.setVisibility(8);
        ImageView imageView4 = hn8Var3.c;
        imageView4.setImageResource(R.drawable.menu_bid_refund_24);
        fwe.s(imageView4, i2, aveVar, mode);
        linearLayout.addView(hn8Var3, f2i.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        e61 e61Var = new e61(aveVar, context, true);
        e61Var.setOnClickListener(new r00(ay0Var, (byte) 0));
        e61Var.i(bta.l2(md6.M0(2131743239, null)), false, true);
        linearLayout.addView(e61Var, f2i.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        g.Q = linearLayout;
        g.show();
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 11), this.K0);
        this.i2 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return "";
    }

    public final void W0() {
        dxc dxcVar;
        tw4 tw4Var = this.g2;
        if (tw4Var == null || (dxcVar = tw4Var.g) == null || tw4Var.d.title == null) {
            return;
        }
        this.b2.a(this.Y1, md6.a0(null, null, 2131750169, Long.valueOf(dxcVar.average_price), this.g2.d.title));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y0(boolean z) {
        int i;
        int i2;
        int i3;
        tw4 tw4Var;
        TableRow tableRow;
        tw4 tw4Var2 = this.g2;
        e61 e61Var = this.d2;
        if (tw4Var2 != null) {
            dxc dxcVar = tw4Var2.g;
            a61 a61Var = this.X1;
            a61 a61Var2 = this.W1;
            if (dxcVar != null) {
                a61Var2.setText(md6.x(dxcVar.start_date, true));
                a61Var.setText(md6.x(this.g2.g.end_date, true));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oxa.j1(false, "⭐️ ".concat(md6.E(this.g2.g.average_price, ',')), 0.8f, null));
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) b61.b("?", new q00(this, (byte) 1), this.K0, null));
                this.Y1.setText(spannableStringBuilder);
            } else {
                if (tw4Var2.f != null) {
                    a61Var2.setText(md6.x(r0.start_date, true));
                    a61Var.setText(md6.x(this.g2.f.end_date, true));
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    boolean g = this.g2.g(currentTime);
                    tw4 tw4Var3 = this.g2;
                    if (g) {
                        e61Var.g(md6.a0(null, null, 2131750215, md6.c0(tw4Var3.f.start_date - currentTime)), z);
                    } else {
                        e61Var.g(md6.a0(null, null, 2131750201, md6.c0(tw4Var3.f.end_date - currentTime)), z);
                    }
                }
            }
        }
        tw4 tw4Var4 = this.g2;
        cwc cwcVar = this.R1;
        if (tw4Var4 != null) {
            if (tw4Var4.f()) {
                i = 0;
            } else {
                cxc cxcVar = this.g2.f;
                if (cxcVar != null) {
                    i = cxcVar.gifts_left;
                }
            }
            i2 = cwcVar.availability_total;
            a61 a61Var3 = this.Z1;
            qqe qqeVar = this.a2;
            if (i != i2) {
                qqeVar.setText(md6.M0(2131750213, null));
                a61Var3.setText(md6.E(i2, ','));
            } else {
                qqeVar.setText(md6.M0(2131750214, null));
                a61Var3.setText(md6.G(i, "Gift2Availability4Value", md6.E(i2, ',')));
            }
            i3 = this.g2.e.acquired_count;
            x76 x76Var = this.f2;
            if (i3 <= 0) {
                x76Var.setVisibility(0);
                x76Var.setText(TextUtils.concat(pm.J2(md6.F("Gift2AuctionsItemsBought2", i3, this.h2), true, pm.M(2.6666667f), pm.M(1.0f))));
            } else {
                x76Var.setVisibility(8);
            }
            tw4Var = this.g2;
            tableRow = this.c2;
            if ((tw4Var != null || tw4Var.g == null) && !cwcVar.sold_out) {
                tableRow.setVisibility(8);
                e61Var.i(md6.M0(2131750231, null), z, true);
            }
            String M0 = md6.M0(2131750244, null);
            x76 x76Var2 = this.e2;
            x76Var2.setText(M0);
            fwe.X(x76Var2, eve.k7, this.K0);
            tableRow.setVisibility(0);
            e61Var.i(md6.M0(2131747363, null), z, true);
            e61Var.g(null, z);
            return;
        }
        i = cwcVar.availability_remains;
        i2 = cwcVar.availability_total;
        a61 a61Var32 = this.Z1;
        qqe qqeVar2 = this.a2;
        if (i != i2) {
        }
        i3 = this.g2.e.acquired_count;
        x76 x76Var3 = this.f2;
        if (i3 <= 0) {
        }
        tw4Var = this.g2;
        tableRow = this.c2;
        if (tw4Var != null) {
        }
        tableRow.setVisibility(8);
        e61Var.i(md6.M0(2131750231, null), z, true);
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        xw4.c(this.a).n(this.S1, this);
        super.dismiss();
    }

    @Override // ww4
    public final void q(tw4 tw4Var) {
        this.g2 = tw4Var;
        Y0(true);
    }
}
