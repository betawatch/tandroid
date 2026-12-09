// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class xi6 implements vv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej6 b;

    public /* synthetic */ xi6(ej6 ej6Var, byte b) {
        this.a = b;
        this.b = ej6Var;
    }

    @Override // vv2
    public final void accept(Object obj) {
        byte b = this.a;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ej6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                ej6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new mjc((byte) 25, ej6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new yi6(ej6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new vi6(ej6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
