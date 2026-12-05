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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ xm1(bw1 bw1Var, TLRPC.User user, String str, boolean z, int i) {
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
                Pattern pattern = rj.a;
                if (bw1Var.getParentActivity() != null) {
                    ly0 i2 = xq8.i(bw1Var.getParentActivity(), false, 1, null);
                    i2.O = ag6.M0(z ? 2131752151 : 2131752150, null);
                    i2.P = true;
                    LinearLayout linearLayout = new LinearLayout(bw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(bw1Var.getParentActivity());
                    linearLayout.addView(textView, j0f.t(-1, -1, 0, 21, 0, 21, 8));
                    jwb.X(textView, lvb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(pl.U2(ag6.a0("ChatWithAdminMessage", null, 2131752149, str, ag6.s(i, false))));
                    TextView textView2 = new TextView(bw1Var.getParentActivity());
                    textView2.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(pl.o());
                    textView2.setText(ag6.M0(2131749020, null));
                    jwb.X(textView2, lvb.Ji, null);
                    int M = pl.M(8.0f);
                    int i3 = lvb.Fi;
                    int w0 = lvb.w0(null, i3, false);
                    int i4 = lvb.Hi;
                    int w02 = lvb.w0(null, i4, false);
                    fg0 i0 = lvb.i0(M, M, M, M, w0, w02, w02);
                    fwb M2 = jwb.M(i3);
                    fwb M3 = jwb.M(i4);
                    textView2.setBackground(i0);
                    jwb.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, j0f.t(-1, 48, 0, 16, 12, 16, 8));
                    i2.N = linearLayout;
                    i2.show();
                    textView2.setOnClickListener(new zg(i2, b2));
                    break;
                }
                break;
            default:
                rl3 rl3Var = (rl3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = ag6.M0(2131743503, null);
                int i5 = lvb.xj;
                SpannableStringBuilder P2 = pl.P2(M0, i5, 0, new aj3(rl3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                no2 no2Var = new no2(R.drawable.attach_arrow_right, 0);
                no2Var.y = lvb.w0(null, i5, false);
                no2Var.I = 0.7f;
                no2Var.J = 0.7f;
                no2Var.F = pl.M(12.0f);
                spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
                pl.I2(P2, spannableString, ">");
                c41.b0(rl3Var).I(R.raw.contact_check, ag6.M0(z ? 2131743504 : 2131743505, null), P2).j();
                kh7.s1(i).R1().f(true, arrayList, new n7c((byte) 1));
                kh7.s1(i).R1().a();
                break;
        }
    }

    public /* synthetic */ xm1(rl3 rl3Var, boolean z, int i, ArrayList arrayList) {
        this.d = rl3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
