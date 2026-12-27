// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class yx6 {
    public static boolean a = false;
    public static int b = 1;
    public static final oc c = new oc((byte) 1);

    public static synchronized int a(Context context) {
        synchronized (yx6.class) {
            t2h.i(context, "Context is null");
            Log.d("yx6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                q3g a2 = bch.a(context);
                try {
                    tlf Z = a2.Z();
                    t2h.h(Z);
                    l1g.a = Z;
                    urg b0 = a2.b0();
                    if (pzf.a == null) {
                        t2h.i(b0, "delegate must not be null");
                        pzf.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        h68 h68Var = new h68(context);
                        Parcel R = a2.R();
                        brf.c(R, h68Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("yx6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("yx6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new ju2(e2);
                }
            } catch (pc5 e3) {
                return e3.a;
            }
        }
    }

    public static Task b(Task task, Task task2) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        vy2 vy2Var = new vy2((Object) taskCompletionSource, (Object) new AtomicBoolean(false), (Object) cancellationTokenSource, (byte) 1);
        oc ocVar = c;
        task.continueWithTask(ocVar, vy2Var);
        task2.continueWithTask(ocVar, vy2Var);
        return taskCompletionSource.getTask();
    }
}
