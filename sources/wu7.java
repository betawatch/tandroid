// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wu7 extends k06 implements ns4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dv7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wu7(dv7 dv7Var, byte b) {
        super(1);
        this.b = b;
        this.c = dv7Var;
    }

    @Override // ns4
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        egf egfVar = egf.a;
        dv7 dv7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((ze0) obj).getClass();
                wt wtVar = dv7Var.b;
                ListIterator listIterator = wtVar.listIterator(wtVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((mq4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                mq4 mq4Var = (mq4) obj3;
                dv7Var.c = mq4Var;
                if (mq4Var != null) {
                    uq4 uq4Var = mq4Var.d;
                    if (uq4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + uq4Var);
                    }
                    uq4Var.x();
                    uq4Var.y(new tq4(uq4Var), false);
                }
                return egfVar;
            default:
                ze0 ze0Var = (ze0) obj;
                ze0Var.getClass();
                mq4 mq4Var2 = dv7Var.c;
                if (mq4Var2 == null) {
                    wt wtVar2 = dv7Var.b;
                    ListIterator listIterator2 = wtVar2.listIterator(wtVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((mq4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    mq4Var2 = (mq4) obj2;
                }
                if (mq4Var2 != null) {
                    uq4 uq4Var2 = mq4Var2.d;
                    if (uq4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + uq4Var2);
                    }
                    if (uq4Var2.h != null) {
                        Iterator it = uq4Var2.f(0, 1, new ArrayList(Collections.singletonList(uq4Var2.h))).iterator();
                        while (it.hasNext()) {
                            tc3 tc3Var = (tc3) it.next();
                            tc3Var.getClass();
                            if (uq4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + ze0Var.c);
                            }
                            ArrayList arrayList = tc3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((yma) obj4).getClass();
                                jl2.d(null, arrayList2);
                            }
                            List k = dl2.k(dl2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((xma) k.get(i2)).b(ze0Var, tc3Var.a);
                            }
                        }
                        Iterator it2 = uq4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw tm6.m(it2);
                        }
                    }
                }
                return egfVar;
        }
    }
}
