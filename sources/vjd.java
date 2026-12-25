// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vjd {
    public hl2 a;
    public ef b;
    public TextView c;

    public static void a(Context context, cxc cxcVar, Runnable runnable) {
        vjd vjdVar = new vjd();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = uo6.M0(2131743644, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        LinearLayout j = hd9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        f8c.X(textView, d7c.d5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, eff.t(-1, -2, 0, 24, 0, 24, 0));
        hl2 hl2Var = new hl2(1, null, context);
        vjdVar.a = hl2Var;
        hl2Var.getTextView().getLayoutParams().width = -1;
        vjdVar.a.getTextView().setTextSize(1, 14.0f);
        j.addView(vjdVar.a, eff.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(cn.W2(uo6.M0(2131752862, null)));
        vjdVar.a.e(cn.R2(uo6.M0(2131752863, null), -1, 0, new zi1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(uo6.M0(2131751694, null), new ag((byte) 1, cxcVar, zArr));
        alertDialog$Builder.g(uo6.M0(2131752532, null), new bid());
        vjdVar.b = efVar;
        efVar.show();
        TextView textView2 = (TextView) vjdVar.b.d(-1);
        vjdVar.c = textView2;
        textView2.setEnabled(false);
        vjdVar.c.setAlpha(0.5f);
        vjdVar.a.setOnClickListener(new wmc(vjdVar, (byte) 9));
        vjdVar.a.setBackground(d7c.d0(d7c.v0(null, d7c.c6, false), 7, -1));
        vjdVar.b.setOnDismissListener(new rh(zArr, runnable));
    }
}
