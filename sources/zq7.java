// default package

import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zq7 implements j73 {
    public final /* synthetic */ byte a;
    public final ArrayList b;

    public zq7(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new ArrayList();
                break;
            case 3:
                this.b = new ArrayList();
                break;
            default:
                File file = new File(System.getProperty("java.io.tmpdir"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.b = new ArrayList();
                break;
        }
    }

    @Override // j73
    public final long a(long j) {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((k73) arrayList.get(0)).b) {
            return ((k73) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((k73) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((k73) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((k73) p1f.b(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // j73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(k73 k73Var, long j) {
        boolean z;
        int size;
        long j2 = k73Var.b;
        o7f.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = k73Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                ArrayList arrayList = this.b;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((k73) arrayList.get(size)).b) {
                        arrayList.add(size + 1, k73Var);
                        return z;
                    }
                    if (((k73) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, k73Var);
                return z;
            }
        }
        z = false;
        ArrayList arrayList2 = this.b;
        while (size >= 0) {
        }
        arrayList2.add(0, k73Var);
        return z;
    }

    @Override // j73
    public final bv5 c(long j) {
        int f = f(j);
        if (f == 0) {
            zu5 zu5Var = bv5.b;
            return li9.e;
        }
        k73 k73Var = (k73) this.b.get(f - 1);
        long j2 = k73Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return k73Var.a;
        }
        zu5 zu5Var2 = bv5.b;
        return li9.e;
    }

    @Override // j73
    public final void clear() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (obj != null) {
                        rfc.e();
                        return;
                    }
                    try {
                        throw null;
                        break;
                    } catch (Exception e) {
                        er7.d.log(Level.WARNING, "could not delete file ", (Throwable) e);
                    }
                }
                arrayList.clear();
                return;
            default:
                arrayList.clear();
                return;
        }
    }

    @Override // j73
    public final long d(long j) {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty() || j < ((k73) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((k73) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                k73 k73Var = (k73) arrayList.get(i - 1);
                long j3 = k73Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? k73Var.b : j3;
            }
        }
        k73 k73Var2 = (k73) p1f.b(arrayList);
        long j4 = k73Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? k73Var2.b : j4;
    }

    @Override // j73
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.b;
        long j2 = ((k73) arrayList.get(f - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            f--;
        }
        arrayList.subList(0, f).clear();
    }

    public final int f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return arrayList.size();
            }
            if (j < ((k73) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }

    public final synchronized List g() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.b));
    }

    public zq7(JSONArray jSONArray) {
        this.a = (byte) 1;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new sx8(optJSONObject));
                }
            }
        }
        this.b = arrayList;
    }

    public zq7(ArrayList arrayList) {
        this.a = (byte) 4;
        this.b = arrayList;
    }
}
