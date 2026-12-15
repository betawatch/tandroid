// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y56 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi6 b;

    public /* synthetic */ y56(fi6 fi6Var, byte b) {
        this.a = b;
        this.b = fi6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        fi6 fi6Var = this.b;
        fi6 fi6Var2 = (fi6) obj;
        fi6 fi6Var3 = (fi6) obj2;
        switch (b) {
            case 0:
                if (fi6Var2 != fi6Var) {
                    if (fi6Var3 != fi6Var) {
                        int i = fi6Var2.k;
                        int i2 = fi6Var3.k;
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
                if (fi6Var2 != fi6Var) {
                    if (fi6Var3 != fi6Var) {
                        List list = jfc.O;
                        int indexOf = list.indexOf(fi6Var2.f);
                        int indexOf2 = list.indexOf(fi6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = fi6Var2.k;
                            int i4 = fi6Var3.k;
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
