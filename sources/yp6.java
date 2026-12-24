// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class yp6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new xp6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        zp6 zp6Var = (zp6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(zp6Var == null ? null : zp6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        zp6 zp6Var2 = (zp6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(zp6Var2 != null ? zp6Var2.a : null) ? new aq6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
