// default package

import android.util.Log;
import android.window.OnBackInvokedDispatcher;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
import org.telegram.messenger.SmsReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh implements y58, ve, a68, wj3, g45, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ vh(ml mlVar) {
        this.a = (byte) 20;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher a(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    public static /* synthetic */ void b() {
        throw new ConcurrentModificationException();
    }

    @Override // y58
    public final String c(int i) {
        switch (this.a) {
            case 2:
                if (i != 0) {
                    Calendar calendar = Calendar.getInstance();
                    int i2 = calendar.get(1);
                    calendar.add(6, i);
                    long timeInMillis = calendar.getTimeInMillis();
                    if (calendar.get(1) != i2) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            case 5:
                if (i != 0) {
                    Calendar calendar2 = Calendar.getInstance();
                    int i3 = calendar2.get(1);
                    calendar2.add(6, i);
                    long timeInMillis2 = calendar2.getTimeInMillis();
                    if (calendar2.get(1) != i3) {
                        break;
                    } else if (i >= 7) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            case 9:
                if (i != 0) {
                    if (i >= 1 && i < 16) {
                        break;
                    } else if (i != 16) {
                        if (i != 17) {
                            if (i != 18) {
                                if (i != 19) {
                                    if (i == 20) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 10:
                boolean z = qo6.c0;
                String format = String.format("%02d", Integer.valueOf((i % 12 != 0 || z) ? i % (z ? 24 : 12) : 12));
                if (i >= 24) {
                    break;
                }
                break;
            case 13:
                switch (i) {
                }
        }
        return String.format("%02d", Integer.valueOf(i));
    }

    @Override // wj3
    public final void g(ke9 ke9Var) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "AnalyticsConnector now available.", null);
        }
        ke9Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // g45
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        switch (this.a) {
            case 23:
                return "%s";
            default:
                return "%" + (num.intValue() + 1) + "$s";
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 8:
                dfVar.dismiss();
                break;
            default:
                dfVar.dismiss();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        SmsReceiver.a(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        boolean z = a41.a;
        mk4.b("sms listener registered");
    }

    public /* synthetic */ vh(byte b) {
        this.a = b;
    }

    @Override // a68
    public final void f(c68 c68Var, int i) {
    }
}
