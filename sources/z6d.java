// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z6d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o61 b;

    public /* synthetic */ z6d(o61 o61Var, byte b) {
        this.a = b;
        this.b = o61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        o61 o61Var = this.b;
        switch (b) {
            case 0:
                zf4.d("wear-auth: /answer send failed: " + exc.getMessage());
                o61Var.setLoading(false);
                break;
            default:
                zf4.d("wear-auth: /token send failed: " + exc.getMessage());
                o61Var.setLoading(false);
                break;
        }
    }
}
