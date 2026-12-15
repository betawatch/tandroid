// default package

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z81 extends u81 {
    public final ArrayList f;
    public final /* synthetic */ j91 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(j91 j91Var) {
        super(0);
        this.h = j91Var;
        this.f = new ArrayList();
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override // u81
    public final void F() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        j91 j91Var = this.h;
        if (j91Var.h != null) {
            for (int i = 0; i < j91Var.h.b.size(); i++) {
                f81 f81Var = (f81) j91Var.h.b.get(i);
                c91 c91Var = new c91(1, true);
                c91Var.c = f81Var;
                arrayList2.add(c91Var);
            }
        }
        E(arrayList, arrayList2);
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        String G;
        if (fh9Var.f == 1) {
            k81 k81Var = (k81) fh9Var.a;
            ArrayList arrayList = this.e;
            f81 f81Var = ((c91) arrayList.get(i)).c;
            j91 j91Var = this.h;
            TLObject b2 = j91Var.e.getMessagesController().b2(f81Var.a);
            f81 f81Var2 = k81Var.a;
            boolean z = f81Var2 != null && f81Var2.a == f81Var.a;
            if (f81Var.a == Long.MAX_VALUE) {
                G = ii6.M0(2131752622, null);
                k81Var.getImageView().getAvatarDrawable().f(14);
                k81Var.getImageView().g(null, k81Var.getImageView().getAvatarDrawable());
            } else {
                mf0 imageView = k81Var.getImageView();
                G = imageView != null ? si3.G(imageView.getImageReceiver(), imageView.getAvatarDrawable(), b2) : si3.G(null, null, b2);
            }
            k81Var.a = f81Var;
            k81Var.getImageView().setRoundRadius(bm.M(((b2 instanceof TLRPC.Chat) && ((TLRPC.Chat) b2).forum) ? 12.0f : 19.0f));
            String j0 = bm.j0(f81Var.c, false, false);
            boolean z2 = i < arrayList.size() - 1;
            TextView textView = k81Var.c;
            textView.setText(ry3.m(G, textView.getPaint().getFontMetricsInt(), false, null, 0));
            jo joVar = k81Var.d;
            joVar.c(j0, false, true);
            joVar.setVisibility(0);
            k81Var.f = z2;
            k81Var.setWillNotDraw(!z2);
            k81Var.requestLayout();
            boolean contains = j91Var.h.l.contains(Long.valueOf(f81Var.a));
            if (k81Var.n == null) {
                if (!contains) {
                    return;
                }
                yi2 yi2Var = new yi2(21, k81Var.b, k81Var.getContext());
                k81Var.n = yi2Var;
                yi2Var.b(-1, eyb.X5, eyb.e7);
                k81Var.n.setDrawUnchecked(false);
                k81Var.n.setDrawBackgroundAsArc(3);
                k81Var.addView(k81Var.n, j3f.d(24, 24.0f, (ii6.a0 ? 5 : 3) | 48, 38.0f, 25.0f, 38.0f, 0.0f));
            }
            k81Var.n.a(contains, z);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new of9(i == 1 ? new k81(this.h.getContext(), null) : null);
    }
}
