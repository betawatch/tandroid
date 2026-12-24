// default package

import java.io.IOException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class wpb extends Exception {
    public final String a;

    public wpb(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return o40.l(new StringBuilder(), super.toString(), str != null ? o40.j("; request-id: ", str) : "");
    }

    public wpb(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
