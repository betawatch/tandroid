// default package

import android.os.Bundle;
import j$.util.Objects;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yo2 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public final hja a;
    public final int b;
    public final int c;
    public final Bundle d;
    public final cv5 e;
    public final boolean f;
    public final Object g;

    static {
        String str = lbf.a;
        h = "0";
        i = "1";
        j = "2";
        k = "4";
        l = "5";
        m = "8";
        n = "9";
    }

    public yo2(hja hjaVar, int i2, int i3, Bundle bundle, boolean z, cv5 cv5Var, Object obj) {
        this.a = hjaVar;
        this.b = i2;
        this.c = i3;
        this.d = new Bundle(bundle);
        this.f = z;
        this.e = cv5Var;
        this.g = obj;
    }

    public static boolean b(int i2, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((yo2) list.get(i3)).e.b(0) == i2) {
                return true;
            }
        }
        return false;
    }

    public static yo2 c(hja hjaVar) {
        String str = hjaVar.b;
        Bundle bundle = hjaVar.c;
        if (str.startsWith("androidx.media3.session.PLAYER_COMMAND_")) {
            int parseInt = Integer.parseInt(str.substring(39));
            Object g = g(h(parseInt), bundle);
            xo2 xo2Var = new xo2();
            wyh.e("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", ((hja) xo2Var.d) == null);
            xo2Var.a = parseInt;
            xo2Var.g = k(h(parseInt), g);
            return xo2Var.a();
        }
        int parseInt2 = Integer.parseInt(str.substring(40));
        Object g2 = g(parseInt2 == 40010 ? 5 : 0, bundle);
        xo2 xo2Var2 = new xo2();
        hja hjaVar2 = new hja(parseInt2);
        wyh.e("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", xo2Var2.a == -1);
        xo2Var2.d = hjaVar2;
        xo2Var2.g = k(hjaVar2.a == 40010 ? 5 : 0, g2);
        return xo2Var2.a();
    }

    public static gj9 f(List list) {
        int b;
        if (list.isEmpty()) {
            yr4 yr4Var = fv5.b;
            return gj9.e;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < list.size(); i4++) {
            yo2 yo2Var = (yo2) list.get(i4);
            boolean z = yo2Var.f;
            cv5 cv5Var = yo2Var.e;
            if (z && yo2Var.a()) {
                int i5 = 0;
                while (true) {
                    if (i5 < cv5Var.b && (b = cv5Var.b(i5)) != 6) {
                        if (i2 == -1 && b == 2) {
                            i2 = i4;
                            break;
                        }
                        if (i3 == -1 && b == 3) {
                            i3 = i4;
                            break;
                        }
                        i5++;
                    }
                }
            }
        }
        dv5 p = fv5.p();
        if (i2 != -1) {
            p.c(((yo2) list.get(i2)).d(2));
        }
        if (i3 != -1) {
            p.c(((yo2) list.get(i3)).d(3));
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            yo2 yo2Var2 = (yo2) list.get(i6);
            if (yo2Var2.f && yo2Var2.a() && i6 != i2 && i6 != i3 && yo2Var2.e.a(6)) {
                p.c(yo2Var2.d(6));
            }
        }
        return p.g();
    }

    public static Object g(int i2, Bundle bundle) {
        if (!bundle.containsKey("androidx.media3.session.CUSTOM_COMMAND_PARAMETER")) {
            return null;
        }
        switch (i2) {
            case 1:
                return Long.valueOf(bundle.getLong("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case 2:
                return Integer.valueOf(bundle.getInt("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case 3:
                return Boolean.valueOf(bundle.getBoolean("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case 4:
                return Float.valueOf(bundle.getFloat("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case 5:
                Bundle bundle2 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle2.getClass();
                return ad9.a(bundle2);
            case 6:
                Bundle bundle3 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle3.getClass();
                return u07.a(10, bundle3);
            case 7:
                Bundle bundle4 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle4.getClass();
                return c17.b(10, bundle4);
            case 8:
                Bundle bundle5 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle5.getClass();
                return j0f.b(bundle5);
            default:
                return null;
        }
    }

    public static int h(int i2) {
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 5) {
            return 1;
        }
        if (i2 == 10) {
            return 2;
        }
        if (i2 == 19) {
            return 7;
        }
        if (i2 == 24) {
            return 4;
        }
        if (i2 == 29) {
            return 8;
        }
        if (i2 == 31) {
            return 6;
        }
        switch (i2) {
            case 13:
                return 4;
            case 14:
                return 3;
            case 15:
                return 2;
            default:
                return 0;
        }
    }

    public static boolean i(String str) {
        return str.startsWith("androidx.media3.session.PLAYER_COMMAND_") || str.startsWith("androidx.media3.session.SESSION_COMMAND_");
    }

    public static Object k(int i2, Object obj) {
        if (obj == null) {
            return null;
        }
        switch (i2) {
            case 1:
                if (obj instanceof Integer) {
                    obj = Long.valueOf(((Integer) obj).longValue());
                }
                wyh.e("Parameter has incorrect type.", obj instanceof Long);
                break;
            case 2:
                wyh.e("Parameter has incorrect type.", obj instanceof Integer);
                break;
            case 3:
                wyh.e("Parameter has incorrect type.", obj instanceof Boolean);
                break;
            case 4:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                wyh.e("Parameter has incorrect type.", obj instanceof Float);
                break;
            case 5:
                wyh.e("Parameter has incorrect type.", obj instanceof ad9);
                break;
            case 6:
                wyh.e("Parameter has incorrect type.", obj instanceof u07);
                break;
            case 7:
                wyh.e("Parameter has incorrect type.", obj instanceof c17);
                break;
            case 8:
                wyh.e("Parameter has incorrect type.", obj instanceof j0f);
                break;
        }
        return null;
    }

    public final boolean a() {
        Object obj = this.g;
        hja hjaVar = this.a;
        if (hjaVar != null) {
            int i2 = hjaVar.a;
            if (i2 != 0) {
                return i2 == 40010 && obj != null;
            }
            return true;
        }
        int i3 = this.b;
        if (i3 != 19) {
            if (i3 != 24) {
                if (i3 != 29 && i3 != 31) {
                    switch (i3) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 11:
                        case 12:
                        case 14:
                            break;
                        case 5:
                        case 10:
                        case 13:
                        case 15:
                            break;
                        default:
                            return false;
                    }
                }
            }
            return true;
        }
        return obj != null;
    }

    public final yo2 d(int i2) {
        String str;
        Bundle bundle = this.d;
        hja hjaVar = this.a;
        if (hjaVar != null && hjaVar.a == 0) {
            cv5 cv5Var = new cv5(new int[]{i2}, 1);
            if (this.e.equals(cv5Var)) {
                return this;
            }
            return new yo2(this.a, this.b, this.c, new Bundle(bundle), this.f, cv5Var, this.g);
        }
        Bundle bundle2 = Bundle.EMPTY;
        if (this.g != null) {
            bundle2 = new Bundle();
            l("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", 10, bundle2);
        }
        if (hjaVar != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + hjaVar.a;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + this.b;
        }
        return new yo2(new hja(str, bundle2), -1, this.c, bundle, this.f, new cv5(new int[]{i2}, 1), null);
    }

    public final void e(hq8 hq8Var) {
        if (this.f) {
            Object obj = this.g;
            int i2 = this.b;
            if (i2 == 19) {
                if (obj != null) {
                    hq8Var.j0((c17) obj);
                    return;
                }
                return;
            }
            if (i2 == 24) {
                if (obj != null) {
                    hq8Var.R(((Float) obj).floatValue());
                    return;
                } else if (hq8Var.D() == 0.0f) {
                    hq8Var.a0();
                    return;
                } else {
                    hq8Var.C0();
                    return;
                }
            }
            if (i2 == 29) {
                if (obj != null) {
                    hq8Var.M((j0f) obj);
                    return;
                }
                return;
            }
            if (i2 == 31) {
                if (obj != null) {
                    hq8Var.q0((u07) obj);
                    return;
                }
                return;
            }
            switch (i2) {
                case 1:
                    if (obj == null) {
                        hq8Var.V(!hq8Var.s());
                        break;
                    } else {
                        hq8Var.V(((Boolean) obj).booleanValue());
                        break;
                    }
                case 2:
                    hq8Var.a();
                    break;
                case 3:
                    hq8Var.stop();
                    break;
                case 4:
                    hq8Var.E();
                    break;
                case 5:
                    if (obj != null) {
                        hq8Var.d(((Long) obj).longValue());
                        break;
                    }
                    break;
                case 6:
                    hq8Var.C();
                    break;
                case 7:
                    hq8Var.S();
                    break;
                case 8:
                    hq8Var.d0();
                    break;
                case 9:
                    hq8Var.J0();
                    break;
                case 10:
                    if (obj != null) {
                        hq8Var.W(((Integer) obj).intValue());
                        break;
                    }
                    break;
                case 11:
                    hq8Var.L0();
                    break;
                case 12:
                    hq8Var.K0();
                    break;
                case 13:
                    if (obj != null) {
                        hq8Var.e(((Float) obj).floatValue());
                        break;
                    }
                    break;
                case 14:
                    if (obj == null) {
                        hq8Var.v(!hq8Var.F0());
                        break;
                    } else {
                        hq8Var.v(((Boolean) obj).booleanValue());
                        break;
                    }
                case 15:
                    if (obj != null) {
                        hq8Var.n0(((Integer) obj).intValue());
                        break;
                    }
                    break;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yo2)) {
            return false;
        }
        yo2 yo2Var = (yo2) obj;
        return Objects.equals(this.a, yo2Var.a) && this.b == yo2Var.b && this.c == yo2Var.c && this.f == yo2Var.f && this.e.equals(yo2Var.e) && Objects.equals(this.g, yo2Var.g);
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), 0, Integer.valueOf(this.c), "", Boolean.valueOf(this.f), null, this.e, this.g);
    }

    public final Bundle j(int i2) {
        Bundle bundle = new Bundle();
        hja hjaVar = this.a;
        if (hjaVar != null) {
            bundle.putBundle(h, hjaVar.a());
        }
        int i3 = this.b;
        if (i3 != -1) {
            bundle.putInt(i, i3);
        }
        int i4 = this.c;
        if (i4 != 0) {
            bundle.putInt(j, i4);
        }
        Bundle bundle2 = this.d;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(k, bundle2);
        }
        boolean z = this.f;
        if (!z) {
            bundle.putBoolean(l, z);
        }
        cv5 cv5Var = this.e;
        if (cv5Var.b != 1 || cv5Var.b(0) != 6) {
            bundle.putIntArray(m, Arrays.copyOfRange(cv5Var.a, 0, cv5Var.b));
        }
        if (this.g != null) {
            l(n, i2, bundle);
        }
        return bundle;
    }

    public final void l(String str, int i2, Bundle bundle) {
        hja hjaVar = this.a;
        int h2 = hjaVar != null ? hjaVar.a == 40010 ? 5 : 0 : h(this.b);
        Object obj = this.g;
        switch (h2) {
            case 1:
                bundle.putLong(str, ((Long) obj).longValue());
                break;
            case 2:
                bundle.putInt(str, ((Integer) obj).intValue());
                break;
            case 3:
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
                break;
            case 4:
                bundle.putFloat(str, ((Float) obj).floatValue());
                break;
            case 5:
                bundle.putBundle(str, ((ad9) obj).c());
                break;
            case 6:
                bundle.putBundle(str, ((u07) obj).b(i2, false));
                break;
            case 7:
                bundle.putBundle(str, ((c17) obj).c(i2));
                break;
            case 8:
                bundle.putBundle(str, ((j0f) obj).c());
                break;
        }
    }
}
