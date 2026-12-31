// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class xxc extends TLObject {
    public long amount;
    public int nanos;

    public static xxc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (xxc) TLObject.TLdeserialize("StarsAmount", i != -1145654109 ? i != 1957618656 ? null : new zxc() : new yxc(), inputSerializedData, i, z);
    }
}
