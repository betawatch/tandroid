// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yrb extends TLObject {
    public ArrayList<zrb> colors;
    private int flags;
    public TLRPC.Document icon;
    public String name;

    public static yrb a(InputSerializedData inputSerializedData, int i, boolean z) {
        yrb yrbVar;
        if (-1297663893 != i) {
            yrbVar = null;
        } else {
            yrbVar = new yrb();
            yrbVar.colors = new ArrayList<>();
        }
        return (yrb) TLObject.TLdeserialize("attachMenuBotIcon", yrbVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "attachMenuBotIcon";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.name = inputSerializedData.readString(z);
        this.icon = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.colors = Vector.deserialize(inputSerializedData, new xrb((byte) 0), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1297663893);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.name);
        this.icon.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.colors);
        }
    }
}
