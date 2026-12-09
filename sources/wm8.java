// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class wm8 {
    public static er3 a;
    public static final hx4 b = new hx4(25165824, (byte) 2);
    public static final bv4 c = new bv4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final pa7 pa7Var, Runnable runnable) {
        TLRPC.Document F0 = pa7Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (xi7.s1(i).n4.G0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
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
            final TLRPC.Message message = pa7Var.k;
            final String language = kh6.D0().y.getLanguage();
            final float f = bm.p;
            er3 er3Var = a;
            if (er3Var == null) {
                er3Var = new er3("pkpass", true);
                a = er3Var;
            }
            er3Var.postRunnable(new Runnable() { // from class: vm8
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
                    rm8 rm8Var = null;
                    if (message2 != null && !TextUtils.isEmpty(message2.attachPath)) {
                        file = new File(message2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        hf4.H(i2);
                        File O = hf4.O(message2, false, true);
                        if (O != null && O.exists()) {
                            file = O;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        bm.f3(new id2(j2, i2, pa7Var));
                        return;
                    }
                    try {
                        rm8 e2 = ym8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        rm8Var = e2;
                    } catch (xm8 e3) {
                        mf4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        mf4.g(th, true);
                    }
                    bm.f3(new gu(rm8Var, j2, (byte) 26));
                }
            });
        }
    }
}
