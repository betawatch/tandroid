// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ylc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int count;
    public TLRPC.MessagesFilter filter;
    private int flags;
    public boolean inexact;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.searchCounter";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.inexact = TLObject.hasFlag(readInt32, 2);
        this.filter = TLRPC.MessagesFilter.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-398136321);
        int flag = TLObject.setFlag(this.flags, 2, this.inexact);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
    }
}
