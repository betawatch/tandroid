// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xgf {
    public static final Object g = new Object();
    public static xgf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile jb9 c;
    public final t05 d;
    public final short e;
    public final int f;

    public xgf(Context context, Looper looper) {
        tcf tcfVar = new tcf(this, (byte) 1);
        this.b = context.getApplicationContext();
        jb9 jb9Var = new jb9(looper, tcfVar);
        Looper.getMainLooper();
        this.c = jb9Var;
        this.d = t05.E();
        this.e = (short) 5000;
        this.f = 300000;
    }

    public static HandlerThread a() {
        synchronized (g) {
            HandlerThread handlerThread = i;
            if (handlerThread != null) {
                return handlerThread;
            }
            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
            i = handlerThread2;
            handlerThread2.start();
            return i;
        }
    }

    public final ft2 b(laf lafVar, a1e a1eVar, String str) {
        ft2 ft2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            vcf vcfVar = (vcf) hashMap.get(lafVar);
            if (vcfVar == null) {
                vcfVar = new vcf(this, lafVar);
                vcfVar.a.put(a1eVar, a1eVar);
                ft2Var = vcfVar.a(str);
                hashMap.put(lafVar, vcfVar);
            } else {
                this.c.removeMessages(0, lafVar);
                if (vcfVar.a.containsKey(a1eVar)) {
                    String lafVar2 = lafVar.toString();
                    StringBuilder sb = new StringBuilder(lafVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(lafVar2);
                    throw new IllegalStateException(sb.toString());
                }
                vcfVar.a.put(a1eVar, a1eVar);
                byte b = vcfVar.b;
                if (b == 1) {
                    a1eVar.onServiceConnected(vcfVar.f, vcfVar.d);
                } else if (b == 2) {
                    ft2Var = vcfVar.a(str);
                }
                ft2Var = null;
            }
            if (vcfVar.c) {
                return ft2.f;
            }
            if (ft2Var == null) {
                ft2Var = new ft2(-1, null, null);
            }
            return ft2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        laf lafVar = new laf(str, str2, z);
        vye.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            vcf vcfVar = (vcf) hashMap.get(lafVar);
            if (vcfVar == null) {
                String lafVar2 = lafVar.toString();
                StringBuilder sb = new StringBuilder(lafVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(lafVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!vcfVar.a.containsKey(serviceConnection)) {
                String lafVar3 = lafVar.toString();
                StringBuilder sb2 = new StringBuilder(lafVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(lafVar3);
                throw new IllegalStateException(sb2.toString());
            }
            vcfVar.a.remove(serviceConnection);
            if (vcfVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, lafVar), this.e);
            }
        }
    }
}
