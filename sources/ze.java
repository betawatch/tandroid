// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ze implements krd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ze(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // krd
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return ord.I.o();
            case 3:
                return ((yk8) obj).W;
            case 4:
                return ((fud) obj).f.a.a();
        }
    }

    @Override // krd
    public final ColorFilter b() {
        byte b = this.a;
        return ord.p3;
    }

    @Override // krd
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return ord.W0(str);
            case 3:
                return ord.W0(str);
            case 4:
                return ((fud) this.b).f.a.c(str);
        }
    }

    @Override // krd
    public final era d() {
        switch (this.a) {
            case 4:
                ktd ktdVar = ((fud) this.b).f.a;
                if (ktdVar == null) {
                    break;
                } else {
                    break;
                }
        }
        return ord.X;
    }

    @Override // krd
    public final boolean e() {
        byte b = this.a;
        return pxa.B0;
    }

    @Override // krd
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((df) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((rx1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((fud) obj).f.a.h(i);
            default:
                return ((wde) obj).I(i);
        }
    }

    @Override // krd
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((fud) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override // krd
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                yk8 yk8Var = (yk8) obj;
                if (str.equals("drawableMsgIn")) {
                    return yk8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return yk8Var.y;
                }
                krd krdVar = yk8Var.s;
                return krdVar != null ? krdVar.getDrawable(str) : ord.R0(str);
            case 4:
                jud judVar = ((fud) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return judVar.W;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return judVar.X;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return judVar.Y;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return judVar.Z;
                }
                ktd ktdVar = judVar.a;
                return ktdVar != null ? ktdVar.getDrawable(str) : ord.R0(str);
            default:
                return null;
        }
    }

    @Override // krd
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((df) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((rx1) obj).getThemedColor(i);
            case 3:
                yk8 yk8Var = (yk8) obj;
                SparseIntArray sparseIntArray = yk8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                krd krdVar = yk8Var.s;
                return krdVar != null ? krdVar.h(i) : ord.v0(null, i, false);
            case 4:
                return ((fud) obj).f.a.h(i);
            default:
                return ((wde) obj).I(i);
        }
    }

    @Override // krd
    public final void i(int i, int i2) {
        byte b = this.a;
    }

    @Override // krd
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((df) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((rx1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((fud) obj).f.a.j(i);
            default:
                return ((wde) obj).I(i);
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
