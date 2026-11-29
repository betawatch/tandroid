// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class xye {
    public static boolean a(k98 k98Var, k98 k98Var2) {
        if (k98Var == null) {
            if (k98Var2 == null) {
                return true;
            }
        } else if (k98Var2 != null) {
            String str = k98Var.d;
            String str2 = k98Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(k98Var.a), Objects.toString(k98Var2.a)) && Objects.equals(k98Var.c, k98Var2.c) && Boolean.valueOf(k98Var.e).equals(Boolean.valueOf(k98Var2.e)) && Boolean.valueOf(k98Var.f).equals(Boolean.valueOf(k98Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(k98 k98Var) {
        if (k98Var == null) {
            return 0;
        }
        String str = k98Var.d;
        return str != null ? str.hashCode() : Objects.hash(k98Var.a, k98Var.c, Boolean.valueOf(k98Var.e), Boolean.valueOf(k98Var.f));
    }
}
