// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class wu9 implements gw9 {
    public final /* synthetic */ xu9 a;

    public wu9(xu9 xu9Var) {
        this.a = xu9Var;
    }

    @Override // gw9
    public final void onRejoinRequested() {
        gl.d3(new v89(this, (byte) 24));
    }

    @Override // gw9
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new ko9(this, arrayList, (byte) 13));
    }
}
