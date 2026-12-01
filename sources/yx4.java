// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class yx4 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shc b;

    public /* synthetic */ yx4(shc shcVar, byte b) {
        this.a = b;
        this.b = shcVar;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                if (stargiftupgradeattributes == null) {
                    shcVar.a(null);
                    break;
                } else {
                    shcVar.a(stargiftupgradeattributes.attributes);
                    break;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                if (!(messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets)) {
                    shcVar.a(new ArrayList());
                    break;
                } else {
                    shcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    break;
                }
        }
    }
}
