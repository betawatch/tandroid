// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y2a extends mre {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ c3a j;

    public y2a(c3a c3aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = c3aVar;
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

    @Override // mre
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // mre
    public final boolean b(int i, int i2) {
        k97 k97Var;
        c3a c3aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == c3aVar.s) {
                return true;
            }
            if (i == this.c && i2 == c3aVar.y) {
                return true;
            }
        }
        k97 k97Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            k97Var = (i < i4 || i >= this.h) ? null : (k97) this.i.get(i - i4);
        } else {
            k97Var = (k97) this.f.get(i - i3);
        }
        int i5 = c3aVar.w;
        if (i2 < i5 || i2 >= c3aVar.x) {
            int i6 = c3aVar.E;
            if (i2 >= i6 && i2 < c3aVar.F) {
                k97Var2 = (k97) c3aVar.f.get(i2 - i6);
            }
        } else {
            k97Var2 = (k97) c3aVar.e.get(i2 - i5);
        }
        return (k97Var2 == null || k97Var == null || k97Var2.F0() == null || k97Var.F0() == null || k97Var2.F0().id != k97Var.F0().id) ? false : true;
    }

    @Override // mre
    public final int c() {
        return this.j.r;
    }

    @Override // mre
    public final int d() {
        return this.a;
    }
}
