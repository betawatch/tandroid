// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class zg6 implements au2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;

    public /* synthetic */ zg6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override // au2
    public final void accept(Object obj) {
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                ih6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new yhf(ih6Var, z, (byte) 26));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new ch6(ih6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new ah6(ih6Var, (byte) 3));
                    break;
                }
                break;
            default:
                ih6Var.m((Location) obj);
                break;
        }
    }
}
