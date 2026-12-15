// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vj6 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck6 b;

    public /* synthetic */ vj6(ck6 ck6Var, byte b) {
        this.a = b;
        this.b = ck6Var;
    }

    @Override // fw2
    public final void accept(Object obj) {
        byte b = this.a;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                ck6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                ck6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new elc((byte) 25, ck6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new wj6(ck6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new tj6(ck6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
