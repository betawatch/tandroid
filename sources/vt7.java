// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu7 b;

    public /* synthetic */ vt7(xu7 xu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                xu7Var.k1();
                break;
            default:
                xu7Var.finishPreviewFragment();
                break;
        }
    }
}
