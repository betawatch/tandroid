// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class vtc extends TLObject {
    public static vtc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (vtc) TLObject.TLdeserialize("SecurePasswordKdfAlgo", i != -2042159726 ? i != -1141711456 ? i != 4883767 ? null : new ytc() : new wtc() : new xtc(), inputSerializedData, i, z);
    }
}
