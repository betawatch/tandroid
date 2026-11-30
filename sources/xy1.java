// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xy1 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ xy1(laf lafVar, ylc ylcVar, String str) {
        this.a = (byte) 10;
        this.b = lafVar;
        this.c = ylcVar;
        this.d = str;
    }

    private final void a() {
        kd9 kd9Var;
        znd zndVar = (znd) this.b;
        HashMap hashMap = zndVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            kd9Var = (kd9) zndVar.c.D.get(str);
        }
        if (kd9Var != null) {
            kd9Var.o((String) this.d);
        } else {
            god.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        fk2 fk2Var = (fk2) this.c;
        Intent intent = fk2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        boolean isEmpty = TextUtils.isEmpty(stringExtra);
        byte b = 0;
        if (isEmpty) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = fk2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = fk2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            npf t = npf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new jkf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(ap3.e, new a8e((CountDownLatch) this.d, b));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        pof pofVar;
        laf lafVar = (laf) this.b;
        ylc ylcVar = (ylc) this.c;
        bve bveVar = bve.b;
        String str2 = (String) this.d;
        jwd jwdVar = (jwd) ylcVar.b;
        jwdVar.c = bveVar;
        v5f v5fVar = (v5f) jwdVar.b;
        if (v5fVar != null) {
            str = v5fVar.d;
            int i = l2e.a;
            if (str != null) {
            }
        }
        str = "NA";
        w1f w1fVar = new w1f();
        w1fVar.a = lafVar.a;
        w1fVar.b = lafVar.b;
        synchronized (laf.class) {
            pofVar = laf.j;
            if (pofVar == null) {
                zd6 a = j3e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = sn2.a;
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
                zbf zbfVar = lgf.f;
                pofVar = i3 == 0 ? pof.r : new pof(i3, objArr);
                laf.j = pofVar;
            }
        }
        w1fVar.k = pofVar;
        w1fVar.g = Boolean.TRUE;
        w1fVar.d = str;
        w1fVar.c = str2;
        w1fVar.e = lafVar.f.isSuccessful() ? (String) lafVar.f.getResult() : lafVar.d.a();
        w1fVar.i = 10;
        w1fVar.j = Integer.valueOf(lafVar.h);
        ylcVar.c = w1fVar;
        lafVar.c.a(ylcVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        kd9 kd9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((zy1) this.d).K((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                if9 if9Var = (if9) this.d;
                d80 d80Var = (d80) this.b;
                if9Var.b(d80Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) if9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(if9Var.b, if9Var.a()) * (60000.0d / if9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + d80Var.b;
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
                    obj = ((ap4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new zt4(this.c, obj, (byte) 10));
                return;
            case 3:
                doa doaVar = (doa) this.d;
                doaVar.d.c.remove((String) this.b);
                jh9 jh9Var = (jh9) this.c;
                if (jh9Var.a instanceof u3) {
                    return;
                }
                try {
                    jh9Var.get();
                    return;
                } catch (Exception e) {
                    doaVar.c.l(e);
                    return;
                }
            case 4:
                h6d.h((View) this.b, (gbb) this.c);
                ((ValueAnimator) this.d).start();
                return;
            case 5:
                h56 h56Var = (h56) this.b;
                zh8 zh8Var = (zh8) this.d;
                if (zh8Var.a > 0) {
                    Bundle bundle = (Bundle) zh8Var.c;
                    h56Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (zh8Var.a >= 2) {
                    h56Var.onStart();
                }
                if (zh8Var.a >= 3) {
                    h56Var.onResume();
                }
                if (zh8Var.a >= 4) {
                    h56Var.onStop();
                }
                if (zh8Var.a >= 5) {
                    h56Var.onDestroy();
                    return;
                }
                return;
            case 6:
                a();
                return;
            case 7:
                super/*vh0*/.c((d39) this.c, (tg0) this.d);
                return;
            case 8:
                super/*vh0*/.a((vt2) this.c, (wt2) this.d);
                return;
            case 9:
                b();
                return;
            case 10:
                c();
                return;
            default:
                synchronized (((dqf) this.b).I) {
                    kd9Var = (kd9) ((dqf) this.b).I.get((String) this.c);
                }
                if (kd9Var != null) {
                    kd9Var.o((String) this.d);
                    return;
                } else {
                    dqf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ xy1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ xy1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ xy1() {
        this.a = (byte) 2;
    }

    public xy1(View view, l6d l6dVar, gbb gbbVar, ValueAnimator valueAnimator) {
        this.a = (byte) 4;
        this.b = view;
        this.c = gbbVar;
        this.d = valueAnimator;
    }
}
