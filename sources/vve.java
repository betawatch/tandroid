// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vve {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public wue f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public yve n;
    public zve o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        wue wueVar = this.f;
        if (wueVar == null) {
            WeakReference weakReference = this.e;
            wueVar = weakReference != null ? (wue) weakReference.get() : null;
        }
        return bwe.P(i, i2, b, f, wueVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, wue wueVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (wueVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = wueVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = wueVar;
        } else {
            this.e = new WeakReference(wueVar);
            this.f = null;
        }
    }
}
