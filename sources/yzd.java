// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class yzd {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return gbb.u(new gbb(str, list));
        }
        wd6.i("applicationId cannot be null");
        return null;
    }
}
