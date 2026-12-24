// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class za1 extends FrameLayout {
    public final uo9 a;

    public za1(uo9 uo9Var, Context context) {
        super(context);
        this.a = uo9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(uo9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
