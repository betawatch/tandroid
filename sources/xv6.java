// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xv6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new wv6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        yv6 yv6Var = (yv6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(yv6Var == null ? null : yv6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        yv6 yv6Var2 = (yv6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(yv6Var2 != null ? yv6Var2.a : null) ? new zv6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
