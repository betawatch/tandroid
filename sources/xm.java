// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xm implements zm {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public cn d;
    public Rect e;
    public rm f;
    public i14 h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;

    public xm(View view, boolean z) {
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // zm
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
