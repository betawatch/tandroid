// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z0a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1a b;

    public /* synthetic */ z0a(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                if (d1aVar.Z == null) {
                    d1aVar.dismiss();
                    break;
                }
                break;
            default:
                d1aVar.dismiss();
                break;
        }
    }
}
