// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ye1 extends rk9 {
    @Override // rk9
    public final void b(MediaError mediaError) {
        zf4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // rk9
    public final void g() {
        zf4.b("onStatusUpdated");
        gp.E();
    }
}
