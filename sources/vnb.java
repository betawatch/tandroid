// default package

import java.io.IOException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        return h50.k(new StringBuilder(), super.toString(), str != null ? h50.i("; request-id: ", str) : "");
    }

    public vnb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
