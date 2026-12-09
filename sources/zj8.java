// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zj8 implements lnc {
    public final /* synthetic */ PhotoViewer a;

    public zj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // lnc
    public final void b(long j, long j2, ur4 ur4Var, MediaFormat mediaFormat) {
        doc docVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (docVar = photoViewer.G2) == null) {
            return;
        }
        bm.f3(new y38(this, docVar, (byte) 27));
    }
}
