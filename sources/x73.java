// default package

import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialResponse;
import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x73 implements OutcomeReceiver {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ g73 b;

    public x73(g73 g73Var, y73 y73Var) {
        this.b = g73Var;
    }

    public final void onError(Throwable th) {
        byte b = this.a;
        g73 g73Var = this.b;
        switch (b) {
            case 0:
                CreateCredentialException createCredentialException = (CreateCredentialException) th;
                createCredentialException.getClass();
                Log.i("CredManProvService", "CreateCredentialResponse error returned from framework");
                String type = createCredentialException.getType();
                type.getClass();
                ((m3a) g73Var).b(k1f.a(createCredentialException.getMessage(), type));
                break;
            default:
                GetCredentialException getCredentialException = (GetCredentialException) th;
                getCredentialException.getClass();
                Log.i("CredManProvService", "GetCredentialResponse error returned from framework");
                String type2 = getCredentialException.getType();
                type2.getClass();
                g73Var.b(k1f.b(getCredentialException.getMessage(), type2));
                break;
        }
    }

    public final void onResult(Object obj) {
        byte b = this.a;
        g73 g73Var = this.b;
        switch (b) {
            case 0:
                CreateCredentialResponse createCredentialResponse = (CreateCredentialResponse) obj;
                createCredentialResponse.getClass();
                Log.i("CredManProvService", "Create Result returned from framework: ");
                Bundle data = createCredentialResponse.getData();
                data.getClass();
                ((m3a) g73Var).onResult(b3f.a("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", data));
                break;
            default:
                GetCredentialResponse getCredentialResponse = (GetCredentialResponse) obj;
                getCredentialResponse.getClass();
                Log.i("CredManProvService", "GetCredentialResponse returned from framework");
                Credential credential = getCredentialResponse.getCredential();
                credential.getClass();
                String type = credential.getType();
                type.getClass();
                Bundle data2 = credential.getData();
                data2.getClass();
                g73Var.onResult(new x45(z3f.a(type, data2)));
                break;
        }
    }

    public x73(m3a m3aVar, r63 r63Var, y73 y73Var) {
        this.b = m3aVar;
    }
}
