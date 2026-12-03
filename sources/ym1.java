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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ ym1(cw1 cw1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = cw1Var;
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
                cw1 cw1Var = (cw1) eVar;
                String str = (String) serializable;
                Pattern pattern = rj.a;
                if (cw1Var.getParentActivity() != null) {
                    ly0 i2 = op8.i(cw1Var.getParentActivity(), false, 1, null);
                    i2.O = qf6.M0(z ? 2131752151 : 2131752150, null);
                    i2.P = true;
                    LinearLayout linearLayout = new LinearLayout(cw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(cw1Var.getParentActivity());
                    linearLayout.addView(textView, sye.t(-1, -1, 0, 21, 0, 21, 8));
                    uub.X(textView, wtb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(pl.U2(qf6.a0("ChatWithAdminMessage", null, 2131752149, str, qf6.s(i, false))));
                    TextView textView2 = new TextView(cw1Var.getParentActivity());
                    textView2.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(pl.o());
                    textView2.setText(qf6.M0(2131749020, null));
                    uub.X(textView2, wtb.Ji, null);
                    int M = pl.M(8.0f);
                    int i3 = wtb.Fi;
                    int w0 = wtb.w0(null, i3, false);
                    int i4 = wtb.Hi;
                    int w02 = wtb.w0(null, i4, false);
                    fg0 i0 = wtb.i0(M, M, M, M, w0, w02, w02);
                    qub M2 = uub.M(i3);
                    qub M3 = uub.M(i4);
                    textView2.setBackground(i0);
                    uub.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, sye.t(-1, 48, 0, 16, 12, 16, 8));
                    i2.N = linearLayout;
                    i2.show();
                    textView2.setOnClickListener(new zg(i2, b2));
                    break;
                }
                break;
            default:
                sl3 sl3Var = (sl3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = qf6.M0(2131743546, null);
                int i5 = wtb.xj;
                SpannableStringBuilder P2 = pl.P2(M0, i5, 0, new bj3(sl3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                no2 no2Var = new no2(R.drawable.attach_arrow_right, 0);
                no2Var.y = wtb.w0(null, i5, false);
                no2Var.I = 0.7f;
                no2Var.J = 0.7f;
                no2Var.F = pl.M(12.0f);
                spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
                pl.I2(P2, spannableString, ">");
                c41.b0(sl3Var).I(R.raw.contact_check, qf6.M0(z ? 2131743547 : 2131743548, null), P2).j();
                ah7.s1(i).R1().f(true, arrayList, new z5c((byte) 1));
                ah7.s1(i).R1().a();
                break;
        }
    }

    public /* synthetic */ ym1(sl3 sl3Var, boolean z, int i, ArrayList arrayList) {
        this.d = sl3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
