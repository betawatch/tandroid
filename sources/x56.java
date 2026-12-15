// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x56 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei6 b;

    public /* synthetic */ x56(ei6 ei6Var, byte b) {
        this.a = b;
        this.b = ei6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ei6 ei6Var = this.b;
        ei6 ei6Var2 = (ei6) obj;
        ei6 ei6Var3 = (ei6) obj2;
        switch (b) {
            case 0:
                if (ei6Var2 != ei6Var) {
                    if (ei6Var3 != ei6Var) {
                        int i = ei6Var2.k;
                        int i2 = ei6Var3.k;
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
                if (ei6Var2 != ei6Var) {
                    if (ei6Var3 != ei6Var) {
                        List list = hfc.O;
                        int indexOf = list.indexOf(ei6Var2.f);
                        int indexOf2 = list.indexOf(ei6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ei6Var2.k;
                            int i4 = ei6Var3.k;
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
