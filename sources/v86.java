// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class v86 extends d01 {
    public boolean k1;

    public v86(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.x0 = false;
        this.w0 = false;
        LinearLayout j = dd9.j(context, 1);
        this.Q = j;
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(45.0f));
        j.addView(vg0Var, hyg.t(90, 90, 49, 0, 29, 0, 0));
        vg0Var.g(chat, new je0(chat));
        TextView textView = new TextView(context);
        g09.w(textView, 1, 18.0f);
        hrd.X(textView, fqd.d5, null);
        textView.setGravity(1);
        TextView l = dd9.l(j, textView, hyg.t(-2, -2, 49, 17, 24, 17, 0), context);
        l.setTextSize(1, 14.0f);
        hrd.X(l, fqd.l5, null);
        l.setGravity(1);
        j.addView(l, hyg.t(-2, -2, 49, 30, 8, 30, 0));
        vg2 i1 = wp7.w1(k5.a(this.a).a).i1(chat.id, false, null);
        if (i1 != null) {
            if (TextUtils.isEmpty(i1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(i1.b.title);
            }
            int i = i1.b.participants_count;
            if (i == 0) {
                l.setText(oo6.M0(2131747755, null));
            } else {
                l.setText(oo6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            l.setText(oo6.M0(2131747755, null));
        }
        u86 u86Var = new u86(context);
        View view = new View(context);
        u86Var.a = view;
        view.setBackground(xpd.f(fqd.xi, 4.0f));
        u86Var.addView(view, hyg.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        u86Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        jl4.w(textView2, fqd.Bi, null, 1, 14.0f);
        u86Var.addView(textView2, hyg.e(-2, -2, 17));
        u86Var.setBackground(null);
        if (xg2.W(chat)) {
            u86Var.setText(oo6.M0(2131742920, null));
        } else {
            u86Var.setText(oo6.M0(2131742810, null));
        }
        view.setOnClickListener(new s75(this, (byte) 19));
        j.addView(u86Var, hyg.t(-1, 50, 51, 0, 30, 0, 0));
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
