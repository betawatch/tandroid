// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z7c {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public z6c f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public c8c n;
    public d8c o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        z6c z6cVar = this.f;
        if (z6cVar == null) {
            WeakReference weakReference = this.e;
            z6cVar = weakReference != null ? (z6c) weakReference.get() : null;
        }
        return f8c.P(i, i2, b, f, z6cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, z6c z6cVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (z6cVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = z6cVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = z6cVar;
        } else {
            this.e = new WeakReference(z6cVar);
            this.f = null;
        }
    }
}
