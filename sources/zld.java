// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zld extends TLObject {
    public TLRPC.TL_textWithEntities diff_text;
    private int flags;
    public TLRPC.TL_textWithEntities result_text;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.composedMessageWithAI";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.result_text = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.diff_text = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1864913414);
        int flag = TLObject.setFlag(this.flags, 1, this.diff_text != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.result_text.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.diff_text.serializeToStream(outputSerializedData);
        }
    }
}
