// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class weg implements Runnable {
    public final /* synthetic */ zeg a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ zeg c;
    public final Object d;

    public /* synthetic */ weg(zeg zegVar, Object obj, byte b) {
        this.b = b;
        this.c = zegVar;
        this.a = zegVar;
        this.d = obj;
    }

    public final void a() {
        sia siaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        zeg zegVar = this.c;
        switch (b) {
            case 0:
                f35 f35Var = zegVar.d;
                afg afgVar = zegVar.a.e;
                Context context = zegVar.c;
                ubg ubgVar = new ubg(f35Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (a35 a35Var : hashMap.keySet()) {
                    if (!a35Var.v() || ((ueg) hashMap.get(a35Var)).c) {
                        arrayList2.add(a35Var);
                    } else {
                        arrayList.add(a35Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = ubgVar.c(context, (a35) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = ubgVar.c(context, (a35) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    afgVar.sendMessage(afgVar.obtainMessage(1, new veg(this, zegVar, new ks2(i2, null, null))));
                    break;
                } else {
                    if (zegVar.y && (siaVar = zegVar.w) != null) {
                        siaVar.a(new zh0(siaVar));
                    }
                    for (a35 a35Var2 : hashMap.keySet()) {
                        yh0 yh0Var = (yh0) hashMap.get(a35Var2);
                        if (!a35Var2.v() || ubgVar.c(context, a35Var2) == 0) {
                            a35Var2.a(yh0Var);
                        } else {
                            afgVar.sendMessage(afgVar.obtainMessage(1, new seg(this, zegVar, yh0Var)));
                        }
                    }
                    break;
                }
                break;
            default:
                hfg hfgVar = zegVar.a;
                cfg cfgVar = hfgVar.o;
                ee4 ee4Var = zegVar.L;
                if (ee4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) ee4Var.b);
                    Map map = (Map) ee4Var.d;
                    for (op opVar : map.keySet()) {
                        if (!hfgVar.i.containsKey(opVar.b)) {
                            map.get(opVar).getClass();
                            o7f.e();
                            break;
                        }
                    }
                    set = hashSet;
                }
                cfgVar.J = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((a35) arrayList3.get(i)).j(zegVar.I, hfgVar.o.J);
                    i++;
                }
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        zeg zegVar = this.a;
        ReentrantLock reentrantLock = zegVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                afg afgVar = zegVar.a.e;
                afgVar.sendMessage(afgVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
