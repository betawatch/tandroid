// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc9 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd9 b;

    public /* synthetic */ wc9(zd9 zd9Var, byte b) {
        this.a = b;
        this.b = zd9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0160  */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        boolean z2;
        int j0;
        boolean z3;
        HashSet hashSet;
        boolean z4;
        HashSet hashSet2;
        boolean z5;
        byte b = this.a;
        zd9 zd9Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                pd9 pd9Var = zd9Var.d;
                if (!zd9Var.Q) {
                    lu6 lu6Var = zd9Var.O;
                    if (lu6Var != null) {
                        boolean z6 = pd9Var.A;
                        ArrayList arrayList = pd9Var.j;
                        ArrayList arrayList2 = pd9Var.i;
                        ArrayList arrayList3 = pd9Var.h;
                        if (!z6 && (!arrayList3.isEmpty() || !arrayList2.isEmpty() || !arrayList.isEmpty())) {
                            zd9Var.O = null;
                            if (!pd9Var.n()) {
                                HashSet hashSet3 = (HashSet) lu6Var.b;
                                HashSet hashSet4 = pd9Var.m;
                                if (!hashSet3.isEmpty()) {
                                    ArrayList arrayList4 = new ArrayList();
                                    int size = arrayList3.size();
                                    int i = 0;
                                    while (i < size) {
                                        Object obj2 = arrayList3.get(i);
                                        i++;
                                        swc swcVar = (swc) obj2;
                                        dsb dsbVar = swcVar.document;
                                        Long valueOf = dsbVar == null ? null : Long.valueOf(dsbVar.id);
                                        String str = swcVar.name;
                                        if (valueOf != null && str != null && hashSet3.contains(zd9.r0(str))) {
                                            arrayList4.add(valueOf);
                                        }
                                    }
                                    z = true;
                                    if (!arrayList4.isEmpty()) {
                                        hashSet4.clear();
                                        hashSet4.addAll(arrayList4);
                                        z3 = true;
                                        hashSet = (HashSet) lu6Var.c;
                                        HashSet hashSet5 = pd9Var.n;
                                        if (!hashSet.isEmpty()) {
                                            ArrayList arrayList5 = new ArrayList();
                                            int size2 = arrayList2.size();
                                            int i2 = 0;
                                            while (i2 < size2) {
                                                Object obj3 = arrayList2.get(i2);
                                                i2++;
                                                qwc qwcVar = (qwc) obj3;
                                                Integer valueOf2 = Integer.valueOf(qwcVar.backdrop_id);
                                                String str2 = qwcVar.name;
                                                if (str2 != null && hashSet.contains(zd9.r0(str2))) {
                                                    arrayList5.add(valueOf2);
                                                }
                                            }
                                            if (!arrayList5.isEmpty()) {
                                                hashSet5.clear();
                                                hashSet5.addAll(arrayList5);
                                                z4 = z;
                                                boolean z7 = z3 | z4;
                                                hashSet2 = (HashSet) lu6Var.d;
                                                HashSet hashSet6 = pd9Var.o;
                                                if (!hashSet2.isEmpty()) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    int size3 = arrayList.size();
                                                    int i3 = 0;
                                                    while (i3 < size3) {
                                                        Object obj4 = arrayList.get(i3);
                                                        i3++;
                                                        wwc wwcVar = (wwc) obj4;
                                                        dsb dsbVar2 = wwcVar.document;
                                                        Long valueOf3 = dsbVar2 == null ? null : Long.valueOf(dsbVar2.id);
                                                        String str3 = wwcVar.name;
                                                        if (valueOf3 != null && str3 != null && hashSet2.contains(zd9.r0(str3))) {
                                                            arrayList6.add(valueOf3);
                                                        }
                                                    }
                                                    if (!arrayList6.isEmpty()) {
                                                        hashSet6.clear();
                                                        hashSet6.addAll(arrayList6);
                                                        z5 = z;
                                                        z2 = z5 | z7;
                                                        if (z2) {
                                                            pd9Var.s();
                                                        }
                                                        if (!z2) {
                                                            zd9Var.E0();
                                                            break;
                                                        } else {
                                                            za zaVar = zd9Var.h;
                                                            if (zaVar != null && zaVar.j3 != null) {
                                                                boolean z8 = (zd9Var.R || pd9Var.e.isEmpty()) ? false : z;
                                                                zd9Var.R = !pd9Var.e.isEmpty();
                                                                zd9Var.h.j3.O(z);
                                                                if (booleanValue || z8) {
                                                                    zd9Var.h.B0(0);
                                                                }
                                                            }
                                                            zd9Var.E0();
                                                            if (zd9Var.M != null && (j0 = zd9Var.j0()) != zd9Var.N) {
                                                                zd9Var.N = j0;
                                                                zd9Var.M.run();
                                                            }
                                                            if (zd9Var.h != null && zd9Var.m0()) {
                                                                pd9Var.r(false);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                z5 = false;
                                                z2 = z5 | z7;
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                            }
                                        }
                                        z4 = false;
                                        boolean z72 = z3 | z4;
                                        hashSet2 = (HashSet) lu6Var.d;
                                        HashSet hashSet62 = pd9Var.o;
                                        if (!hashSet2.isEmpty()) {
                                        }
                                        z5 = false;
                                        z2 = z5 | z72;
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                    }
                                    z3 = false;
                                    hashSet = (HashSet) lu6Var.c;
                                    HashSet hashSet52 = pd9Var.n;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z4 = false;
                                    boolean z722 = z3 | z4;
                                    hashSet2 = (HashSet) lu6Var.d;
                                    HashSet hashSet622 = pd9Var.o;
                                    if (!hashSet2.isEmpty()) {
                                    }
                                    z5 = false;
                                    z2 = z5 | z722;
                                    if (z2) {
                                    }
                                    if (!z2) {
                                    }
                                }
                            }
                            z = true;
                            z3 = false;
                            hashSet = (HashSet) lu6Var.c;
                            HashSet hashSet522 = pd9Var.n;
                            if (!hashSet.isEmpty()) {
                            }
                            z4 = false;
                            boolean z7222 = z3 | z4;
                            hashSet2 = (HashSet) lu6Var.d;
                            HashSet hashSet6222 = pd9Var.o;
                            if (!hashSet2.isEmpty()) {
                            }
                            z5 = false;
                            z2 = z5 | z7222;
                            if (z2) {
                            }
                            if (!z2) {
                            }
                        }
                    }
                    z = true;
                    z2 = false;
                    if (!z2) {
                    }
                }
                break;
            case 1:
                HashSet hashSet7 = (HashSet) obj;
                pd9 pd9Var2 = zd9Var.d;
                if (!hashSet7.equals(new HashSet(zd9Var.d.m))) {
                    zd9Var.O = null;
                    pd9Var2.m.clear();
                    pd9Var2.m.addAll(hashSet7);
                    pd9Var2.s();
                    zd9Var.E0();
                    break;
                }
                break;
            default:
                zd9Var.p0((HashSet) obj);
                break;
        }
    }
}
