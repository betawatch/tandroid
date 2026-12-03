// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class zz5 extends ky0 {
    public boolean h1;

    public zz5(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout j = cn9.j(context, 1);
        this.N = j;
        af0 af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(45.0f));
        j.addView(af0Var, sye.t(90, 90, 49, 0, 29, 0, 0));
        af0Var.g(chat, new oc0(chat));
        TextView textView = new TextView(context);
        np8.v(textView, 1, 18.0f);
        uub.X(textView, wtb.j5, null);
        textView.setGravity(1);
        TextView m = np8.m(j, textView, sye.t(-2, -2, 49, 17, 24, 17, 0), context);
        m.setTextSize(1, 14.0f);
        uub.X(m, wtb.r5, null);
        m.setGravity(1);
        j.addView(m, sye.t(-2, -2, 49, 30, 8, 30, 0));
        le2 g1 = yg7.s1(k5.a(this.a).a).g1(chat.id, false, null);
        if (g1 != null) {
            if (TextUtils.isEmpty(g1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(g1.b.title);
            }
            int i = g1.b.participants_count;
            if (i == 0) {
                m.setText(of6.M0(2131747904, null));
            } else {
                m.setText(of6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            m.setText(of6.M0(2131747904, null));
        }
        yz5 yz5Var = new yz5(context);
        View view = new View(context);
        yz5Var.a = view;
        view.setBackground(ntb.f(wtb.Fi, 4.0f));
        yz5Var.addView(view, sye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        yz5Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        ig4.w(textView2, wtb.Ji, null, 1, 14.0f);
        yz5Var.addView(textView2, sye.e(-2, -2, 17));
        yz5Var.setBackground(null);
        if (ne2.W(chat)) {
            yz5Var.setText(of6.M0(2131743113, null));
        } else {
            yz5Var.setText(of6.M0(2131743003, null));
        }
        view.setOnClickListener(new me5(this, (byte) 13));
        j.addView(yz5Var, sye.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override // ky0
    public final void E() {
        super.E();
        if (this.h1) {
            y0();
        }
    }

    public abstract void y0();
}
