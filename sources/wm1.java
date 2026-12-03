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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ wm1(bw1 bw1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = bw1Var;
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
                bw1 bw1Var = (bw1) eVar;
                String str = (String) serializable;
                Pattern pattern = qj.a;
                if (bw1Var.getParentActivity() != null) {
                    ky0 i2 = np8.i(bw1Var.getParentActivity(), false, 1, null);
                    i2.O = of6.M0(z ? 2131752151 : 2131752150, null);
                    i2.P = true;
                    LinearLayout linearLayout = new LinearLayout(bw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(bw1Var.getParentActivity());
                    linearLayout.addView(textView, sye.t(-1, -1, 0, 21, 0, 21, 8));
                    uub.X(textView, wtb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(ol.T2(of6.a0("ChatWithAdminMessage", null, 2131752149, str, of6.s(i, false))));
                    TextView textView2 = new TextView(bw1Var.getParentActivity());
                    textView2.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(ol.o());
                    textView2.setText(of6.M0(2131749020, null));
                    uub.X(textView2, wtb.Ji, null);
                    int M = ol.M(8.0f);
                    int i3 = wtb.Fi;
                    int w0 = wtb.w0(null, i3, false);
                    int i4 = wtb.Hi;
                    int w02 = wtb.w0(null, i4, false);
                    eg0 i0 = wtb.i0(M, M, M, M, w0, w02, w02);
                    qub M2 = uub.M(i3);
                    qub M3 = uub.M(i4);
                    textView2.setBackground(i0);
                    uub.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, sye.t(-1, 48, 0, 16, 12, 16, 8));
                    i2.N = linearLayout;
                    i2.show();
                    textView2.setOnClickListener(new yg(i2, b2));
                    break;
                }
                break;
            default:
                rl3 rl3Var = (rl3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = of6.M0(2131743548, null);
                int i5 = wtb.xj;
                SpannableStringBuilder O2 = ol.O2(M0, i5, 0, new aj3(rl3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                mo2 mo2Var = new mo2(R.drawable.attach_arrow_right, 0);
                mo2Var.y = wtb.w0(null, i5, false);
                mo2Var.I = 0.7f;
                mo2Var.J = 0.7f;
                mo2Var.F = ol.M(12.0f);
                spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
                ol.H2(O2, spannableString, ">");
                b41.b0(rl3Var).I(R.raw.contact_check, of6.M0(z ? 2131743549 : 2131743550, null), O2).j();
                yg7.s1(i).R1().f(true, arrayList, new y5c((byte) 1));
                yg7.s1(i).R1().a();
                break;
        }
    }

    public /* synthetic */ wm1(rl3 rl3Var, boolean z, int i, ArrayList arrayList) {
        this.d = rl3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
