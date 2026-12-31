// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ync extends TLObject {
    public TLRPC.TL_textWithEntities description;
    public String suggestion;
    public TLRPC.TL_textWithEntities title;
    public String url;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pendingSuggestion";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.suggestion = inputSerializedData.readString(z);
        this.title = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.description = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.url = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-404214254);
        outputSerializedData.writeString(this.suggestion);
        this.title.serializeToStream(outputSerializedData);
        this.description.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.url);
    }
}
