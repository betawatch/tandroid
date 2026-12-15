// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v56 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci6 b;

    public /* synthetic */ v56(ci6 ci6Var, byte b) {
        this.a = b;
        this.b = ci6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ci6 ci6Var = this.b;
        ci6 ci6Var2 = (ci6) obj;
        ci6 ci6Var3 = (ci6) obj2;
        switch (b) {
            case 0:
                if (ci6Var2 != ci6Var) {
                    if (ci6Var3 != ci6Var) {
                        int i = ci6Var2.k;
                        int i2 = ci6Var3.k;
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
                if (ci6Var2 != ci6Var) {
                    if (ci6Var3 != ci6Var) {
                        List list = afc.O;
                        int indexOf = list.indexOf(ci6Var2.f);
                        int indexOf2 = list.indexOf(ci6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ci6Var2.k;
                            int i4 = ci6Var3.k;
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
