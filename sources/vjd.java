// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vjd implements sjd {
    public final /* synthetic */ WallpapersListActivity a;

    public vjd(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // sjd
    public final void b(File file, Bitmap bitmap, boolean z) {
        hbc hbcVar = new hbc(new akd(file, file, ""), bitmap, false);
        hbcVar.p1(0L);
        this.a.presentFragment(hbcVar, z);
    }

    @Override // sjd
    public final void a() {
    }
}
