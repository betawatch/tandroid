// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ywa extends an9 implements hw4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ywa(Iterator it, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = it;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        ywa ywaVar = new ywa(this.n, qz2Var);
        ywaVar.h = obj;
        return ywaVar;
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        return ((ywa) create((hha) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        rv9 rv9Var;
        hha hhaVar = (hha) this.h;
        byte b2 = this.f;
        boolean z = true;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            b = 1;
            c9f.b(obj);
            i = 0;
            i2 = 0;
            arrayList = new ArrayList(20);
            it = this.n;
            i3 = 20;
        } else {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 == 3) {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        rv9 rv9Var2 = (rv9) this.b;
                        c9f.b(obj);
                        rv9Var2.i();
                        while (true) {
                            int i7 = rv9Var2.b;
                            Object[] objArr = rv9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                rv9Var = rv9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (rv9Var2.h() == i7) {
                                trb.b("ring buffer is full");
                                return null;
                            }
                            int i8 = rv9Var2.c;
                            int i9 = rv9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            rv9Var2.d = i9 + 1;
                            if (rv9Var2.h() == i7) {
                                if (rv9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(rv9Var2);
                                    this.h = hhaVar;
                                    this.b = rv9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    hhaVar.c(arrayList2, this);
                                    return m03Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                rv9Var2 = new rv9(rv9Var2.d, rv9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : rv9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        rv9Var = (rv9) this.b;
                        c9f.b(obj);
                        rv9Var.i();
                    } else {
                        if (b2 != 5) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (rv9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(rv9Var);
                        this.h = hhaVar;
                        this.b = rv9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        hhaVar.c(arrayList3, this);
                        return m03Var;
                    }
                    if (!rv9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        hhaVar.c(rv9Var, this);
                        return m03Var;
                    }
                    return ojc.a;
                }
                c9f.b(obj);
                return ojc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            c9f.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            if (i > 0) {
                i--;
            } else {
                arrayList.add(next2);
                if (arrayList.size() == 20) {
                    this.h = hhaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    hhaVar.c(arrayList, this);
                    return m03Var;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.h = null;
            this.b = null;
            this.c = null;
            this.d = i3;
            this.e = i2;
            this.f = (byte) 2;
            hhaVar.c(arrayList, this);
            return m03Var;
        }
        return ojc.a;
    }
}
