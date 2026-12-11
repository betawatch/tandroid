// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v69 extends df9 {
    public final /* synthetic */ o79 c;

    public v69(o79 o79Var) {
        this.c = o79Var;
    }

    @Override // df9
    public final int b() {
        return this.c.s;
    }

    @Override // df9
    public final int d(int i) {
        o79 o79Var = this.c;
        z69 z69Var = (z69) o79Var.n.get(o79Var.f(i));
        return (z69Var.b == null || i != z69Var.d) ? 1 : 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        o79 o79Var = this.c;
        z69 z69Var = (z69) o79Var.n.get(o79Var.f(i));
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 0) {
            ((w69) view).set((TLRPC.Document) z69Var.c.get((i - z69Var.d) - (z69Var.b == null ? 0 : 1)));
            return;
        }
        y69 y69Var = (y69) view;
        String str = z69Var.b;
        int i3 = (o79Var.x || z69Var.a != 2) ? 0 : 1;
        TextView textView = y69Var.b;
        TextView textView2 = y69Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(y69Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = am.M(15.0f) + (i3 != 0 ? am.M(6.0f) + am.M(20.0f) + am.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View w69Var;
        o79 o79Var = this.c;
        if (i == 0) {
            w69Var = new y69(o79Var, viewGroup.getContext());
            w69Var.setLayoutParams(new lf9(-1, am.M(44.0f)));
        } else {
            w69Var = new w69(viewGroup.getContext(), o79Var.a);
            w69Var.setLayoutParams(new lf9(-1, -2));
        }
        return new u69(w69Var);
    }
}
