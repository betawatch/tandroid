// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x81 extends FrameLayout {
    public final a89 a;

    public x81(a89 a89Var, Context context) {
        super(context);
        this.a = a89Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(a89Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
