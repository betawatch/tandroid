// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wr8 implements kie {
    public final /* synthetic */ PhotoViewer a;

    public wr8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // kie
    public final void a(long j, long j2, bx4 bx4Var, MediaFormat mediaFormat) {
        cke ckeVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (ckeVar = photoViewer.J2) == null) {
            return;
        }
        an.h3(new qk8(this, ckeVar, (byte) 10));
    }
}
