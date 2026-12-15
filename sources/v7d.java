// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class v7d {
    public dj2 a;
    public de b;
    public TextView c;

    public static void a(Context context, qmc qmcVar, Runnable runnable) {
        v7d v7dVar = new v7d();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = fi6.M0(2131743751, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        LinearLayout i = ms9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        xyb.X(textView, vxb.d5, null);
        textView.setTextSize(1, 14.0f);
        i.addView(textView, x2f.t(-1, -2, 0, 24, 0, 24, 0));
        dj2 dj2Var = new dj2(1, null, context);
        v7dVar.a = dj2Var;
        dj2Var.getTextView().getLayoutParams().width = -1;
        v7dVar.a.getTextView().setTextSize(1, 14.0f);
        i.addView(v7dVar.a, x2f.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(bm.V2(fi6.M0(2131752894, null)));
        v7dVar.a.e(bm.Q2(fi6.M0(2131752895, null), -1, 0, new jh1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(fi6.M0(2131751730, null), new ye((byte) 1, qmcVar, zArr));
        alertDialog$Builder.g(fi6.M0(2131752564, null), new gfc((byte) 19));
        v7dVar.b = deVar;
        deVar.show();
        TextView textView2 = (TextView) v7dVar.b.d(-1);
        v7dVar.c = textView2;
        textView2.setEnabled(false);
        v7dVar.c.setAlpha(0.5f);
        v7dVar.a.setOnClickListener(new c2d(v7dVar, (byte) 4));
        v7dVar.a.setBackground(vxb.c0(vxb.v0(null, vxb.c6, false), 7, -1));
        v7dVar.b.setOnDismissListener(new qg(zArr, runnable));
    }
}
