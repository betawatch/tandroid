// default package

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zbb implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;
    public final /* synthetic */ b85[] c;

    public /* synthetic */ zbb(geb gebVar, b85[] b85VarArr, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = b85VarArr;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        b85[] b85VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                b85 b85Var = b85VarArr[0];
                if (b85Var != null) {
                    b85Var.dismiss();
                }
                this.b.M1(l.longValue());
                break;
            default:
                Long l2 = (Long) obj;
                long longValue = l2.longValue();
                geb gebVar = this.b;
                if (longValue != -97) {
                    if (l2.longValue() != -99 && l2.longValue() != -98) {
                        long longValue2 = l2.longValue();
                        b85 b85Var2 = b85VarArr[0];
                        TL_stars.TL_starGiftUnique A1 = gebVar.A1();
                        if (gebVar.I2() != null && A1 != null && !TextUtils.isEmpty(A1.slug)) {
                            df dfVar = new df(3, gebVar.K0, gebVar.getContext());
                            dfVar.r(300L);
                            idd iddVar = new idd();
                            iddVar.peer = kq7.w1(gebVar.a).n1(longValue2);
                            iddVar.slug = A1.slug;
                            ConnectionsManager.getInstance(gebVar.a).sendRequestTyped(iddVar, new oc((byte) 0), new fs3(gebVar, dfVar, b85Var2, longValue2));
                            break;
                        }
                    }
                } else {
                    b85 b85Var3 = b85VarArr[0];
                    TL_stars.TL_starGiftUnique A12 = gebVar.A1();
                    if (gebVar.I2() != null && A12 != null && !TextUtils.isEmpty(A12.slug)) {
                        long e = mfe.h(gebVar.a).e();
                        TextView textView = new TextView(gebVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i = ord.l5;
                        qsd.X(textView, i, gebVar.K0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new zn6(an.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        qoc[] qocVarArr = new qoc[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        idd iddVar2 = new idd();
                        iddVar2.peer = kq7.w1(gebVar.a).n1(e);
                        iddVar2.slug = A12.slug;
                        ConnectionsManager.getInstance(gebVar.a).sendRequestTyped(iddVar2, new oc((byte) 0), new uf5(gebVar, zArr, textView, qocVarArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                        String M0 = qo6.M0(2131749985, null);
                        df dfVar2 = alertDialog$Builder.a;
                        dfVar2.V = M0;
                        dfVar2.X = qo6.M0(2131749983, null);
                        TLRPC.User f = mfe.h(gebVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(gebVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(gebVar.getContext());
                        int M = an.M(20.0f);
                        int i2 = ord.d5;
                        ShapeDrawable Z = ord.Z(M, ord.q1(0.045f, ord.u0(i2, gebVar.K0)));
                        msd K = qsd.K(0.045f, i2);
                        krd krdVar = gebVar.K0;
                        frameLayout.setBackground(Z);
                        qsd.j(frameLayout, Z, K, null, krdVar);
                        vg0 vg0Var = new vg0(gebVar.getContext());
                        vg0Var.setRoundRadius(an.M(21.0f));
                        je0 je0Var = new je0((krd) null);
                        je0Var.q(f);
                        vg0Var.g(f, je0Var);
                        frameLayout.addView(vg0Var, tzg.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(gebVar.getContext());
                        sw2.t(textView2, 1, 16.0f);
                        qsd.X(textView2, i2, gebVar.K0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(p24.m(zfe.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, tzg.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(gebVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        qsd.X(textView3, i, gebVar.K0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                textView3.setText(wn8.g().f("+" + f.phone));
                            } else if (zfe.p(f) != null) {
                                textView3.setText("@" + zfe.p(f));
                            }
                        }
                        frameLayout.addView(textView3, tzg.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, tzg.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(gebVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        qsd.X(textView4, i2, gebVar.K0);
                        de9.p(textView4, 17, null, 2131749986);
                        linearLayout.addView(textView4, tzg.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(gebVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        gebVar.Y0(linearLayout2, R.drawable.msg_openprofile, 14, i, qo6.M0(2131747936, null), true);
                        gebVar.Y0(linearLayout2, R.drawable.menu_gift, 14, i, qo6.M0(2131746240, null), false);
                        linearLayout.addView(linearLayout2, tzg.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, tzg.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        dfVar2.K = (byte) 20;
                        alertDialog$Builder.j(qo6.M0(2131749987, null), new lr1(gebVar, e, qocVarArr, jArr, b85Var3));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        dfVar2.setOnDismissListener(new bh(zArr, runnableArr, (byte) 15));
                        dfVar2.show();
                        break;
                    }
                }
                break;
        }
    }
}
