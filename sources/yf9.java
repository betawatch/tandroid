// default package

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf9 implements lgc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh9 b;
    public final /* synthetic */ odc[] c;

    public /* synthetic */ yf9(eh9 eh9Var, odc[] odcVarArr, byte b) {
        this.a = b;
        this.b = eh9Var;
        this.c = odcVarArr;
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        odc[] odcVarArr = this.c;
        eh9 eh9Var = this.b;
        acc accVar = (acc) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                eh9Var.getClass();
                int i = ((TL_stars.starGiftAttributeBackdrop) accVar.H).backdrop_id;
                vg9 vg9Var = eh9Var.e;
                boolean contains = vg9Var.l.contains(Integer.valueOf(i));
                HashSet hashSet = vg9Var.l;
                if (contains) {
                    hashSet.remove(Integer.valueOf(i));
                } else if (hashSet.isEmpty()) {
                    ArrayList arrayList = vg9Var.h;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        int i3 = ((TL_stars.starGiftAttributeBackdrop) obj3).backdrop_id;
                        if (i3 != i) {
                            hashSet.add(Integer.valueOf(i3));
                        }
                    }
                } else {
                    hashSet.add(Integer.valueOf(i));
                }
                vg9Var.p();
                odc odcVar = odcVarArr[0];
                if (odcVar != null) {
                    odcVar.g3.O(true);
                    break;
                }
                break;
            case 1:
                eh9Var.getClass();
                long j = ((TL_stars.starGiftAttributeModel) accVar.H).document.id;
                vg9 vg9Var2 = eh9Var.e;
                boolean contains2 = vg9Var2.k.contains(Long.valueOf(j));
                HashSet hashSet2 = vg9Var2.k;
                if (contains2) {
                    hashSet2.remove(Long.valueOf(j));
                } else if (hashSet2.isEmpty()) {
                    ArrayList arrayList2 = vg9Var2.g;
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj4 = arrayList2.get(i4);
                        i4++;
                        long j2 = ((TL_stars.starGiftAttributeModel) obj4).document.id;
                        if (j2 != j) {
                            hashSet2.add(Long.valueOf(j2));
                        }
                    }
                } else {
                    hashSet2.add(Long.valueOf(j));
                }
                vg9Var2.p();
                odc odcVar2 = odcVarArr[0];
                if (odcVar2 != null) {
                    odcVar2.g3.O(true);
                    break;
                }
                break;
            case 2:
                eh9Var.k0(odcVarArr, accVar, view);
                break;
            default:
                eh9Var.getClass();
                long j3 = ((TL_stars.starGiftAttributePattern) accVar.H).document.id;
                vg9 vg9Var3 = eh9Var.e;
                boolean contains3 = vg9Var3.m.contains(Long.valueOf(j3));
                HashSet hashSet3 = vg9Var3.m;
                if (contains3) {
                    hashSet3.remove(Long.valueOf(j3));
                } else if (hashSet3.isEmpty()) {
                    ArrayList arrayList3 = vg9Var3.i;
                    int size3 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj5 = arrayList3.get(i5);
                        i5++;
                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                        if (j4 != j3) {
                            hashSet3.add(Long.valueOf(j4));
                        }
                    }
                } else {
                    hashSet3.add(Long.valueOf(j3));
                }
                vg9Var3.p();
                odc odcVar3 = odcVarArr[0];
                if (odcVar3 != null) {
                    odcVar3.g3.O(true);
                    break;
                }
                break;
        }
    }
}
