// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class vcd extends vd9 {
    public final Context a;
    public final /* synthetic */ x25 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vcd(x25 x25Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = x25Var;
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
        int i2 = y25.a;
        x25 x25Var = this.b;
        Context context = this.a;
        int c = x25Var.c(context, i2);
        int i3 = r35.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = x25Var.a(c, context, "n");
            x25Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
