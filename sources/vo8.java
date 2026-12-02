// default package

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class vo8 extends xw4 {
    private static final vo8 DEFAULT_INSTANCE;
    private static volatile p28 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private mn6 preferences_ = mn6.b;

    static {
        vo8 vo8Var = new vo8();
        DEFAULT_INSTANCE = vo8Var;
        xw4.j(vo8.class, vo8Var);
    }

    public static to8 n() {
        return (to8) ((vw4) DEFAULT_INSTANCE.c(5));
    }

    public static vo8 o(FileInputStream fileInputStream) {
        vo8 vo8Var = DEFAULT_INSTANCE;
        xl2 xl2Var = new xl2(fileInputStream);
        b94 a = b94.a();
        xw4 i = vo8Var.i();
        try {
            h19 h19Var = h19.c;
            h19Var.getClass();
            zy9 a2 = h19Var.a(i.getClass());
            mf0 mf0Var = xl2Var.b;
            if (mf0Var == null) {
                mf0Var = new mf0(xl2Var);
            }
            a2.h(i, mf0Var, a);
            a2.c(i);
            if (xw4.f(i, true)) {
                return (vo8) i;
            }
            throw new bv5(new kec().getMessage());
        } catch (bv5 e) {
            if (e.a) {
                throw new bv5(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof bv5) {
                throw ((bv5) e2.getCause());
            }
            throw new bv5(e2.getMessage(), e2);
        } catch (kec e3) {
            throw new bv5(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof bv5) {
                throw ((bv5) e4.getCause());
            }
            throw e4;
        }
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
                return new n79(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", uo8.a});
            case 3:
                return new vo8();
            case 4:
                return new to8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                p28 p28Var2 = PARSER;
                if (p28Var2 != null) {
                    return p28Var2;
                }
                synchronized (vo8.class) {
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

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final mn6 m() {
        mn6 mn6Var = this.preferences_;
        if (mn6Var.a) {
            return mn6Var;
        }
        mn6 c = mn6Var.c();
        this.preferences_ = c;
        return c;
    }
}
