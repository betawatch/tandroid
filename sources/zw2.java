// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zw2 extends qa9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ cx2 d;

    public zw2(cx2 cx2Var, ArrayList arrayList) {
        this.d = cx2Var;
        this.c = arrayList;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override // xa9
    public final int b() {
        return this.c.size();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        bx2 bx2Var = (bx2) ub9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        de0 de0Var = bx2Var.a;
        bx2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        xpa xpaVar = bx2Var.b;
        if (z) {
            xpaVar.l(xd6.M0(2131748008, null), false);
            de0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        xpaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            de0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize x = zc4.x(document.thumbs, 90, false, null, false);
        dkb f = yp3.f(stickerSetCovered.cover, xrb.a7, 1.0f, bx2Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            de0Var.o(mp5.c(x, document2), null, "webp", null, stickerSetCovered);
        } else if (x != null) {
            de0Var.o(mp5.c(x, document2), null, "webp", f, stickerSetCovered);
        } else {
            de0Var.o(mp5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        bx2 bx2Var = new bx2(viewGroup.getContext(), this.d.c0);
        bx2Var.setLayoutParams(new gb9(-2, hl.M(48.0f)));
        return new ba9(bx2Var);
    }
}
