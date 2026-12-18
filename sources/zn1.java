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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ zn1(zw1 zw1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = zw1Var;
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
                zw1 zw1Var = (zw1) eVar;
                String str = (String) serializable;
                Pattern pattern = ek.a;
                if (zw1Var.getParentActivity() != null) {
                    jz0 i2 = wz8.i(zw1Var.getParentActivity(), false, 1, null);
                    i2.R = on6.M0(z ? 2131752153 : 2131752152, null);
                    i2.S = true;
                    LinearLayout linearLayout = new LinearLayout(zw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(zw1Var.getParentActivity());
                    linearLayout.addView(textView, zdf.t(-1, -1, 0, 21, 0, 21, 8));
                    m7c.X(textView, j6c.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(cm.V2(on6.a0("ChatWithAdminMessage", null, 2131752151, str, on6.s(i, false))));
                    TextView textView2 = new TextView(zw1Var.getParentActivity());
                    textView2.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(cm.o());
                    textView2.setText(on6.M0(2131748959, null));
                    m7c.X(textView2, j6c.Bi, null);
                    int M = cm.M(8.0f);
                    int i3 = j6c.xi;
                    int v0 = j6c.v0(null, i3, false);
                    int i4 = j6c.zi;
                    int v02 = j6c.v0(null, i4, false);
                    w2a g0 = j6c.g0(M, M, M, M, v0, v02, v02);
                    i7c M2 = m7c.M(i3);
                    i7c M3 = m7c.M(i4);
                    textView2.setBackground(g0);
                    m7c.j(textView2, g0, M2, M3, null);
                    linearLayout.addView(textView2, zdf.t(-1, 48, 0, 16, 12, 16, 8));
                    i2.Q = linearLayout;
                    i2.show();
                    textView2.setOnClickListener(new mh(i2, b2));
                    break;
                }
                break;
            default:
                bp3 bp3Var = (bp3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = on6.M0(2131743429, null);
                int i5 = j6c.pj;
                SpannableStringBuilder Q2 = cm.Q2(M0, i5, 0, new lm3(bp3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                mq2 mq2Var = new mq2(R.drawable.attach_arrow_right, 0);
                mq2Var.y = j6c.v0(null, i5, false);
                mq2Var.L = 0.7f;
                mq2Var.M = 0.7f;
                mq2Var.I = cm.M(12.0f);
                spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
                cm.J2(Q2, spannableString, ">");
                d51.b0(bp3Var).I(R.raw.contact_check, on6.M0(z ? 2131743430 : 2131743431, null), Q2).j();
                ep7.s1(i).R1().f(true, arrayList, new trc((byte) 0));
                ep7.s1(i).R1().a();
                break;
        }
    }

    public /* synthetic */ zn1(bp3 bp3Var, boolean z, int i, ArrayList arrayList) {
        this.d = bp3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
