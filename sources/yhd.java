// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yhd extends TLObject {
    public lrb filter;
    public hvb invite;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatlists.exportedChatlistInvite";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.filter = lrb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.invite = hvb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(283567014);
        this.filter.serializeToStream(outputSerializedData);
        this.invite.serializeToStream(outputSerializedData);
    }
}
