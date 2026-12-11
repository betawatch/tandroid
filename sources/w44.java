// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w44 extends xe9 {
    public final boolean c;
    public final /* synthetic */ y44 d;

    public w44(y44 y44Var, boolean z) {
        this.d = y44Var;
        this.c = z;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override // df9
    public final int b() {
        boolean z = this.c;
        y44 y44Var = this.d;
        return (z ? y44Var.o1 : y44Var.n1).size();
    }

    @Override // df9
    public final int d(int i) {
        return 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        ArrayList<TLRPC.Document> arrayList;
        vs5 k;
        lf0 lf0Var = (lf0) zf9Var.a;
        boolean z = this.c;
        y44 y44Var = this.d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) (z ? y44Var.o1 : y44Var.n1).get(i);
        lf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = rx6.d0(y44Var.d1).n0(rx6.b0(stickerSetCovered.set), false);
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
                lf0Var.setColorFilter(ca7.C4(document) ? jwb.n0(y44Var.a2) : null);
            }
            TLObject x = gf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            pob d = ur3.d(stickerSetCovered.set.thumbs, jwb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || ca7.N4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = vs5.c(gf4.x(document.thumbs, 90, false, null, false), document);
            } else if (!(x instanceof TLRPC.PhotoSize)) {
                return;
            } else {
                k = vs5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            vs5 vs5Var = k;
            if (vs5Var != null) {
                String str = !ae6.e(z ? 16388 : 1) ? "30_30_firstframe" : "30_30";
                if (z2 && (ca7.L2(document, true) || ca7.N4(document))) {
                    if (d != null) {
                        lf0Var.q(vs5.b(document), str, d, stickerSetCovered);
                        return;
                    } else {
                        lf0Var.j(vs5.b(document), str, vs5Var, null, 0, stickerSetCovered);
                        return;
                    }
                }
                if (vs5Var.p == 1) {
                    lf0Var.o(vs5Var, str, "tgs", d, stickerSetCovered);
                } else {
                    lf0Var.o(vs5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        v44 v44Var = new v44(this, this.d.getContext());
        v44Var.u(am.M(24.0f), am.M(24.0f));
        v44Var.setLayerNum(1);
        v44Var.setAspectFit(true);
        v44Var.setLayoutParams(new lf9(am.M(34.0f), am.M(34.0f)));
        return new ie9(v44Var);
    }
}
