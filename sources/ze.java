// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ze implements bqd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ze(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bqd
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return fqd.I.o();
            case 3:
                return ((xj8) obj).W;
            case 4:
                return ((wsd) obj).f.a.a();
        }
    }

    @Override // bqd
    public final ColorFilter b() {
        byte b = this.a;
        return fqd.p3;
    }

    @Override // bqd
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return fqd.W0(str);
            case 3:
                return fqd.W0(str);
            case 4:
                return ((wsd) this.b).f.a.c(str);
        }
    }

    @Override // bqd
    public final fqa d() {
        switch (this.a) {
            case 4:
                bsd bsdVar = ((wsd) this.b).f.a;
                if (bsdVar == null) {
                    break;
                } else {
                    break;
                }
        }
        return fqd.X;
    }

    @Override // bqd
    public final boolean e() {
        byte b = this.a;
        return pwa.B0;
    }

    @Override // bqd
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((df) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((qx1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((wsd) obj).f.a.h(i);
            default:
                return ((kce) obj).I(i);
        }
    }

    @Override // bqd
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((wsd) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override // bqd
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                xj8 xj8Var = (xj8) obj;
                if (str.equals("drawableMsgIn")) {
                    return xj8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return xj8Var.y;
                }
                bqd bqdVar = xj8Var.s;
                return bqdVar != null ? bqdVar.getDrawable(str) : fqd.R0(str);
            case 4:
                atd atdVar = ((wsd) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return atdVar.W;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return atdVar.X;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return atdVar.Y;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return atdVar.Z;
                }
                bsd bsdVar = atdVar.a;
                return bsdVar != null ? bsdVar.getDrawable(str) : fqd.R0(str);
            default:
                return null;
        }
    }

    @Override // bqd
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((df) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((qx1) obj).getThemedColor(i);
            case 3:
                xj8 xj8Var = (xj8) obj;
                SparseIntArray sparseIntArray = xj8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                bqd bqdVar = xj8Var.s;
                return bqdVar != null ? bqdVar.h(i) : fqd.v0(null, i, false);
            case 4:
                return ((wsd) obj).f.a.h(i);
            default:
                return ((kce) obj).I(i);
        }
    }

    @Override // bqd
    public final void i(int i, int i2) {
        byte b = this.a;
    }

    @Override // bqd
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((df) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((qx1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((wsd) obj).f.a.j(i);
            default:
                return ((kce) obj).I(i);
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
