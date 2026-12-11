// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z46 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh6 b;

    public /* synthetic */ z46(gh6 gh6Var, byte b) {
        this.a = b;
        this.b = gh6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        gh6 gh6Var = this.b;
        gh6 gh6Var2 = (gh6) obj;
        gh6 gh6Var3 = (gh6) obj2;
        switch (b) {
            case 0:
                if (gh6Var2 != gh6Var) {
                    if (gh6Var3 != gh6Var) {
                        int i = gh6Var2.k;
                        int i2 = gh6Var3.k;
                        if (i == i2) {
                            break;
                        } else if (i <= i2) {
                            if (i >= i2) {
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                if (gh6Var2 != gh6Var) {
                    if (gh6Var3 != gh6Var) {
                        List list = hdc.O;
                        int indexOf = list.indexOf(gh6Var2.f);
                        int indexOf2 = list.indexOf(gh6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = gh6Var2.k;
                            int i4 = gh6Var3.k;
                            if (i3 == i4) {
                                break;
                            } else if (i3 <= i4) {
                                if (i3 >= i4) {
                                }
                            }
                        }
                    }
                    break;
                }
                break;
        }
        return -1;
    }
}
