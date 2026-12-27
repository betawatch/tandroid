// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ws8 implements zje {
    public final /* synthetic */ PhotoViewer a;

    public ws8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // zje
    public final void a(long j, long j2, cx4 cx4Var, MediaFormat mediaFormat) {
        rle rleVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (rleVar = photoViewer.J2) == null) {
            return;
        }
        an.h3(new wi8(this, rleVar, (byte) 13));
    }
}
