// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xdg extends gh9 {
    public final /* synthetic */ hi0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xdg(hi0 hi0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = hi0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        z6g z6gVar;
        hi0 hi0Var = this.a;
        int i = hi0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (z6gVar = (z6g) message.obj) != null) {
                z6gVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !hi0Var.r()) {
            z6g z6gVar2 = (z6g) message.obj;
            if (z6gVar2 != null) {
                z6gVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            hi0Var.z = new vu2(message.arg2, null, null);
            if (!hi0Var.A) {
                TextUtils.isEmpty(hi0Var.l());
            }
            vu2 vu2Var = hi0Var.z;
            if (vu2Var == null) {
                vu2Var = new vu2(8, null, null);
            }
            hi0Var.o.a(vu2Var);
            hi0Var.s(vu2Var);
            return;
        }
        if (i4 == 5) {
            vu2 vu2Var2 = hi0Var.z;
            if (vu2Var2 == null) {
                vu2Var2 = new vu2(8, null, null);
            }
            hi0Var.o.a(vu2Var2);
            hi0Var.s(vu2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            vu2 vu2Var3 = new vu2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            hi0Var.o.a(vu2Var3);
            hi0Var.s(vu2Var3);
            return;
        }
        if (i4 == 6) {
            hi0Var.A(5, null);
            vrf vrfVar = hi0Var.t;
            if (vrfVar != null) {
                ((w75) vrfVar.b).onConnectionSuspended(message.arg2);
            }
            hi0Var.t(message.arg2);
            hi0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !hi0Var.q()) {
            z6g z6gVar3 = (z6g) message.obj;
            if (z6gVar3 != null) {
                z6gVar3.c();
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
        z6g z6gVar4 = (z6g) message.obj;
        synchronized (z6gVar4) {
            bool = z6gVar4.a;
            if (z6gVar4.b) {
                String obj2 = z6gVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            hi0 hi0Var2 = z6gVar4.f;
            int i6 = z6gVar4.d;
            if (i6 != 0) {
                hi0Var2.A(1, null);
                Bundle bundle = z6gVar4.e;
                z6gVar4.b(new vu2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!z6gVar4.a()) {
                hi0Var2.A(1, null);
                z6gVar4.b(new vu2(8, null, null));
            }
        }
        synchronized (z6gVar4) {
            z6gVar4.b = true;
        }
        z6gVar4.c();
    }
}
