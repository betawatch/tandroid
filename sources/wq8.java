// default package

import android.os.Handler;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wq8 implements k46 {
    public static final wq8 r = new wq8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final m46 f = new m46(this);
    public final om8 h = new om8(this, 5);
    public final ui4 n = new ui4((Object) this, (byte) 23);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(a46.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // k46
    public final m46 m() {
        return this.f;
    }
}
