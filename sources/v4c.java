// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v4c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int active_subscription_count;
    public boolean ambiguous;
    public int check_date;
    public s4c env;
    public int flags;
    public boolean fresh;
    public String ios_auth_status;
    public String ios_hint;
    public int matched_subscription_id;
    public boolean permission_prompted;
    public long seq;
    public ArrayList<u4c> slots;
    public yvc status;
    public String trigger;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputSimStatus";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        yvc yvcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.fresh = TLObject.hasFlag(readInt32, 1);
        this.ambiguous = TLObject.hasFlag(this.flags, 4);
        this.permission_prompted = TLObject.hasFlag(this.flags, 256);
        int readInt322 = inputSerializedData.readInt32(z);
        switch (readInt322) {
            case -2102227530:
                yvcVar = yvc.e;
                break;
            case 49415304:
                yvcVar = yvc.b;
                break;
            case 199010177:
                yvcVar = yvc.c;
                break;
            case 924559884:
                yvcVar = yvc.f;
                break;
            case 1386872376:
                yvcVar = yvc.a;
                break;
            case 1682022436:
                yvcVar = yvc.d;
                break;
            default:
                yvcVar = null;
                break;
        }
        if (yvcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "SimMatchStatus", readInt322, z);
        }
        this.status = yvcVar;
        this.trigger = inputSerializedData.readString(z);
        this.seq = inputSerializedData.readInt64(z);
        this.check_date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.matched_subscription_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.slots = Vector.deserialize(inputSerializedData, new ffb((byte) 22), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.active_subscription_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            int readInt323 = inputSerializedData.readInt32(z);
            this.env = (s4c) TLObject.TLdeserialize("inputSimEnvironment", 1799126836 == readInt323 ? new s4c() : null, inputSerializedData, readInt323, z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.ios_auth_status = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.ios_hint = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1093926184);
        int flag = TLObject.setFlag(this.flags, 1, this.fresh);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.ambiguous);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 256, this.permission_prompted);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.slots != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.env != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 64, this.ios_auth_status != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 128, this.ios_hint != null);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        outputSerializedData.writeInt32(this.status.constructor);
        outputSerializedData.writeString(this.trigger);
        outputSerializedData.writeInt64(this.seq);
        outputSerializedData.writeInt32(this.check_date);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.matched_subscription_id);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.slots);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.active_subscription_count);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.env.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeString(this.ios_auth_status);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeString(this.ios_hint);
        }
    }
}
