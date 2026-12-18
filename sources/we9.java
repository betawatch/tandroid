// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class we9 extends gn9 {
    public final /* synthetic */ rf9 c;

    public we9(rf9 rf9Var) {
        this.c = rf9Var;
    }

    @Override // gn9
    public final int b() {
        return this.c.s;
    }

    @Override // gn9
    public final int d(int i) {
        rf9 rf9Var = this.c;
        af9 af9Var = (af9) rf9Var.n.get(rf9Var.f(i));
        return (af9Var.b == null || i != af9Var.d) ? 1 : 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        rf9 rf9Var = this.c;
        af9 af9Var = (af9) rf9Var.n.get(rf9Var.f(i));
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 0) {
            ((xe9) view).set((TLRPC.Document) af9Var.c.get((i - af9Var.d) - (af9Var.b == null ? 0 : 1)));
            return;
        }
        ze9 ze9Var = (ze9) view;
        String str = af9Var.b;
        int i3 = (rf9Var.x || af9Var.a != 2) ? 0 : 1;
        TextView textView = ze9Var.b;
        TextView textView2 = ze9Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(ze9Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = cm.M(15.0f) + (i3 != 0 ? cm.M(6.0f) + cm.M(20.0f) + cm.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View xe9Var;
        rf9 rf9Var = this.c;
        if (i == 0) {
            xe9Var = new ze9(rf9Var, viewGroup.getContext());
            xe9Var.setLayoutParams(new on9(-1, cm.M(44.0f)));
        } else {
            xe9Var = new xe9(viewGroup.getContext(), rf9Var.a);
            xe9Var.setLayoutParams(new on9(-1, -2));
        }
        return new ve9(xe9Var);
    }
}
