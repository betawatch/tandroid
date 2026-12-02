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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class wz1 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ wz1(ocf ocfVar, qib qibVar, String str) {
        this.a = (byte) 9;
        this.b = ocfVar;
        this.c = qibVar;
        this.d = str;
    }

    private final void a() {
        ff9 ff9Var;
        eqd eqdVar = (eqd) this.b;
        HashMap hashMap = eqdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ff9Var = (ff9) eqdVar.c.D.get(str);
        }
        if (ff9Var != null) {
            ff9Var.o((String) this.d);
        } else {
            lqd.H.b("Discarded message for unknown namespace '%s'", str);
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
            qrf t = qrf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new mmf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(oq3.e, new v59((CountDownLatch) this.d, (byte) 29));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        sqf sqfVar;
        ocf ocfVar = (ocf) this.b;
        qib qibVar = (qib) this.c;
        cxe cxeVar = cxe.b;
        String str2 = (String) this.d;
        nyd nydVar = (nyd) qibVar.b;
        nydVar.c = cxeVar;
        x7f x7fVar = (x7f) nydVar.b;
        if (x7fVar != null) {
            str = x7fVar.d;
            int i = o4e.a;
            if (str != null) {
            }
        }
        str = "NA";
        x3f x3fVar = new x3f();
        x3fVar.a = ocfVar.a;
        x3fVar.b = ocfVar.b;
        synchronized (ocf.class) {
            sqfVar = ocf.j;
            if (sqfVar == null) {
                rf6 a = t5e.a(Resources.getSystem().getConfiguration());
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
                cef cefVar = oif.f;
                sqfVar = i3 == 0 ? sqf.r : new sqf(i3, objArr);
                ocf.j = sqfVar;
            }
        }
        x3fVar.k = sqfVar;
        x3fVar.g = Boolean.TRUE;
        x3fVar.d = str;
        x3fVar.c = str2;
        x3fVar.e = ocfVar.f.isSuccessful() ? (String) ocfVar.f.getResult() : ocfVar.d.a();
        x3fVar.i = 10;
        x3fVar.j = Integer.valueOf(ocfVar.h);
        qibVar.c = x3fVar;
        ocfVar.c.a(qibVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ff9 ff9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((yz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                ch9 ch9Var = (ch9) this.d;
                a90 a90Var = (a90) this.b;
                ch9Var.b(a90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) ch9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(ch9Var.b, ch9Var.a()) * (60000.0d / ch9Var.a));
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
                    obj = ((qq4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new pv4(this.c, obj, (byte) 10));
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
                z66 z66Var = (z66) this.b;
                vj8 vj8Var = (vj8) this.d;
                if (vj8Var.a > 0) {
                    Bundle bundle = (Bundle) vj8Var.c;
                    z66Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (vj8Var.a >= 2) {
                    z66Var.onStart();
                }
                if (vj8Var.a >= 3) {
                    z66Var.onResume();
                }
                if (vj8Var.a >= 4) {
                    z66Var.onStop();
                }
                if (vj8Var.a >= 5) {
                    z66Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*si0*/.c((v59) this.c, (ah0) this.d);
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
                synchronized (((gsf) this.b).I) {
                    ff9Var = (ff9) ((gsf) this.b).I.get((String) this.c);
                }
                if (ff9Var != null) {
                    ff9Var.o((String) this.d);
                    return;
                } else {
                    gsf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
