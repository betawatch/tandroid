// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wab extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new wab());
    }

    @Override // qfc
    public final void a(td9 td9Var, View view, rfc rfcVar) {
        xab xabVar = (xab) view;
        boolean z = false;
        xabVar.b(rfcVar != null && rfcVar.e, true);
        if ((td9Var instanceof fhc) && ((fhc) td9Var).k3) {
            z = true;
        }
        xabVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // qfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        int i = ahcVar.f;
        xab xabVar = (xab) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) rfcVar.H;
        boolean z2 = false;
        xabVar.d(tL_messages_stickerSet, z, false);
        xabVar.b(rfcVar.e, false);
        xabVar.c(fhcVar.k3);
        xabVar.setOnOptionsClick(rfcVar.E);
        xabVar.E.setOnClickListener(rfcVar.F);
        xabVar.F.setOnClickListener(rfcVar.F);
        xabVar.G.setOnClickListener(rfcVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = sw6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = nic.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (e97.n3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            xabVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        xabVar.e(i2);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        xab xabVar = new xab(context, 1);
        if (td9Var instanceof fhc) {
            xabVar.setOnReorderButtonTouchListener(new g8((fhc) td9Var, xabVar, (byte) 7));
        }
        return xabVar;
    }
}
