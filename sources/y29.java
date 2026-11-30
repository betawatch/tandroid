// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class y29 implements zc4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public x29 b;

    public y29(File file) {
        this.a = file;
    }

    @Override // zc4
    public final void a() {
        sn2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // zc4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        df0 df0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new x29(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            x29 x29Var = this.b;
            if (x29Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (x29Var.c != 0) {
                    u29 u29Var = x29Var.e;
                    int i2 = u29Var.b;
                    int i3 = x29Var.d.b;
                    int i4 = u29Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + x29Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    x29Var.a(new vn4(bArr2, iArr, (byte) 18));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                df0Var = new df0(iArr[0], bArr2);
                if (df0Var != null) {
                    bArr = null;
                } else {
                    int i5 = df0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(df0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        df0Var = null;
        if (df0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
