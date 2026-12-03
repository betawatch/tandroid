// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class z59 implements ve4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public y59 b;

    public z59(File file) {
        this.a = file;
    }

    @Override // ve4
    public final void a() {
        yo2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // ve4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        ag0 ag0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new y59(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            y59 y59Var = this.b;
            if (y59Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (y59Var.c != 0) {
                    v59 v59Var = y59Var.e;
                    int i2 = v59Var.b;
                    int i3 = y59Var.d.b;
                    int i4 = v59Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + y59Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    y59Var.a(new dm4(bArr2, iArr, (byte) 20));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                ag0Var = new ag0(iArr[0], bArr2);
                if (ag0Var != null) {
                    bArr = null;
                } else {
                    int i5 = ag0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(ag0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        ag0Var = null;
        if (ag0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
