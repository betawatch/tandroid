// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ k0c c;

    public /* synthetic */ wz(Context context, k0c k0cVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = k0cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new vab(this.b, this.c).show();
                break;
            case 1:
                new vab(this.b, this.c).show();
                break;
            case 2:
                new vab(this.b, this.c).show();
                break;
            default:
                new vab(this.b, this.c).show();
                break;
        }
    }
}
