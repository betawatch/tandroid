// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class y71 extends u71 {
    public final ArrayList f;
    public final /* synthetic */ i81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y71(i81 i81Var) {
        super(0);
        this.h = i81Var;
        this.f = new ArrayList();
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // u71
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        i81 i81Var = this.h;
        if (i81Var.h != null) {
            for (int i = 0; i < i81Var.h.b.size(); i++) {
                f71 f71Var = (f71) i81Var.h.b.get(i);
                b81 b81Var = new b81(1, true);
                b81Var.c = f71Var;
                arrayList2.add(b81Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        String G;
        if (zc9Var.f == 1) {
            k71 k71Var = (k71) zc9Var.a;
            ArrayList arrayList = this.e;
            f71 f71Var = ((b81) arrayList.get(i)).c;
            i81 i81Var = this.h;
            TLObject b2 = i81Var.e.getMessagesController().b2(f71Var.a);
            f71 f71Var2 = k71Var.a;
            boolean z = f71Var2 != null && f71Var2.a == f71Var.a;
            if (f71Var.a == Long.MAX_VALUE) {
                G = ue6.M0(2131752620, null);
                k71Var.getImageView().getAvatarDrawable().f(14);
                k71Var.getImageView().g(null, k71Var.getImageView().getAvatarDrawable());
            } else {
                ne0 imageView = k71Var.getImageView();
                G = imageView != null ? bh3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), b2) : bh3.G(null, null, b2);
            }
            k71Var.a = f71Var;
            k71Var.getImageView().setRoundRadius(gl.M(((b2 instanceof TLRPC.Chat) && ((TLRPC.Chat) b2).forum) ? 12.0f : 19.0f));
            String j0 = gl.j0(f71Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = k71Var.c;
            textView.setText(yw3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            hn hnVar = k71Var.d;
            hnVar.c(j0, false, true);
            hnVar.setVisibility(0);
            k71Var.f = z2;
            k71Var.setWillNotDraw(!z2);
            k71Var.requestLayout();
            boolean contains = i81Var.h.l.contains(Long.valueOf(f71Var.a));
            if (k71Var.n == null) {
                if (!contains) {
                    return;
                }
                qh2 qh2Var = new qh2(21, k71Var.b, k71Var.getContext());
                k71Var.n = qh2Var;
                qh2Var.b(-1, etb.d6, etb.k7);
                k71Var.n.setDrawUnchecked(false);
                k71Var.n.setDrawBackgroundAsArc(3);
                k71Var.addView(k71Var.n, vxe.d(24, 24.0f, (ue6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            k71Var.n.a(contains, z);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        return new eb9(i == 1 ? new k71(this.h.getContext(), null) : null);
    }
}
