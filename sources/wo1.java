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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ wo1(wx1 wx1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = wx1Var;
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
                wx1 wx1Var = (wx1) eVar;
                String str = (String) serializable;
                Pattern pattern = el.a;
                if (wx1Var.getParentActivity() != null) {
                    h01 j = k09.j(wx1Var.getParentActivity(), false, 1, null);
                    j.R = uo6.M0(z ? 2131752117 : 2131752116, null);
                    j.S = true;
                    LinearLayout linearLayout = new LinearLayout(wx1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(wx1Var.getParentActivity());
                    linearLayout.addView(textView, eff.t(-1, -1, 0, 21, 0, 21, 8));
                    f8c.X(textView, d7c.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(cn.W2(uo6.a0("ChatWithAdminMessage", null, 2131752115, str, uo6.s(i, false))));
                    TextView textView2 = new TextView(wx1Var.getParentActivity());
                    textView2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(cn.o());
                    textView2.setText(uo6.M0(2131748916, null));
                    f8c.X(textView2, d7c.Bi, null);
                    int M = cn.M(8.0f);
                    int i2 = d7c.xi;
                    int v0 = d7c.v0(null, i2, false);
                    int i3 = d7c.zi;
                    int v02 = d7c.v0(null, i3, false);
                    k3a h0 = d7c.h0(M, M, M, M, v0, v02, v02);
                    b8c M2 = f8c.M(i2);
                    b8c M3 = f8c.M(i3);
                    textView2.setBackground(h0);
                    f8c.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, eff.t(-1, 48, 0, 16, 12, 16, 8));
                    j.Q = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new mi(j, b2));
                    break;
                }
                break;
            default:
                eq3 eq3Var = (eq3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = uo6.M0(2131743356, null);
                int i4 = d7c.pj;
                SpannableStringBuilder R2 = cn.R2(M0, i4, 0, new pn3(eq3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                nr2 nr2Var = new nr2(R.drawable.attach_arrow_right, 0);
                nr2Var.y = d7c.v0(null, i4, false);
                nr2Var.L = 0.7f;
                nr2Var.M = 0.7f;
                nr2Var.I = cn.M(12.0f);
                spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
                cn.K2(R2, spannableString, ">");
                b61.b0(eq3Var).I(R.raw.contact_check, uo6.M0(z ? 2131743357 : 2131743358, null), R2).j();
                cq7.w1(i).V1().f(true, arrayList, new ssc((byte) 0));
                cq7.w1(i).V1().a();
                break;
        }
    }

    public /* synthetic */ wo1(eq3 eq3Var, boolean z, int i, ArrayList arrayList) {
        this.d = eq3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
