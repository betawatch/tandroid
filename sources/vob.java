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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vob extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final ysb c;
    public final mna d;
    public final bc0 e;
    public final ne0 f;
    public final om8 h;
    public final hn n;
    public a87 r;
    public boolean s;
    public boolean w;
    public shc x;
    public boolean y;

    public vob(int i, long j, ysb ysbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = ysbVar;
        setOrientation(1);
        k91 k91Var = new k91((byte) 9, context, this);
        k91Var.U(dr8.d(null, i, j, ctb.I.o()));
        mna mnaVar = new mna(context, i);
        this.d = mnaVar;
        k91Var.addView(mnaVar, uxe.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new bc0((ysb) null);
        ne0 ne0Var = new ne0(context);
        this.f = ne0Var;
        ne0Var.setRoundRadius(gl.M(21.0f));
        k91Var.addView(ne0Var, uxe.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(k91Var, uxe.r(-1, -2, 7));
        om8 om8Var = new om8(context, 0, null, ysbVar);
        this.h = om8Var;
        EditTextBoldCursor textView = om8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        om8Var.setTextRight(nr7.y1);
        ImageView k = of4.k(context, R.drawable.menu_delete_old);
        aub.s(k, ctb.y6, ysbVar, PorterDuff.Mode.SRC_IN);
        om8Var.addView(k, uxe.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        f4f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        hn hnVar = new hn(context, false, true, false);
        this.n = hnVar;
        hnVar.n = false;
        hnVar.setTypeface(gl.o());
        aub.U(hnVar, ctb.q7, ysbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setGravity(17);
        hnVar.setAllowCancel(true);
        hnVar.setScaleProperty(0.6f);
        om8Var.addView(hnVar, uxe.d(56, 50.0f, nr7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new vk6(this, (byte) 17));
        addView(om8Var, uxe.r(-1, -2, 7));
        mnaVar.setDelegate(new pob(this, textView, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final TLRPC.User user, final String str, final boolean z, final boolean z2, boolean z3, final ysb ysbVar) {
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
        ysb ysbVar2 = ysbVar;
        TLRPC.Chat M0 = fg7.s1(i6).M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        yx0 h = mm9.h(1, ysbVar2, context, true);
        LinearLayout i7 = mm9.i(context, 1);
        h.N = i7;
        int i8 = z5 ? -6988581 : z ? -12539616 : -6905171;
        ne0 ne0Var = new ne0(context);
        ne0Var.setImageResource(R.drawable.large_user_tag);
        ne0Var.setBackground(ctb.K(gl.M(80.0f), i8));
        i7.addView(ne0Var, uxe.t(80, 80, 49, 0, 18, 0, 0));
        int i9 = ctb.G6;
        TextView b = u5f.b(context, 20.0f, i9, true, null);
        b.setGravity(17);
        b.setText(ve6.M0(z5 ? 2131743922 : z ? 2131743930 : 2131743924, null));
        i7.addView(b, uxe.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = u5f.b(context, 14.0f, i9, false, null);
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
            str2 = ve6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                yx0Var = h;
                spannableStringBuilder.setSpan(new hq4(ctb.ee, null), 0, spannableStringBuilder.length(), 33);
                b2.setText(gl.H2(gl.T2(ve6.a0(null, null, !z5 ? 2131743923 : z ? 2131743931 : 2131743925, ogc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
                i7.addView(b2, uxe.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                i7.addView(linearLayout, uxe.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                for (i3 = 2; i4 < i3; i3 = 2) {
                    sob sobVar = new sob(context, i6);
                    sobVar.setDelegate(new tob(i4 == 1, z5));
                    uob uobVar = new uob(context, ysbVar2, sobVar);
                    uobVar.U(dr8.d(null, i6, j, ctb.I.o()));
                    uobVar.addView(sobVar, uxe.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(uobVar, uxe.q(0, -1, 1.0f, nr7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    uobVar.setClipToOutline(true);
                    uobVar.setOutlineProvider(new oob());
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.from_id = fg7.s1(i6).y1(user.id);
                    tL_message.peer_id = fg7.s1(i6).y1(j);
                    tL_message.message = "";
                    tL_message.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    tL_message.out = false;
                    a87 a87Var = new a87(i6, tL_message, true, false);
                    a87Var.l2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new n88(gl.M(200.0f)), 0, 1, 33);
                    spannableStringBuilder2.setSpan(new n88(gl.M(160.0f)), 2, 3, 33);
                    a87Var.v = spannableStringBuilder2;
                    sobVar.f6 = true;
                    sobVar.k6 = ae2.T(M0) && M0.megagroup;
                    a87Var.n0(null);
                    sobVar.z3(a87Var, null, false, false, false, false);
                    sobVar.setTranslationX(-gl.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                    ysbVar2 = ysbVar;
                }
                o51 i10 = nsb.i(24, ysbVar, context, true);
                z4 = (!ae2.w(25, M0) && (!z || ((!z2 && z3) || ogc.D(user)))) || (ae2.h(M0) && ogc.D(user));
                if (!z4 && !ae2.w(25, M0) && !M0.creator && M0.admin_rights == null && !z2) {
                    TextView b3 = u5f.b(context, 12.0f, ctb.y6, false, null);
                    mm9.p(b3, 1, null, 2131752536);
                    i7.addView(b3, uxe.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                i7.addView(i10, uxe.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    i10.setText(wza.f2(ve6.M0(2131743535, null)));
                    yx0 yx0Var3 = yx0Var;
                    i10.setOnClickListener(new gnb(yx0Var3, zArr, (byte) 2));
                    yx0Var2 = yx0Var3;
                } else {
                    final yx0 yx0Var4 = yx0Var;
                    i10.setText(ve6.M0(ogc.D(user) ? TextUtils.isEmpty(str) ? 2131743929 : 2131743927 : TextUtils.isEmpty(str) ? 2131743928 : 2131743926, null));
                    yx0Var2 = yx0Var4;
                    i10.setOnClickListener(new View.OnClickListener() { // from class: mob
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            yx0.this.dismiss();
                            vob.c(context, i, j, user, str, z, z2, ysbVar);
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
                yx0Var2.p0(ctb.d6);
                yx0Var2.n(new cn1(zArr, (byte) 8));
                if (fg7.e1().getInt("showchattagsinfo", 3) > 0 && z4) {
                    c(context, i, j, user, str, z, z2, ysbVar);
                    return;
                }
                yx0Var2.show();
            }
            i2 = -12539616;
        }
        yx0Var = h;
        Paint paint = new Paint(1);
        paint.setColor(ctb.p1(0.1f, i2));
        spannableStringBuilder.setSpan(new rob(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        b2.setText(gl.H2(gl.T2(ve6.a0(null, null, !z5 ? 2131743923 : z ? 2131743931 : 2131743925, ogc.k(user, true), M0.title)), spannableStringBuilder, "un1"));
        i7.addView(b2, uxe.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        i7.addView(linearLayout2, uxe.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (i4 < i3) {
        }
        o51 i102 = nsb.i(24, ysbVar, context, true);
        if (ae2.w(25, M0)) {
        }
        if (!z4) {
            TextView b32 = u5f.b(context, 12.0f, ctb.y6, false, null);
            mm9.p(b32, 1, null, 2131752536);
            i7.addView(b32, uxe.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        i7.addView(i102, uxe.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        yx0Var2.O0 = true;
        yx0Var2.p0(ctb.d6);
        yx0Var2.n(new cn1(zArr2, (byte) 8));
        if (fg7.e1().getInt("showchattagsinfo", 3) > 0) {
        }
        yx0Var2.show();
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, ysb ysbVar) {
        fg7 s1 = fg7.s1(i);
        s1.M0(Long.valueOf(-j));
        yx0 h = mm9.h(1, ysbVar, context, true);
        LinearLayout i2 = mm9.i(context, 1);
        h.N = i2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = ctb.G6;
        TextView b = u5f.b(context, 20.0f, i3, true, null);
        b.setText(ve6.M0(2131748373, null));
        linearLayout.addView(b, uxe.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        aub.s(imageView, i3, ysbVar, PorterDuff.Mode.SRC_IN);
        int i4 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i4, ysbVar), 1, gl.M(18.0f));
        wtb M = aub.M(i4);
        imageView.setBackground(f0);
        aub.j(imageView, f0, null, M, ysbVar);
        linearLayout.addView(imageView, uxe.t(32, 32, 21, 0, 0, 10, 0));
        i2.addView(linearLayout, uxe.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final o51 i5 = nsb.i(24, ysbVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        i5.setText(ve6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748378 : z3 ? 2131748379 : 2131748380, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        vob vobVar = new vob(i, j, ysbVar, context);
        vobVar.setClipToOutline(true);
        vobVar.setOutlineProvider(new qob());
        aub.h(ctb.d6, ysbVar, vobVar);
        vobVar.a(user, str, z, z2, new shc() { // from class: lob
            @Override // shc
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                i5.i(ve6.M0((isEmpty && !z && z5) ? 2131748378 : z5 ? 2131748379 : 2131748380, null), true, true);
            }
        });
        i2.addView(vobVar, uxe.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        lqb lqbVar = new lqb(22, ysbVar, context);
        lqbVar.setText(ogc.D(user) ? ve6.M0(2131748375, null) : ve6.a0(null, null, 2131748374, ogc.r(user)));
        i2.addView(lqbVar, uxe.t(-1, -2, 7, 0, 0, 0, 0));
        i2.addView(i5, uxe.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(ctb.a7);
        i5.setOnClickListener(new ng1(i5, vobVar, s1, j, user, strArr, i, h, (!TextUtils.isEmpty(str) || z || z2) ? false : true, ysbVar));
        imageView.setOnClickListener(new qg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = vobVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, shc shcVar) {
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
        a87 a87Var = new a87(i, tL_message, true, false);
        this.r = a87Var;
        a87Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = gl.q;
        spannableStringBuilder.setSpan(new n88((int) Math.min(point.x * 0.5f, gl.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new n88((int) Math.min(point.x * 0.44f, gl.M(160.0f))), 2, 3, 33);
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
        this.x = shcVar;
        this.y = true;
        this.h.o(str, ve6.M0((!TextUtils.isEmpty(str) || z) ? 2131748376 : 2131748377, null), false);
        this.y = false;
    }
}
