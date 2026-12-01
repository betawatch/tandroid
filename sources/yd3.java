// default package

import android.text.TextUtils;
import android.util.Log;
import j$.util.Objects;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yd3 {
    public final /* synthetic */ byte a;
    public final String b;

    public yd3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = str;
                break;
            default:
                str.getClass();
                this.b = str;
                break;
        }
    }

    public static void b(vn3 vn3Var, yga ygaVar) {
        String str = ygaVar.a;
        if (str != null) {
            vn3Var.B("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        vn3Var.B("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        vn3Var.B("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        vn3Var.B("Accept", "application/json");
        vn3Var.B("X-CRASHLYTICS-DEVICE-MODEL", ygaVar.b);
        String str2 = ygaVar.c;
        if (str2 != null) {
            vn3Var.B("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = ygaVar.d;
        if (str3 != null) {
            vn3Var.B("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = ygaVar.e.c().a;
        if (str4 != null) {
            vn3Var.B("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap c(yga ygaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", ygaVar.h);
        hashMap.put("display_version", ygaVar.g);
        hashMap.put("source", Integer.toString(ygaVar.i));
        String str = ygaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public static CharSequence f(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public final void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(f(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(f(it.next()));
                }
            }
        } catch (IOException e) {
            i27.c(e);
        }
    }

    public final JSONObject d(ql5 ql5Var) {
        int i = ql5Var.b;
        mge mgeVar = mge.b;
        mgeVar.k("Settings response code was: " + i);
        String str = this.b;
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str2 = ql5Var.c;
            try {
                return new JSONObject(str2);
            } catch (Exception e) {
                mgeVar.l("Failed to parse settings JSON from ".concat(str), e);
                mgeVar.l("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i + ") from " + str;
        if (mgeVar.f(6)) {
            Log.e("FirebaseCrashlytics", str3, null);
        }
        return null;
    }

    public final String e(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        a(sb, it);
        return sb.toString();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }

    public yd3(String str, lof lofVar) {
        this.a = (byte) 0;
        this.b = str;
    }
}
