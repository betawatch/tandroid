// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vn implements xn {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public ao d;
    public Rect e;
    public pn f;
    public k24 h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;

    public vn(View view, boolean z) {
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // xn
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
