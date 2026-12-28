// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class v7e extends TLMethod {
    public h4c call;
    public int flags;
    public boolean muted;
    public p5c participant;
    public boolean presentation_paused;
    public boolean raise_hand;
    public boolean video_paused;
    public boolean video_stopped;
    public int volume;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.editGroupCallParticipant";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1524155713);
        outputSerializedData.writeInt32(this.flags);
        this.call.serializeToStream(outputSerializedData);
        this.participant.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeBool(this.muted);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.volume);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeBool(this.raise_hand);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeBool(this.video_stopped);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeBool(this.video_paused);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeBool(this.presentation_paused);
        }
    }
}
