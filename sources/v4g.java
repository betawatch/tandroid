// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class v4g extends gh9 {
    public final Context a;
    public final /* synthetic */ u75 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4g(u75 u75Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = u75Var;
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
        int i2 = v75.a;
        u75 u75Var = this.b;
        Context context = this.a;
        int c = u75Var.c(context, i2);
        int i3 = o85.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = u75Var.a(c, context, "n");
            u75Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
