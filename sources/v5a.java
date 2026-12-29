// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v5a extends klh {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ z5a j;

    public v5a(z5a z5aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = z5aVar;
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

    @Override // klh
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // klh
    public final boolean b(int i, int i2) {
        dc7 dc7Var;
        z5a z5aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == z5aVar.s) {
                return true;
            }
            if (i == this.c && i2 == z5aVar.y) {
                return true;
            }
        }
        dc7 dc7Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            dc7Var = (i < i4 || i >= this.h) ? null : (dc7) this.i.get(i - i4);
        } else {
            dc7Var = (dc7) this.f.get(i - i3);
        }
        int i5 = z5aVar.w;
        if (i2 < i5 || i2 >= z5aVar.x) {
            int i6 = z5aVar.H;
            if (i2 >= i6 && i2 < z5aVar.I) {
                dc7Var2 = (dc7) z5aVar.f.get(i2 - i6);
            }
        } else {
            dc7Var2 = (dc7) z5aVar.e.get(i2 - i5);
        }
        return (dc7Var2 == null || dc7Var == null || dc7Var2.I0() == null || dc7Var.I0() == null || dc7Var2.I0().id != dc7Var.I0().id) ? false : true;
    }

    @Override // klh
    public final int c() {
        return this.j.r;
    }

    @Override // klh
    public final int d() {
        return this.a;
    }
}
