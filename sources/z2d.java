// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class z2d {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static x03 b(View view, x03 x03Var) {
        ContentInfo e = x03Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? x03Var : new x03(new v03(performReceiveContent));
    }
}
