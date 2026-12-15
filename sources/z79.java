// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z79 extends ig9 {
    public final /* synthetic */ t89 c;

    public z79(t89 t89Var) {
        this.c = t89Var;
    }

    @Override // ig9
    public final int b() {
        return this.c.s;
    }

    @Override // ig9
    public final int d(int i) {
        t89 t89Var = this.c;
        d89 d89Var = (d89) t89Var.n.get(t89Var.f(i));
        return (d89Var.b == null || i != d89Var.d) ? 1 : 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        t89 t89Var = this.c;
        d89 d89Var = (d89) t89Var.n.get(t89Var.f(i));
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 != 0) {
            ((a89) view).set((TLRPC.Document) d89Var.c.get((i - d89Var.d) - (d89Var.b == null ? 0 : 1)));
            return;
        }
        c89 c89Var = (c89) view;
        String str = d89Var.b;
        int i3 = (t89Var.x || d89Var.a != 2) ? 0 : 1;
        TextView textView = c89Var.b;
        TextView textView2 = c89Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(c89Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = bm.M(15.0f) + (i3 != 0 ? bm.M(6.0f) + bm.M(20.0f) + bm.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View a89Var;
        t89 t89Var = this.c;
        if (i == 0) {
            a89Var = new c89(t89Var, viewGroup.getContext());
            a89Var.setLayoutParams(new qg9(-1, bm.M(44.0f)));
        } else {
            a89Var = new a89(viewGroup.getContext(), t89Var.a);
            a89Var.setLayoutParams(new qg9(-1, -2));
        }
        return new y79(a89Var);
    }
}
