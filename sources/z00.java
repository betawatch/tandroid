// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ krd c;

    public /* synthetic */ z00(Context context, krd krdVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = krdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new mib(this.b, this.c).show();
                break;
            case 1:
                new mib(this.b, this.c).show();
                break;
            case 2:
                new mib(this.b, this.c).show();
                break;
            default:
                new mib(this.b, this.c).show();
                break;
        }
    }
}
