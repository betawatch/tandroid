// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w71 extends FrameLayout {
    public final l99 a;

    public w71(l99 l99Var, Context context) {
        super(context);
        this.a = l99Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(l99Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
