// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yd8 extends FrameLayout {
    public final ei9 a;

    public yd8(Context context) {
        super(context);
        ei9 ei9Var = new ei9(context);
        this.a = ei9Var;
        ei9Var.setOnClickListener(new k67(this, (byte) 10));
        int M = cm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(ei9Var, layoutParams);
        setPadding(0, cm.M(32.0f), 0, 0);
        setLayoutParams(new on9(-1, -2));
    }
}
