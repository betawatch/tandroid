// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z48 extends FrameLayout {
    public final x89 a;

    public z48(Context context) {
        super(context);
        x89 x89Var = new x89(context);
        this.a = x89Var;
        x89Var.setOnClickListener(new is7(this, (byte) 6));
        int M = pl.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(x89Var, layoutParams);
        setPadding(0, pl.M(32.0f), 0, 0);
        setLayoutParams(new ge9(-1, -2));
    }
}
