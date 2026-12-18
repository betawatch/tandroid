// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class vhf {
    public static boolean a(km8 km8Var, km8 km8Var2) {
        if (km8Var == null) {
            if (km8Var2 == null) {
                return true;
            }
        } else if (km8Var2 != null) {
            String str = km8Var.d;
            String str2 = km8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(km8Var.a), Objects.toString(km8Var2.a)) && Objects.equals(km8Var.c, km8Var2.c) && Boolean.valueOf(km8Var.e).equals(Boolean.valueOf(km8Var2.e)) && Boolean.valueOf(km8Var.f).equals(Boolean.valueOf(km8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(km8 km8Var) {
        if (km8Var == null) {
            return 0;
        }
        String str = km8Var.d;
        return str != null ? str.hashCode() : Objects.hash(km8Var.a, km8Var.c, Boolean.valueOf(km8Var.e), Boolean.valueOf(km8Var.f));
    }
}
