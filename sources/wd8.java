// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class wd8 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public wd8(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = i;
    }

    public static wd8 a(String str, Exception exc) {
        return new wd8(str, exc, true, 1);
    }

    public static wd8 b(String str, Exception exc) {
        return new wd8(str, exc, true, 4);
    }

    public static wd8 c(String str) {
        return new wd8(str, null, true, 8);
    }

    public static wd8 d(String str) {
        return new wd8(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return uwb.j(sb, this.b, "}");
    }
}
