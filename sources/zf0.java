// default package

import android.window.BackEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zf0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public zf0(BackEvent backEvent) {
        yp ypVar = yp.a;
        float d = ypVar.d(backEvent);
        float e = ypVar.e(backEvent);
        float b = ypVar.b(backEvent);
        int c = ypVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
