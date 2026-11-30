// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x23 implements ws4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x23(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        byte b = this.a;
        edc edcVar = edc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                z23 z23Var = (z23) obj2;
                Context context = z23Var.e;
                jh0 jh0Var = (jh0) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!o33.a(cancellationSignal)) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    b33.a(z23Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", jh0Var.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!o33.a(cancellationSignal)) {
                            z23Var.f().execute(new fe2(z23Var, (byte) 20));
                        }
                    }
                }
                return edcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                g33 g33Var = (g33) obj2;
                Context context2 = g33Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!o33.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, (Class<?>) HiddenActivity.class);
                    b33.a(g33Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!o33.a(cancellationSignal2)) {
                            Executor executor = g33Var.g;
                            if (executor == null) {
                                xt5.e("executor");
                                throw null;
                            }
                            executor.execute(new e33(g33Var, (byte) 0));
                        }
                    }
                }
                return edcVar;
            case 2:
                l33 l33Var = (l33) obj2;
                Context context3 = l33Var.e;
                u98 u98Var = (u98) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!o33.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, (Class<?>) IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(65536);
                    intent3.putExtra("RESULT_RECEIVER", b33.c(l33Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", u98Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return edcVar;
            default:
                ((ng5) obj3).c.removeCallbacks((avd) obj2);
                return edcVar;
        }
    }
}
