// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class yo8 {
    public static ks3 a;
    public static final yy4 b = new yy4(25165824, (byte) 3);
    public static final uw4 c = new uw4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final dc7 dc7Var, Runnable runnable) {
        TLRPC.Document I0 = dc7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (mk7.w1(i).r4.M0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
                return;
            }
            HashMap hashMap = d;
            ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j));
            if (arrayList != null) {
                if (runnable != null) {
                    arrayList.add(runnable);
                }
                e.add(Long.valueOf(j));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            if (runnable != null) {
                arrayList2.add(runnable);
            }
            hashMap.put(Long.valueOf(j), arrayList2);
            final TLRPC.Message message = dc7Var.k;
            final String language = fj6.D0().y.getLanguage();
            final float f = nm.p;
            ks3 ks3Var = a;
            if (ks3Var == null) {
                ks3Var = new ks3("pkpass", true);
                a = ks3Var;
            }
            ks3Var.postRunnable(new Runnable() { // from class: xo8
                /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
                
                    if (r4.exists() == false) goto L8;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    File file;
                    Bitmap copy;
                    String str = language;
                    float f2 = f;
                    TLRPC.Message message2 = TLRPC.Message.this;
                    to8 to8Var = null;
                    if (message2 != null && !TextUtils.isEmpty(message2.attachPath)) {
                        file = new File(message2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        pg4.I(i2);
                        File P = pg4.P(message2, false, true);
                        if (P != null && P.exists()) {
                            file = P;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        nm.h3(new hz1(i2, j2, dc7Var));
                        return;
                    }
                    try {
                        to8 e2 = ap8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        to8Var = e2;
                    } catch (zo8 e3) {
                        ug4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        ug4.g(th, true);
                    }
                    nm.h3(new tu(to8Var, j2, (byte) 27));
                }
            });
        }
    }
}
