// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xld extends LinearLayout {
    public final int a;
    public final long b;
    public final b0b c;
    public final je0 d;
    public final vg0 e;
    public final vx8 f;
    public final ip h;
    public hh7 n;
    public boolean r;
    public boolean s;
    public ege w;
    public boolean x;
    public float y;

    public xld(int i, long j, bqd bqdVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        tb1 tb1Var = new tb1((byte) 9, context, this);
        tb1Var.O(n29.d(null, i, j, fqd.I.o()));
        b0b b0bVar = new b0b(context, i);
        this.c = b0bVar;
        tb1Var.addView(b0bVar, hyg.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new je0((bqd) null);
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        vg0Var.setRoundRadius(an.M(21.0f));
        tb1Var.addView(vg0Var, hyg.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(tb1Var, hyg.r(-1, -2, 7));
        vx8 vx8Var = new vx8(context, 0, null, bqdVar);
        this.f = vx8Var;
        EditTextBoldCursor textView = vx8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        vx8Var.setTextRight(q28.y1);
        ImageView l = jl4.l(context, R.drawable.menu_delete_old);
        hrd.s(l, fqd.s6, bqdVar, PorterDuff.Mode.SRC_IN);
        vx8Var.addView(l, hyg.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        y4h.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        ip ipVar = new ip(context, false, true, false);
        this.h = ipVar;
        ipVar.n = false;
        ipVar.setTypeface(an.o());
        hrd.U(ipVar, fqd.k7, bqdVar);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setGravity(17);
        ipVar.setAllowCancel(true);
        ipVar.setScaleProperty(0.6f);
        vx8Var.addView(ipVar, hyg.d(56, 50.0f, q28.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new gs6(this, (byte) 21));
        addView(vx8Var, hyg.r(-1, -2, 7));
        b0bVar.setDelegate(new y4b(this, textView, false, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final bqd bqdVar) {
        String str2;
        int i2;
        d01 d01Var;
        int i3;
        int i4;
        boolean z4;
        d01 d01Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        TLRPC.Chat O0 = wp7.w1(i6).O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        d01 h = dd9.h(1, bqdVar, context, true);
        LinearLayout j2 = dd9.j(context, 1);
        h.Q = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        vg0 vg0Var = new vg0(context);
        vg0Var.setImageResource(R.drawable.large_user_tag);
        vg0Var.setBackground(fqd.I(an.M(80.0f), i7));
        j2.addView(vg0Var, hyg.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = fqd.A6;
        TextView b = q7h.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(oo6.M0(z5 ? 2131743726 : z ? 2131743734 : 2131743728, null));
        j2.addView(b, hyg.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = q7h.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(an.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752130;
            } else if (z) {
                i5 = 2131752131;
            } else {
                str2 = "";
            }
            str2 = oo6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                d01Var = h;
                spannableStringBuilder.setSpan(new yw4(fqd.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(an.L2(an.X2(oo6.a0(null, null, !z5 ? 2131743727 : z ? 2131743735 : 2131743729, nee.k(user, true), O0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, hyg.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, hyg.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    uld uldVar = new uld(context, i6);
                    uldVar.setDelegate(new vld(i4 == 1, z5));
                    wld wldVar = new wld(context, uldVar);
                    wldVar.O(n29.d(null, i6, j, fqd.I.o()));
                    wldVar.addView(uldVar, hyg.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(wldVar, hyg.q(0, -1, 1.0f, q28.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    wldVar.setClipToOutline(true);
                    wldVar.setOutlineProvider(new rld());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = wp7.w1(i6).C1(user.id);
                    tL_message.peer_id = wp7.w1(i6).C1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    hh7 hh7Var = new hh7(i6, tL_message, true, false);
                    hh7Var.m2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new uj8(an.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new uj8(an.M(160.0f)), 2, 3, 33);
                    hh7Var.v = spannableStringBuilder2;
                    uldVar.l6 = true;
                    uldVar.q6 = xg2.T(O0) && O0.megagroup;
                    pwa.y();
                    hh7Var.o0(null);
                    pwa.x();
                    uldVar.M3(hh7Var, null, false, false, false);
                    uldVar.setTranslationX(-an.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                y71 g = uwb.g(24, bqdVar, context, true);
                z4 = (!xg2.w(25, O0) && (!z || ((!z2 && z3) || nee.D(user)))) || (xg2.h(O0) && nee.D(user));
                if (!z4 && !xg2.w(25, O0) && !O0.creator && O0.admin_rights == null && !z2) {
                    TextView b3 = q7h.b(context, 12.0f, fqd.s6, false, null);
                    dd9.p(b3, 1, null, 2131752506);
                    j2.addView(b3, hyg.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(g, hyg.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    g.setText(hdb.k2(oo6.M0(2131743337, null)));
                    d01 d01Var3 = d01Var;
                    g.setOnClickListener(new kkd(d01Var3, zArr, (byte) 3));
                    d01Var2 = d01Var3;
                } else {
                    final d01 d01Var4 = d01Var;
                    g.setText(oo6.M0(nee.D(user) ? TextUtils.isEmpty(str) ? 2131743733 : 2131743731 : TextUtils.isEmpty(str) ? 2131743732 : 2131743730, null));
                    d01Var2 = d01Var4;
                    g.setOnClickListener(new View.OnClickListener() { // from class: pld
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            d01.this.dismiss();
                            xld.c(context, i, j, user, str, z, z2, bqdVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            wp7.g1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                d01Var2.R0 = true;
                d01Var2.q0(fqd.X5);
                d01Var2.m(new ip1(zArr, (byte) 8));
                if (wp7.g1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    d01Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, bqdVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        d01Var = h;
        Paint paint = new Paint(1);
        paint.setColor(fqd.q1(0.1f, i2));
        spannableStringBuilder.setSpan(new tld(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(an.L2(an.X2(oo6.a0(null, null, !z5 ? 2131743727 : z ? 2131743735 : 2131743729, nee.k(user, true), O0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, hyg.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, hyg.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        y71 g2 = uwb.g(24, bqdVar, context, true);
        if (xg2.w(25, O0)) {
        }
        if (!z4) {
            TextView b32 = q7h.b(context, 12.0f, fqd.s6, false, null);
            dd9.p(b32, 1, null, 2131752506);
            j2.addView(b32, hyg.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(g2, hyg.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        d01Var2.R0 = true;
        d01Var2.q0(fqd.X5);
        d01Var2.m(new ip1(zArr2, (byte) 8));
        if (wp7.g1().getInt("showchattagsinfo", 3) <= 0) {
        }
        d01Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, bqd bqdVar) {
        wp7 w1 = wp7.w1(i);
        w1.O0(Long.valueOf(-j));
        d01 h = dd9.h(1, bqdVar, context, true);
        LinearLayout j2 = dd9.j(context, 1);
        h.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = fqd.A6;
        TextView b = q7h.b(context, 20.0f, i2, true, null);
        b.setText(oo6.M0(2131748266, null));
        linearLayout.addView(b, hyg.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        hrd.s(imageView, i2, bqdVar, PorterDuff.Mode.SRC_IN);
        int i3 = fqd.c6;
        f3a d0 = fqd.d0(fqd.u0(i3, bqdVar), 1, an.M(18.0f));
        drd M = hrd.M(i3);
        imageView.setBackground(d0);
        hrd.j(imageView, d0, null, M, bqdVar);
        linearLayout.addView(imageView, hyg.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, hyg.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final y71 g = uwb.g(24, bqdVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        g.setText(oo6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748271 : z3 ? 2131748272 : 2131748273, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        xld xldVar = new xld(i, j, bqdVar, context);
        xldVar.setClipToOutline(true);
        xldVar.setOutlineProvider(new sld());
        hrd.h(fqd.X5, bqdVar, xldVar);
        xldVar.a(user, str, z, z2, new ege() { // from class: old
            @Override // ege
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                g.i(oo6.M0((isEmpty && !z && z5) ? 2131748271 : z5 ? 2131748272 : 2131748273, null), true, true);
            }
        });
        j2.addView(xldVar, hyg.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        ond ondVar = new ond(22, bqdVar, context);
        ondVar.setText(nee.D(user) ? oo6.M0(2131748268, null) : oo6.a0(null, null, 2131748267, nee.r(user)));
        j2.addView(ondVar, hyg.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(g, hyg.t(-1, 48, 7, 14, 19, 14, 12));
        h.R0 = true;
        h.q0(fqd.U6);
        g.setOnClickListener(new cj1(g, xldVar, w1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, bqdVar));
        imageView.setOnClickListener(new li(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = xldVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, ege egeVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = wp7.w1(i).C1(user.id);
        wp7 w1 = wp7.w1(i);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        hh7 hh7Var = new hh7(i, tL_message, true, false);
        this.n = hh7Var;
        hh7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = an.q;
        spannableStringBuilder.setSpan(new uj8((int) Math.min(point.x * 0.5f, an.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new uj8((int) Math.min(point.x * 0.44f, an.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
        boolean z3 = O0 != null;
        b0b b0bVar = this.c;
        b0bVar.l6 = z3;
        b0bVar.q6 = xg2.T(O0) && O0.megagroup;
        pwa.y();
        this.n.o0(null);
        pwa.x();
        b0bVar.M3(this.n, null, false, false, false);
        je0 je0Var = this.d;
        je0Var.q(user);
        this.e.g(user, je0Var);
        this.w = egeVar;
        this.x = true;
        this.f.o(str, oo6.M0((!TextUtils.isEmpty(str) || z) ? 2131748269 : 2131748270, null), false);
        this.x = false;
    }
}
