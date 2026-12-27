// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w2f {
    public zk2 a;
    public df b;
    public TextView c;

    public static void a(Context context, ege egeVar, Runnable runnable) {
        w2f w2fVar = new w2f();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = oo6.M0(2131743644, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        LinearLayout j = dd9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        hrd.X(textView, fqd.d5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, hyg.t(-1, -2, 0, 24, 0, 24, 0));
        zk2 zk2Var = new zk2(1, null, context);
        w2fVar.a = zk2Var;
        zk2Var.getTextView().getLayoutParams().width = -1;
        w2fVar.a.getTextView().setTextSize(1, 14.0f);
        j.addView(w2fVar.a, hyg.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(an.X2(oo6.M0(2131752862, null)));
        w2fVar.a.e(an.S2(oo6.M0(2131752863, null), -1, 0, new bj1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(oo6.M0(2131751694, null), new zf((byte) 1, egeVar, zArr));
        alertDialog$Builder.g(oo6.M0(2131752532, null), new mvd((byte) 29));
        w2fVar.b = dfVar;
        dfVar.show();
        TextView textView2 = (TextView) w2fVar.b.d(-1);
        w2fVar.c = textView2;
        textView2.setEnabled(false);
        w2fVar.c.setAlpha(0.5f);
        w2fVar.a.setOnClickListener(new w5e(w2fVar, (byte) 9));
        w2fVar.a.setBackground(fqd.d0(fqd.v0(null, fqd.c6, false), 7, -1));
        w2fVar.b.setOnDismissListener(new qh(zArr, runnable));
    }
}
