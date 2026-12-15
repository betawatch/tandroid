// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w79 extends fg9 {
    public final /* synthetic */ q89 c;

    public w79(q89 q89Var) {
        this.c = q89Var;
    }

    @Override // fg9
    public final int b() {
        return this.c.s;
    }

    @Override // fg9
    public final int d(int i) {
        q89 q89Var = this.c;
        a89 a89Var = (a89) q89Var.n.get(q89Var.f(i));
        return (a89Var.b == null || i != a89Var.d) ? 1 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        q89 q89Var = this.c;
        a89 a89Var = (a89) q89Var.n.get(q89Var.f(i));
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 != 0) {
            ((x79) view).set((TLRPC.Document) a89Var.c.get((i - a89Var.d) - (a89Var.b == null ? 0 : 1)));
            return;
        }
        z79 z79Var = (z79) view;
        String str = a89Var.b;
        int i3 = (q89Var.x || a89Var.a != 2) ? 0 : 1;
        TextView textView = z79Var.b;
        TextView textView2 = z79Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(z79Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = bm.M(15.0f) + (i3 != 0 ? bm.M(6.0f) + bm.M(20.0f) + bm.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View x79Var;
        q89 q89Var = this.c;
        if (i == 0) {
            x79Var = new z79(q89Var, viewGroup.getContext());
            x79Var.setLayoutParams(new ng9(-1, bm.M(44.0f)));
        } else {
            x79Var = new x79(viewGroup.getContext(), q89Var.a);
            x79Var.setLayoutParams(new ng9(-1, -2));
        }
        return new v79(x79Var);
    }
}
