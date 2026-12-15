// default package

import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class w68 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public w68(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static w68 a(String str, Exception exc) {
        return new w68(str, exc, true, 1);
    }

    public static w68 b(String str, Exception exc) {
        return new w68(str, exc, true, 4);
    }

    public static w68 c(String str) {
        return new w68(str, null, true, 8);
    }

    public static w68 d(String str) {
        return new w68(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return qs9.k(sb, this.b, "}");
    }
}
