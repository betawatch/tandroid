// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vw2 implements ns4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ vw2(jh5 jh5Var) {
        this.a = (byte) 2;
    }

    @Override // ns4
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                sw2 sw2Var = (sw2) obj;
                if (sw2Var instanceof xw2) {
                    return (xw2) sw2Var;
                }
                return null;
            case 1:
                hx2 hx2Var = (hx2) obj;
                hx2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", hx2Var);
                return cj2.e;
            default:
                tk7 tk7Var = (tk7) obj;
                Map a = tk7Var.a();
                LinkedHashMap linkedHashMap = tk7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            hm8 hm8Var = (hm8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = jh5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    tk7Var.c(hm8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    ld6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                hm8Var.getClass();
                                tk7Var.b();
                                linkedHashMap.remove(hm8Var);
                            }
                        }
                    } else {
                        hm8 hm8Var2 = jh5.c;
                        if (j == 0) {
                            hm8Var2.getClass();
                            tk7Var.b();
                            linkedHashMap.remove(hm8Var2);
                        } else {
                            tk7Var.c(hm8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ vw2(byte b) {
        this.a = b;
    }
}
