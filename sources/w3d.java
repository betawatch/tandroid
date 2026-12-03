// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class w3d {
    public ji2 a;
    public qd b;
    public TextView c;

    public static void a(Context context, qic qicVar, Runnable runnable) {
        w3d w3dVar = new w3d();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = qf6.M0(2131743832, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        LinearLayout i = ep9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        uub.X(textView, wtb.j5, null);
        textView.setTextSize(1, 14.0f);
        i.addView(textView, sye.t(-1, -2, 0, 24, 0, 24, 0));
        ji2 ji2Var = new ji2(1, null, context);
        w3dVar.a = ji2Var;
        ji2Var.getTextView().getLayoutParams().width = -1;
        w3dVar.a.getTextView().setTextSize(1, 14.0f);
        i.addView(w3dVar.a, sye.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(pl.U2(qf6.M0(2131752892, null)));
        w3dVar.a.e(pl.P2(qf6.M0(2131752893, null), -1, 0, new zg1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(qf6.M0(2131751728, null), new me((byte) 1, qicVar, zArr));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new rkc((byte) 9));
        w3dVar.b = qdVar;
        qdVar.show();
        TextView textView2 = (TextView) w3dVar.b.c(-1);
        w3dVar.c = textView2;
        textView2.setEnabled(false);
        w3dVar.c.setAlpha(0.5f);
        w3dVar.a.setOnClickListener(new v3d(w3dVar, (byte) 0));
        w3dVar.a.setBackground(wtb.f0(wtb.w0(null, wtb.i6, false), 7, -1));
        w3dVar.b.setOnDismissListener(new eg(zArr, runnable));
    }
}
