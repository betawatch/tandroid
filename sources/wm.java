// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wm implements ym {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public bn d;
    public Rect e;
    public qm f;
    public my3 h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;

    public wm(View view, boolean z) {
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // ym
    public final void invalidate() {
        View view = (View) this.a.get();
        if (view == null) {
            return;
        }
        if (!this.b || view.getParent() == null) {
            view.invalidate();
        } else {
            ((View) view.getParent()).invalidate();
        }
    }
}
