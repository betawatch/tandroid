// default package

import android.net.Uri;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xy6 {
    public static final String b;
    public final Uri a;

    static {
        String str = pmc.a;
        b = "0";
    }

    public xy6(yl4 yl4Var) {
        this.a = (Uri) yl4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof xy6) && this.a.equals(((xy6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
