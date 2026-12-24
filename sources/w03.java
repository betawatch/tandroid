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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class w03 implements v03, y03 {
    public static w03 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public w03(w03 w03Var) {
        ClipData clipData = (ClipData) w03Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = w03Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            wo6.j("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            wo6.j("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = w03Var.d;
        this.e = (Uri) w03Var.e;
        this.f = (Bundle) w03Var.f;
    }

    public static synchronized w03 g(Context context) {
        w03 w03Var;
        synchronized (w03.class) {
            w03Var = g;
            if (w03Var == null) {
                w03Var = new w03(context);
                g = w03Var;
            }
        }
        return w03Var;
    }

    @Override // y03
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // y03
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // v03
    public final z03 build() {
        return new z03(new w03(this));
    }

    @Override // v03
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v03
    public final void d(int i) {
        this.d = i;
    }

    @Override // y03
    public final ContentInfo e() {
        return null;
    }

    @Override // y03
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
            nz7 nz7Var = (nz7) it.next();
            if (nz7Var.a.get() == null) {
                copyOnWriteArrayList.remove(nz7Var);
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
                nz7 nz7Var2 = (nz7) it2.next();
                nz7Var2.b.execute(new j57(nz7Var2, (byte) 19));
            }
        }
    }

    @Override // v03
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
                return y50.k(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public w03(Context context) {
        Executor a = lg0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new ar7(this, context, (byte) 16));
    }

    public /* synthetic */ w03() {
    }
}
