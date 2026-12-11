// default package

import java.io.IOException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class zlb extends Exception {
    public final String a;

    public zlb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return j10.k(new StringBuilder(), super.toString(), str != null ? j10.i("; request-id: ", str) : "");
    }

    public zlb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
