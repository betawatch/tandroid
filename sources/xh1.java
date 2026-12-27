// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh1 implements fs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xh1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fs7
    public final void a(int i) {
        us8 us8Var;
        byte b = this.a;
        il ilVar = il.b;
        il ilVar2 = il.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ti1) obj).f1(true);
                break;
            case 1:
                z72 z72Var = (z72) obj;
                s42 s42Var = z72Var.d;
                dl.X(s42Var.Q2, s42Var.k0(), s42Var.f0() + 1, new dt0(z72Var, i, (byte) 1));
                break;
            case 2:
                n75 n75Var = (n75) obj;
                if (i == 0) {
                    ilVar = ilVar2;
                }
                n75Var.A0(hl.j(0L, ilVar), true, false, true);
                n75Var.q1.setText("");
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).y0(true);
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.H != null && (us8Var = photoViewer.i0) != null && i > 0) {
                    w51.F(us8Var, true).j();
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i != 1) {
                    profileActivity.getNotificationCenter().k(82, Long.valueOf(profileActivity.h1));
                    break;
                } else {
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.M1 = (byte) 0;
                    profileActivity.finishFragment();
                    break;
                }
            case 6:
                mcb mcbVar = (mcb) obj;
                if (i == 0) {
                    ilVar = ilVar2;
                }
                mcbVar.t = ilVar;
                mcbVar.a(true);
                break;
            default:
                h2e h2eVar = ((o1e) obj).a;
                if (i != 0) {
                    h2eVar.finishFragment();
                    break;
                } else {
                    h2eVar.a1(false);
                    break;
                }
        }
    }
}
