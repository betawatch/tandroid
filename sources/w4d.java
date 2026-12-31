// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class w4d extends a2d {
    private int flags;
    public int msg_id;
    public bnc peer;
    public soc poll;
    public long poll_id;
    public apc results;
    public int top_msg_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateMessagePoll";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 2)) {
            this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.top_msg_id = inputSerializedData.readInt32(z);
        }
        this.poll_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.poll = soc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.results = apc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-699641301);
        int flag = TLObject.setFlag(this.flags, 1, this.poll != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.msg_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.top_msg_id);
        }
        outputSerializedData.writeInt64(this.poll_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.poll.serializeToStream(outputSerializedData);
        }
        this.results.serializeToStream(outputSerializedData);
    }
}
