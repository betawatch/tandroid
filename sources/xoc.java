// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class xoc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static yx2 b(View view, yx2 yx2Var) {
        ContentInfo e = yx2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? yx2Var : new yx2(new wx2(performReceiveContent));
    }
}
