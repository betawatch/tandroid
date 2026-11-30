// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class yxd {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return z9b.u(new z9b(str, list));
        }
        kr5.i("applicationId cannot be null");
        return null;
    }
}
