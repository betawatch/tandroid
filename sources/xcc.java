// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xcc extends wcc {
    public g6c user_id;

    @Override // org.telegram.tgnet.json.TLJsonParser.Deserializable
    public final void deserializeFromJson(TLJsonParser tLJsonParser) {
        throw new UnsupportedOperationException("inputMessageEntityMentionName has no JSON");
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMessageEntityMentionName";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.offset = inputSerializedData.readInt32(z);
        this.length = inputSerializedData.readInt32(z);
        this.user_id = g6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.json.TLJsonBuilder.Serializable
    public final void serializeToJson(TLJsonBuilder tLJsonBuilder) {
        throw new UnsupportedOperationException("inputMessageEntityMentionName has no JSON");
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(546203849);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.length);
        this.user_id.serializeToStream(outputSerializedData);
    }
}
