// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ve implements ule {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ve(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ule
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return yle.I.o();
            case 3:
                return ((ne8) obj).W;
            case 4:
                return ((loe) obj).f.a.a();
        }
    }

    @Override // ule
    public final ColorFilter b() {
        byte b = this.a;
        return yle.p3;
    }

    @Override // ule
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return yle.W0(str);
            case 3:
                return yle.W0(str);
            case 4:
                return ((loe) this.b).f.a.c(str);
        }
    }

    @Override // ule
    public final via d() {
        switch (this.a) {
            case 4:
                vne vneVar = ((loe) this.b).f.a;
                if (vneVar == null) {
                    break;
                } else {
                    break;
                }
        }
        return yle.X;
    }

    @Override // ule
    public final boolean e() {
        byte b = this.a;
        return apa.B0;
    }

    @Override // ule
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ze) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((yv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((loe) obj).f.a.h(i);
            default:
                return ((f8f) obj).I(i);
        }
    }

    @Override // ule
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((loe) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override // ule
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                ne8 ne8Var = (ne8) obj;
                if (str.equals("drawableMsgIn")) {
                    return ne8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return ne8Var.y;
                }
                ule uleVar = ne8Var.s;
                return uleVar != null ? uleVar.getDrawable(str) : yle.R0(str);
            case 4:
                ooe ooeVar = ((loe) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return ooeVar.W;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return ooeVar.X;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return ooeVar.Y;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return ooeVar.Z;
                }
                vne vneVar = ooeVar.a;
                return vneVar != null ? vneVar.getDrawable(str) : yle.R0(str);
            default:
                return null;
        }
    }

    @Override // ule
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ze) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((yv1) obj).getThemedColor(i);
            case 3:
                ne8 ne8Var = (ne8) obj;
                SparseIntArray sparseIntArray = ne8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                ule uleVar = ne8Var.s;
                return uleVar != null ? uleVar.h(i) : yle.v0(null, i, false);
            case 4:
                return ((loe) obj).f.a.h(i);
            default:
                return ((f8f) obj).I(i);
        }
    }

    @Override // ule
    public final void i(int i, int i2) {
        byte b = this.a;
    }

    @Override // ule
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ze) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((yv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((loe) obj).f.a.j(i);
            default:
                return ((f8f) obj).I(i);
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
