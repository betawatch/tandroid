// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yyb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public yxb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public bzb n;
    public czb o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        yxb yxbVar = this.f;
        if (yxbVar == null) {
            WeakReference weakReference = this.e;
            yxbVar = weakReference != null ? (yxb) weakReference.get() : null;
        }
        return ezb.P(i, i2, b, f, yxbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, yxb yxbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (yxbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = yxbVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = yxbVar;
        } else {
            this.e = new WeakReference(yxbVar);
            this.f = null;
        }
    }
}
