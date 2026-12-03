// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class zq2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public zq2(br2 br2Var, byte b) {
        this.e = br2Var;
        this.b = br2Var.f;
        this.c = br2Var.isEmpty() ? -1 : 0;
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
                br2 br2Var = (br2) abstractMap;
                if (br2Var.f != this.b) {
                    ig.b();
                    break;
                } else if (!hasNext()) {
                    u95.m();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < br2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                br2 br2Var2 = (br2) abstractMap;
                if (br2Var2.f != this.b) {
                    ig.b();
                    break;
                } else if (!hasNext()) {
                    u95.m();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < br2Var2.h ? i4 : -1;
                    break;
                }
            default:
                br2 br2Var3 = (br2) abstractMap;
                if (br2Var3.f != this.b) {
                    ig.b();
                    break;
                } else if (!hasNext()) {
                    u95.m();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < br2Var3.h ? i6 : -1;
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
                br2 br2Var = (br2) abstractMap;
                if (br2Var.f != this.b) {
                    ig.b();
                    break;
                } else {
                    v2f.o("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = br2.w;
                    br2Var.remove(br2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                br2 br2Var2 = (br2) abstractMap;
                int i2 = br2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    ig.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        jnb.g("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = br2Var2.d;
                        objArr.getClass();
                        br2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                br2 br2Var3 = (br2) abstractMap;
                int i5 = br2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    ig.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        jnb.g("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = br2Var3.d;
                        objArr2.getClass();
                        br2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public zq2(br2 br2Var, char c) {
        this.e = br2Var;
        this.b = br2Var.f;
        this.c = br2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public zq2(br2 br2Var) {
        this.e = br2Var;
        this.b = br2Var.f;
        this.c = br2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
