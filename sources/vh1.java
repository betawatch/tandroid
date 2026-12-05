// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;

    public /* synthetic */ vh1(fkc fkcVar, byte b) {
        this.a = b;
        this.b = fkcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final fkc fkcVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new wh1(tLObject, fkcVar, tL_error));
                break;
            case 1:
                fkcVar.a(tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null);
                break;
            case 2:
                final byte b2 = 0;
                pl.e3(new Runnable() { // from class: x3b
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b3 = b2;
                        fkc fkcVar2 = fkcVar;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                if (!(tLObject2 instanceof TL_account.paidMessagesRevenue)) {
                                    fkcVar2.a(0L);
                                    break;
                                } else {
                                    fkcVar2.a(Long.valueOf(((TL_account.paidMessagesRevenue) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    sw6.d0(nic.t0).M1(tL_messages_stickerSet, true);
                                    if (!sw6.d0(nic.t0).D0(tL_messages_stickerSet.set.id, true)) {
                                        sw6.d0(nic.t0).i2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                fkcVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pl.e3(new Runnable() { // from class: x3b
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b32 = b3;
                        fkc fkcVar2 = fkcVar;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (!(tLObject2 instanceof TL_account.paidMessagesRevenue)) {
                                    fkcVar2.a(0L);
                                    break;
                                } else {
                                    fkcVar2.a(Long.valueOf(((TL_account.paidMessagesRevenue) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    sw6.d0(nic.t0).M1(tL_messages_stickerSet, true);
                                    if (!sw6.d0(nic.t0).D0(tL_messages_stickerSet.set.id, true)) {
                                        sw6.d0(nic.t0).i2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                fkcVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
