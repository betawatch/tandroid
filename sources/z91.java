// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z91 extends FrameLayout {
    public final bn9 a;

    public z91(bn9 bn9Var, Context context) {
        super(context);
        this.a = bn9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(bn9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
