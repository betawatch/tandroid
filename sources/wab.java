// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wab implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ wab(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                mebVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    mebVar.P0 = true;
                }
                mebVar.dismiss();
                break;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview != null) {
                    mebVar.s3 = stargiftupgradepreview.sample_attributes;
                    mebVar.t3 = stargiftupgradepreview.prices;
                    mebVar.u3 = stargiftupgradepreview.next_prices;
                    mebVar.e2();
                    break;
                } else {
                    mebVar.getClass();
                    break;
                }
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                mebVar.K2 = false;
                mebVar.L2 = true;
                if (savedStarGift != null) {
                    mebVar.q3 = Boolean.valueOf(savedStarGift.unsaved);
                    fi7 fi7Var = mebVar.E2;
                    if (fi7Var != null && (message = fi7Var.k) != null) {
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
                        mebVar.l2(fi7Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
