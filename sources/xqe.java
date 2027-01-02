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
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xqe extends LinearLayout {
    public final int a;
    public final long b;
    public final lt0 c;
    public final md0 d;
    public final vf0 e;
    public final jk8 f;
    public final xo h;
    public n57 n;
    public boolean r;
    public boolean s;
    public xjf w;
    public boolean x;
    public float y;

    public xqe(int i, long j, ave aveVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        w91 w91Var = new w91((byte) 9, context, this);
        w91Var.O(ro8.d(null, i, j, eve.I.o()));
        lt0 lt0Var = new lt0(context, i, (byte) 2);
        this.c = lt0Var;
        w91Var.addView(lt0Var, f2i.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new md0((ave) null);
        vf0 vf0Var = new vf0(context);
        this.e = vf0Var;
        vf0Var.setRoundRadius(pm.M(21.0f));
        w91Var.addView(vf0Var, f2i.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(w91Var, f2i.r(-1, -2, 7));
        jk8 jk8Var = new jk8(context, 0, null, aveVar);
        this.f = jk8Var;
        EditTextBoldCursor textView = jk8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        jk8Var.setTextRight(jq7.y1);
        ImageView m = vd4.m(context, R.drawable.menu_delete_old);
        fwe.s(m, eve.s6, aveVar, PorterDuff.Mode.SRC_IN);
        jk8Var.addView(m, f2i.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        bai.a(m);
        m.setOnClickListener(new j(textView, (byte) 3));
        xo xoVar = new xo(context, false, true, false);
        this.h = xoVar;
        xoVar.n = false;
        xoVar.setTypeface(pm.o());
        fwe.U(xoVar, eve.k7, aveVar);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setGravity(17);
        xoVar.setAllowCancel(true);
        xoVar.setScaleProperty(0.6f);
        jk8Var.addView(xoVar, f2i.d(56, 50.0f, jq7.B1, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new qcb(this, (byte) 1));
        addView(jk8Var, f2i.r(-1, -2, 7));
        lt0Var.setDelegate(new u38(this, textView, (byte) 22));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0286 A[EDGE_INSN: B:49:0x0286->B:50:0x0286 BREAK  A[LOOP:0: B:27:0x017b->B:43:0x0255], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(final Context context, final int i, final long j, final w8d w8dVar, final String str, final boolean z, final boolean z2, boolean z3, final ave aveVar) {
        String str2;
        int i2;
        ny0 ny0Var;
        int i3;
        int i4;
        boolean z4;
        ny0 ny0Var2;
        int i5;
        int i6 = i;
        boolean z5 = z2;
        jlb O0 = rd7.w1(i6).O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        ny0 g = s98.g(1, aveVar, context, true);
        LinearLayout j2 = s98.j(context, 1);
        g.Q = j2;
        int i7 = z5 ? -6988581 : z ? -12539616 : -6905171;
        vf0 vf0Var = new vf0(context);
        vf0Var.setImageResource(R.drawable.large_user_tag);
        vf0Var.setBackground(eve.I(pm.M(80.0f), i7));
        j2.addView(vf0Var, f2i.t(80, 80, 49, 0, 18, 0, 0));
        int i8 = eve.A6;
        TextView b = wdi.b(context, 20.0f, i8, true, null);
        b.setGravity(17);
        b.setText(md6.M0(z5 ? 2131743628 : z ? 2131743636 : 2131743630, null));
        j2.addView(b, f2i.d(-1, -2.0f, 49, 32.0f, 15.0f, 32.0f, 0.0f));
        TextView b2 = wdi.b(context, 14.0f, i8, false, null);
        b2.setGravity(17);
        b2.setLineSpacing(pm.M(3.0f), 1.0f);
        if (str == null) {
            if (z5) {
                i5 = 2131752130;
            } else if (z) {
                i5 = 2131752131;
            } else {
                str2 = "";
            }
            str2 = md6.M0(i5, null);
        } else {
            str2 = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (z5) {
            i2 = -6988581;
        } else {
            if (!z) {
                ny0Var = g;
                spannableStringBuilder.setSpan(new to4(eve.Yd, null), 0, spannableStringBuilder.length(), 33);
                i3 = 2;
                b2.setText(pm.L2(pm.X2(md6.a0(null, null, !z5 ? 2131743629 : z ? 2131743637 : 2131743631, hif.k(w8dVar, true), O0.title)), spannableStringBuilder, "un1"));
                j2.addView(b2, f2i.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                j2.addView(linearLayout, f2i.t(-1, -2, 7, 16, 0, 16, 16));
                i4 = 0;
                while (true) {
                    byte b3 = 3;
                    if (i4 < i3) {
                        break;
                    }
                    lt0 lt0Var = new lt0(context, i6, b3);
                    lt0Var.setDelegate(new wqe(i4 == 1, z5));
                    qy4 qy4Var = new qy4(context, lt0Var);
                    qy4Var.O(ro8.d(null, i6, j, eve.I.o()));
                    qy4Var.addView(lt0Var, f2i.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
                    linearLayout.addView(qy4Var, f2i.q(0, -1, 1.0f, jq7.D1, i4 == 1 ? 6 : 0, 0, i4 == 0 ? 6 : 0, 0));
                    qy4Var.setClipToOutline(true);
                    qy4Var.setOutlineProvider(new jk((byte) 20));
                    lgc lgcVar = new lgc();
                    lgcVar.from_id = rd7.w1(i6).C1(w8dVar.id);
                    lgcVar.peer_id = rd7.w1(i6).C1(j);
                    lgcVar.message = "";
                    lgcVar.date = ConnectionsManager.getInstance(i6).getCurrentTime();
                    lgcVar.out = false;
                    n57 n57Var = new n57(i6, lgcVar, true, false);
                    n57Var.m2 = true;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("_\n_  ");
                    spannableStringBuilder2.setSpan(new z68(pm.M(200.0f)), 0, 1, 33);
                    spannableStringBuilder2.setSpan(new z68(pm.M(160.0f)), 2, 3, 33);
                    n57Var.v = spannableStringBuilder2;
                    lt0Var.l6 = true;
                    lt0Var.q6 = lc2.T(O0) && O0.megagroup;
                    yda.y();
                    n57Var.o0(null);
                    yda.x();
                    lt0Var.O3(n57Var, null, false, false, false);
                    lt0Var.setTranslationX(-pm.M(140.0f));
                    i4++;
                    i6 = i;
                    z5 = z2;
                    i3 = 2;
                }
                e61 g2 = dja.g(24, aveVar, context, true);
                z4 = (!lc2.w(25, O0) && (!z || ((!z2 && z3) || hif.D(w8dVar)))) || (lc2.h(O0) && hif.D(w8dVar));
                if (!z4 && !lc2.w(25, O0) && !O0.creator && O0.admin_rights == null && !z2) {
                    TextView b4 = wdi.b(context, 12.0f, eve.s6, false, null);
                    s98.o(b4, 1, null, 2131752506);
                    j2.addView(b4, f2i.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
                }
                j2.addView(g2, f2i.t(-1, 48, 7, 16, 16, 16, 16));
                final boolean[] zArr = new boolean[1];
                if (z4) {
                    g2.setText(bta.l2(md6.M0(2131743239, null)));
                    ny0 ny0Var3 = ny0Var;
                    g2.setOnClickListener(new ppe(ny0Var3, zArr, (byte) 2));
                    ny0Var2 = ny0Var3;
                } else {
                    final ny0 ny0Var4 = ny0Var;
                    g2.setText(md6.M0(hif.D(w8dVar) ? TextUtils.isEmpty(str) ? 2131743635 : 2131743633 : TextUtils.isEmpty(str) ? 2131743634 : 2131743632, null));
                    ny0Var2 = ny0Var4;
                    g2.setOnClickListener(new View.OnClickListener() { // from class: tqe
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ny0.this.dismiss();
                            xqe.c(context, i, j, w8dVar, str, z, z2, aveVar);
                            boolean[] zArr2 = zArr;
                            if (zArr2[0]) {
                                return;
                            }
                            rd7.g1().edit().putInt("showchattagsinfo", 0).apply();
                            zArr2[0] = true;
                        }
                    });
                }
                ny0Var2.R0 = true;
                ny0Var2.q0(eve.X5);
                ny0Var2.m(new tm1(zArr, (byte) 8));
                if (rd7.g1().getInt("showchattagsinfo", 3) <= 0 || !z4) {
                    ny0Var2.show();
                } else {
                    c(context, i, j, w8dVar, str, z, z2, aveVar);
                    return;
                }
            }
            i2 = -12539616;
        }
        ny0Var = g;
        Paint paint = new Paint(1);
        paint.setColor(eve.q1(0.1f, i2));
        spannableStringBuilder.setSpan(new vqe(i2, paint, str2), 0, spannableStringBuilder.length(), 33);
        i3 = 2;
        b2.setText(pm.L2(pm.X2(md6.a0(null, null, !z5 ? 2131743629 : z ? 2131743637 : 2131743631, hif.k(w8dVar, true), O0.title)), spannableStringBuilder, "un1"));
        j2.addView(b2, f2i.d(-1, -2.0f, 49, 32.0f, 10.0f, 32.0f, 25.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j2.addView(linearLayout2, f2i.t(-1, -2, 7, 16, 0, 16, 16));
        i4 = 0;
        while (true) {
            byte b32 = 3;
            if (i4 < i3) {
            }
            lt0Var.q6 = lc2.T(O0) && O0.megagroup;
            yda.y();
            n57Var.o0(null);
            yda.x();
            lt0Var.O3(n57Var, null, false, false, false);
            lt0Var.setTranslationX(-pm.M(140.0f));
            i4++;
            i6 = i;
            z5 = z2;
            i3 = 2;
        }
        e61 g22 = dja.g(24, aveVar, context, true);
        if (lc2.w(25, O0)) {
        }
        if (!z4) {
            TextView b42 = wdi.b(context, 12.0f, eve.s6, false, null);
            s98.o(b42, 1, null, 2131752506);
            j2.addView(b42, f2i.k(32.0f, 0.0f, 32.0f, 0.0f, -1, -2));
        }
        j2.addView(g22, f2i.t(-1, 48, 7, 16, 16, 16, 16));
        final boolean[] zArr2 = new boolean[1];
        if (z4) {
        }
        ny0Var2.R0 = true;
        ny0Var2.q0(eve.X5);
        ny0Var2.m(new tm1(zArr2, (byte) 8));
        if (rd7.g1().getInt("showchattagsinfo", 3) <= 0) {
        }
        ny0Var2.show();
    }

    public static void c(Context context, int i, long j, w8d w8dVar, String str, final boolean z, boolean z2, ave aveVar) {
        rd7 w1 = rd7.w1(i);
        w1.O0(Long.valueOf(-j));
        ny0 g = s98.g(1, aveVar, context, true);
        LinearLayout j2 = s98.j(context, 1);
        g.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i2 = eve.A6;
        TextView b = wdi.b(context, 20.0f, i2, true, null);
        b.setText(md6.M0(2131748233, null));
        linearLayout.addView(b, f2i.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        fwe.s(imageView, i2, aveVar, PorterDuff.Mode.SRC_IN);
        int i3 = eve.c6;
        km9 d0 = eve.d0(eve.u0(i3, aveVar), 1, pm.M(18.0f));
        bwe M = fwe.M(i3);
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, M, aveVar);
        linearLayout.addView(imageView, f2i.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, f2i.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final e61 g2 = dja.g(24, aveVar, context, true);
        boolean z3 = !TextUtils.isEmpty(str) || z;
        g2.setText(md6.M0((TextUtils.isEmpty(str) && !z && z3) ? 2131748238 : z3 ? 2131748239 : 2131748240, null));
        final String[] strArr = {str == null ? "" : str};
        final boolean z4 = z3;
        xqe xqeVar = new xqe(i, j, aveVar, context);
        xqeVar.setClipToOutline(true);
        xqeVar.setOutlineProvider(new jk((byte) 21));
        fwe.h(eve.X5, aveVar, xqeVar);
        xqeVar.a(w8dVar, str, z, z2, new xjf() { // from class: sqe
            @Override // xjf
            public final void a(Object obj) {
                String str2 = (String) obj;
                strArr[0] = str2;
                boolean isEmpty = TextUtils.isEmpty(str2);
                boolean z5 = z4;
                g2.i(md6.M0((isEmpty && !z && z5) ? 2131748238 : z5 ? 2131748239 : 2131748240, null), true, true);
            }
        });
        j2.addView(xqeVar, f2i.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        mse mseVar = new mse(22, aveVar, context);
        mseVar.setText(hif.D(w8dVar) ? md6.M0(2131748235, null) : md6.a0(null, null, 2131748234, hif.r(w8dVar)));
        j2.addView(mseVar, f2i.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(g2, f2i.t(-1, 48, 7, 14, 19, 14, 12));
        g.R0 = true;
        g.q0(eve.U6);
        g2.setOnClickListener(new yg1(g2, xqeVar, w1, j, w8dVar, strArr, i, g, (!TextUtils.isEmpty(str) || z || z2) ? false : true, aveVar));
        imageView.setOnClickListener(new ni(g, (byte) 5));
        g.show();
        EditTextBoldCursor textView = xqeVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(w8d w8dVar, String str, boolean z, boolean z2, xjf xjfVar) {
        lgc lgcVar = new lgc();
        int i = this.a;
        lgcVar.from_id = rd7.w1(i).C1(w8dVar.id);
        rd7 w1 = rd7.w1(i);
        long j = this.b;
        lgcVar.peer_id = w1.C1(j);
        lgcVar.message = "";
        lgcVar.date = ConnectionsManager.getInstance(i).getCurrentTime();
        lgcVar.out = false;
        this.r = z;
        this.s = z2;
        n57 n57Var = new n57(i, lgcVar, true, false);
        this.n = n57Var;
        n57Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = pm.q;
        spannableStringBuilder.setSpan(new z68((int) Math.min(point.x * 0.5f, pm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new z68((int) Math.min(point.x * 0.44f, pm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
        boolean z3 = O0 != null;
        lt0 lt0Var = this.c;
        lt0Var.l6 = z3;
        lt0Var.q6 = lc2.T(O0) && O0.megagroup;
        yda.y();
        this.n.o0(null);
        yda.x();
        lt0Var.O3(this.n, null, false, false, false);
        md0 md0Var = this.d;
        md0Var.p(w8dVar);
        this.e.h(w8dVar, md0Var);
        this.w = xjfVar;
        this.x = true;
        this.f.o(str, md6.M0((!TextUtils.isEmpty(str) || z) ? 2131748236 : 2131748237, null), false);
        this.x = false;
    }
}
