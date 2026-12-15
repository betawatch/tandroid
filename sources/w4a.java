// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w4a extends fue {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ a5a j;

    public w4a(a5a a5aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = a5aVar;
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

    @Override // fue
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // fue
    public final boolean b(int i, int i2) {
        db7 db7Var;
        a5a a5aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == a5aVar.s) {
                return true;
            }
            if (i == this.c && i2 == a5aVar.y) {
                return true;
            }
        }
        db7 db7Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            db7Var = (i < i4 || i >= this.h) ? null : (db7) this.i.get(i - i4);
        } else {
            db7Var = (db7) this.f.get(i - i3);
        }
        int i5 = a5aVar.w;
        if (i2 < i5 || i2 >= a5aVar.x) {
            int i6 = a5aVar.E;
            if (i2 >= i6 && i2 < a5aVar.F) {
                db7Var2 = (db7) a5aVar.f.get(i2 - i6);
            }
        } else {
            db7Var2 = (db7) a5aVar.e.get(i2 - i5);
        }
        return (db7Var2 == null || db7Var == null || db7Var2.F0() == null || db7Var.F0() == null || db7Var2.F0().id != db7Var.F0().id) ? false : true;
    }

    @Override // fue
    public final int c() {
        return this.j.r;
    }

    @Override // fue
    public final int d() {
        return this.a;
    }
}
