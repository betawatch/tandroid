// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class zs2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public zs2(bt2 bt2Var, byte b) {
        this.e = bt2Var;
        this.b = bt2Var.f;
        this.c = bt2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public abstract Object a(int i);

    public abstract Object b(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.c >= 0) {
                }
                break;
            case 1:
                if (this.c >= 0) {
                }
                break;
            default:
                if (this.c >= 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.a;
        AbstractMap abstractMap = this.e;
        Object obj = null;
        switch (b) {
            case 0:
                bt2 bt2Var = (bt2) abstractMap;
                if (bt2Var.f != this.b) {
                    wg.b();
                    break;
                } else if (!hasNext()) {
                    wd5.o();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < bt2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                bt2 bt2Var2 = (bt2) abstractMap;
                if (bt2Var2.f != this.b) {
                    wg.b();
                    break;
                } else if (!hasNext()) {
                    wd5.o();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < bt2Var2.h ? i4 : -1;
                    break;
                }
            default:
                bt2 bt2Var3 = (bt2) abstractMap;
                if (bt2Var3.f != this.b) {
                    wg.b();
                    break;
                } else if (!hasNext()) {
                    wd5.o();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < bt2Var3.h ? i6 : -1;
                    break;
                }
        }
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.a;
        AbstractMap abstractMap = this.e;
        switch (b) {
            case 0:
                bt2 bt2Var = (bt2) abstractMap;
                if (bt2Var.f != this.b) {
                    wg.b();
                    break;
                } else {
                    nif.p("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = bt2.w;
                    bt2Var.remove(bt2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                bt2 bt2Var2 = (bt2) abstractMap;
                int i2 = bt2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    wg.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        wzb.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = bt2Var2.d;
                        objArr.getClass();
                        bt2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                bt2 bt2Var3 = (bt2) abstractMap;
                int i5 = bt2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    wg.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        wzb.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = bt2Var3.d;
                        objArr2.getClass();
                        bt2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public zs2(bt2 bt2Var, char c) {
        this.e = bt2Var;
        this.b = bt2Var.f;
        this.c = bt2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public zs2(bt2 bt2Var) {
        this.e = bt2Var;
        this.b = bt2Var.f;
        this.c = bt2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
