// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class x99 extends gi9 {
    public final /* synthetic */ qa9 c;

    public x99(qa9 qa9Var) {
        this.c = qa9Var;
    }

    @Override // gi9
    public final int b() {
        return this.c.s;
    }

    @Override // gi9
    public final int d(int i) {
        qa9 qa9Var = this.c;
        ba9 ba9Var = (ba9) qa9Var.n.get(qa9Var.f(i));
        return (ba9Var.b == null || i != ba9Var.d) ? 1 : 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        qa9 qa9Var = this.c;
        ba9 ba9Var = (ba9) qa9Var.n.get(qa9Var.f(i));
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 0) {
            ((y99) view).set((TLRPC.Document) ba9Var.c.get((i - ba9Var.d) - (ba9Var.b == null ? 0 : 1)));
            return;
        }
        aa9 aa9Var = (aa9) view;
        String str = ba9Var.b;
        int i3 = (qa9Var.x || ba9Var.a != 2) ? 0 : 1;
        TextView textView = aa9Var.b;
        TextView textView2 = aa9Var.a;
        textView2.setText(str != null ? str.replace('\n', ' ') : null);
        textView2.setTextColor(aa9Var.c.y);
        textView.setVisibility(i3 != 0 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M = bm.M(15.0f) + (i3 != 0 ? bm.M(6.0f) + bm.M(20.0f) + bm.M(12.0f) + ((int) Math.ceil(vu8.e(textView, textView.getPaint()))) : 0);
        if (layoutParams.rightMargin != M) {
            layoutParams.rightMargin = M;
            textView2.setLayoutParams(layoutParams);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View y99Var;
        qa9 qa9Var = this.c;
        if (i == 0) {
            y99Var = new aa9(qa9Var, viewGroup.getContext());
            y99Var.setLayoutParams(new oi9(-1, bm.M(44.0f)));
        } else {
            y99Var = new y99(viewGroup.getContext(), qa9Var.a);
            y99Var.setLayoutParams(new oi9(-1, -2));
        }
        return new w99(y99Var);
    }
}
