// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ze1 extends xh9 {
    @Override // xh9
    public final void b(MediaError mediaError) {
        mf4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // xh9
    public final void g() {
        mf4.b("onStatusUpdated");
        fp.E();
    }
}
