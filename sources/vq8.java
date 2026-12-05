// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vq8 extends by4 {
    private static final vq8 DEFAULT_INSTANCE;
    private static volatile n48 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private sv5 strings_ = g39.d;

    static {
        vq8 vq8Var = new vq8();
        DEFAULT_INSTANCE = vq8Var;
        by4.j(vq8.class, vq8Var);
    }

    public static vq8 m() {
        return DEFAULT_INSTANCE;
    }

    public static uq8 o() {
        return (uq8) ((zx4) DEFAULT_INSTANCE.c(5));
    }

    @Override // by4
    public final Object c(int i) {
        n48 n48Var;
        switch (xq8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new o99(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new vq8();
            case 4:
                return new uq8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                n48 n48Var2 = PARSER;
                if (n48Var2 != null) {
                    return n48Var2;
                }
                synchronized (vq8.class) {
                    n48Var = PARSER;
                    if (n48Var == null) {
                        n48Var = new ay4();
                        PARSER = n48Var;
                    }
                }
                return n48Var;
            default:
                b8d.b();
                return null;
        }
    }

    public final void l(Set set) {
        sv5 sv5Var = this.strings_;
        boolean z = ((t3) sv5Var).a;
        sv5 sv5Var2 = sv5Var;
        if (!z) {
            int size = sv5Var.size();
            g39 j = ((g39) sv5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            sv5Var2 = j;
        }
        Charset charset = tv5.a;
        if (sv5Var2 instanceof ArrayList) {
            ((ArrayList) sv5Var2).ensureCapacity(set.size() + sv5Var2.size());
        }
        int size2 = sv5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (sv5Var2.size() - size2) + " is null.";
                for (int size3 = sv5Var2.size() - 1; size3 >= size2; size3--) {
                    sv5Var2.remove(size3);
                }
                b8d.i(str);
                return;
            }
            sv5Var2.add(obj);
        }
    }

    public final sv5 n() {
        return this.strings_;
    }
}
