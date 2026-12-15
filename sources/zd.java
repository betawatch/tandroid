// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zd implements rxb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rxb
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return vxb.I.o();
            case 3:
                return ((uc8) obj).T;
            case 4:
                return ((l0c) obj).f.a.a();
        }
    }

    @Override // rxb
    public final ColorFilter b() {
        byte b = this.a;
        return vxb.p3;
    }

    @Override // rxb
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return vxb.U0(str);
            case 3:
                return vxb.U0(str);
            case 4:
                return ((l0c) this.b).f.a.c(str);
        }
    }

    @Override // rxb
    public final sha d() {
        switch (this.a) {
            case 4:
                rzb rzbVar = ((l0c) this.b).f.a;
                if (rzbVar == null) {
                    break;
                } else {
                    break;
                }
        }
        return vxb.X;
    }

    @Override // rxb
    public final boolean e() {
        byte b = this.a;
        return doa.C0;
    }

    @Override // rxb
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((gw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((l0c) obj).f.a.i(i);
            default:
                return ((kjc) obj).I(i);
        }
    }

    @Override // rxb
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((l0c) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override // rxb
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                uc8 uc8Var = (uc8) obj;
                if (str.equals("drawableMsgIn")) {
                    return uc8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return uc8Var.y;
                }
                rxb rxbVar = uc8Var.s;
                return rxbVar != null ? rxbVar.getDrawable(str) : vxb.P0(str);
            case 4:
                p0c p0cVar = ((l0c) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return p0cVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return p0cVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return p0cVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return p0cVar.W;
                }
                rzb rzbVar = p0cVar.a;
                return rzbVar != null ? rzbVar.getDrawable(str) : vxb.P0(str);
            default:
                return null;
        }
    }

    @Override // rxb
    public final rxb h() {
        byte b = this.a;
        return this;
    }

    @Override // rxb
    public final int i(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((gw1) obj).getThemedColor(i);
            case 3:
                uc8 uc8Var = (uc8) obj;
                SparseIntArray sparseIntArray = uc8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                rxb rxbVar = uc8Var.s;
                return rxbVar != null ? rxbVar.i(i) : vxb.v0(null, i, false);
            case 4:
                return ((l0c) obj).f.a.i(i);
            default:
                return ((kjc) obj).I(i);
        }
    }

    @Override // rxb
    public final void j(int i, int i2) {
        byte b = this.a;
    }

    @Override // rxb
    public final int k(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((gw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((l0c) obj).f.a.k(i);
            default:
                return ((kjc) obj).I(i);
        }
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }

    private final void o(int i, int i2) {
    }

    private final void p(int i, int i2) {
    }

    private final void q(int i, int i2) {
    }
}
