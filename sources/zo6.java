// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zo6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public zo6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != zo6.class) {
            return false;
        }
        zo6 zo6Var = (zo6) obj;
        return TextUtils.equals(this.a, zo6Var.a) && this.b == zo6Var.b && this.c == zo6Var.c;
    }

    public final int hashCode() {
        return ((ls2.j(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
