// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class wtb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public atb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public ztb n;
    public aub o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        atb atbVar = this.f;
        if (atbVar == null) {
            WeakReference weakReference = this.e;
            atbVar = weakReference != null ? (atb) weakReference.get() : null;
        }
        return cub.P(i, i2, b, f, atbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, atb atbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (atbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = atbVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = atbVar;
        } else {
            this.e = new WeakReference(atbVar);
            this.f = null;
        }
    }
}
