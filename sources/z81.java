// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z81 extends FrameLayout {
    public final ce9 a;

    public z81(ce9 ce9Var, Context context) {
        super(context);
        this.a = ce9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(ce9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
