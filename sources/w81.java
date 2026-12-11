// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w81 extends r81 {
    public final ArrayList f;
    public final /* synthetic */ g91 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w81(g91 g91Var) {
        super(0);
        this.h = g91Var;
        this.f = new ArrayList();
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override // r81
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        g91 g91Var = this.h;
        if (g91Var.h != null) {
            for (int i = 0; i < g91Var.h.b.size(); i++) {
                c81 c81Var = (c81) g91Var.h.b.get(i);
                z81 z81Var = new z81(1, true);
                z81Var.c = c81Var;
                arrayList2.add(z81Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        String G;
        if (zf9Var.f == 1) {
            h81 h81Var = (h81) zf9Var.a;
            ArrayList arrayList = this.e;
            c81 c81Var = ((z81) arrayList.get(i)).c;
            g91 g91Var = this.h;
            TLObject b2 = g91Var.e.getMessagesController().b2(c81Var.a);
            c81 c81Var2 = h81Var.a;
            boolean z = c81Var2 != null && c81Var2.a == c81Var.a;
            if (c81Var.a == Long.MAX_VALUE) {
                G = jh6.M0(2131752622, null);
                h81Var.getImageView().getAvatarDrawable().f(14);
                h81Var.getImageView().g(null, h81Var.getImageView().getAvatarDrawable());
            } else {
                lf0 imageView = h81Var.getImageView();
                G = imageView != null ? fi3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), b2) : fi3.G(null, null, b2);
            }
            h81Var.a = c81Var;
            h81Var.getImageView().setRoundRadius(am.M(((b2 instanceof TLRPC.Chat) && ((TLRPC.Chat) b2).forum) ? 12.0f : 19.0f));
            String j0 = am.j0(c81Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = h81Var.c;
            textView.setText(ay3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            io ioVar = h81Var.d;
            ioVar.c(j0, false, true);
            ioVar.setVisibility(0);
            h81Var.f = z2;
            h81Var.setWillNotDraw(!z2);
            h81Var.requestLayout();
            boolean contains = g91Var.h.l.contains(Long.valueOf(c81Var.a));
            if (h81Var.n == null) {
                if (!contains) {
                    return;
                }
                mi2 mi2Var = new mi2(21, h81Var.b, h81Var.getContext());
                h81Var.n = mi2Var;
                mi2Var.b(-1, jwb.d6, jwb.k7);
                h81Var.n.setDrawUnchecked(false);
                h81Var.n.setDrawBackgroundAsArc(3);
                h81Var.addView(h81Var.n, b1f.d(24, 24.0f, (jh6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            h81Var.n.a(contains, z);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        return new ie9(i == 1 ? new h81(this.h.getContext(), null) : null);
    }
}
