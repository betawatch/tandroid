// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class w68 extends tb6 implements v05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ d78 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w68(d78 d78Var, byte b) {
        super(1);
        this.b = b;
        this.c = d78Var;
    }

    @Override // v05
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        fce fceVar = fce.a;
        d78 d78Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((zf0) obj).getClass();
                ju juVar = d78Var.b;
                ListIterator listIterator = juVar.listIterator(juVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((sy4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                sy4 sy4Var = (sy4) obj3;
                d78Var.c = sy4Var;
                if (sy4Var != null) {
                    az4 az4Var = sy4Var.d;
                    if (az4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + az4Var);
                    }
                    az4Var.x();
                    az4Var.y(new zy4(az4Var), false);
                }
                return fceVar;
            default:
                zf0 zf0Var = (zf0) obj;
                zf0Var.getClass();
                sy4 sy4Var2 = d78Var.c;
                if (sy4Var2 == null) {
                    ju juVar2 = d78Var.b;
                    ListIterator listIterator2 = juVar2.listIterator(juVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((sy4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    sy4Var2 = (sy4) obj2;
                }
                if (sy4Var2 != null) {
                    az4 az4Var2 = sy4Var2.d;
                    if (az4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + az4Var2);
                    }
                    if (az4Var2.h != null) {
                        Iterator it = az4Var2.f(0, 1, new ArrayList(Collections.singletonList(az4Var2.h))).iterator();
                        while (it.hasNext()) {
                            hi3 hi3Var = (hi3) it.next();
                            hi3Var.getClass();
                            if (az4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + zf0Var.c);
                            }
                            ArrayList arrayList = hi3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((u6b) obj4).getClass();
                                gq2.e(null, arrayList2);
                            }
                            List l = aq2.l(aq2.n(arrayList2));
                            int size2 = l.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((t6b) l.get(i2)).b(zf0Var, hi3Var.a);
                            }
                        }
                        Iterator it2 = az4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw cz6.k(it2);
                        }
                    }
                }
                return fceVar;
        }
    }
}
