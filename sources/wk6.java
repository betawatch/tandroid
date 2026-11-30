// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wk6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new vk6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        xk6 xk6Var = (xk6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(xk6Var == null ? null : xk6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        xk6 xk6Var2 = (xk6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(xk6Var2 != null ? xk6Var2.a : null) ? new yk6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
