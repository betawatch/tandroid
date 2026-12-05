// default package

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zm6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new ym6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        an6 an6Var = (an6) hashMap.get("content-transfer-encoding");
        if ("base64".equals(an6Var == null ? null : an6Var.a)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        an6 an6Var2 = (an6) hashMap.get("content-transfer-encoding");
        return "quoted-printable".equalsIgnoreCase(an6Var2 != null ? an6Var2.a : null) ? new bn6(bufferedInputStream, (byte) 0) : bufferedInputStream;
    }
}
