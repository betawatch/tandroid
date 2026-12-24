// default package

import android.util.Log;
import android.window.OnBackInvokedDispatcher;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.IOException;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
import org.telegram.messenger.SmsReceiver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg implements qz7, vd, sz7, jg3, kz4, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ vg(nk nkVar) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher a(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    public static /* synthetic */ void b() {
        throw new ConcurrentModificationException();
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override // qz7
    public final String c(int i) {
        switch (this.a) {
            case 1:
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
            case 4:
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
            case 8:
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
            case 9:
                boolean z = wi6.c0;
                String format = String.format("%02d", Integer.valueOf((i % 12 != 0 || z) ? i % (z ? 24 : 12) : 12));
                if (i >= 24) {
                    break;
                }
                break;
            case 12:
                switch (i) {
                }
        }
        return String.format("%02d", Integer.valueOf(i));
    }

    @Override // jg3
    public final void g(x79 x79Var) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "AnalyticsConnector now available.", null);
        }
        x79Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // kz4
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        switch (this.a) {
            case 22:
                return "%s";
            default:
                return "%" + (num.intValue() + 1) + "$s";
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        SmsReceiver.a(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        boolean z = l21.a;
        zf4.b("sms listener registered");
    }

    @Override // vd
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 7:
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                break;
        }
    }

    public /* synthetic */ vg(byte b) {
        this.a = b;
    }

    @Override // sz7
    public final void e(uz7 uz7Var, int i) {
    }
}
