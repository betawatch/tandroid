// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ypc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static iy2 b(View view, iy2 iy2Var) {
        ContentInfo e = iy2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? iy2Var : new iy2(new gy2(performReceiveContent));
    }
}
