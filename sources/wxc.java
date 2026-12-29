// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wxc implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ wxc(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        h3c h3cVar = null;
        urc urcVar = null;
        kqc kqcVar = null;
        lub lubVar = null;
        u7d u7dVar = null;
        t7d t7dVar = null;
        r7d r7dVar = null;
        y4d y4dVar = null;
        mkc mkcVar = null;
        xzb xzbVar = null;
        isb isbVar = null;
        TLObject tLObject = null;
        e4d e4dVar = null;
        TLObject xkcVar = null;
        switch (this.a) {
            case 0:
                if (-373643672 != i) {
                    int i2 = h3c.a;
                } else {
                    h3cVar = new h3c();
                }
                return (h3c) TLObject.TLdeserialize("folderPeer", h3cVar, inputSerializedData, i, z);
            case 1:
                return u3c.a(inputSerializedData, i, z);
            case 2:
                int i3 = wkc.a;
                if (i == -901375139) {
                    xkcVar = new xkc();
                } else if (i == -118740917) {
                    xkcVar = new ykc();
                }
                return (wkc) TLObject.TLdeserialize("PeerLocated", xkcVar, inputSerializedData, i, z);
            case 3:
                return m0c.a(inputSerializedData, i, z);
            case 4:
                return tnc.a(inputSerializedData, i, z);
            case 5:
                return rvc.a(inputSerializedData, i, z);
            case 6:
                if (-1083010565 != i) {
                    int i4 = e4d.a;
                } else {
                    e4dVar = new e4d();
                }
                return (e4d) TLObject.TLdeserialize("videoMessageTrackEvent", e4dVar, inputSerializedData, i, z);
            case 7:
                return TLRPC.WebPageAttribute.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return xpc.a(inputSerializedData, i, z);
            case 9:
                int i5 = ypc.a;
                switch (i) {
                    case -2037765467:
                        tLObject = new eqc();
                        break;
                    case -2036501105:
                        tLObject = new zpc();
                        break;
                    case -1592506512:
                        tLObject = new gqc();
                        break;
                    case -449327402:
                        tLObject = new fqc();
                        break;
                    case -391902247:
                        tLObject = new aqc();
                        break;
                    case 12467706:
                        tLObject = new dqc();
                        break;
                    case 878931416:
                        hqc hqcVar = new hqc();
                        hqcVar.file_hash = new ArrayList<>();
                        tLObject = hqcVar;
                        break;
                    case 1717706985:
                        cqc cqcVar = new cqc();
                        cqcVar.file_hash = new ArrayList<>();
                        tLObject = cqcVar;
                        break;
                    case 2054162547:
                        tLObject = new bqc();
                        break;
                }
                return (ypc) TLObject.TLdeserialize("SecureValueError", tLObject, inputSerializedData, i, z);
            case 10:
                if (-1392388579 != i) {
                    int i6 = isb.a;
                } else {
                    isbVar = new isb();
                }
                return (isb) TLObject.TLdeserialize("authorization", isbVar, inputSerializedData, i, z);
            case 11:
                return eub.a(inputSerializedData, i, z);
            case 12:
                return czb.a(inputSerializedData, i, z);
            case 13:
                if (54448129 != i) {
                    int i7 = xzb.a;
                } else {
                    xzbVar = new xzb();
                }
                return (xzb) TLObject.TLdeserialize("connectedBot", xzbVar, inputSerializedData, i, z);
            case 14:
                return TLRPC.EmojiStatus.TLdeserialize(inputSerializedData, i, z);
            case 15:
                if (-1738457409 != i) {
                    int i8 = mkc.a;
                } else {
                    mkcVar = new mkc();
                }
                return (mkc) TLObject.TLdeserialize("passkey", mkcVar, inputSerializedData, i, z);
            case 16:
                return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return m4d.TLdeserialize(inputSerializedData, i, z);
            case 18:
                if (-1493633966 != i) {
                    int i9 = y4d.a;
                } else {
                    y4dVar = new y4d();
                }
                return (y4d) TLObject.TLdeserialize("webAuthorization", y4dVar, inputSerializedData, i, z);
            case 19:
                return c5d.a(inputSerializedData, i, z);
            case 20:
                if (-707511254 != i) {
                    int i10 = r7d.a;
                } else {
                    r7dVar = new r7d();
                }
                return (r7d) TLObject.TLdeserialize("agentModel", r7dVar, inputSerializedData, i, z);
            case 21:
                if (1194491015 != i) {
                    int i11 = t7d.a;
                } else {
                    t7dVar = new t7d();
                }
                return (t7d) TLObject.TLdeserialize("agentProvider", t7dVar, inputSerializedData, i, z);
            case 22:
                if (2018344464 != i) {
                    int i12 = u7d.a;
                } else {
                    u7dVar = new u7d();
                }
                return (u7d) TLObject.TLdeserialize("agent.providerKey", u7dVar, inputSerializedData, i, z);
            case 23:
                return srb.a(inputSerializedData, i, z);
            case 24:
                return utb.a(inputSerializedData, i, z);
            case 25:
                if (531458253 != i) {
                    int i13 = lub.a;
                } else {
                    lubVar = new lub();
                }
                return (lub) TLObject.TLdeserialize("channelAdminLogEvent", lubVar, inputSerializedData, i, z);
            case 26:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 27:
                if (-1206095820 != i) {
                    int i14 = kqc.a;
                } else {
                    kqcVar = new kqc();
                }
                return (kqc) TLObject.TLdeserialize("sendAsPeer", kqcVar, inputSerializedData, i, z);
            case 28:
                if (1124938064 != i) {
                    int i15 = urc.a;
                } else {
                    urcVar = new urc();
                }
                return (urc) TLObject.TLdeserialize("sponsoredMessageReportOption", urcVar, inputSerializedData, i, z);
            default:
                return TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
