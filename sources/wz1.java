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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wz1 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ wz1(a7i a7iVar, ul9 ul9Var, String str) {
        this.a = (byte) 9;
        this.b = a7iVar;
        this.c = ul9Var;
        this.d = str;
    }

    private final void a() {
        sj9 sj9Var;
        skg skgVar = (skg) this.b;
        HashMap hashMap = skgVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            sj9Var = (sj9) skgVar.c.D.get(str);
        }
        if (sj9Var != null) {
            sj9Var.o((String) this.d);
        } else {
            alg.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ql2 ql2Var = (ql2) this.c;
        Intent intent = ql2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = ql2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ql2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            cmi t = cmi.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new ygi(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(ds3.e, new q8b(this.d, (byte) 19));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        eli eliVar;
        a7i a7iVar = (a7i) this.b;
        ul9 ul9Var = (ul9) this.c;
        prh prhVar = prh.b;
        String str2 = (String) this.d;
        sbg sbgVar = (sbg) ul9Var.b;
        sbgVar.c = prhVar;
        k2i k2iVar = (k2i) sbgVar.b;
        if (k2iVar != null) {
            str = k2iVar.d;
            int i = ezg.a;
            if (str != null) {
            }
        }
        str = "NA";
        odf odfVar = new odf();
        odfVar.a = a7iVar.a;
        odfVar.b = a7iVar.b;
        synchronized (a7i.class) {
            eliVar = a7i.j;
            if (eliVar == null) {
                hj6 a = mgh.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    r75 r75Var = ep2.a;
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
                o8i o8iVar = zci.f;
                eliVar = i3 == 0 ? eli.r : new eli(i3, objArr);
                a7i.j = eliVar;
            }
        }
        odfVar.e = eliVar;
        odfVar.h = Boolean.TRUE;
        odfVar.d = str;
        odfVar.c = str2;
        odfVar.f = a7iVar.f.isSuccessful() ? (String) a7iVar.f.getResult() : a7iVar.d.a();
        odfVar.j = 10;
        odfVar.k = Integer.valueOf(a7iVar.h);
        ul9Var.c = odfVar;
        a7iVar.c.a(ul9Var);
    }

    @Override // java.lang.Runnable
    public final void run() {
        sj9 sj9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((yz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                ql9 ql9Var = (ql9) this.d;
                fa0 fa0Var = (fa0) this.b;
                ql9Var.b(fa0Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) ql9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(ql9Var.b, ql9Var.a()) * (60000.0d / ql9Var.a));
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
                    obj = ((rs4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new ay4(this.c, obj, (byte) 10));
                return;
            case 3:
                rta rtaVar = (rta) this.d;
                rtaVar.d.c.remove((String) this.b);
                mn9 mn9Var = (mn9) this.c;
                if (mn9Var.a instanceof u3) {
                    return;
                }
                try {
                    mn9Var.get();
                    return;
                } catch (Exception e) {
                    rtaVar.c.l(e);
                    return;
                }
            case 4:
                ba6 ba6Var = (ba6) this.b;
                so8 so8Var = (so8) this.d;
                if (so8Var.a > 0) {
                    Bundle bundle = (Bundle) so8Var.c;
                    ba6Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (so8Var.a >= 2) {
                    ba6Var.onStart();
                }
                if (so8Var.a >= 3) {
                    ba6Var.onResume();
                }
                if (so8Var.a >= 4) {
                    ba6Var.onStop();
                }
                if (so8Var.a >= 5) {
                    ba6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*uj0*/.c((h39) this.c, (ag0) this.d);
                return;
            case 7:
                super/*uj0*/.a((mv2) this.c, (nv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((smi) this.b).I) {
                    sj9Var = (sj9) ((smi) this.b).I.get((String) this.c);
                }
                if (sj9Var != null) {
                    sj9Var.o((String) this.d);
                    return;
                } else {
                    smi.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
