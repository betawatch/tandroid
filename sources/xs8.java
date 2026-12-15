// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xs8 extends xy4 {
    private static final xs8 DEFAULT_INSTANCE;
    private static volatile r68 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private vx5 strings_ = r59.d;

    static {
        xs8 xs8Var = new xs8();
        DEFAULT_INSTANCE = xs8Var;
        xy4.j(xs8.class, xs8Var);
    }

    public static xs8 m() {
        return DEFAULT_INSTANCE;
    }

    public static ws8 o() {
        return (ws8) ((vy4) DEFAULT_INSTANCE.c(5));
    }

    @Override // xy4
    public final Object c(int i) {
        r68 r68Var;
        switch (zs8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new ub9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new xs8();
            case 4:
                return new ws8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                r68 r68Var2 = PARSER;
                if (r68Var2 != null) {
                    return r68Var2;
                }
                synchronized (xs8.class) {
                    r68Var = PARSER;
                    if (r68Var == null) {
                        r68Var = new wy4();
                        PARSER = r68Var;
                    }
                }
                return r68Var;
            default:
                oad.b();
                return null;
        }
    }

    public final void l(Set set) {
        vx5 vx5Var = this.strings_;
        boolean z = ((t3) vx5Var).a;
        vx5 vx5Var2 = vx5Var;
        if (!z) {
            int size = vx5Var.size();
            r59 j = ((r59) vx5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            vx5Var2 = j;
        }
        Charset charset = wx5.a;
        if (vx5Var2 instanceof ArrayList) {
            ((ArrayList) vx5Var2).ensureCapacity(set.size() + vx5Var2.size());
        }
        int size2 = vx5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (vx5Var2.size() - size2) + " is null.";
                for (int size3 = vx5Var2.size() - 1; size3 >= size2; size3--) {
                    vx5Var2.remove(size3);
                }
                oad.f(str);
                return;
            }
            vx5Var2.add(obj);
        }
    }

    public final vx5 n() {
        return this.strings_;
    }
}
