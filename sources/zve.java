// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zve {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public ave f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public cwe n;
    public dwe o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        ave aveVar = this.f;
        if (aveVar == null) {
            WeakReference weakReference = this.e;
            aveVar = weakReference != null ? (ave) weakReference.get() : null;
        }
        return fwe.P(i, i2, b, f, aveVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, ave aveVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (aveVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = aveVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = aveVar;
        } else {
            this.e = new WeakReference(aveVar);
            this.f = null;
        }
    }
}
