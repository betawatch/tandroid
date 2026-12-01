// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vv7 extends d26 implements tt4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cw7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vv7(cw7 cw7Var, byte b) {
        super(1);
        this.b = b;
        this.c = cw7Var;
    }

    @Override // tt4
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        jec jecVar = jec.a;
        cw7 cw7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((rd0) obj).getClass();
                js jsVar = cw7Var.b;
                ListIterator listIterator = jsVar.listIterator(jsVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((bs4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                bs4 bs4Var = (bs4) obj3;
                cw7Var.c = bs4Var;
                if (bs4Var != null) {
                    js4 js4Var = bs4Var.d;
                    if (js4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + js4Var);
                    }
                    js4Var.x();
                    js4Var.y(new is4(js4Var), false);
                }
                return jecVar;
            default:
                rd0 rd0Var = (rd0) obj;
                rd0Var.getClass();
                bs4 bs4Var2 = cw7Var.c;
                if (bs4Var2 == null) {
                    js jsVar2 = cw7Var.b;
                    ListIterator listIterator2 = jsVar2.listIterator(jsVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((bs4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    bs4Var2 = (bs4) obj2;
                }
                if (bs4Var2 != null) {
                    js4 js4Var2 = bs4Var2.d;
                    if (js4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + js4Var2);
                    }
                    if (js4Var2.h != null) {
                        Iterator it = js4Var2.f(0, 1, new ArrayList(Collections.singletonList(js4Var2.h))).iterator();
                        while (it.hasNext()) {
                            zd3 zd3Var = (zd3) it.next();
                            zd3Var.getClass();
                            if (js4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + rd0Var.c);
                            }
                            ArrayList arrayList = zd3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((ota) obj4).getClass();
                                bn2.d(null, arrayList2);
                            }
                            List k = vm2.k(vm2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((nta) k.get(i2)).b(rd0Var, zd3Var.a);
                            }
                        }
                        Iterator it2 = js4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw sw6.l(it2);
                        }
                    }
                }
                return jecVar;
        }
    }
}
