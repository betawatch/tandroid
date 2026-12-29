// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ya9 implements vg4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public xa9 b;

    public ya9(File file) {
        this.a = file;
    }

    @Override // vg4
    public final void a() {
        fp2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // vg4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        ch0 ch0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new xa9(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            xa9 xa9Var = this.b;
            if (xa9Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (xa9Var.c != 0) {
                    ua9 ua9Var = xa9Var.e;
                    int i2 = ua9Var.b;
                    int i3 = xa9Var.d.b;
                    int i4 = ua9Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + xa9Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    xa9Var.a(new kf4(bArr2, iArr, (byte) 28));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                ch0Var = new ch0(iArr[0], bArr2);
                if (ch0Var != null) {
                    bArr = null;
                } else {
                    int i5 = ch0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(ch0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        ch0Var = null;
        if (ch0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
