// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xhc implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ xhc(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        n8c n8cVar = null;
        f2c f2cVar = null;
        q7c q7cVar = null;
        c1c c1cVar = null;
        h0c h0cVar = null;
        l6c l6cVar = null;
        k6c k6cVar = null;
        s4c s4cVar = null;
        oic oicVar = null;
        switch (this.a) {
            case 0:
                return TLRPC.TL_contact.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TLRPC.TL_sponsoredPeer.TLdeserialize(inputSerializedData, i, z);
            case 2:
                if (-75283823 != i) {
                    int i2 = n8c.a;
                } else {
                    n8cVar = new n8c();
                    n8cVar.peers = new ArrayList<>();
                }
                return (n8c) TLObject.TLdeserialize("topPeerCategoryPeers", n8cVar, inputSerializedData, i, z);
            case 3:
                if (-1310347068 != i) {
                    int i3 = oic.a;
                } else {
                    oicVar = new oic();
                }
                return (oic) TLObject.TLdeserialize("feed.hiddenChannel", oicVar, inputSerializedData, i, z);
            case 4:
                return TLRPC.TL_help_country.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.TL_help_peerColorOption.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TLRPC.RecentMeUrl.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TLRPC.StickerSetCovered.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.TL_availableReaction.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.TL_chatAdminWithInvites.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TLRPC.TL_chatInviteImporter.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TLRPC.DialogFilter.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TLRPC.ExportedChatInvite.TLdeserialize(inputSerializedData, i, z);
            case 13:
                if (1653379620 != i) {
                    int i4 = s4c.a;
                } else {
                    s4cVar = new s4c();
                }
                return (s4c) TLObject.TLdeserialize("missingInvitee", s4cVar, inputSerializedData, i, z);
            case 14:
                return TLRPC.TL_messageViews.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.savedDialog.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (-911191137 != i) {
                    int i5 = k6c.a;
                } else {
                    k6cVar = new k6c();
                }
                return (k6c) TLObject.TLdeserialize("searchResultsCalendarPeriod", k6cVar, inputSerializedData, i, z);
            case 17:
                if (2137295719 != i) {
                    int i6 = l6c.a;
                } else {
                    l6cVar = new l6c();
                }
                return (l6c) TLObject.TLdeserialize("searchResultPosition", l6cVar, inputSerializedData, i, z);
            case 18:
                return j6c.a(inputSerializedData, i, z);
            case 19:
                if (-177732982 != i) {
                    int i7 = h0c.a;
                } else {
                    h0cVar = new h0c();
                }
                return (h0c) TLObject.TLdeserialize("bankCardOpenUrl", h0cVar, inputSerializedData, i, z);
            case 20:
                if (429997937 != i) {
                    int i8 = c1c.a;
                } else {
                    c1cVar = new c1c();
                }
                return (c1c) TLObject.TLdeserialize("connectedBotStarRef", c1cVar, inputSerializedData, i, z);
            case 21:
                return TL_wallet.currencyRate.TLdeserialize(inputSerializedData, i, z);
            case 22:
                if (-753154979 != i) {
                    int i9 = q7c.a;
                } else {
                    q7cVar = new q7c();
                }
                return (q7c) TLObject.TLdeserialize("starGiftActiveAuctionState", q7cVar, inputSerializedData, i, z);
            case 23:
                return TL_stars.TL_StarGiftAuctionAcquiredGift.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TL_stars.TL_starGiftCollection.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return lnc.a(inputSerializedData, i, z);
            case 26:
                return TL_payments.starRefProgram.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_phone.groupCallDonor.TLdeserialize(inputSerializedData, i, z);
            case 28:
                if (-2132064081 != i) {
                    int i10 = f2c.a;
                } else {
                    f2cVar = new f2c();
                }
                return (f2c) TLObject.TLdeserialize("groupCallStreamChannel", f2cVar, inputSerializedData, i, z);
            default:
                return TL_stories.Boost.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
