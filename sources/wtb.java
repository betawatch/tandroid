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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wtb extends LinearLayout {
    public final int a;
    public final long b;
    public final zra c;
    public final ad0 d;
    public final mf0 e;
    public final uq8 f;
    public final jo h;
    public bb7 n;
    public boolean r;
    public boolean s;
    public zmc w;
    public boolean x;
    public float y;

    public wtb(int i, long j, ayb aybVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ka1 ka1Var = new ka1((byte) 9, context, this);
        ka1Var.P(kv8.d(null, i, j, eyb.I.o()));
        zra zraVar = new zra(context, i);
        this.c = zraVar;
        ka1Var.addView(zraVar, j3f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new ad0((ayb) null);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        ka1Var.addView(mf0Var, j3f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ka1Var, j3f.r(-1, -2, 7));
        uq8 uq8Var = new uq8(context, 0, null, aybVar);
        this.f = uq8Var;
        EditTextBoldCursor textView = uq8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        uq8Var.setTextRight(sv7.y1);
        ImageView k = jo4.k(context, R.drawable.menu_delete_old);
        gzb.s(k, eyb.s6, aybVar, PorterDuff.Mode.SRC_IN);
        uq8Var.addView(k, j3f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        t9f.a(k);
        byte b = 3;
        k.setOnClickListener(new k(textView, b));
        jo joVar = new jo(context, false, true, false);
        this.h = joVar;
        joVar.n = false;
        joVar.setTypeface(bm.o());
        gzb.U(joVar, eyb.k7, aybVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(17);
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        uq8Var.addView(joVar, j3f.d(56, 50.0f, sv7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new qm6(this, (byte) 19));
        addView(uq8Var, j3f.r(-1, -2, 7));
        zraVar.setDelegate(new fza(this, textView, false, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final ayb aybVar) {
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
        TLRPC.Chat M0 = mj7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        vy0 g = qs9.g(1, aybVar, context, true);
        LinearLayout i7 = qs9.i(context, 1);
        g.N = i7;
        int i8 = z5 ? -6988581 : z ? -12539616 : -6905171;
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageResource(R.drawable.large_user_tag);
        mf0Var.setBackground(eyb.H(bm.M(80.0f), i8));
        i7.addView(mf0Var, j3f.t(80, 80, 49, 0, 18, 0, 0));
        int i9 = eyb.A6;
        TextView b = mbf.b(context, 20.0f, i9, true, null);
        b.setGravity(17);
        b.setText(ii6.M0(z5 ? 2131743833 : z ? 2131743841 : 2131743835, null));
        i7.addView(b, j3f.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = mbf.b(context, 14.0f, i9, false, null);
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
            str2 = ii6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                vy0Var = g;
                spannableStringBuilder.setSpan(new fs4(eyb.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(bm.J2(bm.V2(ii6.a0(null, null, !z5 ? 2131743834 : z ? 2131743842 : 2131743836, tlc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                i7.addView(b2, j3f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                i7.addView(linearLayout, j3f.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (i4 < i3) {
                    ttb ttbVar = new ttb(context, i6);
                    ttbVar.setDelegate(new utb(i4 == 1, z5));
                    vtb vtbVar = new vtb(context, ttbVar);
                    vtbVar.P(kv8.d(null, i6, j, eyb.I.o()));
                    vtbVar.addView(ttbVar, j3f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(vtbVar, j3f.q(0, -1, 1.0f, sv7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    vtbVar.setClipToOutline(true);
                    vtbVar.setOutlineProvider(new qtb());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = mj7.s1(i6).y1(user.id);
                    tL_message.peer_id = mj7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    bb7 bb7Var = new bb7(i6, tL_message, true, false);
                    bb7Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new vc8(bm.M(200.0f)), 0, 1, 33);
                    i3 = 2;
                    spannableStringBuilder2.setSpan(new vc8(bm.M(160.0f)), 2, 3, 33);
                    bb7Var.v = spannableStringBuilder2;
                    ttbVar.i6 = true;
                    ttbVar.n6 = bf2.T(M0) && M0.megagroup;
                    bb7Var.n0(null);
                    ttbVar.B3(bb7Var, null, false, false, false, false);
                    ttbVar.setTranslationX(-bm.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                }
                o61 i10 = l4c.i(24, aybVar, context, true);
                z4 = (!bf2.w(25, M0) && (!z || ((!z2 && z3) || tlc.D(user)))) || (bf2.h(M0) && tlc.D(user));
                if (!z4 && !bf2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = mbf.b(context, 12.0f, eyb.s6, false, null);
                    qs9.p(b3, 1, null, 2131752538);
                    i7.addView(b3, j3f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                i7.addView(i10, j3f.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i10.setText(t4b.g2(ii6.M0(2131743446, null)));
                    vy0 vy0Var3 = vy0Var;
                    i10.setOnClickListener(new jsb(vy0Var3, zArr, (byte) 3));
                    vy0Var2 = vy0Var3;
                } else {
                    final vy0 vy0Var4 = vy0Var;
                    i10.setText(ii6.M0(tlc.D(user) ? TextUtils.isEmpty(str) ? 2131743840 : 2131743838 : TextUtils.isEmpty(str) ? 2131743839 : 2131743837, null));
                    vy0Var2 = vy0Var4;
                    i10.setOnClickListener(new View.OnClickListener() { // from class: otb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            vy0.this.dismiss();
                            wtb.c(context, i, j, user, str, z, z2, aybVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            mj7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                vy0Var2.O0 = true;
                vy0Var2.p0(eyb.X5);
                vy0Var2.n(new wn1(zArr, (byte) 8));
                if (mj7.e1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    vy0Var2.show();
                } else {
                    c(context, i, j, user, str, z, z2, aybVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        vy0Var = g;
        Paint paint = new Paint(1);
        paint.setColor(eyb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new stb(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(bm.J2(bm.V2(ii6.a0(null, null, !z5 ? 2131743834 : z ? 2131743842 : 2131743836, tlc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        i7.addView(b2, j3f.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        i7.addView(linearLayout2, j3f.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        o61 i102 = l4c.i(24, aybVar, context, true);
        if (bf2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = mbf.b(context, 12.0f, eyb.s6, false, null);
            qs9.p(b32, 1, null, 2131752538);
            i7.addView(b32, j3f.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        i7.addView(i102, j3f.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        vy0Var2.O0 = true;
        vy0Var2.p0(eyb.X5);
        vy0Var2.n(new wn1(zArr2, (byte) 8));
        if (mj7.e1().getInt("showchattagsinfo", 3) <= 0) {
        }
        vy0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, ayb aybVar) {
        mj7 s1 = mj7.s1(i);
        s1.M0(Long.valueOf(-j));
        vy0 g = qs9.g(1, aybVar, context, true);
        LinearLayout i2 = qs9.i(context, 1);
        g.N = i2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = eyb.A6;
        TextView b = mbf.b(context, 20.0f, i3, true, null);
        b.setText(ii6.M0(2131748345, null));
        linearLayout.addView(b, j3f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        gzb.s(imageView, i3, aybVar, PorterDuff.Mode.SRC_IN);
        int i4 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i4, aybVar), 1, bm.M(18.0f));
        czb M = gzb.M(i4);
        imageView.setBackground(c0);
        gzb.j(imageView, c0, null, M, aybVar);
        linearLayout.addView(imageView, j3f.t(32, 32, 21, 0, 0, 10, 0));
        i2.addView(linearLayout, j3f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final o61 i5 = l4c.i(24, aybVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i5.setText(ii6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748350 : z3 ? 2131748351 : 2131748352, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        wtb wtbVar = new wtb(i, j, aybVar, context);
        wtbVar.setClipToOutline(true);
        wtbVar.setOutlineProvider(new rtb());
        gzb.h(eyb.X5, aybVar, wtbVar);
        wtbVar.a(user, str, z, z2, new zmc() { // from class: ntb
            @Override // zmc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i5.i(ii6.M0((isEmpty && !z && z5) ? 2131748350 : z5 ? 2131748351 : 2131748352, null), true, true);
            }
        });
        i2.addView(wtbVar, j3f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        ovb ovbVar = new ovb(22, aybVar, context);
        ovbVar.setText(tlc.D(user) ? ii6.M0(2131748347, null) : ii6.a0(null, null, 2131748346, tlc.r(user)));
        i2.addView(ovbVar, j3f.t(-1, -2, 7, 0, 0, 0, 0));
        i2.addView(i5, j3f.t(-1, 48, 7, 14, 19, 14, 12));
        g.O0 = true;
        g.p0(eyb.U6);
        i5.setOnClickListener(new lh1(i5, wtbVar, s1, j, user, strArr, i, g, (!TextUtils.isEmpty(str) || z || z2) ? false : true, aybVar));
        imageView.setOnClickListener(new lh(g, (byte) 6));
        g.show();
        EditTextBoldCursor textView = wtbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, zmc zmcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = mj7.s1(i).y1(user.id);
        mj7 s1 = mj7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        bb7 bb7Var = new bb7(i, tL_message, true, false);
        this.n = bb7Var;
        bb7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = bm.q;
        spannableStringBuilder.setSpan(new vc8((int) Math.min(point.x * 0.5f, bm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new vc8((int) Math.min(point.x * 0.44f, bm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        zra zraVar = this.c;
        zraVar.i6 = z3;
        zraVar.n6 = bf2.T(M0) && M0.megagroup;
        this.n.n0(null);
        zraVar.B3(this.n, null, false, false, false, false);
        ad0 ad0Var = this.d;
        ad0Var.q(user);
        this.e.g(user, ad0Var);
        this.w = zmcVar;
        this.x = true;
        this.f.o(str, ii6.M0((!TextUtils.isEmpty(str) || z) ? 2131748348 : 2131748349, null), false);
        this.x = false;
    }
}
