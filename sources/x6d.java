// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x6d implements t6d {
    public final /* synthetic */ WallpapersListActivity a;

    public x6d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // t6d
    public final void b(File file, Bitmap bitmap, boolean z) {
        y0c y0cVar = new y0c(new c7d(file, file, ""), bitmap, false);
        y0cVar.i1(0L);
        this.a.presentFragment(y0cVar, z);
    }

    @Override // t6d
    public final void a() {
    }
}
