// default package

import android.net.Uri;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yx6 {
    public static final String b;
    public final Uri a;

    static {
        String str = nkc.a;
        b = "0";
    }

    public yx6(fj4 fj4Var) {
        this.a = (Uri) fj4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof yx6) && this.a.equals(((yx6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
