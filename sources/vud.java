// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class vud extends yj9 {
    public final /* synthetic */ rh0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vud(rh0 rh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = rh0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        rnd rndVar;
        rh0 rh0Var = this.a;
        int i = rh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (rndVar = (rnd) message.obj) != null) {
                rndVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !rh0Var.r()) {
            rnd rndVar2 = (rnd) message.obj;
            if (rndVar2 != null) {
                rndVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            rh0Var.z = new kv2(message.arg2, null, null);
            if (!rh0Var.A) {
                TextUtils.isEmpty(rh0Var.l());
            }
            kv2 kv2Var = rh0Var.z;
            if (kv2Var == null) {
                kv2Var = new kv2(8, null, null);
            }
            rh0Var.o.a(kv2Var);
            rh0Var.s(kv2Var);
            return;
        }
        if (i4 == 5) {
            kv2 kv2Var2 = rh0Var.z;
            if (kv2Var2 == null) {
                kv2Var2 = new kv2(8, null, null);
            }
            rh0Var.o.a(kv2Var2);
            rh0Var.s(kv2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            kv2 kv2Var3 = new kv2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            rh0Var.o.a(kv2Var3);
            rh0Var.s(kv2Var3);
            return;
        }
        if (i4 == 6) {
            rh0Var.A(5, null);
            k59 k59Var = rh0Var.t;
            if (k59Var != null) {
                ((q65) k59Var.b).onConnectionSuspended(message.arg2);
            }
            rh0Var.t(message.arg2);
            rh0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !rh0Var.q()) {
            rnd rndVar3 = (rnd) message.obj;
            if (rndVar3 != null) {
                rndVar3.c();
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 34);
            sb.append("Don't know how to handle message: ");
            sb.append(i5);
            Log.wtf("GmsClient", sb.toString(), new Exception());
            return;
        }
        rnd rndVar4 = (rnd) message.obj;
        synchronized (rndVar4) {
            bool = rndVar4.a;
            if (rndVar4.b) {
                String obj2 = rndVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            rh0 rh0Var2 = rndVar4.f;
            int i6 = rndVar4.d;
            if (i6 != 0) {
                rh0Var2.A(1, null);
                Bundle bundle = rndVar4.e;
                rndVar4.b(new kv2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!rndVar4.a()) {
                rh0Var2.A(1, null);
                rndVar4.b(new kv2(8, null, null));
            }
        }
        synchronized (rndVar4) {
            rndVar4.b = true;
        }
        rndVar4.c();
    }
}
