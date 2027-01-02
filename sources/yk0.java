// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class yk0 {
    public String a = null;
    public String b = null;
    public String c = null;
    public byte d = 0;

    public final yk0 a() {
        if (TextUtils.isEmpty(this.a)) {
            ld6.l("Title must be set and non-empty.");
            return null;
        }
        if (!t1h.c(this.d)) {
            StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(": ");
            byte b = this.d;
            sb.append(b != 15 ? b != 255 ? b != 32768 ? b != 32783 ? b != 33023 ? String.valueOf((int) b) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG");
            throw new IllegalArgumentException(sb.toString());
        }
        byte b2 = this.d;
        boolean b3 = b2 != 0 ? t1h.b(b2) : false;
        if (TextUtils.isEmpty(this.c) && !b3) {
            ld6.l("Negative text must be set and non-empty.");
            return null;
        }
        if (!TextUtils.isEmpty(this.c) && b3) {
            ld6.l("Negative text must not be set if device credential authentication is allowed.");
            return null;
        }
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        byte b4 = this.d;
        yk0 yk0Var = new yk0();
        yk0Var.a = str;
        yk0Var.b = str2;
        yk0Var.c = str3;
        yk0Var.d = b4;
        return yk0Var;
    }
}
