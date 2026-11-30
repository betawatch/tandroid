// default package

import android.net.Uri;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xu6 {
    public static final String b;
    public final Uri a;

    static {
        String str = egc.a;
        b = "0";
    }

    public xu6(yj3 yj3Var) {
        this.a = (Uri) yj3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof xu6) && this.a.equals(((xu6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
