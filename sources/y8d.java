// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y8d extends l8d {
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "auth.sentCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject t8dVar;
        this.flags = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        g8d g8dVar = null;
        switch (readInt32) {
            case -2113903484:
                t8dVar = new t8d();
                break;
            case -1542017919:
                t8dVar = new x8d();
                break;
            case -1521934870:
                t8dVar = new u8d();
                break;
            case -1425815847:
                t8dVar = new r8d();
                break;
            case -1284008785:
                t8dVar = new w8d();
                break;
            case -1073693790:
                t8dVar = new v8d();
                break;
            case -648651719:
                t8dVar = new s8d();
                break;
            case -196020837:
                t8dVar = new p8d();
                break;
            case 10475318:
                t8dVar = new q8d();
                break;
            case 1035688326:
                t8dVar = new n8d();
                break;
            case 1398007207:
                t8dVar = new o8d();
                break;
            default:
                t8dVar = null;
                break;
        }
        this.type = (m8d) TLObject.TLdeserialize("auth.SentCodeType", t8dVar, inputSerializedData, readInt32, z);
        this.phone_code_hash = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt322 = inputSerializedData.readInt32(z);
            switch (readInt322) {
                case -702884114:
                    g8dVar = g8d.d;
                    break;
                case 116234636:
                    g8dVar = g8d.c;
                    break;
                case 577556219:
                    g8dVar = g8d.b;
                    break;
                case 1923290508:
                    g8dVar = g8d.e;
                    break;
                case 1948046307:
                    g8dVar = g8d.a;
                    break;
            }
            if (g8dVar == null) {
                TLParseException.doThrowOrLog(inputSerializedData, "auth.CodeType", readInt322, z);
            }
            this.next_type = g8dVar;
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.timeout = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1577067778);
        outputSerializedData.writeInt32(this.flags);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.phone_code_hash);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.next_type.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.timeout);
        }
    }
}
