// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vpa extends pg9 implements ft4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vpa(Iterator it, ix2 ix2Var) {
        super(2, ix2Var);
        this.n = it;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        vpa vpaVar = new vpa(this.n, ix2Var);
        vpaVar.h = obj;
        return vpaVar;
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        return ((vpa) create((taa) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        cp9 cp9Var;
        taa taaVar = (taa) this.h;
        byte b2 = this.f;
        boolean z = true;
        ey2 ey2Var = ey2.a;
        if (b2 == 0) {
            b = 1;
            k0f.b(obj);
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
                        cp9 cp9Var2 = (cp9) this.b;
                        k0f.b(obj);
                        cp9Var2.i();
                        while (true) {
                            int i7 = cp9Var2.b;
                            Object[] objArr = cp9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                cp9Var = cp9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (cp9Var2.h() == i7) {
                                wtb.i("ring buffer is full");
                                return null;
                            }
                            int i8 = cp9Var2.c;
                            int i9 = cp9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            cp9Var2.d = i9 + 1;
                            if (cp9Var2.h() == i7) {
                                if (cp9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(cp9Var2);
                                    this.h = taaVar;
                                    this.b = cp9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    taaVar.c(arrayList2, this);
                                    return ey2Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                cp9Var2 = new cp9(cp9Var2.d, cp9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : cp9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        cp9Var = (cp9) this.b;
                        k0f.b(obj);
                        cp9Var.i();
                    } else {
                        if (b2 != 5) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (cp9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(cp9Var);
                        this.h = taaVar;
                        this.b = cp9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        taaVar.c(arrayList3, this);
                        return ey2Var;
                    }
                    if (!cp9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        taaVar.c(cp9Var, this);
                        return ey2Var;
                    }
                    return xbc.a;
                }
                k0f.b(obj);
                return xbc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            k0f.b(obj);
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
                    this.h = taaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    taaVar.c(arrayList, this);
                    return ey2Var;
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
            taaVar.c(arrayList, this);
            return ey2Var;
        }
        return xbc.a;
    }
}
