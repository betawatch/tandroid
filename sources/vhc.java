// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class vhc extends TLObject {
    public static vhc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (vhc) TLObject.TLdeserialize("PasswordKdfAlgo", i != -732254058 ? i != 982592842 ? null : new whc() : new xhc(), inputSerializedData, i, z);
    }
}
