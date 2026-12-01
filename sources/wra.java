// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class wra extends vra {
    public Activity m0;
    public final Rect n0;
    public int o0;
    public boolean p0;

    public wra(Context context, Activity activity) {
        super(context, null);
        this.n0 = new Rect();
        setActivity(activity);
    }

    @Override // vra
    public int Q() {
        View rootView = getRootView();
        Rect rect = this.n0;
        getWindowVisibleDisplayFrame(rect);
        if (this.p0) {
            return ((rootView.getHeight() - (rect.top != 0 ? gl.m : 0)) - gl.p1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.m0.getWindow().getDecorView().getHeight() - gl.p1(rootView)) - rootView.getBottom();
        if (height <= Math.max(gl.M(10.0f), gl.m)) {
            return 0;
        }
        return height;
    }

    @Override // vra
    public void R() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.o0 = Q();
        Point point = gl.q;
        post(new a88((byte) 16, (Object) this, point.x > point.y));
    }

    @Override // vra
    public int getKeyboardHeight() {
        return this.o0;
    }

    @Override // vra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        R();
    }

    public void setActivity(Activity activity) {
        this.m0 = activity;
    }

    public void setWithoutWindow(boolean z) {
        this.p0 = z;
    }
}
