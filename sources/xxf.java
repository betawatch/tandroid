// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xxf implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w61 b;

    public /* synthetic */ xxf(w61 w61Var, byte b) {
        this.a = b;
        this.b = w61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        w61 w61Var = this.b;
        switch (b) {
            case 0:
                ug4.d("wear-auth: /answer send failed: " + exc.getMessage());
                w61Var.setLoading(false);
                break;
            default:
                ug4.d("wear-auth: /token send failed: " + exc.getMessage());
                w61Var.setLoading(false);
                break;
        }
    }
}
