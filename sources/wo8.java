// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wo8 extends yw4 {
    private static final wo8 DEFAULT_INSTANCE;
    private static volatile o28 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private pu5 strings_ = h19.d;

    static {
        wo8 wo8Var = new wo8();
        DEFAULT_INSTANCE = wo8Var;
        yw4.j(wo8.class, wo8Var);
    }

    public static wo8 m() {
        return DEFAULT_INSTANCE;
    }

    public static vo8 o() {
        return (vo8) ((ww4) DEFAULT_INSTANCE.c(5));
    }

    @Override // yw4
    public final Object c(int i) {
        o28 o28Var;
        switch (yo8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new l79(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new wo8();
            case 4:
                return new vo8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                o28 o28Var2 = PARSER;
                if (o28Var2 != null) {
                    return o28Var2;
                }
                synchronized (wo8.class) {
                    o28Var = PARSER;
                    if (o28Var == null) {
                        o28Var = new xw4();
                        PARSER = o28Var;
                    }
                }
                return o28Var;
            default:
                s5d.b();
                return null;
        }
    }

    public final void l(Set set) {
        pu5 pu5Var = this.strings_;
        boolean z = ((t3) pu5Var).a;
        pu5 pu5Var2 = pu5Var;
        if (!z) {
            int size = pu5Var.size();
            h19 j = ((h19) pu5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            pu5Var2 = j;
        }
        Charset charset = qu5.a;
        if (pu5Var2 instanceof ArrayList) {
            ((ArrayList) pu5Var2).ensureCapacity(set.size() + pu5Var2.size());
        }
        int size2 = pu5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (pu5Var2.size() - size2) + " is null.";
                for (int size3 = pu5Var2.size() - 1; size3 >= size2; size3--) {
                    pu5Var2.remove(size3);
                }
                s5d.j(str);
                return;
            }
            pu5Var2.add(obj);
        }
    }

    public final pu5 n() {
        return this.strings_;
    }
}
