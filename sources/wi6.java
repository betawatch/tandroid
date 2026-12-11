// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class wi6 implements tv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj6 b;

    public /* synthetic */ wi6(dj6 dj6Var, byte b) {
        this.a = b;
        this.b = dj6Var;
    }

    @Override // tv2
    public final void accept(Object obj) {
        byte b = this.a;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                dj6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                dj6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new cjc((byte) 25, dj6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new xi6(dj6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new ui6(dj6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
