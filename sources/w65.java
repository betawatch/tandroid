// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class w65 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dw2 b;

    public /* synthetic */ w65(dw2 dw2Var, byte b) {
        this.a = b;
        this.b = dw2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        dw2 dw2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    dw2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(bp.class);
                    dw2Var.accept(0);
                    break;
                } catch (bp e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        dw2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            dw2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
