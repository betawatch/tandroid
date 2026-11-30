// default package

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xl1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ xl1(cv1 cv1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = cv1Var;
        this.e = str;
        this.b = z;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Serializable serializable = this.e;
        int i = this.c;
        boolean z = this.b;
        e eVar = this.d;
        byte b2 = 0;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) eVar;
                String str = (String) serializable;
                Pattern pattern = jj.a;
                if (cv1Var.getParentActivity() != null) {
                    nx0 i2 = tn8.i(cv1Var.getParentActivity(), false, 1, null);
                    i2.P = xd6.M0(z ? 2131752151 : 2131752150, null);
                    i2.Q = true;
                    LinearLayout linearLayout = new LinearLayout(cv1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(cv1Var.getParentActivity());
                    linearLayout.addView(textView, rwe.t(-1, -1, 0, 21, 0, 21, 8));
                    vsb.X(textView, xrb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(hl.T2(xd6.a0("ChatWithAdminMessage", null, 2131752149, str, xd6.s(i, false))));
                    TextView textView2 = new TextView(cv1Var.getParentActivity());
                    textView2.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(hl.o());
                    textView2.setText(xd6.M0(2131749020, null));
                    vsb.X(textView2, xrb.Ji, null);
                    int M = hl.M(8.0f);
                    int i3 = xrb.Fi;
                    int w0 = xrb.w0(null, i3, false);
                    int i4 = xrb.Hi;
                    int w02 = xrb.w0(null, i4, false);
                    hf0 i0 = xrb.i0(M, M, M, M, w0, w02, w02);
                    rsb M2 = vsb.M(i3);
                    rsb M3 = vsb.M(i4);
                    textView2.setBackground(i0);
                    vsb.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, rwe.t(-1, 48, 0, 16, 12, 16, 8));
                    i2.O = linearLayout;
                    i2.show();
                    textView2.setOnClickListener(new rg(i2, b2));
                    break;
                }
                break;
            default:
                gk3 gk3Var = (gk3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = xd6.M0(2131743554, null);
                int i5 = xrb.xj;
                SpannableStringBuilder O2 = hl.O2(M0, i5, 0, new oh3(gk3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                gn2 gn2Var = new gn2(R.drawable.attach_arrow_right, 0);
                gn2Var.y = xrb.w0(null, i5, false);
                gn2Var.I = 0.7f;
                gn2Var.J = 0.7f;
                gn2Var.F = hl.M(12.0f);
                spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
                hl.H2(O2, spannableString, ">");
                e31.b0(gk3Var).I(R.raw.contact_check, xd6.M0(z ? 2131743555 : 2131743556, null), O2).j();
                ef7.s1(i).R1().f(true, arrayList, new z3c((byte) 1));
                ef7.s1(i).R1().a();
                break;
        }
    }

    public /* synthetic */ xl1(gk3 gk3Var, boolean z, int i, ArrayList arrayList) {
        this.d = gk3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
