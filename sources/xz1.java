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
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class xz1 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ xz1(ncf ncfVar, qib qibVar, String str) {
        this.a = (byte) 9;
        this.b = ncfVar;
        this.c = qibVar;
        this.d = str;
    }

    private final void a() {
        ff9 ff9Var;
        dqd dqdVar = (dqd) this.b;
        HashMap hashMap = dqdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ff9Var = (ff9) dqdVar.c.D.get(str);
        }
        if (ff9Var != null) {
            ff9Var.o((String) this.d);
        } else {
            kqd.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ml2 ml2Var = (ml2) this.c;
        Intent intent = ml2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = ml2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ml2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            prf t = prf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new lmf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(pq3.e, new v59((CountDownLatch) this.d, (byte) 29));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        rqf rqfVar;
        ncf ncfVar = (ncf) this.b;
        qib qibVar = (qib) this.c;
        bxe bxeVar = bxe.b;
        String str2 = (String) this.d;
        myd mydVar = (myd) qibVar.b;
        mydVar.c = bxeVar;
        w7f w7fVar = (w7f) mydVar.b;
        if (w7fVar != null) {
            str = w7fVar.d;
            int i = n4e.a;
            if (str != null) {
            }
        }
        str = "NA";
        w3f w3fVar = new w3f();
        w3fVar.a = ncfVar.a;
        w3fVar.b = ncfVar.b;
        synchronized (ncf.class) {
            rqfVar = ncf.j;
            if (rqfVar == null) {
                sf6 a = s5e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    x23 x23Var = yo2.a;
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
                bef befVar = nif.f;
                rqfVar = i3 == 0 ? rqf.r : new rqf(i3, objArr);
                ncf.j = rqfVar;
            }
        }
        w3fVar.k = rqfVar;
        w3fVar.g = Boolean.TRUE;
        w3fVar.d = str;
        w3fVar.c = str2;
        w3fVar.e = ncfVar.f.isSuccessful() ? (String) ncfVar.f.getResult() : ncfVar.d.a();
        w3fVar.i = 10;
        w3fVar.j = Integer.valueOf(ncfVar.h);
        qibVar.c = w3fVar;
        ncfVar.c.a(qibVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ff9 ff9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((zz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                ch9 ch9Var = (ch9) this.d;
                b90 b90Var = (b90) this.b;
                ch9Var.b(b90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) ch9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(ch9Var.b, ch9Var.a()) * (60000.0d / ch9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + b90Var.b;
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
                    obj = ((rq4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new qv4(this.c, obj, (byte) 10));
                return;
            case 3:
                aqa aqaVar = (aqa) this.d;
                aqaVar.d.c.remove((String) this.b);
                dj9 dj9Var = (dj9) this.c;
                if (dj9Var.a instanceof u3) {
                    return;
                }
                try {
                    dj9Var.get();
                    return;
                } catch (Exception e) {
                    aqaVar.c.l(e);
                    return;
                }
            case 4:
                a76 a76Var = (a76) this.b;
                vj8 vj8Var = (vj8) this.d;
                if (vj8Var.a > 0) {
                    Bundle bundle = (Bundle) vj8Var.c;
                    a76Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (vj8Var.a >= 2) {
                    a76Var.onStart();
                }
                if (vj8Var.a >= 3) {
                    a76Var.onResume();
                }
                if (vj8Var.a >= 4) {
                    a76Var.onStop();
                }
                if (vj8Var.a >= 5) {
                    a76Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*ti0*/.c((v59) this.c, (bh0) this.d);
                return;
            case 7:
                super/*ti0*/.a((jv2) this.c, (kv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((fsf) this.b).I) {
                    ff9Var = (ff9) ((fsf) this.b).I.get((String) this.c);
                }
                if (ff9Var != null) {
                    ff9Var.o((String) this.d);
                    return;
                } else {
                    fsf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ xz1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ xz1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ xz1() {
        this.a = (byte) 2;
    }
}
