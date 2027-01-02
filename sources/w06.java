// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w06 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd6 b;

    public /* synthetic */ w06(jd6 jd6Var, byte b) {
        this.a = b;
        this.b = jd6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        jd6 jd6Var = this.b;
        jd6 jd6Var2 = (jd6) obj;
        jd6 jd6Var3 = (jd6) obj2;
        switch (b) {
            case 0:
                if (jd6Var2 != jd6Var) {
                    if (jd6Var3 != jd6Var) {
                        int i = jd6Var2.k;
                        int i2 = jd6Var3.k;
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
                if (jd6Var2 != jd6Var) {
                    if (jd6Var3 != jd6Var) {
                        List list = fcf.W;
                        int indexOf = list.indexOf(jd6Var2.f);
                        int indexOf2 = list.indexOf(jd6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = jd6Var2.k;
                            int i4 = jd6Var3.k;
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
