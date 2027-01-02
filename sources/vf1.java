// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf1 implements ag7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ag7
    public final void a(int i) {
        mf8 mf8Var;
        byte b = this.a;
        xk xkVar = xk.b;
        xk xkVar2 = xk.a;
        Object obj = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ((pg1) obj).f1(true);
                break;
            case 1:
                k42 k42Var = (k42) obj;
                f12 f12Var = k42Var.d;
                sk.X(f12Var.Q2, f12Var.k0(), f12Var.e0() + 1, new ur0(k42Var, i, b2));
                break;
            case 2:
                bz4 bz4Var = (bz4) obj;
                if (i == 0) {
                    xkVar = xkVar2;
                }
                bz4Var.A0(wk.j(0L, xkVar), true, false, true);
                bz4Var.q1.setText("");
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).y0(true);
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (photoViewer.H != null && (mf8Var = photoViewer.i0) != null && i > 0) {
                    d41.F(mf8Var, true).j();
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
                hsa hsaVar = (hsa) obj;
                if (i == 0) {
                    xkVar = xkVar2;
                }
                hsaVar.t = xkVar;
                hsaVar.a(true);
                break;
            default:
                n6f n6fVar = ((a6f) obj).b;
                if (i != 0) {
                    n6fVar.finishFragment();
                    break;
                } else {
                    n6fVar.a1(false);
                    break;
                }
        }
    }
}
