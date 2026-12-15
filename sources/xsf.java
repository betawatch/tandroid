// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xsf {
    public static final ood b = ood.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public xsf(Context context, vsa vsaVar) {
        context.getPackageName();
        tp2.a(context);
        synchronized (utf.class) {
            byte b2 = 0;
            if (utf.b == null) {
                utf.b = new utf(b2);
            }
        }
        this.a = "common";
        xi9.O();
        xi9.T(new in7(this, (byte) 8));
        xi9.O();
        Objects.requireNonNull(vsaVar);
        xi9.T(new ycf(vsaVar, (byte) 3));
        ood oodVar = b;
        if (oodVar.containsKey("common")) {
            vv3.d(context, (String) oodVar.get("common"), false);
        }
    }
}
