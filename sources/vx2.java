// default package

import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vx2 implements ux2, xx2 {
    public static vx2 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public vx2(vx2 vx2Var) {
        ClipData clipData = (ClipData) vx2Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = vx2Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            nf6.i("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            nf6.i("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = vx2Var.d;
        this.e = (Uri) vx2Var.e;
        this.f = (Bundle) vx2Var.f;
    }

    public static synchronized vx2 g(Context context) {
        vx2 vx2Var;
        synchronized (vx2.class) {
            vx2Var = g;
            if (vx2Var == null) {
                vx2Var = new vx2(context);
                g = vx2Var;
            }
        }
        return vx2Var;
    }

    @Override // xx2
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // xx2
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // ux2
    public final yx2 build() {
        return new yx2(new vx2(this));
    }

    @Override // ux2
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ux2
    public final void d(int i) {
        this.d = i;
    }

    @Override // xx2
    public final ContentInfo e() {
        return null;
    }

    @Override // xx2
    public final int f() {
        return this.c;
    }

    public final int h() {
        byte b;
        synchronized (this.f) {
            b = this.c;
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(int i) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.e;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            kp7 kp7Var = (kp7) it.next();
            if (kp7Var.a.get() == null) {
                copyOnWriteArrayList.remove(kp7Var);
            }
        }
        synchronized (this.f) {
            if (this.d && this.c == i) {
                return;
            }
            this.d = true;
            this.c = i;
            Iterator it2 = ((CopyOnWriteArrayList) this.e).iterator();
            while (it2.hasNext()) {
                kp7 kp7Var2 = (kp7) it2.next();
                kp7Var2.b.execute(new nf7(kp7Var2, (byte) 7));
            }
        }
    }

    @Override // ux2
    public final void setExtras(Bundle bundle) {
        this.f = bundle;
    }

    public final String toString() {
        String str;
        switch (this.a) {
            case 1:
                Uri uri = (Uri) this.e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.b).getDescription());
                sb.append(", source=");
                byte b = this.c;
                sb.append(b != 0 ? b != 1 ? b != 2 ? b != 3 ? b != 4 ? b != 5 ? String.valueOf((int) b) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                boolean z = this.d;
                sb.append(z ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(z ? 1 : 0));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return z00.k(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public vx2(Context context) {
        Executor a = oe0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new vc7(this, context, (byte) 28));
    }

    public /* synthetic */ vx2() {
    }
}
