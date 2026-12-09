// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vy2 extends gf9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ yy2 d;

    public vy2(yy2 yy2Var, ArrayList arrayList) {
        this.d = yy2Var;
        this.c = arrayList;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override // mf9
    public final int b() {
        return this.c.size();
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        xy2 xy2Var = (xy2) ig9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        lf0 lf0Var = xy2Var.a;
        xy2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        qua quaVar = xy2Var.b;
        if (z) {
            quaVar.l(kh6.M0(2131747997, null), false);
            lf0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        quaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            lf0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize x = hf4.x(document.thumbs, 90, false, null, false);
        tob f = vr3.f(stickerSetCovered.cover, nwb.a7, 1.0f, xy2Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            lf0Var.o(ws5.c(x, document2), null, "webp", null, stickerSetCovered);
        } else if (x != null) {
            lf0Var.o(ws5.c(x, document2), null, "webp", f, stickerSetCovered);
        } else {
            lf0Var.o(ws5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        xy2 xy2Var = new xy2(viewGroup.getContext(), this.d.c0);
        xy2Var.setLayoutParams(new uf9(-2, bm.M(48.0f)));
        return new re9(xy2Var);
    }
}
