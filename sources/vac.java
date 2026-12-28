// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class vac extends TLObject {
    public int flags;
    public double h;
    public double radius;
    public double rotation;
    public double w;
    public double x;
    public double y;

    public static vac a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (vac) TLObject.TLdeserialize("MediaAreaCoordinates", i != -808853502 ? i != 64088654 ? null : new xac() : new wac(), inputSerializedData, i, z);
    }
}
