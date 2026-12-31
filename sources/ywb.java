// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ywb extends TLObject {
    public long access_hash;
    public int dc_id;
    public long id;
    public int key_fingerprint;
    public long size;

    public static ywb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ywb) TLObject.TLdeserialize("EncryptedFile", i != -1476358952 ? i != -1038136962 ? i != 1248893260 ? null : new bxb() : new axb() : new zwb(), inputSerializedData, i, z);
    }
}
