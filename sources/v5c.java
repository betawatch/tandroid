// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class v5c extends TLObject {
    public int from_version;
    public String lang_code;
    public ArrayList<TLRPC.LangPackString> strings;
    public int version;

    public static v5c a(InputSerializedData inputSerializedData, int i, boolean z) {
        v5c v5cVar;
        if (-209337866 != i) {
            v5cVar = null;
        } else {
            v5cVar = new v5c();
            v5cVar.strings = new ArrayList<>();
        }
        return (v5c) TLObject.TLdeserialize("langPackDifference", v5cVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "langPackDifference";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.lang_code = inputSerializedData.readString(z);
        this.from_version = inputSerializedData.readInt32(z);
        this.version = inputSerializedData.readInt32(z);
        this.strings = Vector.deserialize(inputSerializedData, new b1c((byte) 4), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-209337866);
        outputSerializedData.writeString(this.lang_code);
        outputSerializedData.writeInt32(this.from_version);
        outputSerializedData.writeInt32(this.version);
        Vector.serialize(outputSerializedData, this.strings);
    }
}
