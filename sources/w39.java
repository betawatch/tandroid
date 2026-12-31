// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w39 extends vb9 {
    public final /* synthetic */ r49 c;

    public w39(r49 r49Var) {
        this.c = r49Var;
    }

    @Override // vb9
    public final int b() {
        return this.c.s;
    }

    @Override // vb9
    public final int d(int i) {
        r49 r49Var = this.c;
        a49 a49Var = (a49) r49Var.n.get(r49Var.f(i));
        return (a49Var.b == null || i != a49Var.d) ? 1 : 0;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        r49 r49Var = this.c;
        a49 a49Var = (a49) r49Var.n.get(r49Var.f(i));
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 0) {
            ((x39) view).set((TLRPC.Document) a49Var.c.get((i - a49Var.d) - (a49Var.b == null ? 0 : 1)));
            return;
        }
        z39 z39Var = (z39) view;
        String str = a49Var.b;
        int i3 = (r49Var.x || a49Var.a != 2) ? 0 : 1;
        TextView textView = z39Var.b;
        TextView textView2 = z39Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(z39Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = pm.M(15.0f) + (i3 != 0 ? pm.M(6.0f) + pm.M(20.0f) + pm.M(12.0f) + ((int) Math.ceil(qp8.e(textView, textView.getPaint()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View x39Var;
        r49 r49Var = this.c;
        if (i == 0) {
            x39Var = new z39(r49Var, viewGroup.getContext());
            x39Var.setLayoutParams(new dc9(-1, pm.M(44.0f)));
        } else {
            x39Var = new x39(viewGroup.getContext(), r49Var.a);
            x39Var.setLayoutParams(new dc9(-1, -2));
        }
        return new v39(x39Var);
    }
}
