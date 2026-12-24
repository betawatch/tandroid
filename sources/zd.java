// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zd implements k0c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // k0c
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return p0c.I.o();
            case 3:
                return ((oe8) obj).T;
            case 4:
                return ((g3c) obj).f.a.a();
        }
    }

    @Override // k0c
    public final ColorFilter b() {
        byte b = this.a;
        return p0c.p3;
    }

    @Override // k0c
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return p0c.V0(str);
            case 3:
                return p0c.V0(str);
            case 4:
                return ((g3c) this.b).f.a.c(str);
        }
    }

    @Override // k0c
    public final uja d() {
        switch (this.a) {
            case 4:
                l2c l2cVar = ((g3c) this.b).f.a;
                if (l2cVar == null) {
                    break;
                } else {
                    break;
                }
        }
        return p0c.X;
    }

    @Override // k0c
    public final boolean e() {
        byte b = this.a;
        return hqa.B0;
    }

    @Override // k0c
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((g3c) obj).f.a.h(i);
            default:
                return ((jmc) obj).I(i);
        }
    }

    @Override // k0c
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((g3c) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override // k0c
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                oe8 oe8Var = (oe8) obj;
                if (str.equals("drawableMsgIn")) {
                    return oe8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return oe8Var.y;
                }
                k0c k0cVar = oe8Var.s;
                return k0cVar != null ? k0cVar.getDrawable(str) : p0c.Q0(str);
            case 4:
                k3c k3cVar = ((g3c) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return k3cVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return k3cVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return k3cVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return k3cVar.W;
                }
                l2c l2cVar = k3cVar.a;
                return l2cVar != null ? l2cVar.getDrawable(str) : p0c.Q0(str);
            default:
                return null;
        }
    }

    @Override // k0c
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zv1) obj).getThemedColor(i);
            case 3:
                oe8 oe8Var = (oe8) obj;
                SparseIntArray sparseIntArray = oe8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                k0c k0cVar = oe8Var.s;
                return k0cVar != null ? k0cVar.h(i) : p0c.v0(null, i, false);
            case 4:
                return ((g3c) obj).f.a.h(i);
            default:
                return ((jmc) obj).I(i);
        }
    }

    @Override // k0c
    public final void i(int i, int i2) {
        byte b = this.a;
    }

    @Override // k0c
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((g3c) obj).f.a.j(i);
            default:
                return ((jmc) obj).I(i);
        }
    }

    private final void k(int i, int i2) {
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
}
