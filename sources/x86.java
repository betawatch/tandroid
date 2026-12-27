// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class x86 extends d01 {
    public boolean k1;

    public x86(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.x0 = false;
        this.w0 = false;
        LinearLayout j = de9.j(context, 1);
        this.Q = j;
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(45.0f));
        j.addView(vg0Var, tzg.t(90, 90, 49, 0, 29, 0, 0));
        vg0Var.g(chat, new je0(chat));
        TextView textView = new TextView(context);
        g19.w(textView, 1, 18.0f);
        qsd.X(textView, ord.d5, null);
        textView.setGravity(1);
        TextView l = de9.l(j, textView, tzg.t(-2, -2, 49, 17, 24, 17, 0), context);
        l.setTextSize(1, 14.0f);
        qsd.X(l, ord.l5, null);
        l.setGravity(1);
        j.addView(l, tzg.t(-2, -2, 49, 30, 8, 30, 0));
        wg2 i1 = kq7.w1(k5.a(this.a).a).i1(chat.id, false, null);
        if (i1 != null) {
            if (TextUtils.isEmpty(i1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(i1.b.title);
            }
            int i = i1.b.participants_count;
            if (i == 0) {
                l.setText(qo6.M0(2131747755, null));
            } else {
                l.setText(qo6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            l.setText(qo6.M0(2131747755, null));
        }
        w86 w86Var = new w86(context);
        View view = new View(context);
        w86Var.a = view;
        view.setBackground(grd.f(ord.xi, 4.0f));
        w86Var.addView(view, tzg.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        w86Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        kl4.w(textView2, ord.Bi, null, 1, 14.0f);
        w86Var.addView(textView2, tzg.e(-2, -2, 17));
        w86Var.setBackground(null);
        if (yg2.W(chat)) {
            w86Var.setText(qo6.M0(2131742920, null));
        } else {
            w86Var.setText(qo6.M0(2131742810, null));
        }
        view.setOnClickListener(new t75(this, (byte) 19));
        j.addView(w86Var, tzg.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override // d01
    public final void C() {
        super.C();
        if (this.k1) {
            z0();
        }
    }

    public abstract void z0();
}
