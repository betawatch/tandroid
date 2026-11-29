// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w81 extends FrameLayout {
    public final u99 a;

    public w81(u99 u99Var, Context context) {
        super(context);
        this.a = u99Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(u99Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
