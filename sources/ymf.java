// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ymf {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public ymf(String str, byte b) {
        this.a = b;
        switch (b) {
            case 6:
                ymf ymfVar = new ymf((byte) 3);
                this.c = ymfVar;
                this.d = ymfVar;
                this.b = str;
                break;
            case 11:
                ymf ymfVar2 = new ymf((byte) 5);
                this.c = ymfVar2;
                this.d = ymfVar2;
                this.b = str;
                break;
            default:
                ymf ymfVar3 = new ymf((byte) 1);
                this.c = ymfVar3;
                this.d = ymfVar3;
                this.b = str;
                break;
        }
    }

    public final void a(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void b(Object obj, String str) {
        ymf ymfVar = new ymf((byte) 1);
        ((ymf) this.d).d = ymfVar;
        this.d = ymfVar;
        ymfVar.c = obj;
        ymfVar.b = str;
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                ymf ymfVar = (ymf) ((ymf) this.c).d;
                while (ymfVar != null) {
                    Object obj = ymfVar.c;
                    sb.append(str);
                    String str2 = (String) ymfVar.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r5.length() - 1);
                    }
                    ymfVar = (ymf) ymfVar.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 6:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                ymf ymfVar2 = (ymf) ((ymf) this.c).d;
                while (ymfVar2 != null) {
                    Object obj2 = ymfVar2.c;
                    sb2.append(str);
                    String str3 = (String) ymfVar2.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    ymfVar2 = (ymf) ymfVar2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            case 11:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                ymf ymfVar3 = (ymf) ((ymf) this.c).d;
                while (ymfVar3 != null) {
                    Object obj3 = ymfVar3.c;
                    sb3.append(str);
                    String str4 = (String) ymfVar3.b;
                    if (str4 != null) {
                        sb3.append(str4);
                        sb3.append('=');
                    }
                    if (obj3 == null || !obj3.getClass().isArray()) {
                        sb3.append(obj3);
                    } else {
                        sb3.append((CharSequence) Arrays.deepToString(new Object[]{obj3}), 1, r5.length() - 1);
                    }
                    ymfVar3 = (ymf) ymfVar3.d;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    public ymf() {
        this.a = (byte) 4;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public ymf(gq9 gq9Var) {
        this.a = (byte) 0;
        this.d = gq9Var;
        this.c = new AtomicLong((og1.b.nextLong() & 65535) * 10000);
    }

    public /* synthetic */ ymf(byte b) {
        this.a = b;
    }
}
