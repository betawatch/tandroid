// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zvc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String additional_info;
    public String button_text;
    public boolean can_report;
    public amc color;
    public ArrayList<wcc> entities;
    private int flags;
    public int max_display_duration;
    public fec media;
    public String message;
    public int min_display_duration;
    public TLRPC.Photo photo;
    public byte[] random_id;
    public boolean recommended;
    public String sponsor_info;
    public String title;
    public String url;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "sponsoredMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.recommended = TLObject.hasFlag(readInt32, 32);
        this.can_report = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.random_id = inputSerializedData.readByteArray(z);
        this.url = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.media = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.color = amc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.button_text = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.sponsor_info = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.additional_info = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.min_display_duration = inputSerializedData.readInt32(z);
            this.max_display_duration = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2109703795);
        int flag = TLObject.setFlag(this.flags, 32, this.recommended);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, TLObject.FLAG_12, this.can_report);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 64, this.photo != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_14, this.media != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_13, this.color != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 128, this.sponsor_info != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 256, this.additional_info != null);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        outputSerializedData.writeByteArray(this.random_id);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.color.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.button_text);
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeString(this.sponsor_info);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeString(this.additional_info);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeInt32(this.min_display_duration);
            outputSerializedData.writeInt32(this.max_display_duration);
        }
    }
}
