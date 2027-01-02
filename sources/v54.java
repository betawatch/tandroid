// default package

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v54 extends Exception {
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String w;
    public static final String x;
    public static final String y;
    public final int a;
    public final long b;
    public final Bundle c;
    public final byte d;
    public final String e;
    public final int f;
    public final wo4 h;
    public final int n;
    public final c17 r;
    public final boolean s;

    static {
        String str = ojf.a;
        w = "0";
        x = "1";
        y = "2";
        H = "3";
        I = "4";
        J = "5";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v54(int i, Throwable th, int i2, String str, int i3, wo4 wo4Var, int i4, c17 c17Var, boolean z) {
        this(r0, th, i2, i, r5, r6, r7, i4, c17Var, SystemClock.elapsedRealtime(), z);
        String str2;
        int i5;
        wo4 wo4Var2;
        String str3;
        String str4;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            wo4Var2 = wo4Var;
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
            str2 = str;
            i5 = i3;
            wo4Var2 = wo4Var;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            wo4Var2 = wo4Var;
            sb.append(wo4Var2);
            sb.append(", format_supported=");
            String str5 = ojf.a;
            if (i4 == 0) {
                str4 = "NO";
            } else if (i4 == 1) {
                str4 = "NO_UNSUPPORTED_SUBTYPE";
            } else if (i4 == 2) {
                str4 = "NO_UNSUPPORTED_DRM";
            } else if (i4 == 3) {
                str4 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i4 != 4) {
                    fce.a();
                    throw null;
                }
                str4 = "YES";
            }
            sb.append(str4);
            str3 = sb.toString();
        }
    }

    public final v54 a(c17 c17Var) {
        String message = getMessage();
        String str = ojf.a;
        return new v54(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, c17Var, this.b, this.s);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v54(String str, Throwable th, int i, int i2, String str2, int i3, wo4 wo4Var, int i4, c17 c17Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        d7i.f(!z || i2 == 1);
        d7i.f(th != null || i2 == 3);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = wo4Var;
        this.n = i4;
        this.r = c17Var;
        this.s = z;
    }

    public v54(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
