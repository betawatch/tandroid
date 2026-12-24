// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
