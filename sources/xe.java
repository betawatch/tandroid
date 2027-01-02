// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xe implements ave {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ave
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return eve.I.o();
            case 3:
                return ((d78) obj).W;
            case 4:
                return ((lxe) obj).f.a.a();
        }
    }

    @Override // ave
    public final ColorFilter b() {
        byte b = this.a;
        return eve.p3;
    }

    @Override // ave
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return eve.W0(str);
            case 3:
                return eve.W0(str);
            case 4:
                return ((lxe) this.b).f.a.c(str);
        }
    }

    @Override // ave
    public final b8a d() {
        switch (this.a) {
            case 4:
                axe axeVar = ((lxe) this.b).f.a;
                if (axeVar == null) {
                    break;
                } else {
                    break;
                }
        }
        return eve.X;
    }

    @Override // ave
    public final boolean e() {
        byte b = this.a;
        return yda.B0;
    }

    @Override // ave
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((bf) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((ku1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((lxe) obj).f.a.h(i);
            default:
                return ((jgf) obj).I(i);
        }
    }

    @Override // ave
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((lxe) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override // ave
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                d78 d78Var = (d78) obj;
                if (str.equals("drawableMsgIn")) {
                    return d78Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return d78Var.y;
                }
                ave aveVar = d78Var.s;
                return aveVar != null ? aveVar.getDrawable(str) : eve.R0(str);
            case 4:
                oxe oxeVar = ((lxe) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return oxeVar.W;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return oxeVar.X;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return oxeVar.Y;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return oxeVar.Z;
                }
                axe axeVar = oxeVar.a;
                return axeVar != null ? axeVar.getDrawable(str) : eve.R0(str);
            default:
                return null;
        }
    }

    @Override // ave
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((bf) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((ku1) obj).getThemedColor(i);
            case 3:
                d78 d78Var = (d78) obj;
                SparseIntArray sparseIntArray = d78Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                ave aveVar = d78Var.s;
                return aveVar != null ? aveVar.h(i) : eve.v0(null, i, false);
            case 4:
                return ((lxe) obj).f.a.h(i);
            default:
                return ((jgf) obj).I(i);
        }
    }

    @Override // ave
    public final void i(int i, int i2) {
        byte b = this.a;
    }

    @Override // ave
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((bf) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((ku1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((lxe) obj).f.a.j(i);
            default:
                return ((jgf) obj).I(i);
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
