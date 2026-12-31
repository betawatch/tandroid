// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zgc implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ zgc(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        wad wadVar = null;
        TLObject incVar = null;
        eyb eybVar = null;
        v1d v1dVar = null;
        pzc pzcVar = null;
        cyc cycVar = null;
        dxc dxcVar = null;
        xkb xkbVar = null;
        rvc rvcVar = null;
        rhc rhcVar = null;
        kmc kmcVar = null;
        lmc lmcVar = null;
        jmc jmcVar = null;
        switch (this.a) {
            case 0:
                return dhc.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TL_keyboard.PageButton.TLdeserialize(inputSerializedData, i, z);
            case 2:
                int i2 = zlc.a;
                switch (i) {
                    case -1188055347:
                        tLObject = new dmc();
                        break;
                    case 635466748:
                        tLObject = new bmc();
                        break;
                    case 794323004:
                        tLObject = new cmc();
                        break;
                    case 1674209194:
                        tLObject = new amc();
                        break;
                }
                return (zlc) TLObject.TLdeserialize("PageListItem", tLObject, inputSerializedData, i, z);
            case 3:
                return emc.a(inputSerializedData, i, z);
            case 4:
                if (-1282352120 != i) {
                    int i3 = jmc.a;
                } else {
                    jmcVar = new jmc();
                }
                return (jmc) TLObject.TLdeserialize("pageRelatedArticle", jmcVar, inputSerializedData, i, z);
            case 5:
                if (-524237339 != i) {
                    int i4 = lmc.a;
                } else {
                    lmcVar = new lmc();
                }
                return (lmc) TLObject.TLdeserialize("pageTableRow", lmcVar, inputSerializedData, i, z);
            case 6:
                if (878078826 != i) {
                    int i5 = kmc.a;
                } else {
                    kmcVar = new kmc();
                }
                return (kmc) TLObject.TLdeserialize("pageTableCell", kmcVar, inputSerializedData, i, z);
            case 7:
                return poc.a(inputSerializedData, i, z);
            case 8:
                return uoc.TLdeserialize(inputSerializedData, i, z);
            case 9:
                if (2030298073 != i) {
                    int i6 = rhc.a;
                } else {
                    rhcVar = new rhc();
                }
                return (rhc) TLObject.TLdeserialize("messageReportOption", rhcVar, inputSerializedData, i, z);
            case 10:
                return cuc.a(inputSerializedData, i, z);
            case 11:
                return rtc.a(inputSerializedData, i, z);
            case 12:
                if (1170331218 != i) {
                    int i7 = rvc.a;
                } else {
                    rvcVar = new rvc();
                }
                return (rvc) TLObject.TLdeserialize("shareThemeBackdropOption", rvcVar, inputSerializedData, i, z);
            case 13:
                if (822231244 != i) {
                    int i8 = xkb.a;
                } else {
                    xkbVar = new xkb();
                }
                return (xkb) TLObject.TLdeserialize("auctionBidLevel", xkbVar, inputSerializedData, i, z);
            case 14:
                int i9 = cxc.a;
                if (i == 178266597) {
                    dxcVar = new dxc((byte) 1);
                } else if (i == 984483112) {
                    dxcVar = new dxc((byte) 0);
                }
                return (cxc) TLObject.TLdeserialize("StarGiftAuctionRound", dxcVar, inputSerializedData, i, z);
            case 15:
                if (1411605001 != i) {
                    int i10 = cyc.a;
                } else {
                    cycVar = new cyc();
                }
                return (cyc) TLObject.TLdeserialize("starsGiveawayWinnersOption", cycVar, inputSerializedData, i, z);
            case 16:
                return qzc.a(inputSerializedData, i, z);
            case 17:
                if (-50416996 != i) {
                    int i11 = pzc.a;
                } else {
                    pzcVar = new pzc();
                    pzcVar.keyword = new ArrayList<>();
                }
                return (pzc) TLObject.TLdeserialize("stickerKeyword", pzcVar, inputSerializedData, i, z);
            case 18:
                return r9c.a(inputSerializedData, i, z);
            case 19:
                return ypc.a(inputSerializedData, i, z);
            case 20:
                if (-305282981 != i) {
                    int i12 = v1d.a;
                } else {
                    v1dVar = new v1d();
                }
                return (v1d) TLObject.TLdeserialize("topPeer", v1dVar, inputSerializedData, i, z);
            case 21:
                if (-373643672 != i) {
                    int i13 = eyb.a;
                } else {
                    eybVar = new eyb();
                }
                return (eyb) TLObject.TLdeserialize("folderPeer", eybVar, inputSerializedData, i, z);
            case 22:
                return xyb.a(inputSerializedData, i, z);
            case 23:
                int i14 = hnc.a;
                if (i == -901375139) {
                    incVar = new inc();
                } else if (i == -118740917) {
                    incVar = new jnc();
                }
                return (hnc) TLObject.TLdeserialize("PeerLocated", incVar, inputSerializedData, i, z);
            case 24:
                return avb.a(inputSerializedData, i, z);
            case 25:
                return pqc.a(inputSerializedData, i, z);
            case 26:
                return a2d.a(inputSerializedData, i, z);
            case 27:
                return iqb.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_premiumGiftOption.TLdeserialize(inputSerializedData, i, z);
            default:
                if (-1083010565 != i) {
                    int i15 = wad.a;
                } else {
                    wadVar = new wad();
                }
                return (wad) TLObject.TLdeserialize("videoMessageTrackEvent", wadVar, inputSerializedData, i, z);
        }
    }
}
