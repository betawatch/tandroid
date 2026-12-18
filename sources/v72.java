// default package

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v72 implements yvc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ k82 e;

    public /* synthetic */ v72(b82 b82Var, boolean z, boolean z2, int i) {
        this.e = b82Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        k82 k82Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                d42 d42Var = ((d82) k82Var).b.d;
                if (d42Var != null) {
                    d42Var.P2 = true;
                }
                d42Var.g3.G0(7, true, this.b, this.d, 0, 0L, d42Var.v0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                hashMap.clear();
                PhotoViewer.q0();
                PhotoViewer.q0().A(PhotoViewer.q0().T, false);
                PhotoViewer.q0().y2 = true;
                break;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.q0();
                PhotoViewer.q0().S = false;
                PhotoViewer.q0().y2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b82) k82Var).c;
                d42 d42Var2 = chatAttachAlertPhotoLayout.d;
                d42Var2.x4 = true;
                d42Var2.P2 = true;
                chatAttachAlertPhotoLayout.q0(false);
                x32 x32Var = d42Var2.g3;
                boolean z = this.b;
                x32Var.G0(z ? 4 : 8, true, this.c, this.d, 0, 0L, d42Var2.v0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                d42Var2.V(true);
                PhotoViewer.q0();
                PhotoViewer.q0().A(PhotoViewer.q0().T, false);
                PhotoViewer.q0().y2 = true;
                break;
        }
    }

    public /* synthetic */ v72(d82 d82Var, boolean z, int i, boolean z2) {
        this.e = d82Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
