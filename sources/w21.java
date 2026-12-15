// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w21 extends FrameLayout {
    public final /* synthetic */ x21 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w21(x21 x21Var, Context context) {
        super(context);
        this.a = x21Var;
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
        x21 x21Var = this.a;
        super.removeView(view);
        try {
            x21Var.dismiss();
        } catch (Exception unused) {
        }
        e41.h(x21Var.a);
    }

    public void setTouchable(boolean z) {
        x21 x21Var = this.a;
        WindowManager.LayoutParams layoutParams = x21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        x21Var.getWindow().setAttributes(layoutParams);
    }
}
