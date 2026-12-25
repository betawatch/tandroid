// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wtd extends rp9 {
    public final Context a;
    public final /* synthetic */ zb5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wtd(zb5 zb5Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = zb5Var;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 39);
            sb.append("Don't know how to handle this message: ");
            sb.append(i);
            Log.w("GoogleApiAvailability", sb.toString());
            return;
        }
        int i2 = ac5.a;
        zb5 zb5Var = this.b;
        Context context = this.a;
        int c = zb5Var.c(context, i2);
        int i3 = uc5.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = zb5Var.a(c, context, "n");
            zb5Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
