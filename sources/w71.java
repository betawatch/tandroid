// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w71 extends FrameLayout {
    public final ra9 a;

    public w71(ra9 ra9Var, Context context) {
        super(context);
        this.a = ra9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(ra9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
