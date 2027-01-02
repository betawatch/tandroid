// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class vwb extends lwb {
    public static final int constructor = -273500649;
    public boolean conference;
    public boolean listeners_hidden;
    public boolean min;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "groupCall";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.join_muted = TLObject.hasFlag(readInt32, 2);
        this.can_change_join_muted = TLObject.hasFlag(this.flags, 4);
        this.join_date_asc = TLObject.hasFlag(this.flags, 64);
        this.schedule_start_subscribed = TLObject.hasFlag(this.flags, 256);
        this.can_start_video = TLObject.hasFlag(this.flags, 512);
        this.record_video_active = TLObject.hasFlag(this.flags, 2048);
        this.rtmp_stream = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.listeners_hidden = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        this.conference = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
        this.creator = TLObject.hasFlag(this.flags, 32768);
        this.messages_enabled = TLObject.hasFlag(this.flags, 131072);
        this.can_change_messages_enabled = TLObject.hasFlag(this.flags, 262144);
        this.min = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.participants_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.stream_dc_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.record_start_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.schedule_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.unmuted_video_count = inputSerializedData.readInt32(z);
        }
        this.unmuted_video_limit = inputSerializedData.readInt32(z);
        this.version = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.invite_link = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.send_paid_messages_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
            this.default_send_as = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 2, this.join_muted);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.can_change_join_muted);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 64, this.join_date_asc);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 256, this.schedule_start_subscribed);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 512, this.can_start_video);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 2048, this.record_video_active);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.rtmp_stream);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_13, this.listeners_hidden);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_14, this.conference);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 32768, this.creator);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 131072, this.messages_enabled);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 262144, this.can_change_messages_enabled);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, TLObject.FLAG_19, this.min);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 8, this.title != null);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, 65536, this.invite_link != null);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, TLObject.FLAG_21, this.default_send_as != null);
        this.flags = flag16;
        outputSerializedData.writeInt32(flag16);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeInt32(this.participants_count);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.stream_dc_id);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt32(this.record_start_date);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeInt32(this.schedule_date);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.unmuted_video_count);
        }
        outputSerializedData.writeInt32(this.unmuted_video_limit);
        outputSerializedData.writeInt32(this.version);
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeString(this.invite_link);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
            this.default_send_as.serializeToStream(outputSerializedData);
        }
    }
}
