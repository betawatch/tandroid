// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xm7 extends FrameLayout {
    public final FrameLayout a;

    public xm7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, dve.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
