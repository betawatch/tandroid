// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class xod extends TLObject {
    public int date;
    public ywb file;

    public static xod a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (xod) TLObject.TLdeserialize("messages.SentEncryptedMessage", i != -1802240206 ? i != 1443858741 ? null : new yod((byte) 1) : new yod((byte) 0), inputSerializedData, i, z);
    }
}
