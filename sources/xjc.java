// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class xjc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static kw2 b(View view, kw2 kw2Var) {
        ContentInfo e = kw2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? kw2Var : new kw2(new iw2(performReceiveContent));
    }
}
