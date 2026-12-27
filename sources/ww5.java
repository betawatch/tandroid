// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class ww5 implements krd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public ww5(krd krdVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = krdVar;
        k();
    }

    @Override // krd
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return ord.I.o();
            case 1:
                return true;
        }
    }

    @Override // krd
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return ord.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                krd krdVar = (krd) this.c;
                return krdVar == null ? ord.p3 : krdVar.b();
        }
    }

    @Override // krd
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return ord.W0(str);
            case 1:
                return ((ua3) this.c).c(str);
            default:
                krd krdVar = (krd) this.c;
                return krdVar == null ? ord.W0(str) : krdVar.c(str);
        }
    }

    @Override // krd
    public era d() {
        switch (this.a) {
            case 0:
                return ord.X;
            case 1:
                return ((ua3) this.c).d();
            default:
                return ord.M0((krd) this.c);
        }
    }

    @Override // krd
    public final boolean e() {
        byte b = this.a;
        return pxa.B0;
    }

    @Override // krd
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                krd krdVar = (krd) this.c;
                return krdVar == null ? ord.v0(null, i, false) : krdVar.f(i);
        }
    }

    @Override // krd
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                krd krdVar = (krd) this.c;
                return krdVar == null ? ord.X.e() : krdVar.g();
        }
    }

    @Override // krd
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                krd krdVar = (krd) this.c;
                return krdVar == null ? ord.R0(str) : krdVar.getDrawable(str);
        }
    }

    @Override // krd
    public final int h(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : ord.t0(i);
            case 1:
                if (i == ord.A8) {
                    return -14145495;
                }
                if (i != ord.y8) {
                    if (i == ord.b5) {
                        return -14737633;
                    }
                    if (i == ord.d5) {
                        return -592138;
                    }
                    if (i == ord.l5) {
                        return -8553091;
                    }
                    if (i == ord.tf) {
                        return -16777216;
                    }
                    if (i == ord.wf) {
                        return -1610612736;
                    }
                    if (i == ord.zf || i == ord.Df || i == ord.yf) {
                        return -9539985;
                    }
                    if (i != ord.A6) {
                        int i2 = ord.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == ord.c6) {
                            return 536870911;
                        }
                        if (i != ord.oi && i != ord.ni && i != ord.pi) {
                            if (i == ord.qi) {
                                return 352321535;
                            }
                            if (i == ord.vf || i == i2) {
                                return -7895161;
                            }
                            if (i == ord.uf) {
                                return 780633991;
                            }
                            if (i == ord.U6) {
                                return -15921907;
                            }
                            ua3 ua3Var = (ua3) this.c;
                            return ua3Var != null ? ua3Var.h(i) : ord.v0(null, i, false);
                        }
                    }
                }
                return -1;
            default:
                SparseIntArray sparseIntArray2 = (SparseIntArray) this.b;
                int indexOfKey2 = sparseIntArray2.indexOfKey(i);
                if (indexOfKey2 >= 0) {
                    return sparseIntArray2.valueAt(indexOfKey2);
                }
                krd krdVar = (krd) this.c;
                return krdVar == null ? ord.v0(null, i, false) : krdVar.h(i);
        }
    }

    @Override // krd
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                krd krdVar = (krd) this.c;
                if (krdVar != null) {
                    krdVar.i(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // krd
    public final int j(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return h(i);
            default:
                krd krdVar = (krd) this.c;
                return krdVar == null ? ord.v0(null, i, false) : krdVar.j(i);
        }
    }

    public /* synthetic */ ww5() {
        this.a = (byte) 0;
    }

    public ww5(ua3 ua3Var) {
        this.a = (byte) 1;
        this.c = ua3Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
