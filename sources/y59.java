// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y59 extends ie9 {
    public final /* synthetic */ s69 c;

    public y59(s69 s69Var) {
        this.c = s69Var;
    }

    @Override // ie9
    public final int b() {
        return this.c.s;
    }

    @Override // ie9
    public final int d(int i) {
        s69 s69Var = this.c;
        c69 c69Var = (c69) s69Var.n.get(s69Var.f(i));
        return (c69Var.b == null || i != c69Var.d) ? 1 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        s69 s69Var = this.c;
        c69 c69Var = (c69) s69Var.n.get(s69Var.f(i));
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 0) {
            ((z59) view).set((TLRPC.Document) c69Var.c.get((i - c69Var.d) - (c69Var.b == null ? 0 : 1)));
            return;
        }
        b69 b69Var = (b69) view;
        String str = c69Var.b;
        int i3 = (s69Var.x || c69Var.a != 2) ? 0 : 1;
        TextView textView = b69Var.b;
        TextView textView2 = b69Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(b69Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = ul.M(15.0f) + (i3 != 0 ? ul.M(6.0f) + ul.M(20.0f) + ul.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View z59Var;
        s69 s69Var = this.c;
        if (i == 0) {
            z59Var = new b69(s69Var, viewGroup.getContext());
            z59Var.setLayoutParams(new qe9(-1, ul.M(44.0f)));
        } else {
            z59Var = new z59(viewGroup.getContext(), s69Var.a);
            z59Var.setLayoutParams(new qe9(-1, -2));
        }
        return new x59(z59Var);
    }
}
