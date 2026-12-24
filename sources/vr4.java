// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class vr4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ vr4(FirebaseMessaging firebaseMessaging, byte b) {
        this.a = b;
        this.b = firebaseMessaging;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        boolean z;
        byte b = this.a;
        FirebaseMessaging firebaseMessaging = this.b;
        switch (b) {
            case 0:
                mlc mlcVar = (mlc) obj;
                if (!firebaseMessaging.f.x() || mlcVar.g.a() == null) {
                    return;
                }
                synchronized (mlcVar) {
                    z = mlcVar.f;
                }
                if (z) {
                    return;
                }
                mlcVar.e(0L);
                return;
            default:
                mo2 mo2Var = (mo2) obj;
                if (mo2Var != null) {
                    fif.b(mo2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
