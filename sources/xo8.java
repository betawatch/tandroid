// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xo8 extends xw4 {
    private static final xo8 DEFAULT_INSTANCE;
    private static volatile p28 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private ou5 strings_ = i19.d;

    static {
        xo8 xo8Var = new xo8();
        DEFAULT_INSTANCE = xo8Var;
        xw4.j(xo8.class, xo8Var);
    }

    public static xo8 m() {
        return DEFAULT_INSTANCE;
    }

    public static wo8 o() {
        return (wo8) ((vw4) DEFAULT_INSTANCE.c(5));
    }

    @Override // xw4
    public final Object c(int i) {
        p28 p28Var;
        switch (zo8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new n79(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new xo8();
            case 4:
                return new wo8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                p28 p28Var2 = PARSER;
                if (p28Var2 != null) {
                    return p28Var2;
                }
                synchronized (xo8.class) {
                    p28Var = PARSER;
                    if (p28Var == null) {
                        p28Var = new ww4();
                        PARSER = p28Var;
                    }
                }
                return p28Var;
            default:
                u5d.b();
                return null;
        }
    }

    public final void l(Set set) {
        ou5 ou5Var = this.strings_;
        boolean z = ((t3) ou5Var).a;
        ou5 ou5Var2 = ou5Var;
        if (!z) {
            int size = ou5Var.size();
            i19 j = ((i19) ou5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            ou5Var2 = j;
        }
        Charset charset = pu5.a;
        if (ou5Var2 instanceof ArrayList) {
            ((ArrayList) ou5Var2).ensureCapacity(set.size() + ou5Var2.size());
        }
        int size2 = ou5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (ou5Var2.size() - size2) + " is null.";
                for (int size3 = ou5Var2.size() - 1; size3 >= size2; size3--) {
                    ou5Var2.remove(size3);
                }
                u5d.j(str);
                return;
            }
            ou5Var2.add(obj);
        }
    }

    public final ou5 n() {
        return this.strings_;
    }
}
