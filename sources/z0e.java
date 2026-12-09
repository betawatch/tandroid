// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class z0e {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ z0e(String str, byte b) {
        this.a = b;
        boolean z = false;
        switch (b) {
            case 5:
                kv9 kv9Var = new kv9((byte) 29, z);
                this.c = kv9Var;
                this.d = kv9Var;
                this.b = str;
                break;
            default:
                kv9 kv9Var2 = new kv9((byte) 27, z);
                this.c = kv9Var2;
                this.d = kv9Var2;
                this.b = str;
                break;
        }
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                kv9 kv9Var = (kv9) ((kv9) this.c).d;
                while (kv9Var != null) {
                    Object obj = kv9Var.c;
                    sb.append(str);
                    String str2 = (String) kv9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r5.length() - 1);
                    }
                    kv9Var = (kv9) kv9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                kv9 kv9Var2 = (kv9) ((kv9) this.c).d;
                while (kv9Var2 != null) {
                    Object obj2 = kv9Var2.c;
                    sb2.append(str);
                    String str3 = (String) kv9Var2.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    kv9Var2 = (kv9) kv9Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
