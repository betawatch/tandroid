// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ygb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ehb b;

    public /* synthetic */ ygb(ehb ehbVar, byte b) {
        this.a = b;
        this.b = ehbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ehb ehbVar = this.b;
        switch (b) {
            case 0:
                ehbVar.U0();
                break;
            default:
                ehbVar.X0();
                break;
        }
    }
}
