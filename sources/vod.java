// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vod extends ag9 {
    public final /* synthetic */ kh0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vod(kh0 kh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = kh0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        rhd rhdVar;
        kh0 kh0Var = this.a;
        int i = kh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (rhdVar = (rhd) message.obj) != null) {
                rhdVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !kh0Var.r()) {
            rhd rhdVar2 = (rhd) message.obj;
            if (rhdVar2 != null) {
                rhdVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            kh0Var.z = new wu2(message.arg2, null, null);
            if (!kh0Var.A) {
                TextUtils.isEmpty(kh0Var.l());
            }
            wu2 wu2Var = kh0Var.z;
            if (wu2Var == null) {
                wu2Var = new wu2(8, null, null);
            }
            kh0Var.o.a(wu2Var);
            kh0Var.s(wu2Var);
            return;
        }
        if (i4 == 5) {
            wu2 wu2Var2 = kh0Var.z;
            if (wu2Var2 == null) {
                wu2Var2 = new wu2(8, null, null);
            }
            kh0Var.o.a(wu2Var2);
            kh0Var.s(wu2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            wu2 wu2Var3 = new wu2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            kh0Var.o.a(wu2Var3);
            kh0Var.s(wu2Var3);
            return;
        }
        if (i4 == 6) {
            kh0Var.A(5, null);
            n59 n59Var = kh0Var.t;
            if (n59Var != null) {
                ((j45) n59Var.b).onConnectionSuspended(message.arg2);
            }
            kh0Var.t(message.arg2);
            kh0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !kh0Var.q()) {
            rhd rhdVar3 = (rhd) message.obj;
            if (rhdVar3 != null) {
                rhdVar3.c();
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
        rhd rhdVar4 = (rhd) message.obj;
        synchronized (rhdVar4) {
            bool = rhdVar4.a;
            if (rhdVar4.b) {
                String obj2 = rhdVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            kh0 kh0Var2 = rhdVar4.f;
            int i6 = rhdVar4.d;
            if (i6 != 0) {
                kh0Var2.A(1, null);
                Bundle bundle = rhdVar4.e;
                rhdVar4.b(new wu2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!rhdVar4.a()) {
                kh0Var2.A(1, null);
                rhdVar4.b(new wu2(8, null, null));
            }
        }
        synchronized (rhdVar4) {
            rhdVar4.b = true;
        }
        rhdVar4.c();
    }
}
