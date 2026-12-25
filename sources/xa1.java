// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xa1 extends FrameLayout {
    public final un9 a;

    public xa1(un9 un9Var, Context context) {
        super(context);
        this.a = un9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(un9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
