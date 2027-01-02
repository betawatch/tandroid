// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yic extends vic {
    @Override // vic, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.caption_text = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
