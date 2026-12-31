// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class zsb extends TLObject {
    public static zsb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (zsb) TLObject.TLdeserialize("ChatReactions", i != -352570692 ? i != 1385335754 ? i != 1713193015 ? null : new ctb() : new atb() : new btb(), inputSerializedData, i, z);
    }
}
