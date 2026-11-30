// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class xm5 implements trb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public xm5(trb trbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = trbVar;
        k();
    }

    @Override // trb
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return xrb.I.o();
            case 1:
                return true;
        }
    }

    @Override // trb
    public final void b(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                xrb.q(f, f2, i, i2);
                break;
            default:
                trb trbVar = (trb) this.c;
                if (trbVar != null) {
                    trbVar.b(f, f2, i, i2);
                    break;
                } else {
                    xrb.q(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // trb
    public final ColorFilter c() {
        switch (this.a) {
            case 0:
                return xrb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                trb trbVar = (trb) this.c;
                return trbVar == null ? xrb.v3 : trbVar.c();
        }
    }

    @Override // trb
    public final Paint d(String str) {
        switch (this.a) {
            case 0:
                return xrb.T0(str);
            case 1:
                return ((j63) this.c).d(str);
            default:
                trb trbVar = (trb) this.c;
                return trbVar == null ? xrb.T0(str) : trbVar.d(str);
        }
    }

    @Override // trb
    public final boolean e() {
        byte b = this.a;
        return qia.D0;
    }

    @Override // trb
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                trb trbVar = (trb) this.c;
                return trbVar == null ? xrb.w0(null, i, false) : trbVar.f(i);
        }
    }

    @Override // trb
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                trb trbVar = (trb) this.c;
                return trbVar == null ? xrb.b1() : trbVar.g();
        }
    }

    @Override // trb
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                trb trbVar = (trb) this.c;
                return trbVar == null ? xrb.P0(str) : trbVar.getDrawable(str);
        }
    }

    @Override // trb
    public final int h(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : xrb.u0(i);
            case 1:
                if (i == xrb.G8) {
                    return -14145495;
                }
                if (i != xrb.E8) {
                    if (i == xrb.h5) {
                        return -14737633;
                    }
                    if (i == xrb.j5) {
                        return -592138;
                    }
                    if (i == xrb.r5) {
                        return -8553091;
                    }
                    if (i == xrb.zf) {
                        return -16777216;
                    }
                    if (i == xrb.Cf) {
                        return -1610612736;
                    }
                    if (i == xrb.Ff || i == xrb.Jf || i == xrb.Ef) {
                        return -9539985;
                    }
                    if (i != xrb.G6) {
                        int i2 = xrb.Di;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == xrb.i6) {
                            return 536870911;
                        }
                        if (i != xrb.wi && i != xrb.vi && i != xrb.xi) {
                            if (i == xrb.yi) {
                                return 352321535;
                            }
                            if (i == xrb.Bf || i == i2) {
                                return -7895161;
                            }
                            if (i == xrb.Af) {
                                return 780633991;
                            }
                            if (i == xrb.a7) {
                                return -15921907;
                            }
                            j63 j63Var = (j63) this.c;
                            return j63Var != null ? j63Var.h(i) : xrb.w0(null, i, false);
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
                trb trbVar = (trb) this.c;
                return trbVar == null ? xrb.w0(null, i, false) : trbVar.h(i);
        }
    }

    @Override // trb
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                trb trbVar = (trb) this.c;
                if (trbVar != null) {
                    trbVar.i(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // trb
    public final int j(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return h(i);
            default:
                trb trbVar = (trb) this.c;
                return trbVar == null ? xrb.w0(null, i, false) : trbVar.j(i);
        }
    }

    public /* synthetic */ xm5() {
        this.a = (byte) 0;
    }

    public xm5(j63 j63Var) {
        this.a = (byte) 1;
        this.c = j63Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
