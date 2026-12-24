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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ yo1(yx1 yx1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = yx1Var;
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
                yx1 yx1Var = (yx1) eVar;
                String str = (String) serializable;
                Pattern pattern = el.a;
                if (yx1Var.getParentActivity() != null) {
                    i01 j = j19.j(yx1Var.getParentActivity(), false, 1, null);
                    j.R = xo6.M0(z ? 2131752117 : 2131752116, null);
                    j.S = true;
                    LinearLayout linearLayout = new LinearLayout(yx1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(yx1Var.getParentActivity());
                    linearLayout.addView(textView, mgf.t(-1, -1, 0, 21, 0, 21, 8));
                    n9c.X(textView, l8c.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(cn.W2(xo6.a0("ChatWithAdminMessage", null, 2131752115, str, xo6.s(i, false))));
                    TextView textView2 = new TextView(yx1Var.getParentActivity());
                    textView2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(cn.o());
                    textView2.setText(xo6.M0(2131748913, null));
                    n9c.X(textView2, l8c.Bi, null);
                    int M = cn.M(8.0f);
                    int i2 = l8c.xi;
                    int v0 = l8c.v0(null, i2, false);
                    int i3 = l8c.zi;
                    int v02 = l8c.v0(null, i3, false);
                    l4a h0 = l8c.h0(M, M, M, M, v0, v02, v02);
                    j9c M2 = n9c.M(i2);
                    j9c M3 = n9c.M(i3);
                    textView2.setBackground(h0);
                    n9c.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, mgf.t(-1, 48, 0, 16, 12, 16, 8));
                    j.Q = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new mi(j, b2));
                    break;
                }
                break;
            default:
                gq3 gq3Var = (gq3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = xo6.M0(2131743353, null);
                int i4 = l8c.pj;
                SpannableStringBuilder R2 = cn.R2(M0, i4, 0, new rn3(gq3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                pr2 pr2Var = new pr2(R.drawable.attach_arrow_right, 0);
                pr2Var.y = l8c.v0(null, i4, false);
                pr2Var.L = 0.7f;
                pr2Var.M = 0.7f;
                pr2Var.I = cn.M(12.0f);
                spannableString.setSpan(pr2Var, 0, spannableString.length(), 33);
                cn.K2(R2, spannableString, ">");
                d61.b0(gq3Var).I(R.raw.contact_check, xo6.M0(z ? 2131743354 : 2131743355, null), R2).j();
                pq7.v1(i).U1().f(true, arrayList, new buc((byte) 0));
                pq7.v1(i).U1().a();
                break;
        }
    }

    public /* synthetic */ yo1(gq3 gq3Var, boolean z, int i, ArrayList arrayList) {
        this.d = gq3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
