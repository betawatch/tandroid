// default package

import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class vlb extends Exception {
    public final String a;

    public vlb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return h50.k(new StringBuilder(), super.toString(), str != null ? h50.i("; request-id: ", str) : "");
    }

    public vlb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
