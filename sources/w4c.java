// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class w4c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static w4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (w4c) TLObject.TLdeserialize("InputPhoto", i != 483901197 ? i != 1001634122 ? null : new x4c((byte) 0) : new x4c((byte) 1), inputSerializedData, i, z);
    }
}
