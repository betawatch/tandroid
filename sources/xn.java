// default package

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xn implements zn {
    public final WeakReference a;
    public final boolean b;
    public Layout c;
    public co d;
    public Rect e;
    public rn f;
    public q24 h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;

    public xn(View view, boolean z) {
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // zn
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
