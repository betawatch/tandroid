// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w93 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pzb pzbVar = (pzb) obj;
                pzbVar.a = true;
                pzbVar.notifyDataSetChanged();
                break;
            case 1:
                yk6 yk6Var = (yk6) obj;
                if (yk6Var.S.isShowing()) {
                    yk6Var.g();
                    break;
                }
                break;
            case 2:
                i99 i99Var = (i99) obj;
                ProfileActivity profileActivity = i99Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                byte b2 = 0;
                i99Var.a(false);
                i99Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.y()) {
                        i99Var.c();
                        break;
                    } else {
                        cn.h3(new h99(i99Var, b2), 500L);
                        break;
                    }
                }
                break;
            default:
                ((j5d) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pzb pzbVar = (pzb) obj;
                pzbVar.a = false;
                pzbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((yk6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((j5d) obj).f();
                break;
        }
    }
}
