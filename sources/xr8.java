// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xr8 extends jy4 {
    private static final xr8 DEFAULT_INSTANCE;
    private static volatile q58 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private zw5 strings_ = p49.d;

    static {
        xr8 xr8Var = new xr8();
        DEFAULT_INSTANCE = xr8Var;
        jy4.j(xr8.class, xr8Var);
    }

    public static xr8 m() {
        return DEFAULT_INSTANCE;
    }

    public static wr8 o() {
        return (wr8) ((hy4) DEFAULT_INSTANCE.c(5));
    }

    @Override // jy4
    public final Object c(int i) {
        q58 q58Var;
        switch (zr8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new ta9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new xr8();
            case 4:
                return new wr8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                q58 q58Var2 = PARSER;
                if (q58Var2 != null) {
                    return q58Var2;
                }
                synchronized (xr8.class) {
                    q58Var = PARSER;
                    if (q58Var == null) {
                        q58Var = new iy4();
                        PARSER = q58Var;
                    }
                }
                return q58Var;
            default:
                t8d.b();
                return null;
        }
    }

    public final void l(Set set) {
        zw5 zw5Var = this.strings_;
        boolean z = ((t3) zw5Var).a;
        zw5 zw5Var2 = zw5Var;
        if (!z) {
            int size = zw5Var.size();
            p49 j = ((p49) zw5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            zw5Var2 = j;
        }
        Charset charset = ax5.a;
        if (zw5Var2 instanceof ArrayList) {
            ((ArrayList) zw5Var2).ensureCapacity(set.size() + zw5Var2.size());
        }
        int size2 = zw5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (zw5Var2.size() - size2) + " is null.";
                for (int size3 = zw5Var2.size() - 1; size3 >= size2; size3--) {
                    zw5Var2.remove(size3);
                }
                t8d.i(str);
                return;
            }
            zw5Var2.add(obj);
        }
    }

    public final zw5 n() {
        return this.strings_;
    }
}
