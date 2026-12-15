// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zd implements cyb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cyb
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return gyb.I.o();
            case 3:
                return ((ad8) obj).T;
            case 4:
                return ((w0c) obj).f.a.a();
        }
    }

    @Override // cyb
    public final ColorFilter b() {
        byte b = this.a;
        return gyb.p3;
    }

    @Override // cyb
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return gyb.U0(str);
            case 3:
                return gyb.U0(str);
            case 4:
                return ((w0c) this.b).f.a.c(str);
        }
    }

    @Override // cyb
    public final yha d() {
        switch (this.a) {
            case 4:
                c0c c0cVar = ((w0c) this.b).f.a;
                if (c0cVar == null) {
                    break;
                } else {
                    break;
                }
        }
        return gyb.X;
    }

    @Override // cyb
    public final boolean e() {
        byte b = this.a;
        return joa.C0;
    }

    @Override // cyb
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
                return ((w0c) obj).f.a.i(i);
            default:
                return ((vjc) obj).I(i);
        }
    }

    @Override // cyb
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((w0c) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override // cyb
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                ad8 ad8Var = (ad8) obj;
                if (str.equals("drawableMsgIn")) {
                    return ad8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return ad8Var.y;
                }
                cyb cybVar = ad8Var.s;
                return cybVar != null ? cybVar.getDrawable(str) : gyb.P0(str);
            case 4:
                a1c a1cVar = ((w0c) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return a1cVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return a1cVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return a1cVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return a1cVar.W;
                }
                c0c c0cVar = a1cVar.a;
                return c0cVar != null ? c0cVar.getDrawable(str) : gyb.P0(str);
            default:
                return null;
        }
    }

    @Override // cyb
    public final cyb h() {
        byte b = this.a;
        return this;
    }

    @Override // cyb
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
                ad8 ad8Var = (ad8) obj;
                SparseIntArray sparseIntArray = ad8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                cyb cybVar = ad8Var.s;
                return cybVar != null ? cybVar.i(i) : gyb.v0(null, i, false);
            case 4:
                return ((w0c) obj).f.a.i(i);
            default:
                return ((vjc) obj).I(i);
        }
    }

    @Override // cyb
    public final void j(int i, int i2) {
        byte b = this.a;
    }

    @Override // cyb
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
                return ((w0c) obj).f.a.k(i);
            default:
                return ((vjc) obj).I(i);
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
