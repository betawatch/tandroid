// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class xj6 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek6 b;

    public /* synthetic */ xj6(ek6 ek6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
    }

    @Override // fw2
    public final void accept(Object obj) {
        byte b = this.a;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                ek6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                ek6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new glc((byte) 25, ek6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new yj6(ek6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new vj6(ek6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
