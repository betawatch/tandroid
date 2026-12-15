// default package

import android.animation.AnimatorSet;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xs0 implements Runnable {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xs0(FirebaseMessaging firebaseMessaging, long j) {
        this.a = (byte) 1;
        this.e = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ry7("firebase-iid-executor"));
        this.d = firebaseMessaging;
        this.b = j;
        PowerManager.WakeLock newWakeLock = ((PowerManager) firebaseMessaging.b.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.c = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }

    public final boolean a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) ((FirebaseMessaging) this.d).b.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final boolean b() {
        try {
            if (((FirebaseMessaging) this.d).a() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e) {
            String message = e.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                if (e.getMessage() != null) {
                    throw e;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zs0 zs0Var = (zs0) this.e;
                if (zs0Var.y == ((AnimatorSet) this.c)) {
                    at0 at0Var = zs0Var.d;
                    tbd tbdVar = at0Var.w;
                    if (tbdVar != null && !tbdVar.e()) {
                        z zVar = at0Var.w.e;
                        if ((zVar == null ? null : zVar.U) == null && System.currentTimeMillis() - this.b < 250) {
                            bm.g3(this, 16L);
                            return;
                        }
                    }
                    ((iy6) this.d).run();
                    return;
                }
                return;
            default:
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
                zha E = zha.E();
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.d;
                if (E.K(firebaseMessaging.b)) {
                    wakeLock.acquire();
                }
                try {
                    try {
                        synchronized (firebaseMessaging) {
                            firebaseMessaging.k = true;
                        }
                        if (!firebaseMessaging.i.e()) {
                            firebaseMessaging.f(false);
                            if (!zha.E().K(firebaseMessaging.b)) {
                                return;
                            }
                        } else if (!zha.E().H(firebaseMessaging.b) || a()) {
                            if (b()) {
                                firebaseMessaging.f(false);
                            } else {
                                firebaseMessaging.i(this.b);
                            }
                            if (!zha.E().K(firebaseMessaging.b)) {
                                return;
                            }
                        } else {
                            rqb rqbVar = new rqb();
                            rqbVar.c = this;
                            rqbVar.a();
                            if (!zha.E().K(firebaseMessaging.b)) {
                                return;
                            }
                        }
                    } catch (IOException e) {
                        Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e.getMessage() + ". Won't retry the operation.");
                        firebaseMessaging.f(false);
                        if (!zha.E().K(firebaseMessaging.b)) {
                            return;
                        }
                    }
                    wakeLock.release();
                    return;
                } catch (Throwable th) {
                    if (zha.E().K(firebaseMessaging.b)) {
                        wakeLock.release();
                    }
                    throw th;
                }
        }
    }

    public xs0(zs0 zs0Var, AnimatorSet animatorSet, long j, iy6 iy6Var) {
        this.a = (byte) 0;
        this.e = zs0Var;
        this.c = animatorSet;
        this.b = j;
        this.d = iy6Var;
    }
}
