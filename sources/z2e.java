// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z2e extends rp9 {
    public final /* synthetic */ dj0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2e(dj0 dj0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = dj0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        cwd cwdVar;
        dj0 dj0Var = this.a;
        int i = dj0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (cwdVar = (cwd) message.obj) != null) {
                cwdVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !dj0Var.r()) {
            cwd cwdVar2 = (cwd) message.obj;
            if (cwdVar2 != null) {
                cwdVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            dj0Var.z = new tx2(message.arg2, null, null);
            if (!dj0Var.A) {
                TextUtils.isEmpty(dj0Var.l());
            }
            tx2 tx2Var = dj0Var.z;
            if (tx2Var == null) {
                tx2Var = new tx2(8, null, null);
            }
            dj0Var.o.a(tx2Var);
            dj0Var.s(tx2Var);
            return;
        }
        if (i4 == 5) {
            tx2 tx2Var2 = dj0Var.z;
            if (tx2Var2 == null) {
                tx2Var2 = new tx2(8, null, null);
            }
            dj0Var.o.a(tx2Var2);
            dj0Var.s(tx2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            tx2 tx2Var3 = new tx2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            dj0Var.o.a(tx2Var3);
            dj0Var.s(tx2Var3);
            return;
        }
        if (i4 == 6) {
            dj0Var.A(5, null);
            mkd mkdVar = dj0Var.t;
            if (mkdVar != null) {
                ((bc5) mkdVar.b).onConnectionSuspended(message.arg2);
            }
            dj0Var.t(message.arg2);
            dj0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !dj0Var.q()) {
            cwd cwdVar3 = (cwd) message.obj;
            if (cwdVar3 != null) {
                cwdVar3.c();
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
        cwd cwdVar4 = (cwd) message.obj;
        synchronized (cwdVar4) {
            bool = cwdVar4.a;
            if (cwdVar4.b) {
                String obj2 = cwdVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            dj0 dj0Var2 = cwdVar4.f;
            int i6 = cwdVar4.d;
            if (i6 != 0) {
                dj0Var2.A(1, null);
                Bundle bundle = cwdVar4.e;
                cwdVar4.b(new tx2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!cwdVar4.a()) {
                dj0Var2.A(1, null);
                cwdVar4.b(new tx2(8, null, null));
            }
        }
        synchronized (cwdVar4) {
            cwdVar4.b = true;
        }
        cwdVar4.c();
    }
}
