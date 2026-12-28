// default package

import android.net.Uri;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zy6 {
    public static final String b;
    public final Uri a;

    static {
        String str = t7f.a;
        b = "0";
    }

    public zy6(yd3 yd3Var) {
        this.a = (Uri) yd3Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof zy6) && this.a.equals(((zy6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
