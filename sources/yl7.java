// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class yl7 extends FrameLayout {
    public final FrameLayout a;

    public yl7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, f2i.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
