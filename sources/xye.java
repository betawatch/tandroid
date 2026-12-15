// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class xye {
    public static ne4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        z6f.h(googleSignInOptions);
        return new ne4(context, y50.a, googleSignInOptions, new z55(new ktf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        y65 y65Var;
        GoogleSignInAccount googleSignInAccount;
        vi0 vi0Var = qjd.a;
        Status status = Status.h;
        if (intent == null) {
            y65Var = new y65(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                y65Var = new y65(null, status);
            } else {
                y65Var = new y65(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = y65Var.a;
        return (!status3.b() || (googleSignInAccount = y65Var.b) == null) ? Tasks.forException(p1e.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}
