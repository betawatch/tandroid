// default package

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vk0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public vk0(wk0 wk0Var) {
        this.b = new WeakReference(wk0Var);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((wk0) weakReference.get()).e(true);
                    break;
                }
                break;
            default:
                ((kl4) obj).D0.e(true);
                break;
        }
    }

    public vk0(kl4 kl4Var) {
        this.b = kl4Var;
    }
}
