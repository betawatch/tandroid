// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vhd implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f71 b;

    public /* synthetic */ vhd(f71 f71Var, byte b) {
        this.a = b;
        this.b = f71Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        f71 f71Var = this.b;
        switch (b) {
            case 0:
                pj4.d("wear-auth: /answer send failed: " + exc.getMessage());
                f71Var.setLoading(false);
                break;
            default:
                pj4.d("wear-auth: /token send failed: " + exc.getMessage());
                f71Var.setLoading(false);
                break;
        }
    }
}
