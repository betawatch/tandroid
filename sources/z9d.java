// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class z9d extends jb9 {
    public final Context a;
    public final /* synthetic */ f15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9d(f15 f15Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = f15Var;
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
        int i2 = g15.a;
        f15 f15Var = this.b;
        Context context = this.a;
        int c = f15Var.c(context, i2);
        int i3 = z15.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = f15Var.a(c, context, "n");
            f15Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
