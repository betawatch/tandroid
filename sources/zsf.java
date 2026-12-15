// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zsf {
    public static final qod b = qod.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public zsf(Context context, wsa wsaVar) {
        context.getPackageName();
        tp2.a(context);
        synchronized (wtf.class) {
            byte b2 = 0;
            if (wtf.b == null) {
                wtf.b = new wtf(b2);
            }
        }
        this.a = "common";
        yi9.O();
        yi9.T(new jn7(this, (byte) 8));
        yi9.O();
        Objects.requireNonNull(wsaVar);
        yi9.T(new adf(wsaVar, (byte) 3));
        qod qodVar = b;
        if (qodVar.containsKey("common")) {
            wv3.d(context, (String) qodVar.get("common"), false);
        }
    }
}
