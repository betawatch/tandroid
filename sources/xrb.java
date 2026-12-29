// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xrb implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ xrb(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        zrb zrbVar = null;
        mvc mvcVar = null;
        ftc ftcVar = null;
        tsc tscVar = null;
        hsb hsbVar = null;
        irc ircVar = null;
        qic qicVar = null;
        ikc ikcVar = null;
        gvc gvcVar = null;
        occ occVar = null;
        iac iacVar = null;
        fac facVar = null;
        w3c w3cVar = null;
        w1c w1cVar = null;
        e0c e0cVar = null;
        uzb uzbVar = null;
        jub jubVar = null;
        switch (this.a) {
            case 0:
                if (1165423600 != i) {
                    int i2 = zrb.a;
                } else {
                    zrbVar = new zrb();
                }
                return (zrb) TLObject.TLdeserialize("attachMenuBotIconColor", zrbVar, inputSerializedData, i, z);
            case 1:
                return wrb.TLdeserialize(inputSerializedData, i, z);
            case 2:
                if (302717625 != i) {
                    int i3 = jub.a;
                } else {
                    jubVar = new jub();
                }
                return (jub) TLObject.TLdeserialize("businessWeeklyOpen", jubVar, inputSerializedData, i, z);
            case 3:
                if (1981030077 != i) {
                    int i4 = uzb.a;
                } else {
                    uzbVar = new uzb();
                }
                return (uzb) TLObject.TLdeserialize("communityPeer", uzbVar, inputSerializedData, i, z);
            case 4:
                return TLRPC.Reaction.TLdeserialize(inputSerializedData, i, z);
            case 5:
                if (414687501 != i) {
                    int i5 = e0c.a;
                } else {
                    e0cVar = new e0c();
                }
                return (e0c) TLObject.TLdeserialize("dcOption", e0cVar, inputSerializedData, i, z);
            case 6:
                int i6 = v1c.a;
                if (i == -709641735) {
                    w1c w1cVar2 = new w1c();
                    w1cVar2.emoticons = new ArrayList<>();
                    w1cVar = w1cVar2;
                } else if (i == 594408994) {
                    x1c x1cVar = new x1c();
                    x1cVar.emoticons = new ArrayList<>();
                    w1cVar = x1cVar;
                }
                return (v1c) TLObject.TLdeserialize("EmojiKeyword", w1cVar, inputSerializedData, i, z);
            case 7:
                if (-592373577 != i) {
                    int i7 = w3c.a;
                } else {
                    w3cVar = new w3c();
                }
                return (w3c) TLObject.TLdeserialize("groupCallParticipantVideoSourceGroup", w3cVar, inputSerializedData, i, z);
            case 8:
                return sbc.a(inputSerializedData, i, z);
            case 9:
                return v8c.a(inputSerializedData, i, z);
            case 10:
                return aac.a(inputSerializedData, i, z);
            case 11:
                if (619505180 != i) {
                    int i8 = fac.a;
                } else {
                    facVar = new fac();
                }
                return (fac) TLObject.TLdeserialize("inputSimBindDiagnosticSubscription", facVar, inputSerializedData, i, z);
            case 12:
                if (2062611199 != i) {
                    int i9 = iac.a;
                } else {
                    iacVar = new iac();
                }
                return (iac) TLObject.TLdeserialize("inputSimSlot", iacVar, inputSerializedData, i, z);
            case 13:
                return pcc.a(inputSerializedData, i, z);
            case 14:
                if (-1059185703 != i) {
                    int i10 = occ.a;
                } else {
                    occVar = new occ();
                }
                return (occ) TLObject.TLdeserialize("jsonObjectValue", occVar, inputSerializedData, i, z);
            case 15:
                return TL_keyboard.KeyboardButton.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return gdc.a(inputSerializedData, i, z);
            case 17:
                return jqc.a(inputSerializedData, i, z);
            case 18:
                if (-878074577 != i) {
                    int i11 = gvc.a;
                } else {
                    gvcVar = new gvc();
                }
                return (gvc) TLObject.TLdeserialize("todoItem", gvcVar, inputSerializedData, i, z);
            case 19:
                return lic.TLdeserialize(inputSerializedData, i, z);
            case 20:
                if (878078826 != i) {
                    int i12 = ikc.a;
                } else {
                    ikcVar = new ikc();
                }
                return (ikc) TLObject.TLdeserialize("pageTableCell", ikcVar, inputSerializedData, i, z);
            case 21:
                return dmc.a(inputSerializedData, i, z);
            case 22:
                if (2030298073 != i) {
                    int i13 = qic.a;
                } else {
                    qicVar = new qic();
                }
                return (qic) TLObject.TLdeserialize("messageReportOption", qicVar, inputSerializedData, i, z);
            case 23:
                return tpc.a(inputSerializedData, i, z);
            case 24:
                return ipc.a(inputSerializedData, i, z);
            case 25:
                if (1170331218 != i) {
                    int i14 = irc.a;
                } else {
                    ircVar = new irc();
                }
                return (irc) TLObject.TLdeserialize("shareThemeBackdropOption", ircVar, inputSerializedData, i, z);
            case 26:
                if (822231244 != i) {
                    int i15 = hsb.a;
                } else {
                    hsbVar = new hsb();
                }
                return (hsb) TLObject.TLdeserialize("auctionBidLevel", hsbVar, inputSerializedData, i, z);
            case 27:
                int i16 = ssc.a;
                if (i == 178266597) {
                    tscVar = new tsc((byte) 1);
                } else if (i == 984483112) {
                    tscVar = new tsc((byte) 0);
                }
                return (ssc) TLObject.TLdeserialize("StarGiftAuctionRound", tscVar, inputSerializedData, i, z);
            case 28:
                if (1411605001 != i) {
                    int i17 = ftc.a;
                } else {
                    ftcVar = new ftc();
                }
                return (ftc) TLObject.TLdeserialize("starsGiveawayWinnersOption", ftcVar, inputSerializedData, i, z);
            default:
                if (-305282981 != i) {
                    int i18 = mvc.a;
                } else {
                    mvcVar = new mvc();
                }
                return (mvc) TLObject.TLdeserialize("topPeer", mvcVar, inputSerializedData, i, z);
        }
    }
}
