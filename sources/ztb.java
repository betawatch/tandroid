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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ztb extends LinearLayout {
    public final int a;
    public final long b;
    public final bsa c;
    public final ad0 d;
    public final mf0 e;
    public final wq8 f;
    public final jo h;
    public db7 n;
    public boolean r;
    public boolean s;
    public cnc w;
    public boolean x;
    public float y;

    public ztb(int i, long j, cyb cybVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ka1 ka1Var = new ka1((byte) 9, context, this);
        ka1Var.P(mv8.d(null, i, j, gyb.I.o()));
        bsa bsaVar = new bsa(context, i);
        this.c = bsaVar;
        ka1Var.addView(bsaVar, l3f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new ad0((cyb) null);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        ka1Var.addView(mf0Var, l3f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ka1Var, l3f.r(-1, -2, 7));
        wq8 wq8Var = new wq8(context, 0, null, cybVar);
        this.f = wq8Var;
        EditTextBoldCursor textView = wq8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        wq8Var.setTextRight(uv7.y1);
        ImageView k = jo4.k(context, R.drawable.menu_delete_old);
        izb.s(k, gyb.s6, cybVar, PorterDuff.Mode.SRC_IN);
        wq8Var.addView(k, l3f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        v9f.a(k);
        byte b = 3;
        k.setOnClickListener(new k(textView, b));
        jo joVar = new jo(context, false, true, false);
        this.h = joVar;
        joVar.n = false;
        joVar.setTypeface(bm.o());
        izb.U(joVar, gyb.k7, cybVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(17);
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        wq8Var.addView(joVar, l3f.d(56, 50.0f, uv7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new sm6(this, (byte) 19));
        addView(wq8Var, l3f.r(-1, -2, 7));
        bsaVar.setDelegate(new hza(this, textView, false, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final cyb cybVar) {
        String str2;
        int i2;
        vy0 vy0Var;
        int i3;
        int i4;
        boolean z4;
        vy0 vy0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        TLRPC.Chat M0 = oj7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        vy0 g = ss9.g(1, cybVar, context, true);
        LinearLayout i7 = ss9.i(context, 1);
        g.N = i7;
        int i8 = z5 ? -6988581 : z ? -12539616 : -6905171;
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageResource(R.drawable.large_user_tag);
        mf0Var.setBackground(gyb.H(bm.M(80.0f), i8));
        i7.addView(mf0Var, l3f.t(80, 80, 49, 0, 18, 0, 0));
        int i9 = gyb.A6;
        TextView b = obf.b(context, 20.0f, i9, true, null);
        b.setGravity(17);
        b.setText(ki6.M0(z5 ? 2131743833 : z ? 2131743841 : 2131743835, null));
        i7.addView(b, l3f.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = obf.b(context, 14.0f, i9, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(bm.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752166;
            } else if (z) {
                i5 = 2131752167;
            } else {
                str2 = "";
            }
            str2 = ki6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                vy0Var = g;
                spannableStringBuilder.setSpan(new fs4(gyb.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(bm.J2(bm.V2(ki6.a0(null, null, !z5 ? 2131743834 : z ? 2131743842 : 2131743836, wlc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                i7.addView(b2, l3f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                i7.addView(linearLayout, l3f.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    wtb wtbVar = new wtb(context, i6);
                    wtbVar.setDelegate(new xtb(i4 == 1, z5));
                    ytb ytbVar = new ytb(context, wtbVar);
                    ytbVar.P(mv8.d(null, i6, j, gyb.I.o()));
                    ytbVar.addView(wtbVar, l3f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(ytbVar, l3f.q(0, -1, 1.0f, uv7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    ytbVar.setClipToOutline(true);
                    ytbVar.setOutlineProvider(new ttb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = oj7.s1(i6).y1(user.id);
                    tL_message.peer_id = oj7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    db7 db7Var = new db7(i6, tL_message, true, false);
                    db7Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new xc8(bm.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new xc8(bm.M(160.0f)), 2, 3, 33);
                    db7Var.v = spannableStringBuilder2;
                    wtbVar.i6 = true;
                    wtbVar.n6 = bf2.T(M0) && M0.megagroup;
                    db7Var.n0(null);
                    wtbVar.B3(db7Var, null, false, false, false, false);
                    wtbVar.setTranslationX(-bm.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                o61 i10 = n4c.i(24, cybVar, context, true);
                z4 = (!bf2.w(25, M0) && (!z || ((!z2 && z3) || wlc.D(user)))) || (bf2.h(M0) && wlc.D(user));
                if (!z4 && !bf2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = obf.b(context, 12.0f, gyb.s6, false, null);
                    ss9.p(b3, 1, null, 2131752538);
                    i7.addView(b3, l3f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                i7.addView(i10, l3f.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i10.setText(v4b.g2(ki6.M0(2131743446, null)));
                    vy0 vy0Var3 = vy0Var;
                    i10.setOnClickListener(new msb(vy0Var3, zArr, (byte) 3));
                    vy0Var2 = vy0Var3;
                } else {
                    final vy0 vy0Var4 = vy0Var;
                    i10.setText(ki6.M0(wlc.D(user) ? TextUtils.isEmpty(str) ? 2131743840 : 2131743838 : TextUtils.isEmpty(str) ? 2131743839 : 2131743837, null));
                    vy0Var2 = vy0Var4;
                    i10.setOnClickListener(new View.OnClickListener() { // from class: rtb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            vy0.this.dismiss();
                            ztb.c(context, i, j, user, str, z, z2, cybVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            oj7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                vy0Var2.O0 = true;
                vy0Var2.p0(gyb.X5);
                vy0Var2.n(new wn1(zArr, (byte) 8));
                if (oj7.e1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    vy0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, cybVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        vy0Var = g;
        Paint paint = new Paint(1);
        paint.setColor(gyb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new vtb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(bm.J2(bm.V2(ki6.a0(null, null, !z5 ? 2131743834 : z ? 2131743842 : 2131743836, wlc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        i7.addView(b2, l3f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        i7.addView(linearLayout2, l3f.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        o61 i102 = n4c.i(24, cybVar, context, true);
        if (bf2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = obf.b(context, 12.0f, gyb.s6, false, null);
            ss9.p(b32, 1, null, 2131752538);
            i7.addView(b32, l3f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        i7.addView(i102, l3f.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        vy0Var2.O0 = true;
        vy0Var2.p0(gyb.X5);
        vy0Var2.n(new wn1(zArr2, (byte) 8));
        if (oj7.e1().getInt("showchattagsinfo", 3) <= 0) {
        }
        vy0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, cyb cybVar) {
        oj7 s1 = oj7.s1(i);
        s1.M0(Long.valueOf(-j));
        vy0 g = ss9.g(1, cybVar, context, true);
        LinearLayout i2 = ss9.i(context, 1);
        g.N = i2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = gyb.A6;
        TextView b = obf.b(context, 20.0f, i3, true, null);
        b.setText(ki6.M0(2131748345, null));
        linearLayout.addView(b, l3f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        izb.s(imageView, i3, cybVar, PorterDuff.Mode.SRC_IN);
        int i4 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i4, cybVar), 1, bm.M(18.0f));
        ezb M = izb.M(i4);
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M, cybVar);
        linearLayout.addView(imageView, l3f.t(32, 32, 21, 0, 0, 10, 0));
        i2.addView(linearLayout, l3f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final o61 i5 = n4c.i(24, cybVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i5.setText(ki6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748350 : z3 ? 2131748351 : 2131748352, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        ztb ztbVar = new ztb(i, j, cybVar, context);
        ztbVar.setClipToOutline(true);
        ztbVar.setOutlineProvider(new utb());
        izb.h(gyb.X5, cybVar, ztbVar);
        ztbVar.a(user, str, z, z2, new cnc() { // from class: qtb
            @Override // cnc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i5.i(ki6.M0((isEmpty && !z && z5) ? 2131748350 : z5 ? 2131748351 : 2131748352, null), true, true);
            }
        });
        i2.addView(ztbVar, l3f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        qvb qvbVar = new qvb(22, cybVar, context);
        qvbVar.setText(wlc.D(user) ? ki6.M0(2131748347, null) : ki6.a0(null, null, 2131748346, wlc.r(user)));
        i2.addView(qvbVar, l3f.t(-1, -2, 7, 0, 0, 0, 0));
        i2.addView(i5, l3f.t(-1, 48, 7, 14, 19, 14, 12));
        g.O0 = true;
        g.p0(gyb.U6);
        i5.setOnClickListener(new lh1(i5, ztbVar, s1, j, user, strArr, i, g, (!TextUtils.isEmpty(str) || z || z2) ? false : true, cybVar));
        imageView.setOnClickListener(new lh(g, (byte) 6));
        g.show();
        EditTextBoldCursor textView = ztbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, cnc cncVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = oj7.s1(i).y1(user.id);
        oj7 s1 = oj7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        db7 db7Var = new db7(i, tL_message, true, false);
        this.n = db7Var;
        db7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = bm.q;
        spannableStringBuilder.setSpan(new xc8((int) Math.min(point.x * 0.5f, bm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new xc8((int) Math.min(point.x * 0.44f, bm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        bsa bsaVar = this.c;
        bsaVar.i6 = z3;
        bsaVar.n6 = bf2.T(M0) && M0.megagroup;
        this.n.n0(null);
        bsaVar.B3(this.n, null, false, false, false, false);
        ad0 ad0Var = this.d;
        ad0Var.q(user);
        this.e.g(user, ad0Var);
        this.w = cncVar;
        this.x = true;
        this.f.o(str, ki6.M0((!TextUtils.isEmpty(str) || z) ? 2131748348 : 2131748349, null), false);
        this.x = false;
    }
}
