// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y52 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y52(sp5 sp5Var, File file, String str, int i, Object obj, int i2) {
        this.d = sp5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        fe4 F;
        byte b2 = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                ov1 ov1Var = (ov1) obj;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                j22 j22Var = chatAttachAlertPhotoLayout.d;
                if (!j22Var.G0 || j22Var.H0) {
                    b = this.c;
                } else {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                }
                if (j22Var.I0) {
                    b = 13;
                }
                PhotoViewer.r0().o1(list, this.b, b, false, chatAttachAlertPhotoLayout.w1, j22Var.I0 ? null : ov1Var);
                PhotoViewer.r0().G1(j22Var.R0);
                if (j22Var.G0 && !j22Var.H0) {
                    PhotoViewer.r0().P = false;
                } else if (j22Var.Z1 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer.r0().Q = j22Var.a2 != null;
                }
                if (j22Var.H0) {
                    PhotoViewer.r0().V(null, null, false, j22Var.K0);
                }
                if (ChatAttachAlertPhotoLayout.i0()) {
                    PhotoViewer r02 = PhotoViewer.r0();
                    Editable text = j22Var.j0().getText();
                    r02.v7 = true;
                    r02.w7 = text;
                    r02.J1(null, text, false, false);
                    r02.E2(null);
                    break;
                }
                break;
            default:
                sp5 sp5Var = (sp5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                sp5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = vd4.F(obj)) != null)) {
                    a87 a87Var = obj instanceof a87 ? (a87) obj : null;
                    long j = F.a;
                    if (b4f.d(j >= 0 ? 1 : ae2.V(fg7.s1(i).M0(Long.valueOf(-j))) ? 4 : 2, F, a87Var, i)) {
                        gl.e(file.toString());
                    }
                }
                nr7.f(i).k(nr7.Y1, str, file);
                iq5 iq5Var = sp5Var.b;
                iq5Var.s.c(new ew2((byte) 1, this.c, file, iq5Var, str));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, ov1 ov1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = ov1Var;
    }
}
