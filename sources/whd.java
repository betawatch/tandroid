// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class whd extends TLObject {
    public ArrayList<qzc> users;
    public ArrayList<dsc> views;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.storyViews";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.views = Vector.deserialize(inputSerializedData, new dhd((byte) 6), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-560009955);
        Vector.serialize(outputSerializedData, this.views);
        Vector.serialize(outputSerializedData, this.users);
    }
}
