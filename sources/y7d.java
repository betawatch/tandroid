// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y7d extends TLObject {
    public String active_provider;
    public String effort;
    public boolean effort_supported;
    private int flags;
    public ArrayList<u7d> keys;
    public String model;
    public String model_name;

    public static y7d a(InputSerializedData inputSerializedData, int i, boolean z) {
        y7d y7dVar;
        if (1107246551 != i) {
            y7dVar = null;
        } else {
            y7dVar = new y7d();
            y7dVar.keys = new ArrayList<>();
        }
        return (y7d) TLObject.TLdeserialize("agent.settings", y7dVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "agent.settings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.effort_supported = TLObject.hasFlag(readInt32, 16);
        this.keys = Vector.deserialize(inputSerializedData, new wxc((byte) 22), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.active_provider = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.model = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.model_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.effort = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1107246551);
        int flag = TLObject.setFlag(this.flags, 16, this.effort_supported);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.active_provider != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.model != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.model_name != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8, this.effort != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        Vector.serialize(outputSerializedData, this.keys);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.active_provider);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.model);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.model_name);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.effort);
        }
    }
}
