// default package

import android.os.Handler;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v59 implements ng6 {
    public static final v59 r = new v59();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final pg6 f = new pg6(this);
    public final aq8 h = new aq8(this, 24);
    public final zp8 n = new zp8(this, 5);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(dg6.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // ng6
    public final pg6 m() {
        return this.f;
    }
}
