// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z1d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o51 b;

    public /* synthetic */ z1d(o51 o51Var, byte b) {
        this.a = b;
        this.b = o51Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        o51 o51Var = this.b;
        switch (b) {
            case 0:
                ae4.d("wear-auth: /answer send failed: " + exc.getMessage());
                o51Var.setLoading(false);
                break;
            default:
                ae4.d("wear-auth: /token send failed: " + exc.getMessage());
                o51Var.setLoading(false);
                break;
        }
    }
}
