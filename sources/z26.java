// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z26 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ of6 b;

    public /* synthetic */ z26(of6 of6Var, byte b) {
        this.a = b;
        this.b = of6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        of6 of6Var = this.b;
        of6 of6Var2 = (of6) obj;
        of6 of6Var3 = (of6) obj2;
        switch (b) {
            case 0:
                if (of6Var2 != of6Var) {
                    if (of6Var3 != of6Var) {
                        int i = of6Var2.k;
                        int i2 = of6Var3.k;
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
                if (of6Var2 != of6Var) {
                    if (of6Var3 != of6Var) {
                        List list = ecf.W;
                        int indexOf = list.indexOf(of6Var2.f);
                        int indexOf2 = list.indexOf(of6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = of6Var2.k;
                            int i4 = of6Var3.k;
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
