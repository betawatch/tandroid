// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vl8 extends noa {
    public final /* synthetic */ FrameLayout T2;
    public final /* synthetic */ boolean U2;
    public final /* synthetic */ PhotoViewer V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl8(PhotoViewer photoViewer, Context context, yv1 yv1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, yv1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.V2 = photoViewer;
        this.T2 = frameLayout;
        this.U2 = z;
    }

    @Override // noa, dz0
    public final void C() {
        super.C();
        if (this.U2) {
            nm.i3(new zh8(this, (byte) 8), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.V2;
        photoViewer.h0.softInputMode = ex7.u4;
        try {
            ((WindowManager) photoViewer.H.getSystemService("window")).updateViewLayout(photoViewer.k0, photoViewer.h0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // noa
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            nm.i3(new ya6((Object) this, (Object) this.T2, (Object) sp6Var, i, (byte) 20), 250L);
        }
    }
}
