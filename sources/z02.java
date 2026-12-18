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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class z02 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ z02(grf grfVar, iga igaVar, String str) {
        this.a = (byte) 9;
        this.b = grfVar;
        this.c = igaVar;
        this.d = str;
    }

    private final void a() {
        tp9 tp9Var;
        v4e v4eVar = (v4e) this.b;
        HashMap hashMap = v4eVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            tp9Var = (tp9) v4eVar.c.D.get(str);
        }
        if (tp9Var != null) {
            tp9Var.o((String) this.d);
        } else {
            c5e.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        jn2 jn2Var = (jn2) this.c;
        Intent intent = jn2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = jn2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = jn2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            i6g t = i6g.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new e1g(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(cu3.e, new zzb(this.d, (byte) 15));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        k5g k5gVar;
        grf grfVar = (grf) this.b;
        iga igaVar = (iga) this.c;
        vbf vbfVar = vbf.b;
        String str2 = (String) this.d;
        r2e r2eVar = (r2e) igaVar.b;
        r2eVar.c = vbfVar;
        pmf pmfVar = (pmf) r2eVar.b;
        if (pmfVar != null) {
            str = pmfVar.d;
            int i = gje.a;
            if (str != null) {
            }
        }
        str = "NA";
        qif qifVar = new qif();
        qifVar.a = grfVar.a;
        qifVar.b = grfVar.b;
        synchronized (grf.class) {
            k5gVar = grf.j;
            if (k5gVar == null) {
                qn6 a = nze.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    pa5 pa5Var = xq2.a;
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
                tsf tsfVar = fxf.f;
                k5gVar = i3 == 0 ? k5g.r : new k5g(i3, objArr);
                grf.j = k5gVar;
            }
        }
        qifVar.k = k5gVar;
        qifVar.g = Boolean.TRUE;
        qifVar.d = str;
        qifVar.c = str2;
        qifVar.e = grfVar.f.isSuccessful() ? (String) grfVar.f.getResult() : grfVar.d.a();
        qifVar.i = 10;
        qifVar.j = Integer.valueOf(grfVar.h);
        igaVar.c = qifVar;
        grfVar.c.a(igaVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        tp9 tp9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((b12) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                sr9 sr9Var = (sr9) this.d;
                x90 x90Var = (x90) this.b;
                sr9Var.b(x90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) sr9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(sr9Var.b, sr9Var.a()) * (60000.0d / sr9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + x90Var.b;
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
                    obj = ((rv4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new a15(this.c, obj, (byte) 10));
                return;
            case 3:
                q1b q1bVar = (q1b) this.d;
                q1bVar.d.c.remove((String) this.b);
                nt9 nt9Var = (nt9) this.c;
                if (nt9Var.a instanceof u3) {
                    return;
                }
                try {
                    nt9Var.get();
                    return;
                } catch (Exception e) {
                    q1bVar.c.l(e);
                    return;
                }
            case 4:
                ye6 ye6Var = (ye6) this.b;
                cu8 cu8Var = (cu8) this.d;
                if (cu8Var.a > 0) {
                    Bundle bundle = (Bundle) cu8Var.c;
                    ye6Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (cu8Var.a >= 2) {
                    ye6Var.onStart();
                }
                if (cu8Var.a >= 3) {
                    ye6Var.onResume();
                }
                if (cu8Var.a >= 4) {
                    ye6Var.onStop();
                }
                if (cu8Var.a >= 5) {
                    ye6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*qj0*/.c((d99) this.c, (xh0) this.d);
                return;
            case 7:
                super/*qj0*/.a((ix2) this.c, (jx2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((y6g) this.b).I) {
                    tp9Var = (tp9) ((y6g) this.b).I.get((String) this.c);
                }
                if (tp9Var != null) {
                    tp9Var.o((String) this.d);
                    return;
                } else {
                    y6g.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ z02(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ z02(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ z02() {
        this.a = (byte) 2;
    }
}
