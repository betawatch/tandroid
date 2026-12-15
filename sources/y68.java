// default package

import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class y68 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public y68(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static y68 a(String str, Exception exc) {
        return new y68(str, exc, true, 1);
    }

    public static y68 b(String str, Exception exc) {
        return new y68(str, exc, true, 4);
    }

    public static y68 c(String str) {
        return new y68(str, null, true, 8);
    }

    public static y68 d(String str) {
        return new y68(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return ss9.k(sb, this.b, "}");
    }
}
