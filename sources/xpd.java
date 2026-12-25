// default package

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xpd extends Binder {
    public final ci3 a;

    public xpd(ci3 ci3Var) {
        this.a = ci3Var;
    }

    public final void a(ypd ypdVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        Intent intent = ypdVar.a;
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.a;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        firebaseMessagingService.a.execute(new v33(firebaseMessagingService, intent, taskCompletionSource, (byte) 20));
        taskCompletionSource.getTask().addOnCompleteListener(new oc((byte) 1), new bfd(ypdVar, (byte) 8));
    }
}
