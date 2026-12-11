// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ye1 extends oh9 {
    @Override // oh9
    public final void b(MediaError mediaError) {
        lf4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // oh9
    public final void g() {
        lf4.b("onStatusUpdated");
        fp.E();
    }
}
