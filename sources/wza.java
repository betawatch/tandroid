// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wza implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;

    public /* synthetic */ wza(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    @Override // glc
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                h3bVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    h3bVar.M0 = true;
                }
                h3bVar.dismiss();
                break;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview != null) {
                    h3bVar.j3 = stargiftupgradepreview.sample_attributes;
                    h3bVar.k3 = stargiftupgradepreview.prices;
                    h3bVar.l3 = stargiftupgradepreview.next_prices;
                    h3bVar.Z1();
                    break;
                } else {
                    h3bVar.getClass();
                    break;
                }
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                h3bVar.E2 = false;
                h3bVar.F2 = true;
                if (savedStarGift != null) {
                    h3bVar.h3 = Boolean.valueOf(savedStarGift.unsaved);
                    pa7 pa7Var = h3bVar.y2;
                    if (pa7Var != null && (message = pa7Var.k) != null) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                            boolean z = tL_messageActionStarGiftUnique.saved;
                            boolean z2 = !savedStarGift.unsaved;
                            if (z != z2) {
                                tL_messageActionStarGiftUnique.saved = z2;
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                            boolean z3 = tL_messageActionStarGift.saved;
                            boolean z4 = !savedStarGift.unsaved;
                            if (z3 != z4) {
                                tL_messageActionStarGift.saved = z4;
                            }
                        }
                        h3bVar.g2(pa7Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
