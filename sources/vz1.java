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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vz1 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ vz1(h3i h3iVar, uyh uyhVar, String str) {
        this.a = (byte) 9;
        this.b = h3iVar;
        this.c = uyhVar;
        this.d = str;
    }

    private final void a() {
        ai9 ai9Var;
        ygg yggVar = (ygg) this.b;
        HashMap hashMap = yggVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ai9Var = (ai9) yggVar.c.D.get(str);
        }
        if (ai9Var != null) {
            ai9Var.o((String) this.d);
        } else {
            ghg.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        pl2 pl2Var = (pl2) this.c;
        Intent intent = pl2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = pl2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = pl2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            iii t = iii.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new edi(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(cs3.e, new x6b(this.d, (byte) 19));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        khi khiVar;
        h3i h3iVar = (h3i) this.b;
        uyh uyhVar = (uyh) this.c;
        vnh vnhVar = vnh.b;
        String str2 = (String) this.d;
        y7g y7gVar = (y7g) uyhVar.a;
        y7gVar.c = vnhVar;
        qyh qyhVar = (qyh) y7gVar.b;
        if (qyhVar != null) {
            str = qyhVar.d;
            int i = jvg.a;
            if (str != null) {
            }
        }
        str = "NA";
        quh quhVar = new quh();
        quhVar.a = h3iVar.a;
        quhVar.b = h3iVar.b;
        synchronized (h3i.class) {
            khiVar = h3i.j;
            if (khiVar == null) {
                mi6 a = ddh.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    q75 q75Var = dp2.a;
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
                v4i v4iVar = g9i.f;
                khiVar = i3 == 0 ? khi.r : new khi(i3, objArr);
                h3i.j = khiVar;
            }
        }
        quhVar.k = khiVar;
        quhVar.g = Boolean.TRUE;
        quhVar.d = str;
        quhVar.c = str2;
        quhVar.e = h3iVar.f.isSuccessful() ? (String) h3iVar.f.getResult() : h3iVar.d.a();
        quhVar.i = 10;
        quhVar.j = Integer.valueOf(h3iVar.h);
        uyhVar.b = quhVar;
        h3iVar.c.a(uyhVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai9 ai9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((xz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                yj9 yj9Var = (yj9) this.d;
                fa0 fa0Var = (fa0) this.b;
                yj9Var.b(fa0Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) yj9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(yj9Var.b, yj9Var.a()) * (60000.0d / yj9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + fa0Var.b;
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
                    obj = ((qs4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new zx4(this.c, obj, (byte) 10));
                return;
            case 3:
                yra yraVar = (yra) this.d;
                yraVar.d.c.remove((String) this.b);
                tl9 tl9Var = (tl9) this.c;
                if (tl9Var.a instanceof u3) {
                    return;
                }
                try {
                    tl9Var.get();
                    return;
                } catch (Exception e) {
                    yraVar.c.l(e);
                    return;
                }
            case 4:
                x96 x96Var = (x96) this.b;
                an8 an8Var = (an8) this.d;
                if (an8Var.a > 0) {
                    Bundle bundle = (Bundle) an8Var.c;
                    x96Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (an8Var.a >= 2) {
                    x96Var.onStart();
                }
                if (an8Var.a >= 3) {
                    x96Var.onResume();
                }
                if (an8Var.a >= 4) {
                    x96Var.onStop();
                }
                if (an8Var.a >= 5) {
                    x96Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*uj0*/.c((q19) this.c, (ag0) this.d);
                return;
            case 7:
                super/*uj0*/.a((lv2) this.c, (mv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((yii) this.b).I) {
                    ai9Var = (ai9) ((yii) this.b).I.get((String) this.c);
                }
                if (ai9Var != null) {
                    ai9Var.o((String) this.d);
                    return;
                } else {
                    yii.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ vz1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ vz1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ vz1() {
        this.a = (byte) 2;
    }
}
