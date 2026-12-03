// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z35 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv2 b;

    public /* synthetic */ z35(lv2 lv2Var, byte b) {
        this.a = b;
        this.b = lv2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        lv2 lv2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    lv2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(no.class);
                    lv2Var.accept(0);
                    break;
                } catch (no e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        lv2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            lv2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
