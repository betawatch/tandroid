// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zoh {
    public static final wkf b = wkf.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public zoh(Context context, x1b x1bVar) {
        context.getPackageName();
        sr2.a(context);
        synchronized (wph.class) {
            byte b2 = 0;
            if (wph.b == null) {
                wph.b = new wph(b2);
            }
        }
        this.a = "common";
        xv6.G();
        xv6.K(new ku7(this, (byte) 8));
        xv6.G();
        Objects.requireNonNull(x1bVar);
        xv6.K(new b9h(x1bVar, (byte) 3));
        wkf wkfVar = b;
        if (wkfVar.containsKey("common")) {
            lz3.d(context, (String) wkfVar.get("common"), false);
        }
    }
}
