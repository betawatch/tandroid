// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zya extends zo9 implements ow4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zya(Iterator it, nz2 nz2Var) {
        super(2, nz2Var);
        this.n = it;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        zya zyaVar = new zya(this.n, nz2Var);
        zyaVar.h = obj;
        return zyaVar;
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        return ((zya) create((fja) obj, (nz2) obj2)).invokeSuspend(emc.a);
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
        ox9 ox9Var;
        fja fjaVar = (fja) this.h;
        byte b2 = this.f;
        boolean z = true;
        j03 j03Var = j03.a;
        if (b2 == 0) {
            b = 1;
            jcf.b(obj);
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
                        ox9 ox9Var2 = (ox9) this.b;
                        jcf.b(obj);
                        ox9Var2.i();
                        while (true) {
                            int i7 = ox9Var2.b;
                            Object[] objArr = ox9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                ox9Var = ox9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (ox9Var2.c() == i7) {
                                cub.b("ring buffer is full");
                                return null;
                            }
                            int i8 = ox9Var2.c;
                            int i9 = ox9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            ox9Var2.d = i9 + 1;
                            if (ox9Var2.c() == i7) {
                                if (ox9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(ox9Var2);
                                    this.h = fjaVar;
                                    this.b = ox9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    fjaVar.c(arrayList2, this);
                                    return j03Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                ox9Var2 = new ox9(ox9Var2.d, ox9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : ox9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        ox9Var = (ox9) this.b;
                        jcf.b(obj);
                        ox9Var.i();
                    } else {
                        if (b2 != 5) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (ox9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(ox9Var);
                        this.h = fjaVar;
                        this.b = ox9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        fjaVar.c(arrayList3, this);
                        return j03Var;
                    }
                    if (!ox9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        fjaVar.c(ox9Var, this);
                        return j03Var;
                    }
                    return emc.a;
                }
                jcf.b(obj);
                return emc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            jcf.b(obj);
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
                    this.h = fjaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    fjaVar.c(arrayList, this);
                    return j03Var;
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
            fjaVar.c(arrayList, this);
            return j03Var;
        }
        return emc.a;
    }
}
