// default package

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class vx2 implements hu4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ vx2(fj5 fj5Var) {
        this.a = (byte) 2;
    }

    @Override // hu4
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                sx2 sx2Var = (sx2) obj;
                if (sx2Var instanceof xx2) {
                    return (xx2) sx2Var;
                }
                return null;
            case 1:
                hy2 hy2Var = (hy2) obj;
                hy2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", hy2Var);
                return yj2.e;
            default:
                in7 in7Var = (in7) obj;
                Map a = in7Var.a();
                LinkedHashMap linkedHashMap = in7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            hp8 hp8Var = (hp8) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = fj5.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    in7Var.c(hp8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    qf6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                hp8Var.getClass();
                                in7Var.b();
                                linkedHashMap.remove(hp8Var);
                            }
                        }
                    } else {
                        hp8 hp8Var2 = fj5.c;
                        if (j == 0) {
                            hp8Var2.getClass();
                            in7Var.b();
                            linkedHashMap.remove(hp8Var2);
                        } else {
                            in7Var.c(hp8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public /* synthetic */ vx2(byte b) {
        this.a = b;
    }
}
