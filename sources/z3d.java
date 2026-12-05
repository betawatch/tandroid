// default package

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z3d implements w3d {
    public final /* synthetic */ WallpapersListActivity a;

    public z3d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // w3d
    public final void b(File file, Bitmap bitmap, boolean z) {
        cyb cybVar = new cyb(new e4d(file, file, ""), bitmap, false);
        cybVar.h1(0L);
        this.a.presentFragment(cybVar, z);
    }

    @Override // w3d
    public final void a() {
    }
}
