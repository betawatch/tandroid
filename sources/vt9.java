// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt9 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu9 b;

    public /* synthetic */ vt9(zu9 zu9Var, byte b) {
        this.a = b;
        this.b = zu9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013c  */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        int n0;
        suc sucVar;
        pu9 pu9Var;
        boolean z2;
        HashSet hashSet;
        boolean z3;
        HashSet hashSet2;
        boolean z4;
        byte b = this.a;
        Long l = null;
        zu9 zu9Var = this.b;
        switch (b) {
            case 0:
                int i = 0;
                HashSet hashSet3 = (HashSet) obj;
                pu9 pu9Var2 = zu9Var.d;
                if (!hashSet3.equals(zu9Var.E0())) {
                    zu9Var.P = null;
                    zu9Var.R = null;
                    pu9Var2.l.clear();
                    if (!hashSet3.isEmpty()) {
                        ArrayList arrayList = pu9Var2.h;
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj2;
                            TLRPC.Document document = stargiftattributemodel.document;
                            if (document != null && !hashSet3.contains(Long.valueOf(document.id))) {
                                pu9Var2.l.add(Long.valueOf(stargiftattributemodel.document.id));
                            }
                        }
                    }
                    pu9Var2.r();
                    zu9Var.L0();
                    break;
                }
                break;
            case 1:
                zu9Var.s0((HashSet) obj);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                pu9 pu9Var3 = zu9Var.d;
                if (!zu9Var.S) {
                    xh8 xh8Var = zu9Var.R;
                    if (xh8Var != null) {
                        boolean z5 = pu9Var3.z;
                        ArrayList arrayList2 = pu9Var3.j;
                        ArrayList arrayList3 = pu9Var3.i;
                        ArrayList arrayList4 = pu9Var3.h;
                        if (!z5 && (!arrayList4.isEmpty() || !arrayList3.isEmpty() || !arrayList2.isEmpty())) {
                            zu9Var.R = null;
                            if (!pu9Var3.m()) {
                                HashSet hashSet4 = (HashSet) xh8Var.b;
                                HashSet hashSet5 = pu9Var3.l;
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
                                        pu9 pu9Var4 = pu9Var3;
                                        if (document2 != null) {
                                            l = Long.valueOf(document2.id);
                                        }
                                        if (l != null) {
                                            String str = stargiftattributemodel2.name;
                                            if (str == null || !hashSet4.contains(zu9.t0(str))) {
                                                arrayList5.add(l);
                                            } else {
                                                z6 = true;
                                            }
                                        }
                                        pu9Var3 = pu9Var4;
                                        l = null;
                                    }
                                    pu9Var = pu9Var3;
                                    if (z6) {
                                        hashSet5.clear();
                                        hashSet5.addAll(arrayList5);
                                        z2 = true;
                                        hashSet = (HashSet) xh8Var.c;
                                        pu9Var3 = pu9Var;
                                        HashSet hashSet6 = pu9Var3.m;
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
                                                if (str2 == null || !hashSet.contains(zu9.t0(str2))) {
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
                                                hashSet2 = (HashSet) xh8Var.d;
                                                HashSet hashSet7 = pu9Var3.n;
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
                                                            if (str3 == null || !hashSet2.contains(zu9.t0(str3))) {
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
                                                            pu9Var3.r();
                                                        }
                                                        if (!z) {
                                                            zu9Var.L0();
                                                            break;
                                                        } else {
                                                            TL_stars.StarGiftAttribute starGiftAttribute = zu9Var.P;
                                                            if (starGiftAttribute != null && !pu9Var3.z) {
                                                                zu9Var.P = null;
                                                                if (!pu9Var3.m() && pu9Var3.k(zu9Var.Q) && zu9Var.h0(starGiftAttribute)) {
                                                                    zu9Var.L0();
                                                                    break;
                                                                }
                                                            }
                                                            za zaVar = zu9Var.h;
                                                            if (zaVar != null && (sucVar = zaVar.j3) != null) {
                                                                sucVar.O(true);
                                                                if (booleanValue) {
                                                                    zu9Var.h.B0(0);
                                                                }
                                                            }
                                                            zu9Var.L0();
                                                            if (zu9Var.M != null && (n0 = zu9Var.n0()) != zu9Var.N) {
                                                                zu9Var.N = n0;
                                                                zu9Var.M.run();
                                                            }
                                                            if (zu9Var.h != null && zu9Var.q0()) {
                                                                pu9Var3.q(false);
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
                                        hashSet2 = (HashSet) xh8Var.d;
                                        HashSet hashSet72 = pu9Var3.n;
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
                                    hashSet = (HashSet) xh8Var.c;
                                    pu9Var3 = pu9Var;
                                    HashSet hashSet62 = pu9Var3.m;
                                    if (!hashSet.isEmpty()) {
                                    }
                                    z3 = false;
                                    boolean z822 = z2 | z3;
                                    hashSet2 = (HashSet) xh8Var.d;
                                    HashSet hashSet722 = pu9Var3.n;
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
                            pu9Var = pu9Var3;
                            z2 = false;
                            hashSet = (HashSet) xh8Var.c;
                            pu9Var3 = pu9Var;
                            HashSet hashSet622 = pu9Var3.m;
                            if (!hashSet.isEmpty()) {
                            }
                            z3 = false;
                            boolean z8222 = z2 | z3;
                            hashSet2 = (HashSet) xh8Var.d;
                            HashSet hashSet7222 = pu9Var3.n;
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
