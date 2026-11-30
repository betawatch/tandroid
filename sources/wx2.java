// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class wx2 implements rs4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ wx2(sg5 sg5Var) {
        this.a = (byte) 2;
    }

    @Override // rs4
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                tx2 tx2Var = (tx2) obj;
                if (tx2Var instanceof yx2) {
                    return (yx2) tx2Var;
                }
                return null;
            case 1:
                iy2 iy2Var = (iy2) obj;
                iy2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", iy2Var);
                return pmf.e;
            default:
                bl7 bl7Var = (bl7) obj;
                Map a = bl7Var.a();
                LinkedHashMap linkedHashMap = bl7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            bm8 bm8Var = (bm8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = sg5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    bl7Var.c(bm8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    kr5.q(obj2, "duplicate element: ");
                                }
                            } else {
                                bm8Var.getClass();
                                bl7Var.b();
                                linkedHashMap.remove(bm8Var);
                            }
                        }
                    } else {
                        bm8 bm8Var2 = sg5.c;
                        if (j == 0) {
                            bm8Var2.getClass();
                            bl7Var.b();
                            linkedHashMap.remove(bm8Var2);
                        } else {
                            bl7Var.c(bm8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ wx2(byte b) {
        this.a = b;
    }
}
