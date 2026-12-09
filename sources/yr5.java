// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yr5 {
    public static final yr5 b;
    public final float a;

    static {
        fo4 fo4Var = new fo4();
        fo4Var.a = 0.5f;
        b = new yr5(fo4Var);
    }

    public yr5(fo4 fo4Var) {
        this.a = fo4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yr5) {
            return yr5.class.equals(yr5.class) && Float.compare(this.a, ((yr5) obj).a) == 0 && m4f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{yr5.class, Float.valueOf(this.a), null});
    }
}
