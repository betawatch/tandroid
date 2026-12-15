// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class v6d implements r6d {
    public final /* synthetic */ WallpapersListActivity a;

    public v6d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // r6d
    public final void b(File file, Bitmap bitmap, boolean z) {
        w0c w0cVar = new w0c(new a7d(file, file, ""), bitmap, false);
        w0cVar.i1(0L);
        this.a.presentFragment(w0cVar, z);
    }

    @Override // r6d
    public final void a() {
    }
}
