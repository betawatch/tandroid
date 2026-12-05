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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wz1 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ wz1(cef cefVar, dkb dkbVar, String str) {
        this.a = (byte) 9;
        this.b = cefVar;
        this.c = dkbVar;
        this.d = str;
    }

    private final void a() {
        kg9 kg9Var;
        trd trdVar = (trd) this.b;
        HashMap hashMap = trdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            kg9Var = (kg9) trdVar.c.D.get(str);
        }
        if (kg9Var != null) {
            kg9Var.o((String) this.d);
        } else {
            asd.H.b("Discarded message for unknown namespace '%s'", str);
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
            etf t = etf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new aof(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(pq3.e, new hkd(this.d, (byte) 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        gsf gsfVar;
        cef cefVar = (cef) this.b;
        dkb dkbVar = (dkb) this.c;
        sye syeVar = sye.b;
        String str2 = (String) this.d;
        c0e c0eVar = (c0e) dkbVar.b;
        c0eVar.c = syeVar;
        m9f m9fVar = (m9f) c0eVar.b;
        if (m9fVar != null) {
            str = m9fVar.d;
            int i = d6e.a;
            if (str != null) {
            }
        }
        str = "NA";
        n5f n5fVar = new n5f();
        n5fVar.a = cefVar.a;
        n5fVar.b = cefVar.b;
        synchronized (cef.class) {
            gsfVar = cef.j;
            if (gsfVar == null) {
                cg6 a = i7e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    w23 w23Var = yo2.a;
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
                qff qffVar = ckf.f;
                gsfVar = i3 == 0 ? gsf.r : new gsf(i3, objArr);
                cef.j = gsfVar;
            }
        }
        n5fVar.k = gsfVar;
        n5fVar.g = Boolean.TRUE;
        n5fVar.d = str;
        n5fVar.c = str2;
        n5fVar.e = cefVar.f.isSuccessful() ? (String) cefVar.f.getResult() : cefVar.d.a();
        n5fVar.i = 10;
        n5fVar.j = Integer.valueOf(cefVar.h);
        dkbVar.c = n5fVar;
        cefVar.c.a(dkbVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        kg9 kg9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((yz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                ii9 ii9Var = (ii9) this.d;
                b90 b90Var = (b90) this.b;
                ii9Var.b(b90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) ii9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(ii9Var.b, ii9Var.a()) * (60000.0d / ii9Var.a));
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
                    obj = ((zq4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new yv4(this.c, obj, (byte) 10));
                return;
            case 3:
                hra hraVar = (hra) this.d;
                hraVar.d.c.remove((String) this.b);
                jk9 jk9Var = (jk9) this.c;
                if (jk9Var.a instanceof u3) {
                    return;
                }
                try {
                    jk9Var.get();
                    return;
                } catch (Exception e) {
                    hraVar.c.l(e);
                    return;
                }
            case 4:
                j76 j76Var = (j76) this.b;
                cl8 cl8Var = (cl8) this.d;
                if (cl8Var.a > 0) {
                    Bundle bundle = (Bundle) cl8Var.c;
                    j76Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (cl8Var.a >= 2) {
                    j76Var.onStart();
                }
                if (cl8Var.a >= 3) {
                    j76Var.onResume();
                }
                if (cl8Var.a >= 4) {
                    j76Var.onStop();
                }
                if (cl8Var.a >= 5) {
                    j76Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*ti0*/.c((ct8) this.c, (bh0) this.d);
                return;
            case 7:
                super/*ti0*/.a((iv2) this.c, (jv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((utf) this.b).I) {
                    kg9Var = (kg9) ((utf) this.b).I.get((String) this.c);
                }
                if (kg9Var != null) {
                    kg9Var.o((String) this.d);
                    return;
                } else {
                    utf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
