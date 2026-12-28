// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class vfd extends TLObject {
    public static vfd a(InputSerializedData inputSerializedData, int i, boolean z) {
        vfd vfdVar;
        if (i != -2097560905) {
            vfdVar = i != 1024677616 ? null : new xfd();
        } else {
            wfd wfdVar = new wfd();
            wfdVar.messages = new ArrayList<>();
            vfdVar = wfdVar;
        }
        return (vfd) TLObject.TLdeserialize("payments.StarGiftOnchainSalePayload", vfdVar, inputSerializedData, i, z);
    }
}
