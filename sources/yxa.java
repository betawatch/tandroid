// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yxa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;

    public /* synthetic */ yxa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.Y1();
                break;
            case 1:
                wzaVar.onBackPressed();
                break;
            case 2:
                wzaVar.O1(false);
                break;
            case 3:
                wzaVar.a2();
                break;
            case 4:
                wzaVar.onBackPressed();
                break;
            default:
                wzaVar.S1();
                break;
        }
    }
}
