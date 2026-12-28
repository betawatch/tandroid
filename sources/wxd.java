// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wxd extends TLMethod {
    public final /* synthetic */ byte a;

    public /* synthetic */ wxd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        dbd dbdVar;
        ued uedVar;
        kjd kjdVar;
        switch (this.a) {
            case 0:
                return (xxb) TLObject.TLdeserialize("defaultHistoryTTL", 1135897376 != i ? null : new xxb(), inputSerializedData, i, z);
            case 1:
                if (718878489 != i) {
                    dbdVar = null;
                } else {
                    dbdVar = new dbd();
                    dbdVar.filters = new ArrayList<>();
                }
                return (dbd) TLObject.TLdeserialize("messages.dialogFilters", dbdVar, inputSerializedData, i, z);
            case 2:
                return jbd.a(inputSerializedData, i, z);
            case 3:
                return ezc.a(inputSerializedData, i, z);
            case 4:
                if (-1144199998 != i) {
                    uedVar = null;
                } else {
                    uedVar = new ued();
                    uedVar.rates = new ArrayList<>();
                }
                return (ued) TLObject.TLdeserialize("payments.currencyRates", uedVar, inputSerializedData, i, z);
            case 5:
                return vxb.a(inputSerializedData, i, z);
            case 6:
                return (bhd) TLObject.TLdeserialize("premium.myBoosts", -1696454430 != i ? null : new bhd(), inputSerializedData, i, z);
            case 7:
                return ezc.a(inputSerializedData, i, z);
            case 8:
                return uad.a(inputSerializedData, i, z);
            case 9:
                return (aid) TLObject.TLdeserialize("toncenter.streamingUrl", 428373505 != i ? null : new aid(), inputSerializedData, i, z);
            case 10:
                return kid.a(inputSerializedData, i, z);
            case 11:
                return (bjd) TLObject.TLdeserialize("wallet.existingBalance", -1108800883 != i ? null : new bjd(), inputSerializedData, i, z);
            case 12:
                return ezc.a(inputSerializedData, i, z);
            case 13:
                return (fjd) TLObject.TLdeserialize("wallet.proofChallenge", -1713105145 != i ? null : new fjd(), inputSerializedData, i, z);
            case 14:
                return a2d.a(inputSerializedData, i, z);
            default:
                if (236939414 != i) {
                    kjdVar = null;
                } else {
                    kjdVar = new kjd();
                    kjdVar.sessions = new ArrayList<>();
                }
                return (kjd) TLObject.TLdeserialize("wallet.tonConnectSessions", kjdVar, inputSerializedData, i, z);
        }
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "messages.getDefaultHistoryTTL";
            case 1:
                return "messages.getDialogFilters";
            case 2:
                return "messages.getEmojiGameInfo";
            case 3:
                return "messages.getPaidReactionPrivacy";
            case 4:
                return "payments.getCurrencyRates";
            case 5:
                return "phone.getCallConfig";
            case 6:
                return "premium.getMyBoosts";
            case 7:
                return "stories.getAllReadPeerStories";
            case 8:
                return "stories.getChatsToSend";
            case 9:
                return "toncenter.getStreamingUrl";
            case 10:
                return "updates.getState";
            case 11:
                return "wallet.getExistingWaltBalance";
            case 12:
                return "wallet.getGaslessInfo";
            case 13:
                return "wallet.getProofChallenge";
            case 14:
                return "wallet.getState";
            default:
                return "wallet.tonConnectGetSessions";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(1703637384);
                break;
            case 1:
                outputSerializedData.writeInt32(-271283063);
                break;
            case 2:
                outputSerializedData.writeInt32(-75592537);
                break;
            case 3:
                outputSerializedData.writeInt32(1193563562);
                break;
            case 4:
                outputSerializedData.writeInt32(-749108248);
                break;
            case 5:
                outputSerializedData.writeInt32(1430593449);
                break;
            case 6:
                outputSerializedData.writeInt32(199719754);
                break;
            case 7:
                outputSerializedData.writeInt32(-1688541191);
                break;
            case 8:
                outputSerializedData.writeInt32(-1519744160);
                break;
            case 9:
                outputSerializedData.writeInt32(-844143673);
                break;
            case 10:
                outputSerializedData.writeInt32(-304838614);
                break;
            case 11:
                outputSerializedData.writeInt32(1763656544);
                break;
            case 12:
                outputSerializedData.writeInt32(1949167777);
                break;
            case 13:
                outputSerializedData.writeInt32(539354775);
                break;
            case 14:
                outputSerializedData.writeInt32(-1417432262);
                break;
            default:
                outputSerializedData.writeInt32(-1476414098);
                break;
        }
    }
}
