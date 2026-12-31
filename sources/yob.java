// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yob extends tnb {
    private int flags;
    public kxb invite;
    public boolean via_chatlist;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEventActionParticipantJoinByInvite";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.via_chatlist = TLObject.hasFlag(readInt32, 1);
        this.invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-23084712);
        int flag = TLObject.setFlag(this.flags, 1, this.via_chatlist);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.invite.serializeToStream(outputSerializedData);
    }
}
