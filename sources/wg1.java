// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngc b;

    public /* synthetic */ wg1(ngc ngcVar, byte b) {
        this.a = b;
        this.b = ngcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ngc ngcVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new xg1(tLObject, ngcVar, tL_error));
                break;
            case 1:
                ngcVar.a(tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null);
                break;
            case 2:
                final byte b2 = 0;
                hl.d3(new Runnable() { // from class: m0b
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b3 = b2;
                        ngc ngcVar2 = ngcVar;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                if (!(tLObject2 instanceof TL_account.paidMessagesRevenue)) {
                                    ngcVar2.a(0L);
                                    break;
                                } else {
                                    ngcVar2.a(Long.valueOf(((TL_account.paidMessagesRevenue) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    qu6.d0(wec.t0).M1(tL_messages_stickerSet, true);
                                    if (!qu6.d0(wec.t0).D0(tL_messages_stickerSet.set.id, true)) {
                                        qu6.d0(wec.t0).i2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                ngcVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                hl.d3(new Runnable() { // from class: m0b
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b32 = b3;
                        ngc ngcVar2 = ngcVar;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (!(tLObject2 instanceof TL_account.paidMessagesRevenue)) {
                                    ngcVar2.a(0L);
                                    break;
                                } else {
                                    ngcVar2.a(Long.valueOf(((TL_account.paidMessagesRevenue) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    z = true;
                                    qu6.d0(wec.t0).M1(tL_messages_stickerSet, true);
                                    if (!qu6.d0(wec.t0).D0(tL_messages_stickerSet.set.id, true)) {
                                        qu6.d0(wec.t0).i2(null, tL_messages_stickerSet, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                ngcVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
