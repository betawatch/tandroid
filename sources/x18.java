// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x18 extends FrameLayout {
    public final s59 a;

    public x18(Context context) {
        super(context);
        s59 s59Var = new s59(context);
        this.a = s59Var;
        s59Var.setOnClickListener(new tt7(this, (byte) 5));
        int M = hl.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(s59Var, layoutParams);
        setPadding(0, hl.M(32.0f), 0, 0);
        setLayoutParams(new gb9(-1, -2));
    }
}
