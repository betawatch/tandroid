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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vnf implements ed9, OnSuccessListener {
    public static vnf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public vnf(byte b) {
        switch (b) {
            case 3:
                gn gnVar = new gn(true, true, true);
                this.d = gnVar;
                Paint paint = new Paint(1);
                gnVar.w(gl.M(13.0f));
                gnVar.u(-1);
                gnVar.x(gl.o());
                paint.setColor(en2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new vf3(gl.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new vf3(gl.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized vnf t(Context context) {
        vnf vnfVar;
        synchronized (vnf.class) {
            vnfVar = e;
            if (vnfVar == null) {
                vnfVar = new vnf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new fs7("MessengerIpcClient"))));
                e = vnfVar;
            }
        }
        return vnfVar;
    }

    public final vnf a(bba bbaVar) {
        byte b;
        bbaVar.getClass();
        rx5 rx5Var = (rx5) this.b;
        h6d b2 = c6f.b(rx5Var, bbaVar);
        u4c u4cVar = (u4c) this.d;
        kp kpVar = (kp) u4cVar.c;
        int i = kpVar.b + 1;
        kpVar.b = i;
        Object[] objArr = (Object[]) kpVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            kpVar.c = Arrays.copyOf(objArr, i2);
            kpVar.d = Arrays.copyOf((int[]) kpVar.d, i2);
        }
        ((Object[]) kpVar.c)[i] = bbaVar;
        u4cVar.h(b2.a);
        String str = (String) u4cVar.f;
        int i3 = u4cVar.b;
        while (true) {
            int r = u4cVar.r(i3);
            b = 10;
            if (r == -1) {
                u4cVar.b = r;
                break;
            }
            char charAt = str.charAt(r);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                u4cVar.b = r;
                b = isd.a(charAt);
                break;
            }
            i3 = r + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new vnf(rx5Var, b2, u4cVar, bbaVar) : ((h6d) this.c) == b2 ? this : new vnf(rx5Var, b2, u4cVar, bbaVar);
        }
        u4c.m(u4cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(bba bbaVar) {
        rx5 rx5Var = (rx5) this.b;
        u4c u4cVar = (u4c) this.d;
        bbaVar.getClass();
        h6d h6dVar = (h6d) this.c;
        int ordinal = h6dVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean u = u4cVar.u();
            if (u4cVar.e()) {
                String g = u4cVar.g();
                u4cVar.h(':');
                bbaVar.getClass();
                g.getClass();
                aid.a(rx5Var, bbaVar);
                int d = bbaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    kp9 kp9Var = rx5Var.c;
                    y23 y23Var = new y23(bbaVar, rx5Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) kp9Var.b;
                    Map map = (Map) concurrentHashMap.get(bbaVar);
                    og5 og5Var = aid.a;
                    Object obj = map != null ? map.get(og5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = y23Var.invoke();
                        Object obj2 = concurrentHashMap.get(bbaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(bbaVar, obj2);
                        }
                        ((Map) obj2).put(og5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) u4cVar.f).subSequence(0, u4cVar.b).toString();
                    obj3.getClass();
                    u4cVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u) {
                ete.a(u4cVar, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean u2 = u4cVar.u();
            if (u4cVar.e()) {
                int i2 = this.a;
                if (i2 != -1 && !u2) {
                    u4c.m(u4cVar, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (u2) {
                ete.a(u4cVar, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                u4cVar.h(':');
            } else if (i3 != -1) {
                z = u4cVar.u();
            }
            if (u4cVar.e()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = u4cVar.b;
                    if (i4 == -1) {
                        if (z) {
                            u4c.m(u4cVar, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        u4c.m(u4cVar, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                ete.a(u4cVar, "object");
                throw null;
            }
        }
        if (h6dVar != h6d.e) {
            kp kpVar = (kp) u4cVar.c;
            ((int[]) kpVar.d)[kpVar.b] = i;
        }
        return i;
    }

    @Override // ed9
    public final void c() {
        q();
    }

    public final int d() {
        u4c u4cVar = (u4c) this.d;
        long i = u4cVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        u4c.m(u4cVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    public final int e(bba bbaVar, int i) {
        bbaVar.getClass();
        return d();
    }

    @Override // ed9
    public final void f(fd9 fd9Var) {
        q();
    }

    public final long g() {
        return ((u4c) this.d).i();
    }

    public final long h(bba bbaVar, int i) {
        bbaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        u4c u4cVar = (u4c) this.d;
        int r = u4cVar.r(u4cVar.t());
        String str = (String) u4cVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || isd.a(str.charAt(r + 4)) != 0) {
                    u4cVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(bba bbaVar, int i, iy5 iy5Var, Object obj) {
        bbaVar.getClass();
        iy5Var.getClass();
        if (iy5Var.d().c() || i()) {
            return l(iy5Var);
        }
        return null;
    }

    public final Object k(bba bbaVar, int i, iy5 iy5Var, Object obj) {
        kp kpVar = (kp) ((u4c) this.d).c;
        bbaVar.getClass();
        iy5Var.getClass();
        boolean z = ((h6d) this.c) == h6d.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) kpVar.d;
            int i2 = kpVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) kpVar.c)[i2] = zh7.c;
            }
        }
        Object l = l(iy5Var);
        if (z) {
            int[] iArr2 = (int[]) kpVar.d;
            int i3 = kpVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                kpVar.b = i4;
                Object[] objArr = (Object[]) kpVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    kpVar.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) kpVar.d, i5);
                    kpVar.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) kpVar.c;
            int i6 = kpVar.b;
            objArr2[i6] = l;
            iArr2[i6] = -2;
        }
        return l;
    }

    public final Object l(iy5 iy5Var) {
        iy5Var.getClass();
        try {
            return iy5Var.c(this);
        } catch (qh7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (ufb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new qh7(e2.a, e2.getMessage() + " at path: " + ((kp) ((u4c) this.d).c).m(), e2);
        }
    }

    public final String m() {
        return ((u4c) this.d).j();
    }

    public final String n(bba bbaVar, int i) {
        bbaVar.getClass();
        return m();
    }

    public final void o(bba bbaVar) {
        u4c u4cVar = (u4c) this.d;
        bbaVar.getClass();
        if (u4cVar.u()) {
            ete.a(u4cVar, "");
            throw null;
        }
        u4cVar.h(((h6d) this.c).b);
        kp kpVar = (kp) u4cVar.c;
        int i = kpVar.b;
        int[] iArr = (int[]) kpVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            kpVar.b = i;
        }
        if (i != -1) {
            kpVar.b = i - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        tde tdeVar = (tde) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        oca ocaVar = tdeVar.a;
        vye.h(ocaVar);
        mld mldVar = tdeVar.b;
        byte b = 2;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                sze szeVar = new sze(sharedPreferences, tdeVar, tdeVar.c, bundle, str);
                ocaVar.a(new rde(szeVar, b));
                if (mldVar == null) {
                    mue mueVar = new mue(szeVar, (byte) 0);
                    mld.i.b("register callback = %s", mueVar);
                    vye.e("Must be called from the main thread.");
                    mldVar.b.add(mueVar);
                    return;
                }
                return;
            }
            return;
        }
        jm2 jm2Var = new jm2(tdeVar, tdeVar.c, str);
        ocaVar.a(new dcd(jm2Var, (byte) 8));
        if (mldVar != null) {
            mue mueVar2 = new mue(jm2Var, (byte) 1);
            mld.i.b("register callback = %s", mueVar2);
            vye.e("Must be called from the main thread.");
            mldVar.b.add(mueVar2);
        }
        if (i != 1) {
        }
        sze szeVar2 = new sze(sharedPreferences, tdeVar, tdeVar.c, bundle, str);
        ocaVar.a(new rde(szeVar2, b));
        if (mldVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                yye.p(this.a == 0 && ((HandlerThread) this.d) == null);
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
        Iterator it = ((fd9) this.d).iterator();
        while (it.hasNext()) {
            b86 b86Var = (b86) it.next();
            fArr[((Integer) b86Var.a).intValue()] = b86Var.c();
        }
        ((jm1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            yye.p(this.a > 0);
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
        int b = svd.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((fd9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(rif rifVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(rifVar.toString()));
        }
        if (!((zef) this.d).a(rifVar)) {
            zef zefVar = new zef(this);
            this.d = zefVar;
            zefVar.a(rifVar);
        }
        return rifVar.b.getTask();
    }

    public vnf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new zef(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public vnf(jm1 jm1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new fd9(this, tn.a, 240L);
        this.c = jm1Var;
    }

    public vnf(rx5 rx5Var, h6d h6dVar, u4c u4cVar, bba bbaVar) {
        bbaVar.getClass();
        this.b = rx5Var;
        this.c = h6dVar;
        this.d = u4cVar;
        this.a = -1;
    }

    public /* synthetic */ vnf(tde tdeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = tdeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
