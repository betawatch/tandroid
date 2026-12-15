// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class v99 implements dg4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public u99 b;

    public v99(File file) {
        this.a = file;
    }

    @Override // dg4
    public final void a() {
        up2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // dg4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        mg0 mg0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new u99(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            u99 u99Var = this.b;
            if (u99Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (u99Var.c != 0) {
                    r99 r99Var = u99Var.e;
                    int i2 = r99Var.b;
                    int i3 = u99Var.d.b;
                    int i4 = r99Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + u99Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    u99Var.a(new yt4(bArr2, iArr, (byte) 22));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                mg0Var = new mg0(iArr[0], bArr2);
                if (mg0Var != null) {
                    bArr = null;
                } else {
                    int i5 = mg0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(mg0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        mg0Var = null;
        if (mg0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
