// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class x9b implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    public /* synthetic */ x9b(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                ndbVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    ndbVar.P0 = true;
                }
                ndbVar.dismiss();
                break;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview != null) {
                    ndbVar.s3 = stargiftupgradepreview.sample_attributes;
                    ndbVar.t3 = stargiftupgradepreview.prices;
                    ndbVar.u3 = stargiftupgradepreview.next_prices;
                    ndbVar.e2();
                    break;
                } else {
                    ndbVar.getClass();
                    break;
                }
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                ndbVar.K2 = false;
                ndbVar.L2 = true;
                if (savedStarGift != null) {
                    ndbVar.q3 = Boolean.valueOf(savedStarGift.unsaved);
                    qh7 qh7Var = ndbVar.E2;
                    if (qh7Var != null && (message = qh7Var.k) != null) {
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
                        ndbVar.l2(qh7Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
