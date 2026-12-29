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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wx2 implements vx2, yx2 {
    public static wx2 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public wx2(wx2 wx2Var) {
        ClipData clipData = (ClipData) wx2Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = wx2Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            ej6.j("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            ej6.j("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = wx2Var.d;
        this.e = (Uri) wx2Var.e;
        this.f = (Bundle) wx2Var.f;
    }

    public static synchronized wx2 g(Context context) {
        wx2 wx2Var;
        synchronized (wx2.class) {
            wx2Var = g;
            if (wx2Var == null) {
                wx2Var = new wx2(context);
                g = wx2Var;
            }
        }
        return wx2Var;
    }

    @Override // yx2
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // yx2
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // vx2
    public final zx2 build() {
        return new zx2(new wx2(this));
    }

    @Override // vx2
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vx2
    public final void d(int i) {
        this.d = i;
    }

    @Override // yx2
    public final ContentInfo e() {
        return null;
    }

    @Override // yx2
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
            jt7 jt7Var = (jt7) it.next();
            if (jt7Var.a.get() == null) {
                copyOnWriteArrayList.remove(jt7Var);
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
                jt7 jt7Var2 = (jt7) it2.next();
                jt7Var2.b.execute(new yv6(jt7Var2, (byte) 23));
            }
        }
    }

    @Override // vx2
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
                return h50.k(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public wx2(Context context) {
        Executor a = pf0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new fk7(this, context, (byte) 18));
    }

    public /* synthetic */ wx2() {
    }
}
