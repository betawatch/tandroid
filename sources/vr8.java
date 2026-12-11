// default package

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vr8 extends jy4 {
    private static final vr8 DEFAULT_INSTANCE;
    private static volatile q58 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private dq6 preferences_ = dq6.b;

    static {
        vr8 vr8Var = new vr8();
        DEFAULT_INSTANCE = vr8Var;
        jy4.j(vr8.class, vr8Var);
    }

    public static tr8 n() {
        return (tr8) ((hy4) DEFAULT_INSTANCE.c(5));
    }

    public static vr8 o(FileInputStream fileInputStream) {
        vr8 vr8Var = DEFAULT_INSTANCE;
        um2 um2Var = new um2(fileInputStream);
        da4 a = da4.a();
        jy4 i = vr8Var.i();
        try {
            o49 o49Var = o49.c;
            o49Var.getClass();
            t1a a2 = o49Var.a(i.getClass());
            kg0 kg0Var = um2Var.b;
            if (kg0Var == null) {
                kg0Var = new kg0(um2Var);
            }
            a2.h(i, kg0Var, a);
            a2.c(i);
            if (jy4.f(i, true)) {
                return (vr8) i;
            }
            throw new nx5(new lhc().getMessage());
        } catch (nx5 e) {
            if (e.a) {
                throw new nx5(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof nx5) {
                throw ((nx5) e2.getCause());
            }
            throw new nx5(e2.getMessage(), e2);
        } catch (lhc e3) {
            throw new nx5(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof nx5) {
                throw ((nx5) e4.getCause());
            }
            throw e4;
        }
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
                return new ta9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", ur8.a});
            case 3:
                return new vr8();
            case 4:
                return new tr8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                q58 q58Var2 = PARSER;
                if (q58Var2 != null) {
                    return q58Var2;
                }
                synchronized (vr8.class) {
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

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final dq6 m() {
        dq6 dq6Var = this.preferences_;
        if (dq6Var.a) {
            return dq6Var;
        }
        dq6 c = dq6Var.c();
        this.preferences_ = c;
        return c;
    }
}
