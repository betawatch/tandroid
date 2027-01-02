// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wv8 extends ny0 {
    public long k1;

    public wv8(Context context, long j, btc btcVar, ave aveVar, pjf pjfVar) {
        super(1, aveVar, context, false);
        this.k1 = 0L;
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = wdi.b(context, 20.0f, eve.A6, true, aveVar);
        b.setText(md6.M0(2131749747, null));
        linearLayout.addView(b, f2i.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = wdi.b(context, 14.0f, eve.s6, false, aveVar);
        b2.setText(md6.M0(2131749748, null));
        linearLayout.addView(b2, f2i.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        e61 e61Var = new e61(aveVar, context, true);
        eva D = nva.v(this.a, false).D(j, true);
        int i = 0;
        t24 t24Var = new t24(context, this.a, i, false, new pa7(this, D, (byte) 11), new n78(this, e61Var, (byte) 20), null, aveVar, (byte) 1);
        t24Var.setSpanCount(3);
        t24Var.setOverScrollMode(2);
        t24Var.setScrollEnabled(false);
        linearLayout.addView(t24Var, f2i.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        e61Var.i(md6.M0(2131749749, null), false, true);
        linearLayout.addView(e61Var, f2i.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        e61Var.setEnabled(false);
        e61Var.setOnClickListener(new xh((Object) this, (Object) D, (Object) btcVar, (Object) pjfVar, (byte) 16));
        this.Q = linearLayout;
    }
}
