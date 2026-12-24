// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wm implements ym {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public bn d;
    public Rect e;
    public qm f;
    public oy3 h;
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
