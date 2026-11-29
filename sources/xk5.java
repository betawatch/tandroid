// default package

import java.nio.charset.Charset;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum xk5 {
    c(Charset.forName("ISO-8859-1"), 1),
    d(Charset.forName("UTF-16"), 2),
    e(Charset.forName("UTF-16BE"), 2),
    f(Charset.forName("UTF-8"), 1);

    public final Charset a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    xk5(Charset charset, int i) {
        this.a = charset;
        this.b = i;
    }
}
