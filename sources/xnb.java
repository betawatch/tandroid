// default package

import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class xnb extends Exception {
    public final String a;

    public xnb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return o40.l(new StringBuilder(), super.toString(), str != null ? o40.j("; request-id: ", str) : "");
    }

    public xnb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
