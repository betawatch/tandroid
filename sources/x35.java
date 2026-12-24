// default package

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x35 {
    public static volatile x35 n;
    public static final pl2 o = new pl2((byte) 2);
    public final y35 b;
    public t35 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final o11 l;
    public volatile boolean m;
    public final qv3 a = new qv3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final dp4 k = new dp4(this, 19);

    public x35() {
        String str;
        o11 o11Var = new o11();
        o11Var.a = -1L;
        o11Var.b = -4611686018427387904L;
        this.l = o11Var;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            tk4.g(e, true);
            str = null;
        }
        this.b = new y35(new ud7(a.b), new s35(xo6.M0(2131754252, null), xo6.M0(2131754245, null), xo6.M0(2131754240, null), xo6.M0(2131748827, null), o), str);
    }

    public static x35 a() {
        x35 x35Var;
        x35 x35Var2 = n;
        if (x35Var2 != null) {
            return x35Var2;
        }
        synchronized (x35.class) {
            x35Var = n;
            if (x35Var == null) {
                x35Var = new x35();
                n = x35Var;
            }
        }
        return x35Var;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            v93 v93Var = new v93(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, v93Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, v93Var);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(w35 w35Var) {
        this.c.remove(w35Var);
    }

    public final void d(int i, int i2) {
        if (i2 != 0) {
            Integer valueOf = Integer.valueOf(i2);
            ArrayList arrayList = this.h;
            if (!arrayList.contains(valueOf)) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        this.g = Math.max(this.g, i);
        if (this.f) {
            return;
        }
        e();
    }

    public final void e() {
        int i = this.g;
        if (i < 0) {
            return;
        }
        this.g = -1;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        arrayList.clear();
        this.f = true;
        this.a.postRunnable(new fl7((Object) this, i, (Object) this.d, this.c.toArray(new w35[0]), (Object) iArr, (byte) 15));
    }
}
