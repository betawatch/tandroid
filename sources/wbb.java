// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wbb extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new wbb());
    }

    @Override // fgc
    public final void a(ye9 ye9Var, View view, ggc ggcVar) {
        xbb xbbVar = (xbb) view;
        boolean z = false;
        xbbVar.b(ggcVar != null && ggcVar.e, true);
        if ((ye9Var instanceof whc) && ((whc) ye9Var).l3) {
            z = true;
        }
        xbbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // fgc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        int i = rhcVar.f;
        xbb xbbVar = (xbb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) ggcVar.H;
        boolean z2 = false;
        xbbVar.d(tL_messages_stickerSet, z, false);
        xbbVar.b(ggcVar.e, false);
        xbbVar.c(whcVar.l3);
        xbbVar.setOnOptionsClick(ggcVar.E);
        xbbVar.E.setOnClickListener(ggcVar.F);
        xbbVar.F.setOnClickListener(ggcVar.F);
        xbbVar.G.setOnClickListener(ggcVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = rx6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = djc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (ca7.n3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            xbbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        xbbVar.e(i2);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        xbb xbbVar = new xbb(context, 1);
        if (ye9Var instanceof whc) {
            xbbVar.setOnReorderButtonTouchListener(new h8((whc) ye9Var, xbbVar, (byte) 7));
        }
        return xbbVar;
    }
}
