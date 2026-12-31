// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zcc extends gac {
    public ArrayList<suc> types;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionSecureValuesSent";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.types = Vector.deserializeEnum(inputSerializedData, new nkb((byte) 25), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-648257196);
        Vector.serializeEnum(outputSerializedData, this.types);
    }
}
