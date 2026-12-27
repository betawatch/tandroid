// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum w8c implements TLEnum {
    a(1386872376),
    b(49415304),
    c(199010177),
    d(1682022436),
    e(-2102227530),
    f(924559884);

    private final int constructor;

    w8c(int i) {
        this.constructor = i;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
