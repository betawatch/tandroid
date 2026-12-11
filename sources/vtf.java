// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vtf implements qi9, OnSuccessListener {
    public static vtf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public vtf(byte b) {
        switch (b) {
            case 3:
                ho hoVar = new ho(true, true, true);
                this.d = hoVar;
                Paint paint = new Paint(1);
                hoVar.w(am.M(13.0f));
                hoVar.u(-1);
                hoVar.x(am.o());
                paint.setColor(vo2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new vh3(am.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new vh3(am.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized vtf t(Context context) {
        vtf vtfVar;
        synchronized (vtf.class) {
            vtfVar = e;
            if (vtfVar == null) {
                vtfVar = new vtf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new rx7("MessengerIpcClient"))));
                e = vtfVar;
            }
        }
        return vtfVar;
    }

    @Override // qi9
    public final void a() {
        q();
    }

    public final vtf b(gga ggaVar) {
        byte b;
        ggaVar.getClass();
        e26 e26Var = (e26) this.b;
        icd b2 = mcf.b(e26Var, ggaVar);
        jac jacVar = (jac) this.d;
        jq jqVar = (jq) jacVar.c;
        int i = jqVar.b + 1;
        jqVar.b = i;
        Object[] objArr = (Object[]) jqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            jqVar.c = Arrays.copyOf(objArr, i2);
            jqVar.d = Arrays.copyOf((int[]) jqVar.d, i2);
        }
        ((Object[]) jqVar.c)[i] = ggaVar;
        jacVar.h(b2.a);
        String str = (String) jacVar.f;
        int i3 = jacVar.b;
        while (true) {
            int r = jacVar.r(i3);
            b = 10;
            if (r == -1) {
                jacVar.b = r;
                break;
            }
            char charAt = str.charAt(r);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                jacVar.b = r;
                b = vyd.a(charAt);
                break;
            }
            i3 = r + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new vtf(e26Var, b2, jacVar, ggaVar) : ((icd) this.c) == b2 ? this : new vtf(e26Var, b2, jacVar, ggaVar);
        }
        jac.m(jacVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int c(gga ggaVar) {
        e26 e26Var = (e26) this.b;
        jac jacVar = (jac) this.d;
        ggaVar.getClass();
        icd icdVar = (icd) this.c;
        int ordinal = icdVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean u = jacVar.u();
            if (jacVar.e()) {
                String g = jacVar.g();
                jacVar.h(':');
                ggaVar.getClass();
                g.getClass();
                dod.a(e26Var, ggaVar);
                int d = ggaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    no6 no6Var = e26Var.c;
                    v43 v43Var = new v43(ggaVar, e26Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) no6Var.a;
                    Map map = (Map) concurrentHashMap.get(ggaVar);
                    cl5 cl5Var = dod.a;
                    Object obj = map != null ? map.get(cl5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = v43Var.invoke();
                        Object obj2 = concurrentHashMap.get(ggaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(ggaVar, obj2);
                        }
                        ((Map) obj2).put(cl5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) jacVar.f).subSequence(0, jacVar.b).toString();
                    obj3.getClass();
                    jacVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u) {
                pze.a(jacVar, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean u2 = jacVar.u();
            if (jacVar.e()) {
                int i2 = this.a;
                if (i2 != -1 && !u2) {
                    jac.m(jacVar, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (u2) {
                pze.a(jacVar, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                jacVar.h(':');
            } else if (i3 != -1) {
                z = jacVar.u();
            }
            if (jacVar.e()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = jacVar.b;
                    if (i4 == -1) {
                        if (z) {
                            jac.m(jacVar, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        jac.m(jacVar, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                pze.a(jacVar, "object");
                throw null;
            }
        }
        if (icdVar != icd.e) {
            jq jqVar = (jq) jacVar.c;
            ((int[]) jqVar.d)[jqVar.b] = i;
        }
        return i;
    }

    public final int d() {
        jac jacVar = (jac) this.d;
        long i = jacVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        jac.m(jacVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    public final int e(gga ggaVar, int i) {
        ggaVar.getClass();
        return d();
    }

    public final long f() {
        return ((jac) this.d).i();
    }

    public final long g(gga ggaVar, int i) {
        ggaVar.getClass();
        return f();
    }

    @Override // qi9
    public final void h(ri9 ri9Var) {
        q();
    }

    public final boolean i() {
        boolean z;
        jac jacVar = (jac) this.d;
        int r = jacVar.r(jacVar.t());
        String str = (String) jacVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || vyd.a(str.charAt(r + 4)) != 0) {
                    jacVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(gga ggaVar, int i, v26 v26Var, Object obj) {
        ggaVar.getClass();
        v26Var.getClass();
        if (v26Var.d().c() || i()) {
            return l(v26Var);
        }
        return null;
    }

    public final Object k(gga ggaVar, int i, v26 v26Var, Object obj) {
        jq jqVar = (jq) ((jac) this.d).c;
        ggaVar.getClass();
        v26Var.getClass();
        boolean z = ((icd) this.c) == icd.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) jqVar.d;
            int i2 = jqVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) jqVar.c)[i2] = hm7.c;
            }
        }
        Object l = l(v26Var);
        if (z) {
            int[] iArr2 = (int[]) jqVar.d;
            int i3 = jqVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                jqVar.b = i4;
                Object[] objArr = (Object[]) jqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    jqVar.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) jqVar.d, i5);
                    jqVar.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) jqVar.c;
            int i6 = jqVar.b;
            objArr2[i6] = l;
            iArr2[i6] = -2;
        }
        return l;
    }

    public final Object l(v26 v26Var) {
        v26Var.getClass();
        try {
            return v26Var.c(this);
        } catch (yl7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (mlb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new yl7(e2.a, e2.getMessage() + " at path: " + ((jq) ((jac) this.d).c).m(), e2);
        }
    }

    public final String m() {
        return ((jac) this.d).j();
    }

    public final String n(gga ggaVar, int i) {
        ggaVar.getClass();
        return m();
    }

    public final void o(gga ggaVar) {
        jac jacVar = (jac) this.d;
        ggaVar.getClass();
        if (jacVar.u()) {
            pze.a(jacVar, "");
            throw null;
        }
        jacVar.h(((icd) this.c).b);
        jq jqVar = (jq) jacVar.c;
        int i = jqVar.b;
        int[] iArr = (int[]) jqVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            jqVar.b = i;
        }
        if (i != -1) {
            jqVar.b = i - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        uje ujeVar = (uje) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        tha thaVar = ujeVar.a;
        f5f.h(thaVar);
        prd prdVar = ujeVar.b;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                r5f r5fVar = new r5f(sharedPreferences, ujeVar, ujeVar.c, bundle, str);
                thaVar.a(new ykd((Object) r5fVar, (byte) 7));
                if (prdVar == null) {
                    l0f l0fVar = new l0f(r5fVar, (byte) 0);
                    prd.i.b("register callback = %s", l0fVar);
                    f5f.e("Must be called from the main thread.");
                    prdVar.b.add(l0fVar);
                    return;
                }
                return;
            }
            return;
        }
        ao2 ao2Var = new ao2(ujeVar, ujeVar.c, str);
        raf rafVar = new raf();
        rafVar.a = ao2Var;
        thaVar.a(rafVar);
        if (prdVar != null) {
            l0f l0fVar2 = new l0f(ao2Var, (byte) 1);
            prd.i.b("register callback = %s", l0fVar2);
            f5f.e("Must be called from the main thread.");
            prdVar.b.add(l0fVar2);
        }
        if (i != 1) {
        }
        r5f r5fVar2 = new r5f(sharedPreferences, ujeVar, ujeVar.c, bundle, str);
        thaVar.a(new ykd((Object) r5fVar2, (byte) 7));
        if (prdVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                g5f.p(this.a == 0 && ((HandlerThread) this.d) == null);
                HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                this.d = handlerThread;
                handlerThread.start();
                looper = ((HandlerThread) this.d).getLooper();
                this.c = looper;
            }
            this.a++;
        }
        return looper;
    }

    public final void q() {
        float[] fArr = (float[]) this.b;
        Arrays.fill(fArr, 0.0f);
        Iterator it = ((ri9) this.d).iterator();
        while (it.hasNext()) {
            qc6 qc6Var = (qc6) it.next();
            fArr[((Integer) qc6Var.a).intValue()] = qc6Var.c();
        }
        ((pn1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            g5f.p(this.a > 0);
            int i = this.a - 1;
            this.a = i;
            if (i == 0 && (handlerThread = (HandlerThread) this.d) != null) {
                handlerThread.quit();
                this.d = null;
                this.c = null;
            }
        }
    }

    public final void s(int i, boolean z, boolean z2) {
        int numberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(this.a);
        int b = h2e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((ri9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(rof rofVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(rofVar.toString()));
        }
        if (!((zkf) this.d).a(rofVar)) {
            zkf zkfVar = new zkf(this);
            this.d = zkfVar;
            zkfVar.a(rofVar);
        }
        return rofVar.b.getTask();
    }

    public vtf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new zkf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public vtf(pn1 pn1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new ri9(this, uo.a, 240L);
        this.c = pn1Var;
    }

    public vtf(e26 e26Var, icd icdVar, jac jacVar, gga ggaVar) {
        ggaVar.getClass();
        this.b = e26Var;
        this.c = icdVar;
        this.d = jacVar;
        this.a = -1;
    }

    public /* synthetic */ vtf(uje ujeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = ujeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
