// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z11 extends FrameLayout {
    public final /* synthetic */ a21 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z11(a21 a21Var, Context context) {
        super(context);
        this.a = a21Var;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        super.addView(view);
        this.a.show();
    }

    public WindowManager.LayoutParams getLayout() {
        return this.a.b;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        a21 a21Var = this.a;
        super.removeView(view);
        try {
            a21Var.dismiss();
        } catch (Exception unused) {
        }
        h31.h(a21Var.a);
    }

    public void setTouchable(boolean z) {
        a21 a21Var = this.a;
        WindowManager.LayoutParams layoutParams = a21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        a21Var.getWindow().setAttributes(layoutParams);
    }
}
