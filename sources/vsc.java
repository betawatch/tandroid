// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vsc implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ vsc(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        tsc tscVar = null;
        cpc cpcVar = null;
        snc sncVar = null;
        dsb dsbVar = null;
        a5d a5dVar = null;
        z4d z4dVar = null;
        x4d x4dVar = null;
        e2d e2dVar = null;
        uhc uhcVar = null;
        pxb pxbVar = null;
        aqb aqbVar = null;
        TLObject tLObject = null;
        k1d k1dVar = null;
        TLObject ficVar = null;
        q0c q0cVar = null;
        switch (this.a) {
            case 0:
                if (-305282981 != i) {
                    int i2 = tsc.a;
                } else {
                    tscVar = new tsc();
                }
                return (tsc) TLObject.TLdeserialize("topPeer", tscVar, inputSerializedData, i, z);
            case 1:
                if (-373643672 != i) {
                    int i3 = q0c.a;
                } else {
                    q0cVar = new q0c();
                }
                return (q0c) TLObject.TLdeserialize("folderPeer", q0cVar, inputSerializedData, i, z);
            case 2:
                return d1c.a(inputSerializedData, i, z);
            case 3:
                int i4 = eic.a;
                if (i == -901375139) {
                    ficVar = new fic();
                } else if (i == -118740917) {
                    ficVar = new gic();
                }
                return (eic) TLObject.TLdeserialize("PeerLocated", ficVar, inputSerializedData, i, z);
            case 4:
                return eyb.a(inputSerializedData, i, z);
            case 5:
                return blc.a(inputSerializedData, i, z);
            case 6:
                return zsc.a(inputSerializedData, i, z);
            case 7:
                if (-1083010565 != i) {
                    int i5 = k1d.a;
                } else {
                    k1dVar = new k1d();
                }
                return (k1d) TLObject.TLdeserialize("videoMessageTrackEvent", k1dVar, inputSerializedData, i, z);
            case 8:
                return TLRPC.WebPageAttribute.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return fnc.a(inputSerializedData, i, z);
            case 10:
                int i6 = gnc.a;
                switch (i) {
                    case -2037765467:
                        tLObject = new mnc();
                        break;
                    case -2036501105:
                        tLObject = new hnc();
                        break;
                    case -1592506512:
                        tLObject = new onc();
                        break;
                    case -449327402:
                        tLObject = new nnc();
                        break;
                    case -391902247:
                        tLObject = new inc();
                        break;
                    case 12467706:
                        tLObject = new lnc();
                        break;
                    case 878931416:
                        pnc pncVar = new pnc();
                        pncVar.file_hash = new ArrayList<>();
                        tLObject = pncVar;
                        break;
                    case 1717706985:
                        knc kncVar = new knc();
                        kncVar.file_hash = new ArrayList<>();
                        tLObject = kncVar;
                        break;
                    case 2054162547:
                        tLObject = new jnc();
                        break;
                }
                return (gnc) TLObject.TLdeserialize("SecureValueError", tLObject, inputSerializedData, i, z);
            case 11:
                if (-1392388579 != i) {
                    int i7 = aqb.a;
                } else {
                    aqbVar = new aqb();
                }
                return (aqb) TLObject.TLdeserialize("authorization", aqbVar, inputSerializedData, i, z);
            case 12:
                return wrb.a(inputSerializedData, i, z);
            case 13:
                return uwb.a(inputSerializedData, i, z);
            case 14:
                if (54448129 != i) {
                    int i8 = pxb.a;
                } else {
                    pxbVar = new pxb();
                }
                return (pxb) TLObject.TLdeserialize("connectedBot", pxbVar, inputSerializedData, i, z);
            case 15:
                return TLRPC.EmojiStatus.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (-1738457409 != i) {
                    int i9 = uhc.a;
                } else {
                    uhcVar = new uhc();
                }
                return (uhc) TLObject.TLdeserialize("passkey", uhcVar, inputSerializedData, i, z);
            case 17:
                return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return s1d.TLdeserialize(inputSerializedData, i, z);
            case 19:
                if (-1493633966 != i) {
                    int i10 = e2d.a;
                } else {
                    e2dVar = new e2d();
                }
                return (e2d) TLObject.TLdeserialize("webAuthorization", e2dVar, inputSerializedData, i, z);
            case 20:
                return i2d.a(inputSerializedData, i, z);
            case 21:
                if (-707511254 != i) {
                    int i11 = x4d.a;
                } else {
                    x4dVar = new x4d();
                }
                return (x4d) TLObject.TLdeserialize("agentModel", x4dVar, inputSerializedData, i, z);
            case 22:
                if (1194491015 != i) {
                    int i12 = z4d.a;
                } else {
                    z4dVar = new z4d();
                }
                return (z4d) TLObject.TLdeserialize("agentProvider", z4dVar, inputSerializedData, i, z);
            case 23:
                if (2018344464 != i) {
                    int i13 = a5d.a;
                } else {
                    a5dVar = new a5d();
                }
                return (a5d) TLObject.TLdeserialize("agent.providerKey", a5dVar, inputSerializedData, i, z);
            case 24:
                return lpb.a(inputSerializedData, i, z);
            case 25:
                return mrb.a(inputSerializedData, i, z);
            case 26:
                if (531458253 != i) {
                    int i14 = dsb.a;
                } else {
                    dsbVar = new dsb();
                }
                return (dsb) TLObject.TLdeserialize("channelAdminLogEvent", dsbVar, inputSerializedData, i, z);
            case 27:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 28:
                if (-1206095820 != i) {
                    int i15 = snc.a;
                } else {
                    sncVar = new snc();
                }
                return (snc) TLObject.TLdeserialize("sendAsPeer", sncVar, inputSerializedData, i, z);
            default:
                if (1124938064 != i) {
                    int i16 = cpc.a;
                } else {
                    cpcVar = new cpc();
                }
                return (cpc) TLObject.TLdeserialize("sponsoredMessageReportOption", cpcVar, inputSerializedData, i, z);
        }
    }
}
