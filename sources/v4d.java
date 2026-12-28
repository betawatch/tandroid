// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class v4d extends u4d {
    public boolean display_close_button;
    public ArrayList<i2d> external_exceptions;
    private int flags;
    public long hash;
    public ArrayList<i2d> inapp_exceptions;
    public boolean open_external_browser;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.webBrowserSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.open_external_browser = TLObject.hasFlag(readInt32, 1);
        this.display_close_button = TLObject.hasFlag(this.flags, 2);
        byte b = 20;
        this.external_exceptions = Vector.deserialize(inputSerializedData, new vsc(b), z);
        this.inapp_exceptions = Vector.deserialize(inputSerializedData, new vsc(b), z);
        this.hash = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2045480115);
        int flag = TLObject.setFlag(this.flags, 1, this.open_external_browser);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.display_close_button);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serialize(outputSerializedData, this.external_exceptions);
        Vector.serialize(outputSerializedData, this.inapp_exceptions);
        outputSerializedData.writeInt64(this.hash);
    }
}
