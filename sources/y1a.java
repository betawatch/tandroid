// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y1a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c2a b;

    public /* synthetic */ y1a(c2a c2aVar, byte b) {
        this.a = b;
        this.b = c2aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        c2a c2aVar = this.b;
        switch (b) {
            case 0:
                if (c2aVar.Z == null) {
                    c2aVar.dismiss();
                    break;
                }
                break;
            default:
                c2aVar.dismiss();
                break;
        }
    }
}
