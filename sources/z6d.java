// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z6d implements v6d {
    public final /* synthetic */ WallpapersListActivity a;

    public z6d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // v6d
    public final void b(File file, Bitmap bitmap, boolean z) {
        a1c a1cVar = new a1c(new e7d(file, file, ""), bitmap, false);
        a1cVar.i1(0L);
        this.a.presentFragment(a1cVar, z);
    }

    @Override // v6d
    public final void a() {
    }
}
