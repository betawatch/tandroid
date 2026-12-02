// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zxa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;

    public /* synthetic */ zxa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.Y1();
                break;
            case 1:
                xzaVar.onBackPressed();
                break;
            case 2:
                xzaVar.O1(false);
                break;
            case 3:
                xzaVar.a2();
                break;
            case 4:
                xzaVar.onBackPressed();
                break;
            default:
                xzaVar.S1();
                break;
        }
    }
}
