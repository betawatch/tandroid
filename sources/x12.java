// default package

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x12 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ x12(ttf ttfVar, s8b s8bVar, String str) {
        this.a = (byte) 9;
        this.b = ttfVar;
        this.c = s8bVar;
        this.d = str;
    }

    private final void a() {
        lr9 lr9Var;
        k7e k7eVar = (k7e) this.b;
        HashMap hashMap = k7eVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            lr9Var = (lr9) k7eVar.c.D.get(str);
        }
        if (lr9Var != null) {
            lr9Var.o((String) this.d);
        } else {
            r7e.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        mo2 mo2Var = (mo2) this.c;
        Intent intent = mo2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = mo2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = mo2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            u8g t = u8g.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new q3g(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(jv3.e, new jxd(this.d, (byte) 5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        w7g w7gVar;
        ttf ttfVar = (ttf) this.b;
        s8b s8bVar = (s8b) this.c;
        ief iefVar = ief.b;
        String str2 = (String) this.d;
        g5e g5eVar = (g5e) s8bVar.b;
        g5eVar.c = iefVar;
        cpf cpfVar = (cpf) g5eVar.b;
        if (cpfVar != null) {
            str = cpfVar.d;
            int i = wle.a;
            if (str != null) {
            }
        }
        str = "NA";
        dlf dlfVar = new dlf();
        dlfVar.a = ttfVar.a;
        dlfVar.b = ttfVar.b;
        synchronized (ttf.class) {
            w7gVar = ttf.j;
            if (w7gVar == null) {
                zo6 a = b2f.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = as2.a;
                    String languageTag = locale.toLanguageTag();
                    languageTag.getClass();
                    int i4 = i3 + 1;
                    int length = objArr.length;
                    if (length < i4) {
                        int i5 = length + (length >> 1) + 1;
                        if (i5 < i4) {
                            i5 = Integer.highestOneBit(i3) << 1;
                        }
                        if (i5 < 0) {
                            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        objArr = Arrays.copyOf(objArr, i5);
                    }
                    objArr[i3] = languageTag;
                    i2++;
                    i3 = i4;
                }
                gvf gvfVar = szf.f;
                w7gVar = i3 == 0 ? w7g.r : new w7g(i3, objArr);
                ttf.j = w7gVar;
            }
        }
        dlfVar.k = w7gVar;
        dlfVar.g = Boolean.TRUE;
        dlfVar.d = str;
        dlfVar.c = str2;
        dlfVar.e = ttfVar.f.isSuccessful() ? (String) ttfVar.f.getResult() : ttfVar.d.a();
        dlfVar.i = 10;
        dlfVar.j = Integer.valueOf(ttfVar.h);
        s8bVar.c = dlfVar;
        ttfVar.c.a(s8bVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        lr9 lr9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((z12) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                kt9 kt9Var = (kt9) this.d;
                xa0 xa0Var = (xa0) this.b;
                kt9Var.b(xa0Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) kt9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(kt9Var.b, kt9Var.a()) * (60000.0d / kt9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + xa0Var.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                try {
                    Thread.sleep((long) min);
                    return;
                } catch (InterruptedException unused) {
                    return;
                }
            case 2:
                try {
                    obj = ((vw4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new f25(this.c, obj, (byte) 10));
                return;
            case 3:
                e3b e3bVar = (e3b) this.d;
                e3bVar.d.c.remove((String) this.b);
                ev9 ev9Var = (ev9) this.c;
                if (ev9Var.a instanceof u3) {
                    return;
                }
                try {
                    ev9Var.get();
                    return;
                } catch (Exception e) {
                    e3bVar.c.l(e);
                    return;
                }
            case 4:
                hg6 hg6Var = (hg6) this.b;
                ov8 ov8Var = (ov8) this.d;
                if (ov8Var.a > 0) {
                    Bundle bundle = (Bundle) ov8Var.c;
                    hg6Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (ov8Var.a >= 2) {
                    hg6Var.onStart();
                }
                if (ov8Var.a >= 3) {
                    hg6Var.onResume();
                }
                if (ov8Var.a >= 4) {
                    hg6Var.onStop();
                }
                if (ov8Var.a >= 5) {
                    hg6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*qk0*/.c((r39) this.c, (wg0) this.d);
                return;
            case 7:
                super/*qk0*/.a((ly2) this.c, (my2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((k9g) this.b).I) {
                    lr9Var = (lr9) ((k9g) this.b).I.get((String) this.c);
                }
                if (lr9Var != null) {
                    lr9Var.o((String) this.d);
                    return;
                } else {
                    k9g.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ x12(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ x12(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ x12() {
        this.a = (byte) 2;
    }
}
