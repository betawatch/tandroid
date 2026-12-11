// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vm implements xm {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public an d;
    public Rect e;
    public pm f;
    public wx3 h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;

    public vm(View view, boolean z) {
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // xm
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
