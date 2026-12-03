// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y2d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a61 b;

    public /* synthetic */ y2d(a61 a61Var, byte b) {
        this.a = b;
        this.b = a61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        a61 a61Var = this.b;
        switch (b) {
            case 0:
                ue4.d("wear-auth: /answer send failed: " + exc.getMessage());
                a61Var.setLoading(false);
                break;
            default:
                ue4.d("wear-auth: /token send failed: " + exc.getMessage());
                a61Var.setLoading(false);
                break;
        }
    }
}
