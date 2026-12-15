// default package

import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class vnb extends Exception {
    public final String a;

    public vnb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return o40.l(new StringBuilder(), super.toString(), str != null ? o40.j("; request-id: ", str) : "");
    }

    public vnb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
