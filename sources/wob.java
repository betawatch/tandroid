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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wob extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final atb c;
    public final mna d;
    public final bc0 e;
    public final ne0 f;
    public final pm8 h;
    public final hn n;
    public z77 r;
    public boolean s;
    public boolean w;
    public vhc x;
    public boolean y;

    public wob(int i, long j, atb atbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = atbVar;
        setOrientation(1);
        k91 k91Var = new k91((byte) 9, context, this);
        k91Var.U(er8.d(null, i, j, etb.I.o()));
        mna mnaVar = new mna(context, i);
        this.d = mnaVar;
        k91Var.addView(mnaVar, vxe.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new bc0((atb) null);
        ne0 ne0Var = new ne0(context);
        this.f = ne0Var;
        ne0Var.setRoundRadius(gl.M(21.0f));
        k91Var.addView(ne0Var, vxe.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(k91Var, vxe.r(-1, -2, 7));
        pm8 pm8Var = new pm8(context, 0, null, atbVar);
        this.h = pm8Var;
        EditTextBoldCursor textView = pm8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        pm8Var.setTextRight(or7.y1);
        ImageView k = nf4.k(context, R.drawable.menu_delete_old);
        cub.s(k, etb.y6, atbVar, PorterDuff.Mode.SRC_IN);
        pm8Var.addView(k, vxe.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        g4f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        hn hnVar = new hn(context, false, true, false);
        this.n = hnVar;
        hnVar.n = false;
        hnVar.setTypeface(gl.o());
        cub.U(hnVar, etb.q7, atbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setGravity(17);
        hnVar.setAllowCancel(true);
        hnVar.setScaleProperty(0.6f);
        pm8Var.addView(hnVar, vxe.d(56, 50.0f, or7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new uk6(this, (byte) 17));
        addView(pm8Var, vxe.r(-1, -2, 7));
        mnaVar.setDelegate(new qob(this, textView, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final atb atbVar) {
        String str2;
        int i2;
        yx0 yx0Var;
        int i3;
        int i4;
        boolean z4;
        yx0 yx0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        atb atbVar2 = atbVar;
        TLRPC.Chat M0 = fg7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        yx0 h = nm9.h(1, atbVar2, context, true);
        LinearLayout i7 = nm9.i(context, 1);
        h.N = i7;
        int i8 = z5 ? -6988581 : z ? -12539616 : -6905171;
        ne0 ne0Var = new ne0(context);
        ne0Var.setImageResource(R.drawable.large_user_tag);
        ne0Var.setBackground(etb.K(gl.M(80.0f), i8));
        i7.addView(ne0Var, vxe.t(80, 80, 49, 0, 18, 0, 0));
        int i9 = etb.G6;
        TextView b = v5f.b(context, 20.0f, i9, true, null);
        b.setGravity(17);
        b.setText(ue6.M0(z5 ? 2131743920 : z ? 2131743928 : 2131743922, null));
        i7.addView(b, vxe.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = v5f.b(context, 14.0f, i9, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(gl.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752164;
            } else if (z) {
                i5 = 2131752165;
            } else {
                str2 = "";
            }
            str2 = ue6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                yx0Var = h;
                spannableStringBuilder.setSpan(new gq4(etb.ee, null), 0, spannableStringBuilder.length(), 33);
                b2.setText(gl.H2(gl.T2(ue6.a0(null, null, !z5 ? 2131743921 : z ? 2131743929 : 2131743923, rgc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                i7.addView(b2, vxe.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                i7.addView(linearLayout, vxe.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                for (i3 = 2; i4 < i3; i3 = 2) {
                    tob tobVar = new tob(context, i6);
                    tobVar.setDelegate(new uob(i4 == 1, z5));
                    vob vobVar = new vob(context, atbVar2, tobVar);
                    vobVar.U(er8.d(null, i6, j, etb.I.o()));
                    vobVar.addView(tobVar, vxe.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(vobVar, vxe.q(0, -1, 1.0f, or7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    vobVar.setClipToOutline(true);
                    vobVar.setOutlineProvider(new pob());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = fg7.s1(i6).y1(user.id);
                    tL_message.peer_id = fg7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    z77 z77Var = new z77(i6, tL_message, true, false);
                    z77Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new o88(gl.M(200.0f)), 0, 1, 33);
                    spannableStringBuilder2.setSpan(new o88(gl.M(160.0f)), 2, 3, 33);
                    z77Var.v = spannableStringBuilder2;
                    tobVar.f6 = true;
                    tobVar.k6 = ae2.T(M0) && M0.megagroup;
                    z77Var.n0(null);
                    tobVar.z3(z77Var, null, false, false, false, false);
                    tobVar.setTranslationX(-gl.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                    atbVar2 = atbVar;
                }
                o51 i10 = psb.i(24, atbVar, context, true);
                z4 = (!ae2.w(25, M0) && (!z || ((!z2 && z3) || rgc.D(user)))) || (ae2.h(M0) && rgc.D(user));
                if (!z4 && !ae2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = v5f.b(context, 12.0f, etb.y6, false, null);
                    nm9.p(b3, 1, null, 2131752536);
                    i7.addView(b3, vxe.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                i7.addView(i10, vxe.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i10.setText(xza.f2(ue6.M0(2131743533, null)));
                    yx0 yx0Var3 = yx0Var;
                    i10.setOnClickListener(new hnb(yx0Var3, zArr, (byte) 2));
                    yx0Var2 = yx0Var3;
                } else {
                    final yx0 yx0Var4 = yx0Var;
                    i10.setText(ue6.M0(rgc.D(user) ? TextUtils.isEmpty(str) ? 2131743927 : 2131743925 : TextUtils.isEmpty(str) ? 2131743926 : 2131743924, null));
                    yx0Var2 = yx0Var4;
                    i10.setOnClickListener(new View.OnClickListener() { // from class: nob
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            yx0.this.dismiss();
                            wob.c(context, i, j, user, str, z, z2, atbVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            fg7.e1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                yx0Var2.O0 = true;
                yx0Var2.p0(etb.d6);
                yx0Var2.n(new cn1(zArr, (byte) 8));
                if (fg7.e1().getInt("showchattagsinfo", 3) > 0 && z4) {
                    c(context, i, j, user, str, z, z2, atbVar);
                    return;
                }
                yx0Var2.show();
            }
            i2 = -12539616;
        }
        yx0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(etb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new sob(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        b2.setText(gl.H2(gl.T2(ue6.a0(null, null, !z5 ? 2131743921 : z ? 2131743929 : 2131743923, rgc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        i7.addView(b2, vxe.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        i7.addView(linearLayout2, vxe.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        o51 i102 = psb.i(24, atbVar, context, true);
        if (ae2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = v5f.b(context, 12.0f, etb.y6, false, null);
            nm9.p(b32, 1, null, 2131752536);
            i7.addView(b32, vxe.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        i7.addView(i102, vxe.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        yx0Var2.O0 = true;
        yx0Var2.p0(etb.d6);
        yx0Var2.n(new cn1(zArr2, (byte) 8));
        if (fg7.e1().getInt("showchattagsinfo", 3) > 0) {
        }
        yx0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, atb atbVar) {
        fg7 s1 = fg7.s1(i);
        s1.M0(Long.valueOf(-j));
        yx0 h = nm9.h(1, atbVar, context, true);
        LinearLayout i2 = nm9.i(context, 1);
        h.N = i2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = etb.G6;
        TextView b = v5f.b(context, 20.0f, i3, true, null);
        b.setText(ue6.M0(2131748373, null));
        linearLayout.addView(b, vxe.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        cub.s(imageView, i3, atbVar, PorterDuff.Mode.SRC_IN);
        int i4 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i4, atbVar), 1, gl.M(18.0f));
        ytb M = cub.M(i4);
        imageView.setBackground(f0);
        cub.j(imageView, f0, null, M, atbVar);
        linearLayout.addView(imageView, vxe.t(32, 32, 21, 0, 0, 10, 0));
        i2.addView(linearLayout, vxe.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final o51 i5 = psb.i(24, atbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i5.setText(ue6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748378 : z3 ? 2131748379 : 2131748380, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        wob wobVar = new wob(i, j, atbVar, context);
        wobVar.setClipToOutline(true);
        wobVar.setOutlineProvider(new rob());
        cub.h(etb.d6, atbVar, wobVar);
        wobVar.a(user, str, z, z2, new vhc() { // from class: mob
            @Override // vhc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i5.i(ue6.M0((isEmpty && !z && z5) ? 2131748378 : z5 ? 2131748379 : 2131748380, null), true, true);
            }
        });
        i2.addView(wobVar, vxe.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        nqb nqbVar = new nqb(22, atbVar, context);
        nqbVar.setText(rgc.D(user) ? ue6.M0(2131748375, null) : ue6.a0(null, null, 2131748374, rgc.r(user)));
        i2.addView(nqbVar, vxe.t(-1, -2, 7, 0, 0, 0, 0));
        i2.addView(i5, vxe.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(etb.a7);
        i5.setOnClickListener(new ng1(i5, wobVar, s1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, atbVar));
        imageView.setOnClickListener(new qg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = wobVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, vhc vhcVar) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.a;
        tL_message.from_id = fg7.s1(i).y1(user.id);
        fg7 s1 = fg7.s1(i);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        z77 z77Var = new z77(i, tL_message, true, false);
        this.r = z77Var;
        z77Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = gl.q;
        spannableStringBuilder.setSpan(new o88((int) Math.min(point.x * 0.5f, gl.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new o88((int) Math.min(point.x * 0.44f, gl.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
        boolean z3 = M0 != null;
        mna mnaVar = this.d;
        mnaVar.f6 = z3;
        mnaVar.k6 = ae2.T(M0) && M0.megagroup;
        this.r.n0(null);
        mnaVar.z3(this.r, null, false, false, false, false);
        bc0 bc0Var = this.e;
        bc0Var.q(user);
        this.f.g(user, bc0Var);
        this.x = vhcVar;
        this.y = true;
        this.h.o(str, ue6.M0((!TextUtils.isEmpty(str) || z) ? 2131748376 : 2131748377, null), false);
        this.y = false;
    }
}
