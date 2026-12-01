// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class xx4 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;

    public /* synthetic */ xx4(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                if (stargiftupgradeattributes == null) {
                    vhcVar.a(null);
                    break;
                } else {
                    vhcVar.a(stargiftupgradeattributes.attributes);
                    break;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                if (!(messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets)) {
                    vhcVar.a(new ArrayList());
                    break;
                } else {
                    vhcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    break;
                }
        }
    }
}
