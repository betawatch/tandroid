// default package

import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class we8 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public we8(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static we8 a(String str, Exception exc) {
        return new we8(str, exc, true, 1);
    }

    public static we8 b(String str, Exception exc) {
        return new we8(str, exc, true, 4);
    }

    public static we8 c(String str) {
        return new we8(str, null, true, 8);
    }

    public static we8 d(String str) {
        return new we8(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return ayb.j(sb, this.b, "}");
    }
}
