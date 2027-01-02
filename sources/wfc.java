// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wfc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public boolean anonymous;
    public int count;
    public int flags;
    public boolean my;
    public ylc peer_id;
    public boolean top;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageReactor";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.top = TLObject.hasFlag(readInt32, 1);
        this.my = TLObject.hasFlag(this.flags, 2);
        this.anonymous = TLObject.hasFlag(this.flags, 4);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1269016922);
        int flag = TLObject.setFlag(this.flags, 1, this.top);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.my);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.anonymous);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.peer_id != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer_id.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.count);
    }
}
