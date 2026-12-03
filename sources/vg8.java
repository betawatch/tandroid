// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vg8 extends yja {
    public final /* synthetic */ FrameLayout Q2;
    public final /* synthetic */ boolean R2;
    public final /* synthetic */ PhotoViewer S2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg8(PhotoViewer photoViewer, Context context, bw1 bw1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, bw1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.S2 = photoViewer;
        this.Q2 = frameLayout;
        this.R2 = z;
    }

    @Override // yja, ky0
    public final void E() {
        super.E();
        if (this.R2) {
            ol.e3(new u58(this, (byte) 17), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.S2;
        photoViewer.e0.softInputMode = ds7.u4;
        try {
            ((WindowManager) photoViewer.E.getSystemService("window")).updateViewLayout(photoViewer.h0, photoViewer.e0);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // yja
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            ol.e3(new u76((Object) this, (Object) this.Q2, (Object) zl6Var, i, (byte) 20), 250L);
        }
    }
}
