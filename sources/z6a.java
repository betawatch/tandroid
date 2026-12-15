// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z6a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d7a b;

    public /* synthetic */ z6a(d7a d7aVar, byte b) {
        this.a = b;
        this.b = d7aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d7a d7aVar = this.b;
        switch (b) {
            case 0:
                if (d7aVar.Z == null) {
                    d7aVar.dismiss();
                    break;
                }
                break;
            default:
                d7aVar.dismiss();
                break;
        }
    }
}
