// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y6d implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ y6d(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        nxb nxbVar = null;
        mgc mgcVar = null;
        TLObject czbVar = null;
        ewb ewbVar = null;
        uub uubVar = null;
        dqb dqbVar = null;
        cqb cqbVar = null;
        ksc kscVar = null;
        TLObject tLObject = null;
        c9d c9dVar = null;
        u8d u8dVar = null;
        t8d t8dVar = null;
        f8d f8dVar = null;
        a8d a8dVar = null;
        TLObject tLObject2 = null;
        wsc wscVar = null;
        dpc dpcVar = null;
        xjc xjcVar = null;
        m1c m1cVar = null;
        rxb rxbVar = null;
        sxb sxbVar = null;
        dic dicVar = null;
        switch (this.a) {
            case 0:
                return TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(inputSerializedData, i, z);
            case 1:
                if (2078997125 != i) {
                    int i2 = nxb.a;
                } else {
                    nxbVar = new nxb();
                }
                return (nxb) TLObject.TLdeserialize("communityPeerRequest", nxbVar, inputSerializedData, i, z);
            case 2:
                if (-386039788 != i) {
                    int i3 = dic.a;
                } else {
                    dicVar = new dic();
                }
                return (dic) TLObject.TLdeserialize("peerBlocked", dicVar, inputSerializedData, i, z);
            case 3:
                if (496600883 != i) {
                    int i4 = sxb.a;
                } else {
                    sxbVar = new sxb();
                }
                return (sxb) TLObject.TLdeserialize("contactBirthday", sxbVar, inputSerializedData, i, z);
            case 4:
                if (341499403 != i) {
                    int i5 = rxb.a;
                } else {
                    rxbVar = new rxb();
                }
                return (rxb) TLObject.TLdeserialize("contact", rxbVar, inputSerializedData, i, z);
            case 5:
                if (-1052885936 != i) {
                    int i6 = m1c.a;
                } else {
                    m1cVar = new m1c();
                }
                return (m1c) TLObject.TLdeserialize("importedContact", m1cVar, inputSerializedData, i, z);
            case 6:
                if (1558266229 != i) {
                    int i7 = xjc.a;
                } else {
                    xjcVar = new xjc();
                }
                return (xjc) TLObject.TLdeserialize("popularContact", xjcVar, inputSerializedData, i, z);
            case 7:
                if (-963180333 != i) {
                    int i8 = dpc.a;
                } else {
                    dpcVar = new dpc();
                }
                return (dpc) TLObject.TLdeserialize("sponsoredPeer", dpcVar, inputSerializedData, i, z);
            case 8:
                if (-75283823 != i) {
                    int i9 = wsc.a;
                } else {
                    wscVar = new wsc();
                    wscVar.peers = new ArrayList<>();
                }
                return (wsc) TLObject.TLdeserialize("topPeerCategoryPeers", wscVar, inputSerializedData, i, z);
            case 9:
                int i10 = h0c.a;
                if (i == 1697598577) {
                    k0c k0cVar = new k0c();
                    k0cVar.messages = new ArrayList<>();
                    tLObject2 = k0cVar;
                } else if (i == 1810307195) {
                    tLObject2 = new i0c();
                } else if (i == 2121511845) {
                    tLObject2 = new j0c();
                }
                return (h0c) TLObject.TLdeserialize("FeedItem", tLObject2, inputSerializedData, i, z);
            case 10:
                if (-1310347068 != i) {
                    int i11 = a8d.a;
                } else {
                    a8dVar = new a8d();
                }
                return (a8d) TLObject.TLdeserialize("feed.hiddenChannel", a8dVar, inputSerializedData, i, z);
            case 11:
                if (1816553187 != i) {
                    int i12 = f8d.a;
                } else {
                    f8dVar = new f8d();
                }
                return (f8d) TLObject.TLdeserialize("feed.interestCategory", f8dVar, inputSerializedData, i, z);
            case 12:
                if (-1014526429 != i) {
                    int i13 = t8d.a;
                } else {
                    t8dVar = new t8d();
                    t8dVar.country_codes = new ArrayList<>();
                }
                return (t8d) TLObject.TLdeserialize("help.country", t8dVar, inputSerializedData, i, z);
            case 13:
                if (1107543535 != i) {
                    int i14 = u8d.a;
                } else {
                    u8dVar = new u8d();
                    u8dVar.prefixes = new ArrayList<>();
                    u8dVar.patterns = new ArrayList<>();
                }
                return (u8d) TLObject.TLdeserialize("help.countryCode", u8dVar, inputSerializedData, i, z);
            case 14:
                if (-1377014082 != i) {
                    int i15 = c9d.a;
                } else {
                    c9dVar = new c9d();
                }
                return (c9d) TLObject.TLdeserialize("help.peerColorOption", c9dVar, inputSerializedData, i, z);
            case 15:
                int i16 = flc.a;
                switch (i) {
                    case -1294306862:
                        tLObject = new glc();
                        break;
                    case -1188296222:
                        tLObject = new klc();
                        break;
                    case -1140172836:
                        tLObject = new ilc();
                        break;
                    case -347535331:
                        tLObject = new hlc();
                        break;
                    case 1189204285:
                        tLObject = new jlc();
                        break;
                }
                return (flc) TLObject.TLdeserialize("RecentMeUrl", tLObject, inputSerializedData, i, z);
            case 16:
                if (-7173643 != i) {
                    int i17 = ksc.a;
                } else {
                    kscVar = new ksc();
                }
                return (ksc) TLObject.TLdeserialize("timezone", kscVar, inputSerializedData, i, z);
            case 17:
                return TLRPC.StickerSet.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return rrc.TLdeserialize(inputSerializedData, i, z);
            case 19:
                if (-1815879042 != i) {
                    int i18 = cqb.a;
                } else {
                    cqbVar = new cqb();
                }
                return (cqb) TLObject.TLdeserialize("availableEffect", cqbVar, inputSerializedData, i, z);
            case 20:
                if (-1065882623 != i) {
                    int i19 = dqb.a;
                } else {
                    dqbVar = new dqb();
                }
                return (dqb) TLObject.TLdeserialize("availableReaction", dqbVar, inputSerializedData, i, z);
            case 21:
                if (-219353309 != i) {
                    int i20 = uub.a;
                } else {
                    uubVar = new uub();
                }
                return (uub) TLObject.TLdeserialize("chatAdminWithInvites", uubVar, inputSerializedData, i, z);
            case 22:
                if (-1940201511 != i) {
                    int i21 = ewb.a;
                } else {
                    ewbVar = new ewb();
                }
                return (ewb) TLObject.TLdeserialize("chatInviteImporter", ewbVar, inputSerializedData, i, z);
            case 23:
                return zxb.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.ForumTopic.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return yxb.TLdeserialize(inputSerializedData, i, z);
            case 26:
                int i22 = azb.a;
                if (i == -2133693241) {
                    czbVar = new czb();
                } else if (i == 154914612) {
                    czbVar = new dzb();
                } else if (i == 2056961449) {
                    czbVar = new bzb();
                }
                return (azb) TLObject.TLdeserialize("EmojiGroup", czbVar, inputSerializedData, i, z);
            case 27:
                return xzb.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_forumTopic.TLdeserialize(inputSerializedData, i, z);
            default:
                if (1653379620 != i) {
                    int i23 = mgc.a;
                } else {
                    mgcVar = new mgc();
                }
                return (mgc) TLObject.TLdeserialize("missingInvitee", mgcVar, inputSerializedData, i, z);
        }
    }
}
