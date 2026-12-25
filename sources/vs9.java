// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs9 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zt9 b;

    public /* synthetic */ vs9(zt9 zt9Var, byte b) {
        this.a = b;
        this.b = zt9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013c  */
    @Override // cxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        int m0;
        jtc jtcVar;
        ot9 ot9Var;
        boolean z2;
        HashSet hashSet;
        boolean z3;
        HashSet hashSet2;
        boolean z4;
        byte b = this.a;
        Long l = null;
        zt9 zt9Var = this.b;
        switch (b) {
            case 0:
                int i = 0;
                HashSet hashSet3 = (HashSet) obj;
                ot9 ot9Var2 = zt9Var.d;
                if (!hashSet3.equals(zt9Var.C0())) {
                    zt9Var.P = null;
                    zt9Var.R = null;
                    ot9Var2.l.clear();
                    if (!hashSet3.isEmpty()) {
                        ArrayList arrayList = ot9Var2.h;
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj2;
                            TLRPC.Document document = stargiftattributemodel.document;
                            if (document != null && !hashSet3.contains(Long.valueOf(document.id))) {
                                ot9Var2.l.add(Long.valueOf(stargiftattributemodel.document.id));
                            }
                        }
                    }
                    ot9Var2.r();
                    zt9Var.J0();
                    break;
                }
                break;
            case 1:
                zt9Var.r0((HashSet) obj);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ot9 ot9Var3 = zt9Var.d;
                if (!zt9Var.T) {
                    xg8 xg8Var = zt9Var.R;
                    if (xg8Var != null) {
                        boolean z5 = ot9Var3.z;
                        ArrayList arrayList2 = ot9Var3.j;
                        ArrayList arrayList3 = ot9Var3.i;
                        ArrayList arrayList4 = ot9Var3.h;
                        if (!z5 && (!arrayList4.isEmpty() || !arrayList3.isEmpty() || !arrayList2.isEmpty())) {
                            zt9Var.R = null;
                            if (!ot9Var3.m()) {
                                HashSet hashSet4 = (HashSet) xg8Var.b;
                                HashSet hashSet5 = ot9Var3.l;
                                if (!hashSet4.isEmpty()) {
                                    ArrayList arrayList5 = new ArrayList();
                                    int size2 = arrayList4.size();
                                    boolean z6 = false;
                                    int i2 = 0;
                                    while (i2 < size2) {
                                        Object obj3 = arrayList4.get(i2);
                                        i2++;
                                        TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) obj3;
                                        TLRPC.Document document2 = stargiftattributemodel2.document;
                                        ot9 ot9Var4 = ot9Var3;
                                        if (document2 != null) {
                                            l = Long.valueOf(document2.id);
                                        }
                                        if (l != null) {
                                            String str = stargiftattributemodel2.name;
                                            if (str == null || !hashSet4.contains(zt9.s0(str))) {
                                                arrayList5.add(l);
                                            } else {
                                                z6 = true;
                                            }
                                        }
                                        ot9Var3 = ot9Var4;
                                        l = null;
                                    }
                                    ot9Var = ot9Var3;
                                    if (z6) {
                                        hashSet5.clear();
                                        hashSet5.addAll(arrayList5);
                                        z2 = true;
                                        hashSet = (HashSet) xg8Var.c;
                                        ot9Var3 = ot9Var;
                                        HashSet hashSet6 = ot9Var3.m;
                                        if (!hashSet.isEmpty()) {
                                            ArrayList arrayList6 = new ArrayList();
                                            int size3 = arrayList3.size();
                                            boolean z7 = false;
                                            int i3 = 0;
                                            while (i3 < size3) {
                                                Object obj4 = arrayList3.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                Integer valueOf = Integer.valueOf(stargiftattributebackdrop.backdrop_id);
                                                String str2 = stargiftattributebackdrop.name;
                                                if (str2 == null || !hashSet.contains(zt9.s0(str2))) {
                                                    arrayList6.add(valueOf);
                                                } else {
                                                    z7 = true;
                                                }
                                            }
                                            if (z7) {
                                                hashSet6.clear();
                                                hashSet6.addAll(arrayList6);
                                                z3 = true;
                                                boolean z8 = z2 | z3;
                                                hashSet2 = (HashSet) xg8Var.d;
                                                HashSet hashSet7 = ot9Var3.n;
                                                if (!hashSet2.isEmpty()) {
                                                    ArrayList arrayList7 = new ArrayList();
                                                    int size4 = arrayList2.size();
                                                    boolean z9 = false;
                                                    int i4 = 0;
                                                    while (i4 < size4) {
                                                        Object obj5 = arrayList2.get(i4);
                                                        i4++;
                                                        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                        TLRPC.Document document3 = stargiftattributepattern.document;
                                                        Long valueOf2 = document3 == null ? null : Long.valueOf(document3.id);
                                                        if (valueOf2 != null) {
                                                            String str3 = stargiftattributepattern.name;
                                                            if (str3 == null || !hashSet2.contains(zt9.s0(str3))) {
                                                                arrayList7.add(valueOf2);
                                                            } else {
                                                                z9 = true;
                                                            }
                                                        }
                                                    }
                                                    if (z9) {
                                                        hashSet7.clear();
                                                        hashSet7.addAll(arrayList7);
                                                        z4 = true;
                                                        z = z8 | z4;
                                                        if (z) {
                                                            ot9Var3.r();
                                                        }
                                                        if (!z) {
                                                            zt9Var.J0();
                                                            break;
                                                        } else {
                                                            TL_stars.StarGiftAttribute starGiftAttribute = zt9Var.P;
                                                            if (starGiftAttribute != null && !ot9Var3.z) {
                                                                zt9Var.P = null;
                                                                if (!ot9Var3.m() && ot9Var3.k(zt9Var.Q) && zt9Var.h0(starGiftAttribute)) {
                                                                    zt9Var.J0();
                                                                    break;
                                                                }
                                                            }
                                                            za zaVar = zt9Var.h;
                                                            if (zaVar != null && (jtcVar = zaVar.j3) != null) {
                                                                jtcVar.O(true);
                                                                if (booleanValue) {
                                                                    zt9Var.h.B0(0);
                                                                }
                                                            }
                                                            zt9Var.J0();
                                                            if (zt9Var.M != null && (m0 = zt9Var.m0()) != zt9Var.N) {
                                                                zt9Var.N = m0;
                                                                zt9Var.M.run();
                                                            }
                                                            if (zt9Var.h != null && zt9Var.p0()) {
                                                                ot9Var3.q(false);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                z4 = false;
                                                z = z8 | z4;
                                                if (z) {
                                                }
                                                if (!z) {
                                                }
                                            }
                                        }
                                        z3 = false;
                                        boolean z82 = z2 | z3;
                                        hashSet2 = (HashSet) xg8Var.d;
                                        HashSet hashSet72 = ot9Var3.n;
                                        if (!hashSet2.isEmpty()) {
                                        }
                                        z4 = false;
                                        z = z82 | z4;
                                        if (z) {
                                        }
                                        if (!z) {
                                        }
                                    }
                                    z2 = false;
                                    hashSet = (HashSet) xg8Var.c;
                                    ot9Var3 = ot9Var;
                                    HashSet hashSet62 = ot9Var3.m;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z3 = false;
                                    boolean z822 = z2 | z3;
                                    hashSet2 = (HashSet) xg8Var.d;
                                    HashSet hashSet722 = ot9Var3.n;
                                    if (!hashSet2.isEmpty()) {
                                    }
                                    z4 = false;
                                    z = z822 | z4;
                                    if (z) {
                                    }
                                    if (!z) {
                                    }
                                }
                            }
                            ot9Var = ot9Var3;
                            z2 = false;
                            hashSet = (HashSet) xg8Var.c;
                            ot9Var3 = ot9Var;
                            HashSet hashSet622 = ot9Var3.m;
                            if (!hashSet.isEmpty()) {
                            }
                            z3 = false;
                            boolean z8222 = z2 | z3;
                            hashSet2 = (HashSet) xg8Var.d;
                            HashSet hashSet7222 = ot9Var3.n;
                            if (!hashSet2.isEmpty()) {
                            }
                            z4 = false;
                            z = z8222 | z4;
                            if (z) {
                            }
                            if (!z) {
                            }
                        }
                    }
                    z = false;
                    if (!z) {
                    }
                }
                break;
        }
    }
}
