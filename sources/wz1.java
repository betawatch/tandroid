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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wz1 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ wz1(ncf ncfVar, pib pibVar, String str) {
        this.a = (byte) 9;
        this.b = ncfVar;
        this.c = pibVar;
        this.d = str;
    }

    private final void a() {
        ef9 ef9Var;
        dqd dqdVar = (dqd) this.b;
        HashMap hashMap = dqdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ef9Var = (ef9) dqdVar.c.D.get(str);
        }
        if (ef9Var != null) {
            ef9Var.o((String) this.d);
        } else {
            kqd.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ll2 ll2Var = (ll2) this.c;
        Intent intent = ll2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = ll2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ll2Var.a;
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
        u.addOnCompleteListener(oq3.e, new u59((CountDownLatch) this.d, (byte) 29));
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
        pib pibVar = (pib) this.c;
        bxe bxeVar = bxe.b;
        String str2 = (String) this.d;
        myd mydVar = (myd) pibVar.b;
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
                qf6 a = s5e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    w23 w23Var = xo2.a;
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
        pibVar.c = w3fVar;
        ncfVar.c.a(pibVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ef9 ef9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((yz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                bh9 bh9Var = (bh9) this.d;
                a90 a90Var = (a90) this.b;
                bh9Var.b(a90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) bh9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(bh9Var.b, bh9Var.a()) * (60000.0d / bh9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + a90Var.b;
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
                    obj = ((pq4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new ov4(this.c, obj, (byte) 10));
                return;
            case 3:
                zpa zpaVar = (zpa) this.d;
                zpaVar.d.c.remove((String) this.b);
                cj9 cj9Var = (cj9) this.c;
                if (cj9Var.a instanceof u3) {
                    return;
                }
                try {
                    cj9Var.get();
                    return;
                } catch (Exception e) {
                    zpaVar.c.l(e);
                    return;
                }
            case 4:
                y66 y66Var = (y66) this.b;
                uj8 uj8Var = (uj8) this.d;
                if (uj8Var.a > 0) {
                    Bundle bundle = (Bundle) uj8Var.c;
                    y66Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (uj8Var.a >= 2) {
                    y66Var.onStart();
                }
                if (uj8Var.a >= 3) {
                    y66Var.onResume();
                }
                if (uj8Var.a >= 4) {
                    y66Var.onStop();
                }
                if (uj8Var.a >= 5) {
                    y66Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*si0*/.c((u59) this.c, (ah0) this.d);
                return;
            case 7:
                super/*si0*/.a((iv2) this.c, (jv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((fsf) this.b).I) {
                    ef9Var = (ef9) ((fsf) this.b).I.get((String) this.c);
                }
                if (ef9Var != null) {
                    ef9Var.o((String) this.d);
                    return;
                } else {
                    fsf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ wz1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ wz1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ wz1() {
        this.a = (byte) 2;
    }
}
