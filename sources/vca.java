// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vca extends jpg {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ zca j;

    public vca(zca zcaVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = zcaVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = arrayList;
        this.g = i6;
        this.h = i7;
        this.i = arrayList2;
    }

    @Override // jpg
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // jpg
    public final boolean b(int i, int i2) {
        hh7 hh7Var;
        zca zcaVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == zcaVar.s) {
                return true;
            }
            if (i == this.c && i2 == zcaVar.y) {
                return true;
            }
        }
        hh7 hh7Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            hh7Var = (i < i4 || i >= this.h) ? null : (hh7) this.i.get(i - i4);
        } else {
            hh7Var = (hh7) this.f.get(i - i3);
        }
        int i5 = zcaVar.w;
        if (i2 < i5 || i2 >= zcaVar.x) {
            int i6 = zcaVar.H;
            if (i2 >= i6 && i2 < zcaVar.I) {
                hh7Var2 = (hh7) zcaVar.f.get(i2 - i6);
            }
        } else {
            hh7Var2 = (hh7) zcaVar.e.get(i2 - i5);
        }
        return (hh7Var2 == null || hh7Var == null || hh7Var2.I0() == null || hh7Var.I0() == null || hh7Var2.I0().id != hh7Var.I0().id) ? false : true;
    }

    @Override // jpg
    public final int c() {
        return this.j.r;
    }

    @Override // jpg
    public final int d() {
        return this.a;
    }
}
