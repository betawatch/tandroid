// default package

import android.net.Uri;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vt6 {
    public static final String b;
    public final Uri a;

    static {
        String str = xec.a;
        b = "0";
    }

    public vt6(ui4 ui4Var) {
        this.a = (Uri) ui4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof vt6) && this.a.equals(((vt6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
