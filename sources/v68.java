// default package

import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class v68 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public v68(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static v68 a(String str, Exception exc) {
        return new v68(str, exc, true, 1);
    }

    public static v68 b(String str, Exception exc) {
        return new v68(str, exc, true, 4);
    }

    public static v68 c(String str) {
        return new v68(str, null, true, 8);
    }

    public static v68 d(String str) {
        return new v68(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return ps9.k(sb, this.b, "}");
    }
}
