// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xw2 extends k99 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ax2 d;

    public xw2(ax2 ax2Var, ArrayList arrayList) {
        this.d = ax2Var;
        this.c = arrayList;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override // r99
    public final int b() {
        return this.c.size();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        zw2 zw2Var = (zw2) na9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        de0 de0Var = zw2Var.a;
        zw2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        qoa qoaVar = zw2Var.b;
        if (z) {
            qoaVar.l(sc6.M0(2131748008, null), false);
            de0Var.setImageResource(R.drawable.msg_addbot);
            return;
        }
        qoaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            de0Var.k(null, null, null, null, null, 0);
            return;
        }
        TLRPC.PhotoSize x = tc4.x(document.thumbs, 90, false, null, false);
        wib f = vp3.f(stickerSetCovered.cover, pqb.a7, 1.0f, zw2Var.c);
        TLRPC.Document document2 = stickerSetCovered.cover;
        if (f == null) {
            de0Var.o(io5.c(x, document2), null, "webp", null, stickerSetCovered);
        } else if (x != null) {
            de0Var.o(io5.c(x, document2), null, "webp", f, stickerSetCovered);
        } else {
            de0Var.o(io5.b(document2), null, "webp", f, stickerSetCovered);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        zw2 zw2Var = new zw2(viewGroup.getContext(), this.d.c0);
        zw2Var.setLayoutParams(new z99(-2, gl.M(48.0f)));
        return new v89(zw2Var);
    }
}
