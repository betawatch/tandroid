// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class x89 implements nf4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public w89 b;

    public x89(File file) {
        this.a = file;
    }

    @Override // nf4
    public final void a() {
        ip2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // nf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        lg0 lg0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new w89(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            w89 w89Var = this.b;
            if (w89Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (w89Var.c != 0) {
                    t89 t89Var = w89Var.e;
                    int i2 = t89Var.b;
                    int i3 = w89Var.d.b;
                    int i4 = t89Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + w89Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    w89Var.a(new kt4(bArr2, iArr, (byte) 22));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                lg0Var = new lg0(iArr[0], bArr2);
                if (lg0Var != null) {
                    bArr = null;
                } else {
                    int i5 = lg0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(lg0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        lg0Var = null;
        if (lg0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
