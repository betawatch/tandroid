// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y24 extends qa9 {
    public final boolean c;
    public final /* synthetic */ a34 d;

    public y24(a34 a34Var, boolean z) {
        this.d = a34Var;
        this.c = z;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override // xa9
    public final int b() {
        boolean z = this.c;
        a34 a34Var = this.d;
        return (z ? a34Var.o1 : a34Var.n1).size();
    }

    @Override // xa9
    public final int d(int i) {
        return 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        mp5 k;
        de0 de0Var = (de0) ub9Var.a;
        boolean z = this.c;
        a34 a34Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? a34Var.o1 : a34Var.n1).get(i);
        de0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = qu6.d0(a34Var.d1).n0(qu6.b0(stickerSetCovered.set), false);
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
                de0Var.setColorFilter(a77.B4(document) ? xrb.n0(a34Var.a2) : null);
            }
            TLObject x = zc4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            dkb d = yp3.d(stickerSetCovered.set.thumbs, xrb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || a77.M4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = mp5.c(zc4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = mp5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            mp5 mp5Var = k;
            if (mp5Var != null) {
                String str = !oa6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (a77.K2(document, true) || a77.M4(document))) {
                    if (d != null) {
                        de0Var.q(mp5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        de0Var.j(mp5.b(document), str, mp5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (mp5Var.p == 1) {
                    de0Var.o(mp5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    de0Var.o(mp5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        x24 x24Var = new x24(this, this.d.getContext());
        x24Var.u(hl.M(24.0f), hl.M(24.0f));
        x24Var.setLayerNum(1);
        x24Var.setAspectFit(true);
        x24Var.setLayoutParams(new gb9(hl.M(34.0f), hl.M(34.0f)));
        return new ba9(x24Var);
    }
}
