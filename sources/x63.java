// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x63 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xmb xmbVar = (xmb) obj;
                xmbVar.a = true;
                xmbVar.notifyDataSetChanged();
                break;
            case 1:
                gc6 gc6Var = (gc6) obj;
                if (gc6Var.P.isShowing()) {
                    gc6Var.g();
                    break;
                }
                break;
            case 2:
                xy8 xy8Var = (xy8) obj;
                ProfileActivity profileActivity = xy8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                xy8Var.a(false);
                xy8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        xy8Var.c();
                        break;
                    } else {
                        ul.f3(new dk8(xy8Var, (byte) 19), 500L);
                        break;
                    }
                }
                break;
            default:
                ((cqc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xmb xmbVar = (xmb) obj;
                xmbVar.a = false;
                xmbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((gc6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((cqc) obj).f();
                break;
        }
    }
}
