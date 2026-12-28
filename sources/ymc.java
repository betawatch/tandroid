// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ymc extends TLObject {
    public static ymc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ymc) TLObject.TLdeserialize("SecurePlainData", i != 569137759 ? i != 2103482845 ? null : new anc() : new zmc(), inputSerializedData, i, z);
    }
}
