// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y44 extends gf9 {
    public final boolean c;
    public final /* synthetic */ a54 d;

    public y44(a54 a54Var, boolean z) {
        this.d = a54Var;
        this.c = z;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override // mf9
    public final int b() {
        boolean z = this.c;
        a54 a54Var = this.d;
        return (z ? a54Var.o1 : a54Var.n1).size();
    }

    @Override // mf9
    public final int d(int i) {
        return 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        ws5 k;
        lf0 lf0Var = (lf0) ig9Var.a;
        boolean z = this.c;
        a54 a54Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? a54Var.o1 : a54Var.n1).get(i);
        lf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = dy6.d0(a54Var.d1).n0(dy6.b0(stickerSetCovered.set), false);
            arrayList = n0 == null ? null : n0.documents;
        } else {
            arrayList = stickerSetCovered.covers;
        }
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            if (arrayList == null || arrayList.isEmpty()) {
                document = null;
            } else {
                if (stickerSetCovered.set != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (arrayList.get(i2).id == stickerSetCovered.set.thumb_document_id) {
                            document = arrayList.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                if (document == null) {
                    document = arrayList.get(0);
                }
            }
        }
        if (document != null) {
            if (z) {
                lf0Var.setColorFilter(pa7.C4(document) ? nwb.n0(a54Var.a2) : null);
            }
            TLObject x = hf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            tob d = vr3.d(stickerSetCovered.set.thumbs, nwb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || pa7.N4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = ws5.c(hf4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = ws5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            ws5 ws5Var = k;
            if (ws5Var != null) {
                String str = !be6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (pa7.L2(document, true) || pa7.N4(document))) {
                    if (d != null) {
                        lf0Var.q(ws5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        lf0Var.j(ws5.b(document), str, ws5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (ws5Var.p == 1) {
                    lf0Var.o(ws5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    lf0Var.o(ws5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        x44 x44Var = new x44(this, this.d.getContext());
        x44Var.u(bm.M(24.0f), bm.M(24.0f));
        x44Var.setLayerNum(1);
        x44Var.setAspectFit(true);
        x44Var.setLayoutParams(new uf9(bm.M(34.0f), bm.M(34.0f)));
        return new re9(x44Var);
    }
}
