// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zd implements ayb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ayb
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return eyb.I.o();
            case 3:
                return ((yc8) obj).T;
            case 4:
                return ((u0c) obj).f.a.a();
        }
    }

    @Override // ayb
    public final ColorFilter b() {
        byte b = this.a;
        return eyb.p3;
    }

    @Override // ayb
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return eyb.U0(str);
            case 3:
                return eyb.U0(str);
            case 4:
                return ((u0c) this.b).f.a.c(str);
        }
    }

    @Override // ayb
    public final wha d() {
        switch (this.a) {
            case 4:
                a0c a0cVar = ((u0c) this.b).f.a;
                if (a0cVar == null) {
                    break;
                } else {
                    break;
                }
        }
        return eyb.X;
    }

    @Override // ayb
    public final boolean e() {
        byte b = this.a;
        return hoa.C0;
    }

    @Override // ayb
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
                return ((u0c) obj).f.a.i(i);
            default:
                return ((tjc) obj).I(i);
        }
    }

    @Override // ayb
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((u0c) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override // ayb
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                yc8 yc8Var = (yc8) obj;
                if (str.equals("drawableMsgIn")) {
                    return yc8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return yc8Var.y;
                }
                ayb aybVar = yc8Var.s;
                return aybVar != null ? aybVar.getDrawable(str) : eyb.P0(str);
            case 4:
                y0c y0cVar = ((u0c) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return y0cVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return y0cVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return y0cVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return y0cVar.W;
                }
                a0c a0cVar = y0cVar.a;
                return a0cVar != null ? a0cVar.getDrawable(str) : eyb.P0(str);
            default:
                return null;
        }
    }

    @Override // ayb
    public final ayb h() {
        byte b = this.a;
        return this;
    }

    @Override // ayb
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
                yc8 yc8Var = (yc8) obj;
                SparseIntArray sparseIntArray = yc8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                ayb aybVar = yc8Var.s;
                return aybVar != null ? aybVar.i(i) : eyb.v0(null, i, false);
            case 4:
                return ((u0c) obj).f.a.i(i);
            default:
                return ((tjc) obj).I(i);
        }
    }

    @Override // ayb
    public final void j(int i, int i2) {
        byte b = this.a;
    }

    @Override // ayb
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
                return ((u0c) obj).f.a.k(i);
            default:
                return ((tjc) obj).I(i);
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
