// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ bqd c;

    public /* synthetic */ z00(Context context, bqd bqdVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = bqdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new nhb(this.b, this.c).show();
                break;
            case 1:
                new nhb(this.b, this.c).show();
                break;
            case 2:
                new nhb(this.b, this.c).show();
                break;
            default:
                new nhb(this.b, this.c).show();
                break;
        }
    }
}
