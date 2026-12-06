// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class w36 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cg6 b;

    public /* synthetic */ w36(cg6 cg6Var, byte b) {
        this.a = b;
        this.b = cg6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        cg6 cg6Var = this.b;
        cg6 cg6Var2 = (cg6) obj;
        cg6 cg6Var3 = (cg6) obj2;
        switch (b) {
            case 0:
                if (cg6Var2 != cg6Var) {
                    if (cg6Var3 != cg6Var) {
                        int i = cg6Var2.k;
                        int i2 = cg6Var3.k;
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
                if (cg6Var2 != cg6Var) {
                    if (cg6Var3 != cg6Var) {
                        List list = tcc.O;
                        int indexOf = list.indexOf(cg6Var2.f);
                        int indexOf2 = list.indexOf(cg6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = cg6Var2.k;
                            int i4 = cg6Var3.k;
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
